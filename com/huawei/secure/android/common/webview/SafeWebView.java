package com.huawei.secure.android.common.webview;

import X.C0WN4;
import X.C0XNL;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.huawei.secure.android.common.util.LogsUtil;
import com.huawei.secure.android.common.webview.WebViewLoadCallBack;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.H5UrlCheckLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class SafeWebView extends WebView {
    public String a;
    public String[] b;
    public String[] c;
    public String[] d;
    public WebViewLoadCallBack e;

    /* renamed from: com_huawei_secure_android_common_webview_SafeWebView_-1193149918_android_webkit_WebView_loadUrl_super, reason: not valid java name */
    public static void m722x1235b2ef(WebView webView, String str) {
        if (HeliosOptimize.shouldSkip(8400104, webView)) {
            super.loadUrl(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
            super.loadUrl(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-1193149918);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.loadUrl(str);
    }

    /* renamed from: com_huawei_secure_android_common_webview_SafeWebView_-997322509_android_webkit_WebView_setWebViewClient_super, reason: not valid java name */
    public static void m723x3edb6e16(WebView webView, WebViewClient webViewClient) {
        if (HeliosOptimize.shouldSkip(8400105, webView)) {
            super.setWebViewClient(webViewClient);
            return;
        }
        Object[] objArr = {webViewClient};
        if (HeliosOptimize.shouldSkip(8400105, webView, objArr)) {
            super.setWebViewClient(webViewClient);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
        extraInfo.setHashTokenValue(-997322509);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400105, "android/webkit/WebView", "setWebViewClient", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.setWebViewClient(webViewClient);
    }

    public static void com_huawei_secure_android_common_webview_SafeWebView_1888400293_android_webkit_WebView_loadUrl_super(WebView webView, String str, Map map) {
        if (HeliosOptimize.shouldSkip(8400104, webView)) {
            super.loadUrl(str, map);
            return;
        }
        Object[] objArr = {str, map};
        if (HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
            super.loadUrl(str, map);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
        extraInfo.setHashTokenValue(1888400293);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.loadUrl(str, map);
    }

    public void com_huawei_secure_android_common_webview_SafeWebView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_huawei_secure_android_common_webview_SafeWebView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(this);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public String getDefaultErrorPage() {
        return this.a;
    }

    public WebViewLoadCallBack getWebViewLoadCallBack() {
        return this.e;
    }

    private void a() throws JSONException {
        SafeWebSettings.initWebviewAndSettings(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this, null);
    }

    public String[] getWhitelist() {
        String[] strArr = this.b;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public String[] getWhitelistNotMatchSubDomain() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public String[] getWhitelistNotMathcSubDomain() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public String[] getWhitelistWithPath() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public void setDefaultErrorPage(String str) {
        this.a = str;
    }

    public void setWebViewLoadCallBack(WebViewLoadCallBack webViewLoadCallBack) {
        this.e = webViewLoadCallBack;
    }

    public static class b implements DialogInterface.OnClickListener {
        public final SslErrorHandler a;

        public b(SslErrorHandler sslErrorHandler) {
            this.a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.a.cancel();
        }
    }

    public static class c implements DialogInterface.OnClickListener {
        public final SslErrorHandler a;

        public c(SslErrorHandler sslErrorHandler) {
            this.a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.a.proceed();
        }
    }

    private boolean a(String str) {
        return URLUtil.isHttpUrl(str);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) throws JSONException {
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient(this, new d(webViewClient, true));
    }

    public void setWhitelist(String[] strArr) {
        String[] strArr2;
        if (strArr == null) {
            strArr2 = null;
        } else {
            strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        this.b = strArr2;
    }

    public void setWhitelistNotMatchSubDomain(String[] strArr) {
        String[] strArr2;
        if (strArr == null) {
            strArr2 = null;
        } else {
            strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        this.c = strArr2;
    }

    public void setWhitelistNotMathcSubDomain(String[] strArr) {
        String[] strArr2;
        if (strArr == null) {
            strArr2 = null;
        } else {
            strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        this.c = strArr2;
    }

    public void setWhitelistWithPath(String[] strArr) {
        String[] strArr2;
        if (strArr == null) {
            strArr2 = null;
        } else {
            strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        this.d = strArr2;
    }

    public static void com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(SafeWebView safeWebView) {
        if (C0WN4.LIZIZ(safeWebView, HostLancetType.WebViewLancet)) {
            safeWebView.com_huawei_secure_android_common_webview_SafeWebView__onDetachedFromWindow$___twin___();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(safeWebView);
            safeWebView.com_huawei_secure_android_common_webview_SafeWebView__onDetachedFromWindow$___twin___();
        }
    }

    public boolean isWhiteListUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            LogsUtil.e("SafeWebView", "url is null");
            return false;
        }
        if (!URLUtil.isNetworkUrl(str)) {
            return true;
        }
        String[] whitelistWithPath = getWhitelistWithPath();
        String[] whitelistNotMatchSubDomain = getWhitelistNotMatchSubDomain();
        String[] whitelist = getWhitelist();
        if (whitelistWithPath != null && whitelistWithPath.length != 0) {
            return UriUtil.isUrlHostAndPathInWhitelist(str, whitelistWithPath);
        }
        if (whitelistNotMatchSubDomain != null && whitelistNotMatchSubDomain.length != 0) {
            return UriUtil.isUrlHostSameWhitelist(str, whitelistNotMatchSubDomain);
        }
        return UriUtil.isUrlHostInWhitelist(str, whitelist);
    }

    public SafeWebView(Context context) throws JSONException {
        super(context);
        a();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (a(str)) {
            if (!TextUtils.isEmpty(this.a)) {
                INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, this.a);
                return;
            } else {
                if (getWebViewLoadCallBack() == null) {
                    return;
                }
                getWebViewLoadCallBack().onCheckError(str, WebViewLoadCallBack.ErrorCode.HTTP_URL);
                return;
            }
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, str);
    }

    public SafeWebView(Context context, AttributeSet attributeSet) throws JSONException {
        super(context, attributeSet);
        a();
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(webView, str);
    }

    public final class d extends WebViewClient {
        public WebViewClient a;
        public boolean b;

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(this, webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(this, webView, str);
        }

        public WebResourceResponse com_huawei_secure_android_common_webview_SafeWebView$d__shouldInterceptRequest$___twin___(WebView webView, String str) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                return webViewClient.shouldInterceptRequest(webView, str);
            }
            return super.shouldInterceptRequest(webView, str);
        }

        public boolean com_huawei_secure_android_common_webview_SafeWebView$d__shouldOverrideUrlLoading$___twin___(WebView webView, String str) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideUrlLoading(webView, str);
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onLoadResource(webView, str);
            } else {
                super.onLoadResource(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onPageCommitVisible(webView, str);
            } else {
                super.onPageCommitVisible(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onPageFinished(webView, str);
            } else {
                super.onPageFinished(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
            } else {
                super.onReceivedClientCertRequest(webView, clientCertRequest);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onUnhandledKeyEvent(webView, keyEvent);
            } else {
                super.onUnhandledKeyEvent(webView, keyEvent);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
            }
            return super.shouldOverrideKeyEvent(webView, keyEvent);
        }

        public WebResourceResponse com_huawei_secure_android_common_webview_SafeWebView$d__shouldInterceptRequest$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                return webViewClient.shouldInterceptRequest(webView, webResourceRequest);
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        public boolean com_huawei_secure_android_common_webview_SafeWebView$d__shouldOverrideUrlLoading$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }
            super.onRenderProcessGone(webView, renderProcessGoneDetail);
            return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
        }

        public d(WebViewClient webViewClient, boolean z) {
            this.a = webViewClient;
            this.b = z;
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.doUpdateVisitedHistory(webView, str, z);
            } else {
                super.doUpdateVisitedHistory(webView, str, z);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onFormResubmission(webView, message, message2);
            } else {
                super.onFormResubmission(webView, message, message2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            } else {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f, float f2) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onScaleChanged(webView, f, f2);
            } else {
                super.onScaleChanged(webView, f, f2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onTooManyRedirects(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onTooManyRedirects(webView, message, message2);
            } else {
                super.onTooManyRedirects(webView, message, message2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null && !this.b) {
                webViewClient.onPageStarted(webView, str, bitmap);
            } else if (!SafeWebView.this.isWhiteListUrl(str)) {
                SafeWebView.this.onCheckError(webView, str);
            } else {
                super.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
            } else {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        }

        public static boolean com_huawei_secure_android_common_webview_SafeWebView$d_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(d dVar, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldOverrideUrlLoading$___twin___(webView, str);
            }
            if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                System.nanoTime();
                boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                System.nanoTime();
                if (zShouldOverrideUrlLoading) {
                    return true;
                }
            }
            return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldOverrideUrlLoading$___twin___(webView, str);
        }

        public static boolean com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(d dVar, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                return com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(dVar, webView, str);
            }
            boolean zCom_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading = com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(dVar, webView, str);
            if (zCom_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading) {
                return true;
            }
            try {
                return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
            } catch (Throwable unused) {
                return zCom_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading;
            }
        }

        public static WebResourceResponse com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(d dVar, WebView webView, WebResourceRequest webResourceRequest) {
            if (!NetWorkMonitorGlobalConfig.isReady()) {
                return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldInterceptRequest$___twin___(webView, webResourceRequest);
            }
            InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
            if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                return interceptContextOnShouldInterceptRequest.getResponse();
            }
            if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                throw interceptContextOnShouldInterceptRequest.getException();
            }
            return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
        }

        public static boolean com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(d dVar, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                return com_huawei_secure_android_common_webview_SafeWebView$d_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(dVar, webView, str);
            }
            boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dVar.getClass().getCanonicalName());
            sb.append("@");
            sb.append(dVar.hashCode());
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
            return com_huawei_secure_android_common_webview_SafeWebView$d_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(dVar, webView, str);
        }

        public static WebResourceResponse com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(d dVar, WebView webView, String str) {
            if (!NetWorkMonitorGlobalConfig.isReady()) {
                return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldInterceptRequest$___twin___(webView, str);
            }
            InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
            if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                return interceptContextOnShouldInterceptRequestUrl.getResponse();
            }
            if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                throw interceptContextOnShouldInterceptRequestUrl.getException();
            }
            return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
        }

        public static boolean com_huawei_secure_android_common_webview_SafeWebView$d_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(d dVar, WebView webView, WebResourceRequest webResourceRequest) {
            String string;
            if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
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
            sb.append(dVar.getClass().getCanonicalName());
            sb.append("@");
            sb.append(dVar.hashCode());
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
            return dVar.com_huawei_secure_android_common_webview_SafeWebView$d__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, i, str, str2);
            } else {
                super.onReceivedError(webView, i, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            } else {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
            } else {
                super.onReceivedLoginRequest(webView, str, str2, str3);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
            WebViewClient webViewClient = this.a;
            if (webViewClient != null) {
                webViewClient.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
            } else {
                super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
            }
        }
    }

    public void setWebViewClient(WebViewClient webViewClient, boolean z) throws JSONException {
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient(this, new d(webViewClient, z));
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public static boolean com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SafeWebView safeWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(safeWebView.com_huawei_secure_android_common_webview_SafeWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, safeWebView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (a(str)) {
            if (!TextUtils.isEmpty(this.a)) {
                INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, this.a, map);
                return;
            } else {
                if (getWebViewLoadCallBack() == null) {
                    return;
                }
                getWebViewLoadCallBack().onCheckError(str, WebViewLoadCallBack.ErrorCode.HTTP_URL);
                return;
            }
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(this, str, map);
    }

    public final void onCheckError(WebView webView, String str) {
        LogsUtil.e("SafeWebView", "onCheckError url is not in white list ", str);
        webView.stopLoading();
        String defaultErrorPage = getDefaultErrorPage();
        if (!TextUtils.isEmpty(defaultErrorPage)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, defaultErrorPage);
        } else {
            if (getWebViewLoadCallBack() == null) {
                return;
            }
            getWebViewLoadCallBack().onCheckError(str, WebViewLoadCallBack.ErrorCode.URL_NOT_IN_WHITE_LIST);
        }
    }

    @Override // android.webkit.WebView
    public void postUrl(String str, byte[] bArr) {
        if (a(str)) {
            if (!TextUtils.isEmpty(this.a)) {
                INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_postUrl(this, this.a, bArr);
                return;
            } else {
                if (getWebViewLoadCallBack() == null) {
                    return;
                }
                getWebViewLoadCallBack().onCheckError(str, WebViewLoadCallBack.ErrorCode.HTTP_URL);
                return;
            }
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_postUrl(this, str, bArr);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            m722x1235b2ef(webView, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        m722x1235b2ef(webView, str);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(WebView webView, WebViewClient webViewClient) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            m723x3edb6e16(webView, webViewClient);
            return;
        }
        if (WebViewCSRFSettings.INSTANCE.get() && webViewClient != null) {
            WebSettings settings = webView.getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                settings.setUserAgentString(sb.toString());
            }
        }
        m723x3edb6e16(webView, webViewClient);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient(WebView webView, WebViewClient webViewClient) throws JSONException {
        if ((webView instanceof SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException unused) {
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, webViewClient);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(WebView webView, String str, Map map) {
        H5UrlCheckLancet.safeCheckUrl(str);
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(webView, str, map);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            com_huawei_secure_android_common_webview_SafeWebView_1888400293_android_webkit_WebView_loadUrl_super(webView, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        com_huawei_secure_android_common_webview_SafeWebView_1888400293_android_webkit_WebView_loadUrl_super(webView, str, map);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, map);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_postUrl(WebView webView, String str, byte[] bArr) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            super.postUrl(str, bArr);
            return;
        }
        String strOnPostUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onPostUrl(webView, str);
        if (!TextUtils.isEmpty(strOnPostUrl)) {
            str = strOnPostUrl;
        }
        super.postUrl(str, bArr);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl(webView, str, map);
    }

    public static void INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        INVOKESPECIAL_com_huawei_secure_android_common_webview_SafeWebView_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl(webView, str, map);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, webView);
        }
    }

    public SafeWebView(Context context, AttributeSet attributeSet, int i) throws JSONException {
        super(context, attributeSet, i);
        a();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }

    public SafeWebView(Context context, AttributeSet attributeSet, int i, int i2) throws JSONException {
        super(context, attributeSet, i, i2);
        a();
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (a(str)) {
            if (!TextUtils.isEmpty(this.a)) {
                super.loadDataWithBaseURL(this.a, str2, str3, str4, str5);
                return;
            } else {
                if (getWebViewLoadCallBack() == null) {
                    return;
                }
                getWebViewLoadCallBack().onCheckError(str, WebViewLoadCallBack.ErrorCode.HTTP_URL);
                return;
            }
        }
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public final void showNoticeWhenSSLErrorOccurred(String str, String str2, String str3, String str4, SslErrorHandler sslErrorHandler) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        if (!TextUtils.isEmpty(str)) {
            builder.setTitle(str);
        }
        c cVar = new c(sslErrorHandler);
        b bVar = new b(sslErrorHandler);
        builder.setMessage(str2);
        builder.setPositiveButton(str3, cVar);
        builder.setNegativeButton(str4, bVar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
    }
}
