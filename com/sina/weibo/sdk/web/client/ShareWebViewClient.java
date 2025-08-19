package com.sina.weibo.sdk.web.client;

import X.C0WN4;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.WbUtils;
import com.sina.weibo.sdk.web.WebViewRequestCallback;
import com.sina.weibo.sdk.web.WeiboCallbackManager;
import com.sina.weibo.sdk.web.param.BaseWebViewRequestParam;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;

/* loaded from: classes14.dex */
public class ShareWebViewClient extends BaseWebViewClient {
    public Activity activity;
    public boolean hasCallbacked;

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(this, webView, webResourceRequest);
    }

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(this, webView, str);
    }

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient
    public void closeWeb() {
        super.closeWeb();
        sendSdkCancleResponse(this.activity);
    }

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient
    public boolean onBackKeyDown() {
        closeWeb();
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.closePage();
            return true;
        }
        return true;
    }

    public void sendSdkCancleResponse(Activity activity) {
        sendSdkResponse(activity, 1, "send cancel!!!");
    }

    public void sendSdkOkResponse(Activity activity) {
        sendSdkResponse(activity, 0, "send ok!!!");
    }

    private boolean needOverLoad(String str) {
        if (str.startsWith("sinaweibo://browser/close")) {
            Bundle uri = WbUtils.parseUri(str);
            if (this.param.getBaseData() != null && !TextUtils.isEmpty(this.param.getBaseData().getCallback())) {
                String callback = this.param.getBaseData().getCallback();
                WeiboCallbackManager weiboCallbackManager = WeiboCallbackManager.getInstance();
                if (weiboCallbackManager.getWeiboAuthListener(callback) != null && !uri.isEmpty()) {
                    weiboCallbackManager.removeWeiboAuthListener(callback);
                }
            }
            String string = uri.getString("code");
            String string2 = uri.getString("msg");
            if (TextUtils.isEmpty(string)) {
                sendSdkCancleResponse(this.activity);
            } else if (!"0".equals(string)) {
                sendSdkErrorResponse(this.activity, string2);
            } else {
                sendSdkOkResponse(this.activity);
            }
            WebViewRequestCallback webViewRequestCallback = this.requestCallback;
            if (webViewRequestCallback != null) {
                webViewRequestCallback.closePage();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient
    public void errorBack(Activity activity, String str) {
        super.errorBack(activity, str);
        sendSdkErrorResponse(activity, str);
    }

    public void sendSdkErrorResponse(Activity activity, String str) {
        sendSdkResponse(activity, 2, str);
    }

    public boolean com_sina_weibo_sdk_web_client_ShareWebViewClient__shouldOverrideUrlLoading$___twin___(WebView webView, String str) {
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.shouldOverrideUrlLoadingCallBack(webView, str);
        }
        return needOverLoad(str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        INVOKESPECIAL_com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this, webView, str);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onPageFinishedCallBack(webView, str);
        }
    }

    public boolean com_sina_weibo_sdk_web_client_ShareWebViewClient__shouldOverrideUrlLoading$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
        return needOverLoad(webResourceRequest.getUrl().toString());
    }

    public ShareWebViewClient(Activity activity, WebViewRequestCallback webViewRequestCallback, BaseWebViewRequestParam baseWebViewRequestParam) {
        super(webViewRequestCallback, baseWebViewRequestParam);
        this.activity = activity;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        INVOKESPECIAL_com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(this, webView, str, bitmap);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onPageStartedCallBack(webView, str, bitmap);
        }
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(BaseWebViewClient baseWebViewClient, WebView webView, String str) {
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

    public static boolean com_sina_weibo_sdk_web_client_ShareWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(ShareWebViewClient shareWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return shareWebViewClient.com_sina_weibo_sdk_web_client_ShareWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return shareWebViewClient.com_sina_weibo_sdk_web_client_ShareWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
    }

    public static boolean com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(ShareWebViewClient shareWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(shareWebViewClient, webView, str);
        }
        boolean zCom_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading = com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(shareWebViewClient, webView, str);
        if (zCom_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable unused) {
            return zCom_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading;
        }
    }

    public static boolean com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(ShareWebViewClient shareWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return com_sina_weibo_sdk_web_client_ShareWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(shareWebViewClient, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shareWebViewClient.getClass().getCanonicalName());
        sb.append("@");
        sb.append(shareWebViewClient.hashCode());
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
        return com_sina_weibo_sdk_web_client_ShareWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(shareWebViewClient, webView, str);
    }

    private void sendSdkResponse(Activity activity, int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebActivity.sendSdkResponse,errCode:");
        sb.append(i);
        sb.append(",errMsg:");
        sb.append(str);
        LogUtil.i("Share", StringBuilderCache.release(sb));
        Bundle extras = activity.getIntent().getExtras();
        if (extras != null && !this.hasCallbacked) {
            Intent intent = new Intent("com.sina.weibo.sdk.action.ACTION_SDK_REQ_ACTIVITY");
            String string = extras.getString("packageName");
            intent.setFlags(131072);
            intent.setPackage(string);
            intent.putExtras(extras);
            intent.putExtra("_weibo_appPackage", activity.getPackageName());
            intent.putExtra("_weibo_resp_errcode", i);
            intent.putExtra("_weibo_resp_errstr", str);
            try {
                AppJumpProxy.startActivityForResult(activity, intent, 765, TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_web_client_ShareWebViewClient_sendSdkResponse_android_app_Activity_startActivityForResult"));
            } catch (ActivityNotFoundException unused) {
            }
            this.hasCallbacked = true;
        }
    }

    public static boolean com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(ShareWebViewClient shareWebViewClient, WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return shareWebViewClient.com_sina_weibo_sdk_web_client_ShareWebViewClient__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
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
        sb.append(shareWebViewClient.getClass().getCanonicalName());
        sb.append("@");
        sb.append(shareWebViewClient.hashCode());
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
        return shareWebViewClient.com_sina_weibo_sdk_web_client_ShareWebViewClient__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onReceivedErrorCallBack(webView, i, str, str2);
        }
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_web_client_ShareWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(BaseWebViewClient baseWebViewClient, WebView webView, String str, Bitmap bitmap) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
    }
}
