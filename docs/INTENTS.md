# Comunicación entre actividades — H1.5

- Home abre `AdaptacionOcularActivity` mediante un Intent explícito.
- La duración elegida se envía con `putExtra(EXTRA_DURACION_MINUTOS, valor)`.
- Home registra el resultado con Activity Result API.
- La actividad devuelve `RESULT_OK` cuando finaliza el temporizador y `RESULT_CANCELED` cuando el usuario cancela.
- El botón Acerca de utiliza `Intent.ACTION_VIEW` para abrir una URL externa.
