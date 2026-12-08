# Arthur AI — Evolution
**Uma inteligência que cresce com você.**

Companheiro virtual original, offline-first, com motor adaptativo por regras, memória explícita, evolução por XP, animações 2D, dois minijogos e voz local opcional. Projeto independente, sem APIs pagas, anúncios, conta ou servidor. Android 10+ (minSdk 29, target 36) e navegador. A versão inicial **não contém LLM nem treinamento neural**: aprende preferências informadas e adapta respostas por regras. Não é um assistente geral. A integração generativa local é uma evolução futura.

## Publicação (Windows)
1. Extraia o ZIP em uma pasta nova, abra PowerShell nessa pasta (onde está este README).
2. Execute `gh auth status` e, se necessário, `gh auth login`. Nunca compartilhe tokens.
3. Confira os arquivos e execute os comandos abaixo somente se o repositório ainda não existir:

```powershell
git init -b main
git add .
git commit -m "feat: initial Arthur Evolution MVP"
gh repo create B1r4FS/arthur-ai-evolution --public --source=. --remote=origin --push
```

4. No GitHub, abra Actions > Android build. Aguarde o resultado do build. Baixe o artefato `Arthur-Evolution-APK-test` e extraia o APK. É uma compilação experimental com assinatura debug, não uma versão de produção. Para instalar, observe os requisitos de verificação e distribuição Android aplicáveis ao aparelho e à região; não desative proteções de segurança.
5. Após testar, para criar uma pré-release no GitHub:

```powershell
git tag v0.1.0
git push origin v0.1.0
```

O workflow gera um APK debug e anexa à pré-release. A assinatura debug de builds independentes pode variar; atualizações poderão exigir reinstalação e apagar dados. Antes de distribuição pública estável, configure assinatura de release persistente com segredo protegido, verificação de desenvolvedor quando aplicável e teste de atualização. Nunca coloque a chave privada no GitHub.

## Versão web
No GitHub: Settings > Pages > Deploy from a branch > main > /docs > Save. A página prevista, após publicação, será `https://b1r4fs.github.io/arthur-ai-evolution/`. No Android, use Chrome e adicione à tela inicial quando disponível. A página poderá funcionar offline após cache inicial bem-sucedido. Alternativamente, localmente execute `python -m http.server 8080 --directory docs` e abra `http://localhost:8080`.

## Compilação local
JDK 17, Android SDK 36, Gradle 8.11.1, AGP 8.10.1, Kotlin 2.1.21. Instale o Gradle ou use o workflow (não incluímos binários do Gradle Wrapper). Execute `gradle assembleDebug` na raiz. O aplicativo usa um WebView nativo com recursos empacotados compartilhados com a página web; não requer internet nem acesso ao microfone. O botão de voz usa uma voz pt-BR offline do sistema, se instalada; caso contrário, permanece silencioso. Entrada é por texto nesta versão.

## Testes
`node tests/engine.test.js` (Node.js 18+). Teste Android em aparelhos físicos: Android 10, 12, 14, 16; memória baixa; modo avião; reabertura e persistência; voz offline; rotação; tamanho de fonte; instalação e atualização. Metas de tamanho e FPS ainda não aferidas.

## Privacidade
Sem permissões de internet, microfone, câmera ou localização no APK. Preferências e histórico ficam no armazenamento local WebView/browser; não são criptografados pelo aplicativo e não devem conter segredos. É possível remover preferências, apagar dados e exportar JSON (no APK, campo para cópia manual). O navegador pode apagar dados do site. Sem telemetria do aplicativo; GitHub Pages pode ter registros de acesso próprios. O personagem simula estados e não possui sentimentos. Sem penalidades graves ou notificações insistentes; o descanso é opcional.

## Roadmap
LLM local opcional após testes de RAM e compatibilidade, reconhecimento de voz offline, assinatura release, acessibilidade e novas atividades. Nenhuma dessas funções é apresentada como pronta. Licença MIT do código próprio; modelos futuros terão licenças separadas.

## English
Lightweight Android/web virtual pet with offline rule-based adaptive behavior, explicit user memory, XP, 2D animations, games and optional local speech output. No cloud API or bundled LLM. Build via GitHub Actions; test APK only. See the Portuguese instructions above.
