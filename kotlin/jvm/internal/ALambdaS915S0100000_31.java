package kotlin.jvm.internal;

import X.AbstractC1432180nGP;
import X.AbstractC1498180oyr;
import X.AbstractC1500550p2g;
import X.AbstractC1535220pwb;
import X.C0O44;
import X.C0U1Y;
import X.C0W8E;
import X.C146D;
import X.C1490590omc;
import X.C1490680oml;
import X.C1494310osc;
import X.C1498170oyq;
import X.C1500540p2f;
import X.C1501060p3V;
import X.C1507110pDG;
import X.C1509290pGm;
import X.C1510570pIq;
import X.C1510810pJE;
import X.C1516580pSX;
import X.C1516690pSi;
import X.C1517160pTT;
import X.C1521510paU;
import X.C1524050pea;
import X.C1524160pel;
import X.C1524390pf8;
import X.C1524430pfC;
import X.C1524950pg2;
import X.C1525000pg7;
import X.C1525300pgb;
import X.C1528450plg;
import X.C1529640pnb;
import X.C1531460pqX;
import X.C1531470pqY;
import X.C1534360pvD;
import X.C1535480px1;
import X.C1535540px7;
import X.C1535730pxQ;
import X.C1537140pzh;
import X.C1537330q00;
import X.C1537560q0N;
import X.C1537670q0Y;
import X.C1537710q0c;
import X.C1538770q2K;
import X.C1539460q3R;
import X.C1550160qKh;
import X.C1552100qNp;
import X.C1552780qOv;
import X.C1554490qRg;
import X.C1554520qRj;
import X.C1556340qUf;
import X.C1556550qV0;
import X.C1557280qWB;
import X.C1558850qYi;
import X.C1560960qc7;
import X.C1560990qcA;
import X.C1561050qcG;
import X.C1561060qcH;
import X.C1561240qcZ;
import X.C1564380qhd;
import X.C1564560qhv;
import X.C1565020qif;
import X.C1565550qjW;
import X.C1566200qkZ;
import X.C1567480qmd;
import X.C1569840qqR;
import X.C1571470qt4;
import X.C1673740tY1;
import X.C1906430zbK;
import X.C1906790zbu;
import X.C1908960zfP;
import X.C1909870zgs;
import X.C190B;
import X.C1916040zqp;
import X.C19568511aS;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C2060607vV;
import X.C2060807vX;
import X.C207611165u;
import X.C21426618mT;
import X.C21647319gy;
import X.C362301Mc;
import X.C607202Ih;
import X.C857530Xdk;
import X.C959550ay6;
import X.C959560ay7;
import X.C959750ayQ;
import X.InterfaceC1480810oWq;
import X.InterfaceC1492370opU;
import X.InterfaceC1492720oq3;
import X.InterfaceC1498160oyp;
import X.InterfaceC1500510p2c;
import X.InterfaceC1501050p3U;
import X.InterfaceC1501090p3Y;
import X.InterfaceC1501840p4l;
import X.InterfaceC1508420pFN;
import X.InterfaceC1512310pLe;
import X.InterfaceC1524250peu;
import X.InterfaceC1537310pzy;
import X.InterfaceC1548070qHK;
import X.InterfaceC1561020qcD;
import X.InterfaceC1561080qcJ;
import X.InterfaceC1564370qhc;
import X.InterfaceC537170KvI;
import X.RunnableC1565060qij;
import Y.ACallableS125S0200000_31;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ad.preload.gecko.GeckoDelegate;
import com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession;
import com.bytedance.android.ad.rifle.perf.RifleAdPerfMonitor;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sheo.resource.ResourceLoadCallback;
import com.bytedance.android.ad.sheo.resource.ResourceResult;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.business.container.AnnieXLiveCard;
import com.bytedance.android.annie.business.container.AnnieXLiveDialog;
import com.bytedance.android.annie.business.container.AnnieXLiveFragment;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.xbridge.mix.StateMethodFinder;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.ec.core.bullet.views.BulletUIContainerDialogFragment;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.BaseLatchProcess;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.internal.util.LatchException;
import com.bytedance.android.livesdk.gecko.GeckoUtils;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.TC21GeckoClient;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch.AnnieXLatchServiceImpl;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.LoaderProxy;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.OneTimeRunnable;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util.TimeoutManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.view.CJBankTitleBar;
import com.bytedance.caijing.sdk.infra.base.impl.container.event.CJContainerEventCenter;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.view.TTPayTitleBar;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Status;
import com.bytedance.forest.pollyfill.CDNFetchDepender$fetchResourceFile$result$1;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.pollyfill.TTNetDepender;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_lynx.anniex.LokiAnnieXLynxView;
import com.bytedance.ies.android.loki_sheo.SheoComponentView;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.argus.plugin.PluginManager;
import com.bytedance.ies.argus.strategy.provider.client.WebMainFrameScriptInjectStrategyProvider;
import com.bytedance.ies.argus.util.ArgusGsonUtils;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.event.MiddlewareEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadUriListener;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletPadAdapterInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.security.web.safe.FlexibleSecStrategy;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.presenter.AdHybridInteractionPresenter;
import com.bytedance.ies.ugc.aweme.commercialize.splash.landpage.BulletSplashLandPage;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.TemplateBundleBuildOptions;
import com.bytedance.ies.ugc.aweme.cube.api.model.FileLoadOptions;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.PermissionState;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.plugin.LynxTemplateDecodePlugin;
import com.bytedance.locallife.host.perf.optimization.WholeProcessOptimizationPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.delivery.PoiDeliverGoodsDetailPreloadPlugin;
import com.bytedance.locallife.host.poi.plugin.poi.pdp.PoiPerfGoodsDetailPreloadPlugin;
import com.bytedance.locallife.live.lynx.syncjsb.PostMsgMethod;
import com.bytedance.locallife.live.lynx.syncjsb.RegisterMsgCenterMethod;
import com.bytedance.locallife.live.lynx.syncjsb.UnRegisterMsgCenterMethod;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.salamander.anniex.AccessLayerStringField;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.timon.calendar.PermissionRequestHandler;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceResponse;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.ab.LightFeedbackRenderAb;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.SearchXScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.XScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.MixCardPresenter;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl;
import com.ss.android.ugc.aweme.ad.model.AdLandingPageConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.BridgeMethodFactory;
import com.ss.android.ugc.aweme.commercialize.depend.LokiDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AdPlayableTurnaroundComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.telvideo.AdEffect3dVideoTurnaroundComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdLynxService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.SingleWebView;
import com.ss.android.ugc.aweme.dito.plugin.DitoParamsPlugin;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LifeLynxOptExperiment;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.im.business.chat.feature.aistream.SSERequestManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.landpage.LandPageDialogFragment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.loki.LokiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.PoiRouterExtra;
import com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper;
import com.ss.android.ugc.aweme.poi.experiment.PoiDynamicComponentLynxOptExperiment;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSimpleInfo;
import com.ss.android.ugc.aweme.poi.model.PoiSimpleInfoData;
import com.ss.android.ugc.aweme.poi.share.bulletservcie.LifeImShareInfoModel;
import com.ss.android.ugc.aweme.poi.ugc.UgcRateListMobPlugin;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.utils.PoiBundleUtil;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.recall.BaseRecallPersonalRecommendDialog;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailRouterInterceptor;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class ALambdaS915S0100000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(C0U1Y c0u1y, C0U1Y<Boolean> c0u1y2) {
        super(1);
        this.$t = c0u1y2;
        this.l0 = c0u1y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(InterfaceC1501840p4l interfaceC1501840p4l, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1501840p4l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1507110pDG c1507110pDG, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1507110pDG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(InterfaceC1508420pFN interfaceC1508420pFN, InterfaceC1508420pFN<Throwable> interfaceC1508420pFN2) {
        super(1);
        this.$t = interfaceC1508420pFN2;
        this.l0 = interfaceC1508420pFN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1516690pSi c1516690pSi, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1516690pSi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1517160pTT c1517160pTT, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1517160pTT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1525300pgb c1525300pgb, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1525300pgb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1534360pvD c1534360pvD, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1534360pvD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1537560q0N c1537560q0N, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1537560q0N;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1537710q0c c1537710q0c, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1537710q0c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1552100qNp c1552100qNp, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1552100qNp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1552780qOv c1552780qOv, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1552780qOv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C1554520qRj c1554520qRj, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1554520qRj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C146D c146d, int i) {
        super(1);
        this.$t = i;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(ValueCallback valueCallback, ValueCallback<Uri[]> valueCallback2) {
        super(1);
        this.$t = valueCallback2;
        this.l0 = valueCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(GeckoDelegate geckoDelegate, int i) {
        super(1);
        this.$t = i;
        this.l0 = geckoDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(GenericAdPreloadSession genericAdPreloadSession, int i) {
        super(1);
        this.$t = i;
        this.l0 = genericAdPreloadSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(RifleAdPerfMonitor rifleAdPerfMonitor, int i) {
        super(1);
        this.$t = i;
        this.l0 = rifleAdPerfMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(ResourceLoadCallback resourceLoadCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = resourceLoadCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AnnieXLiveCard annieXLiveCard, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXLiveCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AnnieXLiveDialog annieXLiveDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXLiveDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AnnieXLiveHybridComponent annieXLiveHybridComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXLiveHybridComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BaseHybridComponent baseHybridComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseHybridComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AnnieXContainer annieXContainer, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BulletUIContainerDialogFragment bulletUIContainerDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = bulletUIContainerDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BaseLatchProcess baseLatchProcess, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseLatchProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LatchPerfMetricCollector latchPerfMetricCollector, int i) {
        super(1);
        this.$t = i;
        this.l0 = latchPerfMetricCollector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(TC21GeckoClient.GeckoArgs geckoArgs, int i) {
        super(1);
        this.$t = i;
        this.l0 = geckoArgs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(OfflineResourceClient.LiveResourceCallback liveResourceCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveResourceCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AnnieXLatchServiceImpl annieXLatchServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXLatchServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LoaderProxy loaderProxy, int i) {
        super(1);
        this.$t = i;
        this.l0 = loaderProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(CJBankTitleBar cJBankTitleBar, int i) {
        super(1);
        this.$t = i;
        this.l0 = cJBankTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(TTPayTitleBar tTPayTitleBar, int i) {
        super(1);
        this.$t = i;
        this.l0 = tTPayTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(CDNFetcher cDNFetcher, int i) {
        super(1);
        this.$t = i;
        this.l0 = cDNFetcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(RequestParams requestParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = requestParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(TTNetDepender tTNetDepender, int i) {
        super(1);
        this.$t = i;
        this.l0 = tTNetDepender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LocalPackageModel localPackageModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = localPackageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LokiAnnieXLynxView lokiAnnieXLynxView, int i) {
        super(1);
        this.$t = i;
        this.l0 = lokiAnnieXLynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(SheoComponentView sheoComponentView, int i) {
        super(1);
        this.$t = i;
        this.l0 = sheoComponentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BaseBridgeMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(PluginManager pluginManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = pluginManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(WebMainFrameScriptInjectStrategyProvider webMainFrameScriptInjectStrategyProvider, int i) {
        super(1);
        this.$t = i;
        this.l0 = webMainFrameScriptInjectStrategyProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(MiddlewareEvent middlewareEvent, int i) {
        super(1);
        this.$t = i;
        this.l0 = middlewareEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(DefaultBulletMonitorCallback defaultBulletMonitorCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = defaultBulletMonitorCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AbsPopupFragment absPopupFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = absPopupFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(FlexibleSecStrategy flexibleSecStrategy, int i) {
        super(1);
        this.$t = i;
        this.l0 = flexibleSecStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AdHybridInteractionPresenter adHybridInteractionPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = adHybridInteractionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BulletSplashLandPage bulletSplashLandPage, int i) {
        super(1);
        this.$t = i;
        this.l0 = bulletSplashLandPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AbsDitoLifeCyclePlugin absDitoLifeCyclePlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = absDitoLifeCyclePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(CompletionBlock completionBlock, CompletionBlock<InterfaceC1492720oq3> completionBlock2) {
        super(1);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LynxTemplateDecodePlugin lynxTemplateDecodePlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = lynxTemplateDecodePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(WholeProcessOptimizationPlugin wholeProcessOptimizationPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = wholeProcessOptimizationPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(PoiDeliverGoodsDetailPreloadPlugin poiDeliverGoodsDetailPreloadPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiDeliverGoodsDetailPreloadPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(PoiPerfGoodsDetailPreloadPlugin poiPerfGoodsDetailPreloadPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiPerfGoodsDetailPreloadPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(PostMsgMethod postMsgMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = postMsgMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(RegisterMsgCenterMethod registerMsgCenterMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = registerMsgCenterMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(UnRegisterMsgCenterMethod unRegisterMsgCenterMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = unRegisterMsgCenterMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(GoodsDetailBizContainerFragment goodsDetailBizContainerFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = goodsDetailBizContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LoadFrom loadFrom, int i) {
        super(1);
        this.$t = i;
        this.l0 = loadFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock completionBlock, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<InterfaceC1498160oyp> completionBlock2) {
        super(1);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LynxView lynxView, int i) {
        super(1);
        this.$t = i;
        this.l0 = lynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(TemplateBundle templateBundle, int i) {
        super(1);
        this.$t = i;
        this.l0 = templateBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(ImageInterceptor.CompletionHandler completionHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = completionHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(DynamicComponentFetcher.LoadedHandler loadedHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = loadedHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AbsTemplateProvider.Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(LynxResourceCallback lynxResourceCallback, LynxResourceCallback<byte[]> lynxResourceCallback2) {
        super(1);
        this.$t = lynxResourceCallback2;
        this.l0 = lynxResourceCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(SearchXScreenLandPageDialogFragment searchXScreenLandPageDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchXScreenLandPageDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(XScreenLandPageDialogFragment xScreenLandPageDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = xScreenLandPageDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(MixCardPresenter mixCardPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = mixCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AdPlayableTurnaroundComponent adPlayableTurnaroundComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = adPlayableTurnaroundComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AsyncLokiComponent asyncLokiComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = asyncLokiComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BaseMixCardMigratorController baseMixCardMigratorController, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseMixCardMigratorController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AdEffect3dVideoTurnaroundComponent adEffect3dVideoTurnaroundComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = adEffect3dVideoTurnaroundComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AdRouterTask adRouterTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = adRouterTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(SingleWebView singleWebView, int i) {
        super(1);
        this.$t = i;
        this.l0 = singleWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(DitoParamsPlugin ditoParamsPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = ditoParamsPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin lynxTemplateDecodePlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = lynxTemplateDecodePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LandPageDialogFragment landPageDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = landPageDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(GoodsShelvesContentFragment goodsShelvesContentFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = goodsShelvesContentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(GoodsShelvesDialogFragment goodsShelvesDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = goodsShelvesDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(com.ss.android.ugc.aweme.live.lynx.syncjsb.PostMsgMethod postMsgMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = postMsgMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(com.ss.android.ugc.aweme.live.lynx.syncjsb.RegisterMsgCenterMethod registerMsgCenterMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = registerMsgCenterMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(com.ss.android.ugc.aweme.live.lynx.syncjsb.UnRegisterMsgCenterMethod unRegisterMsgCenterMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = unRegisterMsgCenterMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(LokiServiceImpl lokiServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = lokiServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(com.ss.android.ugc.aweme.poi.common.optimization.plugin.WholeProcessOptimizationPlugin wholeProcessOptimizationPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = wholeProcessOptimizationPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(PoiBundle poiBundle, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(UgcRateListMobPlugin ugcRateListMobPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = ugcRateListMobPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(PoiDetailBizContainerPlugin poiDetailBizContainerPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiDetailBizContainerPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BaseRecallPersonalRecommendDialog baseRecallPersonalRecommendDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseRecallPersonalRecommendDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment goodsDetailBizContainerFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = goodsDetailBizContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(Map map, Map<String, Object> map2) {
        super(1);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(CountDownLatch countDownLatch, int i) {
        super(1);
        this.$t = i;
        this.l0 = countDownLatch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(Function5 function5, Function5<? super Boolean, ? super String, ? super String, ? super String, ? super String, Unit> function52) {
        super(1);
        this.$t = function52;
        this.l0 = function5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(ALambdaS11S1500000_31 aLambdaS11S1500000_31, int i) {
        super(1);
        this.$t = i;
        this.l0 = aLambdaS11S1500000_31;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(ALambdaS150S0400000_31 aLambdaS150S0400000_31, int i) {
        super(1);
        this.$t = i;
        this.l0 = aLambdaS150S0400000_31;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(Ref.ObjectRef objectRef, Ref.ObjectRef<LatchOptions.ScriptContentLoader.Source> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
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
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(BridgeMethodFactory bridgeMethodFactory, int i) {
        super(1);
        this.$t = i;
        this.l0 = bridgeMethodFactory;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        PoiDeliverGoodsDetailPreloadPlugin poiDeliverGoodsDetailPreloadPlugin = (PoiDeliverGoodsDetailPreloadPlugin) aLambdaS915S0100000_31.l0;
        poiDeliverGoodsDetailPreloadPlugin.e = true;
        poiDeliverGoodsDetailPreloadPlugin.LJJIIJZLJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        PoiPerfGoodsDetailPreloadPlugin poiPerfGoodsDetailPreloadPlugin = (PoiPerfGoodsDetailPreloadPlugin) aLambdaS915S0100000_31.l0;
        poiPerfGoodsDetailPreloadPlugin.e = true;
        poiPerfGoodsDetailPreloadPlugin.LJJIIJZLJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbstractC1432180nGP proxy = (AbstractC1432180nGP) obj;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        ((AnnieXLiveDialog) aLambdaS915S0100000_31.l0).mLoadingSubFragmentProxy = proxy;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbstractC1432180nGP proxy = (AbstractC1432180nGP) obj;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        ((AnnieXLiveFragment) aLambdaS915S0100000_31.l0).mLoadingSubFragmentProxy = proxy;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return ((BridgeMethodFactory) aLambdaS915S0100000_31.l0).LIZ(contextProviderFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((AdPlayableTurnaroundComponent) aLambdaS915S0100000_31.l0).LJJLL(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((AdEffect3dVideoTurnaroundComponent) aLambdaS915S0100000_31.l0).LJJLL(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbstractC1432180nGP proxy = (AbstractC1432180nGP) obj;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        ((C1537560q0N) aLambdaS915S0100000_31.l0).a = proxy;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        IRifleContainerViewHandler it = (IRifleContainerViewHandler) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1552780qOv) aLambdaS915S0100000_31.l0).LJIILL = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS915S0100000_31.l0;
        goodsDetailBizContainerFragment.hX(goodsDetailBizContainerFragment.v2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((CountDownLatch) aLambdaS915S0100000_31.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((SheoComponentView) aLambdaS915S0100000_31.l0).attachRealRenderingView((View) obj, "添加UGenView");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((ImageInterceptor.CompletionHandler) aLambdaS915S0100000_31.l0).imageLoadCompletion(obj, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((AdHybridInteractionPresenter) aLambdaS915S0100000_31.l0).l = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((BulletSplashLandPage) aLambdaS915S0100000_31.l0).b = ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(GlobalSchemaConfig globalSchemaConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = globalSchemaConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        if (((Throwable) obj) == null) {
            ((GenericAdPreloadSession) aLambdaS915S0100000_31.l0).e.offer(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1906430zbK it = (C1906430zbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aLambdaS915S0100000_31.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1906430zbK it = (C1906430zbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aLambdaS915S0100000_31.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1906430zbK it = (C1906430zbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoLifeCyclePlugin) aLambdaS915S0100000_31.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0).LJIJI(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0).LJIJI(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        LynxKitView updateData = (LynxKitView) obj;
        Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
        updateData.updateData((Map) aLambdaS915S0100000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1916040zqp it = (C1916040zqp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        final WholeProcessOptimizationPlugin wholeProcessOptimizationPlugin = (WholeProcessOptimizationPlugin) aLambdaS915S0100000_31.l0;
        iOExecutor.execute(new Runnable() { // from class: X.0p8S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj2;
                ConcurrentHashMap<String, Object> concurrentHashMap;
                C1909880zgt value = wholeProcessOptimizationPlugin.LJ().LJJIII().getValue();
                if (value != null && (concurrentHashMap = value.LJIIJJI) != null) {
                    obj2 = concurrentHashMap.get("dito_biz_code");
                } else {
                    obj2 = null;
                }
                WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper = WholeProcessOptimizationWrapper.LIZ;
                WholeProcessOptimizationWrapper.LJII("open_dito_gdp", String.valueOf(obj2), wholeProcessOptimizationPlugin.d);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        String str = ((PostMsgMethod) aLambdaS915S0100000_31.l0).LIZJ;
        if (str == null) {
            str = "";
        }
        toJsonObject.put("containerID", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        String str = ((RegisterMsgCenterMethod) aLambdaS915S0100000_31.l0).LIZJ;
        if (str == null) {
            str = "";
        }
        toJsonObject.put("containerID", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        String str = ((UnRegisterMsgCenterMethod) aLambdaS915S0100000_31.l0).LIZJ;
        if (str == null) {
            str = "";
        }
        toJsonObject.put("containerID", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (GoodsDetailBizContainerFragment) aLambdaS915S0100000_31.l0;
        goodsDetailBizContainerFragment.getClass();
        C207611165u.LIZ(new C1490590omc(goodsDetailBizContainerFragment.getTraceSessionId(), it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC1508420pFN) aLambdaS915S0100000_31.l0).accept(new PiaMethod.Error(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbsFragment absFragment = (AbsFragment) obj;
        Intrinsics.checkNotNullParameter(absFragment, "absFragment");
        ((SearchXScreenLandPageDialogFragment) aLambdaS915S0100000_31.l0).replaceRifleFragment(absFragment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbsFragment absFragment = (AbsFragment) obj;
        Intrinsics.checkNotNullParameter(absFragment, "absFragment");
        ((XScreenLandPageDialogFragment) aLambdaS915S0100000_31.l0).replaceRifleFragment(absFragment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("refer", name);
        ((MixCardPresenter) aLambdaS915S0100000_31.l0).a0("lynx_card_miss_data", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((GlobalSchemaConfig) aLambdaS915S0100000_31.l0).addInterceptor(new BulletPadAdapterInterceptor(Double.valueOf(((Number) obj).doubleValue())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC537170KvI) aLambdaS915S0100000_31.l0).onSuccess(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC537170KvI) aLambdaS915S0100000_31.l0).onSuccess(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((GlobalSchemaConfig) aLambdaS915S0100000_31.l0).addInterceptor(new BulletPadAdapterInterceptor(Double.valueOf(((Number) obj).doubleValue())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri uri;
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (uriArr != null && uriArr.length != 0) {
            uri = uriArr[0];
        } else {
            uri = null;
        }
        valueCallback.onReceiveValue(uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri uri;
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (uriArr != null && uriArr.length != 0) {
            uri = uriArr[0];
        } else {
            uri = null;
        }
        valueCallback.onReceiveValue(uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri uri;
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (uriArr != null && uriArr.length != 0) {
            uri = uriArr[0];
        } else {
            uri = null;
        }
        valueCallback.onReceiveValue(uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AdFeedUIControlVM adFeedUIControlVM = ((AsyncLokiComponent) aLambdaS915S0100000_31.l0).c;
        if (adFeedUIControlVM != null) {
            return adFeedUIControlVM.l;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1673740tY1 c1673740tY1 = ((AsyncLokiComponent) aLambdaS915S0100000_31.l0).b;
        if (c1673740tY1 != null) {
            return c1673740tY1.o;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1673740tY1 c1673740tY1 = ((AsyncLokiComponent) aLambdaS915S0100000_31.l0).b;
        if (c1673740tY1 != null) {
            return c1673740tY1.f3616m;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1673740tY1 c1673740tY1 = ((AsyncLokiComponent) aLambdaS915S0100000_31.l0).b;
        if (c1673740tY1 != null) {
            return c1673740tY1.p;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1673740tY1 c1673740tY1 = ((AsyncLokiComponent) aLambdaS915S0100000_31.l0).b;
        if (c1673740tY1 != null) {
            return c1673740tY1.p;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1673740tY1 c1673740tY1 = ((AsyncLokiComponent) aLambdaS915S0100000_31.l0).b;
        if (c1673740tY1 != null) {
            return c1673740tY1.q;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C959550ay6 it = (C959550ay6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aLambdaS915S0100000_31.l0).setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C959550ay6 it = (C959550ay6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aLambdaS915S0100000_31.l0).setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(CommonAdDataBaseUtils.LJLIL(((C146D) aLambdaS915S0100000_31.l0).getAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) throws JSONException {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AnnieXLiveHybridComponent) aLambdaS915S0100000_31.l0).sendJsEvent("stateObserverChange", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return Boolean.valueOf(C1554490qRg.LIZ(awemeRawAdLIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdLandPageService.Companion.getClass();
        return Boolean.valueOf(C1550160qKh.LIZ().shouldLoadAnchorLightWebPageComponent((C146D) aLambdaS915S0100000_31.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!C1564560qhv.LJIJI(((C146D) aLambdaS915S0100000_31.l0).getAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) throws JSONException {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AnnieXLiveHybridComponent) aLambdaS915S0100000_31.l0).sendJsEvent("stateObserverChange", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C1564560qhv.LJIJI(((C146D) aLambdaS915S0100000_31.l0).getAweme()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String strOptString;
        C1556340qUf fill = (C1556340qUf) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        JSONObject jSONObject = ((C1552100qNp) aLambdaS915S0100000_31.l0).LIZIZ;
        if (jSONObject == null || (strOptString = jSONObject.optString("init")) == null) {
            strOptString = "";
        }
        fill.LIZ = strOptString;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AdLandingPageConfig adLandingPageConfig = (AdLandingPageConfig) obj;
        Intrinsics.checkNotNullParameter(adLandingPageConfig, "adLandingPageConfig");
        ((SingleWebView) aLambdaS915S0100000_31.l0).pauseList = adLandingPageConfig.getPauseList();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS915S0100000_31.l0;
        if (iReturn != null) {
            iReturn.onSuccess(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS915S0100000_31.l0;
        if (iReturn != null) {
            iReturn.onSuccess(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CompletionBlock) aLambdaS915S0100000_31.l0).onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1492720oq3.class), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0).LJIILL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0).LJIILL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0U1Y) aLambdaS915S0100000_31.l0).LIZIZ(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0U1Y) aLambdaS915S0100000_31.l0).LIZIZ(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String channel;
        CheckRequestBodyModel.TargetChannel it = (CheckRequestBodyModel.TargetChannel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.channelName;
        LocalPackageModel localPackageModel = (LocalPackageModel) aLambdaS915S0100000_31.l0;
        if (localPackageModel != null) {
            channel = localPackageModel.getChannel();
        } else {
            channel = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(str, channel));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbsFragment absFragment = (AbsFragment) obj;
        Intrinsics.checkNotNullParameter(absFragment, "absFragment");
        ((LandPageDialogFragment) aLambdaS915S0100000_31.l0).replaceRifleFragment(absFragment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1510570pIq c1510570pIq;
        HashMap<String, Object> map = (HashMap) obj;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((GoodsShelvesContentFragment) aLambdaS915S0100000_31.l0).c);
        if (liveLocalLifeViewModelLIZ != null && (c1510570pIq = (C1510570pIq) liveLocalLifeViewModelLIZ.f11073t.getValue()) != null) {
            c1510570pIq.LIZ("openLiveLifePopup", map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        String str = ((com.ss.android.ugc.aweme.live.lynx.syncjsb.PostMsgMethod) aLambdaS915S0100000_31.l0).LIZJ;
        if (str == null) {
            str = "";
        }
        toJsonObject.put("containerID", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        String str = ((com.ss.android.ugc.aweme.live.lynx.syncjsb.RegisterMsgCenterMethod) aLambdaS915S0100000_31.l0).LIZJ;
        if (str == null) {
            str = "";
        }
        toJsonObject.put("containerID", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map toJsonObject = (Map) obj;
        Intrinsics.checkNotNullParameter(toJsonObject, "$this$toJsonObject");
        String str = ((com.ss.android.ugc.aweme.live.lynx.syncjsb.UnRegisterMsgCenterMethod) aLambdaS915S0100000_31.l0).LIZJ;
        if (str == null) {
            str = "";
        }
        toJsonObject.put("containerID", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS915S0100000_31.l0;
        objectRef.element = GoodsDetailRouterInterceptor.Companion.LIZ((String) objectRef.element, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        LifeImShareInfoModel.LifeShareInfoStruct lifeShareInfoStruct = (LifeImShareInfoModel.LifeShareInfoStruct) obj;
        Function1 function1 = (Function1) aLambdaS915S0100000_31.l0;
        if (function1 != null) {
            String strLJJLIIIJLJLI = lifeShareInfoStruct.LJJLIIIJLJLI();
            if (strLJJLIIIJLJLI == null) {
                strLJJLIIIJLJLI = "";
            }
            function1.invoke(strLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1906790zbu it = (C1906790zbu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        final com.ss.android.ugc.aweme.poi.common.optimization.plugin.WholeProcessOptimizationPlugin wholeProcessOptimizationPlugin = (com.ss.android.ugc.aweme.poi.common.optimization.plugin.WholeProcessOptimizationPlugin) aLambdaS915S0100000_31.l0;
        iOExecutor.execute(new Runnable() { // from class: X.0p8R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj2;
                ConcurrentHashMap<String, Object> concurrentHashMap;
                C1909870zgs value = wholeProcessOptimizationPlugin.LIZ().LJJIII().getValue();
                if (value != null && (concurrentHashMap = value.LJIIJJI) != null) {
                    obj2 = concurrentHashMap.get("dito_biz_code");
                } else {
                    obj2 = null;
                }
                WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper = WholeProcessOptimizationWrapper.LIZ;
                WholeProcessOptimizationWrapper.LJII("open_dito_gdp", String.valueOf(obj2), wholeProcessOptimizationPlugin.d);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1908960zfP it = (C1908960zfP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            ((PoiDetailBizContainerPlugin) aLambdaS915S0100000_31.l0).LJIILLIIL(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1908960zfP it = (C1908960zfP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            ((PoiDetailBizContainerPlugin) aLambdaS915S0100000_31.l0).getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            BaseRecallPersonalRecommendDialog baseRecallPersonalRecommendDialog = (BaseRecallPersonalRecommendDialog) aLambdaS915S0100000_31.l0;
            DmtToast.makeNeutralToast(currentActivity, "操作成功").show();
            baseRecallPersonalRecommendDialog.tryRefresh(currentActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onTemplateBundleReady((TemplateBundle) aLambdaS915S0100000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri uri;
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (uriArr != null && uriArr.length != 0) {
            uri = uriArr[0];
        } else {
            uri = null;
        }
        valueCallback.onReceiveValue(uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onTimingSetup((Map) aLambdaS915S0100000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        final String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS915S0100000_31.l0;
        goodsDetailBizContainerFragment.getClass();
        final String traceSessionId = goodsDetailBizContainerFragment.getTraceSessionId();
        EventBusWrapper.post(new Object(traceSessionId, it) { // from class: X.0omb
            public final String LIZ;
            public final String LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (obj2 instanceof C1490580omb) {
                    return CheckNpe.checkEqual(((C1490580omb) obj2).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("EffectiveEvent:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                Intrinsics.checkNotNullParameter(it, "type");
                this.LIZ = traceSessionId;
                this.LIZIZ = it;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        int iOptInt = ((JSONObject) obj).optInt("state");
        ((com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS915S0100000_31.l0).v2 = Integer.valueOf(iOptInt);
        ((com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS915S0100000_31.l0).hX(Integer.valueOf(iOptInt));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() == 1) {
            com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment) aLambdaS915S0100000_31.l0;
            goodsDetailBizContainerFragment.hX(goodsDetailBizContainerFragment.v2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri uri;
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (uriArr != null && uriArr.length != 0) {
            uri = uriArr[0];
        } else {
            uri = null;
        }
        valueCallback.onReceiveValue(uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Uri uri;
        Uri[] uriArr = (Uri[]) obj;
        ValueCallback valueCallback = (ValueCallback) aLambdaS915S0100000_31.l0;
        if (uriArr != null && uriArr.length != 0) {
            uri = uriArr[0];
        } else {
            uri = null;
        }
        valueCallback.onReceiveValue(uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) throws JSONException {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseHybridComponent) aLambdaS915S0100000_31.l0).sendJsEvent("stateObserverChange", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) throws JSONException {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseHybridComponent) aLambdaS915S0100000_31.l0).sendJsEvent("stateObserverChange", it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.android.latch.LatchOptions$ScriptContentLoader$Source] */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        RequestConfig loadScriptByForest = (RequestConfig) obj;
        Intrinsics.checkNotNullParameter(loadScriptByForest, "$this$loadScriptByForest");
        ((Ref.ObjectRef) aLambdaS915S0100000_31.l0).element = LatchOptions.ScriptContentLoader.Source.CDN;
        loadScriptByForest.LIZIZ = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.android.latch.LatchOptions$ScriptContentLoader$Source] */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        RequestConfig loadScriptByForest = (RequestConfig) obj;
        Intrinsics.checkNotNullParameter(loadScriptByForest, "$this$loadScriptByForest");
        ((Ref.ObjectRef) aLambdaS915S0100000_31.l0).element = LatchOptions.ScriptContentLoader.Source.CDN;
        loadScriptByForest.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1534360pvD c1534360pvD = (C1534360pvD) aLambdaS915S0100000_31.l0;
        Function1<C1531470pqY, Unit> function1 = c1534360pvD.LIZ;
        c1534360pvD.getClass();
        function1.invoke(new C1531460pqX(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        RequestParams _params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(_params, "_params");
        _params.setOnlyLocal(((RequestParams) aLambdaS915S0100000_31.l0).LJIIIZ());
        _params.LJIILLIIL = ((RequestParams) aLambdaS915S0100000_31.l0).LJIILLIIL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        LatchException it = (LatchException) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseLatchProcess) aLambdaS915S0100000_31.l0).LJII(new C1537140pzh(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1516690pSi) aLambdaS915S0100000_31.l0).finishWithResult(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ILiveGeckoClient.DownloadEntry it = (ILiveGeckoClient.DownloadEntry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return GeckoUtils.INSTANCE.findSourceFile(it, ((TC21GeckoClient.GeckoArgs) aLambdaS915S0100000_31.l0).getSourceFile());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineResourceClient.LiveResourceCallback) aLambdaS915S0100000_31.l0).onSuccess(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineResourceClient.LiveResourceCallback) aLambdaS915S0100000_31.l0).onError(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map cbMap = (Map) obj;
        Intrinsics.checkNotNullParameter(cbMap, "cbMap");
        Callback callback = (Callback) aLambdaS915S0100000_31.l0;
        if (callback != null) {
            callback.invoke(JavaOnlyMap.from(cbMap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map cbMap = (Map) obj;
        Intrinsics.checkNotNullParameter(cbMap, "cbMap");
        Callback callback = (Callback) aLambdaS915S0100000_31.l0;
        if (callback != null) {
            callback.invoke(JavaOnlyMap.from(cbMap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ImageView imageView;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && (imageView = ((CJBankTitleBar) aLambdaS915S0100000_31.l0).c) != null) {
            imageView.setImageBitmap(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((RequestOperation) ((ALambdaS11S1500000_31) aLambdaS915S0100000_31.l0).l3).LJ = Status.FINISHED;
        ((Function1) ((ALambdaS11S1500000_31) aLambdaS915S0100000_31.l0).l1).invoke((Response) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((CDNFetcher) aLambdaS915S0100000_31.l0).getContext$forest_release().LIZIZ(null, new String[]{"cdn_total_finish"});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        CDNFetchDepender$fetchResourceFile$result$1 cDNFetchDepender$fetchResourceFile$result$1 = (CDNFetchDepender$fetchResourceFile$result$1) aLambdaS915S0100000_31.l0;
        cDNFetchDepender$fetchResourceFile$result$1.LJIILIIL.LJ = "";
        cDNFetchDepender$fetchResourceFile$result$1.LJIIIIZZ.invoke(Boolean.valueOf(cDNFetchDepender$fetchResourceFile$result$1.LJIIIZ.isSucceed()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((TTNetDepender) aLambdaS915S0100000_31.l0).LIZ.LIZIZ(null, new String[]{(String) obj});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ResourceInfo _resourceInfo = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(_resourceInfo, "_resourceInfo");
        ((Function1) aLambdaS915S0100000_31.l0).invoke(_resourceInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        IGenericBridgeMethod it = (IGenericBridgeMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1517160pTT c1517160pTT = (C1517160pTT) aLambdaS915S0100000_31.l0;
        c1517160pTT.getClass();
        c1517160pTT.LIZLLL = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ImageInterceptor.CompletionHandler) aLambdaS915S0100000_31.l0).imageLoadCompletion(null, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DynamicComponentFetcher.LoadedHandler) aLambdaS915S0100000_31.l0).onComponentLoaded(null, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.call(new ACallableS125S0200000_31(it, (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0, 3), Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.call(new ACallableS125S0200000_31(it, (com.lynx.tasm.resourceprovider.LynxResourceCallback) aLambdaS915S0100000_31.l0, 4), Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.call(new ACallableS125S0200000_31(it, (LynxResourceCallback) aLambdaS915S0100000_31.l0, 6), Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.call(new ACallableS125S0200000_31(it, (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0, 7), Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbsPopupFragment.dispatchAnimProgress$default((AbsPopupFragment) aLambdaS915S0100000_31.l0, ((Number) obj).floatValue(), false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbsPopupFragment.dispatchAnimProgress$default((AbsPopupFragment) aLambdaS915S0100000_31.l0, ((Number) obj).floatValue(), false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbsPopupFragment.dispatchAnimProgress$default((AbsPopupFragment) aLambdaS915S0100000_31.l0, ((Number) obj).floatValue(), false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((AbsPopupFragment) aLambdaS915S0100000_31.l0).dispatchAnimProgress(((Number) obj).floatValue(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC1508420pFN) aLambdaS915S0100000_31.l0).accept(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1509290pGm cardStatus = (C1509290pGm) obj;
        Intrinsics.checkNotNullParameter(cardStatus, "cardStatus");
        ((AdHybridInteractionPresenter) aLambdaS915S0100000_31.l0).f7648m = cardStatus.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        LynxKitView updateData = (LynxKitView) obj;
        Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
        updateData.updateData((Map) aLambdaS915S0100000_31.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AwemeRawAd awemeRawAd, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeRawAd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        PoiBundle poiBundleLJIJJLI = ((PoiDeliverGoodsDetailPreloadPlugin) aLambdaS915S0100000_31.l0).LJIJJLI();
        if (poiBundleLJIJJLI != null && poiBundleLJIJJLI.sessionId != null) {
            PoiDeliverGoodsDetailPreloadPlugin poiDeliverGoodsDetailPreloadPlugin = (PoiDeliverGoodsDetailPreloadPlugin) aLambdaS915S0100000_31.l0;
            if (Intrinsics.areEqual(jSONObject.optString("has_delivery", "0"), ProfileManager.VERSION)) {
                poiDeliverGoodsDetailPreloadPlugin.i = true;
                poiDeliverGoodsDetailPreloadPlugin.LJJIIJZLJL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        PoiBundle poiBundleLJIJJLI = ((PoiPerfGoodsDetailPreloadPlugin) aLambdaS915S0100000_31.l0).LJIJJLI();
        if (poiBundleLJIJJLI != null && poiBundleLJIJJLI.sessionId != null) {
            PoiPerfGoodsDetailPreloadPlugin poiPerfGoodsDetailPreloadPlugin = (PoiPerfGoodsDetailPreloadPlugin) aLambdaS915S0100000_31.l0;
            if (Intrinsics.areEqual(jSONObject.optString("has_delivery", "0"), ProfileManager.VERSION)) {
                poiPerfGoodsDetailPreloadPlugin.i = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            ((BaseBridgeMethod.IReturn) aLambdaS915S0100000_31.l0).onFailed(0, "fail back to button");
        } else {
            ((BaseBridgeMethod.IReturn) aLambdaS915S0100000_31.l0).onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native_info_height", Integer.valueOf(iIntValue)))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1524050pea payload = (C1524050pea) obj;
        Intrinsics.checkNotNullParameter(payload, "payload");
        C1525300pgb c1525300pgb = (C1525300pgb) aLambdaS915S0100000_31.l0;
        String str = c1525300pgb.LIZ;
        if (str != null) {
            payload.LIZ.put("sec_link_scene", str);
        } else {
            payload.getClass();
        }
        payload.LIZIZ = c1525300pgb.LIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("refer", name);
        C1566200qkZ.LIZ((C1566200qkZ) ((BaseMixCardMigratorController) aLambdaS915S0100000_31.l0).A.getValue(), ((BaseMixCardMigratorController) aLambdaS915S0100000_31.l0).LJJLIIJ(), "lynx_card_miss_data", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return Boolean.valueOf(iAdLynxServiceLJIIJJI.LJIIJ(awemeRawAdLIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        List<AdLynxContainerModel> adLynxContainerModel;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        if (C1567480qmd.LIZIZ(adLynxContainerModel) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (CommonAdDataBaseUtils.LJJII(((C146D) aLambdaS915S0100000_31.l0).getAweme()) != null) {
            return Boolean.TRUE;
        }
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        boolean z = false;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getPreloadWeb() == 12) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return Boolean.valueOf(iAdLynxServiceLJIIJJI.LIZIZ(awemeRawAdLIZIZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS915S0100000_31 r3, java.lang.Object r4) {
        /*
            com.bytedance.forest.model.RequestParams r4 = (com.bytedance.forest.model.RequestParams) r4
            java.lang.String r0 = "$this$loadScriptByForest"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l0
            X.0q0c r0 = (X.C1537710q0c) r0
            if (r0 == 0) goto L2f
            int r0 = r0.LIZIZ()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L15:
            r2 = 1
            if (r3 == 0) goto L2b
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L25
            r4.setDisableOffline(r2)
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L25:
            int r0 = r3.intValue()
            if (r0 == r2) goto L22
        L2b:
            r4.setDisableCdn(r2)
            goto L22
        L2f:
            r3 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$17(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String str = (String) obj;
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS915S0100000_31.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1492370opU.class));
        InterfaceC1492370opU interfaceC1492370opU = (InterfaceC1492370opU) xBaseModelCreateXModel;
        if (str == null) {
            str = "";
        }
        interfaceC1492370opU.setResult(str);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        MutableLiveData<C1510810pJE> mutableLiveData;
        C1510810pJE c1510810pJE = (C1510810pJE) obj;
        if (c1510810pJE.LIZ) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((GoodsShelvesDialogFragment) aLambdaS915S0100000_31.l0).getUniqueKey());
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeViewModelLIZ.N = c1510810pJE.LIZIZ;
            }
            ((GoodsShelvesDialogFragment) aLambdaS915S0100000_31.l0).dismissPage();
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(((GoodsShelvesDialogFragment) aLambdaS915S0100000_31.l0).getUniqueKey());
            if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveData = liveLocalLifeViewModelLIZ2.i) != null) {
                mutableLiveData.postValue(new C1510810pJE(2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        InterfaceC1564370qhc init = (InterfaceC1564370qhc) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        init.LIZIZ(LokiDependImpl.LIZIZ().LIZ());
        init.LIZJ();
        ((LokiServiceImpl) aLambdaS915S0100000_31.l0).getClass();
        LokiServiceImpl.LJI();
        init.LIZ(CommercializeFeedServiceImpl.LJJJJZI().LJJJ().getLynxBehaviors());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1535540px7 createFragmentHolder = (C1535540px7) obj;
        Intrinsics.checkNotNullParameter(createFragmentHolder, "$this$createFragmentHolder");
        createFragmentHolder.LJ((Activity) aLambdaS915S0100000_31.l0);
        createFragmentHolder.LJIIJJI = new C1535730pxQ();
        createFragmentHolder.LJII = new LynxViewClient() { // from class: X.0pxV
        };
        createFragmentHolder.LJI = new WebViewClient();
        createFragmentHolder.LJFF = new AbstractC1535220pwb() { // from class: X.0pxU
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        PoiBundle poiBundleLJIILL;
        C1908960zfP it = (C1908960zfP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ && ((poiBundleLJIILL = ((UgcRateListMobPlugin) aLambdaS915S0100000_31.l0).LJIILL()) == null || poiBundleLJIILL.ugcSceneType != UgcSceneType.SPU_UGC_LIST.getValue())) {
            UgcRateListMobPlugin ugcRateListMobPlugin = (UgcRateListMobPlugin) aLambdaS915S0100000_31.l0;
            ugcRateListMobPlugin.d.LIZ(ugcRateListMobPlugin.LJIILL(), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String str;
        String str2;
        String bizCode;
        PoiSimpleInfo poiSimpleInfo = (PoiSimpleInfo) obj;
        PoiBundle poiBundle = (PoiBundle) aLambdaS915S0100000_31.l0;
        String bizCode2 = null;
        if (poiBundle != null) {
            PoiSimpleInfoData data = poiSimpleInfo.getData();
            if (data != null) {
                bizCode = data.getBizCode();
            } else {
                bizCode = null;
            }
            poiBundle.bizCode = bizCode;
        }
        PoiBundle poiBundle2 = (PoiBundle) aLambdaS915S0100000_31.l0;
        if (poiBundle2 != null) {
            poiBundle2.routerMode = PoiRouterExtra.BIZ_CODE_REQ.routerMode;
        }
        if (poiBundle2 != null) {
            str = poiBundle2.from;
            str2 = poiBundle2.enterMethod;
        } else {
            str = null;
            str2 = null;
        }
        PoiSimpleInfoData data2 = poiSimpleInfo.getData();
        if (data2 != null) {
            bizCode2 = data2.getBizCode();
        }
        PoiBundleUtil.LIZJ(str, str2, "0", bizCode2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String str;
        String str2;
        PoiBundle poiBundle = (PoiBundle) aLambdaS915S0100000_31.l0;
        String str3 = null;
        if (poiBundle != null) {
            str = poiBundle.from;
            str2 = poiBundle.enterMethod;
        } else {
            str = null;
            str2 = null;
        }
        PoiBundleUtil.LIZJ(str, str2, ProfileManager.VERSION, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request for poi info failed, poiId = ");
        PoiBundle poiBundle2 = (PoiBundle) aLambdaS915S0100000_31.l0;
        if (poiBundle2 != null) {
            str3 = poiBundle2.poiId;
        }
        sb.append(str3);
        ALogService.LIZ("PoiBundleUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        IHostPermissionDepend iHostPermissionDepend;
        final PermissionRequestHandler hanlder = (PermissionRequestHandler) obj;
        Intrinsics.checkNotNullParameter(hanlder, "hanlder");
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null && (iHostPermissionDepend = instance.LJIIJ) != null) {
            iHostPermissionDepend.requestPermission((Activity) aLambdaS915S0100000_31.l0, new String[]{"android.permission.WRITE_CALENDAR"}, new OnPermissionCallback() { // from class: X.0pb8
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
                public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        hanlder.onPermissionGranted(new String[]{"android.permission.WRITE_CALENDAR"});
                    } else {
                        hanlder.onPermissionDenied();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS915S0100000_31 r3, java.lang.Object r4) {
        /*
            com.bytedance.android.annie.service.resource.RequestConfig r4 = (com.bytedance.android.annie.service.resource.RequestConfig) r4
            java.lang.String r0 = "$this$loadScriptByForest"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l0
            X.0q0c r0 = (X.C1537710q0c) r0
            if (r0 == 0) goto L2d
            int r0 = r0.LIZIZ()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L15:
            r2 = 1
            if (r3 == 0) goto L2a
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L24
            r4.LIZIZ = r2
        L21:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L24:
            int r0 = r3.intValue()
            if (r0 == r2) goto L21
        L2a:
            r4.LIZLLL = r2
            goto L21
        L2d:
            r3 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$27(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$29(kotlin.jvm.internal.ALambdaS915S0100000_31 r3, java.lang.Object r4) {
        /*
            com.bytedance.android.annie.service.resource.RequestConfig r4 = (com.bytedance.android.annie.service.resource.RequestConfig) r4
            java.lang.String r0 = "$this$loadScriptByForest"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l0
            X.0q0c r0 = (X.C1537710q0c) r0
            if (r0 == 0) goto L2d
            int r0 = r0.LIZIZ()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L15:
            r2 = 1
            if (r3 == 0) goto L2a
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L24
            r4.LIZIZ = r2
        L21:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L24:
            int r0 = r3.intValue()
            if (r0 == r2) goto L21
        L2a:
            r4.LIZLLL = r2
            goto L21
        L2d:
            r3 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$29(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((BulletUIContainerDialogFragment) aLambdaS915S0100000_31.l0).dismissAllowingStateLoss();
        } else {
            Function0<Unit> function0 = ((BulletUIContainerDialogFragment) aLambdaS915S0100000_31.l0).mHideCB;
            if (function0 != null) {
                function0.invoke();
            }
            ((BulletUIContainerDialogFragment) aLambdaS915S0100000_31.l0).mHideCB = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((BulletUIContainerDialogFragment) aLambdaS915S0100000_31.l0).dismissAllowingStateLoss();
        } else {
            Function0<Unit> function0 = ((BulletUIContainerDialogFragment) aLambdaS915S0100000_31.l0).mHideCB;
            if (function0 != null) {
                function0.invoke();
            }
            ((BulletUIContainerDialogFragment) aLambdaS915S0100000_31.l0).mHideCB = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1537330q00 end = (C1537330q00) obj;
        Intrinsics.checkNotNullParameter(end, "end");
        for (C1537330q00 c1537330q00 : ((LatchPerfMetricCollector) aLambdaS915S0100000_31.l0).LJII) {
            if (Intrinsics.areEqual(end.LIZ, c1537330q00.LIZ)) {
                if (c1537330q00 == null) {
                    return null;
                }
                return new Pair(c1537330q00, end);
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LynxView lynxView = (LynxView) aLambdaS915S0100000_31.l0;
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushMap(C1516580pSX.LIZIZ(C607202Ih.LIZ(TuplesKt.to("code", 1), TuplesKt.to("data", it))));
        lynxView.sendGlobalEvent("latchUpdateState", javaOnlyArray);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LynxView lynxView = (LynxView) aLambdaS915S0100000_31.l0;
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushMap(C1516580pSX.LIZIZ(C607202Ih.LIZ(TuplesKt.to("code", 1), TuplesKt.to("data", it))));
        lynxView.sendGlobalEvent("latchUpdateState", javaOnlyArray);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) throws JSONException {
        C1507110pDG c1507110pDG = (C1507110pDG) aLambdaS915S0100000_31.l0;
        SensorManager sensorManager = c1507110pDG.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(c1507110pDG);
        }
        if (!((C1507110pDG) aLambdaS915S0100000_31.l0).c) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            ((C1507110pDG) aLambdaS915S0100000_31.l0).finishWithResult(jSONObject);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$47(kotlin.jvm.internal.ALambdaS915S0100000_31 r3, java.lang.Object r4) {
        /*
            com.bytedance.forest.model.RequestParams r4 = (com.bytedance.forest.model.RequestParams) r4
            java.lang.String r0 = "$this$loadScriptByForest"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l0
            X.0q0c r0 = (X.C1537710q0c) r0
            if (r0 == 0) goto L2f
            int r0 = r0.LIZIZ()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L15:
            r2 = 1
            if (r3 == 0) goto L2b
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L25
            r4.setDisableOffline(r2)
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L25:
            int r0 = r3.intValue()
            if (r0 == r2) goto L22
        L2b:
            r4.setDisableCdn(r2)
            goto L22
        L2f:
            r3 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$47(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbstractC1500550p2g it = (AbstractC1500550p2g) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1500510p2c interfaceC1500510p2c = (InterfaceC1500510p2c) com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1500510p2c.class));
        if (it instanceof C1500540p2f) {
            it.getClass();
            interfaceC1500510p2c.setBase64(null);
            CompletionBlock.DefaultImpls.onSuccess$default((com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS915S0100000_31.l0, interfaceC1500510p2c, null, 2, null);
        } else {
            CompletionBlock.DefaultImpls.onFailure$default((com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS915S0100000_31.l0, it.LIZ, null, null, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String strOptString;
        OneTimeRunnable oneTimeRunnable;
        CJJs2NativeEvent event = (CJJs2NativeEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject params = event.getParams();
        if (params != null) {
            strOptString = params.optString("cj_session_id");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, ((LoaderProxy) aLambdaS915S0100000_31.l0).LJ.getValue()) && (oneTimeRunnable = ((LoaderProxy) aLambdaS915S0100000_31.l0).LIZLLL) != null) {
            oneTimeRunnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC1548070qHK interfaceC1548070qHK = ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadUriSuccess           :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ((CDNFetcher) ((ALambdaS150S0400000_31) aLambdaS915S0100000_31.l0).l3).getContext$forest_release().LIZIZ(null, new String[]{"cdn_total_finish"});
        ALambdaS150S0400000_31 aLambdaS150S0400000_31 = (ALambdaS150S0400000_31) aLambdaS915S0100000_31.l0;
        ((Function1) aLambdaS150S0400000_31.l0).invoke((Response) aLambdaS150S0400000_31.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1524430pfC it = (C1524430pfC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PluginManager pluginManager = (PluginManager) aLambdaS915S0100000_31.l0;
        pluginManager.getClass();
        JSONObject jSONObject = it.LIZLLL;
        if (jSONObject != null) {
            Lazy lazy = ArgusGsonUtils.LIZ;
            C362301Mc c362301Mc = (C362301Mc) ArgusGsonUtils.LIZIZ(C362301Mc.class, jSONObject);
            if (c362301Mc != null) {
                pluginManager.LIZ = c362301Mc;
            }
            C1524950pg2.LIZJ("PluginManager", "finish update plugin recovery config");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC1548070qHK interfaceC1548070qHK = ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageStart                :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1525000pg7 it = (C1525000pg7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WebMainFrameScriptInjectStrategyProvider webMainFrameScriptInjectStrategyProvider = (WebMainFrameScriptInjectStrategyProvider) aLambdaS915S0100000_31.l0;
        String strLIZIZ = it.LIZIZ();
        webMainFrameScriptInjectStrategyProvider.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<script>");
        sb.append(strLIZIZ);
        sb.append("</script>");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((MiddlewareEvent) aLambdaS915S0100000_31.l0).LJ);
        sb.append(" onReject actionType:");
        sb.append(((MiddlewareEvent) aLambdaS915S0100000_31.l0).LIZ);
        sb.append(", throwable:");
        sb.append(it.getMessage());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((MiddlewareEvent) aLambdaS915S0100000_31.l0).LJ);
        sb.append(" onReject actionType:");
        sb.append(((MiddlewareEvent) aLambdaS915S0100000_31.l0).LIZ);
        sb.append(", throwable:");
        sb.append(it.getMessage());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
        if (callback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("template load error, ");
            sb.append(it.getMessage());
            callback.onFailed(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable err = (Throwable) obj;
        Intrinsics.checkNotNullParameter(err, "err");
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aLambdaS915S0100000_31.l0;
        LynxResourceResponse lynxResourceResponseFailed = LynxResourceResponse.failed(-1, err);
        Intrinsics.checkNotNull(lynxResourceResponseFailed, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
        lynxResourceCallback.onResponse(lynxResourceResponseFailed);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get external js resource failed: ");
        sb.append(err.getMessage());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.E, "XLynxKit ExternalJSProvider");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
        if (callback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("template load error, ");
            sb.append(it.getMessage());
            callback.onFailed(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((ResourceLoadCallback) aLambdaS915S0100000_31.l0).onFailGetResultFromCdn(throwable.getMessage());
        ((ResourceLoadCallback) aLambdaS915S0100000_31.l0).onResult(new ResourceResult(null, null, throwable));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        RequestParams params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        int i = C1528450plg.LIZ[((LoadFrom) aLambdaS915S0100000_31.l0).ordinal()];
        if (i != 1) {
            if (i == 2) {
                params.setOnlyLocal(true);
            }
        } else {
            params.setOnlyOnline(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(CDNFetchDepender$fetchResourceFile$result$1 cDNFetchDepender$fetchResourceFile$result$1, int i) {
        super(1);
        this.$t = i;
        this.l0 = cDNFetchDepender$fetchResourceFile$result$1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1537670q0Y createViewContainer = (C1537670q0Y) obj;
        Intrinsics.checkNotNullParameter(createViewContainer, "$this$createViewContainer");
        Bundle bundle = ((AnnieXLiveCard) aLambdaS915S0100000_31.l0).b.getBundle();
        if (bundle != null) {
            createViewContainer.LIZIZ(bundle);
        }
        createViewContainer.LIZ("webcast");
        Context context = ((AnnieXLiveCard) aLambdaS915S0100000_31.l0).a;
        Intrinsics.checkNotNullParameter(context, "context");
        createViewContainer.LIZ = context;
        createViewContainer.LIZLLL(HybridCard.class, (AnnieXLiveCard) aLambdaS915S0100000_31.l0);
        AnnieXLiveCard annieXLiveCard = (AnnieXLiveCard) aLambdaS915S0100000_31.l0;
        C1538770q2K c1538770q2K = new C1538770q2K(annieXLiveCard.b, annieXLiveCard.getContainerLifecycle());
        ((AnnieXLiveCard) aLambdaS915S0100000_31.l0).d = c1538770q2K;
        createViewContainer.LJFF = c1538770q2K;
        AnnieXLiveCard annieXLiveCard2 = (AnnieXLiveCard) aLambdaS915S0100000_31.l0;
        C1539460q3R c1539460q3R = new C1539460q3R(annieXLiveCard2.b, annieXLiveCard2.getLynxViewClient());
        ((AnnieXLiveCard) aLambdaS915S0100000_31.l0).e = c1539460q3R;
        createViewContainer.LJII = c1539460q3R;
        AnnieXLiveCard annieXLiveCard3 = (AnnieXLiveCard) aLambdaS915S0100000_31.l0;
        C0W8E c0w8e = new C0W8E(annieXLiveCard3.b, annieXLiveCard3.getWebViewClient());
        ((AnnieXLiveCard) aLambdaS915S0100000_31.l0).f = c0w8e;
        createViewContainer.LJI = c0w8e;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        JSONObject item = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        String strOptString = item.optString("type");
        String strOptString2 = item.optString("url");
        boolean zOptBoolean = item.optBoolean("enableMemory");
        if (!((Map) aLambdaS915S0100000_31.l0).containsKey(strOptString)) {
            ((Map) aLambdaS915S0100000_31.l0).put(strOptString, new ArrayList());
        }
        List list = (List) ((Map) aLambdaS915S0100000_31.l0).get(strOptString);
        if (list != null) {
            Intrinsics.checkNotNull(strOptString2);
            list.add(new ResourceConfig(strOptString2, zOptBoolean, (Long) null, false, NetWorker.Downloader));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ2;
        C1569840qqR trace = (C1569840qqR) obj;
        Intrinsics.checkNotNullParameter(trace, "trace");
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (iAdLogServiceLJI != null) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "ad_goods_detail_preload_result", null);
            if (c19818112ZcLJ != null) {
                c19818112ZcLJ.LIZ(trace.LJIIIZ());
                c19818112ZcLJ.LIZJ(Double.valueOf(CommonAdDataBaseUtils.LJIJJLI(aweme)), "ectr");
                if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (openUrl = awemeRawAdLIZIZ2.getOpenUrl()) == null) {
                    openUrl = "";
                }
                c19818112ZcLJ.LIZJ(openUrl, "open_url");
                c19818112ZcLJ.LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        String webUrl;
        AwemeRawAd awemeRawAdLIZIZ2;
        C1569840qqR trace = (C1569840qqR) obj;
        Intrinsics.checkNotNullParameter(trace, "trace");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (iAdLogServiceLJI != null) {
            Aweme aweme = (Aweme) aLambdaS915S0100000_31.l0;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "landing_page_preload_result", null);
            if (c19818112ZcLJ != null) {
                c19818112ZcLJ.LIZ(trace.LJIIIZ());
                c19818112ZcLJ.LIZJ(Double.valueOf(CommonAdDataBaseUtils.LJIJJLI((Aweme) aLambdaS915S0100000_31.l0)), "ectr");
                Aweme aweme2 = (Aweme) aLambdaS915S0100000_31.l0;
                if (aweme2 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (webUrl = awemeRawAdLIZIZ2.getWebUrl()) == null) {
                    webUrl = "";
                }
                c19818112ZcLJ.LIZJ(webUrl, "web_url");
                c19818112ZcLJ.LIZJ(Boolean.FALSE, "is_orange");
                c19818112ZcLJ.LIZJ(1, "is_anchor");
                c19818112ZcLJ.LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        String webUrl;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        C1569840qqR trace = (C1569840qqR) obj;
        Intrinsics.checkNotNullParameter(trace, "trace");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (iAdLogServiceLJI != null) {
            Aweme aweme = (Aweme) aLambdaS915S0100000_31.l0;
            String channelName = null;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "landing_page_preload_result", null);
            if (c19818112ZcLJ != null) {
                c19818112ZcLJ.LIZ(trace.LJIIIZ());
                c19818112ZcLJ.LIZJ(Double.valueOf(CommonAdDataBaseUtils.LJIJJLI((Aweme) aLambdaS915S0100000_31.l0)), "ectr");
                Aweme aweme2 = (Aweme) aLambdaS915S0100000_31.l0;
                if (aweme2 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (webUrl = awemeRawAdLIZIZ3.getWebUrl()) == null) {
                    webUrl = "";
                }
                c19818112ZcLJ.LIZJ(webUrl, "web_url");
                Aweme aweme3 = (Aweme) aLambdaS915S0100000_31.l0;
                if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                    channelName = awemeRawAdLIZIZ2.getChannelName();
                }
                c19818112ZcLJ.LIZJ(Boolean.valueOf(TextUtils.isEmpty(channelName)), "is_orange");
                c19818112ZcLJ.LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1569840qqR trace = (C1569840qqR) obj;
        Intrinsics.checkNotNullParameter(trace, "trace");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (iAdLogServiceLJI != null) {
            String channelName = null;
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", (AwemeRawAd) aLambdaS915S0100000_31.l0, "landing_page_preload_result", null);
            if (c19818112ZcLJ != null) {
                c19818112ZcLJ.LIZ(trace.LJIIIZ());
                String webUrl = ((AwemeRawAd) aLambdaS915S0100000_31.l0).getWebUrl();
                if (webUrl == null) {
                    webUrl = "";
                }
                c19818112ZcLJ.LIZJ(webUrl, "web_url");
                AwemeRawAd awemeRawAd = (AwemeRawAd) aLambdaS915S0100000_31.l0;
                if (awemeRawAd != null) {
                    channelName = awemeRawAd.getChannelName();
                }
                c19818112ZcLJ.LIZJ(Boolean.valueOf(TextUtils.isEmpty(channelName)), "is_orange");
                c19818112ZcLJ.LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$156(kotlin.jvm.internal.ALambdaS915S0100000_31 r2, java.lang.Object r3) {
        /*
            X.146D r3 = (X.C146D) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.commercialize.service.IAdLynxService r1 = com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl.LJIIJJI()
            java.lang.Object r0 = r2.l0
            X.146D r0 = (X.C146D) r0
            boolean r0 = r1.LIZLLL(r0)
            if (r0 == 0) goto L18
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L18:
            java.lang.Object r0 = r2.l0
            X.146D r0 = (X.C146D) r0
            java.lang.String r0 = r0.getEventType()
            boolean r0 = X.C193I.LJIIJJI(r0)
            if (r0 != 0) goto L3f
            X.14IO r1 = X.C14IO.LIZ
            java.lang.Object r0 = r2.l0
            X.146D r0 = (X.C146D) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r1.getClass()
            boolean r0 = X.C14IO.LIZ(r0)
            if (r0 == 0) goto L3f
            r0 = 1
        L3a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3f:
            r0 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$156(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (CommonAdDataBaseUtils.LJLIL(((C146D) aLambdaS915S0100000_31.l0).getAweme())) {
            return Boolean.FALSE;
        }
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        boolean z = false;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel()) != null) {
            Iterator<T> it2 = adLynxContainerModel.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((AdLynxContainerModel) next).getLynxType() == 1) {
                    if (next != null && ((Number) LightFeedbackRenderAb.LIZ.getValue()).intValue() == 2) {
                        z = true;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$161(kotlin.jvm.internal.ALambdaS915S0100000_31 r7, java.lang.Object r8) {
        /*
            X.146D r8 = (X.C146D) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.commercialize.service.IAdLynxService r1 = com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl.LJIIJJI()
            java.lang.Object r0 = r7.l0
            X.146D r0 = (X.C146D) r0
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L18
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L18:
            java.lang.Object r0 = r7.l0
            X.146D r0 = (X.C146D) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r6 = 0
            r5 = 1
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r4 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r4 == 0) goto L68
            java.util.List r0 = r4.getAdLynxContainerModel()
            if (r0 == 0) goto L6f
            java.util.Iterator r3 = r0.iterator()
        L34:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r0 = (com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel) r0
            int r1 = r0.getLynxType()
            r0 = 100
            if (r1 != r0) goto L34
        L49:
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r2 = (com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel) r2
            if (r2 == 0) goto L6f
            java.lang.String r0 = r2.getTemplateUrl()
            if (r0 == 0) goto L6f
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 != r5) goto L6f
        L59:
            java.lang.Object r0 = r7.l0
            X.146D r0 = (X.C146D) r0
            java.lang.String r0 = r0.getEventType()
            boolean r0 = X.C193I.LJIIJJI(r0)
            if (r0 == 0) goto L68
            r6 = 1
        L68:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L6d:
            r2 = 0
            goto L49
        L6f:
            java.lang.String r0 = r4.getLynxButtonUrl()
            if (r0 == 0) goto L68
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 != r5) goto L68
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$161(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1554520qRj c1554520qRj = (C1554520qRj) aLambdaS915S0100000_31.l0;
            String str = c1554520qRj.LJ.LIZ;
            String strValueOf = String.valueOf(c1554520qRj.LIZ.LIZIZ);
            C1558850qYi c1558850qYi = ((C1554520qRj) aLambdaS915S0100000_31.l0).LIZ;
            C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ(str, "open_url_h5", strValueOf, c1558850qYi.LIZJ, String.valueOf(c1558850qYi.LIZLLL), null, Boolean.FALSE, null);
            c19818112ZcLIZJ.LIZLLL(((C1554520qRj) aLambdaS915S0100000_31.l0).LJ.LIZIZ, "refer");
            String str2 = ((C1554520qRj) aLambdaS915S0100000_31.l0).LJ.LIZJ;
            if (str2.length() > 0) {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c19818112ZcLIZJ.LIZJ(jSONObject.optString(next), next);
                }
            }
            c19818112ZcLIZJ.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1556550qV0 fill = (C1556550qV0) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        fill.LIZ = ((JSONObject) aLambdaS915S0100000_31.l0).optLong("creative_id");
        fill.LIZIZ = ((JSONObject) aLambdaS915S0100000_31.l0).optString("log_extra");
        fill.LIZJ = ((JSONObject) aLambdaS915S0100000_31.l0).optLong("group_id");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = ((JSONObject) aLambdaS915S0100000_31.l0).optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        fill.LJIIJJI = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1560960qc7 c1560960qc7LIZ;
        GeckoClient geckoClientLJFF;
        InterfaceC1564370qhc init = (InterfaceC1564370qhc) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        LokiServiceImpl lokiServiceImpl = (LokiServiceImpl) aLambdaS915S0100000_31.l0;
        String str = C1565550qjW.LIZIZ;
        GeckoClient geckoClientLJFF2 = lokiServiceImpl.LJFF(str);
        if (geckoClientLJFF2 != null) {
            init.LIZLLL(str, geckoClientLJFF2);
        }
        LokiServiceImpl lokiServiceImpl2 = (LokiServiceImpl) aLambdaS915S0100000_31.l0;
        String str2 = C1565550qjW.LIZ;
        GeckoClient geckoClientLJFF3 = lokiServiceImpl2.LJFF(str2);
        if (geckoClientLJFF3 != null) {
            init.LIZLLL(str2, geckoClientLJFF3);
        }
        LokiServiceImpl lokiServiceImpl3 = (LokiServiceImpl) aLambdaS915S0100000_31.l0;
        String str3 = C1565550qjW.LIZJ;
        GeckoClient geckoClientLJFF4 = lokiServiceImpl3.LJFF(str3);
        if (geckoClientLJFF4 != null) {
            init.LIZLLL(str3, geckoClientLJFF4);
        }
        LokiServiceImpl lokiServiceImpl4 = (LokiServiceImpl) aLambdaS915S0100000_31.l0;
        String str4 = C1565550qjW.LIZLLL;
        GeckoClient geckoClientLJFF5 = lokiServiceImpl4.LJFF(str4);
        if (geckoClientLJFF5 != null) {
            init.LIZLLL(str4, geckoClientLJFF5);
        }
        ((LokiServiceImpl) aLambdaS915S0100000_31.l0).getClass();
        InterfaceC1561020qcD interfaceC1561020qcD = (InterfaceC1561020qcD) BDASdkServiceManager.Companion.getService(InterfaceC1561020qcD.class, null);
        if (interfaceC1561020qcD != null && (c1560960qc7LIZ = interfaceC1561020qcD.LIZ("reward_ad", new C1560990qcA(CollectionsKt__CollectionsKt.emptyList()))) != null && (geckoClientLJFF = c1560960qc7LIZ.LJFF()) != null) {
            init.LIZLLL(AdGeckoUtils.LIZ(), geckoClientLJFF);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1556550qV0 fill = (C1556550qV0) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        fill.LIZ = ((AdInfo) aLambdaS915S0100000_31.l0).getCreativeId();
        fill.LIZIZ = ((AdInfo) aLambdaS915S0100000_31.l0).getLogExtra();
        fill.LIZLLL = ((AdInfo) aLambdaS915S0100000_31.l0).getOpenUrl();
        fill.LJ = ((AdInfo) aLambdaS915S0100000_31.l0).getWebUrl();
        fill.LJFF = ((AdInfo) aLambdaS915S0100000_31.l0).getWebTitle();
        fill.LJI = ((AdInfo) aLambdaS915S0100000_31.l0).getDownloadUrl();
        fill.LJII = ((AdInfo) aLambdaS915S0100000_31.l0).getPackageName();
        fill.LJIIIIZZ = ((AdInfo) aLambdaS915S0100000_31.l0).getAppName();
        fill.LJIIJJI = ((AdInfo) aLambdaS915S0100000_31.l0).getClickTrackUrlList();
        fill.LJIIIZ = ((AdInfo) aLambdaS915S0100000_31.l0).getType();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJI.compareAndSet(false, true)) {
            ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LIZJ.put("first_screen_finish", Long.valueOf(jLongValue));
            ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIJ();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) aLambdaS915S0100000_31.l0;
        long j = jElapsedRealtime - rifleAdPerfMonitor.LIZIZ;
        InterfaceC1548070qHK interfaceC1548070qHK = rifleAdPerfMonitor.LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstScreen              :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [pageDuration = ");
            sb.append(j);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LIZJ.put("params_parse_finish", Long.valueOf(jLongValue));
        InterfaceC1548070qHK interfaceC1548070qHK = ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadParamsSuccess        :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Activity activity = ((AnnieXContainer) aLambdaS915S0100000_31.l0).getActivity();
        if (activity != null) {
            AnnieXContainer annieXContainer = (AnnieXContainer) aLambdaS915S0100000_31.l0;
            if (zBooleanValue) {
                int iLIZ = C21647319gy.LIZ(activity);
                int iPx2Dp = (int) ResUtil.INSTANCE.px2Dp(C21647319gy.LIZ(activity));
                try {
                    annieXContainer.possiblyResizeChildOfContent4Web(iLIZ);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.AnnieXContainer$onSoftInputChangeListener$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                annieXContainer.sendKeyboardStatusChangeEvent(true, iPx2Dp);
            } else {
                try {
                    annieXContainer.possiblyResizeChildOfContent4Web(0);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann1.con.AnnieXContainer$onSoftInputChangeListener$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                annieXContainer.sendKeyboardStatusChangeEvent(false, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (StringUtilsKt.isNonNullOrEmpty(it)) {
            ((InterfaceC1501840p4l) aLambdaS915S0100000_31.l0).onRawSuccess(JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("code", 1), JsonDslUtilKt.objto("data", JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("containerID", it)))));
        } else {
            ((InterfaceC1501840p4l) aLambdaS915S0100000_31.l0).onRawSuccess(JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("code", -1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LIZJ.put("load_template_finish", Long.valueOf(jLongValue));
        InterfaceC1548070qHK interfaceC1548070qHK = ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadResSuccess           :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        final C1521510paU create = (C1521510paU) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        InterfaceC1537310pzy interfaceC1537310pzy = new InterfaceC1537310pzy() { // from class: X.0pzI
            @Override // X.InterfaceC1537310pzy
            public final void LIZ(int i, long j, String pageUrl) throws JSONException {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("=======duration: ");
                sb.append(i);
                sb.append("========");
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AnnieXLatchService", strRelease, null, null);
                if (i < 4) {
                    C1483420ob3 c1483420ob3 = C1483420ob3.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("stage", i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", j);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("virtual_aid", "88888");
                    c1483420ob3.getClass();
                    C1483420ob3.LIZIZ("latch_ng_duration", pageUrl, jSONObject, jSONObject2, null, jSONObject3, 0, null);
                    return;
                }
                if (i != 5) {
                    return;
                }
                C1483420ob3 c1483420ob32 = C1483420ob3.LIZ;
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("optimize_type", 1);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("duration", j);
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("virtual_aid", "88888");
                c1483420ob32.getClass();
                C1483420ob3.LIZIZ("latch_ng_callback", pageUrl, jSONObject4, jSONObject5, null, jSONObject6, 0, null);
                JSONObject jSONObject7 = new JSONObject();
                JSONObject jSONObject8 = new JSONObject();
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("virtual_aid", "88888");
                C1483420ob3.LIZIZ("latch_ng_success", pageUrl, jSONObject7, jSONObject8, null, jSONObject9, 0, null);
            }

            @Override // X.InterfaceC1537310pzy
            public final void LIZIZ(int i, String pageUrl, String message, Map extra) throws JSONException {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(extra, "extra");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("=======error==== pageUrl:");
                sb.append(pageUrl);
                sb.append(", message:");
                sb.append(message);
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AnnieXLatchService", strRelease, null, null);
                C1483420ob3 c1483420ob3 = C1483420ob3.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("stage", i);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", message);
                jSONObject2.put(MiPushMessage.KEY_EXTRA, new JSONObject(extra));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("virtual_aid", "88888");
                c1483420ob3.getClass();
                C1483420ob3.LIZIZ("latch_ng_error", pageUrl, jSONObject, null, jSONObject2, jSONObject3, 0, null);
            }
        };
        create.getClass();
        create.LIZIZ = interfaceC1537310pzy;
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"__prefetch", "fetch"});
        Intrinsics.checkNotNullParameter(of, "<set-?>");
        create.LIZJ = of;
        Set of2 = SetsKt__SetsKt.setOf((Object[]) new String[]{"13", "35"});
        BulletEnv.Companion companion = BulletEnv.Companion;
        create.LIZLLL = CollectionsKt___CollectionsKt.contains(of2, companion.getInstance().LIZLLL);
        LatchOptions.LIZ(companion.getInstance().LIZ);
        final AnnieXLatchServiceImpl annieXLatchServiceImpl = (AnnieXLatchServiceImpl) aLambdaS915S0100000_31.l0;
        create.LJFF = new Function3<Context, String, LatchProcessOptions, InterfaceC1512310pLe>() { // from class: X.0pZh
            @Override // kotlin.jvm.functions.Function3
            public final InterfaceC1512310pLe invoke(Context context, String str, LatchProcessOptions latchProcessOptions) {
                Context context2 = context;
                String pageUrl = str;
                LatchProcessOptions options = latchProcessOptions;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                Intrinsics.checkNotNullParameter(options, "options");
                String str2 = "webcast";
                if (!Intrinsics.areEqual(annieXLatchServiceImpl.f, "webcast")) {
                    str2 = "";
                }
                return new InterfaceC1512310pLe(context2, pageUrl, options, CollectionsKt___CollectionsKt.toHashSet(create.LIZJ), str2) { // from class: X.0pZN
                    public final String LIZ;
                    public final HashSet<String> LIZIZ;
                    public final String LIZJ;
                    public final LynxBDXBridge LIZLLL;

                    @Override // X.InterfaceC1512310pLe
                    public final void release() {
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("AnnieXLatchService", "======com.bytedance.android.live.livehybrid.middleware.lite.impl.annieXLatch.AnnieXLatchJsBridgeHandlerImpl release=======", null, null);
                        this.LIZLLL.release();
                    }

                    @Override // X.InterfaceC1512310pLe
                    public final void LIZ(String methodName, JavaOnlyMap params, InterfaceC1510340pIT callback) {
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(methodName, "methodName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handle: ");
                        sb.append(methodName);
                        String strRelease = StringBuilderCache.release(sb);
                        hybridLogger.getClass();
                        HybridLogger.LIZIZ("AnnieXLatchService", strRelease, null, null);
                        C1508310pFC c1508310pFC = new C1508310pFC(methodName, params, this.LIZ);
                        c1508310pFC.LJJIJIIJI = true;
                        try {
                            this.LIZLLL.handleCall(c1508310pFC, new BridgeResultCallback<Object>(methodName, callback) { // from class: X.0pIS
                                public final /* synthetic */ String LIZLLL;
                                public final /* synthetic */ InterfaceC1510340pIT LJ;

                                @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
                                public final void dispatchPlatformInvoke(Object data) {
                                    JSONObject jSONObject;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    try {
                                        Map<String, ?> map = (Map) data;
                                        boolean z = true;
                                        if (!Intrinsics.areEqual(map.get("code"), (Object) 1)) {
                                            Object obj2 = map.get("__jsb2__data__");
                                            if (!(obj2 instanceof JSONObject) || (jSONObject = (JSONObject) obj2) == null || !Intrinsics.areEqual(jSONObject.get("code"), (Object) 1)) {
                                                z = false;
                                            }
                                        }
                                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("handle ");
                                        sb2.append(this.LIZLLL);
                                        sb2.append(".success:");
                                        sb2.append(z);
                                        sb2.append(", message:");
                                        sb2.append(this.LIZJ.getMessage());
                                        String strRelease2 = StringBuilderCache.release(sb2);
                                        hybridLogger2.getClass();
                                        HybridLogger.LIZIZ("AnnieXLatchService", strRelease2, null, null);
                                        if (z) {
                                            this.LJ.LIZ(map);
                                        } else {
                                            this.LJ.onFail(this.LIZJ.getMessage());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.livehybrid.mid9.lit.im.abi.lat.AnnieXLatchJsBridgeHandlerImpl$handle$1$1", "dispatchPlatformInvoke", "java/lang/Exception", ProfileManager.VERSION);
                                        HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("dispatchPlatformInvoke  ");
                                        sb3.append(this.LIZLLL);
                                        sb3.append(" exception:. ");
                                        sb3.append(e);
                                        hybridLogger3.e("AnnieXLatchService", StringBuilderCache.release(sb3), null, null);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(this.LIZJ);
                                    this.LIZLLL = methodName;
                                    this.LJ = callback;
                                    Intrinsics.checkNotNull(this.LIZJ, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<kotlin.Any>");
                                }
                            });
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.livehybrid.mid9.lit.im.abi.lat.AnnieXLatchJsBridgeHandlerImpl", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handle  ");
                            sb2.append(methodName);
                            sb2.append(" exception:. ");
                            sb2.append(thM1869exceptionOrNullimpl);
                            hybridLogger2.e("AnnieXLatchService", StringBuilderCache.release(sb2), null, null);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                        Intrinsics.checkNotNullParameter(options, "options");
                        Intrinsics.checkNotNullParameter(methodNames, "methodNames");
                        Intrinsics.checkNotNullParameter(str2, "bid");
                        this.LIZ = pageUrl;
                        this.LIZIZ = methodNames;
                        this.LIZJ = str2;
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("AnnieXLatchService", "======new AnnieBusinessLatchJsBridgeHandlerImpl=======", null, null);
                        C1537400q07 c1537400q07 = options.LIZLLL;
                        Intrinsics.checkNotNull(c1537400q07, "null cannot be cast to non-null type com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch.AnnieXLatchClient");
                        LynxBDXBridge lynxBDXBridge = new LynxBDXBridge(context2, ((C1537440q0B) c1537400q07).LIZIZ, str2);
                        final LynxView lynxView = new LynxView(context2);
                        lynxBDXBridge.LJ(lynxView, PlatformType.LYNX);
                        IBridgeService iBridgeService = (IBridgeService) ServiceCenter.Companion.instance().get("default_bid", IBridgeService.class);
                        if (iBridgeService != null) {
                            final ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                            final String str3 = lynxBDXBridge.LJIIJJI;
                            contextProviderFactory.registerHolder(IBulletContainer.class, new IBulletContainer(context2, pageUrl, contextProviderFactory, str3, lynxView) { // from class: X.0pag
                                public final String a;
                                public final String b;
                                public final BulletContext c;
                                public final C1523470pde d;
                                public final ContextProviderFactory e;
                                public IBulletActivityWrapper f;

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void addEventObserver(String actionType, List<String> name, List<? extends JSONObject> params) {
                                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    Intrinsics.checkNotNullParameter(params, "params");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void bind(String bid) {
                                    Intrinsics.checkNotNullParameter(bid, "bid");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> type) {
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
                                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final Uri getProcessingUri() {
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final SchemaModelUnion getSchemaModelUnion() {
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> type) {
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public void onEvent(IEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void reLoadUri() {
                                }

                                @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                                public final void release() {
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void reload(ContextProviderFactory contextProviderFactory2, IBulletLifeCycle iBulletLifeCycle) {
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void setLoadingView(View loadingView, int i, int i2, int i3, int i4, int i5) {
                                    Intrinsics.checkNotNullParameter(loadingView, "loadingView");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final IBulletActivityWrapper getActivityWrapper() {
                                    return this.f;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final BulletContext getBulletContext() {
                                    return this.c;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final IKitViewService getKitView() {
                                    return this.d;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final ContextProviderFactory getProviderFactory() {
                                    return this.e;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final String getSessionId() {
                                    return this.b;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void onEnterBackground() {
                                    IBulletContainer.DefaultImpls.onEnterBackground(this);
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void onEnterForeground() {
                                    IBulletContainer.DefaultImpls.onEnterForeground(this);
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final Uri getCurrentUri() {
                                    return Uri.parse(this.a);
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
                                    this.f = iBulletActivityWrapper;
                                }

                                /* JADX WARN: Type inference failed for: r0v7, types: [X.0pde] */
                                {
                                    Intrinsics.checkNotNullParameter(context2, "viewContext");
                                    Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                                    Intrinsics.checkNotNullParameter(str3, "containerId");
                                    Intrinsics.checkNotNullParameter(lynxView, "view");
                                    this.a = pageUrl;
                                    this.b = str3;
                                    BulletContext bulletContextCreateBulletContext = BulletContextManager.Companion.getInstance().createBulletContext();
                                    bulletContextCreateBulletContext.setContext(context2);
                                    this.c = bulletContextCreateBulletContext;
                                    this.d = new IKitViewService(contextProviderFactory, str3, lynxView) { // from class: X.0pde
                                        public final String a;
                                        public final LynxView b;
                                        public KitType c;
                                        public IServiceToken d;
                                        public InterfaceC895170YxM e;

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void destroy(boolean z) {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final boolean ensureViewCreated() {
                                            return true;
                                        }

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
                                            return "fakeKitViewService";
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void load(String url, ILoadUriListener iLoadUriListener) {
                                            Intrinsics.checkNotNullParameter(url, "url");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final boolean onBackPressed() {
                                            return false;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void onHide() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void onShow() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void reload() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void reloadCurrentUrl() {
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
                                        public final void sendEvent(String eventName, Object obj2) {
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void sendEvent(String eventName, Object obj2, boolean z) {
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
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

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void updateGlobalProps(Map<String, ? extends Object> globalprops) {
                                            Intrinsics.checkNotNullParameter(globalprops, "globalprops");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final IServiceToken getContext() {
                                            return this.d;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final InterfaceC895170YxM getContextProviderFactory() {
                                            return this.e;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final KitType getKitType() {
                                            return this.c;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final SccConfig.SccLevel getSccLevel() {
                                            return SccConfig.SccLevel.SAFE;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final String getSessionId() {
                                            return this.a;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final View realView() {
                                            return this.b;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void setContextProviderFactory(InterfaceC895170YxM interfaceC895170YxM) {
                                            this.e = interfaceC895170YxM;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final boolean ensureViewCreated(String str4) {
                                            return IKitViewService.DefaultImpls.ensureViewCreated(this, str4);
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void setContext(IServiceToken iServiceToken) {
                                            Intrinsics.checkNotNullParameter(iServiceToken, "<set-?>");
                                            this.d = iServiceToken;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void setKitType(KitType kitType) {
                                            Intrinsics.checkNotNullParameter(kitType, "<set-?>");
                                            this.c = kitType;
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(str3, "containerId");
                                            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                                            this.a = str3;
                                            this.b = lynxView;
                                            this.c = KitType.LYNX;
                                            this.d = new IServiceToken() { // from class: X.0pao
                                                public final BaseServiceContext a = new BaseServiceContext(null, false);

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final String getBid() {
                                                    return "Latch";
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final IServiceContext getServiceContext() {
                                                    return this.a;
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final Map<Class<?>, Object> getAllDependency() {
                                                    return IServiceToken.DefaultImpls.getAllDependency(this);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final <T> T getDependency(Class<T> cls) {
                                                    return (T) IServiceToken.DefaultImpls.getDependency(this, cls);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final <T extends IBulletService> T getService(Class<T> cls) {
                                                    return (T) IServiceToken.DefaultImpls.getService(this, cls);
                                                }
                                            };
                                            this.e = contextProviderFactory;
                                        }
                                    };
                                    this.e = contextProviderFactory;
                                }
                            });
                            Iterator<T> it = iBridgeService.createMethodFinder(contextProviderFactory).iterator();
                            while (it.hasNext()) {
                                lynxBDXBridge.addCustomMethodFinder((MethodFinder) it.next());
                            }
                            if (Intrinsics.areEqual(this.LIZJ, "webcast")) {
                                lynxBDXBridge.addCustomMethodFinder(new StateMethodFinder(contextProviderFactory), 0);
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        C1520830pZO c1520830pZO = new C1520830pZO(null, null, 31);
                        c1520830pZO.LIZ = SetsKt__SetsKt.hashSetOf("bdx_thread_opt_all_schema");
                        c1520830pZO.LIZIZ = this.LIZIZ;
                        arrayList.add(c1520830pZO);
                        lynxBDXBridge.LJFF(arrayList, true);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Lazy lazy = OptimizeConfigKt.LIZ;
                        linkedHashMap.put("latch_skip_bpea", Boolean.valueOf(IConditionCallKt.latchSkipBpea()));
                        linkedHashMap.put("latch_skip_auth", Boolean.valueOf(IConditionCallKt.latchSkipAuth()));
                        linkedHashMap.put("mix_jsb_opt_switch", Boolean.valueOf(IConditionCallKt.mixJsbSwitch()));
                        lynxBDXBridge.addSettings(linkedHashMap);
                        this.LIZLLL = lynxBDXBridge;
                    }
                };
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbstractC1498180oyr it = (AbstractC1498180oyr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1498170oyq) {
            InterfaceC1498160oyp interfaceC1498160oyp = (InterfaceC1498160oyp) com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498160oyp.class));
            interfaceC1498160oyp.setCode(Integer.valueOf(it.LIZ));
            interfaceC1498160oyp.setValue(((C1498170oyq) it).LIZIZ);
            CompletionBlock.DefaultImpls.onSuccess$default((com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS915S0100000_31.l0, interfaceC1498160oyp, null, 2, null);
        } else {
            CompletionBlock.DefaultImpls.onFailure$default((com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS915S0100000_31.l0, it.LIZ, null, null, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LIZJ.put("load_success", Long.valueOf(SystemClock.elapsedRealtime() - ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LIZ));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) aLambdaS915S0100000_31.l0;
        long j = jElapsedRealtime - rifleAdPerfMonitor.LIZIZ;
        InterfaceC1548070qHK interfaceC1548070qHK = rifleAdPerfMonitor.LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadSuccess              :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [pageDuration = ");
            sb.append(j);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        TimeoutManager timeoutManager;
        String queryParameter;
        ImageView it = (ImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Uri schema = ((CJBankTitleBar) aLambdaS915S0100000_31.l0).getSchema();
        String queryParameter2 = null;
        if (schema != null) {
            queryParameter2 = schema.getQueryParameter("cj_session_id");
        }
        String str = "";
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        CJContainerEventCenter cJContainerEventCenter = CJContainerEventCenter.LIZ;
        JSONObject jSONObject = new JSONObject();
        CJBankTitleBar cJBankTitleBar = (CJBankTitleBar) aLambdaS915S0100000_31.l0;
        KtSafeMethodExtensionKt.safePut(jSONObject, "event_name", "back_press");
        Uri schema2 = cJBankTitleBar.getSchema();
        if (schema2 != null && (queryParameter = schema2.getQueryParameter("cj_session_id")) != null) {
            str = queryParameter;
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "cj_session_id", str);
        cJContainerEventCenter.publishEvent(new CJEvent("cjpay_event_native2fe", jSONObject, System.currentTimeMillis()));
        TimeoutManager.l.getClass();
        TimeoutManager.Companion.LIZIZ("cjpay_bankh5_native2fe_back_press", queryParameter2);
        Map map = (Map) TimeoutManager.Companion.LIZ().get(0);
        if (map != null && (timeoutManager = (TimeoutManager) map.get(queryParameter2)) != null) {
            timeoutManager.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        ContextProviderFactory contextProviderFactory;
        IBulletContainer iBulletContainer;
        IBulletActivityWrapper activityWrapper;
        Activity activity;
        ContextProviderFactory contextProviderFactory2;
        TTPayAbsPopupFragment tTPayAbsPopupFragment;
        ImageView it = (ImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TTPayTitleBar.InitModel initModel = ((TTPayTitleBar) aLambdaS915S0100000_31.l0).d;
        if (initModel != null && (contextProviderFactory2 = initModel.LIZJ) != null && (tTPayAbsPopupFragment = (TTPayAbsPopupFragment) contextProviderFactory2.provideInstance(TTPayAbsPopupFragment.class)) != null) {
            tTPayAbsPopupFragment.invokeBackPress();
        } else {
            TTPayTitleBar.InitModel initModel2 = ((TTPayTitleBar) aLambdaS915S0100000_31.l0).d;
            if (initModel2 != null && (contextProviderFactory = initModel2.LIZJ) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (activityWrapper = iBulletContainer.getActivityWrapper()) != null && (activity = activityWrapper.getActivity()) != null) {
                activity.onBackPressed();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Response c1529640pnb;
        Response response = (Response) obj;
        if (!(response instanceof C1529640pnb) || (c1529640pnb = response) == null) {
            c1529640pnb = new C1529640pnb(response, (ProcessedData) null);
            ErrorInfo errorInfo = c1529640pnb.getErrorInfo();
            ErrorInfo.Type type = ErrorInfo.Type.PostProcess;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not cast from ");
            sb.append(response.getClass());
            sb.append(" to ");
            sb.append(C1529640pnb.class);
            errorInfo.LIZJ(type, 2, StringBuilderCache.release(sb));
        }
        ((Function1) aLambdaS915S0100000_31.l0).invoke(c1529640pnb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(final ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        final Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            final LokiAnnieXLynxView lokiAnnieXLynxView = (LokiAnnieXLynxView) aLambdaS915S0100000_31.l0;
            if (lokiAnnieXLynxView.LJIILLIIL.LIZJ) {
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread())) {
                    lokiAnnieXLynxView.LJFF(response);
                } else {
                    AnnieXLynxView annieXLynxView = lokiAnnieXLynxView.LIZ;
                    if (annieXLynxView != null) {
                        TimonTransmit.android_view_View_post(annieXLynxView, new Runnable() { // from class: X.0wKm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                lokiAnnieXLynxView.LJFF(response);
                            }
                        });
                    }
                }
            } else {
                lokiAnnieXLynxView.LJFF(response);
            }
        } else {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.0qzD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC21510018zv interfaceC21510018zv;
                    final IComponentView iComponentViewLJIIJ;
                    InterfaceC21510018zv interfaceC21510018zv2;
                    C1574080qxH componentConfig;
                    LokiAnnieXLynxView lokiAnnieXLynxView2 = (LokiAnnieXLynxView) this.a.l0;
                    Response response2 = response;
                    C1575250qzA c1575250qzA = lokiAnnieXLynxView2.LJFF;
                    if (c1575250qzA != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Forest template load error, ");
                        sb.append(response2.getErrorInfo());
                        sb.append(", templateUrl:");
                        sb.append(lokiAnnieXLynxView2.LIZIZ);
                        c1575250qzA.onReceivedError(new LynxError(StringBuilderCache.release(sb), -100));
                    }
                    C1519400pX5 c1519400pX5 = lokiAnnieXLynxView2.LJIILLIIL.LJIIJ.LIZ;
                    if (c1519400pX5 != null && (interfaceC21510018zv2 = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (componentConfig = interfaceC21510018zv2.getComponentConfig()) != null && !componentConfig.LIZIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("开始加载lynx模板 loadResource 失败，不主动释放LynxView。");
                        sb2.append(response2.getErrorInfo());
                        sb2.append(", templateUrl:");
                        sb2.append(lokiAnnieXLynxView2.LIZIZ);
                        lokiAnnieXLynxView2.LJ(StringBuilderCache.release(sb2), null);
                        return;
                    }
                    C1519400pX5 c1519400pX52 = lokiAnnieXLynxView2.LJIILLIIL.LJIIJ.LIZ;
                    if (c1519400pX52 == null || (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX52.LIZ(InterfaceC21510018zv.class)) == null || (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_post(iComponentViewLJIIJ.realView(), new Runnable() { // from class: X.18TZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            iComponentViewLJIIJ.destroy();
                        }
                    });
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1524160pel it = (C1524160pel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PluginManager pluginManager = (PluginManager) aLambdaS915S0100000_31.l0;
        pluginManager.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C1524390pf8> entry : it.LIZ.entrySet()) {
            String key = entry.getKey();
            JSONObject jSONObject = entry.getValue().LIZJ.LIZ;
            if (jSONObject != null) {
                Lazy lazy = ArgusGsonUtils.LIZ;
                Object objLIZIZ = ArgusGsonUtils.LIZIZ(C959560ay7.class, jSONObject);
                if (objLIZIZ != null) {
                    linkedHashMap.put(key, objLIZIZ);
                }
            }
        }
        pluginManager.LIZIZ = MapsKt__MapsKt.toMap(linkedHashMap);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish update plugin container config， cost: ");
        sb.append(jCurrentTimeMillis2);
        C1524950pg2.LIZJ("PluginManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LIZJ.put("runtime_finish", Long.valueOf(jLongValue));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) aLambdaS915S0100000_31.l0;
        long j = jElapsedRealtime - rifleAdPerfMonitor.LIZIZ;
        InterfaceC1548070qHK interfaceC1548070qHK = rifleAdPerfMonitor.LJIIIIZZ;
        if (interfaceC1548070qHK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRuntimeReady             :: [duration = ");
            sb.append(jLongValue);
            sb.append("] [pageDuration = ");
            sb.append(j);
            sb.append("] [sessionID = ");
            sb.append(((RifleAdPerfMonitor) aLambdaS915S0100000_31.l0).LJIIL);
            sb.append(']');
            interfaceC1548070qHK.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        SLAnnieXMonitor collectContainerBaseStringField = (SLAnnieXMonitor) obj;
        Intrinsics.checkNotNullParameter(collectContainerBaseStringField, "$this$collectContainerBaseStringField");
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.CoreViewType, "BulletCard");
        AccessLayerStringField accessLayerStringField = AccessLayerStringField.Biz;
        String bid = ((DefaultBulletMonitorCallback) aLambdaS915S0100000_31.l0).LIZJ().getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        collectContainerBaseStringField.LIZIZ(accessLayerStringField, bid);
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.ClientComponent, ((DefaultBulletMonitorCallback) aLambdaS915S0100000_31.l0).LIZJ().getClientComponent().getTag());
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.SdkVersion, "9.2.0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AdInfo adInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = adInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        List args = (List) obj;
        Intrinsics.checkNotNullParameter(args, "args");
        C1561240qcZ.LIZ("Gecko", "checkUpdate InvocationMerger onInvoke");
        GeckoClient geckoClientLIZLLL = C1561050qcG.LIZLLL(((GeckoDelegate) aLambdaS915S0100000_31.l0).LIZ);
        HashMap map = new HashMap();
        String strLIZ = C1561050qcG.LIZ();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : args) {
            if (hashSet.add(((Pair) obj2).getFirst())) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) ((Pair) it.next()).getFirst();
            CheckRequestBodyModel.TargetChannel targetChannel = new CheckRequestBodyModel.TargetChannel();
            targetChannel.channelName = str;
            arrayList2.add(targetChannel);
        }
        map.put(strLIZ, arrayList2);
        final ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(args, 10));
        Iterator it2 = args.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Pair) it2.next()).getSecond());
        }
        geckoClientLIZLLL.checkUpdateMulti(map, new GeckoUpdateListener(arrayList3) { // from class: X.01Vv
            public final List<GeckoUpdateListener> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList3, "listenerList");
                this.LIZ = arrayList3;
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateStart(UpdatePackage updatePackage) {
                super.onUpdateStart(updatePackage);
                Iterator<T> it3 = this.LIZ.iterator();
                while (it3.hasNext()) {
                    ((GeckoUpdateListener) it3.next()).onUpdateStart(updatePackage);
                }
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionFail(Map<String, List<android.util.Pair<String, Long>>> map2, Throwable th) {
                super.onCheckServerVersionFail(map2, th);
                Iterator<T> it3 = this.LIZ.iterator();
                while (it3.hasNext()) {
                    ((GeckoUpdateListener) it3.next()).onCheckServerVersionFail(map2, th);
                }
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionSuccess(Map<String, List<android.util.Pair<String, Long>>> map2, Map<String, List<UpdatePackage>> map3) {
                super.onCheckServerVersionSuccess(map2, map3);
                Iterator<T> it3 = this.LIZ.iterator();
                while (it3.hasNext()) {
                    ((GeckoUpdateListener) it3.next()).onCheckServerVersionSuccess(map2, map3);
                }
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                super.onUpdateFailed(updatePackage, th);
                Iterator<T> it3 = this.LIZ.iterator();
                while (it3.hasNext()) {
                    ((GeckoUpdateListener) it3.next()).onUpdateFailed(updatePackage, th);
                }
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                super.onUpdateSuccess(updatePackage, j);
                Iterator<T> it3 = this.LIZ.iterator();
                while (it3.hasNext()) {
                    ((GeckoUpdateListener) it3.next()).onUpdateSuccess(updatePackage, j);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Bundle bundle;
        C1535480px1 createPopupContainer = (C1535480px1) obj;
        Intrinsics.checkNotNullParameter(createPopupContainer, "$this$createPopupContainer");
        AnnieXLiveContext annieXLiveContext = ((AnnieXLiveDialog) aLambdaS915S0100000_31.l0).mAnnieXLiveContext;
        if (annieXLiveContext != null && (bundle = annieXLiveContext.getBundle()) != null) {
            createPopupContainer.LIZIZ(bundle);
        }
        FragmentActivity fragmentActivityRequireActivity = ((AnnieXLiveDialog) aLambdaS915S0100000_31.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        createPopupContainer.LJ(fragmentActivityRequireActivity);
        createPopupContainer.LIZ("webcast");
        createPopupContainer.LIZLLL(HybridDialog.class, (AnnieXLiveDialog) aLambdaS915S0100000_31.l0);
        createPopupContainer.LIZLLL(DialogFragment.class, (AnnieXLiveDialog) aLambdaS915S0100000_31.l0);
        createPopupContainer.LIZLLL(IInnerHybridFragment.class, (AnnieXLiveDialog) aLambdaS915S0100000_31.l0);
        createPopupContainer.LIZLLL(InterfaceC1480810oWq.class, (AnnieXLiveDialog) aLambdaS915S0100000_31.l0);
        AnnieXLiveDialog annieXLiveDialog = (AnnieXLiveDialog) aLambdaS915S0100000_31.l0;
        C1538770q2K c1538770q2K = new C1538770q2K(annieXLiveDialog.mAnnieXLiveContext, annieXLiveDialog.getContainerLifecycle());
        ((AnnieXLiveDialog) aLambdaS915S0100000_31.l0).annieXLiveLifeCycle = c1538770q2K;
        createPopupContainer.LJFF = c1538770q2K;
        AnnieXLiveDialog annieXLiveDialog2 = (AnnieXLiveDialog) aLambdaS915S0100000_31.l0;
        C1539460q3R c1539460q3R = new C1539460q3R(annieXLiveDialog2.mAnnieXLiveContext, annieXLiveDialog2.getLynxViewClient());
        ((AnnieXLiveDialog) aLambdaS915S0100000_31.l0).annieXLiveLynxViewClient = c1539460q3R;
        createPopupContainer.LJII = c1539460q3R;
        AnnieXLiveDialog annieXLiveDialog3 = (AnnieXLiveDialog) aLambdaS915S0100000_31.l0;
        C0W8E c0w8e = new C0W8E(annieXLiveDialog3.mAnnieXLiveContext, annieXLiveDialog3.getWebViewClient());
        ((AnnieXLiveDialog) aLambdaS915S0100000_31.l0).annieXLiveWebViewClient = c0w8e;
        createPopupContainer.LJI = c0w8e;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Map mapEmptyMap;
        List<String> listEmptyList;
        boolean zLIZIZ;
        C1560960qc7 c1560960qc7LIZ;
        C2060607vV c2060607vVLIZ;
        C2060607vV c2060607vVLIZ2;
        Map<String, GeckoClient> map;
        List<Object> list;
        InterfaceC1564370qhc init = (InterfaceC1564370qhc) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        C190B c190b = (C190B) aLambdaS915S0100000_31.l0;
        C0O44 c0o44 = c190b.LIZ;
        GeckoClient geckoClientLIZLLL = null;
        if (c0o44 != null && (map = c0o44.LIZ) != null) {
            for (Map.Entry<String, GeckoClient> entry : map.entrySet()) {
                GeckoClient value = entry.getValue();
                if (value != null) {
                    init.LIZLLL(entry.getKey(), value);
                }
                C0O44 c0o442 = c190b.LIZ;
                if (c0o442 == null) {
                    list = null;
                } else {
                    list = c0o442.LIZIZ;
                }
                init.LIZ(list);
            }
        }
        String strLIZ = AdGeckoUtils.LIZ();
        if (C1564380qhd.LIZ == null) {
            C19568511aS c19568511aS = C19568511aS.LIZ;
            C2060807vX c2060807vX = c19568511aS.get();
            if (c2060807vX == null || (c2060607vVLIZ2 = c2060807vX.LIZ()) == null || (listEmptyList = c2060607vVLIZ2.LIZ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            InterfaceC1561020qcD interfaceC1561020qcD = (InterfaceC1561020qcD) BDASdkServiceManager.Companion.getService(InterfaceC1561020qcD.class, null);
            if (interfaceC1561020qcD == null) {
                c1560960qc7LIZ = null;
            } else {
                C2060807vX c2060807vX2 = c19568511aS.get();
                if (c2060807vX2 != null && (c2060607vVLIZ = c2060807vX2.LIZ()) != null) {
                    zLIZIZ = c2060607vVLIZ.LIZIZ();
                } else {
                    zLIZIZ = true;
                }
                c1560960qc7LIZ = interfaceC1561020qcD.LIZ("mannor", new C1560990qcA(listEmptyList, zLIZIZ, true));
            }
            C1564380qhd.LIZ = c1560960qc7LIZ;
        }
        InterfaceC1561080qcJ interfaceC1561080qcJ = C1564380qhd.LIZ;
        if (interfaceC1561080qcJ != null) {
            geckoClientLIZLLL = interfaceC1561080qcJ.LIZLLL();
        }
        if (strLIZ.length() != 0 && geckoClientLIZLLL != null) {
            mapEmptyMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLIZ, geckoClientLIZLLL));
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        for (Map.Entry entry2 : mapEmptyMap.entrySet()) {
            GeckoClient geckoClient = (GeckoClient) entry2.getValue();
            if (geckoClient != null) {
                init.LIZLLL((String) entry2.getKey(), geckoClient);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Bundle bundle;
        C1535540px7 createPageContainer = (C1535540px7) obj;
        Intrinsics.checkNotNullParameter(createPageContainer, "$this$createPageContainer");
        AnnieXLiveContext annieXLiveContext = ((AnnieXLiveFragment) aLambdaS915S0100000_31.l0).mAnnieXLiveContext;
        if (annieXLiveContext != null && (bundle = annieXLiveContext.getBundle()) != null) {
            createPageContainer.LIZIZ(bundle);
        }
        FragmentActivity fragmentActivityRequireActivity = ((AnnieXLiveFragment) aLambdaS915S0100000_31.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        createPageContainer.LJ(fragmentActivityRequireActivity);
        createPageContainer.LIZ("webcast");
        FragmentActivity fragmentActivityRequireActivity2 = ((AnnieXLiveFragment) aLambdaS915S0100000_31.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity()");
        createPageContainer.LIZLLL(Activity.class, fragmentActivityRequireActivity2);
        createPageContainer.LIZLLL(HybridFragment.class, (AnnieXLiveFragment) aLambdaS915S0100000_31.l0);
        createPageContainer.LIZLLL(IInnerHybridFragment.class, (AnnieXLiveFragment) aLambdaS915S0100000_31.l0);
        AnnieXLiveFragment annieXLiveFragment = (AnnieXLiveFragment) aLambdaS915S0100000_31.l0;
        C1538770q2K c1538770q2K = new C1538770q2K(annieXLiveFragment.mAnnieXLiveContext, annieXLiveFragment.getContainerLifecycle());
        ((AnnieXLiveFragment) aLambdaS915S0100000_31.l0).annieXLiveLifeCycle = c1538770q2K;
        createPageContainer.LJFF = c1538770q2K;
        AnnieXLiveFragment annieXLiveFragment2 = (AnnieXLiveFragment) aLambdaS915S0100000_31.l0;
        C1539460q3R c1539460q3R = new C1539460q3R(annieXLiveFragment2.mAnnieXLiveContext, annieXLiveFragment2.getLynxViewClient());
        ((AnnieXLiveFragment) aLambdaS915S0100000_31.l0).annieXLiveLynxViewClient = c1539460q3R;
        createPageContainer.LJII = c1539460q3R;
        AnnieXLiveFragment annieXLiveFragment3 = (AnnieXLiveFragment) aLambdaS915S0100000_31.l0;
        C0W8E c0w8e = new C0W8E(annieXLiveFragment3.mAnnieXLiveContext, annieXLiveFragment3.getWebViewClient());
        ((AnnieXLiveFragment) aLambdaS915S0100000_31.l0).annieXLiveWebViewClient = c0w8e;
        createPageContainer.LJI = c0w8e;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<AdLynxContainerModel> adLynxContainerModel2;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (CommonAdDataBaseUtils.LJLIL(((C146D) aLambdaS915S0100000_31.l0).getAweme())) {
            return Boolean.FALSE;
        }
        Aweme aweme = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        boolean z = false;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adLynxContainerModel2 = awemeRawAdLIZIZ2.getAdLynxContainerModel()) != null) {
            Iterator<T> it2 = adLynxContainerModel2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((AdLynxContainerModel) next).getLynxType() == 3) {
                    if (next != null) {
                        return Boolean.TRUE;
                    }
                }
            }
        }
        Aweme aweme2 = ((C146D) aLambdaS915S0100000_31.l0).getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel()) != null) {
            Iterator<T> it3 = adLynxContainerModel.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next2 = it3.next();
                if (((AdLynxContainerModel) next2).getLynxType() == 1) {
                    if (next2 != null && ((Number) LightFeedbackRenderAb.LIZ.getValue()).intValue() == 0) {
                        z = true;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        AbsAdRouterHandler it = (AbsAdRouterHandler) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AdRouterTask adRouterTask = (AdRouterTask) aLambdaS915S0100000_31.l0;
        adRouterTask.getClass();
        C21426618mT.LIZ("ROUTER", "fallback");
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends AbsAdRouterHandler>) adRouterTask.LIZIZ, it);
        if (iIndexOf >= 0 && iIndexOf < adRouterTask.LIZIZ.size() - 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<AbsAdRouterHandler> it2 = adRouterTask.LIZIZ.subList(iIndexOf + 1, adRouterTask.LIZIZ.size()).iterator();
            while (true) {
                if (it2.hasNext()) {
                    AbsAdRouterHandler next = it2.next();
                    Context context = adRouterTask.LIZ;
                    next.getClass();
                    Intrinsics.checkNotNullParameter(context, "<set-?>");
                    next.LIZ = context;
                    C1554520qRj c1554520qRj = adRouterTask.LIZJ;
                    Intrinsics.checkNotNullParameter(c1554520qRj, "<set-?>");
                    next.LIZIZ = c1554520qRj;
                    if (next.canHandle()) {
                        boolean zLIZ = next.LIZ();
                        next.LJIIJ(zLIZ, adRouterTask.LIZJ);
                        if (next.LJII()) {
                            next.LIZJ = new ALambdaS915S0100000_31(adRouterTask, 162);
                        }
                        if (zLIZ) {
                            adRouterTask.LIZLLL = next;
                            adRouterTask.LIZ(jCurrentTimeMillis, "router_async_fallback");
                            C1565020qif.LIZ(adRouterTask.LIZJ, next.LJI());
                            break;
                        }
                    }
                } else if (it instanceof AbsAdRouterHandler) {
                    it.LIZIZ();
                    C1554520qRj params = adRouterTask.LIZJ;
                    Intrinsics.checkNotNullParameter(params, "params");
                    ThreadUtils.LIZIZ(new RunnableC1565060qij(params));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        BaseBundle baseBundle;
        String string;
        Object objCreateFailure;
        PoiBundle poiBundle;
        HashMap<String, String> map;
        String str;
        String str2;
        C1906430zbK it = (C1906430zbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = ((DitoParamsPlugin) aLambdaS915S0100000_31.l0).LJ().z.get("dito_argument");
        Object linkedHashMap = null;
        if (obj2 instanceof Bundle) {
            baseBundle = (BaseBundle) obj2;
        } else {
            baseBundle = null;
        }
        DitoParamsPlugin ditoParamsPlugin = (DitoParamsPlugin) aLambdaS915S0100000_31.l0;
        DitoViewModel ditoViewModelLJ = ditoParamsPlugin.LJ();
        ditoParamsPlugin.getClass();
        if (baseBundle == null || (string = baseBundle.getString("request_params")) == null) {
            string = "";
        }
        try {
            objCreateFailure = (Map) ditoViewModelLJ.n.fromJson(string, Map.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dit.plu.dit16", "pap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            try {
                Object obj3 = ditoViewModelLJ.z.get("poi_bundle");
                if (obj3 instanceof PoiBundle) {
                    poiBundle = (PoiBundle) obj3;
                } else {
                    poiBundle = null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("request_params", string);
                if (poiBundle != null) {
                    map = poiBundle.ugcMobParams;
                } else {
                    map = null;
                }
                jSONObject.put("ugc_mob_params", map);
                if (poiBundle != null) {
                    str = poiBundle.from;
                } else {
                    str = null;
                }
                jSONObject.put("enter_from", str);
                if (poiBundle != null) {
                    str2 = poiBundle.poiId;
                } else {
                    str2 = null;
                }
                jSONObject.put("poi_id", str2);
                ALog.e("DitoParamsPlugin", "DitoParamsPlugin parseParams failure, params: " + jSONObject, thM1869exceptionOrNullimpl);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dit.plu.dit16", "opapfai1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            linkedHashMap = objCreateFailure;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = ditoViewModelLJ.z;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        concurrentHashMap.put("request_params", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1909870zgs ditoParams = (C1909870zgs) obj;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin lynxTemplateDecodePlugin = (com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0;
        lynxTemplateDecodePlugin.e = ditoParams.LIZ;
        lynxTemplateDecodePlugin.f = lynxTemplateDecodePlugin.g.invoke();
        if (ABManager.getInstance().getIntValue(true, "poi_lynx_decode_policy", 31744, 0) != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0).e);
            sb.append(((com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0).f);
            String strRelease = StringBuilderCache.release(sb);
            Map<String, Integer> map = com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin.h;
            if (!map.containsKey(strRelease) || ((C1494310osc) LifeLynxOptExperiment.LIZIZ.getValue()).LIZ()) {
                com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin lynxTemplateDecodePlugin2 = (com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0;
                C1490680oml.LIZ(lynxTemplateDecodePlugin2.e, lynxTemplateDecodePlugin2.f, new ALambdaS915S0100000_31(lynxTemplateDecodePlugin2, 170));
                com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin lynxTemplateDecodePlugin3 = (com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin) aLambdaS915S0100000_31.l0;
                final String page = lynxTemplateDecodePlugin3.e;
                final String bizCode = lynxTemplateDecodePlugin3.f;
                final ALambdaS915S0100000_31 aLambdaS915S0100000_312 = new ALambdaS915S0100000_31(lynxTemplateDecodePlugin3, 171);
                Intrinsics.checkNotNullParameter(page, "page");
                Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0omg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FileLoadOptions fileLoadOptions;
                        List<String> listLIZJ = PoiDynamicComponentLynxOptExperiment.LIZJ(page, bizCode);
                        Function1<String, Boolean> function1 = aLambdaS915S0100000_312;
                        String page2 = page;
                        for (String str : listLIZJ) {
                            Unit unit = null;
                            templateBundleBuildOptions = null;
                            templateBundleBuildOptions = null;
                            TemplateBundleBuildOptions templateBundleBuildOptions = null;
                            if (str != null) {
                                try {
                                    ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                                    boolean zBooleanValue = function1.invoke(str).booleanValue();
                                    if (((C1494310osc) LifeLynxOptExperiment.LIZIZ.getValue()).LIZIZ()) {
                                        fileLoadOptions = new FileLoadOptions(true, true);
                                    } else {
                                        fileLoadOptions = new FileLoadOptions(false, false);
                                    }
                                    C1490650omi c1490650omi = C1490650omi.LIZLLL;
                                    Intrinsics.checkNotNullParameter(page2, "page");
                                    C1490660omj c1490660omjLIZIZ = C1490650omi.LIZLLL.LIZIZ(page2, null);
                                    if (c1490660omjLIZIZ != null && c1490660omjLIZIZ.LIZIZ() != null && c1490660omjLIZIZ.LIZ() != null) {
                                        templateBundleBuildOptions = new TemplateBundleBuildOptions(c1490660omjLIZIZ.LIZIZ().intValue(), c1490660omjLIZIZ.LIZ().booleanValue());
                                    }
                                    Cube.LIZJ(str, zBooleanValue, fileLoadOptions, templateBundleBuildOptions, true, 4);
                                    unit = Unit.INSTANCE;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dit.plu.LynxTemplateDecodePlugin$Companion$doDynamicComponentPreDecodeOrCodeCache$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            Result.m1866constructorimpl(unit);
                        }
                    }
                });
                map.put(strRelease, 0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0p3W] */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.1GHd] */
    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        TypedInput typedInput = (TypedInput) obj;
        SSERequestManager sSERequestManager = SSERequestManager.LIZ;
        Intrinsics.checkNotNull(typedInput);
        T element = ((Ref.ObjectRef) aLambdaS915S0100000_31.l0).element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        final C1501060p3V task = (C1501060p3V) element;
        sSERequestManager.getClass();
        Intrinsics.checkNotNullParameter(typedInput, "typedInput");
        Intrinsics.checkNotNullParameter(task, "task");
        InputStream inputStreamIn = typedInput.in();
        Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
        final BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStreamIn));
        final ?? r0 = new InterfaceC1501090p3Y() { // from class: X.0p3W
            @Override // X.InterfaceC1501090p3Y
            public final void LIZ() {
            }

            @Override // X.InterfaceC1501090p3Y
            public void onEvent(String str, String str2, String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                task.LJFF.add(data);
                C1501060p3V c1501060p3V = task;
                Iterator<InterfaceC1501050p3U> it = c1501060p3V.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c1501060p3V.LIZ, CollectionsKt___CollectionsKt.toMutableList((Collection) c1501060p3V.LJFF));
                }
            }
        };
        ?? r11 = new Object(bufferedSourceBuffer, r0) { // from class: X.1GHd
            public static final Options LIZLLL;
            public static final ByteString LJ;
            public final BufferedSource LIZ;
            public final InterfaceC1501090p3Y LIZIZ;
            public String LIZJ;

            static {
                Options.Companion companion = Options.Companion;
                ByteString.Companion companion2 = ByteString.Companion;
                LIZLLL = companion.of(companion2.encodeUtf8("\r\n"), companion2.encodeUtf8("\r"), companion2.encodeUtf8("\n"), companion2.encodeUtf8("data: "), companion2.encodeUtf8("data:"), companion2.encodeUtf8("data\r\n"), companion2.encodeUtf8("data\r"), companion2.encodeUtf8("data\n"), companion2.encodeUtf8("id: "), companion2.encodeUtf8("id:"), companion2.encodeUtf8("id\r\n"), companion2.encodeUtf8("id\r"), companion2.encodeUtf8("id\n"), companion2.encodeUtf8("event: "), companion2.encodeUtf8("event:"), companion2.encodeUtf8("event\r\n"), companion2.encodeUtf8("event\r"), companion2.encodeUtf8("event\n"), companion2.encodeUtf8("retry: "), companion2.encodeUtf8("retry:"));
                LJ = companion2.encodeUtf8("\r\n");
            }

            /* JADX WARN: Code restructure failed: missing block: B:59:0x00da, code lost:
            
                throw new java.lang.AssertionError();
             */
            /* JADX WARN: Code restructure failed: missing block: B:68:0x0007, code lost:
            
                continue;
             */
            /* JADX WARN: Removed duplicated region for block: B:85:0x00b9 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0096 A[SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ() throws java.io.EOFException {
                /*
                    Method dump skipped, instructions count: 219
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2333861GHd.LIZ():boolean");
            }

            {
                Intrinsics.checkNotNullParameter(bufferedSourceBuffer, "source");
                Intrinsics.checkNotNullParameter(r0, "callback");
                this.LIZ = bufferedSourceBuffer;
                this.LIZIZ = r0;
            }
        };
        try {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                while (r11.LIZ()) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SSERequestManager readStreamV2 processNextEvent,cost=");
                    sb.append(jElapsedRealtime2 - jElapsedRealtime);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                    jElapsedRealtime = jElapsedRealtime2;
                }
                task.LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.aistream.SSERequestManager", "readStreamV2", "java/lang/Exception", ProfileManager.VERSION);
                Disposable disposable = task.LIZJ;
                if (disposable != null && disposable.isDisposed()) {
                    IMLog2.LJIIJ(IMModuleTag.PETAI, "SSETask onFail job is disposed", null);
                } else {
                    Iterator<InterfaceC1501050p3U> it = task.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onError(task.LIZ, 2, e.getMessage());
                    }
                }
            }
            bufferedSourceBuffer.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            bufferedSourceBuffer.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0094 A[PHI: r3
      0x0094: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v1 java.lang.String), (r3v0 java.lang.String), (r3v0 java.lang.String) binds: [B:22:0x008a, B:23:0x008c, B:4:0x0026, B:6:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$32(kotlin.jvm.internal.ALambdaS915S0100000_31 r11, java.lang.Object r12) {
        /*
            com.bytedance.forest.model.Response r12 = (com.bytedance.forest.model.Response) r12
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.forest.model.ErrorInfo r0 = r12.getErrorInfo()
            int r0 = r0.getErrorCode()
            r1.append(r0)
            com.bytedance.forest.model.ErrorInfo r0 = r12.getErrorInfo()
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6 = 0
            byte[] r1 = r12.provideBytes()     // Catch: java.lang.Exception -> L78
            if (r1 == 0) goto L94
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L7a
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Exception -> L7a
            r5.<init>(r1, r0)     // Catch: java.lang.Exception -> L7a
            if (r5 == 0) goto L94
            if (r1 == 0) goto L54
            com.bytedance.android.anniex.worker.AnnieXJSWorkerManager r0 = com.bytedance.android.anniex.worker.AnnieXJSWorkerManager.LIZ
            X.0plf r2 = com.bytedance.android.anniex.worker.AnnieXJSWorkerManager.LIZIZ(r1)
            if (r2 == 0) goto L55
            boolean r1 = r2.LIZ
            r0 = 1
            if (r0 != r1) goto L55
            java.lang.Object r3 = r11.l0
            kotlin.jvm.functions.Function5 r3 = (kotlin.jvm.functions.Function5) r3
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            long r0 = r12.getVersion()
            java.lang.String r7 = java.lang.String.valueOf(r0)
            java.lang.String r8 = r2.LIZIZ
            r3.invoke(r4, r5, r6, r7, r8)
            goto Laf
        L54:
            r2 = r6
        L55:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "AnnieXJSWorkerManager"
            java.lang.String r0 = "js file md5 check failed"
            r9 = 0
            r3.e(r1, r0, r6, r6)
            java.lang.Object r7 = r11.l0
            kotlin.jvm.functions.Function5 r7 = (kotlin.jvm.functions.Function5) r7
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            java.lang.String r10 = "js file md5 check failed"
            long r0 = r12.getVersion()
            java.lang.String r11 = java.lang.String.valueOf(r0)
            if (r2 == 0) goto L73
            java.lang.String r6 = r2.LIZIZ
        L73:
            r12 = r6
            r7.invoke(r8, r9, r10, r11, r12)
            goto Laf
        L78:
            r5 = move-exception
            goto L7b
        L7a:
            r5 = move-exception
        L7b:
            java.lang.String r4 = "c.b.a.ann1.wo.AnnieXJSWorkerManager$fetchJSFromGecko$1"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.String r2 = r5.getMessage()
            if (r2 == 0) goto L94
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r1 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r0 = "AnnieXJSWorkerManager"
            r1.e(r0, r2, r6, r6)
            r3 = r2
        L94:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r2 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "AnnieXJSWorkerManager"
            java.lang.String r0 = "fetch js from gecko failed"
            r7 = 0
            r2.e(r1, r0, r6, r6)
            java.lang.Object r5 = r11.l0
            kotlin.jvm.functions.Function5 r5 = (kotlin.jvm.functions.Function5) r5
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r0 = "fetch js from gecko failed msg: "
            java.lang.String r8 = O.O.C(r0, r3)
            r9 = r7
            r10 = r7
            r5.invoke(r6, r7, r8, r9, r10)
        Laf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$32(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0094 A[PHI: r3
      0x0094: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v1 java.lang.String), (r3v0 java.lang.String), (r3v0 java.lang.String) binds: [B:22:0x008a, B:23:0x008c, B:4:0x0026, B:6:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$34(kotlin.jvm.internal.ALambdaS915S0100000_31 r11, java.lang.Object r12) {
        /*
            com.bytedance.forest.model.Response r12 = (com.bytedance.forest.model.Response) r12
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.forest.model.ErrorInfo r0 = r12.getErrorInfo()
            int r0 = r0.getErrorCode()
            r1.append(r0)
            com.bytedance.forest.model.ErrorInfo r0 = r12.getErrorInfo()
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6 = 0
            byte[] r1 = r12.provideBytes()     // Catch: java.lang.Exception -> L78
            if (r1 == 0) goto L94
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L7a
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Exception -> L7a
            r5.<init>(r1, r0)     // Catch: java.lang.Exception -> L7a
            if (r5 == 0) goto L94
            if (r1 == 0) goto L54
            com.bytedance.android.anniex.worker.AnnieXJSWorkerManager r0 = com.bytedance.android.anniex.worker.AnnieXJSWorkerManager.LIZ
            X.0plf r2 = com.bytedance.android.anniex.worker.AnnieXJSWorkerManager.LIZIZ(r1)
            if (r2 == 0) goto L55
            boolean r1 = r2.LIZ
            r0 = 1
            if (r0 != r1) goto L55
            java.lang.Object r3 = r11.l0
            kotlin.jvm.functions.Function5 r3 = (kotlin.jvm.functions.Function5) r3
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            long r0 = r12.getVersion()
            java.lang.String r7 = java.lang.String.valueOf(r0)
            java.lang.String r8 = r2.LIZIZ
            r3.invoke(r4, r5, r6, r7, r8)
            goto Laf
        L54:
            r2 = r6
        L55:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "AnnieXJSWorkerManager"
            java.lang.String r0 = "js file md5 check failed"
            r9 = 0
            r3.e(r1, r0, r6, r6)
            java.lang.Object r7 = r11.l0
            kotlin.jvm.functions.Function5 r7 = (kotlin.jvm.functions.Function5) r7
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            java.lang.String r10 = "js file md5 check failed"
            long r0 = r12.getVersion()
            java.lang.String r11 = java.lang.String.valueOf(r0)
            if (r2 == 0) goto L73
            java.lang.String r6 = r2.LIZIZ
        L73:
            r12 = r6
            r7.invoke(r8, r9, r10, r11, r12)
            goto Laf
        L78:
            r5 = move-exception
            goto L7b
        L7a:
            r5 = move-exception
        L7b:
            java.lang.String r4 = "c.b.a.ann1.wo.AnnieXJSWorkerManager$fetchJSFromGeckoV2$2"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.String r2 = r5.getMessage()
            if (r2 == 0) goto L94
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r1 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r0 = "AnnieXJSWorkerManager"
            r1.e(r0, r2, r6, r6)
            r3 = r2
        L94:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r2 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "AnnieXJSWorkerManager"
            java.lang.String r0 = "fetch js from gecko failed"
            r7 = 0
            r2.e(r1, r0, r6, r6)
            java.lang.Object r5 = r11.l0
            kotlin.jvm.functions.Function5 r5 = (kotlin.jvm.functions.Function5) r5
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r0 = "fetch js from gecko failed msg: "
            java.lang.String r8 = O.O.C(r0, r3)
            r9 = r7
            r10 = r7
            r5.invoke(r6, r7, r8, r9, r10)
        Laf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$34(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Object objCreateFailure;
        boolean zM1873isSuccessimpl;
        String name;
        File file = (File) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS915S0100000_31.l0;
        boolean z = booleanRef.element;
        String[] strArr = GeckoFileSystem.LIZ;
        try {
            name = file.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.GeckoFileSystem", "deleteSingleFile", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(name, ".gkfsf", false, 2, null)) {
            zM1873isSuccessimpl = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            booleanRef.element = zM1873isSuccessimpl & z;
            return Unit.INSTANCE;
        }
        if (GeckoFileSystem.LIZJ.get()) {
            if (file.exists()) {
                boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                if (zCom_ss_android_ugc_aweme_lancet_FileLancet_delete) {
                    objCreateFailure = Boolean.valueOf(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1561060qcH c1561060qcH = GeckoFileSystem.LJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delete ");
                        sb.append(file);
                        sb.append(" failed, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        C1561060qcH.LIZLLL(c1561060qcH, "GeckoFileSystem", StringBuilderCache.release(sb), c1561060qcH.LIZ.incrementAndGet(), false, 24);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        ((Boolean) objCreateFailure).booleanValue();
                        C1561060qcH c1561060qcH2 = GeckoFileSystem.LJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("delete ");
                        sb2.append(file);
                        sb2.append(" success");
                        C1561060qcH.LIZ(c1561060qcH2, "GeckoFileSystem", StringBuilderCache.release(sb2), c1561060qcH2.LIZ.incrementAndGet(), false, 8);
                    }
                    zM1873isSuccessimpl = Result.m1873isSuccessimpl(objCreateFailure);
                    booleanRef.element = zM1873isSuccessimpl & z;
                    return Unit.INSTANCE;
                }
                throw new IOException("invoke delete() return false");
            }
            throw new IOException("file not exists");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("try to delete gkfs file:");
        sb3.append(file);
        sb3.append(" without init");
        throw new RuntimeException(StringBuilderCache.release(sb3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            byte[] bArrProvideBytes = response.provideBytes();
            if (bArrProvideBytes != null && bArrProvideBytes.length != 0) {
                ((LynxResourceCallback) aLambdaS915S0100000_31.l0).onResponse(LynxResourceResponse.success(bArrProvideBytes));
                BulletLogger.INSTANCE.printLog("Forest get external js resource success", LogLevel.I, "XLynxKit ForestExternalJSProvider");
            } else {
                LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aLambdaS915S0100000_31.l0;
                LynxResourceResponse lynxResourceResponseFailed = LynxResourceResponse.failed(-1, new Error("Bytes is empty"));
                Intrinsics.checkNotNull(lynxResourceResponseFailed, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
                lynxResourceCallback.onResponse(lynxResourceResponseFailed);
                BulletLogger.INSTANCE.printLog("Forest get external js resource failed: bytes is empty", LogLevel.E, "XLynxKit ForestExternalJSProvider");
            }
        } else {
            LynxResourceCallback lynxResourceCallback2 = (LynxResourceCallback) aLambdaS915S0100000_31.l0;
            LynxResourceResponse lynxResourceResponseFailed2 = LynxResourceResponse.failed(-1, new IllegalStateException(response.getErrorInfo().toString()));
            Intrinsics.checkNotNull(lynxResourceResponseFailed2, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
            lynxResourceCallback2.onResponse(lynxResourceResponseFailed2);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Forest get external js resource failed: ");
            sb.append(response.getErrorInfo());
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.E, "XLynxKit ForestExternalJSProvider");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Object objCreateFailure;
        int length;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
            try {
                byte[] bArrProvideBytes = response.provideBytes();
                if (bArrProvideBytes != null) {
                    length = bArrProvideBytes.length;
                } else {
                    length = -1;
                }
                objCreateFailure = null;
                if (length > 0) {
                    if (callback != null) {
                        callback.onSuccess(bArrProvideBytes);
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else if (callback != null) {
                    callback.onFailed("template load error, bytes is empty");
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.res2.for2.ForestTemplateProvider$loadTemplate$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            AbsTemplateProvider.Callback callback2 = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && callback2 != null) {
                callback2.onFailed("template load error, " + thM1869exceptionOrNullimpl.getMessage());
            }
        } else {
            AbsTemplateProvider.Callback callback3 = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
            if (callback3 != null) {
                callback3.onFailed("template load error, " + response.getErrorInfo());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        Object objCreateFailure;
        int length;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
            try {
                byte[] bArrProvideBytes = response.provideBytes();
                if (bArrProvideBytes != null) {
                    length = bArrProvideBytes.length;
                } else {
                    length = -1;
                }
                objCreateFailure = null;
                if (length > 0) {
                    if (callback != null) {
                        callback.onSuccess(bArrProvideBytes);
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else if (callback != null) {
                    callback.onFailed("template load error, bytes is empty");
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.res2.for2.GlobalForestTemplateProvider$loadTemplate$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            AbsTemplateProvider.Callback callback2 = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && callback2 != null) {
                callback2.onFailed("template load error, " + thM1869exceptionOrNullimpl.getMessage());
            }
        } else {
            AbsTemplateProvider.Callback callback3 = (AbsTemplateProvider.Callback) aLambdaS915S0100000_31.l0;
            if (callback3 != null) {
                callback3.onFailed("template load error, " + response.getErrorInfo());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        C1557280qWB response = (C1557280qWB) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        WebView webView = ((FlexibleSecStrategy) aLambdaS915S0100000_31.l0).LJII.get();
        if (webView == null) {
            return Boolean.TRUE;
        }
        if (!response.LIZIZ) {
            InterfaceC1524250peu interfaceC1524250peu = ((FlexibleSecStrategy) aLambdaS915S0100000_31.l0).LJFF;
            if (interfaceC1524250peu != null) {
                interfaceC1524250peu.LIZ(webView, response);
            }
            return Boolean.TRUE;
        }
        String url = response.LIZ;
        FlexibleSecStrategy flexibleSecStrategy = (FlexibleSecStrategy) aLambdaS915S0100000_31.l0;
        Intrinsics.checkNotNull(url);
        flexibleSecStrategy.LJI(url, response);
        boolean z = false;
        if (response.LIZLLL) {
            FlexibleSecStrategy flexibleSecStrategy2 = (FlexibleSecStrategy) aLambdaS915S0100000_31.l0;
            int i = response.LIZJ;
            flexibleSecStrategy2.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            if (flexibleSecStrategy2.LIZLLL(url, flexibleSecStrategy2.LIZIZ) == 0) {
                C959750ayQ c959750ayQ = flexibleSecStrategy2.LIZ;
                if (c959750ayQ.LIZIZ && c959750ayQ.LIZJ <= i) {
                    webView.stopLoading();
                    FlexibleSecStrategy flexibleSecStrategy3 = (FlexibleSecStrategy) aLambdaS915S0100000_31.l0;
                    String str = flexibleSecStrategy3.LIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, C1571470qt4.LIZ(url, response.LIZJ, "", str, "flexible_sec_strategy", flexibleSecStrategy3.LJIIIIZZ.LIZ(str, url)));
                    z = true;
                }
            }
        }
        response.LIZLLL = z;
        InterfaceC1524250peu interfaceC1524250peu2 = ((FlexibleSecStrategy) aLambdaS915S0100000_31.l0).LJFF;
        if (interfaceC1524250peu2 != null) {
            interfaceC1524250peu2.LIZ(webView, response);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS915S0100000_31(com.lynx.tasm.resourceprovider.LynxResourceCallback lynxResourceCallback, com.lynx.tasm.resourceprovider.LynxResourceCallback<byte[]> lynxResourceCallback2) {
        super(1);
        this.$t = lynxResourceCallback2;
        this.l0 = lynxResourceCallback;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS915S0100000_31 aLambdaS915S0100000_31, Object obj) {
        long jLongValue;
        String logExtra;
        String openUrl;
        String webUrl;
        String webTitle;
        String downloadUrl;
        String packageName;
        String appName;
        String type;
        int systemOrigin;
        AwemeRawAd awemeRawAdLIZIZ;
        UrlModel clickTrackUrlList;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        AwemeRawAd awemeRawAdLIZIZ6;
        AwemeRawAd awemeRawAdLIZIZ7;
        AwemeRawAd awemeRawAdLIZIZ8;
        AwemeRawAd awemeRawAdLIZIZ9;
        AwemeRawAd awemeRawAdLIZIZ10;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ11;
        AwemeRawAd awemeRawAdLIZIZ12;
        Long creativeId;
        C1556550qV0 fill = (C1556550qV0) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        Aweme aweme = (Aweme) aLambdaS915S0100000_31.l0;
        fill.LJIIL = aweme;
        long jLongValue2 = 0;
        if (aweme != null && (awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ12.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        fill.LIZ = jLongValue;
        Aweme aweme2 = (Aweme) aLambdaS915S0100000_31.l0;
        List<String> urlList = null;
        if (aweme2 != null && (awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            logExtra = awemeRawAdLIZIZ11.getLogExtra();
        } else {
            logExtra = null;
        }
        fill.LIZIZ = logExtra;
        Aweme aweme3 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme3 != null && (awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (groupId = awemeRawAdLIZIZ10.getGroupId()) != null) {
            jLongValue2 = groupId.longValue();
        }
        fill.LIZJ = jLongValue2;
        Aweme aweme4 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme4 != null && (awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
            openUrl = awemeRawAdLIZIZ9.getOpenUrl();
        } else {
            openUrl = null;
        }
        fill.LIZLLL = openUrl;
        Aweme aweme5 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme5 != null && (awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
            webUrl = awemeRawAdLIZIZ8.getWebUrl();
        } else {
            webUrl = null;
        }
        fill.LJ = webUrl;
        Aweme aweme6 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme6 != null && (awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
            webTitle = awemeRawAdLIZIZ7.getWebTitle();
        } else {
            webTitle = null;
        }
        fill.LJFF = webTitle;
        Aweme aweme7 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme7 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null) {
            downloadUrl = awemeRawAdLIZIZ6.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        fill.LJI = downloadUrl;
        Aweme aweme8 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme8 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme8)) != null) {
            packageName = awemeRawAdLIZIZ5.getPackageName();
        } else {
            packageName = null;
        }
        fill.LJII = packageName;
        Aweme aweme9 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme9 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme9)) != null) {
            appName = awemeRawAdLIZIZ4.getAppName();
        } else {
            appName = null;
        }
        fill.LJIIIIZZ = appName;
        Aweme aweme10 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme10 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme10)) != null) {
            type = awemeRawAdLIZIZ3.getType();
        } else {
            type = null;
        }
        fill.LJIIIZ = type;
        Aweme aweme11 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme11 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme11)) != null) {
            systemOrigin = awemeRawAdLIZIZ2.getSystemOrigin();
        } else {
            systemOrigin = 0;
        }
        fill.LJIIJ = systemOrigin;
        Aweme aweme12 = (Aweme) aLambdaS915S0100000_31.l0;
        if (aweme12 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme12)) != null && (clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList()) != null) {
            urlList = clickTrackUrlList.getUrlList();
        }
        fill.LJIIJJI = urlList;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$54(kotlin.jvm.internal.ALambdaS915S0100000_31 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS915S0100000_31.invoke$54(kotlin.jvm.internal.ALambdaS915S0100000_31, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(AnnieXLiveFragment annieXLiveFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = annieXLiveFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS915S0100000_31(C190B c190b, int i) {
        super(1);
        this.$t = i;
        this.l0 = c190b;
    }
}
