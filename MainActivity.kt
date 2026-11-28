package br.com.repostnuker

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            gravity = Gravity.CENTER
        }
        val title = TextView(this).apply {
            text = "REPOST NUKER"
            textSize = 27f
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "\nAssistente de acessibilidade para o Instagram.\n\n1. Ative o serviço abaixo.\n2. Abra o Instagram e entre no seu perfil > Reposts.\n3. Volte ao app e toque em Iniciar.\n4. Acompanhe a tela; você pode parar a qualquer momento.\n\nImportante: a interface do Instagram muda com frequência. O app só procura comandos explícitos de remover repost e pode não reconhecer sua versão."
            textSize = 16f
        }
        val settings = Button(this).apply {
            text = "Abrir configurações de acessibilidade"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val start = Button(this).apply {
            text = "Iniciar / pausar limpeza"
            setOnClickListener { RepostAccessibilityService.toggleRunning() }
        }
        val stop = Button(this).apply {
            text = "Parar imediatamente"
            setOnClickListener { RepostAccessibilityService.stopRunning() }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(settings)
        layout.addView(start)
        layout.addView(stop)
        setContentView(layout)
    }
}
