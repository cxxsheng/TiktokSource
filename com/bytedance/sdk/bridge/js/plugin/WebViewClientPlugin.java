package com.bytedance.sdk.bridge.js.plugin;

import android.graphics.Bitmap;
import android.webkit.WebView;

/* loaded from: classes38.dex */
public interface WebViewClientPlugin {

    public static final class DefaultImpls {
        public static void onPageStarted(WebViewClientPlugin webViewClientPlugin, WebView webView, String str, Bitmap bitmap) {
        }

        public static boolean shouldOverrideUrlLoading(WebViewClientPlugin webViewClientPlugin, WebView webView, String str) {
            return false;
        }
    }

    void onPageStarted(WebView webView, String str, Bitmap bitmap);

    boolean shouldOverrideUrlLoading(WebView webView, String str);
}
