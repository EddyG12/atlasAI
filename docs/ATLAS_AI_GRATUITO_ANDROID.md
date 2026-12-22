# ATLAS AI — plan de edición gratuita

## Objetivo
Renombrar la experiencia del asistente de Dino a **ATLAS AI** y preparar una edición Android compatible con Android 14. Esta rama conserva intacta la rama `main`.

## Regla de gratuidad
- Todas las funciones propias de ATLAS se ofrecerán sin muro de pago, suscripción ni bloqueo artificial "Premium".
- No se incluirán compras dentro de la aplicación ni pantallas que exijan pagar para desbloquear funciones creadas por este proyecto.
- Se usarán componentes gratuitos y de código abierto siempre que sea viable.
- No se eludirán licencias, suscripciones, límites de uso ni controles de acceso de servicios de terceros. Si un proveedor cobra, ATLAS deberá ofrecer una alternativa gratuita/local o indicar claramente la limitación.

## Funciones objetivo para Android
1. Chat y comandos en español.
2. Entrada de voz y lectura de respuestas con los servicios de voz disponibles en Android.
3. Automatizaciones del dispositivo solo después de que el usuario conceda permisos explícitos.
4. Notificaciones, recordatorios, notas y temporizadores.
5. Preferencias y datos almacenados localmente.
6. Motor de IA configurable: priorizar un modelo local o proveedor con nivel gratuito; no exigir una clave de OpenAI ni incluir claves secretas en la APK.
7. Modo sin conexión para las funciones que puedan ejecutarse localmente.

## Criterios de aceptación
- Nombre visible, textos, identificador de aplicación e icono de Android muestran ATLAS AI.
- Las funciones propias no están bloqueadas por una categoría Premium.
- La APK se compila para Android 14 y se prueba antes de compartirla.
- Se documentan los permisos y las funciones que requieren conexión.
- Ninguna credencial privada se guarda en el repositorio ni se incrusta en la APK.

## Estado inicial
El repositorio actual contiene carpetas de escritorio para macOS y Windows. No se encontró una estructura Android/Gradle en la rama principal. Por tanto, la APK Android debe implementarse como un módulo nuevo; no se debe afirmar que ya existe o está lista hasta compilarla y probarla.
