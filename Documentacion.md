# Guía de Implementación: Coroutines en Android

Este documento detalla los pasos seguidos para crear la aplicación de simulación de descarga.

## Paso 1: Configuración de dependencias
Se ha modificado el archivo `build.gradle` para incluir el soporte de Coroutines de Kotlin. Esto es esencial para poder usar `Dispatchers.IO` y `Dispatchers.Main`.

> 📸 **CAPTURA 1**: Muestra el archivo `app/build.gradle` con la línea de `kotlinx-coroutines-android`.

## Paso 2: Creación del Diseño (Layout)
En el archivo `activity_main.xml`, se ha diseñado una interfaz sencilla centrada:
- Un **TextView** para informar al usuario.
- Un **Button** para lanzar la acción.

> 📸 **CAPTURA 2**: Muestra la vista previa del diseño en Android Studio.

## Paso 3: Programación de la lógica (Coroutines)
En `MainActivity.kt` se ha implementado el salto entre hilos:
1. Al pulsar el botón, el texto cambia a "Descarregant...".
2. Se abre un hilo secundario (`IO`) para no bloquear la app.
3. Se espera un tiempo aleatorio.
4. Se vuelve al hilo principal (`Main`) para mostrar el éxito.

> 📸 **CAPTURA 3**: Muestra el código fuente de `MainActivity.kt`.

## Paso 4: Configuración del Manifest
Se ha registrado la actividad en `AndroidManifest.xml` para que el sistema reconozca la aplicación al iniciarla.

> 📸 **CAPTURA 4**: Muestra el archivo `AndroidManifest.xml`.

## Paso 5: Verificación final
Prueba de ejecución en el dispositivo/emulador.

> 📸 **CAPTURA 5**: La aplicación en estado "Descarregant...".
> 📸 **CAPTURA 6**: La aplicación en estado "Descarregat correctament!".
