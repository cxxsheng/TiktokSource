package com.bytedance.ies.bullet.kit.web.impl;

import X.C0W97;
import X.C1224980hsD;
import X.C1509930pHo;
import X.C1512050pLE;
import X.C1517520pU3;
import X.C1521040pZj;
import X.C1523140pd7;
import X.C1523160pd9;
import X.C1525480pgt;
import X.C1525570ph2;
import X.C1526030phm;
import X.C1526560pid;
import X.C1529640pnb;
import X.C822830W9m;
import X.InterfaceC1506120pBf;
import X.InterfaceC522390KTy;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextKt;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletWebContext;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.IEngineGlobalConfig;
import com.bytedance.ies.bullet.core.device.PropsUtilsKt;
import com.bytedance.ies.bullet.core.kit.bridge.IBridge3Registry;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestWebInfoHelper;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.kit.web.jsbridge.WebJsBridge;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.ICommonConfigService;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IEventHandler;
import com.bytedance.ies.bullet.service.base.IGlobalPropsInjectService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPrefetchV2Service;
import com.bytedance.ies.bullet.service.base.IPrefetchV2ServiceKt;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.PrefetchV2Data;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.base.web.IGlobalPropsHandler;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDispatcher;
import com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate;
import com.bytedance.ies.bullet.service.base.web.WebViewClientDispatcher;
import com.bytedance.ies.bullet.service.base.web.WebViewDelegateConfig;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelTransformer;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.bullet.ui.common.container.IFullScreenController;
import com.bytedance.ies.bullet.ui.common.utils.BaseStatusBarUtil;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridge2IESSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.webx.precreate.util.PreCreateUtil;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class DefaultWebKitDelegate extends AbsWebKitDelegate implements ForestWebInfoHelper {
    public static volatile boolean s = true;
    public final WebKitService b;
    public boolean c;
    public BulletContext d;
    public ContextProviderFactory e;
    public final IWebViewDelegate f;
    public final List<IJavascriptInterfaceDelegate> g;
    public ArgusWebDelegateAdapter h;
    public C822830W9m i;
    public IFullScreenController j;
    public WebJsBridge k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public WebBDXBridge f7574m;
    public String n;
    public Map<String, Object> o;
    public String p;
    public final C1521040pZj q;
    public final C1517520pU3 r;

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public void delegateLoadUrl(SSWebView webView, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(webView, "webView");
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public boolean isDelegateLoadUrl(String str) {
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public void onLoadSuccess() {
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public void onPageStarted() {
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final IEventHandler provideEventHandler() {
        return this.q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0612 A[PHI: r11 r13
      0x0612: PHI (r11v4 java.util.List) = (r11v1 java.util.List), (r11v5 java.util.List) binds: [B:263:0x0610, B:261:0x0609] A[DONT_GENERATE, DONT_INLINE]
      0x0612: PHI (r13v5 com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig) = 
      (r13v2 com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig)
      (r13v6 com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig)
     binds: [B:263:0x0610, B:261:0x0609] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0616 A[PHI: r11 r13
      0x0616: PHI (r11v3 java.util.List) = (r11v1 java.util.List), (r11v4 java.util.List) binds: [B:263:0x0610, B:265:0x0614] A[DONT_GENERATE, DONT_INLINE]
      0x0616: PHI (r13v4 com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig) = 
      (r13v2 com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig)
      (r13v5 com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig)
     binds: [B:263:0x0610, B:265:0x0614] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x065f  */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.util.List<java.lang.String>] */
    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onWebViewCreate(android.view.View r18, com.bytedance.ies.bullet.kit.web.WebKitView r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate.onWebViewCreate(android.view.View, com.bytedance.ies.bullet.kit.web.WebKitView):void");
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final boolean bulletContextIsInitialized() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final BulletContext getContext() {
        return getBulletContext();
    }

    public final BulletContext getBulletContext() {
        BulletContext bulletContext = this.d;
        if (bulletContext != null) {
            return bulletContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bulletContext");
        return null;
    }

    public final ContextProviderFactory getProviderFactory() {
        ContextProviderFactory contextProviderFactory = this.e;
        if (contextProviderFactory != null) {
            return contextProviderFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("providerFactory");
        return null;
    }

    private final String LIZJ() {
        if (Intrinsics.areEqual(getBulletContext().getBid(), "webcast")) {
            return "webcast";
        }
        return "";
    }

    public final BDXWebKitModel LIZLLL() {
        ISchemaModel kitModel = getBulletContext().getSchemaModelUnion().getKitModel();
        if (kitModel instanceof BDXWebKitModel) {
            return (BDXWebKitModel) kitModel;
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public void onLoadFail() {
        BulletLogger.INSTANCE.printCoreLog(getBulletContext().getSessionId(), "load failed", "XWebKit", LogLevel.E);
    }

    private final String LIZ() {
        String str;
        if (IConditionCallKt.enablePreloadBeforeLoad() && Intrinsics.areEqual(getBulletContext().getBid(), "webcast")) {
            C1525570ph2 c1525570ph2 = (C1525570ph2) getProviderFactory().provideInstance(C1525570ph2.class);
            if (c1525570ph2 == null || (str = c1525570ph2.LIZ) == null) {
                return getBulletContext().getSessionId();
            }
            return str;
        }
        return getBulletContext().getSessionId();
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final C1525480pgt provideWebKitInitParams() {
        BDXPageModel bDXPageModel;
        boolean z;
        C1523140pd7 c1523140pd7;
        C1523160pd9 c1523160pd9;
        WebEngineGlobalConfig webEngineGlobalConfig;
        WebChromeClientDispatcher webChromeClientDispatcher;
        WebViewClientDispatcher webViewClientDispatcher;
        C1525480pgt c1525480pgt = new C1525480pgt();
        HybridSecureConfig hybridSecureConfigLIZ = BulletContextKt.LIZ(getBulletContext());
        if (hybridSecureConfigLIZ != null) {
            c1525480pgt.LIZ = hybridSecureConfigLIZ.LIZJ;
            c1525480pgt.LIZIZ = hybridSecureConfigLIZ.LIZLLL;
        }
        c1525480pgt.LJFF = this.f;
        BDXWebKitModel bDXWebKitModel = null;
        if (getBulletContext().getWebContext().getWebGlobalConfig() instanceof WebEngineGlobalConfig) {
            IEngineGlobalConfig webGlobalConfig = getBulletContext().getWebContext().getWebGlobalConfig();
            if ((webGlobalConfig instanceof WebEngineGlobalConfig) && (webEngineGlobalConfig = (WebEngineGlobalConfig) webGlobalConfig) != null) {
                for (WebViewClientDelegate webViewClientDelegate : webEngineGlobalConfig.LIZJ) {
                    IWebViewDelegate iWebViewDelegate = c1525480pgt.LJFF;
                    if (iWebViewDelegate != null && (webViewClientDispatcher = iWebViewDelegate.getWebViewClientDispatcher()) != null) {
                        webViewClientDispatcher.addWebViewClient(webViewClientDelegate);
                    }
                }
                for (WebChromeClientDelegate webChromeClientDelegate : webEngineGlobalConfig.LIZLLL) {
                    IWebViewDelegate iWebViewDelegate2 = c1525480pgt.LJFF;
                    if (iWebViewDelegate2 != null && (webChromeClientDispatcher = iWebViewDelegate2.getWebChromeClientDispatcher()) != null) {
                        webChromeClientDispatcher.addWebChromeClient(webChromeClientDelegate);
                    }
                }
                Iterator<IJavascriptInterfaceDelegate> it = webEngineGlobalConfig.LJ.iterator();
                while (it.hasNext()) {
                    ((ArrayList) this.g).add(it.next());
                }
                c1525480pgt.LIZJ = webEngineGlobalConfig.LJFF;
            }
        }
        ISchemaModel iSchemaModel = getBulletContext().getSchemaModelUnion().LIZJ;
        if (iSchemaModel instanceof BDXPageModel) {
            bDXPageModel = (BDXPageModel) iSchemaModel;
        } else {
            bDXPageModel = null;
        }
        c1525480pgt.LIZLLL = bDXPageModel;
        ISchemaModel kitModel = getBulletContext().getSchemaModelUnion().getKitModel();
        if (kitModel instanceof BDXWebKitModel) {
            bDXWebKitModel = (BDXWebKitModel) kitModel;
        }
        c1525480pgt.LJ = bDXWebKitModel;
        CacheType cacheType = getBulletContext().getContainerContext().getCacheType();
        if (cacheType != null && cacheType != CacheType.NONE) {
            z = true;
        } else {
            z = false;
        }
        c1525480pgt.LJI = z;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService == null || (c1523160pd9 = (C1523160pd9) iBulletSettingsService.obtainSettings(C1523160pd9.class)) == null || (c1523140pd7 = c1523160pd9.LIZIZ()) == null) {
            c1523140pd7 = new C1523140pd7();
        }
        c1525480pgt.LJII = c1523140pd7.LIZLLL();
        return c1525480pgt;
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

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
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
    public String forestDownloadEngine(BulletContext bulletContext) {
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

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0pZj] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0pU3] */
    public DefaultWebKitDelegate(WebKitService kitService) {
        super(kitService);
        Intrinsics.checkNotNullParameter(kitService, "kitService");
        this.b = kitService;
        this.f = kitService.createWebDelegate(new WebViewDelegateConfig());
        this.g = new ArrayList();
        this.q = new IEventHandler() { // from class: X.0pZj
            @Override // com.bytedance.ies.bullet.service.base.IEventHandler
            public final void sendEvent(String eventName, Object obj, View view) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Object jSONObject = new JSONObject();
                if (obj != null) {
                    if (!(obj instanceof JSONObject)) {
                        obj = jSONObject;
                    }
                    jSONObject = obj;
                }
                DefaultWebKitDelegate defaultWebKitDelegate = this.LIZ;
                if (defaultWebKitDelegate.l) {
                    WebBDXBridge webBDXBridge = defaultWebKitDelegate.f7574m;
                    if (webBDXBridge != null) {
                        webBDXBridge.LIZLLL(eventName, (JSONObject) jSONObject);
                        return;
                    }
                    return;
                }
                WebJsBridge webJsBridge = defaultWebKitDelegate.k;
                if (webJsBridge == null) {
                    return;
                }
                webJsBridge.sendJsEvent(eventName, (JSONObject) jSONObject);
            }
        };
        this.r = new InterfaceC522390KTy() { // from class: X.0pU3
            @Override // X.InterfaceC522390KTy
            public final String LIZ() {
                String value = new StringParam(this.LIZ.getBulletContext().getSchemaModelUnion().LIZ, Constants.APP_ID, "").getValue();
                if (value == null) {
                    return "";
                }
                return value;
            }
        };
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final WebResourceResponse loadPiaResource(WebResourceRequest request) {
        WebResourceResponse webResourceResponseLIZJ;
        Intrinsics.checkNotNullParameter(request, "request");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C822830W9m c822830W9m = this.i;
        if (c822830W9m != null && (webResourceResponseLIZJ = c822830W9m.LIZJ(request)) != null) {
            if (request.isForMainFrame()) {
                SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                String strLIZ = LIZ();
                SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareTemplateStart;
                sLMonitorCompat.getClass();
                SLMonitorCompat.LIZLLL(strLIZ, sLContainerTiming, jCurrentTimeMillis);
                SLMonitorCompat.LIZLLL(LIZ(), SLContainerTiming.PrepareTemplateEnd, System.currentTimeMillis());
            }
            return webResourceResponseLIZJ;
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public WebResourceResponse loadResource(String url) throws Throwable {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!Uri.parse(url).isHierarchical()) {
            return super.loadResource(url);
        }
        Pair<Boolean, Scene> pairCanInterceptByForest = canInterceptByForest(url, false, null, getBulletContext(), null);
        pairCanInterceptByForest.getFirst().booleanValue();
        Scene second = pairCanInterceptByForest.getSecond();
        useForest(getBulletContext());
        WebResourceResponse webResourceResponseLJ = LJ(url, second, false, null);
        if (webResourceResponseLJ == null) {
            return super.loadResource(url);
        }
        return webResourceResponseLJ;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final void release(IKitViewService kitViewService) {
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
        getProviderFactory().removeProvider(IESJsBridge.class);
        getProviderFactory().removeProvider(JsBridge2IESSupport.class);
        WebJsBridge webJsBridge = this.k;
        if (webJsBridge != null) {
            IESJsBridge iESJsBridge = webJsBridge.LJIIL;
            if (iESJsBridge != null) {
                iESJsBridge.onDestroy();
            }
            JsBridge2 jsBridge2 = webJsBridge.LJIILJJIL;
            if (jsBridge2 != null) {
                jsBridge2.release();
            }
        }
        this.k = null;
        WebBDXBridge webBDXBridge = this.f7574m;
        if (webBDXBridge != null) {
            webBDXBridge.release();
        }
        this.f.destroy();
        IBulletLoadLifeCycle bulletLoadLifeCycleListener = getBulletContext().getBulletLoadLifeCycleListener();
        if (bulletLoadLifeCycleListener != null) {
            Uri loadUri = getBulletContext().getLoadUri();
            if (loadUri == null) {
                loadUri = Uri.EMPTY;
            }
            Intrinsics.checkNotNullExpressionValue(loadUri, "bulletContext.loadUri ?: Uri.EMPTY");
            bulletLoadLifeCycleListener.onKitViewDestroy(loadUri, kitViewService, null);
        }
        IBridge3Registry bridge3Registry = getBulletContext().getBridge3Registry();
        if (bridge3Registry != null) {
            bridge3Registry.release();
        }
        InterfaceC1506120pBf bridgeRegistry = getBulletContext().getBridgeRegistry();
        if (bridgeRegistry != null) {
            bridgeRegistry.release();
        }
        this.h = null;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final SSWebView createWebView(String sessionId) {
        SSWebView sSWebViewLIZ;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.d == null) {
            BulletContext context = BulletContextManager.Companion.getInstance().getContext(sessionId);
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.d = context;
        }
        IWebViewDelegate iWebViewDelegate = this.f;
        Context context2 = getBulletContext().getContext();
        Intrinsics.checkNotNull(context2);
        IWebViewDelegate.DefaultImpls.createWebView$default(iWebViewDelegate, context2, null, 2, null);
        WebView webView = iWebViewDelegate.getWebView();
        if (webView instanceof SSWebView) {
            sSWebViewLIZ = (SSWebView) webView;
        } else {
            Context context3 = getBulletContext().getContext();
            Intrinsics.checkNotNull(context3);
            sSWebViewLIZ = C0W97.LIZ(context3);
        }
        this.f.setWebView(sSWebViewLIZ);
        getBulletContext().getContainerContext().setPreCreate(PreCreateUtil.isPreCreate(sSWebViewLIZ));
        if (this.e == null) {
            ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(getBulletContext().getSessionId());
            Intrinsics.checkNotNullParameter(contextProviderFactoryLIZ, "<set-?>");
            this.e = contextProviderFactoryLIZ;
        }
        getProviderFactory().registerWeakHolder(WebView.class, this.f.getWebView());
        return sSWebViewLIZ;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final String injectUrl(String url) {
        Object obj;
        BooleanParam statusBar;
        Context context;
        BooleanParam needContainerId;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        BDXWebKitModel bDXWebKitModelLIZLLL = LIZLLL();
        if (bDXWebKitModelLIZLLL != null && (needContainerId = bDXWebKitModelLIZLLL.getNeedContainerId()) != null && Intrinsics.areEqual(needContainerId.getValue(), Boolean.TRUE)) {
            builderBuildUpon.appendQueryParameter("container_id", getBulletContext().getSessionId());
        }
        BDXWebKitModel bDXWebKitModelLIZLLL2 = LIZLLL();
        if (bDXWebKitModelLIZLLL2 != null && (statusBar = bDXWebKitModelLIZLLL2.getStatusBar()) != null && Intrinsics.areEqual(statusBar.getValue(), Boolean.TRUE) && (context = getBulletContext().getContext()) != null) {
            builderBuildUpon.appendQueryParameter("status_bar_height", String.valueOf((int) (((BaseStatusBarUtil.INSTANCE.getStatusBarHeight(context) + 0.0f) / context.getResources().getDisplayMetrics().density) + 0.5f)));
        }
        BDXWebKitModel bDXWebKitModelLIZLLL3 = LIZLLL();
        if (bDXWebKitModelLIZLLL3 != null) {
            C1512050pLE c1512050pLE = bDXWebKitModelLIZLLL3.LJIJ;
            if (c1512050pLE != null) {
                if (c1512050pLE.getValue() != null && (!r0.isEmpty())) {
                    this.o = null;
                    Uri uri = Uri.parse(url);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
                    LIZIZ(uri);
                    BDXWebKitModel bDXWebKitModelLIZLLL4 = LIZLLL();
                    if (bDXWebKitModelLIZLLL4 != null) {
                        C1512050pLE c1512050pLE2 = bDXWebKitModelLIZLLL4.LJIJ;
                        if (c1512050pLE2 != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            List<? extends String> value = c1512050pLE2.getValue();
                            if (value != null) {
                                for (Object obj2 : value) {
                                    Map<String, Object> map = this.o;
                                    if (map != null && (obj = ((LinkedHashMap) map).get(obj2)) != null) {
                                        linkedHashMap.put(obj2, obj);
                                    }
                                }
                            }
                            builderBuildUpon.appendQueryParameter("appended_global_props", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap)));
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("appendGlobalProps");
                        }
                    }
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("appendGlobalProps");
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.build().toString()");
        return string;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public WebResourceResponse loadResource(WebResourceRequest request) throws Throwable {
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        boolean z = true;
        if (url != null && url.isHierarchical()) {
            Pair<Boolean, Scene> pairCanInterceptByForest = canInterceptByForest(request, null, getBulletContext(), null);
            boolean zBooleanValue = pairCanInterceptByForest.getFirst().booleanValue();
            Scene second = pairCanInterceptByForest.getSecond();
            if (!useForest(getBulletContext()) || !zBooleanValue) {
                z = false;
            }
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            WebResourceResponse webResourceResponseLJ = LJ(string, second, z, request);
            if (webResourceResponseLJ == null) {
                return super.loadResource(request);
            }
            return webResourceResponseLJ;
        }
        return super.loadResource(request);
    }

    public final Map<String, Object> LIZIZ(Uri uri) {
        boolean zBooleanValue;
        Map<String, Object> mapEmptyMap;
        String strLIZIZ;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Uri prefetchUri;
        Map<String, Object> userDomainStorageValues;
        Map<String, Object> storageValues;
        BulletSettings bulletSettingsProvideBulletSettings;
        Boolean boolIsH5CoverGlobalProps;
        getBulletContext().getMonitorCallback().LJIL();
        if (this.o != null) {
            HybridLogger.INSTANCE.i("XWebKit", "already getGlobalProps", null, null);
            Map<String, Object> map = this.o;
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            return TypeIntrinsics.asMutableMap(map);
        }
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        String strLIZIZ2 = null;
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null && (boolIsH5CoverGlobalProps = bulletSettingsProvideBulletSettings.isH5CoverGlobalProps()) != null) {
            zBooleanValue = boolIsH5CoverGlobalProps.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f.getGlobalPropsHandler();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (zBooleanValue) {
            HybridLogger.INSTANCE.i("XWebKit", "cover global props", null, null);
            Map<String, Object> deviceProps = PropsUtilsKt.getDeviceProps(KitType.WEB, getBulletContext().getContext(), getBulletContext());
            if (deviceProps != null) {
                linkedHashMap3.putAll(deviceProps);
            }
            linkedHashMap3.putAll(PropsUtilsKt.getPageCommonProps(getBulletContext().getContext(), IConditionCallKt.enableSafeAreaHeight()));
        }
        linkedHashMap3.put("containerVersion", "9.2.0");
        linkedHashMap3.put("containerType", "bullet");
        IEngineGlobalConfig webGlobalConfig = getBulletContext().getWebContext().getWebGlobalConfig();
        if (webGlobalConfig != null) {
            webGlobalConfig.updateGlobalProps();
        }
        IEngineGlobalConfig webGlobalConfig2 = getBulletContext().getWebContext().getWebGlobalConfig();
        if (webGlobalConfig2 == null || (mapEmptyMap = webGlobalConfig2.getGlobalProps()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap3.putAll(mapEmptyMap);
        linkedHashMap3.putAll(getBulletContext().getMonitorCallback().LIZ());
        Boolean boolIsRebuild = getBulletContext().isRebuild();
        if (boolIsRebuild != null) {
            linkedHashMap3.put("isRebuild", Integer.valueOf(boolIsRebuild.booleanValue() ? 1 : 0));
        }
        linkedHashMap3.put("isPreCreate", Integer.valueOf(getBulletContext().getContainerContext().isPreCreate() ? 1 : 0));
        linkedHashMap3.put("isPreload", Integer.valueOf(Intrinsics.areEqual(getBulletContext().getContainerContext().isPreload(), Boolean.TRUE) ? 1 : 0));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
        for (String key : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(key);
            if (queryParameter != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap4.put(key, queryParameter);
            }
        }
        linkedHashMap3.put("queryItems", linkedHashMap4);
        C1224980hsD uriIdentifier = getBulletContext().getUriIdentifier();
        if (uriIdentifier == null || (strLIZIZ = uriIdentifier.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        linkedHashMap3.put("resolvedUrl", strLIZIZ);
        linkedHashMap3.put("useXBridge3", Boolean.valueOf(this.l));
        Context context = getBulletContext().getContext();
        StandardServiceManager standardServiceManager = StandardServiceManager.INSTANCE;
        IGlobalPropsInjectService iGlobalPropsInjectService = (IGlobalPropsInjectService) standardServiceManager.get(IGlobalPropsInjectService.class);
        if (context != null) {
            linkedHashMap = new LinkedHashMap();
            if (iGlobalPropsInjectService != null && (storageValues = iGlobalPropsInjectService.getStorageValues(uri, context)) != null) {
                linkedHashMap.putAll(storageValues);
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap3.put("bulletStorageValues", linkedHashMap);
        Context context2 = getBulletContext().getContext();
        IGlobalPropsInjectService iGlobalPropsInjectService2 = (IGlobalPropsInjectService) standardServiceManager.get(IGlobalPropsInjectService.class);
        if (context2 != null) {
            linkedHashMap2 = new LinkedHashMap();
            if (iGlobalPropsInjectService2 != null && (userDomainStorageValues = iGlobalPropsInjectService2.getUserDomainStorageValues(uri, context2)) != null) {
                linkedHashMap2.putAll(userDomainStorageValues);
            }
        } else {
            linkedHashMap2 = new LinkedHashMap();
        }
        linkedHashMap3.put("userDomainStorageValues", linkedHashMap2);
        IPrefetchV2Service prefetchV2Service = IPrefetchV2ServiceKt.getPrefetchV2Service();
        if (prefetchV2Service != null && (prefetchUri = getBulletContext().getPrefetchUri()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1224980hsD uriIdentifier2 = getBulletContext().getUriIdentifier();
            if (uriIdentifier2 != null) {
                strLIZIZ2 = uriIdentifier2.LIZIZ();
            }
            Collection<PrefetchV2Data> cacheBySchemeV2 = prefetchV2Service.getCacheBySchemeV2(prefetchUri, strLIZIZ2, true, getBulletContext());
            if (!cacheBySchemeV2.isEmpty()) {
                for (PrefetchV2Data prefetchV2Data : cacheBySchemeV2) {
                    String globalPropsName = prefetchV2Data.getGlobalPropsName();
                    if (globalPropsName != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(globalPropsName) && prefetchV2Data.getBody() != null) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(prefetchV2Data.getBody());
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "item.body.toString()");
                        linkedHashMap3.put(globalPropsName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Prefetch数据注入props耗时");
            sb.append(jCurrentTimeMillis2);
            sb.append(" ms, uri: ");
            sb.append(prefetchUri);
            sb.append(", Props数量: ");
            sb.append(cacheBySchemeV2.size());
            prefetchV2Service.log(StringBuilderCache.release(sb));
        }
        if (!zBooleanValue) {
            Map<String, Object> deviceProps2 = PropsUtilsKt.getDeviceProps(KitType.WEB, getBulletContext().getContext(), getBulletContext());
            if (deviceProps2 != null) {
                linkedHashMap3.putAll(deviceProps2);
            }
            linkedHashMap3.putAll(PropsUtilsKt.getPageCommonProps(getBulletContext().getContext(), IConditionCallKt.enableSafeAreaHeight()));
        }
        Map<String, Object> globalProps = getBulletContext().getContainerContext().getGlobalProps();
        if (globalProps != null) {
            linkedHashMap3.putAll(globalProps);
        }
        linkedHashMap3.put("isColdStart", Boolean.valueOf(this.c));
        String bid = getBulletContext().getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        C1526030phm.LJ(bid, linkedHashMap3);
        if (Intrinsics.areEqual(getBulletContext().getBid(), "webcast")) {
            linkedHashMap3.put("os", "Android");
        }
        this.o = linkedHashMap3;
        getBulletContext().getMonitorCallback().LJJ();
        Map<String, Object> map2 = this.o;
        if (map2 == null) {
            return new LinkedHashMap();
        }
        return map2;
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final void updateGlobalProps(View view, Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        if (!IConditionCallKt.enableWebKitViewUpdateGlobalProps() || !(view instanceof WebView)) {
            return;
        }
        IGlobalPropsHandler globalPropsHandler = this.f.getGlobalPropsHandler();
        Map<String, ? extends Object> map = this.o;
        if (map != null) {
            map.putAll(globalProps);
            globalPropsHandler.updateGlobalProps(map);
            globalPropsHandler.injectGlobalProps((WebView) view);
        }
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final void updateGlobalProps(Uri uri, View view) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof WebView)) {
            return;
        }
        IGlobalPropsHandler globalPropsHandler = this.f.getGlobalPropsHandler();
        globalPropsHandler.LIZ(C1509930pHo.LIZ(getBulletContext().getSessionId()));
        globalPropsHandler.updateGlobalProps(LIZIZ(uri));
        globalPropsHandler.injectGlobalProps((WebView) view);
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public void onLoadStart(String url, String sessionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.n = url;
        BulletContext context = BulletContextManager.Companion.getInstance().getContext(sessionId);
        if (context == null) {
            return;
        }
        this.d = context;
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(getBulletContext().getSessionId());
        Intrinsics.checkNotNullParameter(contextProviderFactoryLIZ, "<set-?>");
        this.e = contextProviderFactoryLIZ;
        if (s) {
            HybridLogger.INSTANCE.i("XWebKit", "cold start this time", null, null);
            this.c = true;
            s = false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getBulletContext().getBulletGlobalLifeCycleListenerList());
        IBulletLoadLifeCycle bulletLoadLifeCycleListener = getBulletContext().getBulletLoadLifeCycleListener();
        if (bulletLoadLifeCycleListener != null) {
            arrayList.add(bulletLoadLifeCycleListener);
        }
        BulletContext bulletContext = getBulletContext();
        BulletWebContext webContext = bulletContext.getWebContext();
        WebEngineGlobalConfig webEngineGlobalConfig = new WebEngineGlobalConfig();
        List<String> listEmptyList = bulletContext.getSchemeContext().LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        webEngineGlobalConfig.config(bulletContext, listEmptyList);
        webContext.setWebGlobalConfig(webEngineGlobalConfig);
        this.f.getWebViewClientDispatcher().clear();
        this.f.getWebChromeClientDispatcher().clear();
        ((ArrayList) this.g).clear();
        Object objProvideInstance = getProviderFactory().provideInstance(IJavascriptInterfaceDelegate.class);
        if (objProvideInstance != null) {
            ((ArrayList) this.g).add(objProvideInstance);
        }
        WebViewClientDelegate webViewClientDelegate = (WebViewClientDelegate) getProviderFactory().provideInstance(BulletWebViewClient.class);
        if (webViewClientDelegate != null) {
            this.f.getWebViewClientDispatcher().addWebViewClient(webViewClientDelegate);
        }
    }

    @Override // com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final SchemaModelUnion parseSchema(String url, String sessionId) {
        Class<? extends ISchemaModel> modelType;
        List<Class<? extends ISchemaModel>> extraModelType;
        String str;
        IFullScreenController iFullScreenController;
        BooleanParam enableVideoLandscape;
        Class<? extends ISchemaModel> modelType2;
        List<Class<? extends ISchemaModel>> extraModelType2;
        String str2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ISchemaData iSchemaData = getBulletContext().getSchemaModelUnion().LIZ;
        String str3 = "default_bid";
        if (IConditionCallKt.enableMixLogic()) {
            ArrayList arrayList = new ArrayList();
            SchemaModelTransformer schemaModelTransformer = SchemaModelTransformer.INSTANCE;
            BulletContext bulletContext = getBulletContext();
            schemaModelTransformer.getClass();
            SchemaModelTransformer.LIZ(bulletContext, iSchemaData);
            SchemaModelTransformer.LIZIZ(getBulletContext(), iSchemaData);
            IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
            List<String> list = getBulletContext().getSchemeContext().LIZIZ;
            if (list != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                str3 = str2;
            }
            ICommonConfigService iCommonConfigService = (ICommonConfigService) iServiceCenterInstance.get(str3, IWebGlobalConfigService.class);
            if (iCommonConfigService == null || (modelType2 = iCommonConfigService.getModelType()) == null) {
                modelType2 = BDXWebKitModel.class;
            }
            getBulletContext().getSchemaModelUnion().LIZLLL = SchemaService.Companion.getInstance().generateSchemaModel(iSchemaData, modelType2);
            List<String> list2 = getBulletContext().getSchemeContext().LIZIZ;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    ICommonConfigService iCommonConfigService2 = (ICommonConfigService) ServiceCenter.Companion.instance().get((String) it.next(), IWebGlobalConfigService.class);
                    if (iCommonConfigService2 != null && (extraModelType2 = iCommonConfigService2.getExtraModelType()) != null) {
                        Iterator<T> it2 = extraModelType2.iterator();
                        while (it2.hasNext()) {
                            ISchemaModel iSchemaModelGenerateSchemaModel = SchemaService.Companion.getInstance().generateSchemaModel(iSchemaData, (Class) it2.next());
                            if (iSchemaModelGenerateSchemaModel != null) {
                                arrayList.add(iSchemaModelGenerateSchemaModel);
                            }
                        }
                    }
                }
            }
            getBulletContext().getSchemeContext().LIZJ = arrayList;
            this.l = BulletContextKt.useWebXBridge3(getBulletContext());
        } else {
            ArrayList arrayList2 = new ArrayList();
            SchemaService.Companion companion = SchemaService.Companion;
            BDXContainerModel bDXContainerModel = (BDXContainerModel) companion.getInstance().generateSchemaModel(iSchemaData, BDXContainerModel.class);
            if (bDXContainerModel != null) {
                SchemaModelTransformer.INSTANCE.transform(bDXContainerModel);
            }
            BDXPageModel bDXPageModel = (BDXPageModel) companion.getInstance().generateSchemaModel(iSchemaData, BDXPageModel.class);
            if (bDXPageModel != null) {
                SchemaModelTransformer.INSTANCE.transform(bDXPageModel);
            }
            IServiceCenter iServiceCenterInstance2 = ServiceCenter.Companion.instance();
            List<String> list3 = getBulletContext().getSchemeContext().LIZIZ;
            if (list3 != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                str3 = str;
            }
            ICommonConfigService iCommonConfigService3 = (ICommonConfigService) iServiceCenterInstance2.get(str3, IWebGlobalConfigService.class);
            if (iCommonConfigService3 == null || (modelType = iCommonConfigService3.getModelType()) == null) {
                modelType = BDXWebKitModel.class;
            }
            ISchemaModel iSchemaModelGenerateSchemaModel2 = companion.getInstance().generateSchemaModel(iSchemaData, modelType);
            getBulletContext().setSchemaModelUnion(new SchemaModelUnion(iSchemaData));
            getBulletContext().getSchemaModelUnion().LIZIZ = bDXContainerModel;
            getBulletContext().getSchemaModelUnion().LIZJ = bDXPageModel;
            getBulletContext().getSchemaModelUnion().LIZLLL = iSchemaModelGenerateSchemaModel2;
            List<String> list4 = getBulletContext().getSchemeContext().LIZIZ;
            if (list4 != null) {
                Iterator<T> it3 = list4.iterator();
                while (it3.hasNext()) {
                    ICommonConfigService iCommonConfigService4 = (ICommonConfigService) ServiceCenter.Companion.instance().get((String) it3.next(), IWebGlobalConfigService.class);
                    if (iCommonConfigService4 != null && (extraModelType = iCommonConfigService4.getExtraModelType()) != null) {
                        Iterator<T> it4 = extraModelType.iterator();
                        while (it4.hasNext()) {
                            ISchemaModel iSchemaModelGenerateSchemaModel3 = SchemaService.Companion.getInstance().generateSchemaModel(iSchemaData, (Class) it4.next());
                            if (iSchemaModelGenerateSchemaModel3 != null) {
                                arrayList2.add(iSchemaModelGenerateSchemaModel3);
                            }
                        }
                    }
                }
            }
            getBulletContext().getSchemeContext().LIZJ = arrayList2;
            this.l = BulletContextKt.useWebXBridge3(getBulletContext());
        }
        BDXWebKitModel bDXWebKitModelLIZLLL = LIZLLL();
        if (bDXWebKitModelLIZLLL != null && (enableVideoLandscape = bDXWebKitModelLIZLLL.getEnableVideoLandscape()) != null && Intrinsics.areEqual(enableVideoLandscape.getValue(), Boolean.TRUE)) {
            iFullScreenController = (IFullScreenController) getProviderFactory().provideInstance(IFullScreenController.class);
        } else {
            iFullScreenController = null;
        }
        this.j = iFullScreenController;
        return getBulletContext().getSchemaModelUnion();
    }

    @Override // com.bytedance.ies.bullet.forest.ForestWebInfoHelper
    public final Pair<Boolean, Scene> canInterceptByForest(WebResourceRequest webResourceRequest, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
        return ForestWebInfoHelper.DefaultImpls.LIZ(this, webResourceRequest, iServiceToken, bulletContext, schemaModelUnion);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse LJ(java.lang.String r18, com.bytedance.forest.model.Scene r19, boolean r20, android.webkit.WebResourceRequest r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate.LJ(java.lang.String, com.bytedance.forest.model.Scene, boolean, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    @Override // com.bytedance.ies.bullet.forest.ForestWebInfoHelper
    public final Pair<Boolean, Scene> canInterceptByForest(String str, boolean z, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
        return ForestWebInfoHelper.DefaultImpls.LIZIZ(this, str, z, iServiceToken, bulletContext, schemaModelUnion);
    }
}
