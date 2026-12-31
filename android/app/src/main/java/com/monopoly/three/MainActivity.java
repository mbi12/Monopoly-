package com.monopoly.three;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/** A fully offline Android shell for the bundled Monopoly 3D game. */
public class MainActivity extends Activity {
    private WebView gameView;
    private Vibrator vibrator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);

        gameView = new WebView(this);
        WebSettings settings = gameView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowContentAccess(false);
        settings.setTextZoom(100);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);

        gameView.setBackgroundColor(Color.rgb(9, 17, 31));
        gameView.setFitsSystemWindows(true);
        gameView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        gameView.setVerticalScrollBarEnabled(false);
        gameView.setHorizontalScrollBarEnabled(false);
        gameView.addJavascriptInterface(new HapticBridge(), "AndroidBridge");
        gameView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return !isAllowedLocalUrl(url);
            }

            @Override
            @android.annotation.TargetApi(24)
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return !isAllowedLocalUrl(request.getUrl().toString());
            }
        });

        setContentView(gameView);
        // This file is copied into the APK by the embedGame Gradle task.
        gameView.loadUrl("file:///android_asset/index.html");
    }

    private final class HapticBridge {
        @JavascriptInterface
        public boolean isVibrationSupported() {
            return vibrator != null && vibrator.hasVibrator();
        }

        @JavascriptInterface
        public void vibrate(String type, int intensity) {
            if (vibrator == null || !vibrator.hasVibrator()) return;
            final int amplitude = Math.max(1, Math.min(255, intensity));
            long[] pattern = null;
            int duration = 0;
            if ("light".equals(type)) duration = 12;
            else if ("launch".equals(type)) duration = 25;
            else if ("impact".equals(type)) duration = 45;
            else if ("step".equals(type)) duration = 8;
            else if ("land".equals(type)) duration = 18;
            else if ("success".equals(type)) pattern = new long[]{0, 35, 45, 35};
            else if ("reward".equals(type)) pattern = new long[]{0, 30, 40, 30};
            else if ("notification".equals(type)) pattern = new long[]{0, 60, 50, 60};
            else if ("victory".equals(type)) pattern = new long[]{0, 100, 60, 100, 60, 180};
            else if ("defeat".equals(type)) pattern = new long[]{0, 150, 80, 150};
            else return;

            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (pattern != null) {
                        int[] amplitudes = new int[pattern.length];
                        for (int i = 0; i < pattern.length; i++) amplitudes[i] = i == 0 ? 0 : amplitude;
                        vibrator.vibrate(VibrationEffect.createWaveform(pattern, amplitudes, -1));
                    } else {
                        vibrator.vibrate(VibrationEffect.createOneShot(duration, amplitude));
                    }
                } else if (pattern != null) {
                    vibrator.vibrate(pattern, -1);
                } else {
                    vibrator.vibrate(duration);
                }
            } catch (RuntimeException ignored) {
                // Haptics are optional; gameplay must continue on unsupported devices.
            }
        }
    }

    private boolean isAllowedLocalUrl(String url) {
        if (url == null) return true;
        return url.startsWith("file:///android_asset/")
                || url.startsWith("data:")
                || url.startsWith("about:")
                || url.startsWith("blob:");
    }

    private void exitBack() {
        super.onBackPressed();
    }

    @Override
    public void onBackPressed() {
        if (gameView == null) {
            exitBack();
            return;
        }
        gameView.evaluateJavascript("window.nativeBack ? window.nativeBack() : false", value -> {
            if (gameView != null && !"true".equals(value)) exitBack();
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (gameView != null) {
            gameView.evaluateJavascript("window.nativeLifecycle && window.nativeLifecycle('pause')", value -> {
                if (gameView != null) gameView.onPause();
            });
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gameView != null) {
            gameView.onResume();
            gameView.evaluateJavascript("window.nativeLifecycle && window.nativeLifecycle('resume')", null);
        }
    }

    @Override
    protected void onDestroy() {
        if (gameView != null) {
            gameView.evaluateJavascript("window.gameCleanup && window.gameCleanup()", null);
            gameView.removeJavascriptInterface("AndroidBridge");
            gameView.destroy();
            gameView = null;
        }
        super.onDestroy();
    }
}
