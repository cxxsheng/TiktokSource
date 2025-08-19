package com.bytedance.common.util;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes26.dex */
public class HoneyCombV11Compat {
    public static Method sMethodWebViewOnPause;
    public static Method sMethodWebViewOnResume;
    public static boolean sWebViewPauseResumeGot;

    public static void tryGetWebViewPauseResumeMethod() {
        if (sWebViewPauseResumeGot) {
            return;
        }
        sWebViewPauseResumeGot = true;
        try {
            sMethodWebViewOnPause = WebView.class.getMethod("onPause", null);
            sMethodWebViewOnResume = WebView.class.getMethod("onResume", null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti.HoneyCombV11Compat", "tryGetWebViewPauseResumeMethod", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static class HoneyCombImpl {
        public static void pauseWebView(WebView webView) {
            webView.onPause();
        }

        public static void resumeWebView(WebView webView) {
            webView.onResume();
        }

        public static Context getContext(AlertDialog.Builder builder) {
            return builder.getContext();
        }

        public static int getLargeMemoryClass(ActivityManager activityManager) {
            return activityManager.getLargeMemoryClass();
        }

        public static void setDisplayZoomControl(WebSettings webSettings, boolean z) {
            webSettings.setDisplayZoomControls(z);
        }
    }

    public static void pauseWebView(WebView webView) {
        if (webView == null) {
            return;
        }
        HoneyCombImpl.pauseWebView(webView);
    }

    public static void resumeWebView(WebView webView) {
        if (webView == null) {
            return;
        }
        HoneyCombImpl.resumeWebView(webView);
    }

    public static int getLargeMemoryClass(ActivityManager activityManager) {
        try {
            return HoneyCombImpl.getLargeMemoryClass(activityManager);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti.HoneyCombV11Compat", "getLargeMemoryClass", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static void setDisplayZoomControl(WebSettings webSettings, boolean z) {
        HoneyCombImpl.setDisplayZoomControl(webSettings, z);
    }

    public static Context getContext(Context context, AlertDialog.Builder builder) {
        return HoneyCombImpl.getContext(builder);
    }
}
