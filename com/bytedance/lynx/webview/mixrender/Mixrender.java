package com.bytedance.lynx.webview.mixrender;

import X.C2338921GaF;
import X.C2338941GaH;
import android.webkit.WebView;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;

/* loaded from: classes48.dex */
public class Mixrender {
    public boolean mAttach;
    public TTWebViewExtension mExtension;
    public C2338921GaF mMixRenderPluginManager;
    public WebView mWebView;

    public void reset() {
        C2338921GaF c2338921GaF = this.mMixRenderPluginManager;
        if (c2338921GaF != null) {
            c2338921GaF.LIZIZ();
        }
    }

    public void detach() {
        if (this.mAttach) {
            TTWebViewExtension tTWebViewExtension = this.mExtension;
            this.mMixRenderPluginManager.getClass();
            tTWebViewExtension.removePluginFactory("mixrender");
            C2338921GaF c2338921GaF = this.mMixRenderPluginManager;
            c2338921GaF.LIZIZ();
            C2338941GaH c2338941GaH = c2338921GaF.LIZIZ;
            if (c2338941GaH != null) {
                c2338941GaH.LIZ.clear();
                c2338941GaH.LIZIZ.clear();
                c2338941GaH.LIZJ.clear();
                WebView webView = c2338941GaH.LIZLLL;
                if (webView != null) {
                    webView.removeJavascriptInterface("byted_mixrender_native");
                    c2338941GaH.LIZLLL = null;
                }
                c2338921GaF.LIZIZ = null;
            }
            this.mMixRenderPluginManager = null;
        }
    }

    public void attach(WebView webView) {
        if (this.mWebView == webView) {
            return;
        }
        if (this.mAttach) {
            detach();
        }
        TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
        this.mExtension = tTWebViewExtension;
        if (tTWebViewExtension.enableFeature("mixrender_sandwich_mode", true)) {
            this.mWebView = webView;
            C2338921GaF c2338921GaF = new C2338921GaF(this.mWebView);
            this.mMixRenderPluginManager = c2338921GaF;
            this.mExtension.addPluginFactory(c2338921GaF);
            this.mAttach = true;
            return;
        }
        this.mExtension = null;
    }
}
