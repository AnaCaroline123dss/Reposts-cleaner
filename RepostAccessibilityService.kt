package br.com.repostnuker

import android.accessibilityservice.AccessibilityService
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.Toast
import java.util.Locale

/**
 * Conservative helper: only looks for an explicit "remove repost" action
 * while Instagram is in the foreground and the current screen contains
 * repost-related text. It does not log in, read messages, or access credentials.
 *
 * Instagram's UI is not stable; this may do nothing on some app versions.
 */
class RepostAccessibilityService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var lastActionAt = 0L

    override fun onServiceConnected() {
        instance = this
        toast("Assistente conectado")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!running || event == null) return
        if (event.packageName?.toString() != "com.instagram.android") return
        if (System.currentTimeMillis() - lastActionAt < 1800) return

        val root = rootInActiveWindow ?: return
        val screenText = collectText(root).lowercase(Locale.ROOT)
        // Scope guard: don't operate unless this screen visibly refers to reposts.
        if (!screenText.contains("repost")) return

        val action = findExplicitRemoveAction(root) ?: return
        lastActionAt = System.currentTimeMillis()
        action.performAction(AccessibilityNodeInfo.ACTION_CLICK)
        toast("Comando de remover repost acionado")
        // No automatic scrolling or generic confirmation taps: those can hit
        // unrelated controls when Instagram changes its layout.
    }

    override fun onInterrupt() { stopRunning() }
    override fun onDestroy() {
        if (instance === this) instance = null
        super.onDestroy()
    }

    private fun collectText(node: AccessibilityNodeInfo): String {
        val out = StringBuilder()
        fun walk(n: AccessibilityNodeInfo) {
            n.text?.let { out.append(it).append(' ') }
            n.contentDescription?.let { out.append(it).append(' ') }
            for (i in 0 until n.childCount) n.getChild(i)?.let { walk(it) }
        }
        walk(node)
        return out.toString()
    }

    private fun findExplicitRemoveAction(node: AccessibilityNodeInfo): AccessibilityNodeInfo? {
        val label = listOfNotNull(node.text?.toString(), node.contentDescription?.toString())
            .joinToString(" ").lowercase(Locale.ROOT)
        val exact = label.contains("remove repost") ||
                    label.contains("remover repost") ||
                    label.contains("undo repost") ||
                    label.contains("desfazer repost")
        if (exact && node.isClickable) return node
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val found = findExplicitRemoveAction(child)
            if (found != null) return found
        }
        return null
    }

    private fun toast(message: String) {
        handler.post { Toast.makeText(this, message, Toast.LENGTH_SHORT).show() }
    }

    companion object {
        @Volatile private var instance: RepostAccessibilityService? = null
        @Volatile var running: Boolean = false
            private set

        fun toggleRunning() {
            running = !running
            instance?.let {
                Handler(Looper.getMainLooper()).post {
                    Toast.makeText(it, if (running) "Limpeza ativada" else "Limpeza pausada", Toast.LENGTH_SHORT).show()
                }
            }
        }
        fun stopRunning() { running = false }
    }
}
