package com.bytedance.webx.precreate.util;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes26.dex */
public class PreCreateUtil {
    public static void preloadChrome(Context context) {
        new WebView(context).destroy();
    }

    public static boolean isPreCreate(WebView webView) {
        if (webView == null) {
            return false;
        }
        Object tag = webView.getTag(R.id._4_u_res_0x7f0aca7b);
        if (!(tag instanceof Boolean)) {
            return false;
        }
        return ((Boolean) tag).booleanValue();
    }

    public static void markIsPreCreate(WebView webView, boolean z) {
        if (webView == null) {
            return;
        }
        webView.setTag(R.id._4_u_res_0x7f0aca7b, Boolean.valueOf(z));
    }

    public static void destroyWebView(WebView webView, Context context) {
        if (webView != null) {
            webView.stopLoading();
            replaceContext(webView, context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "about:blank");
            webView.destroy();
        }
    }

    public static void replaceContext(WebView webView, Context context) {
        if (webView != null && context != null) {
            Context context2 = webView.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context);
            }
        }
    }
}
