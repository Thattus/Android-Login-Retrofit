# 📱 Android Login Retrofit (Arquitectura MVVM)

Un proyecto Android moderno y educativo desarrollado en Java que implementa un sistema de autenticación de inicio de sesión (Login) utilizando la arquitectura **MVVM (Model-View-ViewModel)** con **ViewModel** y **LiveData**, consumiendo la API REST de **ReqRes.in** mediante **Retrofit 2**.

---

## 🎯 Arquitectura MVVM (Model - View - ViewModel)

El proyecto sigue las recomendaciones oficiales de arquitectura de Android (Jetpack):

```text
  [ VISTA (UI) ]             [ VIEWMODEL ]              [ REPOSITORY ]            [ RETROFIT / API ]
  MainActivity   ──(login)──> AuthViewModel ──(login)──> AuthRepository ──(HTTP)─> https://reqres.in/
  (Activity/XML) <─(observe)─ LiveData                  Callback                 JSON Response
```

- **View (`MainActivity.java`)**: Se encarga únicamente de la interfaz de usuario. Observa los cambios de estado expuestos por el `AuthViewModel` a través de `LiveData` (`isLoading`, `tokenResult`, `errorMessage`).
- **ViewModel (`AuthViewModel.java`)**: Mantiene el estado de la UI y sobrevive a rotaciones de pantalla. Contiene la lógica de negocio y la validación de campos.
- **Repository (`AuthRepository.java`)**: Abstrae el origen de datos. Encapsula la llamada de red asíncrona mediante Retrofit 2.
- **Model (`LoginRequest`, `LoginResponse`)**: Definición de los objetos de transferencia de datos (DTO).

---

## 🌐 Consumo de API REST (`https://reqres.in/api/login`)

Utilizamos la API pública de **[ReqRes.in](https://reqres.in/)** para simular la autenticación de usuarios.

### 📩 Petición (Request)
- **URL**: `POST https://reqres.in/api/login`
- **Headers**: `Content-Type: application/json`
- **Cuerpo (Body JSON)**:
  ```json
  {
    "email": "eve.holt@reqres.in",
    "password": "cityslicka"
  }
  ```

### 📤 Respuesta Exitosa (`HTTP 200 OK`)
```json
{
  "token": "QpwL5tke4Pnpja7X4"
}
```

### 📤 Respuesta Fallida (`HTTP 400 Bad Request`)
- Si el usuario no existe en la base de datos de ReqRes o la contraseña está vacía:
```json
{
  "error": "Missing password"
}
```

---

## 🔐 Credenciales de Prueba para Test

Para probar el login con éxito, debes utilizar los correos registrados en **ReqRes.in**. 

> ⚠️ **Importante**: ReqRes **no verifica si la contraseña es correcta**, pero **exige obligatoriamente** que la contraseña no esté vacía y que el email sea uno de sus usuarios registrados.

| Campo | Valor Recomendado para Pruebas |
| :--- | :--- |
| **Email** | `eve.holt@reqres.in` |
| **Password** | `pistol` *(o cualquier texto no vacío, ej: `123456`)* |

### Otros correos de prueba válidos:
- `george.bluth@reqres.in`
- `janet.weaver@reqres.in`
- `emma.wong@reqres.in`

---

## 🛠️ Tecnologías Utilizadas

- **ViewModel & LiveData**: Componentes de Android Jetpack para arquitectura reactiva y desacoplada.
- **Retrofit 2**: Cliente HTTP para consumir servicios REST.
- **Gson**: Conversor de JSON a objetos Java.
- **View Binding**: Enlace seguro de vistas XML en tiempo de compilación.
- **Material Design 3**: Componentes de interfaz modernos (`TextInputLayout`, `MaterialButton`, `ProgressBar`).

---

## 📁 Estructura del Proyecto

```text
Android-Login-Retrofit/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/holamundologin/
│   │       │   ├── MainActivity.java          # Vista (UI): Observa LiveData y navega
│   │       │   ├── WelcomeActivity.java       # Pantalla de bienvenida
│   │       │   ├── viewmodel/
│   │       │   │   └── AuthViewModel.java     # ViewModel: Estado de la UI y lógica de login
│   │       │   └── data/
│   │       │       ├── ApiService.java        # Interfaz Retrofit
│   │       │       ├── AuthRepository.java    # Repositorio de red
│   │       │       ├── LoginRequest.java      # DTO de Petición
│   │       │       └── LoginResponse.java     # DTO de Respuesta
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   └── values/
│   │       └── AndroidManifest.xml
│   └── build.gradle
└── README.md
```

---

## 🚀 Cómo Ejecutar el Proyecto

1. Abrir **Android Studio** y seleccionar **Open** -> `Android-Login-Retrofit`.
2. Sincronizar Gradle (**Sync Project with Gradle Files**).
3. Ejecutar en un emulador o dispositivo físico (`Shift + F10`).
