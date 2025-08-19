package com.tt.miniapp.view.webcore.webclient;

import android.webkit.WebView;

/* loaded from: classes4.dex */
public interface WebRenderProcessGoneCallback {

    public static final class DefaultImpls {
        public static void processGone(WebRenderProcessGoneCallback webRenderProcessGoneCallback, WebView webView, boolean z) {
        }
    }

    void processGone(WebView webView, boolean z);
}
