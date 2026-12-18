
package com.iphone.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

public class MainActivity extends Activity {

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());

        webView.addJavascriptInterface(
            new AndroidBridge(),
            "AndroidLauncher"
        );

        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    public class AndroidBridge {

        @JavascriptInterface
        public void launchApp(String app) {

            runOnUiThread(() -> {

                Intent intent = null;

                switch (app) {

                    case "whatsapp":
                        intent = getPackageManager()
                            .getLaunchIntentForPackage("com.whatsapp");
                        break;

                    case "instagram":
                        intent = getPackageManager()
                            .getLaunchIntentForPackage("com.instagram.android");
                        break;

                    case "phone":
                        intent = new Intent(Intent.ACTION_DIAL);
                        break;

                    case "messages":
                        intent = new Intent(Intent.ACTION_MAIN);
                        intent.addCategory(Intent.CATEGORY_APP_MESSAGING);
                        break;

                    case "settings":
                        intent = new Intent(Settings.ACTION_SETTINGS);
                        break;

                    case "camera":
                        intent = new Intent(
                            android.provider.MediaStore.ACTION_IMAGE_CAPTURE
                        );
                        break;

                    case "browser":
                        intent = new Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://www.google.com")
                        );
                        break;

                    case "photos":
                        intent = new Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("content://media/internal/images/media")
                        );
                        break;

                    case "wifi":
                        intent = new Intent(Settings.ACTION_WIFI_SETTINGS);
                        break;

                    case "bluetooth":
                        intent = new Intent(Settings.ACTION_BLUETOOTH_SETTINGS);
                        break;

                    case "display":
                        intent = new Intent(Settings.ACTION_DISPLAY_SETTINGS);
                        break;

                    case "sound":
                        intent = new Intent(Settings.ACTION_SOUND_SETTINGS);
                        break;

                    case "airplane":
                        intent = new Intent(Settings.ACTION_AIRPLANE_MODE_SETTINGS);
                        break;

                    case "battery":
                        intent = new Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS);
                        break;
                }

                if (intent != null &&
                    intent.resolveActivity(getPackageManager()) != null) {

                    startActivity(intent);

                } else {
                    Toast.makeText(
                        MainActivity.this,
                        "Setting or app unavailable",
                        Toast.LENGTH_SHORT
                    ).show();
                }
            });
        }
    }

    @Override
    public void onBackPressed() {
        // Keep launcher on its home screen.
    }
}
