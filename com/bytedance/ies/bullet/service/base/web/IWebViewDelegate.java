package com.bytedance.ies.bullet.service.base.web;

import android.content.Context;
import android.webkit.WebView;

/* loaded from: classes26.dex */
public interface IWebViewDelegate {
    IWebViewDelegate createWebView(Context context, String str);

    void destroy();

    IGlobalPropsHandler getGlobalPropsHandler();

    WebChromeClientDispatcher getWebChromeClientDispatcher();

    WebView getWebView();

    WebViewClientDispatcher getWebViewClientDispatcher();

    WebView provideWebView(Context context, String str);

    IWebViewDelegate setWebView(WebView webView);

    public static final class DefaultImpls {
        public static /* synthetic */ IWebViewDelegate createWebView$default(IWebViewDelegate iWebViewDelegate, Context context, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                iWebViewDelegate.createWebView(context, str);
                return iWebViewDelegate;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createWebView");
        }
    }
}
