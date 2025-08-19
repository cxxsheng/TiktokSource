package com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper;

import android.app.Activity;
import android.webkit.WebView;

/* loaded from: classes26.dex */
public interface IJSBContext {

    public static final class DefaultImpls {
        public static String getCallbackId(IJSBContext iJSBContext) {
            return "";
        }
    }

    void callback(JSBResult jSBResult);

    Activity getActivity();

    String getCallbackId();

    IJSBWebView getIWebView();

    WebView getWebView();
}
