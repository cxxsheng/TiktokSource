package kotlin.jvm.internal;

import X.AbstractC1523690pe0;
import X.AbstractC1549270qJG;
import X.C0WAR;
import X.C1027510cji;
import X.C1218100hh7;
import X.C1484260ocP;
import X.C1506130pBg;
import X.C1506140pBh;
import X.C1507860pET;
import X.C1507870pEU;
import X.C1507910pEY;
import X.C1507970pEe;
import X.C1517020pTF;
import X.C1523870peI;
import X.C1524210peq;
import X.C1526580pif;
import X.C1529640pnb;
import X.C1530540pp3;
import X.C1530670ppG;
import X.C1530850ppY;
import X.C1531270pqE;
import X.C1531470pqY;
import X.C1535470px0;
import X.C1535480px1;
import X.C1537830q0o;
import X.C1554520qRj;
import X.C1556020qU9;
import X.C1556940qVd;
import X.C1557590qWg;
import X.C1561090qcK;
import X.C1561100qcL;
import X.C1561110qcM;
import X.C1561120qcN;
import X.C1571080qsR;
import X.C1573790qwo;
import X.C1573920qx1;
import X.C1574480qxv;
import X.C19A0;
import X.C21647319gy;
import X.C939290aRQ;
import X.InterfaceC1508420pFN;
import X.InterfaceC1548070qHK;
import X.InterfaceC1573960qx5;
import X.InterfaceC1574630qyA;
import Y.AUListenerS62S0400000_44;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rifle.perf.RifleAdPerfMonitor;
import com.bytedance.android.ad.sheo.resource.ResourceLoadCallback;
import com.bytedance.android.ad.sheo.resource.ResourceResult;
import com.bytedance.android.ad.sheo.resource.SHDefaultResourceLoader;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.resource.AnnieForestResourceLoader;
import com.bytedance.android.anniex.container.popup.AnnieXPopUpService;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.lite.container.AnnieXLiteContainer;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.ec.core.vmsdk.module.WorkerBridgeModule;
import com.bytedance.android.latch.internal.jsb.module.LynxLatchModule;
import com.bytedance.android.live.browser.jsbridge.utils.GyroscopeHelper;
import com.bytedance.android.livesdk.gecko.TC21GeckoClient;
import com.bytedance.android.livesdk.gecko.TC21GeckoClientImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.ResourceFetcherChain;
import com.bytedance.forest.model.HttpResponseCache;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.TTNetDepender;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.forest.postprocessor.ResourceProcessChain;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.component.AbsComponentView;
import com.bytedance.ies.android.loki_lynx.LynxComponentView;
import com.bytedance.ies.argus.api.interfaces.ArgusGeckoResponse;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.argus.repository.ArgusConfigType;
import com.bytedance.ies.argus.repository.ArgusGeckoFetchType;
import com.bytedance.ies.argus.repository.GeckoConfigFetcherKt;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.CustomWebSettings;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.preloadv2.cache.ImagePreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.ies.xbridge.platform.web.WebProcessorForMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.WorkerUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.facebook.common.references.CloseableReference;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.ad.model.AdLandingPageConfig;
import com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialServiceImpl;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorEvent;
import com.ss.android.ugc.aweme.commercialize.service.IAdMultiMaterialService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketShareResponse;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS504S0200000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C939290aRQ c939290aRQ, AnnieForestResourceLoader annieForestResourceLoader, int i) {
        super(1);
        this.$t = i;
        this.l0 = c939290aRQ;
        this.l1 = annieForestResourceLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1218100hh7 c1218100hh7, FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1218100hh7;
        this.l1 = feedLynxAdLightFeedbackComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(C1506130pBg c1506130pBg, C1506130pBg c1506130pBg2, Map.Entry<String, C1507970pEe> entry) {
        super(1);
        this.$t = entry;
        this.l0 = c1506130pBg;
        this.l1 = c1506130pBg2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(C1506140pBh c1506140pBh, C1506140pBh c1506140pBh2, Map.Entry<String, C1507910pEY> entry) {
        super(1);
        this.$t = entry;
        this.l0 = c1506140pBh;
        this.l1 = c1506140pBh2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1507860pET c1507860pET, C1506140pBh c1506140pBh, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1507860pET;
        this.l1 = c1506140pBh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1507870pEU c1507870pEU, C1506130pBg c1506130pBg, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1507870pEU;
        this.l1 = c1506130pBg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1507910pEY c1507910pEY, C1506140pBh c1506140pBh, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1507910pEY;
        this.l1 = c1506140pBh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1507970pEe c1507970pEe, C1506130pBg c1506130pBg, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1507970pEe;
        this.l1 = c1506130pBg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(InterfaceC1508420pFN interfaceC1508420pFN, InterfaceC1508420pFN<C0WAR> interfaceC1508420pFN2, C1537830q0o c1537830q0o) {
        super(1);
        this.$t = c1537830q0o;
        this.l0 = interfaceC1508420pFN;
        this.l1 = interfaceC1508420pFN2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(InterfaceC1508420pFN interfaceC1508420pFN, InterfaceC1508420pFN<C0WAR> interfaceC1508420pFN2, LoadFrom loadFrom) {
        super(1);
        this.$t = loadFrom;
        this.l1 = interfaceC1508420pFN;
        this.l0 = interfaceC1508420pFN2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(AbstractC1523690pe0 abstractC1523690pe0, WebResourceResponse webResourceResponse, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1523690pe0;
        this.l0 = webResourceResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1530850ppY c1530850ppY, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1530850ppY;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(Activity activity, AnnieXLiteContainer annieXLiteContainer, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = annieXLiteContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(Context context, AnnieXPopUpService annieXPopUpService, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = annieXPopUpService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(FragmentActivity fragmentActivity, C1573790qwo c1573790qwo, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = c1573790qwo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(RifleAdPerfMonitor rifleAdPerfMonitor, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l1 = rifleAdPerfMonitor;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(ResourceLoadCallback resourceLoadCallback, SHDefaultResourceLoader.LynxResourceConfig lynxResourceConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = resourceLoadCallback;
        this.l1 = lynxResourceConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(LynxLatchModule lynxLatchModule, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l1 = lynxLatchModule;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(TC21GeckoClientImpl tC21GeckoClientImpl, TC21GeckoClient.GeckoArgs geckoArgs, int i) {
        super(1);
        this.$t = i;
        this.l1 = tC21GeckoClientImpl;
        this.l0 = geckoArgs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(Response response, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l1 = response;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(ResourceProcessChain resourceProcessChain, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l1 = resourceProcessChain;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(LynxComponentView lynxComponentView, LokiComponentContextHolder lokiComponentContextHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = lynxComponentView;
        this.l0 = lokiComponentContextHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(ArgusConfigManager argusConfigManager, ArgusConfigType argusConfigType, int i) {
        super(1);
        this.$t = i;
        this.l1 = argusConfigManager;
        this.l0 = argusConfigType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(LoggerContext loggerContext, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = loggerContext;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(ContextProviderFactory contextProviderFactory, WebEngineGlobalConfig webEngineGlobalConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = contextProviderFactory;
        this.l1 = webEngineGlobalConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(SSWebView sSWebView, AbstractC1549270qJG abstractC1549270qJG, int i) {
        super(1);
        this.$t = i;
        this.l0 = sSWebView;
        this.l1 = abstractC1549270qJG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(LynxKitView lynxKitView, LynxKitView lynxKitView2, Function2<? super ResourceInfo, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = lynxKitView;
        this.l0 = lynxKitView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(PreloadItem preloadItem, PreloadItem preloadItem2, Function1<? super PreloadItem, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = preloadItem;
        this.l0 = preloadItem2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(ResLoader resLoader, ResLoader resLoader2, Function1<? super Response, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = resLoader;
        this.l0 = resLoader2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(JsBridge2 jsBridge2, IHybridComponent iHybridComponent, int i) {
        super(1);
        this.$t = i;
        this.l1 = jsBridge2;
        this.l0 = iHybridComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(WebPlatformDataProcessor webPlatformDataProcessor, XBridgeParamField xBridgeParamField, int i) {
        super(1);
        this.$t = i;
        this.l1 = webPlatformDataProcessor;
        this.l0 = xBridgeParamField;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(WebPlatformDataProcessor webPlatformDataProcessor, WebPlatformDataProcessor webPlatformDataProcessor2, KClass<? extends XBaseModel> kClass) {
        super(1);
        this.$t = kClass;
        this.l1 = webPlatformDataProcessor;
        this.l0 = webPlatformDataProcessor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor webPlatformDataProcessor, com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField xBridgeParamField, int i) {
        super(1);
        this.$t = i;
        this.l1 = webPlatformDataProcessor;
        this.l0 = xBridgeParamField;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor webPlatformDataProcessor, com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor webPlatformDataProcessor2, KClass<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> kClass) {
        super(1);
        this.$t = kClass;
        this.l1 = webPlatformDataProcessor;
        this.l0 = webPlatformDataProcessor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(com.bytedance.vmsdk.jsbridge.utils.Callback callback, WorkerBridgeModule workerBridgeModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = callback;
        this.l1 = workerBridgeModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(LynxResourceCallback lynxResourceCallback, LynxResourceCallback<byte[]> lynxResourceCallback2, LynxResourceRequest.LynxResourceType lynxResourceType) {
        super(1);
        this.$t = lynxResourceType;
        this.l0 = lynxResourceCallback;
        this.l1 = lynxResourceCallback2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(TransferModule transferModule, com.bytedance.vmsdk.jsbridge.utils.Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l1 = transferModule;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(AwemeRawAd awemeRawAd, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeRawAd;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(SharePackage sharePackage, SharePackage sharePackage2, Function1<? super SharePackage, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = sharePackage;
        this.l0 = sharePackage2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(HashMap map, HashMap<String, Pair<Method, XBridgeParamField>> map2, WebPlatformDataProcessor webPlatformDataProcessor) {
        super(1);
        this.$t = webPlatformDataProcessor;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(HashMap map, HashMap<String, Pair<Method, com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField>> map2, com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor webPlatformDataProcessor) {
        super(1);
        this.$t = webPlatformDataProcessor;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(Function1 function1, Function1<? super Throwable, Unit> function12, Function1<? super C1561110qcM, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(Function2 function2, Function2<Object, ? super Class<?>, ? extends Object> function22, IIDLGenericBridgeMethod<JSONObject, JSONObject> iIDLGenericBridgeMethod) {
        super(1);
        this.$t = iIDLGenericBridgeMethod;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(Function2 function2, Function2<Object, ? super Class<?>, ? extends Object> function22, IGenericBridgeMethod iGenericBridgeMethod) {
        super(1);
        this.$t = iGenericBridgeMethod;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(Ref.ObjectRef objectRef, XCoreBridgeMethod xCoreBridgeMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = objectRef;
        this.l1 = xCoreBridgeMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(Ref.ObjectRef objectRef, CountDownLatch countDownLatch, int i) {
        super(1);
        this.$t = i;
        this.l1 = objectRef;
        this.l0 = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.bytedance.forest.model.Response] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((C1530850ppY) aLambdaS504S0200000_31.l0).LIZIZ(null, new String[]{"res_load_internal_finish", "res_load_finish"});
        ((Ref.ObjectRef) aLambdaS504S0200000_31.l1).element = (Response) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((Boolean) obj).booleanValue();
        ((Response) aLambdaS504S0200000_31.l1).LJIIL(ResourceFrom.CDN);
        Response response = (Response) aLambdaS504S0200000_31.l1;
        if (!response.LIZ) {
            ((Function1) aLambdaS504S0200000_31.l0).invoke(response);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((ResourceProcessChain) aLambdaS504S0200000_31.l1).LIZ((Response) ((ProcessedData) obj).getData(), (Function1) aLambdaS504S0200000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((ResourceProcessChain) aLambdaS504S0200000_31.l1).LIZJ.LIZIZ(null, new String[]{"post_processor_execute_finish"});
        ((Function1) aLambdaS504S0200000_31.l0).invoke((Response) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, X.0pp3] */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((Ref.ObjectRef) aLambdaS504S0200000_31.l1).element = (C1530540pp3) obj;
        ((CountDownLatch) aLambdaS504S0200000_31.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ArgusGeckoResponse it = (ArgusGeckoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GeckoConfigFetcherKt.LIZJ((ArgusConfigManager) aLambdaS504S0200000_31.l1, (ArgusConfigType) aLambdaS504S0200000_31.l0, ArgusGeckoFetchType.CDN, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ArgusGeckoResponse it = (ArgusGeckoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GeckoConfigFetcherKt.LIZJ((ArgusConfigManager) aLambdaS504S0200000_31.l1, (ArgusConfigType) aLambdaS504S0200000_31.l0, ArgusGeckoFetchType.CDN, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((C1524210peq) ((AbstractC1523690pe0) aLambdaS504S0200000_31.l1)).LIZIZ = (WebResourceResponse) aLambdaS504S0200000_31.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((C1524210peq) ((AbstractC1523690pe0) aLambdaS504S0200000_31.l1)).LIZIZ = (WebResourceResponse) aLambdaS504S0200000_31.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        C1531470pqY it = (C1531470pqY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1508420pFN interfaceC1508420pFN = (InterfaceC1508420pFN) aLambdaS504S0200000_31.l0;
        if (interfaceC1508420pFN != null) {
            ((C1537830q0o) aLambdaS504S0200000_31.l1).getClass();
            interfaceC1508420pFN.accept(C1537830q0o.LIZJ(it));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ImagePreloadItem imagePreloadItem;
        CloseableReference<Bitmap> closeableReference = (CloseableReference) obj;
        if (closeableReference != null) {
            PreloadItem preloadItem = (PreloadItem) aLambdaS504S0200000_31.l1;
            Function1 function1 = (Function1) aLambdaS504S0200000_31.l0;
            if ((preloadItem instanceof ImagePreloadItem) && (imagePreloadItem = (ImagePreloadItem) preloadItem) != null) {
                imagePreloadItem.LJIL = closeableReference;
            }
            function1.invoke(preloadItem);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ResLoader.LJ(it, ((ResLoader) aLambdaS504S0200000_31.l1).LIZIZ);
        ((Function1) aLambdaS504S0200000_31.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$47(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Class<? extends XBaseModel> clsNestedClassType;
        Intrinsics.checkNotNullParameter(it, "it");
        WebPlatformDataProcessor webPlatformDataProcessor = (WebPlatformDataProcessor) aLambdaS504S0200000_31.l1;
        XBridgeParamField xBridgeParamField = (XBridgeParamField) aLambdaS504S0200000_31.l0;
        if (xBridgeParamField != null) {
            clsNestedClassType = xBridgeParamField.nestedClassType();
        } else {
            clsNestedClassType = null;
        }
        return webPlatformDataProcessor.proxyValue(clsNestedClassType, (JSONObject) it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((WebPlatformDataProcessor) aLambdaS504S0200000_31.l1).getMapWithDefault(JvmClassMappingKt.getJavaClass((KClass) aLambdaS504S0200000_31.l0), (JSONObject) it);
    }

    public static final Object invoke$50(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Class javaClass;
        KClass<? extends XBaseModel> kClass;
        Intrinsics.checkNotNullParameter(it, "it");
        C1507910pEY c1507910pEY = (C1507910pEY) aLambdaS504S0200000_31.l0;
        if (c1507910pEY != null && (kClass = c1507910pEY.LIZJ) != null) {
            javaClass = JvmClassMappingKt.getJavaClass((KClass) kClass);
        } else {
            javaClass = null;
        }
        return WebProcessorForMap.LJFF(javaClass, (JSONObject) it, (C1506140pBh) aLambdaS504S0200000_31.l1);
    }

    public static final Object invoke$54(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Class<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> clsNestedClassType;
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor webPlatformDataProcessor = (com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor) aLambdaS504S0200000_31.l1;
        com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField xBridgeParamField = (com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField) aLambdaS504S0200000_31.l0;
        if (xBridgeParamField != null) {
            clsNestedClassType = xBridgeParamField.nestedClassType();
        } else {
            clsNestedClassType = null;
        }
        return webPlatformDataProcessor.LJIIIZ(clsNestedClassType, (JSONObject) it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor) aLambdaS504S0200000_31.l1).LJFF(JvmClassMappingKt.getJavaClass((KClass) aLambdaS504S0200000_31.l0), (JSONObject) it);
    }

    public static final Object invoke$57(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Class javaClass;
        KClass<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> kClass;
        Intrinsics.checkNotNullParameter(it, "it");
        C1507970pEe c1507970pEe = (C1507970pEe) aLambdaS504S0200000_31.l0;
        if (c1507970pEe != null && (kClass = c1507970pEe.LIZJ) != null) {
            javaClass = JvmClassMappingKt.getJavaClass((KClass) kClass);
        } else {
            javaClass = null;
        }
        return com.bytedance.sdk.xbridge.cn.platform.web.WebProcessorForMap.LJFF(javaClass, (JSONObject) it, (C1506130pBg) aLambdaS504S0200000_31.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        AdLandingPageConfig adLandingPageConfig = (AdLandingPageConfig) obj;
        Intrinsics.checkNotNullParameter(adLandingPageConfig, "adLandingPageConfig");
        ((SSWebView) aLambdaS504S0200000_31.l0).setTimeInterval(adLandingPageConfig.getAutoJumpInterval());
        ((AbstractC1549270qJG) aLambdaS504S0200000_31.l1).B = adLandingPageConfig.getPauseList();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((TransferModule) aLambdaS504S0200000_31.l1).reportInterfaceError();
        ((com.bytedance.vmsdk.jsbridge.utils.Callback) aLambdaS504S0200000_31.l0).invoke(new JavaOnlyMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LynxLatchModule) aLambdaS504S0200000_31.l1).params.LIZIZ.LIZ(it);
        ((Callback) aLambdaS504S0200000_31.l0).invoke(((LynxLatchModule) aLambdaS504S0200000_31.l1).toWritableMap(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LynxLatchModule) aLambdaS504S0200000_31.l1).params.LIZIZ.LIZ(it);
        ((Callback) aLambdaS504S0200000_31.l0).invoke(((LynxLatchModule) aLambdaS504S0200000_31.l1).toWritableMap(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        JsBridge2 jsBridge2 = (JsBridge2) aLambdaS504S0200000_31.l1;
        if (jsBridge2 != null && !jsBridge2.LJFF) {
            jsBridge2.LJI("deviceOrientationEvent", GyroscopeHelper.LIZJ());
        }
        IHybridComponent iHybridComponent = (IHybridComponent) aLambdaS504S0200000_31.l0;
        if (iHybridComponent != null) {
            iHybridComponent.sendJsEvent("deviceOrientationEvent", GyroscopeHelper.LIZJ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ResLoadUtils.getChannelPath((File) ((TC21GeckoClientImpl) aLambdaS504S0200000_31.l1).LIZLLL.getValue(), ((TC21GeckoClient.GeckoArgs) aLambdaS504S0200000_31.l0).getAccessKey(), ((TC21GeckoClient.GeckoArgs) aLambdaS504S0200000_31.l0).getChannel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((C1531270pqE) obj).LIZ((HttpResponseCache) aLambdaS504S0200000_31.l0);
        ((TTNetDepender) aLambdaS504S0200000_31.l1).LIZ.LJI.LIZIZ(4, "TTNetDepender", false, null, "", new ALambdaS862S0100000_31(aLambdaS504S0200000_31, 116));
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        LynxViewBuilder receiver = (LynxViewBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.setDynamicComponentFetcher(new C1574480qxv((InterfaceC1574630qyA) aLambdaS504S0200000_31.l1));
        LynxEnv lynxEnvInst = LynxEnv.inst();
        Intrinsics.checkNotNullExpressionValue(lynxEnvInst, "LynxEnv.inst()");
        lynxEnvInst.setResProvider(new C1571080qsR((InterfaceC1574630qyA) aLambdaS504S0200000_31.l1));
        ((C1573920qx1) aLambdaS504S0200000_31.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        AbstractC1523690pe0 abstractC1523690pe0 = (AbstractC1523690pe0) aLambdaS504S0200000_31.l1;
        String strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(((C1523870peI) ((BaseAspectParams) aLambdaS504S0200000_31.l0)).LIZIZ(), "http://", "https://", false, 4, (Object) null);
        if (strReplaceFirst$default != null) {
            abstractC1523690pe0.LIZ.put("url", strReplaceFirst$default);
        } else {
            abstractC1523690pe0.getClass();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$29(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS504S0200000_31.l1;
        if (function2 != null) {
            Class<?> innerClassType = ((IIDLGenericBridgeMethod) ((IGenericBridgeMethod) aLambdaS504S0200000_31.l0)).getInnerClassType();
            if (innerClassType == null) {
                innerClassType = Object.class;
            }
            Object objInvoke = function2.invoke(it, innerClassType);
            if (objInvoke != null) {
                return objInvoke;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final Object invoke$30(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS504S0200000_31.l1;
        if (function2 != null) {
            Class<?> innerClassType = ((IIDLGenericBridgeMethod) ((IGenericBridgeMethod) aLambdaS504S0200000_31.l0)).getInnerClassType();
            if (innerClassType == null) {
                innerClassType = Object.class;
            }
            Object objInvoke = function2.invoke(it, innerClassType);
            if (objInvoke != null) {
                return objInvoke;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final Object invoke$33(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS504S0200000_31.l1;
        if (function2 != null) {
            Class<?> innerClassType = ((IIDLGenericBridgeMethod) aLambdaS504S0200000_31.l0).getInnerClassType();
            if (innerClassType == null) {
                innerClassType = Object.class;
            }
            Object objInvoke = function2.invoke(it, innerClassType);
            if (objInvoke != null) {
                return objInvoke;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final Object invoke$34(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS504S0200000_31.l1;
        if (function2 != null) {
            Class<?> innerClassType = ((IIDLGenericBridgeMethod) aLambdaS504S0200000_31.l0).getInnerClassType();
            if (innerClassType == null) {
                innerClassType = Object.class;
            }
            Object objInvoke = function2.invoke(it, innerClassType);
            if (objInvoke != null) {
                return objInvoke;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        boolean z;
        BulletRLContext resourceContext;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletContext context = ((LynxKitView) aLambdaS504S0200000_31.l1).getDelegate().getContext();
        if (context != null && (resourceContext = context.getResourceContext()) != null) {
            resourceContext.setResFrom(it.getStatisticFrom());
        }
        Function2 function2 = (Function2) aLambdaS504S0200000_31.l0;
        C1526580pif c1526580pif = ((LynxKitView) aLambdaS504S0200000_31.l1).k;
        if (c1526580pif != null) {
            z = c1526580pif.LJIILLIIL;
        } else {
            z = false;
        }
        function2.invoke(it, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static final Object invoke$36(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS504S0200000_31.l1;
        if (function2 != null) {
            Class<?> innerClassType = ((IIDLGenericBridgeMethod) aLambdaS504S0200000_31.l0).getInnerClassType();
            if (innerClassType == null) {
                innerClassType = Object.class;
            }
            Object objInvoke = function2.invoke(it, innerClassType);
            if (objInvoke != null) {
                return objInvoke;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final Object invoke$37(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS504S0200000_31.l1;
        if (function2 != null) {
            Class<?> innerClassType = ((IIDLGenericBridgeMethod) aLambdaS504S0200000_31.l0).getInnerClassType();
            if (innerClassType == null) {
                innerClassType = Object.class;
            }
            Object objInvoke = function2.invoke(it, innerClassType);
            if (objInvoke != null) {
                return objInvoke;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        Intrinsics.checkNotNullExpressionValue(writableMapCreateMap, "createMap()");
        return writableMapCreateMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        String strName;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aLambdaS504S0200000_31.l0;
        if (lynxResourceCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            LynxResourceRequest.LynxResourceType lynxResourceType = (LynxResourceRequest.LynxResourceType) aLambdaS504S0200000_31.l1;
            if (lynxResourceType != null) {
                strName = lynxResourceType.name();
            } else {
                strName = null;
            }
            sb.append(strName);
            sb.append(" load error, ");
            sb.append(it.getMessage());
            lynxResourceCallback.onResponse(LynxResourceResponse.onFailed(new Error(StringBuilderCache.release(sb))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        String strName;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aLambdaS504S0200000_31.l0;
        if (lynxResourceCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            LynxResourceRequest.LynxResourceType lynxResourceType = (LynxResourceRequest.LynxResourceType) aLambdaS504S0200000_31.l1;
            if (lynxResourceType != null) {
                strName = lynxResourceType.name();
            } else {
                strName = null;
            }
            sb.append(strName);
            sb.append(" load error, ");
            sb.append(it.getMessage());
            lynxResourceCallback.onResponse(LynxResourceResponse.onFailed(new Error(StringBuilderCache.release(sb))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        IRouterAbilityProvider it = (IRouterAbilityProvider) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HybridLogger.INSTANCE.i("XRouter", "routerService close page", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page", String.valueOf(it.getSchema()))), (LoggerContext) aLambdaS504S0200000_31.l0);
        ((Ref.BooleanRef) aLambdaS504S0200000_31.l1).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        IRouterAbilityProvider it = (IRouterAbilityProvider) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HybridLogger.INSTANCE.i("XRouter", "routerService close popup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup", String.valueOf(it.getSchema()))), (LoggerContext) aLambdaS504S0200000_31.l0);
        ((Ref.BooleanRef) aLambdaS504S0200000_31.l1).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        IRouterAbilityProvider it = (IRouterAbilityProvider) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HybridLogger.INSTANCE.i("XRouter", "routerService close lite page", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("litePage", String.valueOf(it.getSchema()))), (LoggerContext) aLambdaS504S0200000_31.l0);
        ((Ref.BooleanRef) aLambdaS504S0200000_31.l1).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        XBridgeParamField xBridgeParamField;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pair = (Pair) ((HashMap) aLambdaS504S0200000_31.l0).get(it.getFirst());
        if (pair != null) {
            xBridgeParamField = (XBridgeParamField) pair.getSecond();
        } else {
            xBridgeParamField = null;
        }
        return ((WebPlatformDataProcessor) aLambdaS504S0200000_31.l1).convertValueWithAnnotation(it.getSecond(), xBridgeParamField);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        C1535480px1 createDialogHolder = (C1535480px1) obj;
        Intrinsics.checkNotNullParameter(createDialogHolder, "$this$createDialogHolder");
        createDialogHolder.LJ((FragmentActivity) ((Context) aLambdaS504S0200000_31.l0));
        createDialogHolder.LJIIJJI = new C1535470px0();
        createDialogHolder.LJII = new LynxViewClient() { // from class: X.0pww
        };
        createDialogHolder.LJI = new WebViewClient() { // from class: X.0W7x
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }
        };
        createDialogHolder.LIZ(((AnnieXPopUpService) aLambdaS504S0200000_31.l1).getBid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return WebProcessorForMap.LIZ(it.getSecond(), ((C1507860pET) aLambdaS504S0200000_31.l0).LIZIZ.get(it.getFirst()), (C1506140pBh) aLambdaS504S0200000_31.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C1507860pET c1507860pET = ((C1506140pBh) aLambdaS504S0200000_31.l0).LJ.get(JvmClassMappingKt.getJavaClass((KClass) ((C1507910pEY) ((Map.Entry) aLambdaS504S0200000_31.l1).getValue()).LIZJ));
        Intrinsics.checkNotNull(c1507860pET);
        return WebProcessorForMap.LIZIZ((JSONObject) v, c1507860pET, (C1506140pBh) aLambdaS504S0200000_31.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField xBridgeParamField;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pair = (Pair) ((HashMap) aLambdaS504S0200000_31.l0).get(it.getFirst());
        if (pair != null) {
            xBridgeParamField = (com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField) pair.getSecond();
        } else {
            xBridgeParamField = null;
        }
        return ((com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor) aLambdaS504S0200000_31.l1).LIZLLL(it.getSecond(), xBridgeParamField);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return com.bytedance.sdk.xbridge.cn.platform.web.WebProcessorForMap.LIZ(it.getSecond(), ((C1507870pEU) aLambdaS504S0200000_31.l0).LIZIZ.get(it.getFirst()), (C1506130pBg) aLambdaS504S0200000_31.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C1507870pEU c1507870pEU = ((C1506130pBg) aLambdaS504S0200000_31.l0).LJ.get(JvmClassMappingKt.getJavaClass((KClass) ((C1507970pEe) ((Map.Entry) aLambdaS504S0200000_31.l1).getValue()).LIZJ));
        Intrinsics.checkNotNull(c1507870pEU);
        return com.bytedance.sdk.xbridge.cn.platform.web.WebProcessorForMap.LIZIZ((JSONObject) v, c1507870pEU, (C1506130pBg) aLambdaS504S0200000_31.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        C1556940qVd fill = (C1556940qVd) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        String str = ((C1218100hh7) aLambdaS504S0200000_31.l0).LIZ.LIZ;
        fill.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        fill.LIZ = str;
        fill.LIZIZ = ((FeedLynxAdLightFeedbackComponent) aLambdaS504S0200000_31.l1).LJJLIIIJLLLLLLLZ();
        fill.LIZJ = ((FeedLynxAdLightFeedbackComponent) aLambdaS504S0200000_31.l1).D;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        C1556020qU9 fill = (C1556020qU9) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        fill.LIZ(((C1554520qRj) aLambdaS504S0200000_31.l1).LJI.LIZ);
        fill.LIZIZ = (LifecycleOwner) ((Activity) aLambdaS504S0200000_31.l0);
        C1554520qRj c1554520qRj = (C1554520qRj) aLambdaS504S0200000_31.l1;
        fill.LIZJ = c1554520qRj.LIZ.LIZ;
        fill.LIZLLL = Integer.valueOf(c1554520qRj.LJI.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        C1535480px1 createDialogHolder = (C1535480px1) obj;
        Intrinsics.checkNotNullParameter(createDialogHolder, "$this$createDialogHolder");
        createDialogHolder.LJ((FragmentActivity) aLambdaS504S0200000_31.l0);
        createDialogHolder.LJII = new LynxViewClient() { // from class: X.0pyi
        };
        createDialogHolder.LJI = new WebViewClient() { // from class: X.0W7y
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }
        };
        final C1573790qwo c1573790qwo = (C1573790qwo) aLambdaS504S0200000_31.l1;
        createDialogHolder.LJIIJJI = new C1535470px0() { // from class: X.0qwp
            @Override // X.C1535470px0
            public final void LIZ() {
                C1573790qwo c1573790qwo2 = c1573790qwo;
                float f = c1573790qwo2.LIZJ;
                if (f <= 0.0f) {
                    f = c1573790qwo2.LIZLLL / 2;
                }
                C21588719Uc c21588719Uc = new C21588719Uc(f, f, PanelType.UNKNOWN);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f - c1573790qwo2.LIZLLL);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS62S0400000_44(valueAnimatorOfFloat, new Ref.BooleanRef(), c21588719Uc, c1573790qwo2, 1));
                valueAnimatorOfFloat.start();
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("btm", ((Ref.ObjectRef) aLambdaS504S0200000_31.l0).element);
        jSONObject.put("jsb_name", "getBtmEventParams");
        String pageUrl = HybridContainerContextManager.INSTANCE.getPageUrl(((XCoreBridgeMethod) aLambdaS504S0200000_31.l1).getContextProviderFactory());
        if (pageUrl != null) {
            jSONObject.put("url", pageUrl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) throws JSONException {
        com.bytedance.vmsdk.jsbridge.utils.Callback callback = (com.bytedance.vmsdk.jsbridge.utils.Callback) aLambdaS504S0200000_31.l0;
        WorkerBridgeModule workerBridgeModule = (WorkerBridgeModule) aLambdaS504S0200000_31.l1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        jSONObject.put("data", (JSONObject) obj);
        callback.invoke(workerBridgeModule.toWritableMap(jSONObject));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) throws JSONException {
        com.bytedance.vmsdk.jsbridge.utils.Callback callback = (com.bytedance.vmsdk.jsbridge.utils.Callback) aLambdaS504S0200000_31.l0;
        WorkerBridgeModule workerBridgeModule = (WorkerBridgeModule) aLambdaS504S0200000_31.l1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("msg", ((Throwable) obj).getMessage());
        callback.invoke(workerBridgeModule.toWritableMap(jSONObject));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        C1561090qcK c1561090qcK;
        C1561100qcL c1561100qcL;
        C1561110qcM resourceMetaData = (C1561110qcM) obj;
        Intrinsics.checkNotNullParameter(resourceMetaData, "resourceMetaData");
        C1561120qcN c1561120qcN = resourceMetaData.LIZ;
        if ((c1561120qcN instanceof C1561100qcL) && c1561120qcN != null && (c1561100qcL = (C1561100qcL) c1561120qcN) != null) {
            ResourceLoadCallback resourceLoadCallback = (ResourceLoadCallback) aLambdaS504S0200000_31.l0;
            resourceLoadCallback.onResult(new ResourceResult(c1561100qcL.LIZ, ((SHDefaultResourceLoader.LynxResourceConfig) aLambdaS504S0200000_31.l1).getCdnUrl(), null));
            resourceLoadCallback.onSuccessGetResultFromCdn();
        } else if ((c1561120qcN instanceof C1561090qcK) && c1561120qcN != null && (c1561090qcK = (C1561090qcK) c1561120qcN) != null) {
            ResourceLoadCallback resourceLoadCallback2 = (ResourceLoadCallback) aLambdaS504S0200000_31.l0;
            resourceLoadCallback2.onResult(new ResourceResult(new FileInputStream(c1561090qcK.LIZ), null, null));
            resourceLoadCallback2.onSuccessGetResultFromCdn();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        Response response;
        Response response2 = (Response) obj;
        boolean z = response2 instanceof C1529640pnb;
        if (!z) {
            response = null;
        } else {
            response = response2;
        }
        C1529640pnb c1529640pnb = (C1529640pnb) response;
        if ((c1529640pnb != null && c1529640pnb.LJIL) || (!z && response2.getFrom() == ResourceFrom.MEMORY)) {
            C1530670ppG c1530670ppG = ((ResourceFetcherChain) aLambdaS504S0200000_31.l1).LJI.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("A succeed processed response from ");
            sb.append(((ResourceFetcherChain) aLambdaS504S0200000_31.l1).LIZLLL.getFrom());
            sb.append(" do not need goes processor pipe through");
            C1530670ppG.LIZ(c1530670ppG, 4, "ResourceFetcherChain", StringBuilderCache.release(sb), true, null, null, 48);
            ((Function1) aLambdaS504S0200000_31.l0).invoke(response2);
        } else {
            ResourceProcessChain resourceProcessChain = ((ResourceFetcherChain) aLambdaS504S0200000_31.l1).LJFF;
            if (resourceProcessChain == null) {
                Intrinsics.throwNpe();
            }
            resourceProcessChain.LIZIZ(response2, (Function1) aLambdaS504S0200000_31.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        IWebGlobalConfigService iWebGlobalConfigService = (IWebGlobalConfigService) obj;
        Intrinsics.checkNotNullParameter(iWebGlobalConfigService, "$this$null");
        BulletWebViewClient bulletWebViewClientCreateWebViewClientDelegate = iWebGlobalConfigService.createWebViewClientDelegate((ContextProviderFactory) aLambdaS504S0200000_31.l0);
        if (bulletWebViewClientCreateWebViewClientDelegate != null) {
            ((ArrayList) ((WebEngineGlobalConfig) aLambdaS504S0200000_31.l1).LIZJ).add(bulletWebViewClientCreateWebViewClientDelegate);
        }
        BulletWebChromeClient bulletWebChromeClientCreateWebChromeClientDelegate = iWebGlobalConfigService.createWebChromeClientDelegate((ContextProviderFactory) aLambdaS504S0200000_31.l0);
        if (bulletWebChromeClientCreateWebChromeClientDelegate != null) {
            ((ArrayList) ((WebEngineGlobalConfig) aLambdaS504S0200000_31.l1).LIZLLL).add(bulletWebChromeClientCreateWebChromeClientDelegate);
        }
        IJavascriptInterfaceDelegate iJavascriptInterfaceDelegateCreateJavascriptInterfaceDelegate = iWebGlobalConfigService.createJavascriptInterfaceDelegate((ContextProviderFactory) aLambdaS504S0200000_31.l0);
        if (iJavascriptInterfaceDelegateCreateJavascriptInterfaceDelegate != null) {
            ((ArrayList) ((WebEngineGlobalConfig) aLambdaS504S0200000_31.l1).LJ).add(iJavascriptInterfaceDelegateCreateJavascriptInterfaceDelegate);
        }
        IWebViewLoadUrlInterceptorDelegate iWebViewLoadUrlInterceptorDelegateCreateWebViewLoadUrlInterceptorDelegate = iWebGlobalConfigService.createWebViewLoadUrlInterceptorDelegate((ContextProviderFactory) aLambdaS504S0200000_31.l0);
        if (iWebViewLoadUrlInterceptorDelegateCreateWebViewLoadUrlInterceptorDelegate != null) {
            ((WebEngineGlobalConfig) aLambdaS504S0200000_31.l1).LJFF = iWebViewLoadUrlInterceptorDelegateCreateWebViewLoadUrlInterceptorDelegate;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getFilePath() != null) {
            C939290aRQ c939290aRQ = (C939290aRQ) aLambdaS504S0200000_31.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exist gecko file url ");
            sb.append(c939290aRQ.LIZJ);
            sb.append(" localPath: ");
            sb.append(response.getFilePath());
            C1484260ocP.LIZLLL("AnnieForestResourceLoader", StringBuilderCache.release(sb), false);
        } else {
            C939290aRQ c939290aRQ2 = (C939290aRQ) aLambdaS504S0200000_31.l0;
            final PreloaderURLItem preloaderURLItem = new PreloaderURLItem(c939290aRQ2.LIZ, (String) null, c939290aRQ2.LIZIZ, new String[]{((AnnieForestResourceLoader) aLambdaS504S0200000_31.l1).LLIIIILZ(c939290aRQ2.LIZJ)});
            preloaderURLItem.setPriorityLevel(0);
            preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0pvB
                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key ");
                    sb2.append(preloaderURLItem.getKey());
                    sb2.append(" preload state key: ");
                    sb2.append(preLoaderItemCallBackInfo.getKey());
                    C1484260ocP.LIZLLL("AnnieForestResourceLoader", StringBuilderCache.release(sb2), false);
                }
            });
            TTVideoEngine.addTask(preloaderURLItem);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059 A[PHI: r0
      0x0059: PHI (r0v7 android.webkit.WebResourceResponse) = (r0v6 android.webkit.WebResourceResponse), (r0v12 android.webkit.WebResourceResponse) binds: [B:10:0x0028, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$45(kotlin.jvm.internal.ALambdaS504S0200000_31 r5, java.lang.Object r6) {
        /*
            com.bytedance.ies.bullet.service.base.ResourceInfo r6 = (com.bytedance.ies.bullet.service.base.ResourceInfo) r6
            java.lang.String r0 = "_resourceInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.getFilePath()
            r2 = 1
            if (r0 == 0) goto L60
            int r0 = r0.length()
            if (r0 == 0) goto L60
            r0 = 0
            r0 = r0 ^ 1
            r4 = 0
            if (r0 == 0) goto L60
            if (r6 == 0) goto L60
            java.lang.Object r3 = r5.l1
            X.0pFN r3 = (X.InterfaceC1508420pFN) r3
            java.lang.Object r5 = r5.l0
            com.bytedance.pia.core.api.resource.LoadFrom r5 = (com.bytedance.pia.core.api.resource.LoadFrom) r5
            android.webkit.WebResourceResponse r0 = r6.getWebResourceResponse()
            if (r0 != 0) goto L59
            com.bytedance.ies.bullet.service.base.ResourceType r0 = r6.getType()
            if (r0 == 0) goto L5d
            int[] r1 = X.C1526180pi1.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L65
            r0 = 2
            if (r1 != r0) goto L5d
            com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils r2 = com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils.INSTANCE
            com.bytedance.ies.bullet.core.BulletEnv$Companion r0 = com.bytedance.ies.bullet.core.BulletEnv.Companion
            com.bytedance.ies.bullet.core.BulletEnv r0 = r0.getInstance()
            android.app.Application r0 = r0.getApplication()
            if (r0 == 0) goto L63
            android.content.res.AssetManager r1 = r0.getAssets()
        L4f:
            java.lang.String r0 = r6.getFilePath()
            android.webkit.WebResourceResponse r0 = r2.loadLocalAssetResponse(r1, r0)
        L57:
            if (r0 == 0) goto L5d
        L59:
            X.0WA3 r4 = X.C1526030phm.LIZLLL(r0, r5)
        L5d:
            r3.accept(r4)
        L60:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L63:
            r1 = r4
            goto L4f
        L65:
            com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils r1 = com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils.INSTANCE
            java.lang.String r0 = r6.getFilePath()
            android.webkit.WebResourceResponse r0 = r1.loadLocalDiskResponse(r0)
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS504S0200000_31.invoke$45(kotlin.jvm.internal.ALambdaS504S0200000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) throws JSONException {
        if (((Boolean) obj).booleanValue()) {
            int iLIZ = C21647319gy.LIZ((Activity) aLambdaS504S0200000_31.l0);
            int iPx2Dp = (int) ResUtil.INSTANCE.px2Dp(C21647319gy.LIZ((Activity) aLambdaS504S0200000_31.l0));
            try {
                ((AnnieXLiteContainer) aLambdaS504S0200000_31.l1).possiblyResizeChildOfContent(iLIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.lit.con.AnnieXLiteContainer$observerKeyboardStatusChange$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            ((AnnieXLiteContainer) aLambdaS504S0200000_31.l1).sendKeyboardStatusChangeEvent(true, iPx2Dp);
        } else {
            try {
                ((AnnieXLiteContainer) aLambdaS504S0200000_31.l1).possiblyResizeChildOfContent(0);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann1.lit.con.AnnieXLiteContainer$observerKeyboardStatusChange$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            ((AnnieXLiteContainer) aLambdaS504S0200000_31.l1).sendKeyboardStatusChangeEvent(false, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        String strOptString;
        JSONObject jSONObject = (JSONObject) obj;
        ECTransferInterceptorEvent event = ((TransferModule) aLambdaS504S0200000_31.l1).getEvent();
        if (event != null) {
            event.LIZLLL = Long.valueOf(jSONObject.optLong("status_code"));
        }
        ECTransferInterceptorEvent event2 = ((TransferModule) aLambdaS504S0200000_31.l1).getEvent();
        if (event2 != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("logid")) == null) {
                strOptString = "";
            }
            event2.LJ = strOptString;
        }
        com.bytedance.vmsdk.jsbridge.utils.Callback callback = (com.bytedance.vmsdk.jsbridge.utils.Callback) aLambdaS504S0200000_31.l0;
        TransferModule transferModule = (TransferModule) aLambdaS504S0200000_31.l1;
        Intrinsics.checkNotNull(jSONObject);
        callback.invoke(transferModule.toJavaOnlyMap(jSONObject));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0qlt] */
    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        final IAdMultiMaterialService iAdMultiMaterialServiceLIZJ;
        ContextProviderFactory it = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((AwemeRawAd) aLambdaS504S0200000_31.l1).getRecommendExtra() != null) {
            final C1557590qWg c1557590qWg = new C1557590qWg();
            c1557590qWg.LIZJ = true;
            it.registerHolder(C1557590qWg.class, c1557590qWg);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdMultiMaterialService.class, false);
            if (serviceFromMap != null) {
                iAdMultiMaterialServiceLIZJ = (IAdMultiMaterialService) serviceFromMap;
            } else {
                iAdMultiMaterialServiceLIZJ = AdMultiMaterialServiceImpl.LIZJ();
            }
            if (iAdMultiMaterialServiceLIZJ != 0) {
                String recommendExtra = ((AwemeRawAd) aLambdaS504S0200000_31.l1).getRecommendExtra();
                final Aweme aweme = (Aweme) aLambdaS504S0200000_31.l0;
                iAdMultiMaterialServiceLIZJ.LIZ(recommendExtra, new C19A0() { // from class: X.0qlt
                    @Override // X.C19A0
                    public final void onCancel(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.C19A0
                    public final void onFail(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
                    @Override // X.C19A0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C215361199w r4) {
                        /*
                            r3 = this;
                            java.lang.String r0 = "data"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            X.0qWg r1 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2
                            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                            if (r0 == 0) goto L39
                            java.lang.String r0 = r0.getRecommendTitle()
                        L13:
                            r1.LIZ = r0
                            X.0qWg r2 = r1
                            com.ss.android.ugc.aweme.commercialize.service.IAdMultiMaterialService r0 = r3
                            X.0Fvk r1 = r0.LIZIZ()
                            java.util.List r0 = r4.LIZ()
                            if (r0 == 0) goto L2f
                            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                            if (r0 == 0) goto L2f
                            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
                            if (r0 != 0) goto L34
                        L2f:
                            java.util.ArrayList r0 = new java.util.ArrayList
                            r0.<init>()
                        L34:
                            r1.mData = r0
                            r2.LIZIZ = r1
                            return
                        L39:
                            r0 = 0
                            goto L13
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1567020qlt.LIZ(X.199w):void");
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        Function1 function1;
        Bundle extras;
        JSONObject jSONObjectLIZLLL;
        RedPacketShareResponse it = (RedPacketShareResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SharePackage sharePackage = (SharePackage) aLambdaS504S0200000_31.l1;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            String strLJJLIIIJLLLLLLLZ = it.LJJLIIIJLLLLLLLZ();
            if (strLJJLIIIJLLLLLLLZ != null && (jSONObjectLIZLLL = C1027510cji.LIZLLL(strLJJLIIIJLLLLLLLZ)) != null) {
                extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("msgType", it.LJJLIIIJLJLI()), TuplesKt.to("msgContent", jSONObjectLIZLLL)))));
            }
            extras.putBoolean("data_ready", true);
        }
        SharePackage sharePackage2 = (SharePackage) aLambdaS504S0200000_31.l1;
        if (sharePackage2 != null && (function1 = (Function1) aLambdaS504S0200000_31.l0) != null) {
            function1.invoke(sharePackage2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        ((Boolean) obj).booleanValue();
        AdLog.Log log = AdLog.get();
        log.tag(((C1554520qRj) aLambdaS504S0200000_31.l1).LJ.LIZ);
        log.label("open_url_h5");
        log.creativeId(((C1554520qRj) aLambdaS504S0200000_31.l1).LIZ.LIZIZ);
        log.logExtra(((C1554520qRj) aLambdaS504S0200000_31.l1).LIZ.LIZJ);
        log.groupId(((C1554520qRj) aLambdaS504S0200000_31.l1).LIZ.LIZLLL);
        log.refer(((C1554520qRj) aLambdaS504S0200000_31.l1).LJ.LIZIZ);
        log.sendV1((Context) aLambdaS504S0200000_31.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (((RifleAdPerfMonitor) aLambdaS504S0200000_31.l1).LJI.compareAndSet(false, true)) {
            ((RifleAdPerfMonitor) aLambdaS504S0200000_31.l1).LJ = ((Throwable) aLambdaS504S0200000_31.l0).getMessage();
            ((RifleAdPerfMonitor) aLambdaS504S0200000_31.l1).LIZJ.put("load_fail", Long.valueOf(SystemClock.elapsedRealtime() - ((RifleAdPerfMonitor) aLambdaS504S0200000_31.l1).LIZ));
            ((RifleAdPerfMonitor) aLambdaS504S0200000_31.l1).LJIIJ();
        }
        InterfaceC1548070qHK interfaceC1548070qHK = ((RifleAdPerfMonitor) aLambdaS504S0200000_31.l1).LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadUriFail              :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [error = ");
            sb.append(((Throwable) aLambdaS504S0200000_31.l0).getMessage());
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS504S0200000_31.l1).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.e(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        r2 = r9.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (r2 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        if (r2.LJ <= ((com.bytedance.forest.model.HttpResponseCache) r8.l0).LJ) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        r9 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS504S0200000_31 r8, java.lang.Object r9) {
        /*
            com.bytedance.forest.model.HttpResponseCache r9 = (com.bytedance.forest.model.HttpResponseCache) r9
            int r1 = r9.LJ
            java.lang.Object r0 = r8.l0
            com.bytedance.forest.model.HttpResponseCache r0 = (com.bytedance.forest.model.HttpResponseCache) r0
            int r0 = r0.LJ
            if (r1 <= r0) goto L14
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r0, r0)
            return r2
        L14:
            java.lang.String r1 = r9.LIZIZ()
            java.lang.Object r0 = r8.l0
            com.bytedance.forest.model.HttpResponseCache r0 = (com.bytedance.forest.model.HttpResponseCache) r0
            java.lang.String r0 = r0.LIZIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L49
            java.lang.Object r0 = r8.l1
            com.bytedance.forest.pollyfill.TTNetDepender r0 = (com.bytedance.forest.pollyfill.TTNetDepender) r0
            X.0ppY r0 = r0.LIZ
            X.0ppG r1 = r0.LJI
            r2 = 6
            java.lang.String r3 = "TTNetDepender"
            r5 = 0
            kotlin.jvm.internal.ALambdaS556S0200000_31 r7 = new kotlin.jvm.internal.ALambdaS556S0200000_31
            r0 = 15
            r7.<init>(r8, r9, r0)
            r4 = 1
            java.lang.String r6 = ""
            r1.LIZIZ(r2, r3, r4, r5, r6, r7)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r1, r0)
            return r2
        L49:
            java.lang.Object r3 = r8.l0
            com.bytedance.forest.model.HttpResponseCache r3 = (com.bytedance.forest.model.HttpResponseCache) r3
            java.util.concurrent.atomic.AtomicReference<X.0pqJ> r0 = r9.LIZ
            java.lang.Object r2 = r0.get()
            java.util.concurrent.atomic.AtomicReference<X.0pqJ> r0 = r3.LIZ
            r0.set(r2)
            java.util.concurrent.atomic.AtomicReference<X.0pqJ> r1 = r9.LIZ
        L5a:
            boolean r0 = r1.compareAndSet(r2, r3)
            if (r0 != 0) goto L78
            java.lang.Object r0 = r1.get()
            if (r0 == r2) goto L5a
            com.bytedance.forest.model.HttpResponseCache r2 = r9.LIZJ()
            if (r2 == 0) goto L78
            int r1 = r2.LJ
            java.lang.Object r0 = r8.l0
            com.bytedance.forest.model.HttpResponseCache r0 = (com.bytedance.forest.model.HttpResponseCache) r0
            int r0 = r0.LJ
            if (r1 <= r0) goto L49
            r9 = r2
            goto L49
        L78:
            java.lang.Object r0 = r8.l1
            com.bytedance.forest.pollyfill.TTNetDepender r0 = (com.bytedance.forest.pollyfill.TTNetDepender) r0
            X.0ppY r0 = r0.LIZ
            X.0ppG r1 = r0.LJI
            r2 = 4
            java.lang.String r3 = "TTNetDepender"
            r4 = 0
            r5 = 0
            kotlin.jvm.internal.ALambdaS862S0100000_31 r7 = new kotlin.jvm.internal.ALambdaS862S0100000_31
            r0 = 115(0x73, float:1.61E-43)
            r7.<init>(r8, r0)
            java.lang.String r6 = ""
            r1.LIZIZ(r2, r3, r4, r5, r6, r7)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.<init>(r0, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS504S0200000_31.invoke$17(kotlin.jvm.internal.ALambdaS504S0200000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        Response res = (Response) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSucceed()) {
            byte[] bArrProvideBytes = res.provideBytes();
            if (bArrProvideBytes == null) {
                ((Function1) aLambdaS504S0200000_31.l0).invoke(new Throwable("forest load succeeded but null bytes"));
            } else {
                String filePath = res.getFilePath();
                if (filePath != null && filePath.length() != 0) {
                    Function1 function1 = (Function1) aLambdaS504S0200000_31.l1;
                    C1561110qcM c1561110qcM = new C1561110qcM();
                    C1561090qcK c1561090qcK = new C1561090qcK(new File(res.getFilePath()), ResourceFrom.CDN);
                    res.isCache();
                    Uri.parse(res.getFilePath());
                    c1561110qcM.LIZ = c1561090qcK;
                    function1.invoke(c1561110qcM);
                } else {
                    Function1 function12 = (Function1) aLambdaS504S0200000_31.l1;
                    C1561110qcM c1561110qcM2 = new C1561110qcM();
                    c1561110qcM2.LIZ = new C1561100qcL(new ByteArrayInputStream(bArrProvideBytes), ResourceFrom.CDN);
                    function12.invoke(c1561110qcM2);
                }
            }
        } else {
            ((Function1) aLambdaS504S0200000_31.l0).invoke(new Throwable("forest load failed"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        View viewRealView;
        UIGroup<UIBody.UIBodyView> lynxUIRoot;
        EventTarget eventTargetHitTest;
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        LynxTouchEvent.Point pointConvert;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1573960qx5 interfaceC1573960qx5 = ((LynxComponentView) aLambdaS504S0200000_31.l1).j;
        if (interfaceC1573960qx5 != null) {
            viewRealView = interfaceC1573960qx5.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof LynxView)) {
            viewRealView = null;
        }
        LynxView lynxView = (LynxView) viewRealView;
        if (lynxView != null && (lynxUIRoot = lynxView.getLynxUIRoot()) != null && (eventTargetHitTest = lynxView.getLynxUIRoot().hitTest(lynxView.getWidth() / 2, lynxView.getHeight() / 2)) != null && (lynxContext = lynxView.getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxTouchEvent.Point point = new LynxTouchEvent.Point(((LynxComponentView) aLambdaS504S0200000_31.l1).getX(), ((LynxComponentView) aLambdaS504S0200000_31.l1).getY());
            ((LynxComponentView) aLambdaS504S0200000_31.l1).getClass();
            if (eventTargetHitTest instanceof LynxBaseUI) {
                Rect boundingClientRect = lynxUIRoot.getBoundingClientRect();
                Intrinsics.checkNotNullExpressionValue(boundingClientRect, "rootUi.boundingClientRect");
                pointConvert = point.convert(boundingClientRect, ((LynxBaseUI) eventTargetHitTest).getBoundingClientRect());
                Intrinsics.checkNotNullExpressionValue(pointConvert, "clientPoint.convert(clientRect, viewRect)");
            } else {
                pointConvert = point;
            }
            eventEmitter.sendTouchEvent(new LynxTouchEvent(eventTargetHitTest.getSign(), "tap", point, point, pointConvert));
            AbsComponentView.mark$default((LynxComponentView) aLambdaS504S0200000_31.l1, "addTouchDelegateView: click fired", null, 2, null);
            LokiComponentMonitorSession componentMonitorSession = ((LokiComponentContextHolder) aLambdaS504S0200000_31.l0).getComponentMonitorSession();
            if (componentMonitorSession != null) {
                componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "hot_area_click", componentMonitorSession.LJJII).LIZJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        CustomWebSettings customWebSettings;
        IWebGlobalConfigService iWebGlobalConfigService = (IWebGlobalConfigService) obj;
        Intrinsics.checkNotNullParameter(iWebGlobalConfigService, "$this$null");
        WebEngineGlobalConfig webEngineGlobalConfig = (WebEngineGlobalConfig) aLambdaS504S0200000_31.l1;
        if (webEngineGlobalConfig.LJI == null) {
            webEngineGlobalConfig.LJI = iWebGlobalConfigService.createCustomSettings((ContextProviderFactory) aLambdaS504S0200000_31.l0);
        } else {
            CustomWebSettings customWebSettingsCreateCustomSettings = iWebGlobalConfigService.createCustomSettings((ContextProviderFactory) aLambdaS504S0200000_31.l0);
            if (customWebSettingsCreateCustomSettings != null && (customWebSettings = ((WebEngineGlobalConfig) aLambdaS504S0200000_31.l1).LJI) != null) {
                customWebSettings.merge(customWebSettingsCreateCustomSettings, false);
            }
        }
        IWebJsBridgeConfig iWebJsBridgeConfigProvideWebJsBridgeConfig = iWebGlobalConfigService.provideWebJsBridgeConfig((ContextProviderFactory) aLambdaS504S0200000_31.l0);
        if (iWebJsBridgeConfigProvideWebJsBridgeConfig != null) {
            WebEngineGlobalConfig webEngineGlobalConfig2 = (WebEngineGlobalConfig) aLambdaS504S0200000_31.l1;
            Boolean boolJsBridgeDebug = iWebJsBridgeConfigProvideWebJsBridgeConfig.jsBridgeDebug();
            if (boolJsBridgeDebug != null) {
                webEngineGlobalConfig2.LJII = Boolean.valueOf(boolJsBridgeDebug.booleanValue());
            }
            String strJsObjectName = iWebJsBridgeConfigProvideWebJsBridgeConfig.jsObjectName();
            if (strJsObjectName != null) {
                webEngineGlobalConfig2.LJIIIIZZ = strJsObjectName;
            }
            String strBridgeScheme = iWebJsBridgeConfigProvideWebJsBridgeConfig.bridgeScheme();
            if (strBridgeScheme != null) {
                webEngineGlobalConfig2.LJIIIZ = strBridgeScheme;
            }
            List<String> safeHost = iWebJsBridgeConfigProvideWebJsBridgeConfig.getSafeHost();
            if (safeHost != null) {
                ((ArrayList) webEngineGlobalConfig2.LJIIJ).addAll(safeHost);
            }
            List<String> ignoreGeckoSafeHost = iWebJsBridgeConfigProvideWebJsBridgeConfig.getIgnoreGeckoSafeHost();
            if (ignoreGeckoSafeHost != null) {
                ((ArrayList) webEngineGlobalConfig2.LJIIJJI).addAll(ignoreGeckoSafeHost);
            }
            List<String> publicFunc = iWebJsBridgeConfigProvideWebJsBridgeConfig.getPublicFunc();
            if (publicFunc != null) {
                ((ArrayList) webEngineGlobalConfig2.LJIIL).addAll(publicFunc);
            }
            List<String> protectedFunc = iWebJsBridgeConfigProvideWebJsBridgeConfig.getProtectedFunc();
            if (protectedFunc != null) {
                ((ArrayList) webEngineGlobalConfig2.LJIILIIL).addAll(protectedFunc);
            }
            if (iWebJsBridgeConfigProvideWebJsBridgeConfig.openJsbPermissionValidator() != null) {
                webEngineGlobalConfig2.getClass();
            }
            IBridgePermissionConfigurator.PermissionCheckingListener permissionCheckingListener = iWebJsBridgeConfigProvideWebJsBridgeConfig.permissionCheckingListener();
            if (permissionCheckingListener != null) {
                webEngineGlobalConfig2.LJIILJJIL = permissionCheckingListener;
            }
            Map<Authenticator, AuthPriority> mapAddCustomAuthenticator = iWebJsBridgeConfigProvideWebJsBridgeConfig.addCustomAuthenticator();
            if (mapAddCustomAuthenticator != null) {
                webEngineGlobalConfig2.LJIILL.putAll(mapAddCustomAuthenticator);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS504S0200000_31 r7, java.lang.Object r8) {
        /*
            com.bytedance.forest.model.Response r8 = (com.bytedance.forest.model.Response) r8
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.isSucceed()
            java.lang.String r6 = " load error, "
            r5 = 0
            if (r0 == 0) goto L5c
            java.lang.Object r4 = r7.l0
            com.lynx.tasm.resourceprovider.LynxResourceCallback r4 = (com.lynx.tasm.resourceprovider.LynxResourceCallback) r4
            java.lang.Object r3 = r7.l1
            com.lynx.tasm.resourceprovider.LynxResourceRequest$LynxResourceType r3 = (com.lynx.tasm.resourceprovider.LynxResourceRequest.LynxResourceType) r3
            byte[] r1 = r8.provideBytes()     // Catch: java.lang.Throwable -> L8e
            if (r1 == 0) goto L24
            int r0 = r1.length     // Catch: java.lang.Throwable -> L8e
            if (r0 <= 0) goto L24
            if (r4 == 0) goto L4d
            goto L4f
        L24:
            if (r4 == 0) goto L4d
            java.lang.Error r2 = new java.lang.Error     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8e
            if (r3 == 0) goto L4b
            java.lang.String r0 = r3.name()     // Catch: java.lang.Throwable -> L8e
        L32:
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = " load error, bytes is empty"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8e
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L8e
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(r2)     // Catch: java.lang.Throwable -> L8e
            r4.onResponse(r0)     // Catch: java.lang.Throwable -> L8e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8e
            goto L58
        L4b:
            r0 = r5
            goto L32
        L4d:
            r0 = r5
            goto L58
        L4f:
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onSuccess(r1)     // Catch: java.lang.Throwable -> L8e
            r4.onResponse(r0)     // Catch: java.lang.Throwable -> L8e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8e
        L58:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8e
            goto La1
        L5c:
            java.lang.Object r3 = r7.l0
            com.lynx.tasm.resourceprovider.LynxResourceCallback r3 = (com.lynx.tasm.resourceprovider.LynxResourceCallback) r3
            if (r3 == 0) goto Ld8
            java.lang.Error r2 = new java.lang.Error
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Object r0 = r7.l1
            com.lynx.tasm.resourceprovider.LynxResourceRequest$LynxResourceType r0 = (com.lynx.tasm.resourceprovider.LynxResourceRequest.LynxResourceType) r0
            if (r0 == 0) goto L72
            java.lang.String r5 = r0.name()
        L72:
            r1.append(r5)
            r1.append(r6)
            com.bytedance.forest.model.ErrorInfo r0 = r8.getErrorInfo()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(r2)
            r3.onResponse(r0)
            goto Ld8
        L8e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.ly.res2.for2.ForestTemplateResourceProvider$fetchSSRData$2$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La1:
            java.lang.Object r4 = r7.l0
            com.lynx.tasm.resourceprovider.LynxResourceCallback r4 = (com.lynx.tasm.resourceprovider.LynxResourceCallback) r4
            java.lang.Object r3 = r7.l1
            com.lynx.tasm.resourceprovider.LynxResourceRequest$LynxResourceType r3 = (com.lynx.tasm.resourceprovider.LynxResourceRequest.LynxResourceType) r3
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Ld8
            if (r4 == 0) goto Ld8
            java.lang.Error r2 = new java.lang.Error
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r3 == 0) goto Lbd
            java.lang.String r5 = r3.name()
        Lbd:
            r1.append(r5)
            r1.append(r6)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(r2)
            r4.onResponse(r0)
        Ld8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS504S0200000_31.invoke$40(kotlin.jvm.internal.ALambdaS504S0200000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS504S0200000_31 aLambdaS504S0200000_31, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ReadableType type = ((ReadableMap) aLambdaS504S0200000_31.l1).getType(key);
        if (type != null) {
            switch (C1517020pTF.LIZ[type.ordinal()]) {
                case 1:
                    ((JsonObject) aLambdaS504S0200000_31.l0).add(key, JsonNull.INSTANCE);
                    break;
                case 2:
                    ((JsonObject) aLambdaS504S0200000_31.l0).addProperty(key, Boolean.valueOf(((ReadableMap) aLambdaS504S0200000_31.l1).getBoolean(key)));
                    break;
                case 3:
                    ((JsonObject) aLambdaS504S0200000_31.l0).addProperty(key, Integer.valueOf(((ReadableMap) aLambdaS504S0200000_31.l1).getInt(key)));
                    break;
                case 4:
                    ((JsonObject) aLambdaS504S0200000_31.l0).addProperty(key, Long.valueOf(((ReadableMap) aLambdaS504S0200000_31.l1).getLong(key)));
                    break;
                case 5:
                    ((JsonObject) aLambdaS504S0200000_31.l0).addProperty(key, Double.valueOf(((ReadableMap) aLambdaS504S0200000_31.l1).getDouble(key)));
                    break;
                case 6:
                    ((JsonObject) aLambdaS504S0200000_31.l0).addProperty(key, ((ReadableMap) aLambdaS504S0200000_31.l1).getString(key));
                    break;
                case 7:
                    JsonObject jsonObject = (JsonObject) aLambdaS504S0200000_31.l0;
                    ReadableMap map = ((ReadableMap) aLambdaS504S0200000_31.l1).getMap(key);
                    Intrinsics.checkNotNullExpressionValue(map, "getMap(key)");
                    jsonObject.add(key, WorkerUtils.LIZLLL(map));
                    break;
                case 8:
                    JsonObject jsonObject2 = (JsonObject) aLambdaS504S0200000_31.l0;
                    ReadableArray array = ((ReadableMap) aLambdaS504S0200000_31.l1).getArray(key);
                    Intrinsics.checkNotNullExpressionValue(array, "getArray(key)");
                    jsonObject2.add(key, WorkerUtils.LIZJ(array));
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1554520qRj c1554520qRj, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1554520qRj;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(WebEngineGlobalConfig webEngineGlobalConfig, ContextProviderFactory contextProviderFactory, int i) {
        super(1);
        this.$t = i;
        this.l1 = webEngineGlobalConfig;
        this.l0 = contextProviderFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(InterfaceC1574630qyA interfaceC1574630qyA, C1573920qx1 c1573920qx1, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1574630qyA;
        this.l0 = c1573920qx1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(C1554520qRj c1554520qRj, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1554520qRj;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(ReadableMap readableMap, JsonObject jsonObject, int i) {
        super(1);
        this.$t = i;
        this.l1 = readableMap;
        this.l0 = jsonObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS504S0200000_31(AbstractC1523690pe0 abstractC1523690pe0, AbstractC1523690pe0 abstractC1523690pe02, BaseAspectParams<?> baseAspectParams) {
        super(1);
        this.$t = baseAspectParams;
        this.l1 = abstractC1523690pe0;
        this.l0 = abstractC1523690pe02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(TTNetDepender tTNetDepender, HttpResponseCache httpResponseCache, int i) {
        super(1);
        this.$t = i;
        this.l1 = tTNetDepender;
        this.l0 = httpResponseCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS504S0200000_31(ResourceFetcherChain resourceFetcherChain, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l1 = resourceFetcherChain;
        this.l0 = function1;
    }
}
