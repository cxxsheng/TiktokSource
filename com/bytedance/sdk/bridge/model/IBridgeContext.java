package com.bytedance.sdk.bridge.model;

import android.app.Activity;
import android.webkit.WebView;
import com.bytedance.sdk.bridge.js.webview.IWebView;

/* loaded from: classes19.dex */
public interface IBridgeContext {
    void callback(BridgeResult bridgeResult);

    Activity getActivity();

    IWebView getIWebView();

    WebView getWebView();
}
