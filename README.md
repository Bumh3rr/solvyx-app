<div align="center">

<img src="docs/readme/logo.png" alt="Solvyx" width="140" />

# Solvyx

**Tu mente, tu red, tu libertad.**

App Android de **reducción de riesgos y acompañamiento emocional** para jóvenes de 15 a 24 años que consumen alcohol, vape, cristal o tabaco. Incluye a **Berto**, un compañero que escucha sin juzgar, y funciona incluso **sin internet**.

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?logo=firebase&logoColor=black)
![Room](https://img.shields.io/badge/Room-offline-3DDC84)
![Hilt](https://img.shields.io/badge/Hilt-DI-34A853)
![Android](https://img.shields.io/badge/Android-24%2B-3DDC84?logo=android&logoColor=white)

<img src="docs/readme/berto_tranquilo.png" width="80" />
<img src="docs/readme/berto_celebrando.png" width="80" />
<img src="docs/readme/berto_preocupado.png" width="80" />
<img src="docs/readme/berto_crisis.png" width="80" />

</div>

---

## ¿Qué es Solvyx?

Solvyx nació para **InnovaTec 2026** y está pensada para jóvenes de Chilpancingo, Guerrero. No busca regañar ni prohibir. Su objetivo es que la persona **entienda su consumo, cuide su estado emocional y tenga ayuda a la mano en un momento de crisis**:

- **Diagnóstico ASSIST** (prueba de la OMS) para conocer el nivel de riesgo por sustancia.
- **Bitácora diaria** de estado de ánimo y consumo.
- **Berto**, un chatbot que responde con árboles de decisión, por texto o por voz, y funciona sin internet.
- **Guías de primeros auxilios** para ataques de pánico, craving intenso, consumo excesivo y crisis.
- **Botón SOS**, que manda un SMS a la red de apoyo de la persona, también sin internet.
- **Mi Plan**, **Mis Avances** y un **Directorio profesional** con servicios reales de Chilpancingo.

> **Sustancias que cubre:** alcohol, vape, cristal y tabaco.

---

## Pantallas

> Las capturas son de la versión de la **etapa local** (junio de 2026). Algunas pantallas cambiaron en versiones posteriores.

### Bienvenida
<table>
  <tr>
    <td align="center"><img src="docs/readme/onboarding_1.jpg" width="170" /><br /><sub>¡Hola, soy Berto!</sub></td>
    <td align="center"><img src="docs/readme/onboarding_2.jpg" width="170" /><br /><sub>Tu espacio seguro</sub></td>
    <td align="center"><img src="docs/readme/onboarding_3.jpg" width="170" /><br /><sub>Siempre aquí para ti</sub></td>
    <td align="center"><img src="docs/readme/onboarding_4.jpg" width="170" /><br /><sub>Sin internet, sin problema</sub></td>
  </tr>
</table>

### Cuenta
<table>
  <tr>
    <td align="center"><img src="docs/readme/login.jpg" width="170" /><br /><sub>Iniciar sesión</sub></td>
    <td align="center"><img src="docs/readme/registro.jpg" width="170" /><br /><sub>Crear cuenta</sub></td>
    <td align="center"><img src="docs/readme/recuperar.jpg" width="170" /><br /><sub>Recuperar contraseña</sub></td>
    <td align="center"><img src="docs/readme/red_apoyo.jpg" width="170" /><br /><sub>Red de apoyo (contactos SOS)</sub></td>
  </tr>
</table>

### Diagnóstico ASSIST (OMS)
La persona elige las sustancias que consume y responde las preguntas del cuestionario. Con el puntaje, la app le asigna un nivel de riesgo (**bajo** de 0 a 10, **moderado** de 11 a 26, **alto** de 27 en adelante) y le sugiere acciones según ese nivel.

<table>
  <tr>
    <td align="center"><img src="docs/readme/assist_sustancias.jpg" width="170" /><br /><sub>Selección de sustancias</sub></td>
    <td align="center"><img src="docs/readme/assist_preguntas.jpg" width="170" /><br /><sub>Preguntas</sub></td>
    <td align="center"><img src="docs/readme/assist_resultado.jpg" width="170" /><br /><sub>Resultado y acciones</sub></td>
    <td align="center"><img src="docs/readme/assist_historial.jpg" width="170" /><br /><sub>Historial</sub></td>
  </tr>
</table>

### Inicio y navegación
Saludo de Berto, selector de emociones con sugerencias, herramientas rápidas y accesos directos. El botón **SOS** siempre está visible.

<table>
  <tr>
    <td align="center"><img src="docs/readme/inicio_1.jpg" width="170" /><br /><sub>Inicio</sub></td>
    <td align="center"><img src="docs/readme/inicio_2.jpg" width="170" /><br /><sub>¿Cómo te sientes hoy?</sub></td>
    <td align="center"><img src="docs/readme/inicio_3.jpg" width="170" /><br /><sub>Pendientes y racha</sub></td>
    <td align="center"><img src="docs/readme/drawer.jpg" width="170" /><br /><sub>Menú lateral</sub></td>
  </tr>
</table>

### Bitácora diaria
Registro del estado de ánimo, una nota corta y si hubo consumo (y de qué sustancia).

<table>
  <tr>
    <td align="center"><img src="docs/readme/bitacora_registro.jpg" width="170" /><br /><sub>Registro del día</sub></td>
    <td align="center"><img src="docs/readme/bitacora_sustancia.jpg" width="170" /><br /><sub>¿Qué sustancia?</sub></td>
    <td align="center"><img src="docs/readme/bitacora_exito.jpg" width="170" /><br /><sub>Registro guardado</sub></td>
    <td align="center"><img src="docs/readme/bitacora_historial.jpg" width="170" /><br /><sub>Historial</sub></td>
  </tr>
</table>

### Berto, el chatbot
Conversa con árboles de decisión que funcionan sin conexión. Se puede usar por voz (reconocimiento de voz y texto a voz en español), y detecta palabras de riesgo para ofrecer el botón SOS.

<table>
  <tr>
    <td align="center"><img src="docs/readme/berto_1.jpg" width="170" /><br /><sub>Temas de conversación</sub></td>
    <td align="center"><img src="docs/readme/berto_2.jpg" width="170" /><br /><sub>Respuestas rápidas</sub></td>
    <td align="center"><img src="docs/readme/berto_info.jpg" width="170" /><br /><sub>¿Qué puede hacer Berto?</sub></td>
    <td align="center"><img src="docs/readme/berto_sos.jpg" width="170" /><br /><sub>Aviso a la red de apoyo</sub></td>
  </tr>
</table>

### Primeros auxilios
Guías para el momento difícil, sin necesidad de internet: **estoy en crisis**, **ansiedad y pánico**, **craving intenso** y **consumí de más** (con señales de alerta por sustancia y cuándo llamar al 911).

<table>
  <tr>
    <td align="center"><img src="docs/readme/guias_hub.jpg" width="170" /><br /><sub>Guías</sub></td>
    <td align="center"><img src="docs/readme/guias_crisis.jpg" width="170" /><br /><sub>Estoy en crisis</sub></td>
    <td align="center"><img src="docs/readme/guias_panico.jpg" width="170" /><br /><sub>Ansiedad y pánico</sub></td>
    <td align="center"><img src="docs/readme/guias_overuse.jpg" width="170" /><br /><sub>Consumí de más</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/readme/tecnica_inicio.jpg" width="170" /><br /><sub>Técnica 5-4-3-2-1</sub></td>
    <td align="center"><img src="docs/readme/tecnica_paso.jpg" width="170" /><br /><sub>Paso a paso por sentidos</sub></td>
    <td align="center"><img src="docs/readme/tecnica_fin.jpg" width="170" /><br /><sub>¡Lo lograste!</sub></td>
    <td></td>
  </tr>
</table>

### Botón SOS
Envía un SMS a los contactos de la red de apoyo **sin necesidad de internet**. Antes de mandarlo hay una cuenta regresiva para poder cancelar.

<table>
  <tr>
    <td align="center"><img src="docs/readme/sos_cuenta.jpg" width="170" /><br /><sub>Cuenta regresiva</sub></td>
    <td align="center"><img src="docs/readme/sos_enviada.jpg" width="170" /><br /><sub>Alerta enviada</sub></td>
  </tr>
</table>

### Mi Plan, Mis Avances, Directorio y Perfil
<table>
  <tr>
    <td align="center"><img src="docs/readme/plan.jpg" width="170" /><br /><sub>Plan de reducción</sub></td>
    <td align="center"><img src="docs/readme/avances.jpg" width="170" /><br /><sub>Días sin consumo y logros</sub></td>
    <td align="center"><img src="docs/readme/avances_compartir.jpg" width="170" /><br /><sub>Compartir progreso</sub></td>
    <td align="center"><img src="docs/readme/directorio.jpg" width="170" /><br /><sub>Directorio profesional</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/readme/directorio_detalle.jpg" width="170" /><br /><sub>Detalle de un centro</sub></td>
    <td align="center"><img src="docs/readme/perfil.jpg" width="170" /><br /><sub>Mi perfil</sub></td>
    <td></td>
    <td></td>
  </tr>
</table>

---

## Stack

| Capa | Tecnología |
|---|---|
| UI | Kotlin, Jetpack Compose, Material 3, Lottie, Rive (animaciones de Berto) |
| Arquitectura | MVVM, Hilt, Coroutines y Flow |
| Datos locales | Room y DataStore Preferences |
| Nube | Firebase Auth, Firestore, Remote Config y Crashlytics |
| Sin internet | SMS de emergencia con `SmsManager`, chatbot con árboles de decisión locales, TTS y STT en español |

**Android:** `minSdk 24`, `targetSdk 36`.

## Cómo correrlo

1. Abre el proyecto en **Android Studio** (JDK 17).
2. Coloca tu `google-services.json` de Firebase en `app/`.
3. Ejecuta la configuración `app` en un emulador o dispositivo.

---

## Líneas de ayuda

Si tú o alguien cercano está en crisis:

| Servicio | Número |
|---|---|
| Línea de la Vida (CONADIC) | **800 911 2000** |
| SAPTEL | **55 5259 8121** |
| Emergencias | **911** |
