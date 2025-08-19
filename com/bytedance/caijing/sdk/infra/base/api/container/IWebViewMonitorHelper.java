package com.bytedance.caijing.sdk.infra.base.api.container;

import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface IWebViewMonitorHelper {

    public static final class DefaultImpls {
        public static void destroy(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView) {
        }

        public static void goBack(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView) {
        }

        public static void handleRequestError(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView, int i, String str, String str2) {
        }

        public static void handleRequestError(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        }

        public static void handleRequestHttpError(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        }

        public static void handleViewCreate(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView) {
        }

        public static void initConfig(IWebViewMonitorHelper iWebViewMonitorHelper, String bid, String webViewClassesName) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            Intrinsics.checkNotNullParameter(webViewClassesName, "webViewClassesName");
        }

        public static void onAttachedToWindow(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView) {
        }

        public static void onLoadUrl(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView, String str) {
        }

        public static void onPageFinished(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView, String str) {
        }

        public static void onPageStarted(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView, String str, Bitmap bitmap) {
        }

        public static void onProgressChanged(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView, int i) {
        }

        public static void reload(IWebViewMonitorHelper iWebViewMonitorHelper, WebView webView) {
        }
    }

    void destroy(WebView webView);

    void goBack(WebView webView);

    void handleRequestError(WebView webView, int i, String str, String str2);

    void handleRequestError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

    void handleRequestHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    void handleViewCreate(WebView webView);

    void initConfig(String str, String str2);

    void onAttachedToWindow(WebView webView);

    void onLoadUrl(WebView webView, String str);

    void onPageFinished(WebView webView, String str);

    void onPageStarted(WebView webView, String str, Bitmap bitmap);

    void onProgressChanged(WebView webView, int i);

    void reload(WebView webView);
}
