package com.tt.miniapp.webbridge;

import android.webkit.JavascriptInterface;

/* loaded from: classes4.dex */
public interface IWebBridge {
    @JavascriptInterface
    String invoke(String str, String str2, int i);

    @JavascriptInterface
    void publish(String str, String str2, String str3);
}
