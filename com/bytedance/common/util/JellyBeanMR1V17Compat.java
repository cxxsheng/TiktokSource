package com.bytedance.common.util;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public class JellyBeanMR1V17Compat {
    public static BaseImpl mImpl = new V17Impl();

    public static class BaseImpl {
        public String getWebViewDefaultUserAgent(Context context) {
            return null;
        }

        public void setMediaPlaybackRequiresUserGesture(WebSettings webSettings, boolean z) {
        }

        public BaseImpl() {
        }

        public float getWebViewScale(WebView webView) {
            if (webView == null) {
                return 1.0f;
            }
            try {
                return webView.getScale();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti.JellyBeanMR1V17Compat$BaseImpl", "getWebViewScale", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 1.0f;
            }
        }
    }

    public static class V17Impl extends BaseImpl {
        public V17Impl() {
            super();
        }

        @Override // com.bytedance.common.util.JellyBeanMR1V17Compat.BaseImpl
        public String getWebViewDefaultUserAgent(Context context) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent(context);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti.JellyBeanMR1V17Compat$V17Impl", "gwevdefusag", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }

        @Override // com.bytedance.common.util.JellyBeanMR1V17Compat.BaseImpl
        public float getWebViewScale(WebView webView) {
            if (webView == null) {
                return 1.0f;
            }
            try {
                return webView.getScale();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti.JellyBeanMR1V17Compat$V17Impl", "getWebViewScale", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 1.0f;
            }
        }

        @Override // com.bytedance.common.util.JellyBeanMR1V17Compat.BaseImpl
        public void setMediaPlaybackRequiresUserGesture(WebSettings webSettings, boolean z) {
            try {
                webSettings.setMediaPlaybackRequiresUserGesture(z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti.JellyBeanMR1V17Compat$V17Impl", "setMediaPlaybackRequiresUserGesture", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static String getWebViewDefaultUserAgent(Context context) {
        return mImpl.getWebViewDefaultUserAgent(context);
    }

    public static float getWebViewScale(WebView webView) {
        return mImpl.getWebViewScale(webView);
    }

    public static void setMediaPlaybackRequiresUserGesture(WebSettings webSettings, boolean z) {
        mImpl.setMediaPlaybackRequiresUserGesture(webSettings, z);
    }
}
