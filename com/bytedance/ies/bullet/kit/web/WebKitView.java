package com.bytedance.ies.bullet.kit.web;

import X.AbstractC1523490pdg;
import X.C1008060cEL;
import X.C1509930pHo;
import X.C1525480pgt;
import X.C1525550ph0;
import X.C1526560pid;
import X.C1526940pjF;
import X.C1529640pnb;
import X.InterfaceC895170YxM;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.base.IWebBlankCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.LollipopV21Compat;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.forest.ForestWebInfoHelper;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IEventHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadUriListener;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate;
import com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.bullet.web.scc.SccDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.ss.android.ugc.aweme.lancet.live.KitHolder;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebKitView implements IWebKitViewService, ForestWebInfoHelper {
    public IServiceToken a;
    public final WebKitService b;
    public final String c;
    public KitType d;
    public IWebJsBridge e;
    public Map<String, String> f;
    public final AbsWebKitDelegate g;
    public SSWebView h;
    public String i;
    public C1525480pgt j;
    public boolean k;
    public final AtomicBoolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7572m;
    public Uri n;
    public boolean o;
    public SccDelegate p;
    public SccConfig.SccLevel q;
    public ArgusWebDelegateAdapter r;
    public InterfaceC895170YxM s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f7573t;
    public String u;

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final AbstractC1523490pdg getKitViewCallback() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final String getSdkVersion() {
        return "";
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final String getViewTag() {
        return "BulletWeb";
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void renderSSR(byte[] template, String baseUrl, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void renderSSRHydrate(byte[] templateArray, String baseUrl, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(templateArray, "templateArray");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setKitViewCallback(AbstractC1523490pdg abstractC1523490pdg) {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void triggerBlankDetect() {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final Map<String, String> getAdditionalHttpHeaders() {
        return this.f;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final IServiceToken getContext() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public InterfaceC895170YxM getContextProviderFactory() {
        return this.s;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final Uri getCurrentUri() {
        return this.n;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final KitType getKitType() {
        return this.d;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final IWebJsBridge getMWebJsBridge() {
        return this.e;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final SccConfig.SccLevel getSccLevel() {
        return this.q;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final String getSessionId() {
        return this.i;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final View realView() {
        return this.h;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean ensureViewCreated() {
        String str = this.c;
        if (str != null && this.h == null) {
            this.h = this.g.createWebView(str);
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final String getCurrentUrl() {
        String url;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            SSWebView sSWebView = this.h;
            if (sSWebView == null || (url = sSWebView.getUrl()) == null) {
                return "";
            }
            return url;
        }
        return this.u;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean onBackPressed() {
        SSWebView sSWebView;
        if (this.q != SccConfig.SccLevel.SAFE || (sSWebView = this.h) == null || !GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(sSWebView)) {
            return false;
        }
        SSWebView sSWebView2 = this.h;
        if (sSWebView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(sSWebView2);
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void onHide() {
        SSWebView sSWebView = this.h;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        sendEvent("viewDisappeared", null);
        BulletLogger.INSTANCE.printCoreLog(this.i, "kitView status:on hide", "XWebKit", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void reload() {
        Uri uri = this.n;
        if (uri != null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
            LIZ(string, true, null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void reloadCurrentUrl() {
        SccDelegate sccDelegate;
        SSWebView sSWebView = this.h;
        if (sSWebView != null) {
            String url = sSWebView.getUrl();
            if (url != null && (sccDelegate = this.p) != null) {
                sccDelegate.LIZ.LJ(StringsKt__StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null));
            }
            sSWebView.reload();
        }
    }

    public final WebResourceResponse LIZIZ() {
        WebResourceResponse webResourceResponse = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
        HashMap map = new HashMap();
        map.put("ttweb_adblock", "");
        webResourceResponse.setResponseHeaders(map);
        return webResourceResponse;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void onShow() throws JSONException {
        SSWebView sSWebView;
        C1525480pgt c1525480pgt = this.j;
        if (c1525480pgt != null && c1525480pgt.LJI && this.l.compareAndSet(false, true)) {
            BulletLogger.INSTANCE.printLog("send pageReused event for reused view", LogLevel.I, "XWebKit");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Uri uri = this.n;
            if (uri != null) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
                for (String str : queryParameterNames) {
                    jSONObject2.put(str, uri.getQueryParameter(str));
                }
            }
            jSONObject.put("queryItems", jSONObject2);
            sendEvent("pageReused", jSONObject);
        }
        SSWebView sSWebView2 = this.h;
        if (sSWebView2 != null) {
            sSWebView2.onResume();
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("isViewFirstAppeared", this.k);
        jSONObject3.put("data", jSONObject4);
        sendEvent("viewAppeared", jSONObject3);
        this.k = false;
        SSWebView sSWebView3 = this.h;
        if ((sSWebView3 == null || sSWebView3.getSearchMode() == null) && (sSWebView = this.h) != null) {
            sSWebView.f7570m = this.g.getContext().getWebContext().getActionModeProvider();
        }
        BulletLogger.INSTANCE.printCoreLog(this.i, "kitView status:on show", "XWebKit", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final void setAdditionalHttpHeaders(Map<String, String> map) {
        this.f = map;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setContextProviderFactory(InterfaceC895170YxM interfaceC895170YxM) {
        this.s = interfaceC895170YxM;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final void setCurrentUri(Uri uri) {
        this.n = uri;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final void setMWebJsBridge(IWebJsBridge iWebJsBridge) {
        this.e = iWebJsBridge;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(BulletContext bulletContext) {
        return C1526560pid.LIZIZ(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIIIZZ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIIZ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIJ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIILJJIL(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIZILJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(BulletContext bulletContext) {
        return C1526560pid.LJIJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setContext(IServiceToken iServiceToken) {
        Intrinsics.checkNotNullParameter(iServiceToken, "<set-?>");
        this.a = iServiceToken;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setKitType(KitType kitType) {
        Intrinsics.checkNotNullParameter(kitType, "<set-?>");
        this.d = kitType;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean ensureViewCreated(String schemaUrl) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        ensureViewCreated();
        return true;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(Uri uri) {
        return C1526560pid.LJFF(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C1526560pid.LJIIJJI(response);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(BulletContext bulletContext) {
        return C1526560pid.LJIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitViewService
    public final boolean invokeJavaMethod(String str) {
        IWebJsBridge iWebJsBridge = this.e;
        if (iWebJsBridge != null) {
            return iWebJsBridge.invokeJavaMethod(str);
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(BulletContext bulletContext) {
        return C1526560pid.LJIILLIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(IServiceToken iServiceToken) {
        return C1526560pid.LJIJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(Uri uri) {
        return C1526560pid.LJIJJLI(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LIZJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(BulletContext bulletContext) {
        return C1526560pid.LJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(IServiceToken iServiceToken) {
        return C1526560pid.LJIILIIL(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(Uri uri) {
        return C1526560pid.LJIILL(uri);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void updateGlobalProps(Map<String, ? extends Object> globalprops) {
        Intrinsics.checkNotNullParameter(globalprops, "globalprops");
        if (IConditionCallKt.enableWebKitViewUpdateGlobalProps()) {
            this.g.updateGlobalProps(this.h, globalprops);
        }
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    public final WebResourceResponse LIZJ(WebResourceRequest webResourceRequest) {
        Map<String, String> requestHeaders;
        if (webResourceRequest == null || (requestHeaders = webResourceRequest.getRequestHeaders()) == null || !requestHeaders.containsKey("ttweb_adblock") || !Intrinsics.areEqual(requestHeaders.get("ttweb_adblock"), "true")) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
        HashMap map = new HashMap();
        map.put("ttweb_adblock", "");
        webResourceResponse.setResponseHeaders(map);
        return webResourceResponse;
    }

    public final void LIZLLL(Uri uri) {
        String userAgentString;
        WebSettings settings;
        if (uri == null) {
            return;
        }
        BulletContext bulletContext = (BulletContext) this.a.getDependency(BulletContext.class);
        SSWebView sSWebView = this.h;
        if (sSWebView != null && (settings = sSWebView.getSettings()) != null) {
            userAgentString = settings.getUserAgentString();
        } else {
            userAgentString = null;
        }
        C1525550ph0.LIZ(uri, userAgentString, true, bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void destroy(boolean z) throws JSONException {
        ArgusWebDelegate argusWebDelegate;
        this.g.release(this);
        ForestLoader.INSTANCE.release(C1526560pid.LJIJJ(this, this.a));
        SSWebView sSWebView = this.h;
        if (sSWebView != null) {
            sSWebView.setWebChromeClient(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(sSWebView, new WebViewClient());
            try {
                sSWebView.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.web24", "des", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger.INSTANCE.printCoreReject(this.i, "WebKitView destroy exception", "XWebKit", th, LogLevel.W);
            }
        }
        WebViewMonitorHelper.getInstance().removeConfig(SSWebView.class.getName());
        ArgusWebDelegateAdapter argusWebDelegateAdapter = this.r;
        if (argusWebDelegateAdapter != null && (argusWebDelegate = argusWebDelegateAdapter.LIZ) != null) {
            argusWebDelegate.LIZIZ.LJIIJJI.LIZ.clear();
            argusWebDelegate.LIZIZ.LJIIL = true;
            if (argusWebDelegate.LIZ == null) {
                BaseEventCenter baseEventCenter = new ArgusContainerDelegate().LIZ.LIZLLL;
                CoroutineScopeKt.cancel$default((CoroutineScope) baseEventCenter.LIZIZ.getValue(), null, 1, null);
                CoroutineScopeKt.cancel$default(baseEventCenter.LIZ(), null, 1, null);
            }
        }
        this.r = null;
        BulletLogger.INSTANCE.printCoreLog(this.i, "kitView status:destroy", "XWebKit", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        sendEvent(eventName, obj, true);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void load(String url, ILoadUriListener iLoadUriListener) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(url, "javascript:", false, 2, null)) {
            SSWebView sSWebView = this.h;
            if (sSWebView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView, url);
                return;
            }
            return;
        }
        LIZ(url, false, iLoadUriListener);
    }

    public WebKitView(WebKitService kitService, IServiceToken context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kitService, "kitService");
        this.a = context;
        this.b = kitService;
        this.d = KitType.WEB;
        this.g = kitService.provideDelegate(context);
        this.i = "";
        this.k = true;
        this.l = new AtomicBoolean(false);
        this.q = SccConfig.SccLevel.SAFE;
        ISettingService iSettingService = (ISettingService) kitService.getService(ISettingService.class);
        this.f7573t = iSettingService != null ? iSettingService.provideBulletSettings().getShouldResetPageStartUrlWhenReceivedError() : false;
        this.u = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> LJ(java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            r7 = this;
            if (r8 != 0) goto L8
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r8, r9)
            return r0
        L8:
            com.bytedance.ies.bullet.kit.web.SSWebView r6 = r7.h
            if (r6 == 0) goto Lb4
            com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter r5 = r7.r
            if (r5 == 0) goto Lb4
            com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback r1 = r5.LJFF()
            if (r1 == 0) goto L1b
            java.lang.String r0 = "about_load_url_start"
            r1.LJJIIJ(r0)
        L1b:
            com.bytedance.ies.argus.api.ArgusWebDelegate r4 = r5.LIZ
            r3 = 0
            if (r4 == 0) goto L9b
            X.0peI r2 = new X.0peI
            kotlin.Lazy r0 = r5.LIZLLL
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r0 = 124(0x7c, float:1.74E-43)
            r2.<init>(r8, r1, r9, r0)
            X.0peY r2 = r4.LJII(r6, r2)
            X.0peH r1 = r4.LIZIZ
            REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a r0 = r2.LIZIZ
            X.0pea r0 = (X.C1524050pea) r0
            if (r0 == 0) goto L3f
            java.lang.String r3 = r0.LJII()
        L3f:
            r1.LJIIIZ = r3
            REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a r1 = r2.LIZIZ
            X.0pea r1 = (X.C1524050pea) r1
            if (r1 == 0) goto L9b
            java.lang.String r4 = r1.LJII()
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r0 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            boolean r0 = r0.isNotNullOrEmpty(r4)
            if (r0 == 0) goto L94
            if (r4 == 0) goto L94
        L55:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.LIZ
            java.lang.String r0 = "headers"
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L9f
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L9f
            if (r9 == 0) goto L6f
            java.util.Map r3 = kotlin.collections.MapsKt.toMutableMap(r9)
            if (r3 != 0) goto L74
        L6f:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
        L74:
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L7c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r3.put(r1, r0)
            goto L7c
        L94:
            r4 = r8
            goto L55
        L96:
            java.util.Map r3 = kotlin.collections.MapsKt.toMap(r3)
            goto La0
        L9b:
            r2 = 0
            r4 = r8
            r3 = r9
            goto La1
        L9f:
            r3 = r9
        La0:
            r2 = 1
        La1:
            com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback r1 = r5.LJFF()
            if (r1 == 0) goto Lac
            java.lang.String r0 = "about_load_url_end"
            r1.LJJIIJ(r0)
        Lac:
            if (r2 == 0) goto Lb4
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r4, r3)
            return r0
        Lb4:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.web.WebKitView.LJ(java.lang.String, java.util.Map):kotlin.Pair");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebKitView(IServiceToken context, WebKitService kitService, String sessionId) {
        this(kitService, context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kitService, "kitService");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.c = sessionId;
        this.g = kitService.provideDelegate(context, sessionId);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void sendEvent(String eventName, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (BulletEnv.Companion.getInstance().LIZ) {
            try {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                String str = this.i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send event: ");
                sb.append(eventName);
                sb.append(" with ");
                sb.append(new Gson().toJson(obj));
                bulletLogger.printCoreLog(str, StringBuilderCache.release(sb), "XWebKit", LogLevel.I);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.web24", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            BulletLogger.INSTANCE.printCoreLog(this.i, "send event.", "XWebKit", LogLevel.I);
        }
        if (this.g.provideEventHandler() != null && z) {
            IEventHandler iEventHandlerProvideEventHandler = this.g.provideEventHandler();
            if (iEventHandlerProvideEventHandler != null) {
                iEventHandlerProvideEventHandler.sendEvent(eventName, obj, this.h);
                return;
            }
            return;
        }
        Object jSONObject = new JSONObject();
        if (obj != null) {
            if (!(obj instanceof JSONObject)) {
                obj = jSONObject;
            }
            jSONObject = obj;
        }
        JSONObject jSONObject2 = (JSONObject) jSONObject;
        IWebJsBridge iWebJsBridge = this.e;
        if (iWebJsBridge == null) {
            return;
        }
        iWebJsBridge.sendJsEvent(eventName, jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final java.lang.String r14, boolean r15, final com.bytedance.ies.bullet.service.base.ILoadUriListener r16) {
        /*
            Method dump skipped, instructions count: 757
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.web.WebKitView.LIZ(java.lang.String, boolean, com.bytedance.ies.bullet.service.base.ILoadUriListener):void");
    }

    @Override // X.InterfaceC1526460piT
    public final void loadUri(String url, IBulletLifeCycle lifeCycle, String sessionId) {
        int iIntValue;
        IWebViewDelegate iWebViewDelegate;
        Iterator<String> itKeys;
        BDXWebKitModel bDXWebKitModel;
        KitHolder.INSTANCE.add(url, sessionId, this);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.i = sessionId;
        this.s = C1509930pHo.LIZ(sessionId);
        final Uri schemaUri = Uri.parse(url);
        this.g.onLoadStart(url, sessionId);
        if (!this.g.bulletContextIsInitialized()) {
            Intrinsics.checkNotNullExpressionValue(schemaUri, "schemaUri");
            lifeCycle.onLoadFail(schemaUri, new Throwable("BulletContext is not initialized"));
            return;
        }
        SchemaModelUnion schema = this.g.parseSchema(url, sessionId);
        Intrinsics.checkNotNullExpressionValue(schemaUri, "schemaUri");
        final C1008060cEL c1008060cEL = (C1008060cEL) lifeCycle;
        c1008060cEL.onLoadModelSuccess(schemaUri, this, schema);
        this.j = this.g.provideWebKitInitParams();
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webview create ");
        sb.append(url);
        bulletLogger.printCoreLog(str, StringBuilderCache.release(sb), "XWebKit", LogLevel.I);
        this.g.getContext().getMonitorCallback().LJIILL();
        if (this.h == null || this.c == null) {
            this.h = this.g.createWebView(sessionId);
        }
        if (this.h == null) {
            lifeCycle.onLoadFail(schemaUri, new Throwable("web view is null"));
            return;
        }
        C1525480pgt c1525480pgt = this.j;
        Unit unit = null;
        if (c1525480pgt != null && (bDXWebKitModel = c1525480pgt.LJ) != null) {
            IntegerParam integerParam = bDXWebKitModel.LJIJJLI;
            if (integerParam != null) {
                Integer value = integerParam.getValue();
                if (value == null || ((iIntValue = value.intValue()) != 0 && iIntValue != 1 && iIntValue != 2)) {
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("overScrollModel");
            }
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        SSWebView sSWebView = this.h;
        Intrinsics.checkNotNull(sSWebView);
        sSWebView.setOverScrollMode(iIntValue);
        LollipopV21Compat.setAcceptThirdPartyCookies(this.h, true);
        SSWebView sSWebView2 = this.h;
        Intrinsics.checkNotNull(sSWebView2);
        IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
        String bid = this.g.getContext().getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
        if (iMonitorReportServiceLIZ == null) {
            MonitorReportService.Companion.getClass();
            iMonitorReportServiceLIZ = C1526940pjF.LIZ();
        }
        MonitorConfig monitorConfig = iMonitorReportServiceLIZ.getMonitorConfig();
        IWebViewMonitorHelper.Config configBuildConfig = webViewMonitorHelper.buildConfig();
        configBuildConfig.setVirtualAID(monitorConfig.getVirtualAID());
        configBuildConfig.setBid(monitorConfig.getBizTag());
        configBuildConfig.setIsNeedMonitor(monitorConfig.getLogSwitch());
        configBuildConfig.LJ = Boolean.valueOf(monitorConfig.getInjectBrowser()).booleanValue();
        configBuildConfig.setWebViewObjKeys(sSWebView2);
        configBuildConfig.setPerformanceReportAfterDetach();
        final WeakReference weakReference = new WeakReference(this.g.getContext());
        configBuildConfig.setBlankDetectCallback(new IWebBlankCallback(weakReference) { // from class: X.0ph6
            public final WeakReference<BulletContext> LIZ;

            @Override // com.bytedance.android.monitorV2.webview.base.IWebBlankCallback
            public final void onDetectCost(View view, long j) {
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "contextRef");
                this.LIZ = weakReference;
            }

            @Override // com.bytedance.android.monitorV2.webview.base.IWebBlankCallback
            public final void onDetectResult(View view, int i) {
                BulletContext bulletContext = this.LIZ.get();
                if (bulletContext != null) {
                    bulletContext.getMonitorCallback().LJFF(bulletContext, Integer.valueOf(2 - i), null);
                }
            }
        });
        configBuildConfig.LJIIIIZZ = "bullet";
        configBuildConfig.LJIILIIL = this.i;
        webViewMonitorHelper.addConfig(configBuildConfig);
        JSONObject category = monitorConfig.getCategory();
        if (category != null && (itKeys = category.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject category2 = monitorConfig.getCategory();
                Intrinsics.checkNotNull(category2);
                webViewMonitorHelper.addContext((WebView) sSWebView2, next, category2.get(next).toString());
            }
        }
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        SSWebView sSWebView3 = this.h;
        Intrinsics.checkNotNull(sSWebView3);
        sLMonitorCompat.getClass();
        SLMonitorCompat.LJFF(sSWebView3, sessionId);
        IWebViewMonitorHelper webViewMonitorHelper2 = WebViewMonitorHelper.getInstance();
        SSWebView sSWebView4 = this.h;
        Intrinsics.checkNotNull(sSWebView4);
        webViewMonitorHelper2.handleViewCreate(sSWebView4);
        c1008060cEL.onKitViewCreate(schemaUri, this);
        AbsWebKitDelegate absWebKitDelegate = this.g;
        SSWebView sSWebView5 = this.h;
        Intrinsics.checkNotNull(sSWebView5);
        absWebKitDelegate.onWebViewCreate(sSWebView5, this);
        try {
            C1525480pgt c1525480pgt2 = this.j;
            if (c1525480pgt2 != null && (iWebViewDelegate = c1525480pgt2.LJFF) != null) {
                Iterator<WebViewClientDelegate> it = iWebViewDelegate.getWebViewClientDispatcher().getWebViewClientDelegates().iterator();
                while (it.hasNext()) {
                    WebViewClientDelegate next2 = it.next();
                    if (next2 instanceof BulletWebViewClient) {
                        ((BulletWebViewClient) next2).LIZIZ(this);
                    }
                }
                Iterator<WebChromeClientDelegate> it2 = iWebViewDelegate.getWebChromeClientDispatcher().getWebChromeClientDelegates().iterator();
                while (it2.hasNext()) {
                    WebChromeClientDelegate next3 = it2.next();
                    if (next3 instanceof BulletWebChromeClient) {
                        ((BulletWebChromeClient) next3).setWebKitViewService(this);
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.web24", "com_bytedance_ies_bullet_kit_web_WebKitView__loadUri$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LIZ(this.g.injectUrl(url), false, new ILoadUriListener() { // from class: X.0ph5
            @Override // com.bytedance.ies.bullet.service.base.ILoadUriListener
            public final void onLoadSuccess(String uri, IKitViewService kitView) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(kitView, "kitView");
                IBulletLifeCycle iBulletLifeCycle = c1008060cEL;
                Uri schemaUri2 = schemaUri;
                Intrinsics.checkNotNullExpressionValue(schemaUri2, "schemaUri");
                iBulletLifeCycle.onRuntimeReady(schemaUri2, this);
                this.g.onLoadSuccess();
                IBulletLifeCycle iBulletLifeCycle2 = c1008060cEL;
                Uri schemaUri3 = schemaUri;
                Intrinsics.checkNotNullExpressionValue(schemaUri3, "schemaUri");
                iBulletLifeCycle2.onLoadUriSuccess(schemaUri3, kitView);
            }

            @Override // com.bytedance.ies.bullet.service.base.ILoadUriListener
            public final void onLoadFailed(String uri, IKitViewService kitView, Throwable reason) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(kitView, "kitView");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.g.onLoadFail();
                IBulletLifeCycle iBulletLifeCycle = c1008060cEL;
                Uri schemaUri2 = schemaUri;
                Intrinsics.checkNotNullExpressionValue(schemaUri2, "schemaUri");
                iBulletLifeCycle.onLoadFail(schemaUri2, reason);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.forest.ForestWebInfoHelper
    public final Pair<Boolean, Scene> canInterceptByForest(WebResourceRequest webResourceRequest, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
        return ForestWebInfoHelper.DefaultImpls.LIZ(this, webResourceRequest, iServiceToken, bulletContext, schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestWebInfoHelper
    public final Pair<Boolean, Scene> canInterceptByForest(String str, boolean z, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
        return ForestWebInfoHelper.DefaultImpls.LIZIZ(this, str, z, iServiceToken, bulletContext, schemaModelUnion);
    }
}
