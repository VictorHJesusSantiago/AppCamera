<div align="center">

**🌐 Choose Language / Selecione o Idioma / Elija el Idioma**

[![🇺🇸 English](https://img.shields.io/badge/🇺🇸%20English-README.md-005CA5?style=for-the-badge)](README.md)&nbsp;&nbsp;&nbsp;[![🇧🇷 Português](https://img.shields.io/badge/🇧🇷%20Português-Atual-009C3B?style=for-the-badge)](README_PT.md)&nbsp;&nbsp;&nbsp;[![🇪🇸 Español](https://img.shields.io/badge/🇪🇸%20Español-README__ES.md-C60B1E?style=for-the-badge)](README_ES.md)

</div>

---

<div align="center">

```
 █████╗ ██████╗ ██████╗  ██████╗ █████╗ ███╗   ███╗███████╗██████╗  █████╗
██╔══██╗██╔══██╗██╔══██╗██╔════╝██╔══██╗████╗ ████║██╔════╝██╔══██╗██╔══██╗
███████║██████╔╝██████╔╝██║     ███████║██╔████╔██║█████╗  ██████╔╝███████║
██╔══██║██╔═══╝ ██╔═══╝ ██║     ██╔══██║██║╚██╔╝██║██╔══╝  ██╔══██╗██╔══██║
██║  ██║██║     ██║     ╚██████╗██║  ██║██║ ╚═╝ ██║███████╗██║  ██║██║  ██║
╚═╝  ╚═╝╚═╝     ╚═╝      ╚═════╝╚═╝  ╚═╝╚═╝     ╚═╝╚══════╝╚═╝  ╚═╝╚═╝  ╚═╝
            Aplicativo Android Nativo de Captura de Foto e Vídeo
```

---

[![Android](https://img.shields.io/badge/Android-SDK%2024--35-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Java](https://img.shields.io/badge/Java-11-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)
[![Material](https://img.shields.io/badge/UI-Material%20Design%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)](https://m3.material.io/)
[![MediaStore](https://img.shields.io/badge/Armazenamento-MediaStore%20Escopado-6DB33F?style=for-the-badge&logo=databricks&logoColor=white)](https://developer.android.com/training/data-storage/shared/media)
[![Licença](https://img.shields.io/badge/Licença-Educacional-8B5CF6?style=for-the-badge)]()
[![Status](https://img.shields.io/badge/Status-Estável-10B981?style=for-the-badge&logo=checkmarx&logoColor=white)]()

<br/>

> **Um aplicativo Android nativo para capturar fotos e gravar vídeos**
> construído sobre delegação por Intent, permissões em tempo de execução e armazenamento escopado via MediaStore.

<br/>

![Activities](https://img.shields.io/badge/Activities-1-3DDC84?style=flat-square)
![SDK Mínimo](https://img.shields.io/badge/SDK%20Mínimo-24%20(Nougat)-10B981?style=flat-square)
![SDK Alvo](https://img.shields.io/badge/SDK%20Alvo-35%20(Vanilla%20Ice%20Cream)-FF6B35?style=flat-square)
![Permissões](https://img.shields.io/badge/Permissoes%20Runtime-1%20Legada-8B5CF6?style=flat-square)
![Temas](https://img.shields.io/badge/Temas-Claro%20%2B%20Escuro-FCC624?style=flat-square)

</div>

---

## 📑 Índice

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

<table>
<tr>
<td valign="top" width="50%">

**🏗️ Sistema**
- [Visão Geral](#-visão-geral)
- [Arquitetura do Sistema](#️-arquitetura-do-sistema)
- [Stack Tecnológica](#️-stack-tecnológica)
- [Padrões de Projeto](#-padrões-de-projeto-aplicados)
- [Estrutura do Projeto](#-estrutura-do-projeto)

**📦 Módulos**
- [MainActivity — Orquestrador](#️-mainactivity--orquestrador-principal)
- [Portão de Permissões](#-portão-de-permissões--autorização-em-runtime)
- [Captura de Foto](#-captura-de-foto--pipeline-de-imagem)
- [Captura de Vídeo](#-captura-de-vídeo--pipeline-de-gravação)
- [Pré-visualização de Mídia](#️-pré-visualização-de-mídia--superfície-de-reprodução)
- [Adaptador de Armazenamento](#️-adaptador-de-armazenamento--mediastore--legado)
- [Tema e Recursos](#-tema-e-recursos--material-design-3)

</td>
<td valign="top" width="50%">

**💼 Negócio**
- [Regras de Negócio](#-regras-de-negócio)
- [Requisitos Funcionais](#-requisitos-funcionais)
- [Requisitos Não Funcionais](#-requisitos-não-funcionais)

**📐 Design**
- [Modelo de Dados](#️-modelo-de-dados)
- [Fluxos do Sistema](#-fluxos-do-sistema)
- [Fluxo de Captura de Foto](#fluxo-de-captura-de-foto)
- [Fluxo de Captura de Vídeo](#fluxo-de-captura-de-vídeo)
- [Fluxo de Permissões](#fluxo-de-solicitação-de-permissões)

**🔐 Segurança & Operação**
- [Segurança](#-segurança)
- [Instalação & Execução](#-instalação--execução)
- [Testes Automatizados](#-testes-automatizados)
- [Métricas & Monitoramento](#-métricas--monitoramento)
- [Limitacoes Conhecidas](#limitacoes-conhecidas)

</td>
</tr>
</table>

---

</details>

## 🌟 Visão Geral

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

O **AppCamera** é um aplicativo Android nativo escrito em **Java** que captura fotografias e grava vídeos delegando a operação ao aplicativo de câmera do sistema por meio de **Intents implícitas**, e então persiste a mídia resultante na galeria pública utilizando a API **MediaStore**.

Em vez de reimplementar uma pilha de camera, o AppCamera delega a captura ao app de camera do sistema e controla o destino, a permissao legada de armazenamento na API 24-28 e a pre-visualizacao.

O resultado é um aplicativo pequeno, com poucas dependências, compatível com **Android 7.0 (API 24) até Android 15 (API 35)** e correto em relação às regras de **armazenamento escopado** introduzidas no Android 10 (API 29).

### 🎯 Objetivos do Sistema

| Objetivo | Descrição |
|----------|-----------|
| 📸 **Captura de Foto** | Capturar imagens estáticas em resolução plena via `ACTION_IMAGE_CAPTURE` |
| 🎥 **Gravação de Vídeo** | Gravar vídeo com limite de 60 segundos e perfil de alta qualidade via `ACTION_VIDEO_CAPTURE` |
| Permissoes em Runtime | WRITE_EXTERNAL_STORAGE legado somente na API 24-28; sem solicitacao de CAMERA ou RECORD_AUDIO. |
| Armazenamento | URI MediaStore content:// na API 24+; RELATIVE_PATH na API 29+ |
| 🖼️ **Pré-visualização Imediata** | Exibição no app da foto capturada (`ImageView`) ou reprodução da gravação (`VideoView`) |
| 🎨 **Material Design 3** | Componentes Material, fundo em gradiente, ícones adaptativos, temas claro e escuro |
| 📁 **Integração com a Galeria** | Mídia gravada em `Pictures/AppCamera` e `Movies/AppCamera`, visível a qualquer app de galeria |
| 🧪 **Qualidade** | Estrutura de testes instrumentados e unitários com JUnit 4 e Espresso |

---

</details>

## 🏗️ Arquitetura do Sistema

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### Diagrama de Módulos

```mermaid
flowchart TB
    subgraph UI["📱  CAMADA DE INTERFACE"]
        direction LR
        LAYOUT["🪟 activity_main.xml\n─────────────\nConstraintLayout\nMaterialButton x2\nCardView | ImageView\nVideoView"]
        THEME["🎨 themes.xml\n─────────────\nMaterial3 DayNight\nbg_gradient.xml\ncolors.xml"]
    end

    subgraph ORCH["🏛️  ORQUESTRADOR"]
        MAIN["MainActivity.java\n─────────────────────\n• Gestão do ciclo de vida\n• Roteamento de cliques\n• Arbitragem de permissões\n• Despacho de resultados"]
    end

    subgraph CORE["⚙️  UNIDADES FUNCIONAIS  (na Activity)"]
        direction TB
        PERM["🔐 checkPermissionsAndOpen\nPortão de Permissões\n────────────\nWRITE_EXTERNAL_STORAGE (API 24-28)"]
        PHOTO["📸 capturePhoto\nPipeline de Foto\n────────────\nACTION_IMAGE_CAPTURE\nEXTRA_OUTPUT\nJPEG · nome por timestamp"]
        VIDEO["🎥 captureVideo\nPipeline de Vídeo\n────────────\nACTION_VIDEO_CAPTURE\nQUALITY=1 · limite 60s\nMP4 · nome por timestamp"]
        RESULT["↩️ Activity Result callback\nDespachante de Resultado\n────────────\nGuarda RESULT_OK\nTroca de visibilidade\nFeedback por Toast"]
    end

    subgraph SYS["🤖  SISTEMA ANDROID"]
        direction LR
        CAMAPP["📷 App de Câmera do Sistema\n─────────────\nResolve a Intent implícita\nDono da UX de captura"]
        MSTORE[("🗄️ MediaStore\nAPI 29+\n─────────────\nImages.Media\nVideo.Media\nRELATIVE_PATH")]
        FILESYS[("📂 Armazenamento Externo\nAPI 24-28\n─────────────\nMediaStore Images collection\nMediaStore Video collection\nMediaStore content URI")]
    end

    subgraph OUT["💾  SAÍDA"]
        GALLERY["🖼️ Galeria do Dispositivo\n──────────────────────\nPictures/AppCamera/*.jpg\nMovies/AppCamera/*.mp4"]
    end

    LAYOUT -->|"setOnClickListener"| MAIN
    THEME -.->|"estilos"| LAYOUT
    MAIN --> PERM
    PERM -->|"concedida"| PHOTO & VIDEO
    PHOTO -->|"ActivityResultLauncher"| CAMAPP
    VIDEO -->|"ActivityResultLauncher"| CAMAPP
    PHOTO -->|"insert()"| MSTORE
    VIDEO -->|"insert()"| MSTORE
    PHOTO -.->|"API < 29"| FILESYS
    VIDEO -.->|"API < 29"| FILESYS
    CAMAPP -->|"grava na Uri"| MSTORE & FILESYS
    CAMAPP -->|"código de resultado"| RESULT
    RESULT -->|"setImageURI / setVideoURI"| LAYOUT
    MSTORE --> GALLERY
    FILESYS --> GALLERY

    style UI fill:#1e3a5f,color:#fff,stroke:#4a90d9
    style ORCH fill:#1a3a1a,color:#fff,stroke:#4caf50
    style CORE fill:#3a1a1a,color:#fff,stroke:#e57373
    style SYS fill:#3a2a1a,color:#fff,stroke:#ffb74d
    style OUT fill:#2a1a3a,color:#fff,stroke:#ce93d8
```

### Camadas da Arquitetura

```mermaid
flowchart LR
    subgraph L1["📱 Apresentação"]
        A1["Layouts XML"]
        A2["Componentes Material"]
    end
    subgraph L2["🏛️ Aplicação"]
        B1["MainActivity\nCiclo de vida + Roteamento"]
    end
    subgraph L3["⚙️ Domínio"]
        C1["Regras de Captura\nPermissão · Nomenclatura · Limites"]
    end
    subgraph L4["💾 Infraestrutura"]
        D1["MediaStore\n(ContentResolver)"]
        D2["Sistema de Arquivos\n(caminho legado)"]
    end

    L1 --> L2 --> L3 --> L4

    style L1 fill:#1565C0,color:#fff
    style L2 fill:#2E7D32,color:#fff
    style L3 fill:#6A1B9A,color:#fff
    style L4 fill:#BF360C,color:#fff
```

---

</details>

## 🛠️ Stack Tecnológica

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

<table>
<thead>
<tr>
<th>Camada</th>
<th>Tecnologia</th>
<th>Versão</th>
<th>Finalidade</th>
</tr>
</thead>
<tbody>
<tr>
<td rowspan="2"><strong>🧠 Linguagem</strong></td>
<td>Java</td>
<td>11</td>
<td>Linguagem-fonte da aplicação (<code>sourceCompatibility</code> / <code>targetCompatibility</code>)</td>
</tr>
<tr>
<td>XML</td>
<td>—</td>
<td>Layouts, temas, cores, drawables, manifesto</td>
</tr>
<tr>
<td rowspan="3"><strong>🤖 Plataforma</strong></td>
<td>Android SDK</td>
<td>compile 35</td>
<td>Alvo de compilação (Android 15)</td>
</tr>
<tr>
<td>SDK Mínimo</td>
<td>24</td>
<td>Piso Android 7.0 Nougat</td>
</tr>
<tr>
<td>SDK Alvo</td>
<td>35</td>
<td>Adesão aos comportamentos do Android 15</td>
</tr>
<tr>
<td rowspan="4"><strong>🎨 Interface</strong></td>
<td>Material Components</td>
<td>Material 3</td>
<td><code>MaterialButton</code>, tematização, ripple, elevação</td>
</tr>
<tr>
<td>ConstraintLayout</td>
<td>mais recente</td>
<td>Hierarquia de layout plana e responsiva</td>
</tr>
<tr>
<td>CardView</td>
<td>AndroidX</td>
<td>Contêiner elevado da pré-visualização</td>
</tr>
<tr>
<td>EdgeToEdge</td>
<td>androidx.activity</td>
<td>Insets de janela imersivos ponta a ponta</td>
</tr>
<tr>
<td rowspan="3"><strong>💾 Armazenamento</strong></td>
<td>MediaStore</td>
<td>API 29+</td>
<td>Inserções em armazenamento escopado via <code>ContentResolver</code></td>
</tr>
<tr>
<td>Environment / File</td>
<td>API 24–28</td>
<td>Escritas legadas em diretórios públicos</td>
</tr>
<tr>
<td>ContentValues</td>
<td>—</td>
<td>Metadados <code>DISPLAY_NAME</code>, <code>MIME_TYPE</code>, <code>RELATIVE_PATH</code></td>
</tr>
<tr>
<td rowspan="2"><strong>🔧 Build</strong></td>
<td>Gradle</td>
<td>Kotlin DSL</td>
<td><code>build.gradle.kts</code> + catálogo de versões</td>
</tr>
<tr>
<td>Catálogo de Versões</td>
<td><code>libs.versions.toml</code></td>
<td>Coordenadas de dependências centralizadas</td>
</tr>
<tr>
<td rowspan="2"><strong>🧪 Testes</strong></td>
<td>JUnit</td>
<td>4</td>
<td>Testes unitários locais (<code>src/test</code>)</td>
</tr>
<tr>
<td>Espresso + AndroidX Test</td>
<td>mais recente</td>
<td>Testes de UI instrumentados (<code>src/androidTest</code>)</td>
</tr>
</tbody>
</table>

---

</details>

## 🎨 Padrões de Projeto Aplicados

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

| Padrão | Onde | Justificativa |
|--------|------|---------------|
| 🎯 **Delegação** | `capturePhoto()` / `captureVideo()` | A captura é delegada ao app de câmera do sistema em vez de reimplementada |
| 🧭 **Facade** | `checkPermissionsAndOpen(boolean)` | Um único ponto de entrada esconde verificações, ramificação por SDK e construção da Intent |
| Metadados MediaStore | `DISPLAY_NAME` e `RELATIVE_PATH` na API 29+; `TITLE` nas API 24-28 | Os dois caminhos usam URI `content://` |
| 👂 **Observer / Callback** | `setOnClickListener`, `Activity Result callback`, `permission Activity Result callback` | Reação orientada a eventos de UI e do sistema |
| 🚦 **Guard Clause** | Portão de permissões, `if (res != RESULT_OK) return;` | A saída antecipada mantém o caminho feliz plano e legível |
| Registro de Constantes | `permissionLauncher`, `photoCaptureLauncher`, `videoCaptureLauncher` | Launchers de Activity Result, sem codigos inteiros |
| 🔄 **Alternância de Estado** | Troca de visibilidade `ImageView` / `VideoView` | Um único espaço de preview alterna entre dois tipos de mídia |
| 🧱 **Recurso-Template** | `themes.xml` + `values-night/themes.xml` | O mesmo nome de tema resolve de forma diferente conforme a aparência do sistema |

---

</details>

## 📁 Estrutura do Projeto

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

```
AppCamera/
│
├── 📄 build.gradle.kts                  # Script de build raiz (declaração de plugins)
├── 📄 settings.gradle.kts               # Inclusão de módulos + configuração de repositórios
├── 📄 gradle.properties                 # Argumentos da JVM, flags AndroidX
├── 📄 local.properties                  # Caminho local do SDK (não versionado)
├── 📄 gradlew / gradlew.bat             # Lançadores do Gradle Wrapper
│
├── 📂 gradle/
│   ├── 📄 libs.versions.toml            # Catálogo de versões — fonte única de verdade
│   └── 📂 wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties    # Distribuição Gradle fixada
│
├── 📂 app/
│   ├── 📄 build.gradle.kts              # Build do módulo: SDKs, buildTypes, dependências
│   ├── 📄 proguard-rules.pro            # Regras de retenção R8/ProGuard (release)
│   │
│   └── 📂 src/
│       ├── 📂 main/
│       │   ├── 📄 AndroidManifest.xml    # Permissões, features, registro da Activity
│       │   │
│       │   ├── 📂 java/com/example/appcamera/
│       │   │   └── 📄 MainActivity.java  # ★ Toda a lógica da aplicação (161 linhas)
│       │   │
│       │   └── 📂 res/
│       │       ├── 📂 layout/
│       │       │   └── activity_main.xml       # ConstraintLayout raiz + preview + botões
│       │       ├── 📂 drawable/
│       │       │   ├── bg_gradient.xml         # Fundo de janela em gradiente
│       │       │   ├── ic_camera.xml           # Ícone vetorial do botão de foto
│       │       │   ├── ic_videocam.xml         # Ícone vetorial do botão de vídeo
│       │       │   ├── ic_launcher_background.xml
│       │       │   └── ic_launcher_foreground.xml
│       │       ├── 📂 mipmap-anydpi-v26/
│       │       │   ├── ic_launcher.xml         # Ícone adaptativo (API 26+)
│       │       │   └── ic_launcher_round.xml
│       │       ├── 📂 mipmap-{m,h,xh,xxh,xxxh}dpi/
│       │       │   └── ic_launcher*.webp       # Ícones raster por densidade
│       │       ├── 📂 values/
│       │       │   ├── colors.xml              # Tokens de paleta
│       │       │   ├── strings.xml             # Strings de UI externalizadas
│       │       │   └── themes.xml              # Tema claro (Material 3)
│       │       ├── 📂 values-night/
│       │       │   └── themes.xml              # Sobrescrita do tema escuro
│       │       └── 📂 xml/
│       │           ├── backup_rules.xml        # Regras de inclusão do Auto Backup
│       │           └── data_extraction_rules.xml # Regras de transferência (API 31+)
│       │
│       ├── 📂 test/java/com/example/appcamera/
│       │   └── ExampleUnitTest.java      # Teste unitário local na JVM
│       │
│       └── 📂 androidTest/java/com/example/appcamera/
│           └── ExampleInstrumentedTest.java  # Teste instrumentado no dispositivo
│
├── 📄 README.md                          # 🇺🇸 Inglês (principal)
├── 📄 README_PT.md                       # 🇧🇷 Português
└── 📄 README_ES.md                       # 🇪🇸 Espanhol
```

---

</details>

## 📦 Módulos do Sistema

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### MainActivity - Coordenador de Captura

MainActivity coordena solicitacoes de permissao, Intents para a camera, concessao de URI e pre-visualizacao. A captura continua delegada a camera do sistema.

| Responsabilidade | Implementacao atual |
|---|---|
| Resultado de permissao | ActivityResultLauncher<String[]>; a acao de foto/video fica guardada durante a solicitacao de armazenamento legado na API 24-28. |
| Resultado da camera | Um ActivityResultLauncher<Intent> separado para foto e video. |
| Destino | Linha inserida no MediaStore em API 24+; API 29+ tambem define RELATIVE_PATH. |
| Acesso a URI | EXTRA_OUTPUT, ClipData e concessoes temporarias de leitura/escrita vao para o app de camera. |
| Cancelamento/falha | A linha MediaStore sem uso e removida; falhas ao abrir exibem mensagem. |
| Recriacao | URIs de saida e acao pendente sao salvas no estado da Activity. |
| Bloqueio | Os dois botoes ficam desativados enquanto a permissao ou a camera externa esta ativa. |
| Barras do sistema | Insets edge-to-edge sao aplicados ao layout raiz. |

### Portao de Permissoes - Autorizacao em Runtime

A captura e delegada ao app de camera do sistema, portanto o AppCamera nao solicita CAMERA nem RECORD_AUDIO. Na API 24-28, solicita WRITE_EXTERNAL_STORAGE antes de inserir na colecao publica do MediaStore. Na API 29+, usa a linha propria no MediaStore sem permissao de armazenamento. A acao de foto ou video fica preservada durante a solicitacao da permissao legada.

| Permissao | Condicao |
|---|---|
| CAMERA / RECORD_AUDIO | Nao declaradas nem solicitadas; a captura e feita pelo app de camera do sistema. |
| WRITE_EXTERNAL_STORAGE | Solicitada em runtime somente na API 24-28. |

### Captura de Foto

capturePhoto() insere uma linha de imagem e envia ACTION_IMAGE_CAPTURE com a URI content:// em EXTRA_OUTPUT. API 29+ usa Pictures/AppCamera; API 24-28 usa a colecao MediaStore legada e um titulo. ClipData concede acesso temporario de leitura e gravacao.

### Captura de Video

captureVideo() usa o mesmo fluxo MediaStore e concessao de URI com ACTION_VIDEO_CAPTURE, qualidade alta e limite de 60 segundos. API 29+ usa Movies/AppCamera.

### Pre-visualizacao e Ciclo de Vida

O callback de resultado exibe a foto ou inicia a reproducao do video. O cancelamento remove a linha pendente. O estado da URI sobrevive a recriacao da Activity; a camera externa ainda precisa de verificacao manual.

### Adaptador de Armazenamento

| Versao Android | Destino | URI compartilhada |
|---|---|---|
| API 29+ | MediaStore com RELATIVE_PATH | content:// com concessoes temporarias |
| API 24-28 | Colecao publica MediaStore; permissao de escrita legada | content:// com concessoes temporarias |
### 🎨 Tema e Recursos — Material Design 3

| Recurso | Arquivo | Papel |
|---------|---------|-------|
| Tema claro | `values/themes.xml` | Pai Material 3 DayNight, cores da marca |
| Tema escuro | `values-night/themes.xml` | Sobrescritas resolvidas automaticamente pelo sistema |
| Paleta | `values/colors.xml` | Tokens de cor nomeados compartilhados pelos dois temas |
| Strings | `values/strings.xml` | Rótulos externalizados — prontos para tradução |
| Fundo | `drawable/bg_gradient.xml` | Gradiente vetorial aplicado ao layout raiz |
| Ícones | `drawable/ic_camera.xml`, `ic_videocam.xml` | Glifos vetoriais dos botões, sensíveis a tint |
| Launcher | `mipmap-anydpi-v26/ic_launcher.xml` | Ícone adaptativo (camadas de fundo + frente) |
| Política de backup | `xml/backup_rules.xml`, `xml/data_extraction_rules.xml` | Declara o que entra no Auto Backup / transferência de dispositivo |

---

</details>

## 💼 Regras de Negócio

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### 📸 Regras de Captura

| # | Regra | Aplicação |
|---|-------|-----------|
| RN-01 | A captura de foto e delegada ao app de camera do sistema, sem solicitar CAMERA | ACTION_IMAGE_CAPTURE |
| RN-02 | A captura de video e delegada ao app de camera do sistema, sem solicitar CAMERA ou RECORD_AUDIO | ACTION_VIDEO_CAPTURE |
| RN-03 | Na API < 29, gravar também exige `WRITE_EXTERNAL_STORAGE` | Terceira guarda, condicionada ao SDK |
| RN-04 | A `Uri` de destino deve existir **antes** do despacho da Intent | `photoUri` / `videoUri` atribuídos no mesmo método |
| RN-05 | Gravações de vídeo são limitadas a 60 segundos | `EXTRA_DURATION_LIMIT = 60` |
| RN-06 | O vídeo é gravado no perfil de alta qualidade | `EXTRA_VIDEO_QUALITY = 1` |
| RN-07 | Captura cancelada ou falha não deve alterar a pré-visualização | `if (res != RESULT_OK) return;` |
| RN-08 | Pré-visualizações de foto e vídeo são mutuamente exclusivas | Troca de visibilidade em `Activity Result callback` |

### 🏷️ Regras de Nomenclatura de Arquivos

| # | Regra | Detalhe |
|---|-------|---------|
| RN-09 | Nomes de arquivo são timestamps em milissegundos de época | `System.currentTimeMillis()` |
| RN-10 | A extensão de foto é sempre `.jpg`, MIME `image/jpeg` | Fixado pelo pipeline |
| RN-11 | A extensão de vídeo é sempre `.mp4`, MIME `video/mp4` | Fixado pelo pipeline |
| RN-12 | Fotos residem em `Pictures/AppCamera` | Via `RELATIVE_PATH` ou pasta física |
| RN-13 | Vídeos residem em `Movies/AppCamera` | Via `RELATIVE_PATH` ou pasta física |
| RN-14 | A colisão é evitada por tempo monotônico, não por contador | Duas capturas no mesmo milissegundo são consideradas improváveis |

### 🔐 Regras de Negação de Permissão

| # | Regra | Comportamento |
|---|-------|---------------|
| RN-15 | A negacao da permissao de armazenamento legado mostra uma mensagem ao usuario | Toast |
| RN-16 | A negação aborta a tentativa de captura | Nenhuma Intent é despachada |
| RN-17 | O usuário pode tentar de novo apenas pressionando o botão novamente | O portão é reavaliado a cada clique |

---

</details>

## ✅ Requisitos Funcionais

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

| ID | Requisito | Prioridade | Status |
|----|-----------|------------|--------|
| **RF-01** | O sistema deve apresentar uma tela principal com botão de foto e botão de vídeo | 🔴 Alta | ✅ Implementado |
| **RF-02** | Delegar a captura de foto ao ACTION_IMAGE_CAPTURE sem solicitar CAMERA | Alta | Implementado |
| **RF-03** | Delegar a captura de video ao ACTION_VIDEO_CAPTURE sem solicitar RECORD_AUDIO | Alta | Implementado |
| **RF-04** | O sistema deve solicitar `WRITE_EXTERNAL_STORAGE` em níveis de API abaixo de 29 | 🟡 Média | ✅ Implementado |
| **RF-05** | O sistema deve abrir o aplicativo de câmera do dispositivo para captura estática | 🔴 Alta | ✅ Implementado |
| **RF-06** | O sistema deve abrir o gravador do dispositivo para captura de vídeo | 🔴 Alta | ✅ Implementado |
| **RF-07** | O sistema deve persistir fotos em `Pictures/AppCamera` | 🔴 Alta | ✅ Implementado |
| **RF-08** | O sistema deve persistir vídeos em `Movies/AppCamera` | 🔴 Alta | ✅ Implementado |
| **RF-09** | O sistema deve nomear cada arquivo com um timestamp em milissegundos | 🟡 Média | ✅ Implementado |
| **RF-10** | O sistema deve exibir a foto capturada dentro do app imediatamente | 🔴 Alta | ✅ Implementado |
| **RF-11** | O sistema deve reproduzir automaticamente o vídeo gravado dentro do app | 🔴 Alta | ✅ Implementado |
| **RF-12** | O sistema deve ocultar a view de pré-visualização inativa | 🟢 Baixa | ✅ Implementado |
| **RF-13** | O sistema deve limitar gravações a 60 segundos | 🟡 Média | ✅ Implementado |
| **RF-14** | O sistema deve solicitar o perfil de vídeo de alta qualidade | 🟢 Baixa | ✅ Implementado |
| **RF-15** | O sistema deve confirmar cada gravação bem-sucedida com um toast | 🟢 Baixa | ✅ Implementado |
| **RF-16** | O sistema deve notificar o usuário quando uma permissão for negada | 🟡 Média | ✅ Implementado |
| **RF-17** | O sistema deve ignorar resultados cujo código não seja `RESULT_OK` | 🟡 Média | ✅ Implementado |
| **RF-18** | O sistema deve renderizar ponta a ponta sob as barras de status e navegação | 🟢 Baixa | ✅ Implementado |
| **RF-19** | O sistema deve seguir a configuração clara/escura do dispositivo | 🟢 Baixa | ✅ Implementado |
| **RF-20** | O sistema deve expor a mídia capturada a aplicativos de galeria de terceiros | 🔴 Alta | ✅ Implementado |

---

</details>

## ⚡ Requisitos Não Funcionais

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

| ID | Categoria | Requisito | Meta |
|----|-----------|-----------|------|
| **RNF-01** | ⚡ Desempenho | Partida a frio até a tela principal interativa | < 1,5 s em hardware intermediário |
| **RNF-02** | ⚡ Desempenho | Toque no botão até o app de câmera visível | < 800 ms |
| **RNF-03** | 📦 Tamanho | Tamanho do APK instalado | < 5 MB (sem minificação) |
| **RNF-04** | 🧠 Memória | Heap residente durante a pré-visualização | < 60 MB |
| **RNF-05** | 🔋 Bateria | Sem serviço em segundo plano, sem wake lock | 0 de consumo em background |
| **RNF-06** | 📱 Compatibilidade | Faixa de versões do Android | API 24 → API 35 |
| **RNF-07** | 📱 Compatibilidade | Suporte de tela | Telefone em retrato, responsivo por ConstraintLayout |
| **RNF-08** | 🎨 Usabilidade | Controles alcançáveis com uma das mãos | Botões ancorados na metade inferior |
| **RNF-09** | 🎨 Usabilidade | Toda ação produz feedback visível | Toast em sucesso e em negação |
| **RNF-10** | ♿ Acessibilidade | Todas as views acionáveis possuem content description | Meta de 100 % de cobertura |
| **RNF-11** | 🌍 Internacionalização | Strings de UI externalizadas em `strings.xml` | Prontas para tradução |
| **RNF-12** | 🔒 Privacidade | Sem permissão de rede e sem código de rede próprio | O app de câmera externo e serviços de backup/sincronização podem transferir a mídia conforme suas configurações. |
| **RNF-13** | 🔐 Privacidade | Sem analytics, sem telemetria, sem SDK de terceiros | Zero coleta de dados |
| **RNF-14** | 🧱 Manutenibilidade | Lógica em arquivo único, sem framework de arquitetura externo | < 200 linhas de Java |
| **RNF-15** | 🔧 Build | Builds reproduzíveis via Gradle Wrapper + catálogo de versões | Distribuição fixada |
| **RNF-16** | 🧪 Testabilidade | Conjuntos de fontes unitário e instrumentado presentes | JUnit 4 + Espresso |

---

</details>

## 🗄️ Modelo de Dados

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### Diagrama Entidade-Relacionamento

```mermaid
erDiagram
    ESTADO_ACTIVITY ||--o| PHOTO_URI : "mantém"
    ESTADO_ACTIVITY ||--o| VIDEO_URI : "mantém"
    PHOTO_URI ||--|| MEDIASTORE_IMAGEM : "resolve para"
    VIDEO_URI ||--|| MEDIASTORE_VIDEO : "resolve para"
    MEDIASTORE_IMAGEM }o--|| DIR_PICTURES : "armazenado em"
    MEDIASTORE_VIDEO }o--|| DIR_MOVIES : "armazenado em"
    CONJUNTO_PERMISSOES ||--o{ REQUISICAO_CAPTURA : "autoriza"
    REQUISICAO_CAPTURA ||--o| MEDIASTORE_IMAGEM : "produz"
    REQUISICAO_CAPTURA ||--o| MEDIASTORE_VIDEO : "produz"

    ESTADO_ACTIVITY {
        Uri photoUri "anulável, último destino de foto"
        Uri videoUri "anulável, último destino de vídeo"
        ImageView imageView "superfície de preview"
        VideoView videoView "superfície de reprodução"
    }

    CONJUNTO_PERMISSOES {
        boolean WRITE_EXTERNAL_STORAGE "somente API 24-28"
    }

    REQUISICAO_CAPTURA {
        ActivityResultLauncher "canais de resultado de foto e video; sem codigo inteiro"
        string action "ACTION_IMAGE_CAPTURE | ACTION_VIDEO_CAPTURE"
        Uri extraOutput "destino entregue à câmera"
        int videoQuality "1 = alta, apenas vídeo"
        int durationLimit "60 segundos, apenas vídeo"
    }

    MEDIASTORE_IMAGEM {
        string DISPLAY_NAME "epochMillis.jpg"
        string MIME_TYPE "image/jpeg"
        string RELATIVE_PATH "Pictures/AppCamera"
        long dateAdded "timestamp de inserção"
    }

    MEDIASTORE_VIDEO {
        string DISPLAY_NAME "epochMillis.mp4"
        string MIME_TYPE "video/mp4"
        string RELATIVE_PATH "Movies/AppCamera"
        long duration "máx. 60000 ms"
    }

    DIR_PICTURES {
        string path "Environment.MediaStore Images collection"
        string subFolder "AppCamera"
    }

    DIR_MOVIES {
        string path "Environment.MediaStore Video collection"
        string subFolder "AppCamera"
    }
```

### Especificação do Registro no MediaStore

| Coluna | Valor de foto | Valor de vídeo | Observações |
|--------|---------------|----------------|-------------|
| `DISPLAY_NAME` | `<epochMillis>.jpg` | `<epochMillis>.mp4` | Definido pelo AppCamera |
| `MIME_TYPE` | `image/jpeg` | `video/mp4` | Definido pelo AppCamera |
| `RELATIVE_PATH` | `Pictures/AppCamera` | `Movies/AppCamera` | Definido pelo AppCamera (API 29+) |
| `_ID` | automático | automático | Atribuído pelo MediaStore |
| `DATE_ADDED` | automático | automático | Atribuído pelo MediaStore |
| `SIZE` | automático | automático | Escrito pelo app de câmera |
| `WIDTH` / `HEIGHT` | automático | automático | Extraído pelo media scanner |
| `DURATION` | — | automático | ≤ 60 000 ms |
| `OWNER_PACKAGE_NAME` | `com.example.appcamera` | `com.example.appcamera` | Concede direitos de exclusão/atualização |

### Saida MediaStore (API 24-35)

| Propriedade | API 24-28 | API 29+ |
|----------|-----------|---------|
| Colecao | Colecao publica MediaStore de imagens ou videos | Colecao publica MediaStore de imagens ou videos |
| Nome | MediaStore TITLE | DISPLAY_NAME |
| Diretorio | Diretorio padrao da colecao | Pictures/AppCamera ou Movies/AppCamera via RELATIVE_PATH |
| URI compartilhada com a camera | content:// com concessoes temporarias de leitura/escrita | content:// com concessoes temporarias de leitura/escrita |
| Permissao legada | WRITE_EXTERNAL_STORAGE necessaria para inserir | Sem permissao de armazenamento para linha propria |
---

</details>

## 🔄 Fluxos do Sistema

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### Fluxo de Permissao e Captura

1. A pessoa escolhe foto ou video.
2. Na API 24-28, MainActivity solicita armazenamento legado e preserva a acao; na API 29+, nao pede permissao de armazenamento.
3. Apos a concessao, o app insere uma linha MediaStore e recebe uma URI content://.
4. O Intent de captura recebe EXTRA_OUTPUT, ClipData e concessoes temporarias da URI.
5. O resultado concluido exibe a foto ou reproduz o video. Cancelamento ou falha ao abrir remove a linha sem uso.

API 24-28 e API 29+ usam URI content:// do MediaStore. API 29+ tambem define RELATIVE_PATH.

</details>

## 🔐 Segurança

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### Controles Implementados

| Controle | Implementação | Efeito |
|----------|---------------|--------|
| Modelo de permissao em runtime | ContextCompat.checkSelfPermission + ActivityResultContracts.RequestMultiplePermissions | Sensores delegados ao app de camera; apenas armazenamento legado e solicitado quando necessario |
| 🚦 **Portão fail-closed** | Toda guarda retorna antes do despacho da Intent | Permissão ausente aborta a operação em vez de degradá-la |
| 🗄️ **Armazenamento escopado** | Inserções no MediaStore na API 29+ | O app nunca detém acesso amplo ao sistema de arquivos no Android moderno |
| 🏷️ **Registros com dono** | `OWNER_PACKAGE_NAME` definido implicitamente na inserção | Somente o AppCamera pode modificar ou excluir suas próprias linhas sem consentimento extra |
| 🌐 **Sem permissão de rede** | `INTERNET` ausente do manifesto | O AppCamera não tem código de rede; o app externo de câmera e os serviços de backup/galeria ficam fora dessa garantia |
| 📵 **Sem SDK de terceiros** | Conjunto de dependências limitado a AndroidX + Material | Nenhuma saída de dados para analytics, anúncios ou relatórios de falha |
| 🧾 **Política de backup declarada** | `backup_rules.xml`, `data_extraction_rules.xml` | Controle explícito sobre o que o Auto Backup e a transferência podem copiar |
| ✅ **Validação de resultado** | `if (res != RESULT_OK) return;` | Resultados malformados ou cancelados não conseguem alterar o estado da UI |
| 🔒 **Captura delegada** | A câmera do sistema é dona da sessão do sensor | O AppCamera nunca mantém um handle de câmera aberto que possa vazar |

### Limitações de Segurança Conhecidas

> [!WARNING]
> Os itens a seguir são inerentes ao design atual e devem ser compreendidos antes de qualquer reuso em contexto de produção.

| Limitacao | Risco | Tratamento atual |
|-----------|-------|------------------|
| Midia em colecoes publicas | Outros apps com acesso a midia podem ler as capturas. | Comportamento esperado para compartilhar com a galeria; use armazenamento privado se houver requisito de sigilo. |
| Sem criptografia em repouso | As capturas ficam como arquivos JPEG/MP4 comuns. | Este app de exemplo nao define requisito para midia sensivel. |
| Negacao permanente sem tratamento distinto | A negacao da permissao legada recebe a mesma resposta generica. | Adicionar explicacao e atalho para configuracoes se o fluxo API 24-28 for mantido. |
| Sem ciclo IS_PENDING | A linha MediaStore pode ficar visivel enquanto a camera externa grava. | Avaliar publicacao pendente depois de verificar compatibilidade com apps de camera. |
| Minificacao de release desativada | O bytecode de release nao e ofuscado. | Ativar R8 se a distribuicao exigir reducao/ofuscacao. |
| Câmera delegada e sincronização na nuvem | O app de câmera externo, a galeria ou um serviço de backup pode sincronizar a mídia pública conforme suas configurações. | O AppCamera não controla esses componentes; desative a sincronização se precisar de uso somente local. |
---

</details>

## 🚀 Instalação & Execução

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### Pré-requisitos

```bash
# Java Development Kit 11 ou superior
java -version        # esperado 11+

# Android SDK Platform 35 + Build-Tools
# Instale pelo Android Studio > SDK Manager, ou pela CLI sdkmanager:
sdkmanager "platforms;android-35" "build-tools;35.0.0" "platform-tools"

# Um dispositivo físico (recomendado — emuladores têm suporte de câmera limitado)
# com depuração USB habilitada, ou um emulador com câmera virtual configurada.
adb devices          # confirme que o dispositivo está listado
```

Crie `local.properties` na raiz do projeto se o Android Studio ainda não o tiver feito:

```properties
sdk.dir=/caminho/absoluto/para/Android/Sdk
```

### Build

```bash
# Gerar o APK de debug
./gradlew assembleDebug
# Saída: app/build/outputs/apk/debug/app-debug.apk

# Gerar o APK de release (sem assinatura por padrão)
./gradlew assembleRelease

# Limpar todos os artefatos de build
./gradlew clean

# Verificação completa: compilação + lint + testes unitários
./gradlew build
```

### Execução

```bash
# Compilar e instalar no dispositivo conectado em um único passo
./gradlew installDebug

# Iniciar a activity principal
adb shell am start -n com.example.appcamera/.MainActivity

# Ou simplesmente pressione ▶ Run no Android Studio.
```

**Uso no aplicativo**

1. Abra o **AppCamera**.
2. Pressione **Capturar Foto** → permita que o app de câmera do sistema solicite permissões próprias se necessário → a câmera do sistema abre.
3. Tire a foto e confirme → a imagem aparece no cartão de pré-visualização.
4. Pressione **Gravar Vídeo** → permita que o app de câmera do sistema solicite permissões próprias se necessário → o gravador abre.
5. Grave (para automaticamente em 60 s) e confirme → o vídeo é reproduzido no cartão.
6. Abra a galeria do dispositivo e inspecione `Pictures/AppCamera` e `Movies/AppCamera`.

### Alvos do Gradle

| Alvo | Finalidade |
|------|------------|
| `./gradlew tasks` | Listar todas as tarefas disponíveis |
| `./gradlew assembleDebug` | Gerar o APK de debug |
| `./gradlew assembleRelease` | Gerar o APK de release |
| `./gradlew installDebug` | Compilar + instalar no dispositivo conectado |
| `./gradlew uninstallDebug` | Remover a build de debug do dispositivo |
| `./gradlew test` | Executar testes unitários locais na JVM |
| `./gradlew connectedAndroidTest` | Executar testes instrumentados em um dispositivo |
| `./gradlew lint` | Executar a análise estática do Android Lint |
| `./gradlew clean` | Excluir os diretórios `build/` |

### Configuração de Build

| Configuração | Valor | Declarada em |
|--------------|-------|--------------|
| `namespace` | `com.example.appcamera` | `app/build.gradle.kts` |
| `applicationId` | `com.example.appcamera` | `app/build.gradle.kts` |
| `compileSdk` | `35` | `app/build.gradle.kts` |
| `minSdk` | `24` | `app/build.gradle.kts` |
| `targetSdk` | `35` | `app/build.gradle.kts` |
| `versionCode` / `versionName` | `1` / `1.0` | `app/build.gradle.kts` |
| `sourceCompatibility` | `JavaVersion.VERSION_11` | `compileOptions` |
| `isMinifyEnabled` (release) | `false` | `buildTypes.release` |
| `testInstrumentationRunner` | `androidx.test.runner.AndroidJUnitRunner` | `defaultConfig` |

---

</details>

## 🧪 Testes Automatizados

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### Arquitetura de Testes

```mermaid
flowchart TB
    subgraph LOCAL["🖥️ Testes Unitários Locais — src/test"]
        U1["ExampleUnitTest.java\n─────────────\nExecuta na JVM\nSem framework Android\nMilissegundos por teste"]
    end
    subgraph INSTR["📱 Testes Instrumentados — src/androidTest"]
        I1["ExampleInstrumentedTest.java\n─────────────\nExecuta no dispositivo/emulador\nContext real disponível\nAsserções de UI com Espresso"]
    end
    subgraph RUNNER["⚙️ Execução"]
        R1["JUnit 4"]
        R2["AndroidJUnitRunner"]
        R3["Espresso Core"]
    end

    U1 --> R1
    I1 --> R2 --> R3

    style LOCAL fill:#1e3a5f,color:#fff
    style INSTR fill:#1a3a1a,color:#fff
    style RUNNER fill:#3a2a1a,color:#fff
```

| Conjunto de fontes | Localização | Runtime | Dependência |
|--------------------|-------------|---------|-------------|
| Unitário | `app/src/test/java/com/example/appcamera/` | JVM local | `junit:junit:4` |
| Instrumentado | `app/src/androidTest/java/com/example/appcamera/` | Dispositivo / emulador | `androidx.test.ext:junit`, `androidx.test.espresso:espresso-core` |

### Executando os Testes

```bash
# Testes unitários locais na JVM — não requer dispositivo
./gradlew test

# Testes instrumentados — requer dispositivo conectado ou emulador em execução
./gradlew connectedAndroidTest

# Relatórios HTML
# Unitário:      app/build/reports/tests/testDebugUnitTest/index.html
# Instrumentado: app/build/reports/androidTests/connected/index.html
```

### Checklist Manual de Aceitação

| # | Cenário | Resultado esperado |
|---|---------|--------------------|
| 1 | Primeira abertura, tocar em foto | A camera do sistema abre; AppCamera nao solicita CAMERA |
| 2 | Conceder permissoes se o app de camera do sistema solicitar | Camera do sistema em tela cheia |
| 3 | Tirar foto → confirmar | Cartão de preview mostra a imagem, toast *Foto salva!* |
| 4 | Abrir a galeria | Arquivo presente em `Pictures/AppCamera` |
| 5 | Tocar em video | Gravador do sistema abre; AppCamera nao solicita RECORD_AUDIO |
| 6 | Gravar 5 s → confirmar | Vídeo reproduz automaticamente no cartão, toast *Vídeo salvo!* |
| 7 | Gravar além de 60 s | A gravação para automaticamente no limite |
| 8 | Cancelar uma captura | A pré-visualização anterior permanece inalterada, sem toast |
| 9 | Negar armazenamento legado na API 24-28 | Aparece uma mensagem e a captura nao abre |
| 10 | Alternar o modo escuro do sistema | As cores invertem conforme `values-night/themes.xml` |
| 11 | Foto e depois vídeo | `ImageView` some, `VideoView` aparece |
| 12 | Girar o dispositivo | O app permanece utilizável (reset de estado é esperado) |

---

</details>

## 📊 Métricas & Monitoramento

<details>
<summary>▶️ <strong>Clique para expandir / recolher esta seção</strong></summary>

### Métricas da Base de Código

| Métrica | Valor |
|---------|-------|
| Arquivos-fonte Java | 1 de produção + 2 de teste |
| Linhas de Java (produção) | 161 |
| Activities | 1 |
| Arquivos de layout | 1 |
| Recursos drawable | 5 vetores |
| Variantes de tema | 2 (claro, noturno) |
| Permissões de runtime declaradas | 3 |
| Dependências diretas | 4 de implementação + 3 de teste |
| Ponto de maior complexidade | `checkPermissionsAndOpen` — 4 ramificações |

### Sinais de Runtime

| Sinal | Origem | Onde observar |
|-------|--------|---------------|
| Concessão/negação de permissão | `permission Activity Result callback` | Toast + `adb logcat` |
| Sucesso da captura | `Activity Result callback` com `RESULT_OK` | Toast + troca de preview |
| Cancelamento da captura | `Activity Result callback` com `RESULT_CANCELED` | Silencioso (sem mudança de estado) |
| Inserção no MediaStore | Retorno de `ContentResolver.insert` | `adb shell content query --uri content://media/external/images/media` |
| Ciclo de vida do app | Framework Android | `adb logcat -s ActivityManager` |

### Comandos ADB Úteis

```bash
# Acompanhar apenas os logs da aplicação
adb logcat --pid=$(adb shell pidof -s com.example.appcamera)

# Inspecionar as permissões concedidas no momento
adb shell dumpsys package com.example.appcamera | grep -A 20 "runtime permissions"

# Listar as fotos capturadas no dispositivo
adb shell ls -l /sdcard/Pictures/AppCamera/

# Listar os vídeos capturados no dispositivo
adb shell ls -l /sdcard/Movies/AppCamera/

# Redefinir todas as permissões para o estado de primeira abertura
adb shell pm reset-permissions com.example.appcamera
```

### Canais de Resultado

| Canal | Callback | Significado |
|---|---|---|
| Permissao | `permissionLauncher` | Resultado da permissao legada de armazenamento na API 24-28. |
| Foto | `photoCaptureLauncher` | Resultado da Activity de captura de foto. |
| Video | `videoCaptureLauncher` | Resultado da Activity de captura de video. |

---

</details>

## Limitacoes Conhecidas

<details>
<summary>Clique para expandir / recolher esta secao</summary>

| Area | Estado atual |
|---|---|
| Testes da camera | Os testes atuais sao verificacoes basicas geradas; permissoes, captura, cancelamento e pre-visualizacao com o app externo ainda precisam de verificacao manual em dispositivo/emulador. |
| Textos da interface | Alguns rotulos e mensagens Toast continuam fixos em portugues, sem recursos de localizacao. |
| Otimizacao de release | A minificacao R8 esta desabilitada no build release. |
| Tamanho da Activity | Permissoes, armazenamento e pre-visualizacao ficam em uma Activity; e adequado as duas acoes atuais, mas deve ser dividido se os fluxos crescerem. |

A Activity Result API, a retomada da acao correta apos permissao, o salvamento de URI, o compartilhamento de URI MediaStore e a limpeza de cancelamentos estao implementados. A CI executa testes locais e Android Lint; nao inicia um app de camera externo.

</details>

---

<div align="center">

---

### 📸 AppCamera

*Delegue a captura, seja dono do destino*

[![Android](https://img.shields.io/badge/Feito%20com-Android%20SDK-3DDC84?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/)
[![Java](https://img.shields.io/badge/Escrito%20em-Java%2011-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Material](https://img.shields.io/badge/Design-Material%203-757575?style=flat-square&logo=materialdesign&logoColor=white)](https://m3.material.io/)
[![Escopado](https://img.shields.io/badge/Armazenamento-MediaStore%20Escopado-6DB33F?style=flat-square)](https://developer.android.com/training/data-storage/shared/media)
[![Offline](https://img.shields.io/badge/Rede-Zero%20Permissões-8B5CF6?style=flat-square)]()

<br/>

```
"A melhor câmera é a que está com você —
 e o melhor código de câmera é o que você não precisou escrever."
```

</div>
