package com.bytedance.sdk.openadsdk.playable;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public class PlayableWebSettings {
    public static void allowMediaPlayWithoutUserGesture(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableWebSettings", "allowMediaPlayWithoutUserGesture", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("WebViewSettings", "allowMediaPlayWithoutUserGesture error", th);
        }
    }

    public static void removeJavascriptInterfacesSafe(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableWebSettings", "removeJavascriptInterfacesSafe", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("WebViewSettings", "removeJavascriptInterfacesSafe error", th);
        }
    }

    public static void set(WebView webView) {
        removeJavascriptInterfacesSafe(webView);
        WebSettings settings = webView.getSettings();
        allowMediaPlayWithoutUserGesture(settings);
        if (settings == null) {
            return;
        }
        boolean z = true;
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableWebSettings", "se", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("WebViewSettings", "setJavaScriptEnabled error", th);
        }
        try {
            settings.setSupportZoom(false);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.openadsdk.pla5.PlayableWebSettings", "se", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("WebViewSettings", "setSupportZoom error", th2);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setDisplayZoomControls(false);
        int i = Build.VERSION.SDK_INT;
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setSavePassword(false);
        if (i < 28) {
            z = false;
        }
        try {
            if (!z) {
                webView.setLayerType(0, null);
            } else {
                webView.setLayerType(2, null);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.sd.openadsdk.pla5.PlayableWebSettings", "se", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("WebViewSettings", "setLayerType error", th3);
        }
        webView.getSettings().setMixedContentMode(0);
    }
}
