package com.bytedance.lynx.webview.internal;

import X.C0WN4;
import X.C19828912bM;
import X.C19829212bP;
import X.C21703219pz;
import X.C21710819rD;
import X.C21710919rE;
import X.C21711019rF;
import X.C21711119rG;
import X.C21711619rL;
import X.C452970Him;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.lynx.webview.glue.TTRenderProcessGoneDetail;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.TTAdblockContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class WebViewClientWrapper extends WebViewClient {
    public volatile String mAdblockContentFilter;
    public WebViewClient mClient;
    public volatile int mLoadUrlCount;
    public volatile boolean mRecvOnPageStarted;
    public IWebViewExtension.RenderProcessGoneListener mRenderProcessGoneListener;
    public volatile String mUrl;
    public Exception mWebViewCreateExcepton;

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(this, webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(this, webView, str);
    }

    public void setListener(IWebViewExtension.RenderProcessGoneListener renderProcessGoneListener) {
        this.mRenderProcessGoneListener = renderProcessGoneListener;
    }

    public void setWebViewCreateExcepton(Exception exc) {
        this.mWebViewCreateExcepton = exc;
    }

    public WebViewClientWrapper(WebViewClient webViewClient) {
        this.mClient = webViewClient;
    }

    private boolean isNeedAdblock(WebResourceResponse webResourceResponse) {
        Map<String, String> responseHeaders;
        if (webResourceResponse == null || (responseHeaders = webResourceResponse.getResponseHeaders()) == null || !responseHeaders.containsKey("ttweb_adblock")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.19rH] */
    private TTWebSdk.QuickAppHandler.QuickAppAction actionByQuickAppCheck(WebView webView) {
        C21710819rD c21710819rD;
        final AtomicReference atomicReference = new AtomicReference(TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_PROCEED);
        ?? r5 = new ValueCallback<TTWebSdk.QuickAppHandler.QuickAppAction>() { // from class: X.19rH
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction quickAppAction) {
                atomicReference.set(quickAppAction);
            }
        };
        C21711119rG c21711119rG = C21711619rL.LIZ;
        c21711119rG.getClass();
        try {
            Integer numValueOf = Integer.valueOf(webView.hashCode());
            synchronized (c21711119rG.LIZ) {
                C21710819rD c21710819rD2 = c21711119rG.LIZIZ.get(numValueOf);
                c21710819rD = c21710819rD2;
                if (c21710819rD2 == null) {
                    C21710819rD c21710819rD3 = new C21710819rD();
                    c21711119rG.LIZIZ.put(numValueOf, c21710819rD3);
                    c21710819rD = c21710819rD3;
                }
            }
            c21710819rD.LIZ(webView, r5);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.QuickAppDialogManager", "allowJumpQuickApp", "java/lang/Exception", ProfileManager.VERSION);
            r5.onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_PROCEED);
        }
        return (TTWebSdk.QuickAppHandler.QuickAppAction) atomicReference.get();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        this.mClient.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        this.mClient.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.mClient.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.mClient.onUnhandledKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return this.mClient.shouldOverrideKeyEvent(webView, keyEvent);
    }

    public boolean com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldOverrideUrlLoading$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
        C452970Him.LIZ("shouldOverrideUrlLoading", webView, webResourceRequest);
        return this.mClient.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C452970Him.LIZ("onPageFinished", webView, str);
        C21703219pz.LJ.LIZJ++;
        this.mClient.onPageFinished(webView, str);
    }

    public boolean com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldOverrideUrlLoading$___twin___(WebView webView, String str) {
        C452970Him.LIZ("shouldOverrideUrlLoading", webView, str);
        return this.mClient.shouldOverrideUrlLoading(webView, str);
    }

    public void injectContentFilter(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strEncodeToString = Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:(function() {function SccInjectContentFilter() {   var parent = document.getElementsByTagName('head').item(0);   if (parent == null) return;   var style = document.createElement('style');   style.type = 'text/css';   style.innerHTML =  window.atob('");
            sb.append(strEncodeToString);
            sb.append("');   parent.appendChild(style);}var head = document.getElementsByTagName('head').item(0);if (head != null) {   SccInjectContentFilter();} else {   document.addEventListener('DOMContentLoaded', SccInjectContentFilter);}return true;})()");
            webView.evaluateJavascript(StringBuilderCache.release(sb), new ValueCallback<String>() { // from class: X.19os
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str2) throws JSONException {
                    EventStatistics.LJ(EventType.ADBLOCK_CONTENT_FILTER_INSERT, str2);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.WebViewClientWrapper", "injectContentFilter", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public WebResourceResponse com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldInterceptRequest$___twin___(WebView webView, String str) throws ExecutionException, InterruptedException, TimeoutException {
        C19829212bP c19829212bP;
        C452970Him.LIZ("shouldInterceptRequest", webView, str);
        if (TTWebSdk.isTTWebView(webView)) {
            return this.mClient.shouldInterceptRequest(webView, str);
        }
        C21710919rE c21710919rE = C21711019rF.LIZIZ;
        if (c21710919rE != null && (c19829212bP = c21710919rE.a) != null) {
            if (C21711019rF.LIZ != null && C21711019rF.LIZ.get(webView) != null) {
                C19828912bM c19828912bMLIZJ = c19829212bP.LIZJ(str);
                if (c19828912bMLIZJ == null) {
                    return this.mClient.shouldInterceptRequest(webView, str);
                }
                if (c19828912bMLIZJ.LIZ()) {
                    C21710919rE c21710919rE2 = C21711019rF.LIZIZ;
                    if (c21710919rE2 != null) {
                        c21710919rE2.LIZ(str, c19828912bMLIZJ);
                    }
                    if (c19828912bMLIZJ.LJII) {
                        return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
                    }
                }
                WebResourceResponse webResourceResponseShouldInterceptRequest = this.mClient.shouldInterceptRequest(webView, str);
                if (webResourceResponseShouldInterceptRequest == null) {
                    return c19829212bP.LJI(str);
                }
                return webResourceResponseShouldInterceptRequest;
            }
            return this.mClient.shouldInterceptRequest(webView, str);
        }
        return this.mClient.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) throws JSONException, IOException {
        boolean zOnRenderProcessGone;
        C452970Him.LIZ("onRenderProcessGone", webView, renderProcessGoneDetail);
        if (this.mRenderProcessGoneListener != null) {
            zOnRenderProcessGone = this.mRenderProcessGoneListener.onRenderProcessGone(webView, new TTRenderProcessGoneDetail(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit()));
        } else {
            zOnRenderProcessGone = this.mClient.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        if (!zOnRenderProcessGone && this.mWebViewCreateExcepton != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            this.mWebViewCreateExcepton.printStackTrace(printWriter);
            EventStatistics.LJ(EventType.RENDER_PROCESS_GONE_RET_FALSE, stringWriter.toString());
            try {
                stringWriter.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.WebViewClientWrapper", "orenprgon", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            printWriter.close();
        }
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    public WebResourceResponse com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldInterceptRequest$___twin___(WebView webView, WebResourceRequest webResourceRequest) throws JSONException {
        boolean z;
        C21710919rE c21710919rE;
        C19829212bP c19829212bP;
        String string;
        C19828912bM c19828912bMLIZJ;
        String str;
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            this.mRecvOnPageStarted = false;
            if (TTWebSdk.isWebSdkInit()) {
                final TTAdblockContext tTAdblockContext = TTWebContext.getInstance().LJI;
                if (tTAdblockContext.LIZ.compareAndSet(false, true)) {
                    EventStatistics.LJ(EventType.ADBLOCK_EFFECTIVE, Boolean.valueOf(TTAdblockContext.LIZJ()));
                    TTWebContext.LJIJJ(new Runnable() { // from class: X.19qH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            EventType eventType = EventType.ADBLOCK_EFFECTIVE_DELAY;
                            tTAdblockContext.getClass();
                            EventStatistics.LJ(eventType, Boolean.valueOf(TTAdblockContext.LIZJ()));
                        }
                    }, Setting.LIZLLL().LJ(10, "report_adblock_status_delay") * 1000);
                }
            }
        }
        if (webResourceRequest != null && webResourceRequest.getRequestHeaders() != null && webResourceRequest.getRequestHeaders().containsKey("ttweb_quickapp")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            TTWebSdk.QuickAppHandler.QuickAppAction quickAppActionActionByQuickAppCheck = actionByQuickAppCheck(webView);
            if (quickAppActionActionByQuickAppCheck == TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_CANCEL) {
                str = "cancel";
            } else if (quickAppActionActionByQuickAppCheck == TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_COMPLAIN) {
                str = "complain";
            } else if (quickAppActionActionByQuickAppCheck == TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_PROCEED) {
                str2 = "proceed";
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
            HashMap map = new HashMap();
            map.put("ttweb_quickapp", str);
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequestInternal = shouldInterceptRequestInternal(webView, webResourceRequest);
        if (z) {
            if (webResourceResponseShouldInterceptRequestInternal == null) {
                webResourceResponseShouldInterceptRequestInternal = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
            }
            if (webResourceResponseShouldInterceptRequestInternal.getResponseHeaders() == null) {
                webResourceResponseShouldInterceptRequestInternal.setResponseHeaders(new HashMap());
            }
            webResourceResponseShouldInterceptRequestInternal.getResponseHeaders().put("ttweb_quickapp", str2);
        }
        if (webResourceRequest != null && webResourceRequest.isForMainFrame() && !TTWebSdk.isTTWebView(webView) && (c21710919rE = C21711019rF.LIZIZ) != null && (c19829212bP = c21710919rE.a) != null && C21711019rF.LIZ != null && C21711019rF.LIZ.get(webView) != null && (c19828912bMLIZJ = c19829212bP.LIZJ((string = webResourceRequest.getUrl().toString()))) != null && c19828912bMLIZJ.LJIIIZ != null) {
            if (c19828912bMLIZJ.LIZ()) {
                C21710919rE c21710919rE2 = C21711019rF.LIZIZ;
                if (c21710919rE2 != null) {
                    c21710919rE2.LIZ(string, c19828912bMLIZJ);
                }
                if (c19828912bMLIZJ.LJII) {
                    return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
                }
            }
            if (webResourceResponseShouldInterceptRequestInternal == null) {
                return c19829212bP.LJI(string);
            }
        }
        return webResourceResponseShouldInterceptRequestInternal;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.webkit.WebResourceResponse shouldInterceptRequestInternal(android.webkit.WebView r14, android.webkit.WebResourceRequest r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.WebViewClientWrapper.shouldInterceptRequestInternal(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.mClient.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        this.mClient.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.mClient.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        this.mClient.onScaleChanged(webView, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        this.mClient.onTooManyRedirects(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C452970Him.LIZ("onReceivedError", webView, webResourceRequest, webResourceError);
        this.mClient.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        C452970Him.LIZ("onReceivedHttpError", webView, webResourceRequest, webResourceResponse);
        this.mClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    public static boolean com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(WebViewClientWrapper webViewClientWrapper, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldOverrideUrlLoading$___twin___(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldOverrideUrlLoading$___twin___(webView, str);
    }

    public static boolean com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(WebViewClientWrapper webViewClientWrapper, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(webViewClientWrapper, webView, str);
        }
        boolean zCom_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading = com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(webViewClientWrapper, webView, str);
        if (zCom_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.WebViewClientWrapper", "com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return zCom_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C452970Him.LIZ("onPageStarted", webView, str, bitmap);
        C21703219pz.LJ.LIZIZ++;
        this.mUrl = str;
        this.mRecvOnPageStarted = true;
        this.mClient.onPageStarted(webView, str, bitmap);
        if (this.mAdblockContentFilter != null) {
            injectContentFilter(webView, this.mAdblockContentFilter);
            this.mAdblockContentFilter = null;
        }
    }

    public static WebResourceResponse com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(WebViewClientWrapper webViewClientWrapper, WebView webView, String str) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldInterceptRequest$___twin___(webView, str);
        }
        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
            return interceptContextOnShouldInterceptRequestUrl.getResponse();
        }
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
            throw interceptContextOnShouldInterceptRequestUrl.getException();
        }
        return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
    }

    public static boolean com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(WebViewClientWrapper webViewClientWrapper, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(webViewClientWrapper, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webViewClientWrapper.getClass().getCanonicalName());
        sb.append("@");
        sb.append(webViewClientWrapper.hashCode());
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
        return com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(webViewClientWrapper, webView, str);
    }

    public static WebResourceResponse com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(WebViewClientWrapper webViewClientWrapper, WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldInterceptRequest$___twin___(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    public static boolean com_bytedance_lynx_webview_internal_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(WebViewClientWrapper webViewClientWrapper, WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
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
        sb.append(webViewClientWrapper.getClass().getCanonicalName());
        sb.append("@");
        sb.append(webViewClientWrapper.hashCode());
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
        return webViewClientWrapper.com_bytedance_lynx_webview_internal_WebViewClientWrapper__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.mClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.mClient.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        this.mClient.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        C452970Him.LIZ("onReceivedError", webView, Integer.valueOf(i), str, str2);
        this.mClient.onReceivedError(webView, i, str, str2);
    }
}
