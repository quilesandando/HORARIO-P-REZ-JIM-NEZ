package es.quiles.controlhorario;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Toast;

import java.io.OutputStream;

public class MainActivity extends Activity {
    private static final int ABRIR = 1;
    private static final int GUARDAR = 2;
    private ValueCallback<Uri[]> archivoElegido;
    private byte[] pendiente;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.addJavascriptInterface(new Puente(), "Android");
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> callback,
                                             FileChooserParams params) {
                if (archivoElegido != null) archivoElegido.onReceiveValue(null);
                archivoElegido = callback;
                Intent i = new Intent(Intent.ACTION_GET_CONTENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("*/*");
                try {
                    startActivityForResult(i, ABRIR);
                } catch (ActivityNotFoundException e) {
                    callback.onReceiveValue(null);
                    archivoElegido = null;
                    return false;
                }
                return true;
            }
        });
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
        web.setOnKeyListener((view, keyCode, event) -> {
            if (keyCode == android.view.KeyEvent.KEYCODE_BACK
                    && event.getAction() == android.view.KeyEvent.ACTION_UP
                    && web.canGoBack()) {
                web.goBack();
                return true;
            }
            return false;
        });
    }

    private class Puente {
        @JavascriptInterface
        public void saveFile(String base64, String nombre) {
            runOnUiThread(() -> {
                try {
                    pendiente = Base64.decode(base64, Base64.DEFAULT);
                } catch (Exception e) {
                    pendiente = null;
                    Toast.makeText(MainActivity.this,
                            "No se pudo preparar el archivo", Toast.LENGTH_LONG).show();
                    return;
                }
                Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("application/vnd.ms-excel");
                i.putExtra(Intent.EXTRA_TITLE, nombre);
                try {
                    startActivityForResult(i, GUARDAR);
                } catch (ActivityNotFoundException e) {
                    pendiente = null;
                    Toast.makeText(MainActivity.this,
                            "No hay ninguna aplicación disponible para guardar",
                            Toast.LENGTH_LONG).show();
                }
            });
        }
    }

    @Override
    protected void onActivityResult(int code, int result, Intent data) {
        super.onActivityResult(code, result, data);
        Uri uri = (result == RESULT_OK && data != null) ? data.getData() : null;
        if (code == ABRIR && archivoElegido != null) {
            archivoElegido.onReceiveValue(uri == null ? null : new Uri[]{uri});
            archivoElegido = null;
        } else if (code == GUARDAR && uri != null && pendiente != null) {
            try (OutputStream out = getContentResolver().openOutputStream(uri, "w")) {
                out.write(pendiente);
                Toast.makeText(this, "Excel guardado", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "No se pudo guardar el archivo", Toast.LENGTH_LONG).show();
            }
            pendiente = null;
        } else if (code == GUARDAR) {
            pendiente = null;
        }
    }
}
