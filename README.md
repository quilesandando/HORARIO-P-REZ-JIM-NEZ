# Control horario 2027

Aplicación web instalable para registrar las horas trabajadas por obra, horas de viaje y vacaciones. Los datos se guardan en el almacenamiento local del navegador del dispositivo.

## Uso e instalación en Android

El flujo de publicación está configurado, pero primero hay que habilitar GitHub Pages para este repositorio con **Settings → Pages → Build and deployment → Source: GitHub Actions**. Después, cada actualización de `main` se publicará en https://quilesandando.github.io/HORARIO-P-REZ-JIM-NEZ/. Abre esa dirección en Chrome en el OPPO A60 con ColorOS y selecciona **Instalar aplicación** o **Añadir a pantalla de inicio**. La aplicación conserva los datos en ese navegador y puede abrirse sin conexión después de la primera carga.

## Crear el APK

El proyecto Android está incluido en el repositorio. Para compilar localmente se necesita Java 17, Gradle 8.7 y Android SDK Platform 34. Ejecuta `gradle :app:assembleDebug`; el APK instalable se genera en `app/build/outputs/apk/debug/app-debug.apk`.

También se compila automáticamente al actualizar `main`. El APK se puede descargar desde **Actions → Build Android APK → último workflow completado → Artifacts**.

Los festivos de 2027 están configurados en `FESTIVOS` dentro de `index.html`. La aplicación permite exportar el mes seleccionado como Excel o PDF.

## Exportación

Pulsa **EXPORTAR XLS** y escribe el nombre deseado para guardar la hoja del mes seleccionado. Pulsa **EXPORTAR PDF** para abrir la vista de impresión del mes completo; en Android selecciona **Guardar como PDF**.

## Archivos de la aplicación

- `index.html`: interfaz y lógica de control horario.
- `manifest.json`: nombre, colores, icono y modo de visualización instalable.
- `icon.svg`: icono escalable de la aplicación.
- `icon-192.png` y `icon-512.png`: tamaños de icono para la instalación en Android.
- `sw.js`: caché de la aplicación para su uso sin conexión.
- `app/`: proyecto Android nativo que integra la aplicación y las opciones de exportación.
