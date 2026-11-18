# NOCTIS 0.1 — Primera luz

Aplicación Android de ciencia ciudadana para aprender sobre el cielo nocturno y la contaminación lumínica.

## Requisitos
- Android Studio actualizado, Android SDK 36 y JDK 17 (JDK integrado de Android Studio).
- Emulador Android o dispositivo físico con depuración USB.
- Git.

## Abrir y ejecutar
1. Descomprime el proyecto.
2. Abre la carpeta `NOCTIS_UD01_Completo` desde Android Studio.
3. Espera a que termine la sincronización de Gradle.
4. Selecciona un emulador o dispositivo y pulsa **Run**.

## Configuración
- Nombre: NOCTIS; paquete: `com.example.noctis`.
- Kotlin + interfaces XML; mínimo Android 8.0 (API 26).
- Versión 0.1, `versionCode` 1.

## Funcionalidades UD01
- Home con Mi noche, Adaptación ocular y Acerca de.
- Tres actividades declaradas: `HomeActivity`, `MiNocheActivity` y `AdaptacionOcularActivity`.
- Temporizador configurable entre 1 y 30 minutos, con iniciar y pausar.
- El temporizador mantiene la cuenta atrás al girar el dispositivo y al pasar la app a segundo plano.
- Home envía la duración mediante Intent y recibe `RESULT_OK` o `RESULT_CANCELED`.
- Acerca de abre GitHub mediante `Intent.ACTION_VIEW`.
- Eventos del ciclo de vida registrados en Logcat con la etiqueta `NOCTIS`.

## Git
Este repositorio contiene seis commits (H1.1–H1.6) y la etiqueta anotada `v0.1`. Para subirlo a GitHub consulta `docs/GIT_GITHUB.md`.

## Autoría
Añade tu nombre y apellidos antes de entregar.
