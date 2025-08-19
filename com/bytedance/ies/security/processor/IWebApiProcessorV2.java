package com.bytedance.ies.security.processor;

import android.webkit.WebView;

/* loaded from: classes14.dex */
public interface IWebApiProcessorV2 extends ILoadURLProcessorV2 {
    boolean canGoBack(WebView webView);

    boolean goBack(WebView webView);

    boolean shouldOverrideUrlLoading(WebView webView, String str);
}
