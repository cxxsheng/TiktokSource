package com.bytedance.ies.bullet.service.webkit;

import X.C0W97;
import X.C1525590ph4;
import android.content.Context;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IGlobalPropsHandler;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDispatcher;
import com.bytedance.ies.bullet.service.base.web.WebViewClientDispatcher;
import com.bytedance.ies.bullet.service.base.web.WebViewDelegateConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class WebViewDelegate implements IWebViewDelegate {
    public final WebKitService LIZ;
    public WebView LIZIZ;
    public final WebViewClientDispatcher LIZJ;
    public final WebChromeClientDispatcher LIZLLL;
    public final Lazy LJ;

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public final WebChromeClientDispatcher getWebChromeClientDispatcher() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public final WebViewClientDispatcher getWebViewClientDispatcher() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public final void destroy() {
        this.LIZJ.clear();
        this.LIZLLL.clear();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public final IGlobalPropsHandler getGlobalPropsHandler() {
        return (C1525590ph4) this.LJ.getValue();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public final WebView getWebView() {
        WebView webView = this.LIZIZ;
        if (webView != null) {
            return webView;
        }
        "You must call 'createWebView' or 'setWebView' first.".toString();
        throw new IllegalStateException("You must call 'createWebView' or 'setWebView' first.");
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public IWebViewDelegate setWebView(WebView webView) throws JSONException {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZIZ = webView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, this.LIZJ);
        webView.setWebChromeClient(this.LIZLLL);
        return this;
    }

    public WebViewDelegate(WebKitService webKitService, WebViewDelegateConfig config) {
        Intrinsics.checkNotNullParameter(webKitService, "webKitService");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = webKitService;
        this.LIZJ = new WebViewClientDispatcher();
        this.LIZLLL = new WebChromeClientDispatcher();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 204));
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public IWebViewDelegate createWebView(Context context, String str) throws JSONException {
        WebView webViewProvideWebView;
        Intrinsics.checkNotNullParameter(context, "context");
        IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class);
        if (iWebPreCreateService != null) {
            webViewProvideWebView = iWebPreCreateService.provideWebView(context, str);
        } else {
            webViewProvideWebView = null;
        }
        this.LIZIZ = webViewProvideWebView;
        if (webViewProvideWebView == null) {
            this.LIZIZ = C0W97.LIZ(context);
        }
        WebView webView = this.LIZIZ;
        if (webView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, this.LIZJ);
            webView.setWebChromeClient(this.LIZLLL);
        }
        return this;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public WebView provideWebView(Context context, String str) throws JSONException {
        WebView webViewProvideWebView;
        Intrinsics.checkNotNullParameter(context, "context");
        IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class);
        if (iWebPreCreateService != null && (webViewProvideWebView = iWebPreCreateService.provideWebView(context, str)) != null) {
            this.LIZIZ = webViewProvideWebView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webViewProvideWebView, this.LIZJ);
            webViewProvideWebView.setWebChromeClient(this.LIZLLL);
            return webViewProvideWebView;
        }
        return null;
    }
}
