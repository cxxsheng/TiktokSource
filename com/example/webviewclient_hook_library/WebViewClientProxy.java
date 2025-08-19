package com.example.webviewclient_hook_library;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes43.dex */
public class WebViewClientProxy extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (WebViewClientUtils.getCallback() != null) {
            return WebViewClientUtils.getCallback().callback(webView, renderProcessGoneDetail);
        }
        return true;
    }
}
