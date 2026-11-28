# Repost Nuker (Android)

Projeto-fonte experimental para Android Studio. **Não é um APK pronto**.

## O que faz
- Usa um AccessibilityService limitado ao pacote oficial do Instagram (`com.instagram.android`).
- Só procura ações com rótulos explícitos como “Remover repost”, “Remove repost”, “Desfazer repost” ou “Undo repost”.
- Exige que a tela contenha texto relacionado a repost.
- Tem iniciar/pausar e parar pelo app.

## Limitações importantes
- O Instagram não oferece uma API pública para apagar todos os reposts de uma vez.
- A interface e os rótulos variam por versão/idioma. Se o Instagram não expuser um botão com o rótulo esperado, o assistente não fará nada.
- Esta versão **não percorre automaticamente a lista, não confirma diálogos genéricos e não garante remoção em massa**. Isso é intencional: clicar em botões genéricos ou rolar automaticamente poderia remover/publicar algo errado.
- Automação de terceiros pode contrariar regras do Instagram ou gerar verificações temporárias. Use por sua conta e pare se o Instagram exibir alertas.

## Compilar
1. Instale Android Studio em um computador.
2. Abra esta pasta como projeto.
3. Aguarde a sincronização do Gradle.
4. Use Build > Build APK(s).
5. Instale o APK no seu Android.
6. Abra o app, entre nas configurações de Acessibilidade e ative “Repost Nuker - assistente”.
7. Abra o Instagram, vá à área de Reposts e inicie/pare pelo app.

Não coloque sua senha do Instagram neste app. O projeto não pede nem armazena credenciais.
