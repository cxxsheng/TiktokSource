package com.tt.miniapp.view.webcore.webclient;

import android.webkit.WebView;

/* loaded from: classes4.dex */
public interface BaseWebInterceptor {
    InterceptorResult handleRequest(WebView webView, String str);
}
