package com.tt.miniapp.component.nativeview.webview;

import X.C483300Iqb;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS6S2110000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WebViewDomainInterceptor {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public IFrameCheckStrategy iframeCheckStrategy;
    public final ErrorPageListener listener;
    public final List<String> mDefaultIgnoreUrlList;
    public final List<String> mSettingsIgnoreUrlList;
    public final WebView webView;

    public static final class Companion {
    }

    public interface ErrorPageListener {

        public enum ErrorType {
            SCHEMA_INVALID,
            DOMAIN_INVALID,
            HOST_NOT_SUPPORT_SCHEMA
        }

        void callbackErrorMessage(String str, ErrorType errorType);

        void onLoadErrorPage(String str, String str2, boolean z);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final ErrorPageListener getListener() {
        return this.listener;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    private final int getIFrameCheckWay() {
        return SettingsDAO.getInt(this.webView.getContext().getApplicationContext(), 2, Settings.BDP_DOMAIN_CHECK_CONFIG, Settings.BdpDomainCheckConfig.WebviewIframeCheckWay);
    }

    public final synchronized void updateIFrameCheckStrategy(IFrameCheckStrategy iFrameCheckStrategy) {
        this.iframeCheckStrategy = iFrameCheckStrategy;
    }

    public final void doIFrameCheckOnPageFinished(WebView webView, String str) {
        IFrameCheckStrategy iFrameCheckStrategy;
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (str != null && (iFrameCheckStrategy = this.iframeCheckStrategy) != null) {
            iFrameCheckStrategy.doOnPageFinished(webView, str);
        }
    }

    public final WebResourceResponse doIFrameCheckOnInterceptResource(WebView webView, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(request, "request");
        IFrameCheckStrategy iFrameCheckStrategy = this.iframeCheckStrategy;
        if (iFrameCheckStrategy != null) {
            return iFrameCheckStrategy.doOnResourceIntercept(webView, request);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean interceptUrl(final java.lang.String r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "url"
            r8 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.List<java.lang.String> r0 = r12.mSettingsIgnoreUrlList
            r2 = 0
            r9 = 0
            if (r0 == 0) goto L27
            java.util.Iterator r4 = r0.iterator()
        L11:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r3 = r4.next()
            r1 = r3
            java.lang.String r1 = (java.lang.String) r1
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r1, r2, r0, r9)
            if (r0 == 0) goto L11
            if (r3 != 0) goto Lc5
        L27:
            java.util.List<java.lang.String> r0 = r12.mDefaultIgnoreUrlList
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto Lc5
            java.lang.String r4 = com.tt.miniapp.util.WebviewSchemaUtil.getSchema(r8)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r12.appContext
            java.lang.Class<com.tt.miniapp.util.WebviewSchemaUtil> r0 = com.tt.miniapp.util.WebviewSchemaUtil.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.util.WebviewSchemaUtil r0 = (com.tt.miniapp.util.WebviewSchemaUtil) r0
            java.lang.String r3 = "webview_schema"
            boolean r0 = r0.isWhiteList(r3, r4)
            r5 = 1
            if (r0 == 0) goto L61
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r12.appContext
            java.lang.Class<com.tt.miniapp.util.WebviewSchemaUtil> r0 = com.tt.miniapp.util.WebviewSchemaUtil.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.tt.miniapp.util.WebviewSchemaUtil r1 = (com.tt.miniapp.util.WebviewSchemaUtil) r1
            com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor$interceptUrl$2 r0 = new com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor$interceptUrl$2
            r0.<init>()
            r1.openSchema(r4, r8, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r12.appContext
            java.lang.String r0 = "openSchema"
            com.tt.miniapp.event.InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(r1, r0, r8, r8)
            return r5
        L61:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r12.appContext
            java.lang.Class<com.tt.miniapp.util.WebviewSchemaUtil> r0 = com.tt.miniapp.util.WebviewSchemaUtil.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.util.WebviewSchemaUtil r0 = (com.tt.miniapp.util.WebviewSchemaUtil) r0
            boolean r0 = r0.isDefaultSchema(r4)
            if (r0 != 0) goto L8d
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r12.appContext
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = com.tt.miniapp.util.Trick4MoneyUtil.ignoreWebViewScheme(r4, r0)
            if (r0 == 0) goto L82
            return r5
        L82:
            com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor$ErrorPageListener r1 = r12.listener
            com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor$ErrorPageListener$ErrorType r0 = com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor.ErrorPageListener.ErrorType.SCHEMA_INVALID
            r1.callbackErrorMessage(r8, r0)
            r12.callbackErrorOnUIThread(r8, r3, r14)
            return r5
        L8d:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r12.appContext
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.permission.PermissionService> r0 = com.bytedance.bdp.appbase.service.protocol.permission.PermissionService.class
            com.bytedance.bdp.appbase.context.service.ContextService r6 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.permission.PermissionService r6 = (com.bytedance.bdp.appbase.service.protocol.permission.PermissionService) r6
            java.lang.String r7 = "webview"
            r10 = 4
            r11 = r9
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult r0 = com.bytedance.bdp.appbase.service.protocol.permission.PermissionService.checkUrlPermission$default(r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isSuccess()
            if (r0 != 0) goto Lc5
            java.lang.String r0 = "webview"
            r12.callbackErrorOnUIThread(r8, r0, r14)
            com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor$ErrorPageListener r1 = r12.listener
            com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor$ErrorPageListener$ErrorType r0 = com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor.ErrorPageListener.ErrorType.DOMAIN_INVALID
            r1.callbackErrorMessage(r8, r0)
            java.lang.String r1 = "mp_webview_domain_intercept"
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r12.appContext
            com.tt.miniapp.event.Event$Builder r1 = com.tt.miniapp.event.Event.builder(r1, r0, r9, r9)
            java.lang.String r0 = "webview_url"
            r1.kv(r0, r8)
            r1.flush()
            return r5
        Lc5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor.interceptUrl(java.lang.String, boolean):boolean");
    }

    private final void callbackErrorOnUIThread(String str, String str2, boolean z) {
        BdpPool.runOnMain(new ALambdaS6S2110000_11(this, str, str2, z, 1));
    }

    public WebViewDomainInterceptor(BdpAppContext appContext, WebView webView, ErrorPageListener listener) {
        IFrameCheckStrategy defaultIFrameCheckStrategy;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.appContext = appContext;
        this.webView = webView;
        this.listener = listener;
        this.mDefaultIgnoreUrlList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"about:blank", "about:srcdoc"});
        this.mSettingsIgnoreUrlList = SettingsDAO.getListString(appContext.getApplicationContext(), Settings.TT_TMA_SWITCH, Settings.TmaSwitch.WEBVIEW_URL_IGNORE_LIST);
        int iFrameCheckWay = getIFrameCheckWay();
        if (iFrameCheckWay != 1) {
            if (iFrameCheckWay != 2) {
                if (iFrameCheckWay == 3) {
                    this.iframeCheckStrategy = new DefaultIFrameCheckStrategy(appContext, this);
                }
            } else {
                if (C483300Iqb.b.isTTWebView(webView)) {
                    defaultIFrameCheckStrategy = new TTWebViewIFrameCheckStrategy(appContext, this, new DefaultIFrameCheckStrategy(appContext, this));
                } else {
                    BdpLogger.i("WebViewDomainInterceptor", "TTWebView is not ready,use default iframe check strategy");
                    defaultIFrameCheckStrategy = new DefaultIFrameCheckStrategy(appContext, this);
                }
                this.iframeCheckStrategy = defaultIFrameCheckStrategy;
            }
        } else {
            this.iframeCheckStrategy = new JavaScriptIFrameCheckStrategy(webView, appContext, this);
        }
        IFrameCheckStrategy iFrameCheckStrategy = this.iframeCheckStrategy;
        if (iFrameCheckStrategy != null) {
            iFrameCheckStrategy.doOnInit();
        }
    }
}
