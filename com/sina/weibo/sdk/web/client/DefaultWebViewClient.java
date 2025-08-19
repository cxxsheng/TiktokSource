package com.sina.weibo.sdk.web.client;

import X.C0WN4;
import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.sina.weibo.sdk.web.WebViewRequestCallback;
import com.sina.weibo.sdk.web.param.BaseWebViewRequestParam;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;

/* loaded from: classes14.dex */
public class DefaultWebViewClient extends BaseWebViewClient {
    public DefaultWebViewClient(WebViewRequestCallback webViewRequestCallback, BaseWebViewRequestParam baseWebViewRequestParam) {
        super(webViewRequestCallback, baseWebViewRequestParam);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        INVOKESPECIAL_com_sina_weibo_sdk_web_client_DefaultWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this, webView, str);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onPageFinishedCallBack(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        INVOKESPECIAL_com_sina_weibo_sdk_web_client_DefaultWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(this, webView, str, bitmap);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onPageStartedCallBack(webView, str, bitmap);
        }
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_web_client_DefaultWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(BaseWebViewClient baseWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onReceivedErrorCallBack(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onReceivedErrorCallBack(webView, i, str, str2);
        }
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_web_client_DefaultWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(BaseWebViewClient baseWebViewClient, WebView webView, String str, Bitmap bitmap) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
    }
}
