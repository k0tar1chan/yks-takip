package com.yks.takip;

import android.app.Activity;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient()); // alert/confirm pencereleri için
        web.addJavascriptInterface(new Kopru(), "Android");
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    class Kopru {
        /** Sayaç çalışırken ekranın kapanmaması için */
        @JavascriptInterface
        public void ekranAcik(final boolean acik) {
            runOnUiThread(() -> {
                if (acik) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            });
        }

        /** Günün kelimesi için: sadece sozluk.gov.tr adresinden veri çeker, sonucu JS'deki geri çağırma fonksiyonuna verir */
        @JavascriptInterface
        public void getir(final String adres, final String geriCagir) {
            if (!geriCagir.matches("__cb[0-9]+")) return;
            new Thread(() -> {
                String sonuc = null;
                HttpURLConnection c = null;
                try {
                    URL u = new URL(adres);
                    if (!"https".equals(u.getProtocol()) || !"sozluk.gov.tr".equals(u.getHost())) throw new Exception("izin yok");
                    c = (HttpURLConnection) u.openConnection();
                    c.setConnectTimeout(10000);
                    c.setReadTimeout(10000);
                    c.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android) YKSTakip/1.1");
                    c.setRequestProperty("Accept", "application/json");
                    if (c.getResponseCode() == 200) {
                        InputStream in = c.getInputStream();
                        ByteArrayOutputStream out = new ByteArrayOutputStream();
                        byte[] buf = new byte[8192];
                        int n;
                        while ((n = in.read(buf)) > 0 && out.size() < 2_000_000) out.write(buf, 0, n);
                        in.close();
                        sonuc = new String(out.toByteArray(), StandardCharsets.UTF_8);
                    }
                } catch (Exception ignored) {
                } finally {
                    if (c != null) c.disconnect();
                }
                final String js = geriCagir + "(" + (sonuc == null ? "null" : JSONObject.quote(sonuc)) + ")";
                runOnUiThread(() -> web.evaluateJavascript(js, null));
            }).start();
        }
    }

    @Override
    public void onBackPressed() {
        web.evaluateJavascript("(function(){var m=document.querySelector('.modal');if(m){m.remove();return 1}if(document.querySelector('.giris'))return 0;if(sayfa!=='ana'){git('ana');return 1}return 0})()",
            v -> { if (!"1".equals(v)) MainActivity.super.onBackPressed(); });
    }
}
