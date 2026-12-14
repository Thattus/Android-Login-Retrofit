# 📱 Android Login Retrofit

Un proyecto Android moderno y educativo desarrollado en Java que implementa un sistema de autenticación de inicio de sesión (Login) consumiendo una API REST real mediante **Retrofit 2** y decorado con **Material Design 3** y **View Binding**.

---

## 🎯 Objetivo del Proyecto

Demostrar la arquitectura y flujo de una aplicación Android moderna para consumir APIs REST mediante:
- **Autenticación mediante backend simulado (ReqRes API)**.
- **Patrón Repository (`AuthRepository`)** para separar la lógica de red de la interfaz de usuario.
- **Peticiones HTTP asíncronas** con Retrofit 2 y conversión JSON automática con **Gson**.
- **Interfaz moderna** utilizando **Material Design 3**, `TextInputLayout`, `ConstraintLayout` y **View Binding**.
- **Manejo de estado de UI** (indicador de carga `ProgressBar`, deshabilitación de botones para evitar peticiones duplicadas y feedback de errores con `Toast`).
- **Navegación e intercambio de datos** (`Intent` con `putExtra`) entre `MainActivity` y `WelcomeActivity`.

---

## 📋 Requisitos Prácticos

- **Android Studio**: Jellyfish / Hedgehog o posterior.
- **JDK**: Java 17 o superior.
- **Android SDK**: API 21 (Android 5.0 Lollipop) o superior (Target SDK 34).
- **Gradle**: 8.2+.

---

## 🌐 Autenticación con ReqRes API (`https://reqres.in/`)

Este proyecto utiliza el servicio en línea **[ReqRes.in](https://reqres.in/)**, una API REST falsa hospedada que permite probar peticiones HTTP reales sin necesidad de montar un servidor propio.

### ¿Cómo funciona el flujo con ReqRes?
1. **Endpoint utilizado**: `POST https://reqres.in/api/login`
2. **Body enviado en JSON**:
   ```json
   {
     "email": "eve.holt@reqres.in",
     "password": "cityslicka"
   }
   ```
3. **Respuesta exitosa (`HTTP 200 OK`)**:
   ```json
   {
     "token": "QpwL5tke4Pnpja7X4"
   }
   ```
4. **Respuesta fallida (`HTTP 400 Bad Request`)**:
   - Si se omite la contraseña o el usuario no existe en la base de datos de ReqRes:
   ```json
   {
     "error": "Missing password"
   }
   ```

---

## 🔐 Credenciales de Prueba

Para realizar pruebas exitosas en la aplicación con **ReqRes**, debes utilizar cualquiera de los correos registrados en su servidor. **ReqRes no valida la clave**, pero exige que el campo de contraseña no esté vacío.

| Campo | Valor de Prueba Recomendado |
| :--- | :--- |
| **Email** | `eve.holt@reqres.in` *(o cualquier correo devuelto por `/api/users`)* |
| **Password** | `pistol` *(o cualquier texto no vacío, ej: `123456`)* |

### Otros correos válidos para probar:
- `george.bluth@reqres.in`
- `janet.weaver@reqres.in`
- `emma.wong@reqres.in`

---

## 🛠️ Tecnologías y Librerías Utilizadas

- **Retrofit 2 (`com.squareup.retrofit2:retrofit:2.9.0`)**: Cliente HTTP para Android e Java.
- **Gson Converter (`com.squareup.retrofit2:converter-gson:2.9.0`)**: Deserializador y serializador JSON a objetos Java.
- **View Binding**: Para interactuar con las vistas XML de forma segura en tiempo de compilación.
- **Material Components (`com.google.android.material:material`)**: Vistas modernas como `TextInputLayout`, `TextInputEditText`, `MaterialButton`.
- **ConstraintLayout**: Maquetación flexible y sin anidación.
- **CardView**: Contenedor para tarjetas de login con elevación y bordes redondeados.

---

## 📁 Estructura del Proyecto

```text
Android-Login-Retrofit/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/holamundologin/
│   │       │   ├── MainActivity.java          # Controlador de la pantalla de Login y manejo de UI
│   │       │   ├── WelcomeActivity.java       # Pantalla de bienvenida tras un login exitoso
│   │       │   └── data/
│   │       │       ├── ApiService.java        # Interfaz Retrofit definiendo los endpoints REST
│   │       │       ├── AuthRepository.java    # Repositorio de autenticación y llamadas asíncronas
│   │       │       ├── LoginRequest.java      # Modelo de datos para la petición (email, password)
│   │       │       └── LoginResponse.java     # Modelo de datos para la respuesta (token, error)
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml      # Layout de Login (Material + ConstraintLayout)
│   │       │   │   └── activity_welcome.xml   # Layout de Bienvenida
│   │       │   └── values/
│   │       │       ├── colors.xml             # Paleta de colores
│   │       │       ├── strings.xml            # Textos de la aplicación
│   │       │       └── themes.xml             # Tema principal (MaterialComponents)
│   │       └── AndroidManifest.xml            # Permisos de internet y registro de Activities
│   └── build.gradle                           # Dependencias y configuración del módulo :app
├── settings.gradle                             # Configuración del nombre del proyecto Gradle
└── README.md                                   # Documentación del proyecto
```

---

## 🚀 Instalación y Ejecución

1. **Clonar o abrir en Android Studio:**
   Selecciona **Open** y navega hasta la carpeta raíz `Android-Login-Retrofit`.
2. **Sincronizar Gradle:**
   Asegúrate de ejecutar **Sync Project with Gradle Files**.
3. **Ejecutar:**
   Conecta tu dispositivo físico o abre un emulador y presiona **Run** (`Shift + F10`).
