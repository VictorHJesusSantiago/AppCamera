<div align="center">

**🌐 Choose Language / Selecione o Idioma / Elija el Idioma**

[![🇺🇸 English](https://img.shields.io/badge/🇺🇸%20English-README.md-005CA5?style=for-the-badge)](README.md)&nbsp;&nbsp;&nbsp;[![🇧🇷 Português](https://img.shields.io/badge/🇧🇷%20Português-README__PT.md-009C3B?style=for-the-badge)](README_PT.md)&nbsp;&nbsp;&nbsp;[![🇪🇸 Español](https://img.shields.io/badge/🇪🇸%20Español-Actual-C60B1E?style=for-the-badge)](README_ES.md)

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
            Aplicación Android Nativa de Captura de Foto y Vídeo
```

---

[![Android](https://img.shields.io/badge/Android-SDK%2024--35-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Java](https://img.shields.io/badge/Java-11-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)
[![Material](https://img.shields.io/badge/UI-Material%20Design%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)](https://m3.material.io/)
[![MediaStore](https://img.shields.io/badge/Almacenamiento-MediaStore%20con%20Ámbito-6DB33F?style=for-the-badge&logo=databricks&logoColor=white)](https://developer.android.com/training/data-storage/shared/media)
[![Licencia](https://img.shields.io/badge/Licencia-Educativa-8B5CF6?style=for-the-badge)]()
[![Estado](https://img.shields.io/badge/Estado-Estable-10B981?style=for-the-badge&logo=checkmarx&logoColor=white)]()

<br/>

> **Una aplicación Android nativa para capturar fotos y grabar vídeo**
> construida sobre delegación por Intent, permisos en tiempo de ejecución y almacenamiento con ámbito vía MediaStore.

<br/>

![Activities](https://img.shields.io/badge/Activities-1-3DDC84?style=flat-square)
![SDK Mínimo](https://img.shields.io/badge/SDK%20Mínimo-24%20(Nougat)-10B981?style=flat-square)
![SDK Objetivo](https://img.shields.io/badge/SDK%20Objetivo-35%20(Vanilla%20Ice%20Cream)-FF6B35?style=flat-square)
![Permisos](https://img.shields.io/badge/Permisos%20Runtime-1%20Heredado-8B5CF6?style=flat-square)
![Temas](https://img.shields.io/badge/Temas-Claro%20%2B%20Oscuro-FCC624?style=flat-square)

</div>

---

## 📑 Tabla de Contenidos

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

<table>
<tr>
<td valign="top" width="50%">

**🏗️ Sistema**
- [Visión General](#-visión-general)
- [Arquitectura del Sistema](#️-arquitectura-del-sistema)
- [Stack Tecnológico](#️-stack-tecnológico)
- [Patrones de Diseño](#-patrones-de-diseño-aplicados)
- [Estructura del Proyecto](#-estructura-del-proyecto)

**📦 Módulos**
- [MainActivity — Orquestador](#️-mainactivity--orquestador-principal)
- [Puerta de Permisos](#-puerta-de-permisos--autorización-en-runtime)
- [Captura de Foto](#-captura-de-foto--pipeline-de-imagen)
- [Captura de Vídeo](#-captura-de-vídeo--pipeline-de-grabación)
- [Vista Previa de Medios](#️-vista-previa-de-medios--superficie-de-reproducción)
- [Adaptador de Almacenamiento](#️-adaptador-de-almacenamiento--mediastore--heredado)
- [Tema y Recursos](#-tema-y-recursos--material-design-3)

</td>
<td valign="top" width="50%">

**💼 Negocio**
- [Reglas de Negocio](#-reglas-de-negocio)
- [Requisitos Funcionales](#-requisitos-funcionales)
- [Requisitos No Funcionales](#-requisitos-no-funcionales)

**📐 Diseño**
- [Modelo de Datos](#️-modelo-de-datos)
- [Flujos del Sistema](#-flujos-del-sistema)
- [Flujo de Captura de Foto](#flujo-de-captura-de-foto)
- [Flujo de Captura de Vídeo](#flujo-de-captura-de-vídeo)
- [Flujo de Permisos](#flujo-de-solicitud-de-permisos)

**🔐 Seguridad & Operación**
- [Seguridad](#-seguridad)
- [Instalación & Ejecución](#-instalación--ejecución)
- [Pruebas Automatizadas](#-pruebas-automatizadas)
- [Métricas & Monitoreo](#-métricas--monitoreo)
- [Limitaciones Conocidas](#limitaciones-conocidas)

</td>
</tr>
</table>

---

</details>

## 🌟 Visión General

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

**AppCamera** es una aplicación Android nativa escrita en **Java** que captura fotografías y graba vídeo delegando la operación a la aplicación de cámara del sistema mediante **Intents implícitos**, y luego persiste los medios resultantes en la galería pública utilizando la API **MediaStore**.

En vez de reimplementar una pila de camara, AppCamera delega la captura a la app de camara del sistema y controla el destino, el permiso heredado de almacenamiento en API 24-28 y la vista previa.

El resultado es una aplicación pequeña, con pocas dependencias, compatible desde **Android 7.0 (API 24) hasta Android 15 (API 35)** y correcta respecto a las reglas de **almacenamiento con ámbito** introducidas en Android 10 (API 29).

### 🎯 Objetivos del Sistema

| Objetivo | Descripción |
|----------|-------------|
| 📸 **Captura de Foto** | Capturar imágenes fijas a resolución plena vía `ACTION_IMAGE_CAPTURE` |
| 🎥 **Grabación de Vídeo** | Grabar vídeo con límite de 60 segundos y perfil de alta calidad vía `ACTION_VIDEO_CAPTURE` |
| Permisos en Runtime | WRITE_EXTERNAL_STORAGE heredado solo en API 24-28; sin solicitar CAMERA ni RECORD_AUDIO. |
| Almacenamiento | URI MediaStore content:// en API 24+; RELATIVE_PATH en API 29+ |
| 🖼️ **Vista Previa Inmediata** | Visualización en la app de la foto capturada (`ImageView`) o reproducción de la grabación (`VideoView`) |
| 🎨 **Material Design 3** | Componentes Material, fondo degradado, iconos adaptativos, temas claro y oscuro |
| 📁 **Integración con la Galería** | Medios escritos en `Pictures/AppCamera` y `Movies/AppCamera`, visibles para cualquier app de galería |
| 🧪 **Calidad** | Andamiaje de pruebas instrumentadas y unitarias con JUnit 4 y Espresso |

---

</details>

## 🏗️ Arquitectura del Sistema

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### Diagrama de Módulos

```mermaid
flowchart TB
    subgraph UI["📱  CAPA DE INTERFAZ"]
        direction LR
        LAYOUT["🪟 activity_main.xml\n─────────────\nConstraintLayout\nMaterialButton x2\nCardView | ImageView\nVideoView"]
        THEME["🎨 themes.xml\n─────────────\nMaterial3 DayNight\nbg_gradient.xml\ncolors.xml"]
    end

    subgraph ORCH["🏛️  ORQUESTADOR"]
        MAIN["MainActivity.java\n─────────────────────\n• Gestión del ciclo de vida\n• Enrutamiento de clics\n• Arbitraje de permisos\n• Despacho de resultados"]
    end

    subgraph CORE["⚙️  UNIDADES FUNCIONALES  (en la Activity)"]
        direction TB
        PERM["🔐 checkPermissionsAndOpen\nPuerta de Permisos\n────────────\nWRITE_EXTERNAL_STORAGE (API 24-28)"]
        PHOTO["📸 capturePhoto\nPipeline de Foto\n────────────\nACTION_IMAGE_CAPTURE\nEXTRA_OUTPUT\nJPEG · nombre por timestamp"]
        VIDEO["🎥 captureVideo\nPipeline de Vídeo\n────────────\nACTION_VIDEO_CAPTURE\nQUALITY=1 · límite 60s\nMP4 · nombre por timestamp"]
        RESULT["↩️ Activity Result callback\nDespachador de Resultado\n────────────\nGuarda RESULT_OK\nIntercambio de visibilidad\nRetroalimentación por Toast"]
    end

    subgraph SYS["🤖  SISTEMA ANDROID"]
        direction LR
        CAMAPP["📷 App de Cámara del Sistema\n─────────────\nResuelve el Intent implícito\nDueña de la UX de captura"]
        MSTORE[("🗄️ MediaStore\nAPI 29+\n─────────────\nImages.Media\nVideo.Media\nRELATIVE_PATH")]
        FILESYS[("📂 Almacenamiento Externo\nAPI 24-28\n─────────────\nMediaStore Images collection\nMediaStore Video collection\nMediaStore content URI")]
    end

    subgraph OUT["💾  SALIDA"]
        GALLERY["🖼️ Galería del Dispositivo\n──────────────────────\nPictures/AppCamera/*.jpg\nMovies/AppCamera/*.mp4"]
    end

    LAYOUT -->|"setOnClickListener"| MAIN
    THEME -.->|"estilos"| LAYOUT
    MAIN --> PERM
    PERM -->|"concedido"| PHOTO & VIDEO
    PHOTO -->|"ActivityResultLauncher"| CAMAPP
    VIDEO -->|"ActivityResultLauncher"| CAMAPP
    PHOTO -->|"insert()"| MSTORE
    VIDEO -->|"insert()"| MSTORE
    PHOTO -.->|"API < 29"| FILESYS
    VIDEO -.->|"API < 29"| FILESYS
    CAMAPP -->|"escribe en la Uri"| MSTORE & FILESYS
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

### Capas de la Arquitectura

```mermaid
flowchart LR
    subgraph L1["📱 Presentación"]
        A1["Layouts XML"]
        A2["Componentes Material"]
    end
    subgraph L2["🏛️ Aplicación"]
        B1["MainActivity\nCiclo de vida + Enrutamiento"]
    end
    subgraph L3["⚙️ Dominio"]
        C1["Reglas de Captura\nPermiso · Nomenclatura · Límites"]
    end
    subgraph L4["💾 Infraestructura"]
        D1["MediaStore\n(ContentResolver)"]
        D2["Sistema de Archivos\n(vía heredada)"]
    end

    L1 --> L2 --> L3 --> L4

    style L1 fill:#1565C0,color:#fff
    style L2 fill:#2E7D32,color:#fff
    style L3 fill:#6A1B9A,color:#fff
    style L4 fill:#BF360C,color:#fff
```

---

</details>

## 🛠️ Stack Tecnológico

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

<table>
<thead>
<tr>
<th>Capa</th>
<th>Tecnología</th>
<th>Versión</th>
<th>Finalidad</th>
</tr>
</thead>
<tbody>
<tr>
<td rowspan="2"><strong>🧠 Lenguaje</strong></td>
<td>Java</td>
<td>11</td>
<td>Lenguaje fuente de la aplicación (<code>sourceCompatibility</code> / <code>targetCompatibility</code>)</td>
</tr>
<tr>
<td>XML</td>
<td>—</td>
<td>Layouts, temas, colores, drawables, manifiesto</td>
</tr>
<tr>
<td rowspan="3"><strong>🤖 Plataforma</strong></td>
<td>Android SDK</td>
<td>compile 35</td>
<td>Objetivo de compilación (Android 15)</td>
</tr>
<tr>
<td>SDK Mínimo</td>
<td>24</td>
<td>Piso Android 7.0 Nougat</td>
</tr>
<tr>
<td>SDK Objetivo</td>
<td>35</td>
<td>Adhesión a los comportamientos de Android 15</td>
</tr>
<tr>
<td rowspan="4"><strong>🎨 Interfaz</strong></td>
<td>Material Components</td>
<td>Material 3</td>
<td><code>MaterialButton</code>, tematización, ripple, elevación</td>
</tr>
<tr>
<td>ConstraintLayout</td>
<td>más reciente</td>
<td>Jerarquía de layout plana y adaptable</td>
</tr>
<tr>
<td>CardView</td>
<td>AndroidX</td>
<td>Contenedor elevado de la vista previa</td>
</tr>
<tr>
<td>EdgeToEdge</td>
<td>androidx.activity</td>
<td>Insets de ventana inmersivos de borde a borde</td>
</tr>
<tr>
<td rowspan="3"><strong>💾 Almacenamiento</strong></td>
<td>MediaStore</td>
<td>API 29+</td>
<td>Inserciones con ámbito vía <code>ContentResolver</code></td>
</tr>
<tr>
<td>Environment / File</td>
<td>API 24–28</td>
<td>Escrituras heredadas en directorios públicos</td>
</tr>
<tr>
<td>ContentValues</td>
<td>—</td>
<td>Metadatos <code>DISPLAY_NAME</code>, <code>MIME_TYPE</code>, <code>RELATIVE_PATH</code></td>
</tr>
<tr>
<td rowspan="2"><strong>🔧 Build</strong></td>
<td>Gradle</td>
<td>Kotlin DSL</td>
<td><code>build.gradle.kts</code> + catálogo de versiones</td>
</tr>
<tr>
<td>Catálogo de Versiones</td>
<td><code>libs.versions.toml</code></td>
<td>Coordenadas de dependencias centralizadas</td>
</tr>
<tr>
<td rowspan="2"><strong>🧪 Pruebas</strong></td>
<td>JUnit</td>
<td>4</td>
<td>Pruebas unitarias locales (<code>src/test</code>)</td>
</tr>
<tr>
<td>Espresso + AndroidX Test</td>
<td>más reciente</td>
<td>Pruebas de UI instrumentadas (<code>src/androidTest</code>)</td>
</tr>
</tbody>
</table>

---

</details>

## 🎨 Patrones de Diseño Aplicados

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

| Patrón | Dónde | Justificación |
|--------|-------|---------------|
| 🎯 **Delegación** | `capturePhoto()` / `captureVideo()` | La captura se delega a la app de cámara del sistema en vez de reimplementarse |
| 🧭 **Facade** | `checkPermissionsAndOpen(boolean)` | Un único punto de entrada oculta verificaciones, ramificación por SDK y construcción del Intent |
| Metadatos MediaStore | `DISPLAY_NAME` y `RELATIVE_PATH` en API 29+; `TITLE` en API 24-28 | Ambas rutas usan URI `content://` |
| 👂 **Observer / Callback** | `setOnClickListener`, `Activity Result callback`, `permission Activity Result callback` | Reacción orientada a eventos de UI y del sistema |
| 🚦 **Guard Clause** | Puerta de permisos, `if (res != RESULT_OK) return;` | La salida temprana mantiene el camino feliz plano y legible |
| Registro de Constantes | `permissionLauncher`, `photoCaptureLauncher`, `videoCaptureLauncher` | Launchers de Activity Result, sin codigos enteros |
| 🔄 **Alternancia de Estado** | Intercambio de visibilidad `ImageView` / `VideoView` | Un único espacio de vista previa alterna entre dos tipos de medios |
| 🧱 **Recurso-Plantilla** | `themes.xml` + `values-night/themes.xml` | El mismo nombre de tema se resuelve distinto según la apariencia del sistema |

---

</details>

## 📁 Estructura del Proyecto

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

```
AppCamera/
│
├── 📄 build.gradle.kts                  # Script de build raíz (declaración de plugins)
├── 📄 settings.gradle.kts               # Inclusión de módulos + configuración de repositorios
├── 📄 gradle.properties                 # Argumentos de la JVM, flags AndroidX
├── 📄 local.properties                  # Ruta local del SDK (no versionada)
├── 📄 gradlew / gradlew.bat             # Lanzadores del Gradle Wrapper
│
├── 📂 gradle/
│   ├── 📄 libs.versions.toml            # Catálogo de versiones — fuente única de verdad
│   └── 📂 wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties    # Distribución Gradle fijada
│
├── 📂 app/
│   ├── 📄 build.gradle.kts              # Build del módulo: SDKs, buildTypes, dependencias
│   ├── 📄 proguard-rules.pro            # Reglas de retención R8/ProGuard (release)
│   │
│   └── 📂 src/
│       ├── 📂 main/
│       │   ├── 📄 AndroidManifest.xml    # Permisos, features, registro de la Activity
│       │   │
│       │   ├── 📂 java/com/example/appcamera/
│       │   │   └── 📄 MainActivity.java  # ★ Toda la lógica de la aplicación (161 líneas)
│       │   │
│       │   └── 📂 res/
│       │       ├── 📂 layout/
│       │       │   └── activity_main.xml       # ConstraintLayout raíz + preview + botones
│       │       ├── 📂 drawable/
│       │       │   ├── bg_gradient.xml         # Fondo de ventana degradado
│       │       │   ├── ic_camera.xml           # Icono vectorial del botón de foto
│       │       │   ├── ic_videocam.xml         # Icono vectorial del botón de vídeo
│       │       │   ├── ic_launcher_background.xml
│       │       │   └── ic_launcher_foreground.xml
│       │       ├── 📂 mipmap-anydpi-v26/
│       │       │   ├── ic_launcher.xml         # Icono adaptativo (API 26+)
│       │       │   └── ic_launcher_round.xml
│       │       ├── 📂 mipmap-{m,h,xh,xxh,xxxh}dpi/
│       │       │   └── ic_launcher*.webp       # Iconos ráster por densidad
│       │       ├── 📂 values/
│       │       │   ├── colors.xml              # Tokens de paleta
│       │       │   ├── strings.xml             # Cadenas de UI externalizadas
│       │       │   └── themes.xml              # Tema claro (Material 3)
│       │       ├── 📂 values-night/
│       │       │   └── themes.xml              # Sobrescritura del tema oscuro
│       │       └── 📂 xml/
│       │           ├── backup_rules.xml        # Reglas de inclusión de Auto Backup
│       │           └── data_extraction_rules.xml # Reglas de transferencia (API 31+)
│       │
│       ├── 📂 test/java/com/example/appcamera/
│       │   └── ExampleUnitTest.java      # Prueba unitaria local en la JVM
│       │
│       └── 📂 androidTest/java/com/example/appcamera/
│           └── ExampleInstrumentedTest.java  # Prueba instrumentada en el dispositivo
│
├── 📄 README.md                          # 🇺🇸 Inglés (principal)
├── 📄 README_PT.md                       # 🇧🇷 Portugués
└── 📄 README_ES.md                       # 🇪🇸 Español
```

---

</details>

## 📦 Módulos del Sistema

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### MainActivity - Coordinador de Captura

MainActivity coordina permisos, Intents de camara, concesiones de URI y vista previa. La captura sigue delegandose a la camara del sistema.

| Responsabilidad | Implementacion actual |
|---|---|
| Resultado de permisos | ActivityResultLauncher<String[]>; la accion de foto/video se conserva mientras se solicita almacenamiento heredado en API 24-28. |
| Resultado de camara | Un ActivityResultLauncher<Intent> separado para foto y video. |
| Destino | Fila insertada en MediaStore en API 24+; API 29+ tambien define RELATIVE_PATH. |
| Acceso a URI | EXTRA_OUTPUT, ClipData y concesiones temporales de lectura/escritura para la app de camara. |
| Cancelacion/fallo | Se elimina la fila MediaStore sin uso; los fallos al abrir muestran un mensaje. |
| Recreacion | Las URI de salida y la accion pendiente se guardan en el estado de la Activity. |
| Bloqueo | Los dos botones se desactivan mientras se solicita el permiso o esta activa la camara externa. |
| Barras del sistema | Los insets edge-to-edge se aplican al layout raiz. |

### Puerta de Permisos - Autorizacion en Runtime

La captura se delega a la app de camara del sistema, por lo que AppCamera no solicita CAMERA ni RECORD_AUDIO. En API 24-28 solicita WRITE_EXTERNAL_STORAGE antes de insertar en la coleccion publica de MediaStore. En API 29+ usa la fila propia de MediaStore sin permiso de almacenamiento. La accion de foto o video se conserva mientras se solicita el permiso heredado.

| Permiso | Condicion |
|---|---|
| CAMERA / RECORD_AUDIO | No se declaran ni solicitan; la captura la realiza la app de camara del sistema. |
| WRITE_EXTERNAL_STORAGE | Se solicita en runtime solo en API 24-28. |

### Captura de Foto

capturePhoto() inserta una fila de imagen y envia ACTION_IMAGE_CAPTURE con la URI content:// en EXTRA_OUTPUT. API 29+ usa Pictures/AppCamera; API 24-28 usa la coleccion MediaStore heredada y un titulo. ClipData concede acceso temporal de lectura y escritura.

### Captura de Video

captureVideo() usa el mismo flujo MediaStore y concesion de URI con ACTION_VIDEO_CAPTURE, calidad alta y limite de 60 segundos. API 29+ usa Movies/AppCamera.

### Vista Previa y Ciclo de Vida

El callback muestra la foto o inicia la reproduccion del video. La cancelacion elimina la fila pendiente. El estado de URI sobrevive a la recreacion de la Activity; la camara externa aun necesita verificacion manual.

### Adaptador de Almacenamiento

| Version Android | Destino | URI compartida |
|---|---|---|
| API 29+ | MediaStore con RELATIVE_PATH | content:// con concesiones temporales |
| API 24-28 | Coleccion publica MediaStore; permiso heredado | content:// con concesiones temporales |
### 🎨 Tema y Recursos — Material Design 3

| Recurso | Archivo | Rol |
|---------|---------|-----|
| Tema claro | `values/themes.xml` | Padre Material 3 DayNight, colores de marca |
| Tema oscuro | `values-night/themes.xml` | Sobrescrituras resueltas automáticamente por el sistema |
| Paleta | `values/colors.xml` | Tokens de color nombrados compartidos por ambos temas |
| Cadenas | `values/strings.xml` | Etiquetas externalizadas — listas para traducción |
| Fondo | `drawable/bg_gradient.xml` | Degradado vectorial aplicado al layout raíz |
| Iconos | `drawable/ic_camera.xml`, `ic_videocam.xml` | Glifos vectoriales de los botones, sensibles a tint |
| Launcher | `mipmap-anydpi-v26/ic_launcher.xml` | Icono adaptativo (capas de fondo + frente) |
| Política de backup | `xml/backup_rules.xml`, `xml/data_extraction_rules.xml` | Declara qué entra en Auto Backup / transferencia de dispositivo |

---

</details>

## 💼 Reglas de Negocio

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### 📸 Reglas de Captura

| # | Regla | Aplicación |
|---|-------|------------|
| RN-01 | La captura de foto se delega a la app de camara del sistema, sin solicitar CAMERA | ACTION_IMAGE_CAPTURE |
| RN-02 | La captura de video se delega a la app de camara del sistema, sin solicitar CAMERA ni RECORD_AUDIO | ACTION_VIDEO_CAPTURE |
| RN-03 | En API < 29, escribir también requiere `WRITE_EXTERNAL_STORAGE` | Tercera guarda, condicionada por SDK |
| RN-04 | La `Uri` de destino debe existir **antes** de despachar el Intent | `photoUri` / `videoUri` asignados en el mismo método |
| RN-05 | Las grabaciones de vídeo se limitan a 60 segundos | `EXTRA_DURATION_LIMIT = 60` |
| RN-06 | El vídeo se graba con el perfil de alta calidad | `EXTRA_VIDEO_QUALITY = 1` |
| RN-07 | Una captura cancelada o fallida no debe alterar la vista previa | `if (res != RESULT_OK) return;` |
| RN-08 | Las vistas previas de foto y vídeo son mutuamente excluyentes | Intercambio de visibilidad en `Activity Result callback` |

### 🏷️ Reglas de Nomenclatura de Archivos

| # | Regla | Detalle |
|---|-------|---------|
| RN-09 | Los nombres de archivo son marcas de tiempo en milisegundos de época | `System.currentTimeMillis()` |
| RN-10 | La extensión de foto es siempre `.jpg`, MIME `image/jpeg` | Fijado por el pipeline |
| RN-11 | La extensión de vídeo es siempre `.mp4`, MIME `video/mp4` | Fijado por el pipeline |
| RN-12 | Las fotos residen en `Pictures/AppCamera` | Vía `RELATIVE_PATH` o carpeta física |
| RN-13 | Los vídeos residen en `Movies/AppCamera` | Vía `RELATIVE_PATH` o carpeta física |
| RN-14 | La colisión se evita por tiempo monótono, no por contador | Dos capturas en el mismo milisegundo se consideran improbables |

### 🔐 Reglas de Denegación de Permiso

| # | Regla | Comportamiento |
|---|-------|----------------|
| RN-15 | La denegacion del permiso de almacenamiento heredado muestra un mensaje | Toast |
| RN-16 | La denegación aborta el intento de captura | No se despacha ningún Intent |
| RN-17 | El usuario puede reintentar simplemente pulsando el botón otra vez | La puerta se reevalúa en cada clic |

---

</details>

## ✅ Requisitos Funcionales

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

| ID | Requisito | Prioridad | Estado |
|----|-----------|-----------|--------|
| **RF-01** | El sistema debe presentar una pantalla principal con botón de foto y botón de vídeo | 🔴 Alta | ✅ Implementado |
| **RF-02** | Delegar la captura de foto a ACTION_IMAGE_CAPTURE sin solicitar CAMERA | Alta | Implementado |
| **RF-03** | Delegar la captura de video a ACTION_VIDEO_CAPTURE sin solicitar RECORD_AUDIO | Alta | Implementado |
| **RF-04** | El sistema debe solicitar `WRITE_EXTERNAL_STORAGE` en niveles de API inferiores a 29 | 🟡 Media | ✅ Implementado |
| **RF-05** | El sistema debe abrir la aplicación de cámara del dispositivo para captura fija | 🔴 Alta | ✅ Implementado |
| **RF-06** | El sistema debe abrir el grabador del dispositivo para captura de vídeo | 🔴 Alta | ✅ Implementado |
| **RF-07** | El sistema debe persistir las fotos en `Pictures/AppCamera` | 🔴 Alta | ✅ Implementado |
| **RF-08** | El sistema debe persistir los vídeos en `Movies/AppCamera` | 🔴 Alta | ✅ Implementado |
| **RF-09** | El sistema debe nombrar cada archivo con una marca de tiempo en milisegundos | 🟡 Media | ✅ Implementado |
| **RF-10** | El sistema debe mostrar la foto capturada dentro de la app inmediatamente | 🔴 Alta | ✅ Implementado |
| **RF-11** | El sistema debe reproducir automáticamente el vídeo grabado dentro de la app | 🔴 Alta | ✅ Implementado |
| **RF-12** | El sistema debe ocultar la vista de previsualización inactiva | 🟢 Baja | ✅ Implementado |
| **RF-13** | El sistema debe limitar las grabaciones a 60 segundos | 🟡 Media | ✅ Implementado |
| **RF-14** | El sistema debe solicitar el perfil de vídeo de alta calidad | 🟢 Baja | ✅ Implementado |
| **RF-15** | El sistema debe confirmar cada guardado exitoso con un toast | 🟢 Baja | ✅ Implementado |
| **RF-16** | El sistema debe notificar al usuario cuando se deniegue un permiso | 🟡 Media | ✅ Implementado |
| **RF-17** | El sistema debe ignorar los resultados cuyo código no sea `RESULT_OK` | 🟡 Media | ✅ Implementado |
| **RF-18** | El sistema debe renderizar de borde a borde bajo las barras de estado y navegación | 🟢 Baja | ✅ Implementado |
| **RF-19** | El sistema debe seguir la configuración clara/oscura del dispositivo | 🟢 Baja | ✅ Implementado |
| **RF-20** | El sistema debe exponer los medios capturados a aplicaciones de galería de terceros | 🔴 Alta | ✅ Implementado |

---

</details>

## ⚡ Requisitos No Funcionales

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

| ID | Categoría | Requisito | Meta |
|----|-----------|-----------|------|
| **RNF-01** | ⚡ Rendimiento | Arranque en frío hasta la pantalla principal interactiva | < 1,5 s en hardware de gama media |
| **RNF-02** | ⚡ Rendimiento | Pulsación del botón hasta la app de cámara visible | < 800 ms |
| **RNF-03** | 📦 Tamaño | Tamaño del APK instalado | < 5 MB (sin minificación) |
| **RNF-04** | 🧠 Memoria | Heap residente durante la vista previa | < 60 MB |
| **RNF-05** | 🔋 Batería | Sin servicio en segundo plano, sin wake lock | 0 de consumo en background |
| **RNF-06** | 📱 Compatibilidad | Rango de versiones de Android | API 24 → API 35 |
| **RNF-07** | 📱 Compatibilidad | Soporte de pantalla | Teléfono en vertical, adaptable por ConstraintLayout |
| **RNF-08** | 🎨 Usabilidad | Controles alcanzables con una mano | Botones anclados en la mitad inferior |
| **RNF-09** | 🎨 Usabilidad | Toda acción produce retroalimentación visible | Toast en éxito y en denegación |
| **RNF-10** | ♿ Accesibilidad | Todas las vistas accionables llevan content description | Meta de 100 % de cobertura |
| **RNF-11** | 🌍 Internacionalización | Cadenas de UI externalizadas en `strings.xml` | Listas para traducción |
| **RNF-12** | 🔒 Privacidad | No se declara permiso de red ni hay código de red propio | La cámara externa y los servicios de galería/copia pueden sincronizar los medios según su configuración. |
| **RNF-13** | 🔐 Privacidad | Sin analítica, sin telemetría, sin SDK de terceros | Cero recolección de datos |
| **RNF-14** | 🧱 Mantenibilidad | Lógica en un solo archivo, sin framework de arquitectura externo | < 200 líneas de Java |
| **RNF-15** | 🔧 Build | Builds reproducibles vía Gradle Wrapper + catálogo de versiones | Distribución fijada |
| **RNF-16** | 🧪 Testabilidad | Conjuntos de fuentes unitario e instrumentado presentes | JUnit 4 + Espresso |

---

</details>

## 🗄️ Modelo de Datos

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### Diagrama Entidad-Relación

```mermaid
erDiagram
    ESTADO_ACTIVITY ||--o| PHOTO_URI : "mantiene"
    ESTADO_ACTIVITY ||--o| VIDEO_URI : "mantiene"
    PHOTO_URI ||--|| MEDIASTORE_IMAGEN : "resuelve a"
    VIDEO_URI ||--|| MEDIASTORE_VIDEO : "resuelve a"
    MEDIASTORE_IMAGEN }o--|| DIR_PICTURES : "almacenado en"
    MEDIASTORE_VIDEO }o--|| DIR_MOVIES : "almacenado en"
    CONJUNTO_PERMISOS ||--o{ SOLICITUD_CAPTURA : "autoriza"
    SOLICITUD_CAPTURA ||--o| MEDIASTORE_IMAGEN : "produce"
    SOLICITUD_CAPTURA ||--o| MEDIASTORE_VIDEO : "produce"

    ESTADO_ACTIVITY {
        Uri photoUri "anulable, último destino de foto"
        Uri videoUri "anulable, último destino de vídeo"
        ImageView imageView "superficie de vista previa"
        VideoView videoView "superficie de reproducción"
    }

    CONJUNTO_PERMISOS {
        boolean WRITE_EXTERNAL_STORAGE "solo API 24-28"
    }

    SOLICITUD_CAPTURA {
        ActivityResultLauncher "canales de resultado de foto y video; sin codigo entero"
        string action "ACTION_IMAGE_CAPTURE | ACTION_VIDEO_CAPTURE"
        Uri extraOutput "destino entregado a la cámara"
        int videoQuality "1 = alta, solo vídeo"
        int durationLimit "60 segundos, solo vídeo"
    }

    MEDIASTORE_IMAGEN {
        string DISPLAY_NAME "epochMillis.jpg"
        string MIME_TYPE "image/jpeg"
        string RELATIVE_PATH "Pictures/AppCamera"
        long dateAdded "marca de inserción"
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

### Especificación del Registro en MediaStore

| Columna | Valor de foto | Valor de vídeo | Notas |
|---------|---------------|----------------|-------|
| `DISPLAY_NAME` | `<epochMillis>.jpg` | `<epochMillis>.mp4` | Definido por AppCamera |
| `MIME_TYPE` | `image/jpeg` | `video/mp4` | Definido por AppCamera |
| `RELATIVE_PATH` | `Pictures/AppCamera` | `Movies/AppCamera` | Definido por AppCamera (API 29+) |
| `_ID` | automático | automático | Asignado por MediaStore |
| `DATE_ADDED` | automático | automático | Asignado por MediaStore |
| `SIZE` | automático | automático | Escrito por la app de cámara |
| `WIDTH` / `HEIGHT` | automático | automático | Extraído por el media scanner |
| `DURATION` | — | automático | ≤ 60 000 ms |
| `OWNER_PACKAGE_NAME` | `com.example.appcamera` | `com.example.appcamera` | Concede derechos de borrado/actualización |

### Salida MediaStore (API 24-35)

| Propiedad | API 24-28 | API 29+ |
|----------|-----------|---------|
| Coleccion | Coleccion publica MediaStore de imagenes o videos | Coleccion publica MediaStore de imagenes o videos |
| Nombre | MediaStore TITLE | DISPLAY_NAME |
| Directorio | Directorio predeterminado de la coleccion | Pictures/AppCamera o Movies/AppCamera mediante RELATIVE_PATH |
| URI compartida con la camara | content:// con permisos temporales de lectura/escritura | content:// con permisos temporales de lectura/escritura |
| Permiso heredado | WRITE_EXTERNAL_STORAGE necesario para insertar | Sin permiso de almacenamiento para la fila propia |
---

</details>

## 🔄 Flujos del Sistema

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### Flujo de Permisos y Captura

1. La persona elige foto o video.
2. En API 24-28, MainActivity solicita almacenamiento heredado y conserva la accion; en API 29+ no pide permiso de almacenamiento.
3. Tras concederlos, la app inserta una fila MediaStore y recibe una URI content://.
4. El Intent de captura recibe EXTRA_OUTPUT, ClipData y concesiones temporales de la URI.
5. El resultado completado muestra la foto o reproduce el video. Cancelar o fallar al abrir elimina la fila sin uso.

API 24-28 y API 29+ usan URI content:// de MediaStore. API 29+ tambien define RELATIVE_PATH.

</details>

## 🔐 Seguridad

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### Controles Implementados

| Control | Implementación | Efecto |
|---------|----------------|--------|
| Modelo de permisos en runtime | ContextCompat.checkSelfPermission + ActivityResultContracts.RequestMultiplePermissions | Sensores delegados a la app de camara; solo se solicita almacenamiento heredado cuando es necesario |
| 🚦 **Puerta fail-closed** | Toda guarda retorna antes del despacho del Intent | Un permiso faltante aborta la operación en lugar de degradarla |
| Almacenamiento | URI MediaStore content:// en API 24+; RELATIVE_PATH en API 29+ |
| 🏷️ **Registros con dueño** | `OWNER_PACKAGE_NAME` definido implícitamente en la inserción | Solo AppCamera puede modificar o borrar sus propias filas sin consentimiento extra |
| 🌐 **Sin permiso de red** | `INTERNET` ausente del manifiesto | AppCamera no tiene código de red; la app de cámara externa y los servicios de copia/sincronización quedan fuera de esta garantía |
| 📵 **Sin SDK de terceros** | Conjunto de dependencias limitado a AndroidX + Material | Ninguna salida de datos hacia analítica, anuncios o reportes de fallos |
| 🧾 **Política de backup declarada** | `backup_rules.xml`, `data_extraction_rules.xml` | Control explícito sobre lo que Auto Backup y la transferencia pueden copiar |
| ✅ **Validación de resultado** | `if (res != RESULT_OK) return;` | Resultados malformados o cancelados no pueden alterar el estado de la UI |
| 🔒 **Captura delegada** | La cámara del sistema es dueña de la sesión del sensor | AppCamera nunca mantiene un handle de cámara abierto que pudiera filtrarse |

### Limitaciones de Seguridad Conocidas

> [!WARNING]
> Lo siguiente es inherente al diseño actual y debe comprenderse antes de reutilizarlo en un contexto de producción.

| Limitacion | Riesgo | Tratamiento actual |
|------------|--------|--------------------|
| Medios en colecciones publicas | Otras apps con acceso a medios pueden leer las capturas. | Es esperado para compartir con la galeria; use almacenamiento privado si se requiere confidencialidad. |
| Sin cifrado en reposo | Las capturas se guardan como archivos JPEG/MP4 normales. | Esta app de ejemplo no define requisitos para medios sensibles. |
| Denegacion permanente sin distincion | La denegacion del permiso heredado recibe la misma respuesta generica. | Anadir explicacion y acceso a ajustes si se mantiene el flujo API 24-28. |
| Sin ciclo IS_PENDING | La fila de MediaStore puede ser visible mientras escribe la camara externa. | Evaluar publicacion pendiente tras verificar compatibilidad con apps de camara. |
| Minificacion de release desactivada | El bytecode de release no esta ofuscado. | Activar R8 si la distribucion requiere reduccion/ofuscacion. |
| Cámara delegada y sincronización en la nube | La cámara externa, la galería o un servicio de copia puede sincronizar medios públicos según su configuración. | AppCamera no controla esos componentes; desactive su sincronización si requiere uso solo local. |
---

</details>

## 🚀 Instalación & Ejecución

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### Prerrequisitos

```bash
# Java Development Kit 11 o superior
java -version        # se espera 11+

# Android SDK Platform 35 + Build-Tools
# Instale mediante Android Studio > SDK Manager, o por la CLI sdkmanager:
sdkmanager "platforms;android-35" "build-tools;35.0.0" "platform-tools"

# Un dispositivo físico (recomendado — los emuladores tienen soporte de cámara limitado)
# con depuración USB habilitada, o un emulador con cámara virtual configurada.
adb devices          # confirme que el dispositivo aparece listado
```

Cree `local.properties` en la raíz del proyecto si Android Studio aún no lo ha hecho:

```properties
sdk.dir=/ruta/absoluta/a/Android/Sdk
```

### Build

```bash
# Ensamblar el APK de depuración
./gradlew assembleDebug
# Salida: app/build/outputs/apk/debug/app-debug.apk

# Ensamblar el APK de release (sin firmar por defecto)
./gradlew assembleRelease

# Limpiar todos los artefactos de build
./gradlew clean

# Verificación completa: compilación + lint + pruebas unitarias
./gradlew build
```

### Ejecución

```bash
# Compilar e instalar en el dispositivo conectado en un solo paso
./gradlew installDebug

# Lanzar la activity principal
adb shell am start -n com.example.appcamera/.MainActivity

# O simplemente pulse ▶ Run en Android Studio.
```

**Uso en la aplicación**

1. Abra **AppCamera**.
2. Pulse **Capturar Foto** → permita que la app de cámara del sistema solicite sus propios permisos si es necesario → se abre la cámara del sistema.
3. Tome la foto y confirme → la imagen aparece en la tarjeta de vista previa.
4. Pulse **Grabar Vídeo** → permita que la app de cámara del sistema solicite sus propios permisos si es necesario → se abre el grabador.
5. Grabe (se detiene automáticamente a los 60 s) y confirme → el vídeo se reproduce en la tarjeta.
6. Abra la galería del dispositivo e inspeccione `Pictures/AppCamera` y `Movies/AppCamera`.

### Objetivos de Gradle

| Objetivo | Finalidad |
|----------|-----------|
| `./gradlew tasks` | Listar todas las tareas disponibles |
| `./gradlew assembleDebug` | Construir el APK de depuración |
| `./gradlew assembleRelease` | Construir el APK de release |
| `./gradlew installDebug` | Compilar + instalar en el dispositivo conectado |
| `./gradlew uninstallDebug` | Eliminar la build de depuración del dispositivo |
| `./gradlew test` | Ejecutar pruebas unitarias locales en la JVM |
| `./gradlew connectedAndroidTest` | Ejecutar pruebas instrumentadas en un dispositivo |
| `./gradlew lint` | Ejecutar el análisis estático de Android Lint |
| `./gradlew clean` | Eliminar los directorios `build/` |

### Configuración de Build

| Ajuste | Valor | Declarado en |
|--------|-------|--------------|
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

## 🧪 Pruebas Automatizadas

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### Arquitectura de Pruebas

```mermaid
flowchart TB
    subgraph LOCAL["🖥️ Pruebas Unitarias Locales — src/test"]
        U1["ExampleUnitTest.java\n─────────────\nSe ejecuta en la JVM\nSin framework Android\nMilisegundos por prueba"]
    end
    subgraph INSTR["📱 Pruebas Instrumentadas — src/androidTest"]
        I1["ExampleInstrumentedTest.java\n─────────────\nSe ejecuta en dispositivo/emulador\nContext real disponible\nAserciones de UI con Espresso"]
    end
    subgraph RUNNER["⚙️ Ejecución"]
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

| Conjunto de fuentes | Ubicación | Runtime | Dependencia |
|---------------------|-----------|---------|-------------|
| Unitario | `app/src/test/java/com/example/appcamera/` | JVM local | `junit:junit:4` |
| Instrumentado | `app/src/androidTest/java/com/example/appcamera/` | Dispositivo / emulador | `androidx.test.ext:junit`, `androidx.test.espresso:espresso-core` |

### Ejecutando las Pruebas

```bash
# Pruebas unitarias locales en la JVM — no requiere dispositivo
./gradlew test

# Pruebas instrumentadas — requiere dispositivo conectado o emulador en ejecución
./gradlew connectedAndroidTest

# Informes HTML
# Unitario:      app/build/reports/tests/testDebugUnitTest/index.html
# Instrumentado: app/build/reports/androidTests/connected/index.html
```

### Lista de Verificación Manual de Aceptación

| # | Escenario | Resultado esperado |
|---|-----------|--------------------|
| 1 | Primer arranque, pulsar foto | Se abre la camara del sistema; AppCamera no solicita CAMERA |
| 2 | Conceder permisos si los solicita la camara del sistema | Camara del sistema en pantalla completa |
| 3 | Tomar foto → confirmar | La tarjeta de preview muestra la imagen, toast *Foto salva!* |
| 4 | Abrir la galería | Archivo presente en `Pictures/AppCamera` |
| 5 | Pulsar video | Se abre la grabadora del sistema; AppCamera no solicita RECORD_AUDIO |
| 6 | Grabar 5 s → confirmar | El vídeo se reproduce solo en la tarjeta, toast *Vídeo salvo!* |
| 7 | Grabar más de 60 s | La grabación se detiene automáticamente en el límite |
| 8 | Cancelar una captura | La vista previa anterior permanece sin cambios, sin toast |
| 9 | Denegar almacenamiento heredado en API 24-28 | Aparece un mensaje y la captura no se inicia |
| 10 | Alternar el modo oscuro del sistema | Los colores se invierten según `values-night/themes.xml` |
| 11 | Foto y luego vídeo | `ImageView` se oculta, `VideoView` aparece |
| 12 | Rotar el dispositivo | La app sigue siendo usable (el reinicio de estado es esperado) |

---

</details>

## 📊 Métricas & Monitorización

<details>
<summary>▶️ <strong>Haga clic para expandir / contraer esta sección</strong></summary>

### Métricas de la Base de Código

| Métrica | Valor |
|---------|-------|
| Archivos fuente Java | 1 de producción + 2 de prueba |
| Líneas de Java (producción) | 161 |
| Activities | 1 |
| Archivos de layout | 1 |
| Recursos drawable | 5 vectores |
| Variantes de tema | 2 (claro, nocturno) |
| Permisos de runtime declarados | 3 |
| Dependencias directas | 4 de implementación + 3 de prueba |
| Punto de mayor complejidad | `checkPermissionsAndOpen` — 4 ramificaciones |

### Señales de Runtime

| Señal | Origen | Dónde observar |
|-------|--------|----------------|
| Concesión/denegación de permiso | `permission Activity Result callback` | Toast + `adb logcat` |
| Éxito de la captura | `Activity Result callback` con `RESULT_OK` | Toast + intercambio de preview |
| Cancelación de la captura | `Activity Result callback` con `RESULT_CANCELED` | Silencioso (sin cambio de estado) |
| Inserción en MediaStore | Valor de retorno de `ContentResolver.insert` | `adb shell content query --uri content://media/external/images/media` |
| Ciclo de vida de la app | Framework Android | `adb logcat -s ActivityManager` |

### Comandos ADB Útiles

```bash
# Seguir únicamente los logs de la aplicación
adb logcat --pid=$(adb shell pidof -s com.example.appcamera)

# Inspeccionar los permisos concedidos actualmente
adb shell dumpsys package com.example.appcamera | grep -A 20 "runtime permissions"

# Listar las fotos capturadas en el dispositivo
adb shell ls -l /sdcard/Pictures/AppCamera/

# Listar los vídeos capturados en el dispositivo
adb shell ls -l /sdcard/Movies/AppCamera/

# Restablecer todos los permisos al estado de primer arranque
adb shell pm reset-permissions com.example.appcamera
```

### Canales de Resultado

| Canal | Callback | Significado |
|---|---|---|
| Permiso | `permissionLauncher` | Resultado del permiso heredado de almacenamiento en API 24-28. |
| Foto | `photoCaptureLauncher` | Resultado de la Activity de captura de foto. |
| Video | `videoCaptureLauncher` | Resultado de la Activity de captura de video. |

---

</details>

## Limitaciones Conocidas

<details>
<summary>Haga clic para expandir / contraer esta seccion</summary>

| Area | Estado actual |
|---|---|
| Pruebas de camara | Las pruebas actuales son verificaciones basicas generadas; permisos, captura, cancelacion y vista previa con la app externa aun requieren verificacion manual en dispositivo/emulador. |
| Textos de interfaz | Algunas etiquetas y mensajes Toast siguen en portugues, sin recursos de localizacion. |
| Optimizacion release | La minificacion R8 esta deshabilitada en el build release. |
| Tamano de Activity | Permisos, almacenamiento y vista previa viven en una Activity; es adecuado para las dos acciones actuales, pero conviene dividirlo si crecen los flujos. |

La Activity Result API, la reanudacion de la accion elegida tras los permisos, el guardado de URI, el uso de URI MediaStore y la limpieza de cancelaciones ya estan implementados. CI ejecuta pruebas locales y Android Lint; no inicia una app de camara externa.

</details>

---

<div align="center">

---

### 📸 AppCamera

*Delegue la captura, sea dueño del destino*

[![Android](https://img.shields.io/badge/Hecho%20con-Android%20SDK-3DDC84?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/)
[![Java](https://img.shields.io/badge/Escrito%20en-Java%2011-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Material](https://img.shields.io/badge/Diseño-Material%203-757575?style=flat-square&logo=materialdesign&logoColor=white)](https://m3.material.io/)
[![Ámbito](https://img.shields.io/badge/Almacenamiento-MediaStore%20con%20Ámbito-6DB33F?style=flat-square)](https://developer.android.com/training/data-storage/shared/media)
[![Offline](https://img.shields.io/badge/Red-Cero%20Permisos-8B5CF6?style=flat-square)]()

<br/>

```
"La mejor cámara es la que llevas contigo —
 y el mejor código de cámara es el que no tuviste que escribir."
```

</div>
