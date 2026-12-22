# ATLAS AI para Android

Este directorio está reservado para el cliente Android nativo de ATLAS AI.

## Requisitos
- Android 14 (API 34) como objetivo inicial de compatibilidad.
- Kotlin y Android Gradle Plugin estable compatible con el entorno de compilación.
- Interfaz en español y marca ATLAS AI.
- Sin compras integradas ni bloqueo Premium de funciones propias.

## Implementación prevista
- Voz: Android SpeechRecognizer y TextToSpeech cuando estén disponibles en el dispositivo.
- Datos: almacenamiento local y permisos mínimos.
- Automatizaciones: usar APIs Android permitidas y solicitar consentimiento antes de actuar.
- IA: interfaz de proveedor desacoplada para permitir motor local o servicio gratuito; no incrustar API keys.
- Construcción: workflow de GitHub Actions para generar APK de depuración/instalable y publicar artefacto tras superar compilación y pruebas.

## Estado
Solo documentación inicial. Todavía no existe código Android ni APK compilada en este repositorio.


La aplicación Android inicial incluye interfaz ATLAS, entrada por texto, reconocimiento de voz del sistema, lectura de respuestas y notas locales. El APK se genera mediante GitHub Actions.
