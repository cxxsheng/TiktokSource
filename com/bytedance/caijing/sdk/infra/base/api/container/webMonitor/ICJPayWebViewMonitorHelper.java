package com.bytedance.caijing.sdk.infra.base.api.container.webMonitor;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes14.dex */
public interface ICJPayWebViewMonitorHelper extends ICJService {
    void destroy(WebView webView);

    void goBack(WebView webView);

    void handleRequestError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

    void handleRequestError(WebView webView, Integer num, String str, String str2);

    void handleRequestHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    void handleViewCreate(WebView webView, boolean z);

    void onAttachedToWindow(WebView webView);

    void onLoadUrl(WebView webView, String str);

    void onPageFinished(WebView webView, String str);

    void onPageStarted(WebView webView, String str);

    void onProgressChanged(WebView webView, Integer num);

    void reload(WebView webView);
}
