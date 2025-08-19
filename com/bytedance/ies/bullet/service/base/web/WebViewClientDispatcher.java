package com.bytedance.ies.bullet.service.base.web;

import X.C0WN4;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes26.dex */
public class WebViewClientDispatcher extends WebViewClient {
    public ArgusWebDelegateAdapter LIZIZ;
    public final Set<String> LIZ = new LinkedHashSet();
    public final CopyOnWriteArrayList<WebViewClientDelegate> LIZJ = new CopyOnWriteArrayList<>();

    public final CopyOnWriteArrayList<WebViewClientDelegate> getWebViewClientDelegates() {
        return this.LIZJ;
    }

    public final void clear() {
        this.LIZJ.clear();
    }

    public final void addWebViewClient(WebViewClientDelegate webViewClient) {
        Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
        this.LIZJ.add(webViewClient);
    }

    public final void addWebViewClient(int i, WebViewClientDelegate webViewClient) {
        Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
        this.LIZJ.add(i, webViewClient);
    }

    public final WebResourceResponse LIZIZ(WebView webView, String str) {
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().shouldInterceptRequest(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "com_bytedance_ies_bullet_service_base_web_WebViewClientDispatcher__shouldInterceptRequest$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public final boolean LIZJ(WebView webView, WebResourceRequest webResourceRequest) {
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().shouldOverrideUrlLoading(webView, webResourceRequest);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "com_bytedance_ies_bullet_service_base_web_WebViewClientDispatcher__shouldOverrideUrlLoading$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    public final boolean LIZLLL(WebView webView, String str) {
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().shouldOverrideUrlLoading(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "com_bytedance_ies_bullet_service_base_web_WebViewClientDispatcher__shouldOverrideUrlLoading$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLoadResource(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "olores2", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onPageCommitVisible(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "opagcom11vis", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onRenderProcessGone(webView, renderProcessGoneDetail);
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "orenprgon", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LJFF(this, webView, str);
        }
        if (LJFF(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.web.web9", "com_bytedance_ies_bullet_service_base_web_WebViewClientDispatcher_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LIZIZ(webView, str);
        }
        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
            return interceptContextOnShouldInterceptRequestUrl.getResponse();
        }
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
            throw interceptContextOnShouldInterceptRequestUrl.getException();
        }
        return LIZIZ(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZJ(webView, webResourceRequest);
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
        sb.append(getClass().getCanonicalName());
        sb.append("@");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" originUrl: ");
        sb2.append(url);
        StringBuilderCache.release(sb2);
        if (!zShouldOverrideUrlLoading) {
            if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
                return true;
            }
            return LIZJ(webView, webResourceRequest);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse LIZ(android.webkit.WebView r9, android.webkit.WebResourceRequest r10) {
        /*
            r8 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate> r0 = r8.LIZJ
            java.util.Iterator r7 = r0.iterator()
            r5 = 0
            r4 = r5
        L8:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r7.next()
            com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate r0 = (com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate) r0
            android.webkit.WebResourceResponse r4 = r0.shouldInterceptRequest(r9, r10)     // Catch: com.bytedance.ies.bullet.service.base.YieldError -> L19
            goto L8
        L19:
            r6 = move-exception
            java.lang.String r3 = "c.b.ie.bul.se.ba.web.web9"
            java.lang.String r2 = "com_bytedance_ies_bullet_service_base_web_WebViewClientDispatcher__shouldInterceptRequest$___twin___"
            java.lang.String r1 = "com/bytedance/ies/bullet/service/base/YieldError"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)
            goto L8
        L26:
            boolean r0 = com.bytedance.ies.bullet.service.base.IConditionCallKt.enableWebTokenAuthLogic()
            if (r0 == 0) goto L6f
            r7 = 0
            if (r10 == 0) goto L9e
            boolean r1 = r10.isForMainFrame()
            r0 = 1
            if (r1 != r0) goto L9e
        L36:
            if (r0 == 0) goto L6f
            com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter r1 = r8.LIZIZ
            if (r1 == 0) goto L6e
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.ies.argus.api.ArgusWebDelegate r6 = r1.LIZ
            if (r6 == 0) goto L9c
            X.0pei r2 = new X.0pei
            r2.<init>(r9, r10, r4, r8)
            kotlin.Lazy<com.bytedance.ies.argus.repository.ArgusConfigManager> r0 = com.bytedance.ies.argus.repository.ArgusConfigManager.LJIIJJI
            com.bytedance.ies.argus.repository.ArgusConfigManager r0 = X.C1522490pc4.LIZ()
            com.bytedance.ies.argus.bean.ArgusWebViewAspect r1 = com.bytedance.ies.argus.bean.ArgusWebViewAspect.SHOULD_INTERCEPT_RESPONSE
            boolean r0 = r0.LIZ(r1)
            if (r0 == 0) goto L76
            X.0peY r2 = new X.0peY
            r0 = 3
            r2.<init>(r5, r0)
            com.bytedance.ies.argus.bean.ArgusCommonVerifyReason r1 = com.bytedance.ies.argus.bean.ArgusCommonVerifyReason.DISABLE_BY_RECOVERY
            r0 = 6
            X.C1524030peY.LJFF(r2, r1, r5, r0)
        L64:
            REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a r0 = r2.LIZIZ
            X.0peq r0 = (X.C1524210peq) r0
            if (r0 == 0) goto L9c
            android.webkit.WebResourceResponse r5 = r0.LIZIZ
            if (r5 == 0) goto L9c
        L6e:
            r4 = r5
        L6f:
            if (r4 != 0) goto L75
            android.webkit.WebResourceResponse r4 = super.shouldInterceptRequest(r9, r10)
        L75:
            return r4
        L76:
            com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter$VerifyHandler r3 = r6.LJ(r1, r2)
            com.bytedance.ies.argus.bean.AspectContext<PARAMS extends com.bytedance.ies.argus.api.params.BaseAspectParams<REWRITE_PAYLOAD>, REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a> r1 = r3.LIZIZ
            r1.LJ = r7
            com.bytedance.ies.argus.bean.AspectContext$Companion$TraceType r2 = com.bytedance.ies.argus.bean.AspectContext.Companion.TraceType.ASPECT_VERIFY
            com.bytedance.ies.argus.bean.AspectContext$Companion$TraceStage r0 = com.bytedance.ies.argus.bean.AspectContext.Companion.TraceStage.START
            r1.LIZJ(r2, r0, r5)
            com.bytedance.ies.argus.bean.AspectContext<PARAMS extends com.bytedance.ies.argus.api.params.BaseAspectParams<REWRITE_PAYLOAD>, REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a> r0 = r3.LIZIZ
            r3.LIZIZ()
            r6.LIZIZ(r0)
            com.bytedance.ies.argus.bean.AspectContext<PARAMS extends com.bytedance.ies.argus.api.params.BaseAspectParams<REWRITE_PAYLOAD>, REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a> r1 = r3.LIZIZ
            com.bytedance.ies.argus.bean.AspectContext$Companion$TraceStage r0 = com.bytedance.ies.argus.bean.AspectContext.Companion.TraceStage.END
            r1.LIZJ(r2, r0, r5)
            r3.LIZ(r5)
            X.0peY r2 = r3.LIZIZ()
            goto L64
        L9c:
            r5 = r4
            goto L6e
        L9e:
            r0 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.base.web.WebViewClientDispatcher.LIZ(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r6.LIZ.contains(r8) != false) goto L25;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageFinished(android.webkit.WebView r7, java.lang.String r8) {
        /*
            r6 = this;
            super.onPageFinished(r7, r8)
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "WebViewClientDispatcher:onPageFinished,url="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ",WebViewUrl="
            r1.append(r0)
            r0 = 0
            if (r7 == 0) goto L1d
            java.lang.String r0 = r7.getUrl()
        L1d:
            java.lang.String r2 = ""
            if (r0 != 0) goto L22
            r0 = r2
        L22:
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "XWebKit"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r3.printLog(r4, r0, r1)
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r0.instance()
            java.lang.Class<com.bytedance.ies.bullet.service.base.ISettingService> r0 = com.bytedance.ies.bullet.service.base.ISettingService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r1.get(r0)
            com.bytedance.ies.bullet.service.base.ISettingService r0 = (com.bytedance.ies.bullet.service.base.ISettingService) r0
            if (r0 == 0) goto L4c
            com.bytedance.ies.bullet.service.base.BulletSettings r0 = r0.provideBulletSettings()
            if (r0 == 0) goto L4c
            boolean r0 = r0.getEnableFinishOnce()
            if (r0 == 0) goto L85
        L4c:
            if (r7 == 0) goto L63
            java.lang.String r0 = r7.getUrl()
            if (r0 == 0) goto L63
            java.util.Set<java.lang.String> r1 = r6.LIZ
            java.lang.String r0 = r7.getUrl()
            if (r0 == 0) goto L5d
            r2 = r0
        L5d:
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto L6d
        L63:
            if (r8 == 0) goto L85
            java.util.Set<java.lang.String> r0 = r6.LIZ
            boolean r0 = r0.contains(r8)
            if (r0 == 0) goto L85
        L6d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "WebViewClientDispatcher:onPageFinished but already finish,url="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "XWebKit"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r3.printLog(r2, r0, r1)
            return
        L85:
            if (r7 == 0) goto L92
            java.lang.String r1 = r7.getUrl()
            if (r1 == 0) goto L92
            java.util.Set<java.lang.String> r0 = r6.LIZ
            r0.add(r1)
        L92:
            if (r8 == 0) goto L99
            java.util.Set<java.lang.String> r0 = r6.LIZ
            r0.add(r8)
        L99:
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate> r0 = r6.LIZJ
            java.util.Iterator r5 = r0.iterator()
        L9f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r5.next()
            android.webkit.WebViewClient r0 = (android.webkit.WebViewClient) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(r0, r7, r8)     // Catch: com.bytedance.ies.bullet.service.base.YieldError -> Laf
            goto L9f
        Laf:
            r4 = move-exception
            java.lang.String r3 = "com/bytedance/ies/bullet/service/base/YieldError"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.se.ba.web.web9"
            java.lang.String r0 = "opagfin2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L9f
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.base.web.WebViewClientDispatcher.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LIZ(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return LIZ(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    public static boolean LJ(WebViewClientDispatcher webViewClientDispatcher, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return webViewClientDispatcher.LIZLLL(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return webViewClientDispatcher.LIZLLL(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "orec3hter", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedSslError(webView, sslErrorHandler, sslError);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "orec3ssler", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    public static boolean LJFF(WebViewClientDispatcher webViewClientDispatcher, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LJ(webViewClientDispatcher, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webViewClientDispatcher.getClass().getCanonicalName());
        sb.append("@");
        sb.append(webViewClientDispatcher.hashCode());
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
        return LJ(webViewClientDispatcher, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String url;
        super.onPageStarted(webView, str, bitmap);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebViewClientDispatcher:onPageStarted,url=");
        sb.append(str);
        sb.append(",WebViewUrl=");
        String url2 = null;
        if (webView == null || (url = webView.getUrl()) == null) {
            url = "";
        }
        sb.append(url);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XWebKit");
        TypeIntrinsics.asMutableCollection(this.LIZ).remove(str);
        Set<String> set = this.LIZ;
        if (webView != null) {
            url2 = webView.getUrl();
        }
        TypeIntrinsics.asMutableCollection(set).remove(url2);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(it.next(), webView, str, bitmap);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "opagsta7", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedError(webView, webResourceRequest, webResourceError);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "orec3er", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedError(webView, i, str, str2);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "orec3er", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        Iterator<WebViewClientDelegate> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web9", "orec3htaut1re", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }
}
