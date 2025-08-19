package com.bytedance.lynx.webview.proxy;

import X.C21703219pz;
import X.C452970Him;
import android.webkit.WebView;
import android.webkit.WebViewProvider;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes41.dex */
public class ViewDelegateProxy {
    public WebView mWebView;
    public WebViewProvider.ViewDelegate realViewDelegate;

    public WebViewProvider.ViewDelegate getViewDelegate() {
        return (WebViewProvider.ViewDelegate) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(getClass().getClassLoader(), new Class[]{WebViewProvider.ViewDelegate.class}, new InvocationHandler() { // from class: com.bytedance.lynx.webview.proxy.ViewDelegateProxy.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                String name = method.getName();
                if ("onAttachedToWindow".equals(name)) {
                    C452970Him.LIZ(name, ViewDelegateProxy.this.mWebView);
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, ViewDelegateProxy.this.realViewDelegate, objArr);
                }
                if ("onWindowVisibilityChanged".equals(name)) {
                    if (((Integer) objArr[0]).intValue() != 0) {
                        C21703219pz.LJ.LIZ();
                    }
                    ViewDelegateProxy.this.realViewDelegate.onWindowVisibilityChanged(((Integer) objArr[0]).intValue());
                    return null;
                }
                if ("onDetachedFromWindow".equals(name)) {
                    C21703219pz.LJ.LIZ();
                    C452970Him.LIZ(name, ViewDelegateProxy.this.mWebView);
                    ViewDelegateProxy.this.realViewDelegate.onDetachedFromWindow();
                    return null;
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, ViewDelegateProxy.this.realViewDelegate, objArr);
            }
        });
    }

    public ViewDelegateProxy(WebViewProvider.ViewDelegate viewDelegate, WebView webView) {
        this.realViewDelegate = viewDelegate;
        this.mWebView = webView;
    }
}
