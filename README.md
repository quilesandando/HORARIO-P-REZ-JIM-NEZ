# Control horario 2027

Aplicación web instalable para registrar las horas trabajadas por obra, horas de viaje y vacaciones. Los datos se guardan en el almacenamiento local del navegador del dispositivo.

## Uso e instalación en Android

El flujo de publicación está configurado, pero primero hay que habilitar GitHub Pages para este repositorio con **Settings → Pages → Build and deployment → Source: GitHub Actions**. Después, cada actualización de `main` se publicará en https://quilesandando.github.io/HORARIO-P-REZ-JIM-NEZ/. Abre esa dirección en Chrome en el OPPO A60 con ColorOS y selecciona **Instalar aplicación** o **Añadir a pantalla de inicio**. La aplicación conserva los datos en ese navegador y puede abrirse sin conexión después de la primera carga.

Para empaquetarla como APK, usa la URL HTTPS publicada en [PWABuilder](https://www.pwabuilder.com/) y genera un paquete Android. `manifest.json` configura la PWA, pero no es por sí solo un archivo APK ni un proyecto Android compilable.

Los días 4 y 5 de enero de 2027 están marcados como festivos, junto con los demás días configurados en `FESTIVOS` dentro de `index.html`.

## Exportación

Pulsa **EXPORTAR XLS** y escribe el nombre deseado. Se descargará una hoja compatible con Excel con extensión `.xls` para el mes seleccionado.

## Archivos de la aplicación

- `index.html`: interfaz y lógica de control horario.
- `manifest.json`: nombre, colores, icono y modo de visualización instalable.
- `icon.svg`: icono escalable de la aplicación.
- `icon-192.png` y `icon-512.png`: tamaños de icono para la instalación en Android.
- `sw.js`: caché de la aplicación para su uso sin conexión.
