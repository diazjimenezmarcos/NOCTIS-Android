# Entrega UD01 — NOCTIS 0.1 «Primera luz»

## Historias de usuario
- [x] H1.1 Preparación del proyecto Android y guía del entorno.
- [x] H1.2 Proyecto NOCTIS en Kotlin/XML, paquete propio y versión 0.1.
- [x] H1.3 Home con nombre, lema, tres accesos y recursos externalizados.
- [x] H1.4 Temporizador configurable, iniciar/pausar y eventos del ciclo de vida.
- [x] H1.5 Intent explícito con duración, resultado de actividad y enlace implícito.
- [x] H1.6 README, .gitignore, seis commits y tag v0.1.

## Criterios de aceptación
- [x] Tres actividades declaradas en el manifiesto.
- [x] La duración elegida en Home llega al temporizador.
- [x] La cuenta atrás no vuelve a cero al girar el móvil.
- [x] El tiempo continúa transcurriendo mientras la app está en segundo plano.
- [x] El resultado completado o cancelado vuelve a Home.
- [x] Historial Git con seis commits y etiqueta v0.1.

## Pruebas manuales y evidencias que debes generar
1. Ejecuta la app en el emulador y haz una captura de Home.
2. Entra en Mi noche y vuelve.
3. Selecciona 1 minuto, abre Adaptación ocular y comprueba que recibe 01:00.
4. Inicia, pausa y reanuda el temporizador.
5. Con el temporizador en marcha, gira el emulador y verifica que no se reinicia.
6. Envía la app a segundo plano unos segundos y vuelve; comprueba que el tiempo ha seguido avanzando.
7. Espera a que termine y verifica el resultado en Home.
8. Repite y cancela con «Volver a inicio»; verifica el resultado de cancelación.
9. Pulsa Acerca de y comprueba que se abre el navegador.
10. Filtra Logcat por `NOCTIS` y captura los eventos del ciclo de vida.
11. Captura `git log --oneline --decorate` y el repositorio en GitHub.

**Importante:** la configuración de tu SDK/emulador, la prueba real en tu equipo, las capturas y la publicación en tu cuenta de GitHub deben verificarse desde tu Android Studio. No se inventan evidencias de ejecución.
