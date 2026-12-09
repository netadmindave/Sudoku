package com.dave.sudoku;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private static final String HOME = "file:///android_asset/index.html";
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#0F1117"));
        web.setVerticalScrollBarEnabled(false);
        web.setHorizontalScrollBarEnabled(false);
        web.setOverScrollMode(View.OVER_SCROLL_NEVER);
        web.setLongClickable(false);
        web.setOnLongClickListener(v -> true);
        web.setHapticFeedbackEnabled(false);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);          // saves games, settings and stats
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setTextZoom(100);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);

        web.setWebViewClient(new WebViewClient());  // keep everything inside the app
        web.addJavascriptInterface(new Bridge(), "Android");
        setContentView(web);
        web.loadUrl(HOME);
    }

    /** Lets the page recolor the system bars when switching light/dark theme. */
    private class Bridge {
        @JavascriptInterface
        public void haptic(final int kind) {
            runOnUiThread(() -> web.performHapticFeedback(
                kind >= 2 ? HapticFeedbackConstants.LONG_PRESS
                : kind == 1 ? HapticFeedbackConstants.VIRTUAL_KEY
                : HapticFeedbackConstants.CLOCK_TICK,
                HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING));
        }

        @JavascriptInterface
        public void setBars(final boolean light) {
            runOnUiThread(() -> {
                Window w = getWindow();
                int c = Color.parseColor(light ? "#EEF0F6" : "#0F1117");
                w.setStatusBarColor(c);
                w.setNavigationBarColor(c);
                web.setBackgroundColor(c);
                View d = w.getDecorView();
                int flags = d.getSystemUiVisibility();
                if (light) flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
                else flags &= ~(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
                d.setSystemUiVisibility(flags);
            });
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        web.evaluateJavascript("(window.handleBack && window.handleBack()) ? 'y' : 'n'", v -> {
            if (v != null && v.contains("y")) return;
            // inside a game with nothing left to close: save it and return to the game list
            String url = web.getUrl();
            if (url != null && !url.equals(HOME)) {
                web.evaluateJavascript("window.onAppPause && window.onAppPause()", r -> web.loadUrl(HOME));
            } else {
                moveTaskToBack(true);
            }
        });
    }

    @Override
    protected void onPause() {
        if (web != null) web.evaluateJavascript("window.onAppPause && window.onAppPause()", null);
        super.onPause();
    }
}
