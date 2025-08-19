package com.sina.weibo.sdk.web.client;

import X.C0WN4;
import android.app.Activity;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.sina.weibo.sdk.web.WebViewRequestCallback;
import com.sina.weibo.sdk.web.param.BaseWebViewRequestParam;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;

/* loaded from: classes14.dex */
public abstract class BaseWebViewClient extends WebViewClient {
    public BaseWebViewRequestParam param;
    public WebViewRequestCallback requestCallback;

    public void closeWeb() {
    }

    public void errorBack(Activity activity, String str) {
    }

    public boolean onBackKeyDown() {
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return com_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(this, webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return com_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(this, webView, str);
    }

    public BaseWebViewClient(WebViewRequestCallback webViewRequestCallback, BaseWebViewRequestParam baseWebViewRequestParam) {
        this.requestCallback = webViewRequestCallback;
        this.param = baseWebViewRequestParam;
    }

    public boolean com_sina_weibo_sdk_web_client_BaseWebViewClient__shouldOverrideUrlLoading$___twin___(WebView webView, String str) {
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.shouldOverrideUrlLoadingCallBack(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public boolean com_sina_weibo_sdk_web_client_BaseWebViewClient__shouldOverrideUrlLoading$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.shouldOverrideUrlLoadingCallBack(webView, webResourceRequest.getUrl().toString());
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onReceivedSslErrorCallBack(webView, sslErrorHandler, sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    public static boolean com_sina_weibo_sdk_web_client_BaseWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(BaseWebViewClient baseWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return baseWebViewClient.com_sina_weibo_sdk_web_client_BaseWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return baseWebViewClient.com_sina_weibo_sdk_web_client_BaseWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
    }

    public static boolean com_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(BaseWebViewClient baseWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return com_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(baseWebViewClient, webView, str);
        }
        boolean zCom_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading = com_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(baseWebViewClient, webView, str);
        if (zCom_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable unused) {
            return zCom_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading;
        }
    }

    public static boolean com_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(BaseWebViewClient baseWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return com_sina_weibo_sdk_web_client_BaseWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(baseWebViewClient, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(baseWebViewClient.getClass().getCanonicalName());
        sb.append("@");
        sb.append(baseWebViewClient.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" url: ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        return com_sina_weibo_sdk_web_client_BaseWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(baseWebViewClient, webView, str);
    }

    public static boolean com_sina_weibo_sdk_web_client_BaseWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(BaseWebViewClient baseWebViewClient, WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return baseWebViewClient.com_sina_weibo_sdk_web_client_BaseWebViewClient__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
        }
        IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            string = url.toString();
        } else {
            string = null;
        }
        boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView, string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(baseWebViewClient.getClass().getCanonicalName());
        sb.append("@");
        sb.append(baseWebViewClient.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" originUrl: ");
        sb2.append(url);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading) {
            return true;
        }
        if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
            return true;
        }
        return baseWebViewClient.com_sina_weibo_sdk_web_client_BaseWebViewClient__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
    }
}
