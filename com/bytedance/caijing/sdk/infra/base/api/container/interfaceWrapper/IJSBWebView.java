package com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper;

import android.app.Activity;

/* loaded from: classes26.dex */
public interface IJSBWebView {
    void addJavascriptInterface(Object obj, String str);

    void evaluateJavascript(String str, Object obj);

    Activity getActivity();

    String getUrl();

    void loadUrl(String str);
}
