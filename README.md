# 📱 Hola Mundo Login - Proyecto Android Studio

Un proyecto Android moderno y educativo que implementa un sistema de inicio de sesión (Login) con **Material Design** y **View Binding**, diseñado para aprender los conceptos fundamentales de desarrollo Android.

---

## 🎯 Objetivo del Proyecto

Este proyecto sirve como una guía práctica y estructurada para aprender desarrollo Android. Implementa un flujo completo de autenticación local con:
- Validación de campos en tiempo real.
- Diseño accesible y moderno con **Material 3**.
- Navegación e intercambio de datos entre pantallas (`MainActivity` ➡️ `WelcomeActivity`).
- Animaciones de feedback visual (shake animation al fallar el login).

---

## 📋 Requisitos Prácticos

- **Android Studio**: Jellyfish (o posterior) / Hedgehog.
- **JDK**: Java 17 o superior.
- **Android SDK**: API 21 (Android 5.0 Lollipop) o superior (Target SDK 34).
- **Gradle**: 8.x.

---

## 🚀 Instalación y Ejecución

### 1. Clonar / Importar
Abre **Android Studio** y selecciona **Open**, luego navega a la carpeta del proyecto:
```text
C:\Users\saul_\Desktop\Study\Android\HolaMundoLogin
```

### 2. Sincronizar Gradle
Si es la primera vez que abres el proyecto, sincroniza las dependencias haciendo clic en **Sync Project with Gradle Files** (o se iniciará automáticamente).

### 3. Ejecutar la Aplicación
1. Conecta un dispositivo físico (con depuración USB activa) o inicia un Emulador Android.
2. Haz clic en el botón **Run** (▶️) o presiona `Shift + F10`.

---

## 🔐 Credenciales de Prueba

- **Usuario**: `admin`
- **Contraseña**: `1234`

---

## 🛠️ Tecnologías y Librerías Utilizadas

- **View Binding**: Para vincular vistas de manera segura sin `findViewById`.
- **Material Components (`com.google.android.material:material`)**: Vistas modernas como `TextInputLayout`, `TextInputEditText`, `MaterialButton` y `FloatingActionButton`.
- **ConstraintLayout**: Para maquetar interfaces complejas y adaptables sin anidación innecesaria.
- **CardView**: Para contenedores con sombra y bordes redondeados.
- **AppCompatActivity**: Compatibilidad con versiones anteriores de Android.

---

## 📁 Estructura del Proyecto

```text
HolaMundoLogin/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/holamundologin/
│   │       │   ├── MainActivity.java          # Pantalla de Login y validaciones
│   │       │   └── WelcomeActivity.java       # Pantalla de Bienvenida y Logout
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml      # Layout de Login (Material + ConstraintLayout)
│   │       │   │   └── activity_welcome.xml   # Layout de Bienvenida
│   │       │   ├── values/
│   │       │   │   ├── colors.xml             # Paleta de colores (Primary, Secondary, Background)
│   │       │   │   ├── strings.xml            # Textos y recursos traducibles
│   │       │   │   └── themes.xml             # Tema de la aplicación (MaterialComponents)
│   │       │   └── AndroidManifest.xml        # Declaración de actividades y configuración global
│   │       └── build.gradle                   # Dependencias y plugins del módulo :app
├── settings.gradle                             # Definición de repositorios y proyectos
└── README.md                                   # Documentación del proyecto
```

---

## 🛠️ Solución a Problemas Recientes de Compilación

### 1. Malformed XML Error (`SAXParseException: The markup in the document following the root element must be well-formed`)
- **Causa**: El archivo `activity_welcome.xml` (y `activity_main.xml`) contenía fragmentos de código XML duplicados/duplicidad de etiquetas al final del archivo.
- **Solución**: Se eliminaron las etiquetas huérfanas y se encapsuló toda la interfaz dentro de un único elemento raíz `<androidx.constraintlayout.widget.ConstraintLayout>`.

### 2. Clases no encontradas en el Layout (`ConstraintLayout`, `CardView`, `MaterialButton`)
- **Causa**: Faltaban las dependencias de AndroidX y Material en el archivo `app/build.gradle`.
- **Solución**: Se agregaron las siguientes dependencias y se sincronizó el proyecto:
  ```groovy
  dependencies {
      implementation 'androidx.appcompat:appcompat:1.6.1'
      implementation 'com.google.android.material:material:1.9.0'
      implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
      implementation 'androidx.cardview:cardview:1.0.0'
  }
  ```

### 3. Error de firma (`debug.keystore`)
- **Causa**: `app/build.gradle` intentaba cargar una clave de firma personalizada que no existía en el disco.
- **Solución**: Se removió el bloque `signingConfigs` personalizado para dejar que Gradle genere la clave debug automáticamente.

---

## 📚 Conceptos Destacados Aprendidos

1. **Ciclo de Vida de una Actividad**: Uso de `onCreate()` y liberación de recursos en `onDestroy()`.
2. **Navegación con Intents**: Transición entre `MainActivity` y `WelcomeActivity` pasando datos (`putExtra`).
3. **Manejo de Temas y Recursos**: Separación estricta de UI (XML) y lógica (Java), uso de `@color`, `@string` y `@style`.
4. **Validación de Formularios**: Uso de errores en `TextInputLayout` (`setError()`).
