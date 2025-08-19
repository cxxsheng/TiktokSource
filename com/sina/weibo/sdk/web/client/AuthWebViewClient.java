package com.sina.weibo.sdk.web.client;

import X.C0WN4;
import android.content.Context;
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
import com.sina.weibo.sdk.auth.AccessTokenKeeper;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAuthListener;
import com.sina.weibo.sdk.auth.WbConnectErrorMessage;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.Utility;
import com.sina.weibo.sdk.web.WebViewRequestCallback;
import com.sina.weibo.sdk.web.WeiboCallbackManager;
import com.sina.weibo.sdk.web.param.BaseWebViewRequestParam;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;

/* loaded from: classes14.dex */
public class AuthWebViewClient extends BaseWebViewClient {
    public boolean authed;
    public Context context;

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(this, webView, webResourceRequest);
    }

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(this, webView, str);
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

    @Override // com.sina.weibo.sdk.web.client.BaseWebViewClient
    public void closeWeb() {
        super.closeWeb();
        if (this.param.getBaseData() != null && !TextUtils.isEmpty(this.param.getBaseData().getCallback())) {
            String callback = this.param.getBaseData().getCallback();
            WeiboCallbackManager weiboCallbackManager = WeiboCallbackManager.getInstance();
            if (weiboCallbackManager.getWeiboAuthListener(callback) != null) {
                weiboCallbackManager.getWeiboAuthListener(callback).cancel();
            }
            weiboCallbackManager.removeWeiboAuthListener(callback);
        }
    }

    private boolean isMatchWithRedirectUrl(String str) {
        Uri uri = Uri.parse(this.param.getBaseData().getAuthInfo().getRedirectUrl());
        Uri uri2 = Uri.parse(str);
        String host = uri.getHost();
        if (!TextUtils.isEmpty(host) && host.equals(uri2.getHost())) {
            return true;
        }
        return false;
    }

    private void handleRedirectUrl(String str) {
        WbAuthListener weiboAuthListener;
        Bundle url = Utility.parseUrl(str);
        String string = url.getString("error");
        String string2 = url.getString("error_code");
        String string3 = url.getString("error_description");
        if (this.param.getBaseData() != null && !TextUtils.isEmpty(this.param.getBaseData().getCallback())) {
            String callback = this.param.getBaseData().getCallback();
            WeiboCallbackManager weiboCallbackManager = WeiboCallbackManager.getInstance();
            weiboAuthListener = weiboCallbackManager.getWeiboAuthListener(callback);
            weiboCallbackManager.removeWeiboAuthListener(callback);
        } else {
            weiboAuthListener = null;
        }
        if (string == null && string2 == null) {
            if (weiboAuthListener != null) {
                Oauth2AccessToken accessToken = Oauth2AccessToken.parseAccessToken(url);
                AccessTokenKeeper.writeAccessToken(this.context, accessToken);
                weiboAuthListener.onSuccess(accessToken);
                return;
            }
            return;
        }
        if (weiboAuthListener == null) {
            return;
        }
        weiboAuthListener.onFailure(new WbConnectErrorMessage(string2, string3));
    }

    public boolean com_sina_weibo_sdk_web_client_AuthWebViewClient__shouldOverrideUrlLoading$___twin___(WebView webView, String str) {
        LogUtil.d("AuthWebViewClient", "shouldOverrideUrlLoading,url");
        return needOverLoad(webView, str);
    }

    public boolean com_sina_weibo_sdk_web_client_AuthWebViewClient__shouldOverrideUrlLoading$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
        LogUtil.d("AuthWebViewClient", "shouldOverrideUrlLoading,request.getUrl()");
        return needOverLoad(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        LogUtil.d("AuthWebViewClient", "onPageFinished:");
        INVOKESPECIAL_com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this, webView, str);
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onPageFinishedCallBack(webView, str);
        }
        if (isMatchWithRedirectUrl(str) && !this.authed) {
            this.authed = true;
            handleRedirectUrl(str);
            webView.stopLoading();
            WebViewRequestCallback webViewRequestCallback2 = this.requestCallback;
            if (webViewRequestCallback2 != null) {
                webViewRequestCallback2.closePage();
            }
        }
    }

    private boolean needOverLoad(WebView webView, String str) {
        if (str.startsWith("sms:")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.putExtra("address", str.replace("sms:", ""));
                intent.setType("vnd.android-dir/mms-sms");
                AppJumpProxy.startActivity(this.context, intent, TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_web_client_AuthWebViewClient_needOverLoad_android_content_Context_startActivity"));
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        if (str.startsWith("sinaweibo://browser/close")) {
            if (this.param.getBaseData() != null && !TextUtils.isEmpty(this.param.getBaseData().getCallback())) {
                String callback = this.param.getBaseData().getCallback();
                WeiboCallbackManager weiboCallbackManager = WeiboCallbackManager.getInstance();
                if (weiboCallbackManager.getWeiboAuthListener(callback) != null) {
                    weiboCallbackManager.getWeiboAuthListener(callback).cancel();
                }
                weiboCallbackManager.removeWeiboAuthListener(callback);
            }
            return true;
        }
        if (isMatchWithRedirectUrl(str) && !TextUtils.isEmpty(Utility.parseUrl(str).getString("access_token"))) {
            return true;
        }
        return false;
    }

    public AuthWebViewClient(WebViewRequestCallback webViewRequestCallback, Context context, BaseWebViewRequestParam baseWebViewRequestParam) {
        super(webViewRequestCallback, baseWebViewRequestParam);
        this.context = context;
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(BaseWebViewClient baseWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        LogUtil.d("AuthWebViewClient", "onPageStarted:");
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onPageStartedCallBack(webView, str, bitmap);
        }
        INVOKESPECIAL_com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(this, webView, str, bitmap);
    }

    public static boolean com_sina_weibo_sdk_web_client_AuthWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(AuthWebViewClient authWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return authWebViewClient.com_sina_weibo_sdk_web_client_AuthWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return authWebViewClient.com_sina_weibo_sdk_web_client_AuthWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
    }

    public static boolean com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(AuthWebViewClient authWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(authWebViewClient, webView, str);
        }
        boolean zCom_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading = com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(authWebViewClient, webView, str);
        if (zCom_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable unused) {
            return zCom_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        LogUtil.d("AuthWebViewClient", "onReceivedError");
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onReceivedErrorCallBack(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
    }

    public static boolean com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(AuthWebViewClient authWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return com_sina_weibo_sdk_web_client_AuthWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(authWebViewClient, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(authWebViewClient.getClass().getCanonicalName());
        sb.append("@");
        sb.append(authWebViewClient.hashCode());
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
        return com_sina_weibo_sdk_web_client_AuthWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(authWebViewClient, webView, str);
    }

    public static boolean com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(AuthWebViewClient authWebViewClient, WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return authWebViewClient.com_sina_weibo_sdk_web_client_AuthWebViewClient__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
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
        sb.append(authWebViewClient.getClass().getCanonicalName());
        sb.append("@");
        sb.append(authWebViewClient.hashCode());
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
        return authWebViewClient.com_sina_weibo_sdk_web_client_AuthWebViewClient__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
    }

    public static void INVOKESPECIAL_com_sina_weibo_sdk_web_client_AuthWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(BaseWebViewClient baseWebViewClient, WebView webView, String str, Bitmap bitmap) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        LogUtil.d("AuthWebViewClient", "onReceivedError");
        WebViewRequestCallback webViewRequestCallback = this.requestCallback;
        if (webViewRequestCallback != null) {
            webViewRequestCallback.onReceivedErrorCallBack(webView, i, str, str2);
        }
    }
}
