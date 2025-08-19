package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import O.O;
import X.AnonymousClass1517;
import X.C0WDG;
import X.C1127540fL3;
import X.C1147940frx;
import X.C1147990fs2;
import X.C1154750g2w;
import X.C1155410g40;
import X.C1156380g5Z;
import X.C1156450g5g;
import X.C1157360g79;
import X.C1158780g9R;
import X.C1158790g9S;
import X.C1158810g9U;
import X.C1158850g9Y;
import X.C1158880g9b;
import X.C1158890g9c;
import X.C1159010g9o;
import X.C1159270gAE;
import X.C1159460gAX;
import X.C1159470gAY;
import X.C1159480gAZ;
import X.C1159490gAa;
import X.C1159570gAi;
import X.C1159580gAj;
import X.C1159590gAk;
import X.C1160410gC4;
import X.C1160510gCE;
import X.C1161180gDJ;
import X.C1529350pn8;
import X.C199997136y;
import X.C818870Vxa;
import X.InterfaceC1095680eVf;
import X.InterfaceC1109490erw;
import X.InterfaceC1151450fxc;
import X.InterfaceC1153250g0W;
import X.InterfaceC1156500g5l;
import X.InterfaceC1158620g9B;
import X.InterfaceC1158630g9C;
import X.InterfaceC1158650g9E;
import X.InterfaceC1158710g9K;
import X.InterfaceC1159350gAM;
import X.InterfaceC1159380gAP;
import X.InterfaceC1159390gAQ;
import X.InterfaceC1159400gAR;
import X.InterfaceC1159510gAc;
import X.InterfaceC1159520gAd;
import X.InterfaceC1159600gAl;
import X.InterfaceC1159610gAm;
import X.InterfaceC1159620gAn;
import X.InterfaceC1159630gAo;
import X.InterfaceC1159680gAt;
import X.InterfaceC1159860gBB;
import X.InterfaceC1159870gBC;
import X.InterfaceC1159890gBE;
import X.InterfaceC1159910gBG;
import X.InterfaceC1159940gBJ;
import X.InterfaceC1160030gBS;
import X.InterfaceC1160040gBT;
import X.InterfaceC1160050gBU;
import X.InterfaceC1161840gEN;
import X.InterfaceC1254380idd;
import X.InterfaceC1566080qkN;
import X.InterfaceC779850Ubk;
import X.InterfaceC968180bC1;
import Y.ACallableS406S0100000_19;
import Y.AConsumerS106S0100000_19;
import Y.AConsumerS112S0100000_25;
import Y.AObjectS504S0100000_25;
import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.FetchError;
import com.bytedance.android.monitorV2.webview.HybridMonitorDefault;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bdinstall.Level;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.bdlocation.business.BDShakeHelper;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation_impl.shake.ShakeUploadCallback;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.TTDispatchResult;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.OpenStatusCallback;
import com.bytedance.router.RouteManager;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCacheDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.model.PluginState;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.INotificationCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyABTestKeyConfigure;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogActionExecutorConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeSensorConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogPrecisionFuseConfig;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.model.AppInfo;
import com.bytedance.ug.sdk.luckydog.api.model.MonitorEvent;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest;
import com.bytedance.ug.sdk.luckydog.api.window.INotificationRequest;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatReportADLogResultCallback;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckydog.service.model.LuckyCatXReportADLogParams;
import com.bytedance.ug.sdk.luckydog.tokenunion.model.TokenUnionConfig;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.bytedance.unitm.api.IThermalStatusListener;
import com.bytedance.unitm.core.UniteThermal;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.drill.IPublishDrillService;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.BooleanLockOpt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_api.settings.UgTaskPageData;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.CampaignShakeServiceImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyCatAppDownloadImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyCatShareConfig;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogTrigger;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckySdkInitAB;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckySdkInterceptOpt;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.config.AwemeCalendarManagerConfig;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.diff.depend.LuckyHostDependDefaultImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.settings.LuckyDogDialogOptAB;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.settings.LuckyDogParseOptimizerAB;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.AnrMonitorLuckyDogOpt;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.LuckyDogInitLockOpt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi;
import com.ss.android.ugc.aweme.goldbooster_api.experiment.IncentivePopupExperiment;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillServiceImpl;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import com.ss.android.ugc.aweme.memory.INativeMemoryCollectService;
import com.ss.android.ugc.aweme.memory.NativeMemoryCollectServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskExecutor;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyDogServiceProviderImpl implements ILuckyDogServiceProvider, AppLifecycleCallback {
    public static volatile LuckyDogServiceProviderImpl f;
    public volatile boolean b;
    public final String a = "LuckyDogServiceProviderImpl";
    public final Object c = new Object();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(159));

    public static LuckyDogServiceProviderImpl LJIILL() {
        if (f == null) {
            synchronized (LuckyDogServiceProviderImpl.class) {
                if (f == null) {
                    f = new LuckyDogServiceProviderImpl();
                }
            }
        }
        return f;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final boolean isInitialized() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final boolean LJIIJ() {
        return this.d.get();
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void agreePrivacyPolicy() {
        C1147990fs2.LIZLLL("DeepLinkPendingUtils", "agreePrivacyPolicy() called");
    }

    public static ILuckyDogServiceProvider LJIILJJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILuckyDogServiceProvider.class, false);
        if (serviceFromMap != null) {
            return (ILuckyDogServiceProvider) serviceFromMap;
        }
        return LJIILL();
    }

    public final boolean LJIJJ() {
        return Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread());
    }

    public LuckyDogServiceProviderImpl() {
        C1147990fs2.LIZLLL("LuckyDogServiceProviderImpl", "init() 注册eventBus");
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJ() {
        C1127540fL3.a.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1147990fs2.LIZLLL("AwemeLuckyDogPendantManager", "tryInitPendant() 为抖音，直接return");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIIJJI() {
        boolean z;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "fix_global_props_issue");
        if ((objLJIIJ instanceof Boolean) && ((Boolean) objLJIIJ).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initBulletService shouldFixGpIssue");
        sb.append(z);
        C1160410gC4.LIZJ("LuckyCatSDK", StringBuilderCache.release(sb));
        if (z) {
            if (!C0WDG.LIZ.LIZIZ) {
                C1160410gC4.LIZJ("LuckyCatManager", "initBulletService failed sdk is not init");
                return;
            }
            ILuckyCatBulletApi iLuckyCatBulletApiLIZ = C1155410g40.b.LIZ();
            if (iLuckyCatBulletApiLIZ == null) {
                return;
            }
            iLuckyCatBulletApiLIZ.initBulletServices();
        }
    }

    public final void LJIIZILJ() {
        C1147990fs2.LIZLLL(this.a, "handleDeviceId() called;");
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
        if (!TextUtils.isEmpty(strTryGetDeviceId)) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleDeviceId() 通知onDeviceIdUpdate did = ");
            sb.append(strTryGetDeviceId);
            C1147990fs2.LIZLLL(str, StringBuilderCache.release(sb));
            C1157360g79.LIZ().onDeviceIdUpdate(strTryGetDeviceId);
            return;
        }
        deviceidManager.getDiviceIdChangedOb().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS909S0100000_25(this, 48), 112));
    }

    public final void LJIJI() {
        C1147990fs2.LIZLLL(this.a, "handleSDKEvent() called;");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!((MainTabPreferences) HomeSpManager.getSP(appContextManager.getApplicationContext(), MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true)) {
            C1147990fs2.LIZLLL(this.a, "handleSDKEvent() 已经同意隐私弹窗了，直接调用");
            LuckyDogSDK.onPrivacyOk();
            if (!LuckySdkInitAB.LIZ(64)) {
                Oaid.instance(appContextManager.getApplicationContext()).LIZJ();
            }
        } else {
            final C1158810g9U c1158810g9U = new C1158810g9U();
            if (!C1158810g9U.LIZIZ()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PolicyDialogObserver_init");
                transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.aweme_luckydog_impl.PolicyDialogObserver$init$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppMonitor appMonitor = AppMonitor.INSTANCE;
                        Activity currentActivity = appMonitor.getCurrentActivity();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the activity is ");
                        sb.append(appMonitor.getCurrentActivity());
                        C1147990fs2.LIZ("PolicyDialogObserver", StringBuilderCache.release(sb));
                        if (currentActivity != null) {
                            c1158810g9U.getClass();
                            C1158810g9U.LIZ(currentActivity);
                        } else {
                            appMonitor.getActivityResumedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(c1158810g9U, 49), 28));
                        }
                    }
                });
            }
        }
        AccountProxyService.get().addLoginOrLogoutListener((IAccountService.ILoginOrLogoutListener) this.e.getValue());
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJI() {
        if (LuckySdkInitAB.LIZ(64) && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Oaid.instance(AppContextManager.INSTANCE.getApplicationContext()).LIZJ();
        }
        if (LuckySdkInitAB.LIZ(2)) {
            LuckyDogSDK.onAppLaunched();
        }
        C1147990fs2.LIZLLL(this.a, "onBootFinish() 首刷之后  LuckyServiceSDK.onFeedLoadFinish()");
        C1158780g9R c1158780g9R = C1147940frx.LIZ;
        C1154750g2w c1154750g2w = C0WDG.LIZ;
        c1154750g2w.LJIIIIZZ = true;
        C1155410g40.b.onFeedLoadFinish();
        C1156450g5g.LIZIZ(new InterfaceC1156500g5l() { // from class: X.0g5k
            @Override // X.InterfaceC1156500g5l
            public final void LIZ(C1156440g5f c1156440g5f) {
                C1156450g5g.LIZJ(new AObjectS504S0100000_25(c1156440g5f, 0));
            }
        });
        Object objLJIIJ = C818870Vxa.LIZ.LJIIJ("container_config", "fmp_optimize_config", "load_game_engine_type");
        if ((objLJIIJ instanceof Integer) && ((Integer) objLJIIJ).intValue() == 2 && !c1154750g2w.LJIIIZ) {
            try {
                C1160410gC4.LIZJ("LuckyCatManager", "GoldenFinger init, type = 2");
                C1529350pn8.LIZ.LIZIZ(LuckyCatConfigManager.getInstance().getApplication(), C1154750g2w.LIZIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatManager", "ofelofin1", "java/lang/Exception", ProfileManager.VERSION);
                C1160410gC4.LIZIZ("LuckyCatManager", O.C("GoldenFinger init onFeedLoadFinish", e.getMessage()));
                C1156380g5Z.onAppLogEvent("luckycat_golden_error", new JSONObject());
            }
            c1154750g2w.LJIIIZ = true;
        }
        LuckyDogSDK.onFeedLoadFinish();
        if (((Boolean) AnrMonitorLuckyDogOpt.LIZ.getValue()).booleanValue()) {
            AnrManager.getInstance().registerListener(new AnrListener() { // from class: X.0g9l
                @Override // com.bytedance.sysoptimizer.anr.AnrListener
                public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) throws JSONException {
                    String str = this.a.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AnrManager isAnr=");
                    sb.append(z);
                    sb.append(",anrLevel=");
                    sb.append(i);
                    C1147990fs2.LIZLLL(str, StringBuilderCache.release(sb));
                    if (z && i >= 2) {
                        LuckyDogSDK.onActivityDegrade("anr");
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LIZLLL(boolean z) {
        this.d.set(z);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onActivityDestroyed(Activity activity) {
        C1147990fs2.LIZLLL(this.a, "onActivityDestroyed");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityBackground(Activity activity) {
        C1147990fs2.LIZLLL(this.a, "onEnterActivityBackground");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityForeground(Activity activity) {
        C1147990fs2.LIZLLL(this.a, "onEnterActivityForeground");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        C1147990fs2.LIZLLL(this.a, "onEnterBackground");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        C1147990fs2.LIZLLL(this.a, "onEnterForeground");
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJII(final Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Runnable runnable = new Runnable() { // from class: X.0Ubi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (BooleanLockOpt.LIZIZ()) {
                    Object obj = this.a.c;
                    LuckyDogServiceProviderImpl luckyDogServiceProviderImpl = this.a;
                    final Function1<Boolean, Unit> function1 = result;
                    synchronized (obj) {
                        String str = luckyDogServiceProviderImpl.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("synchronized(lock) call ensureInitAndPluginLoadedAsync, has init");
                        sb.append(luckyDogServiceProviderImpl.b);
                        ALog.i(str, StringBuilderCache.release(sb));
                        if (luckyDogServiceProviderImpl.b) {
                            function1.invoke(Boolean.TRUE);
                        } else {
                            luckyDogServiceProviderImpl.LJIILLIIL(new InterfaceC779850Ubk() { // from class: X.0UN9
                                @Override // X.InterfaceC779850Ubk
                                public final void onFailed() {
                                    function1.invoke(Boolean.FALSE);
                                }

                                @Override // X.InterfaceC779850Ubk
                                public final void onSuccess() {
                                    function1.invoke(Boolean.TRUE);
                                }
                            });
                        }
                    }
                    return;
                }
                Boolean boolValueOf = Boolean.valueOf(this.a.b);
                LuckyDogServiceProviderImpl luckyDogServiceProviderImpl2 = this.a;
                final Function1<Boolean, Unit> function12 = result;
                synchronized (boolValueOf) {
                    String str2 = luckyDogServiceProviderImpl2.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("synchronized(mHasInit) call ensureInitAndPluginLoadedAsync, has init");
                    sb2.append(luckyDogServiceProviderImpl2.b);
                    ALog.i(str2, StringBuilderCache.release(sb2));
                    if (luckyDogServiceProviderImpl2.b) {
                        function12.invoke(Boolean.TRUE);
                    } else {
                        luckyDogServiceProviderImpl2.LJIILLIIL(new InterfaceC779850Ubk() { // from class: X.0UNA
                            @Override // X.InterfaceC779850Ubk
                            public final void onFailed() {
                                function12.invoke(Boolean.FALSE);
                            }

                            @Override // X.InterfaceC779850Ubk
                            public final void onSuccess() {
                                function12.invoke(Boolean.TRUE);
                            }
                        });
                    }
                }
            }
        };
        if (LJIJJ()) {
            Task.callInBackground(new ACallableS406S0100000_19(runnable, 19));
        } else {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIIIIZZ(final InterfaceC779850Ubk luckyDogCallback) {
        Intrinsics.checkNotNullParameter(luckyDogCallback, "luckyDogCallback");
        Runnable runnable = new Runnable() { // from class: X.0Ubj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (BooleanLockOpt.LIZIZ()) {
                    Object obj = this.a.c;
                    LuckyDogServiceProviderImpl luckyDogServiceProviderImpl = this.a;
                    InterfaceC779850Ubk interfaceC779850Ubk = luckyDogCallback;
                    synchronized (obj) {
                        String str = luckyDogServiceProviderImpl.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("synchronized(lock) call ensureInitAndPluginLoadedAsync luckyDogCallback, has init: ");
                        sb.append(luckyDogServiceProviderImpl.b);
                        ALog.i(str, StringBuilderCache.release(sb));
                        if (!luckyDogServiceProviderImpl.b) {
                            luckyDogServiceProviderImpl.LJIILLIIL(interfaceC779850Ubk);
                        } else {
                            interfaceC779850Ubk.onSuccess();
                        }
                    }
                    return;
                }
                Boolean boolValueOf = Boolean.valueOf(this.a.b);
                LuckyDogServiceProviderImpl luckyDogServiceProviderImpl2 = this.a;
                InterfaceC779850Ubk interfaceC779850Ubk2 = luckyDogCallback;
                synchronized (boolValueOf) {
                    String str2 = luckyDogServiceProviderImpl2.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("synchronized(mHasInit) call ensureInitAndPluginLoadedAsync luckyDogCallback, has init: ");
                    sb2.append(luckyDogServiceProviderImpl2.b);
                    ALog.i(str2, StringBuilderCache.release(sb2));
                    if (!luckyDogServiceProviderImpl2.b) {
                        luckyDogServiceProviderImpl2.LJIILLIIL(interfaceC779850Ubk2);
                    } else {
                        interfaceC779850Ubk2.onSuccess();
                    }
                }
            }
        };
        if (LJIJJ()) {
            Task.callInBackground(new ACallableS406S0100000_19(runnable, 18));
        } else {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final boolean LJIIIZ(ScanResult scanResult) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        C1158890g9c c1158890g9c = C1159590gAk.LIZ;
        synchronized (c1158890g9c) {
            zLIZ = c1158890g9c.LIZ(scanResult);
        }
        return zLIZ;
    }

    @Subscribe
    public final void onBasicModeChanged(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBasicModeChanged, event.status=");
        sb.append(event.getStatus());
        C1147990fs2.LIZ(str, StringBuilderCache.release(sb));
        C1157360g79.LIZ().onBasicModeRefresh(event.getStatus());
    }

    @Subscribe
    public final void onBindEvent(IBindService.BindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindEvent, event.isSuccessful=");
        sb.append(event.isSuccessful);
        C1147990fs2.LIZ(str, StringBuilderCache.release(sb));
        if (event.isSuccessful) {
            C1157360g79.LIZ().onAccountBindUpdate();
        }
    }

    @Subscribe
    public final void onModifyMobileEvent(IBindService.ModifyMobileEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onModifyMobileEvent, event.isSuccessful=");
        sb.append(event.isSuccessful);
        C1147990fs2.LIZ(str, StringBuilderCache.release(sb));
        if (event.isSuccessful) {
            C1157360g79.LIZ().onAccountBindUpdate();
        }
    }

    @Subscribe
    public final void onTeenModeChange(TeenageModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTeenModeChange, event.status=");
        sb.append(event.getStatus());
        C1147990fs2.LIZ(str, StringBuilderCache.release(sb));
        C1157360g79.LIZ().onTeenModeRefresh(event.getStatus());
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void updateAppSettings(final JSONObject settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        C1147990fs2.LIZLLL(this.a, "updateAppSettings() called;");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1147990fs2.LIZLLL(this.a, "updateAppSettings() 为主线程，开启子线程调用");
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0g8F
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1147990fs2.LIZLLL(this.a.a, "updateAppSettings() 为主线程，执行子线程进行调用");
                    C1157360g79.LIZ().updateSettings(settings);
                }
            });
        } else {
            C1147990fs2.LIZLLL(this.a, "updateAppSettings() 为子线程，直接调用");
            C1157360g79.LIZ().updateSettings(settings);
        }
    }

    public final void LJIILLIIL(InterfaceC779850Ubk interfaceC779850Ubk) {
        if (BooleanLockOpt.LIZIZ()) {
            synchronized (this.c) {
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ != null) {
                    iGoldBoosterServiceLIZ.tryInit();
                }
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                LJIILIIL(application, interfaceC779850Ubk, "ensureInit");
            }
            return;
        }
        synchronized (Boolean.valueOf(this.b)) {
            IGoldBoosterService iGoldBoosterServiceLIZ2 = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ2 != null) {
                iGoldBoosterServiceLIZ2.tryInit();
            }
            Application application2 = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
            LJIILIIL(application2, interfaceC779850Ubk, "ensureInit");
        }
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final BulletContainerView LIZJ(Context context) {
        KeyEvent.Callback realView;
        KeyEvent.Callback realView2;
        KeyEvent.Callback realView3;
        KeyEvent.Callback realView4;
        Intrinsics.checkNotNullParameter(context, "context");
        BulletContainerView bulletContainerView = null;
        if (BooleanLockOpt.LIZIZ()) {
            C1147990fs2.LIZLLL(this.a, "getBulletContainerView() synchronized(lock)");
            synchronized (this.c) {
                if (this.b) {
                    ILuckyLynxView luckyLynxView = C1157360g79.LIZIZ().getLuckyLynxView(context);
                    if (luckyLynxView != null) {
                        realView4 = luckyLynxView.getRealView();
                    } else {
                        realView4 = null;
                    }
                    if (realView4 instanceof BulletContainerView) {
                        bulletContainerView = (BulletContainerView) realView4;
                    }
                } else {
                    Application application = ApplicationHolder.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    LJIILIIL(application, null, "getBulletContainerView");
                    ILuckyLynxView luckyLynxView2 = C1157360g79.LIZIZ().getLuckyLynxView(context);
                    if (luckyLynxView2 != null) {
                        realView3 = luckyLynxView2.getRealView();
                    } else {
                        realView3 = null;
                    }
                    if (realView3 instanceof BulletContainerView) {
                        bulletContainerView = (BulletContainerView) realView3;
                    }
                }
            }
            return bulletContainerView;
        }
        synchronized (Boolean.valueOf(this.b)) {
            C1147990fs2.LIZLLL(this.a, "getBulletContainerView() synchronized(mHasInit)");
            if (this.b) {
                ILuckyLynxView luckyLynxView3 = C1157360g79.LIZIZ().getLuckyLynxView(context);
                if (luckyLynxView3 != null) {
                    realView2 = luckyLynxView3.getRealView();
                } else {
                    realView2 = null;
                }
                if (realView2 instanceof BulletContainerView) {
                    bulletContainerView = (BulletContainerView) realView2;
                }
            } else {
                Application application2 = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
                LJIILIIL(application2, null, "getBulletContainerView");
                ILuckyLynxView luckyLynxView4 = C1157360g79.LIZIZ().getLuckyLynxView(context);
                if (luckyLynxView4 != null) {
                    realView = luckyLynxView4.getRealView();
                } else {
                    realView = null;
                }
                if (realView instanceof BulletContainerView) {
                    bulletContainerView = (BulletContainerView) realView;
                }
            }
        }
        return bulletContainerView;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIIL(Context context, Function1<? super BulletContainerView, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJII(new ALambdaS242S0300000_19((Function1) callback, (Function1<? super BulletContainerView, Unit>) context, (Context) this, (LuckyDogServiceProviderImpl) 15));
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJFF(String activityId, String tabId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activityId);
        sb.append(" -> ");
        sb.append(tabId);
        ALog.i("TabFragmentHelper", StringBuilderCache.release(sb));
        C1159270gAE.LIZLLL.put(activityId, tabId);
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LIZIZ(int i, int i2, int i3) {
        C1159270gAE.LIZ = i;
        C1159270gAE.LIZIZ = i2;
        C1159270gAE.LIZJ = i3;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LJIILIIL(Application application, InterfaceC779850Ubk interfaceC779850Ubk, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (this.b && ((Boolean) LuckyDogInitLockOpt.LIZ.getValue()).booleanValue()) {
            if (interfaceC779850Ubk != null) {
                interfaceC779850Ubk.onSuccess();
            }
        } else {
            if (BooleanLockOpt.LIZIZ()) {
                synchronized (this.c) {
                    C1147990fs2.LIZLLL(this.a, "tryInit() called; synchronized(lock)");
                    LJIJ(application, interfaceC779850Ubk, str);
                }
                return;
            }
            synchronized (Boolean.valueOf(this.b)) {
                C1147990fs2.LIZLLL(this.a, "tryInit() called; synchronized(mHasInit)");
                LJIJ(application, interfaceC779850Ubk, str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v90, types: [T, X.0gCE] */
    public final void LJIJ(Application application, InterfaceC779850Ubk interfaceC779850Ubk, String str) {
        ILuckyHostDependApi iLuckyHostDependApiLJII;
        ILuckyHostBridgeConfig iLuckyHostBridgeConfigLIZLLL;
        ILuckyCatUIConfig iLuckyCatUIConfigLIZJ;
        InterfaceC1159620gAn interfaceC1159620gAnLJFF;
        InterfaceC968180bC1 interfaceC968180bC1LIZIZ;
        InterfaceC1159510gAc interfaceC1159510gAcLIZ;
        Application application2;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInit() called; mHasInit = ");
        sb.append(this.b);
        sb.append(", enterFrom = ");
        sb.append(str);
        C1147990fs2.LIZLLL(str2, StringBuilderCache.release(sb));
        if (this.b) {
            if (interfaceC779850Ubk != null) {
                interfaceC779850Ubk.onSuccess();
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C1159580gAj c1159580gAj = new C1159570gAi().LIZ;
            c1159580gAj.LIZ = false;
            C1147940frx.LIZ.getClass();
            boolean z = c1159580gAj.LIZ;
            LuckyDogSDK.register(application, z);
            C1154750g2w c1154750g2w = C0WDG.LIZ;
            c1154750g2w.LIZ = application;
            application.getApplicationContext();
            LuckyCatConfigManager.getInstance().register(application);
            C1154750g2w.LJI(application, z);
            c1154750g2w.LJIIJ = true;
            ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            iLuckyBaseServiceLIZ.setAppId(String.valueOf(appContextManager.getAppId()));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str3 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryInit() 注册耗时：");
            sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            C1147990fs2.LIZLLL(str3, StringBuilderCache.release(sb2));
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILuckyHostDependApi.class, false);
            if (serviceFromMap != null) {
                iLuckyHostDependApiLJII = (ILuckyHostDependApi) serviceFromMap;
            } else {
                iLuckyHostDependApiLJII = LuckyHostDependDefaultImpl.LJII();
            }
            if (iLuckyHostDependApiLJII == null) {
                iLuckyHostBridgeConfigLIZLLL = null;
                iLuckyCatUIConfigLIZJ = null;
                interfaceC1159620gAnLJFF = null;
                interfaceC968180bC1LIZIZ = null;
                interfaceC1159510gAcLIZ = null;
            } else {
                iLuckyHostBridgeConfigLIZLLL = iLuckyHostDependApiLJII.LIZLLL();
                iLuckyCatUIConfigLIZJ = iLuckyHostDependApiLJII.LIZJ();
                interfaceC1159620gAnLJFF = iLuckyHostDependApiLJII.LJFF();
                interfaceC968180bC1LIZIZ = iLuckyHostDependApiLJII.LIZIZ();
                interfaceC1159510gAcLIZ = iLuckyHostDependApiLJII.LIZ();
            }
            C1159460gAX c1159460gAX = new C1159460gAX();
            InterfaceC1158650g9E interfaceC1158650g9E = new InterfaceC1158650g9E() { // from class: X.0gDT
                @Override // X.InterfaceC1158650g9E
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1158650g9E
                public final void getLanguage() {
                }

                @Override // X.InterfaceC1158650g9E
                public final JSONObject LJ() {
                    return new JSONObject();
                }

                @Override // X.InterfaceC1158650g9E
                public final int getAppId() {
                    return AppContextManager.INSTANCE.getAppId();
                }

                @Override // X.InterfaceC1158650g9E
                public final Activity getTopActivity() {
                    return ActivityStack.getTopActivity();
                }

                @Override // X.InterfaceC1158650g9E
                public final int getUpdateVersionCode() {
                    return (int) AppContextManager.INSTANCE.getUpdateVersionCode();
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean isNightMode() {
                    return TiktokSkinHelper.isNightMode();
                }

                @Override // X.InterfaceC1158650g9E
                public final String getDeviceId() {
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    if (serverDeviceId == null) {
                        return "";
                    }
                    return serverDeviceId;
                }

                @Override // X.InterfaceC1158650g9E
                public final String getInstallId() {
                    String installId = TeaAgent.getInstallId();
                    Intrinsics.checkNotNullExpressionValue(installId, "getInstallId(...)");
                    return installId;
                }

                @Override // X.InterfaceC1158650g9E
                public final Typeface LIZ() {
                    DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    Typeface fontSync = duxFontHelper.getFontSync(topActivity, "DouyinSansBold.otf", "dux_typeface");
                    if (fontSync == null) {
                        return Typeface.DEFAULT_BOLD;
                    }
                    return fontSync;
                }

                @Override // X.InterfaceC1158650g9E
                public final String getCurrentTelcomCarrier() {
                    C02YY c02yyCarrierService;
                    String strLIZIZ;
                    IAccountService iAccountService = AccountProxyService.get();
                    if (iAccountService == null || (c02yyCarrierService = iAccountService.carrierService()) == null || (strLIZIZ = ((TelecomCarrierService) c02yyCarrierService).LIZIZ()) == null) {
                        return "";
                    }
                    return strLIZIZ;
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean isBasicMode() {
                    try {
                        return ComplianceServiceProvider.businessService().isGuestMode();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc30", "isbas3mod1", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean isTeenMode() {
                    try {
                        return TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc30", "isteemod1", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }

                public static boolean LJFF() {
                    ComponentActivity componentActivity;
                    Activity mainActivity = ActivityStack.getMainActivity();
                    String strCurrentShowTab = null;
                    if ((mainActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) mainActivity) != null) {
                        C788130Up6.LIZ.getClass();
                        IHomeTabAbilityCommon iHomeTabAbilityCommon = (IHomeTabAbilityCommon) C788130Up6.LJFF(ITopTabAbility.class, componentActivity);
                        if (iHomeTabAbilityCommon != null) {
                            strCurrentShowTab = iHomeTabAbilityCommon.currentShowTab();
                        }
                        return C1BTA.LIZIZ.LJIILLIIL(strCurrentShowTab);
                    }
                    return false;
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean isFeedTabSelected() {
                    boolean zIsUnderMainTab;
                    MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
                    if (mainActivityTabServiceLJI != null) {
                        zIsUnderMainTab = mainActivityTabServiceLJI.isUnderMainTab(AppMonitor.INSTANCE.getCurrentActivity());
                    } else {
                        zIsUnderMainTab = false;
                    }
                    boolean zLJFF = LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isFeedTabSelected() res = ");
                    sb3.append(zIsUnderMainTab);
                    sb3.append(",isActivityTabShowing = ");
                    sb3.append(zLJFF);
                    C1147990fs2.LIZLLL("LuckyHostAppConfig", StringBuilderCache.release(sb3));
                    if (!zIsUnderMainTab || zLJFF) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean isLynxLoaded() {
                    boolean z2;
                    ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
                    if (iLynxServiceLIZLLL != null && iLynxServiceLIZLLL.isPluginLoaded()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isLynxLoaded() res = ");
                    sb3.append(z2);
                    C1147990fs2.LIZLLL("LuckyHostAppConfig", StringBuilderCache.release(sb3));
                    return z2;
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean isTaskTabSelected() {
                    ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL;
                    IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                    boolean z2 = false;
                    if ((iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.isTaskTabPageVisible()) || ((iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL()) != null && iLuckyDogServiceProviderLJIILJJIL.LJIIJ())) {
                        z2 = true;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isTaskTabSelected() res = ");
                    sb3.append(z2);
                    C1147990fs2.LIZLLL("LuckyHostAppConfig", StringBuilderCache.release(sb3));
                    return z2;
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean LIZIZ() {
                    boolean zLIZLLL;
                    ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL;
                    boolean z2;
                    MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
                    boolean z3 = false;
                    if (mainActivityTabServiceLJI != null) {
                        zLIZLLL = mainActivityTabServiceLJI.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity());
                    } else {
                        zLIZLLL = false;
                    }
                    IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                    if ((iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.isTaskTabPageVisible()) || ((iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL()) != null && iLuckyDogServiceProviderLJIILJJIL.LJIIJ())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zLJFF = LJFF();
                    if (zLIZLLL && !z2 && !zLJFF) {
                        z3 = true;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isFeedSelectedAndShow() res = ");
                    sb3.append(z3);
                    sb3.append(" : isMainTabVisible = ");
                    sb3.append(zLIZLLL);
                    sb3.append(", isTaskUnderTaskTab = ");
                    sb3.append(z2);
                    sb3.append(",isActivityTabShowing = ");
                    sb3.append(zLJFF);
                    C1147990fs2.LIZLLL("LuckyHostAppConfig", StringBuilderCache.release(sb3));
                    return z3;
                }

                @Override // X.InterfaceC1158650g9E
                public final void execute(Runnable runnable) {
                    ThreadPlus.submitRunnable(runnable);
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean isMainActivity(Activity activity) {
                    boolean zIsMainPage = false;
                    if (activity != null) {
                        zIsMainPage = MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(activity);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isMainActivity() res = ");
                    sb3.append(zIsMainPage);
                    C1147990fs2.LIZLLL("LuckyHostAppConfig", StringBuilderCache.release(sb3));
                    return zIsMainPage;
                }

                @Override // X.InterfaceC1158650g9E
                public final boolean openSchema(Context context, String str4) {
                    return C1147920frv.LIZJ(context, str4, null);
                }

                /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
                @Override // X.InterfaceC1158650g9E
                public final void LIZLLL(Activity activity, final String str4) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        C1147990fs2.LIZLLL("LuckyHostAppConfig", "extraDiffWithGoToTaskTab onDefault");
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    C1147990fs2.LIZLLL("LuckyHostAppConfig", "LuckyDogAppConfig() 执行xTab,多tab的逻辑");
                    final String str5 = "";
                    if (str4 == null) {
                        C1161290gDU.LIZ(0, "", "", "tab id is null");
                        C1147990fs2.LIZLLL("LuckyHostAppConfig", "LuckyDogAppConfig() pageId 为空，return");
                        return;
                    }
                    String str6 = C1159270gAE.LIZLLL.get(str4);
                    if (str6 != null) {
                        str5 = str6;
                    }
                    if (str5.length() > 0 && activity != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("aweme://land_tab?tabid=");
                        sb3.append(str5);
                        String strRelease = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("land to tab: ");
                        sb4.append(strRelease);
                        C1147990fs2.LIZLLL("LuckyHostAppConfig", StringBuilderCache.release(sb4));
                        IRouteListener iRouteListener = new IRouteListener() { // from class: X.0gDV
                            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                            public final void onSuccess(String targetId, IRouteListener.SuccessType type) {
                                Intrinsics.checkNotNullParameter(targetId, "targetId");
                                Intrinsics.checkNotNullParameter(type, "type");
                                if (Intrinsics.areEqual(targetId, str5)) {
                                    String str7 = str4;
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    C1161290gDU.LIZ(1, str7, str5, "");
                                }
                                IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
                                if (iHomePageRouteServiceLJIIIIZZ != null) {
                                    iHomePageRouteServiceLJIIIIZZ.removeRouteListener(this);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                            public final void Lx(Bundle bundle, String str7, String str8) {
                                C1013620cNJ.LIZ(str7, str8, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                            public final void onFailed(String tabIdTmp, String url, IRouteListener.FailType type) {
                                Intrinsics.checkNotNullParameter(tabIdTmp, "tabIdTmp");
                                Intrinsics.checkNotNullParameter(url, "url");
                                Intrinsics.checkNotNullParameter(type, "type");
                                if (Intrinsics.areEqual(tabIdTmp, str5)) {
                                    String str7 = str4;
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    C1161290gDU.LIZ(0, str7, str5, type.getValue());
                                    getClass();
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("land to tab ");
                                    sb5.append(str5);
                                    sb5.append(" fail, reason ");
                                    sb5.append(type.getValue());
                                    C1147990fs2.LJ("LuckyHostAppConfig", StringBuilderCache.release(sb5));
                                }
                                IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
                                if (iHomePageRouteServiceLJIIIIZZ != null) {
                                    iHomePageRouteServiceLJIIIIZZ.removeRouteListener(this);
                                }
                            }
                        };
                        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
                        if (iHomePageRouteServiceLJIIIIZZ != null) {
                            iHomePageRouteServiceLJIIIIZZ.addRouteListener(iRouteListener);
                        }
                        SmartRouter.buildRoute(activity, strRelease).open();
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("tab id is null or empty or activity is null, tabId: ");
                    sb5.append(str5);
                    sb5.append(", activity: ");
                    sb5.append(activity);
                    C1147990fs2.LJ("LuckyHostAppConfig", StringBuilderCache.release(sb5));
                    C1161290gDU.LIZ(0, str4, str5, "tab id is null");
                }

                @Override // X.InterfaceC1158650g9E
                public final void openSchema(Context context, String str4, IOpenSchemaCallback iOpenSchemaCallback) {
                    C1147920frv.LIZJ(context, str4, iOpenSchemaCallback);
                }
            };
            C1158880g9b c1158880g9b = c1159460gAX.LIZ;
            c1158880g9b.LIZJ = interfaceC1158650g9E;
            c1158880g9b.LIZIZ = new LuckyCatAccountConfig();
            c1159460gAX.LIZ.LIZLLL = new InterfaceC1159400gAR() { // from class: X.0iZ6
                public static final TokenCert LIZ;
                public static final TokenCert LIZIZ;
                public static final TokenCert LIZJ;

                static {
                    TokenCert.Companion companion = TokenCert.Companion;
                    LIZ = companion.with("bpea-ug_luckydog_sdk_clipboard");
                    LIZIZ = companion.with("bpea-ug_luckydog_sdk_install_task_clipboard_read");
                    LIZJ = companion.with("bpea-ug_luckydog_sdk_install_task_clipboard_write");
                }

                public static boolean LJ() {
                    boolean z2;
                    try {
                        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", "forbiddenClipboard() 是否未成年人模式或基本模式，forbiddenClipboard = " + z2);
                        return z2;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc10", "for8cli2", "java/lang/Throwable", ProfileManager.VERSION);
                        C1147990fs2.LIZIZ("LuckyHostClipboardConfig", th.getLocalizedMessage());
                        return false;
                    }
                }

                @Override // X.InterfaceC1159400gAR
                public final List LIZ() {
                    int itemCount;
                    ArrayList arrayList = new ArrayList();
                    ClipboardManager clipboardManager = UGClipboardUtils.INSTANCE.getClipboardManager();
                    TokenCert tokenCert = LIZIZ;
                    ClipData primaryClip = TMClipboardSuiteAbWrapper.getPrimaryClip(clipboardManager, tokenCert);
                    int i = 0;
                    if (primaryClip != null) {
                        itemCount = primaryClip.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (itemCount <= 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("token:");
                        sb3.append(tokenCert);
                        sb3.append(", getClipboardData count <= 0");
                        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", StringBuilderCache.release(sb3));
                        return arrayList;
                    }
                    do {
                        if (primaryClip != null) {
                            ClipData.Item itemAt = primaryClip.getItemAt(i);
                            if (itemAt != null && itemAt.getText() != null) {
                                arrayList.add(itemAt.getText().toString());
                            }
                        }
                        i++;
                    } while (i < itemCount);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getClipboardTextForCross, res: ");
                    sb4.append(arrayList);
                    C1147990fs2.LIZLLL("LuckyHostClipboardConfig", StringBuilderCache.release(sb4));
                    return arrayList;
                }

                @Override // X.InterfaceC1159400gAR
                public final boolean LIZIZ() {
                    ClipboardManager clipboardManager = UGClipboardUtils.INSTANCE.getClipboardManager();
                    TokenCert tokenCert = LIZJ;
                    if (clipboardManager != null) {
                        try {
                            if (Build.VERSION.SDK_INT >= 28) {
                                TMClipboardSuiteAbWrapper.LIZ(clipboardManager, tokenCert, new ALambdaS500S0200000_27(this, tokenCert, 11));
                                return true;
                            }
                            TMClipboardSuiteAbWrapper.LJ(clipboardManager, tokenCert, ClipData.newPlainText(null, ""), new ALambdaS500S0200000_27(this, tokenCert, 12));
                            return true;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc10", "clecli1boate", "java/lang/Throwable", ProfileManager.VERSION);
                            C1147990fs2.LIZLLL("LuckyDogClipboardConfig", th.getLocalizedMessage());
                            return false;
                        }
                    }
                    return false;
                }

                @Override // X.InterfaceC1159400gAR
                public final List getClipBoardText() {
                    TokenCert tokenCert;
                    ClipboardManager clipboardManager;
                    ClipDescription clipDescriptionLIZLLL;
                    ClipData primaryClip;
                    int itemCount;
                    CharSequence text;
                    String string;
                    ArrayList arrayList = new ArrayList();
                    if (LJ()) {
                        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", "getClipBoardText() 基本模式或者未成年人模式，禁用读取剪切板, return res");
                        return arrayList;
                    }
                    UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                    if (!uGClipboardUtils.canReadClipboard()) {
                        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", "can not read clipboard");
                        return arrayList;
                    }
                    try {
                        if (Looper.myLooper() == null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                        }
                        tokenCert = LIZ;
                        clipboardManager = uGClipboardUtils.getClipboardManager();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc10", "gcli1boate", "java/lang/Throwable", ProfileManager.VERSION);
                        C1147990fs2.LIZLLL("LuckyDogClipboardConfig", th.toString());
                    }
                    if (clipboardManager == null || !ClipboardEntry.Companion.hasPrimaryClip(clipboardManager, tokenCert) || (clipDescriptionLIZLLL = TMClipboardSuiteAbWrapper.LIZLLL(clipboardManager, tokenCert)) == null || ((!clipDescriptionLIZLLL.hasMimeType("text/plain") && !clipDescriptionLIZLLL.hasMimeType("text/html")) || (primaryClip = TMClipboardSuiteAbWrapper.getPrimaryClip(clipboardManager, tokenCert)) == null || (itemCount = primaryClip.getItemCount()) <= 0)) {
                        return arrayList;
                    }
                    for (int i = 0; i < itemCount; i++) {
                        ClipData.Item itemAt = primaryClip.getItemAt(i);
                        if (itemAt != null && (text = itemAt.getText()) != null && (string = text.toString()) != null && !TextUtils.isEmpty(string)) {
                            arrayList.add(string);
                            new StringBuilder();
                            C1147990fs2.LIZLLL("LuckyDogClipboardConfig", O.C("getClipboardStack() str = ", string));
                        }
                    }
                    return arrayList;
                }

                @Override // X.InterfaceC1159400gAR
                public final boolean LIZJ(CharSequence charSequence, boolean z2, boolean z3) {
                    TokenCert tokenCert;
                    ClipboardManager clipboardManager;
                    int i = 0;
                    if (TextUtils.isEmpty(charSequence)) {
                        return false;
                    }
                    if (LJ()) {
                        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", "getClipBoardText() 基本模式或者未成年人模式，禁用读取剪切板, return false");
                        return false;
                    }
                    UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                    if (!uGClipboardUtils.canReadClipboard()) {
                        C1147990fs2.LIZLLL("LuckyHostClipboardConfig", "can not read clipboard");
                        return false;
                    }
                    try {
                        if (Looper.myLooper() == null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                        }
                        if (z3) {
                            tokenCert = LIZIZ;
                        } else {
                            tokenCert = LIZ;
                        }
                        clipboardManager = uGClipboardUtils.getClipboardManager();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc10", "secli1boate", "java/lang/Throwable", ProfileManager.VERSION);
                        C1147990fs2.LIZLLL("LuckyDogClipboardConfig", th.getLocalizedMessage());
                    }
                    if (clipboardManager == null) {
                        C1147990fs2.LIZLLL("LuckyDogClipboardConfig", "clipboard == null, return");
                        return false;
                    }
                    if (z2) {
                        C1147990fs2.LIZLLL("LuckyDogClipboardConfig", "isAppend is true, 追加剪切板底部");
                        if (ClipboardEntry.Companion.hasPrimaryClip(clipboardManager, tokenCert)) {
                            ClipDescription clipDescriptionLIZLLL = TMClipboardSuiteAbWrapper.LIZLLL(clipboardManager, tokenCert);
                            if (clipDescriptionLIZLLL != null && (clipDescriptionLIZLLL.hasMimeType("text/plain") || clipDescriptionLIZLLL.hasMimeType("text/html"))) {
                                ClipData clipDataLIZJ = TMClipboardSuiteAbWrapper.LIZJ(clipboardManager, tokenCert, new ALambdaS500S0200000_27(this, tokenCert, 13));
                                if (clipDataLIZJ == null) {
                                    return false;
                                }
                                int itemCount = clipDataLIZJ.getItemCount();
                                if (itemCount > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    do {
                                        ClipData.Item itemAt = clipDataLIZJ.getItemAt(i);
                                        if (itemAt != null && itemAt.getText() != null) {
                                            String string = itemAt.getText().toString();
                                            if (!TextUtils.isEmpty(string)) {
                                                arrayList.add(string);
                                            }
                                        }
                                        i++;
                                    } while (i < itemCount);
                                    LIZLLL(z3, clipboardManager, String.valueOf(charSequence), arrayList);
                                    return true;
                                }
                            }
                            return true;
                        }
                        C1147990fs2.LIZLLL("LuckyDogClipboardConfig", "clipboard.hasPrimaryClip() is false");
                        LIZLLL(z3, clipboardManager, String.valueOf(charSequence), null);
                        return true;
                    }
                    C1147990fs2.LIZLLL("LuckyDogClipboardConfig", "isAppend is false, 不是追加，直接赋值");
                    TMClipboardSuiteAbWrapper.LJ(clipboardManager, tokenCert, ClipData.newPlainText(null, charSequence), new ALambdaS500S0200000_27(this, tokenCert, 14));
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZLLL(boolean r5, android.content.ClipboardManager r6, java.lang.String r7, java.util.List r8) {
                    /*
                        boolean r0 = android.text.TextUtils.isEmpty(r7)
                        if (r0 != 0) goto L4b
                        if (r5 == 0) goto L35
                        com.bytedance.bpea.cert.token.TokenCert r5 = X.C1251570iZ6.LIZJ
                    La:
                        r0 = 0
                        java.lang.String r1 = ""
                        android.content.ClipData r4 = android.content.ClipData.newPlainText(r0, r1)
                        if (r8 == 0) goto L38
                        boolean r0 = r8.isEmpty()
                        r3 = 1
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L38
                        java.util.ArrayList r8 = (java.util.ArrayList) r8
                        int r2 = r8.size()
                    L22:
                        if (r3 >= r2) goto L40
                        java.lang.Object r1 = r8.get(r3)
                        java.lang.String r1 = (java.lang.String) r1
                        android.content.ClipData$Item r0 = new android.content.ClipData$Item
                        r0.<init>(r1)
                        r4.addItem(r0)
                        int r3 = r3 + 1
                        goto L22
                    L35:
                        com.bytedance.bpea.cert.token.TokenCert r5 = X.C1251570iZ6.LIZ
                        goto La
                    L38:
                        android.content.ClipData$Item r0 = new android.content.ClipData$Item
                        r0.<init>(r1)
                        r4.addItem(r0)
                    L40:
                        android.content.ClipData$Item r0 = new android.content.ClipData$Item
                        r0.<init>(r7)
                        r4.addItem(r0)
                        com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper.setPrimaryClip(r6, r5, r4)
                    L4b:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1251570iZ6.LIZLLL(boolean, android.content.ClipboardManager, java.lang.String, java.util.List):void");
                }
            };
            InterfaceC1159350gAM interfaceC1159350gAM = new InterfaceC1159350gAM() { // from class: X.0jDc
                @Override // X.InterfaceC1159350gAM
                public final boolean isFold() {
                    return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
                }

                @Override // X.InterfaceC1159350gAM
                public final boolean isPad() {
                    return IPadCommonServiceDelegate.INSTANCE.isPad();
                }

                @Override // X.InterfaceC1159350gAM
                public final String LIZ() {
                    String oaidId = Oaid.instance(AppContextManager.INSTANCE.getApplicationContext()).getOaidId();
                    if (oaidId == null) {
                        return "";
                    }
                    return oaidId;
                }

                @Override // X.InterfaceC1159350gAM
                public final float LIZIZ() {
                    float fLIZJ;
                    float fLIZ;
                    InterfaceC1013140cMX memory;
                    InterfaceC1013140cMX memory2;
                    InterfaceC1013140cMX memory3;
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null && (memory3 = interfaceC1279060jHRLIZ.getMemory()) != null) {
                        fLIZJ = memory3.LIZJ();
                    } else {
                        fLIZJ = 0.0f;
                    }
                    if (fLIZJ > 0.0f && fLIZJ <= 100.0f) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getMemoryPythiaValue, instantValue: ");
                        sb3.append(fLIZJ);
                        C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb3));
                        return fLIZJ;
                    }
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ2 != null && (memory2 = interfaceC1279060jHRLIZ2.getMemory()) != null) {
                        float fLIZIZ = memory2.LIZIZ();
                        if (fLIZIZ > 0.0f && fLIZIZ <= 100.0f) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("getMemoryPythiaValue, recentValue: ");
                            sb4.append(fLIZIZ);
                            C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb4));
                            return fLIZIZ;
                        }
                    }
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ3 != null && (memory = interfaceC1279060jHRLIZ3.getMemory()) != null) {
                        fLIZ = memory.LIZ();
                        if (fLIZ > 0.0f && fLIZ <= 100.0f) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("getMemoryPythiaValue, stableValue: ");
                            sb5.append(fLIZ);
                            C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb5));
                            return fLIZ;
                        }
                    } else {
                        fLIZ = 0.0f;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("getMemoryPythiaValue, noValue: ");
                    sb6.append(fLIZ);
                    C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb6));
                    return 0.0f;
                }

                @Override // X.InterfaceC1159350gAM
                public final float LIZJ() {
                    float fLIZJ;
                    float fLIZ;
                    InterfaceC1013140cMX interfaceC1013140cMXLIZIZ;
                    InterfaceC1013140cMX interfaceC1013140cMXLIZIZ2;
                    InterfaceC1013140cMX interfaceC1013140cMXLIZIZ3;
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMXLIZIZ3 = interfaceC1279060jHRLIZ.LIZIZ()) != null) {
                        fLIZJ = interfaceC1013140cMXLIZIZ3.LIZJ();
                    } else {
                        fLIZJ = 0.0f;
                    }
                    if (fLIZJ > 0.0f && fLIZJ <= 100.0f) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getMainPythiaValue, instantValue: ");
                        sb3.append(fLIZJ);
                        C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb3));
                        return fLIZJ;
                    }
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ2 != null && (interfaceC1013140cMXLIZIZ2 = interfaceC1279060jHRLIZ2.LIZIZ()) != null) {
                        float fLIZIZ = interfaceC1013140cMXLIZIZ2.LIZIZ();
                        if (fLIZIZ > 0.0f && fLIZIZ <= 100.0f) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("getMainPythiaValue, recentValue: ");
                            sb4.append(fLIZIZ);
                            C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb4));
                            return fLIZIZ;
                        }
                    }
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ3 != null && (interfaceC1013140cMXLIZIZ = interfaceC1279060jHRLIZ3.LIZIZ()) != null) {
                        fLIZ = interfaceC1013140cMXLIZIZ.LIZ();
                        if (fLIZ > 0.0f && fLIZ <= 100.0f) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("getMainPythiaValue, stableValue: ");
                            sb5.append(fLIZ);
                            C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb5));
                            return fLIZ;
                        }
                    } else {
                        fLIZ = 0.0f;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("getMainPythiaValue, noValue: ");
                    sb6.append(fLIZ);
                    C1147990fs2.LIZLLL("LuckyHostDeviceConfig", StringBuilderCache.release(sb6));
                    return 0.0f;
                }
            };
            C1158880g9b c1158880g9b2 = c1159460gAX.LIZ;
            c1158880g9b2.LIZ = interfaceC1159350gAM;
            c1158880g9b2.LJI = new ILuckyDogEventConfig() { // from class: X.0g9Z
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig
                public final void reportADLog(String str4, LuckyCatXReportADLogParams luckyCatXReportADLogParams, ILuckyCatReportADLogResultCallback iLuckyCatReportADLogResultCallback) {
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig
                public final void LIZ(Bundle bundle) {
                    if (((Boolean) C01EA.LIZ.getValue()).booleanValue()) {
                        return;
                    }
                    AppLog.setCustomerHeader(bundle);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig
                public void onMonitorEvent(MonitorEvent monitorEvent) throws JSONException {
                    if (monitorEvent != null) {
                        ApmAgent.monitorStatusAndEvent(monitorEvent.getServiceName(), monitorEvent.getStatus(), monitorEvent.getCategory(), monitorEvent.getMetric(), monitorEvent.getLogExtra());
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig
                public void onSecurityEvent(int i, String str4) {
                    MSManager mSManager;
                    if (str4 != null && (mSManager = MSManagerUtils.get(String.valueOf(i))) != null) {
                        mSManager.report(str4);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig
                public void onAppLogEvent(String str4, JSONObject jSONObject) {
                    if (str4 != null) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, jSONObject, "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogEventConfig", "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogEventConfig", "onAppLogEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig
                public void onALogEvent(int i, String str4, String str5, Throwable th) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i == 6) {
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        ALog.e(str4, str5);
                                        return;
                                    }
                                    return;
                                }
                                if (str4 == null) {
                                    str4 = "";
                                }
                                if (str5 == null) {
                                    str5 = "";
                                }
                                ALog.w(str4, str5);
                                return;
                            }
                            if (str4 == null) {
                                str4 = "";
                            }
                            if (str5 == null) {
                                str5 = "";
                            }
                            ALog.i(str4, str5);
                            return;
                        }
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (str5 == null) {
                            str5 = "";
                        }
                        ALog.d(str4, str5);
                        return;
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                    ALog.v(str4, str5);
                }
            };
            c1158880g9b2.LJIIIIZZ = iLuckyHostBridgeConfigLIZLLL;
            c1158880g9b2.LJ = new InterfaceC1158630g9C() { // from class: X.0jJN
                @Override // X.InterfaceC1158630g9C
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1158630g9C
                public final void getUrlPrefix() {
                }

                @Override // X.InterfaceC1158630g9C
                public final Set<String> addInterceptPathPrefix() {
                    return new LinkedHashSet();
                }

                @Override // X.InterfaceC1158630g9C
                public final Map LIZ() {
                    Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader("https://polaris.zijieapi.com/");
                    Intrinsics.checkNotNullExpressionValue(mapAddRequestHeader, "addRequestHeader(...)");
                    return mapAddRequestHeader;
                }

                @Override // X.InterfaceC1158630g9C
                public final void getHost() {
                    BoeUtils.inst().isEnableBoe();
                }

                @Override // X.InterfaceC1158630g9C
                public final List<String> getSafeHostList() {
                    String[] strArrLIZ;
                    C967080bAF c967080bAF = C967090bAG.LIZ;
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    C967080bAF c967080bAF2 = C967090bAG.LIZ;
                    C967080bAF c967080bAF3 = (C967080bAF) settingsManager.getValueSafely("luckycat_safe_host", C967080bAF.class, c967080bAF2);
                    if (c967080bAF3 != null) {
                        strArrLIZ = c967080bAF3.LIZ();
                    } else {
                        strArrLIZ = c967080bAF2.LIZ();
                    }
                    if (strArrLIZ != null) {
                        return ArraysKt___ArraysKt.toMutableList(strArrLIZ);
                    }
                    return null;
                }

                @Override // X.InterfaceC1158630g9C
                public final String executeGet(int i, String str4) {
                    if (str4 == null) {
                        return "";
                    }
                    String strExecuteGet = NetworkUtils.executeGet(i, str4, true, true, new ArrayList(), null, true);
                    Intrinsics.checkNotNullExpressionValue(strExecuteGet, "executeGet(...)");
                    return strExecuteGet;
                }

                @Override // X.InterfaceC1158630g9C
                public final void putCommonParams(Map<String, String> map, boolean z2) {
                    if (map == null) {
                        return;
                    }
                    map.put("p_switch", ProfileManager.VERSION);
                    map.put("effectSdkVersion", IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().getEffectVersion());
                    NetUtil.putCommonParamsWithLevel(map, z2, Level.L0);
                }

                @Override // X.InterfaceC1158630g9C
                public final String LIZJ(Context context, String str4) {
                    C1280270jJO c1280270jJO;
                    if (str4 == null) {
                        return "";
                    }
                    try {
                        c1280270jJO = (C1280270jJO) SettingsManager.getInstance().getValueSafely("luckyCat_ttNet_dispatcher_enable", C1280270jJO.class, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc84", "filurouith", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (c1280270jJO != null && !c1280270jJO.LIZ) {
                        AppConfig.getInstance(context).getClass();
                        String strLJI = AppConfig.LJI(str4);
                        Intrinsics.checkNotNullExpressionValue(strLJI, "filterUrlOnUIThread(...)");
                        return strLJI;
                    }
                    TTDispatchResult tTDispatchResultTtUrlDispatch = TTNetInit.ttUrlDispatch(str4);
                    Intrinsics.checkNotNullExpressionValue(tTDispatchResultTtUrlDispatch, "ttUrlDispatch(...)");
                    if (!TextUtils.isEmpty(tTDispatchResultTtUrlDispatch.getFinalUrl())) {
                        String finalUrl = tTDispatchResultTtUrlDispatch.getFinalUrl();
                        Intrinsics.checkNotNullExpressionValue(finalUrl, "getFinalUrl(...)");
                        return finalUrl;
                    }
                    String strLJIIIIZZ = SecLinkServiceImpl.LJIIJJI().LJIIIIZZ(str4, "luckycat", "lucy_host_depend_class_set");
                    if (strLJIIIIZZ == null) {
                        return "";
                    }
                    return strLJIIIIZZ;
                }

                @Override // X.InterfaceC1158630g9C
                public final String addCommonParams(String str4, boolean z2) {
                    String strAddCommonParamsWithLevel;
                    String strRelease;
                    if (str4 != null && (strAddCommonParamsWithLevel = NetUtil.addCommonParamsWithLevel(str4, z2, Level.L0)) != null) {
                        if (!StringsKt__StringsKt.contains$default((CharSequence) strAddCommonParamsWithLevel, (CharSequence) "p_switch", false, 2, (Object) null)) {
                            HashMap map = new HashMap();
                            String str5 = ProfileManager.VERSION;
                            map.put("p_switch", ProfileManager.VERSION);
                            if (C455160HmJ.LIZ == null) {
                                C455160HmJ.LIZ();
                            }
                            map.put("rom", C455160HmJ.LIZ);
                            if (C455160HmJ.LIZIZ == null) {
                                C455160HmJ.LIZ();
                            }
                            map.put("rom_version", C455160HmJ.LIZIZ);
                            map.put("launch_method", GoldBoosterDowngradeImpl.LIZ().getLaunchMethod());
                            if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceBusinessServiceImpl.LIZ().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                                if (!C0IJR.LIZIZ("com.eg.android.AlipayGphone")) {
                                    str5 = "0";
                                }
                                map.put("has_alipay", str5);
                            }
                            for (Map.Entry entry : map.entrySet()) {
                                if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                                    Intrinsics.checkNotNull(strAddCommonParamsWithLevel);
                                    if (StringsKt__StringsKt.indexOf$default((CharSequence) strAddCommonParamsWithLevel, '?', 0, false, 6, (Object) null) < 0) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(strAddCommonParamsWithLevel);
                                        sb3.append('?');
                                        strRelease = StringBuilderCache.release(sb3);
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(strAddCommonParamsWithLevel);
                                        sb4.append('&');
                                        strRelease = StringBuilderCache.release(sb4);
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(strRelease);
                                    sb5.append((String) entry.getKey());
                                    sb5.append('=');
                                    sb5.append((String) entry.getValue());
                                    strAddCommonParamsWithLevel = StringBuilderCache.release(sb5);
                                }
                            }
                            if (strAddCommonParamsWithLevel == null) {
                            }
                        }
                        return strAddCommonParamsWithLevel;
                    }
                    return "";
                }

                @Override // X.InterfaceC1158630g9C
                public final String LJFF(int i, String str4, JSONObject jSONObject) {
                    byte[] bytes;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    if (str4 == null) {
                        return "";
                    }
                    if (jSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                        bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    } else {
                        bytes = null;
                    }
                    String strExecutePost = NetworkUtils.executePost(i, str4, bytes, NetworkUtils.CompressType.GZIP, "application/json; charset=utf-8", new ArrayList());
                    Intrinsics.checkNotNullExpressionValue(strExecutePost, "executePost(...)");
                    return strExecutePost;
                }

                @Override // X.InterfaceC1158630g9C
                public final String LIZIZ(int i, String str4, List<Header> list) {
                    ArrayList arrayList;
                    if (str4 == null) {
                        return "";
                    }
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Header header : list) {
                            String name = header.getName();
                            if (name == null) {
                                name = "";
                            }
                            if (!TextUtils.isEmpty(name)) {
                                String value = header.getValue();
                                if (value == null) {
                                    value = "";
                                }
                                if (!TextUtils.isEmpty(value)) {
                                    String name2 = header.getName();
                                    if (name2 == null) {
                                        name2 = "";
                                    }
                                    arrayList.add(new C2376851HuK(name2, header.getValue()));
                                }
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    String strExecuteGet = NetworkUtils.executeGet(i, str4, true, true, arrayList, null, true);
                    Intrinsics.checkNotNullExpressionValue(strExecuteGet, "executeGet(...)");
                    return strExecuteGet;
                }

                @Override // X.InterfaceC1158630g9C
                public final String LJ(int i, String str4, JSONObject jSONObject, List<Header> list) {
                    ArrayList arrayList;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    if (str4 == null) {
                        return "";
                    }
                    byte[] bytes = null;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Header header : list) {
                            String name = header.getName();
                            if (name == null) {
                                name = "";
                            }
                            if (!TextUtils.isEmpty(name)) {
                                String value = header.getValue();
                                if (value == null) {
                                    value = "";
                                }
                                if (!TextUtils.isEmpty(value)) {
                                    String name2 = header.getName();
                                    if (name2 == null) {
                                        name2 = "";
                                    }
                                    arrayList.add(new C2376851HuK(name2, header.getValue()));
                                }
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (jSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                        bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    }
                    String strExecutePost = NetworkUtils.executePost(i, str4, bytes, NetworkUtils.CompressType.GZIP, "application/json; charset=utf-8", arrayList);
                    Intrinsics.checkNotNullExpressionValue(strExecutePost, "executePost(...)");
                    return strExecutePost;
                }
            };
            c1158880g9b2.LJFF = new LuckyDogTagHeaderConfig();
            c1158880g9b2.LJII = new ILuckyABTestKeyConfigure() { // from class: X.0aSV
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyABTestKeyConfigure
                public final boolean getBooleanValue(String str4) {
                    try {
                        Object valueByKey = ConfigCenter.getInstance().getValueByKey(str4);
                        if (valueByKey instanceof Boolean) {
                            return ((Boolean) valueByKey).booleanValue();
                        }
                        if (valueByKey instanceof String) {
                            return Boolean.parseBoolean((String) valueByKey);
                        }
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc73", "gboova", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            };
            C1159490gAa c1159490gAa = new C1159490gAa();
            InterfaceC1159680gAt interfaceC1159680gAt = new InterfaceC1159680gAt() { // from class: X.151q
                public static final /* synthetic */ int LIZ = 0;

                @Override // X.InterfaceC1159680gAt
                public final void LIZ() {
                }

                /* JADX WARN: Type inference failed for: r0v65, types: [T, kotlin.Unit] */
                @Override // X.InterfaceC1159680gAt
                public final AppExtraConfig getExtraConfig() {
                    TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type;
                    AppInfo.Builder builder = new AppInfo.Builder();
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    builder.setAid(String.valueOf(appContextManager2.getAppId()));
                    builder.setAppName(appContextManager2.getAppName());
                    builder.setChannel(appContextManager2.getChannel());
                    builder.setUpdateVersionCode(Long.valueOf(appContextManager2.getUpdateVersionCode()));
                    builder.setVersionCode(Long.valueOf(appContextManager2.getVersionCode()));
                    builder.setUpdateVersionName(appContextManager2.getBussinessVersionName());
                    builder.setVersionCode(Long.valueOf(appContextManager2.getVersionCode()));
                    builder.setVersionName(appContextManager2.getVersionName());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("snssdk");
                    sb3.append(appContextManager2.getAppId());
                    builder.setAppSchemes(CollectionsKt__CollectionsKt.arrayListOf(StringBuilderCache.release(sb3)));
                    AppExtraConfig.Builder builder2 = new AppExtraConfig.Builder();
                    builder2.setForbidGlobalShake(true);
                    builder2.setAppInfo(builder.build());
                    C204992153b.LIZIZ();
                    builder2.setPpeEvn("");
                    C204992153b.LIZ();
                    builder2.setGeckoPpeEvn("");
                    AppExtraConfig appExtraConfig = builder2.LIZ;
                    appExtraConfig.mGeckoEnvType = 2;
                    appExtraConfig.mWSChannelKey = "e1bd35ec9db7b8d846de66ed140b1ad9";
                    appExtraConfig.mWSChannelFPID = 9;
                    Lazy lazy = LuckySdkInterceptOpt.LIZIZ;
                    builder2.LIZ.enableActCommonInterceptOpt = ((C961700b1Z) lazy.getValue()).LIZ();
                    builder2.LIZ.enableFreqCheckInterceptOpt = ((C961700b1Z) lazy.getValue()).LIZIZ();
                    boolean zLIZ = IncentivePopupExperiment.LIZ();
                    AppExtraConfig appExtraConfig2 = builder2.LIZ;
                    appExtraConfig2.enableLoadingDialogDataByPopupGet = zLIZ;
                    appExtraConfig2.mEnableNetWorkColour = true;
                    Lazy lazy2 = LuckySdkInitAB.LIZ;
                    Intrinsics.checkNotNull(builder2);
                    if (LuckySdkInitAB.LIZ(1)) {
                        builder2.LIZ.enableActivityStageDelayInit = true;
                    }
                    if (LuckySdkInitAB.LIZ(2)) {
                        builder2.LIZ.enableDogSettingsDelayRequest = true;
                    }
                    if (LuckySdkInitAB.LIZ(4)) {
                        builder2.LIZ.enableStaticSettingsCacheSnapshot = true;
                    }
                    if (LuckySdkInitAB.LIZ(8)) {
                        builder2.LIZ.enableDynamicSettingsCacheSnapshot = true;
                    }
                    if (LuckySdkInitAB.LIZ(16)) {
                        builder2.LIZ.enableAppActiveDelayReport = true;
                    }
                    if (LuckySdkInitAB.LIZ(32)) {
                        builder2.LIZ.enableActCommonParseOptimize = true;
                    }
                    int i = C237400p7.LIZ;
                    int i2 = C237400p7.LIZ;
                    if ((i2 & 1) > 0) {
                        AppExtraConfig appExtraConfig3 = builder2.LIZ;
                        appExtraConfig3.enableStaticSettingsCacheSnapshot = true;
                        appExtraConfig3.enableAutoStaticSettingsCacheSnapshot = true;
                    }
                    if ((i2 & 2) > 0) {
                        builder2.LIZ.mEnableDogSettingsListenerOptimize = true;
                    }
                    int i3 = C010F.LIZ;
                    if (C010F.LIZ(1)) {
                        builder2.LIZ.mIsEnablePayTributeDelay = true;
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    if (C010F.LIZ(8)) {
                        builder2.LIZ.enableAutoStaticSettingsCacheSnapshot = true;
                    }
                    if (C010F.LIZ(16)) {
                        builder2.LIZ.mIsEnableCleanSnapshot = true;
                    }
                    if (C010F.LIZ(32)) {
                        builder2.LIZ.mIsEnableDiversionDelay = true;
                    }
                    if (C010F.LIZ(64)) {
                        builder2.LIZ.mIsEnableMemoryOptimize = true;
                    }
                    if (C010F.LIZ(256)) {
                        builder2.LIZ.mIsCloseDataCopy = true;
                    }
                    if (C010F.LIZ(128)) {
                        builder2.LIZ.mIsUseDyJsonToJSON = true;
                    }
                    AppExtraConfig appExtraConfig4 = builder2.LIZ;
                    appExtraConfig4.mIsForbidTask = false;
                    appExtraConfig4.enableAdapterTimer = false;
                    int iIntValue = ((Number) LuckyDogParseOptimizerAB.LIZ.getValue()).intValue();
                    if (iIntValue == -1) {
                        act_common_parse_type = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.UNKNOWN;
                    } else if (iIntValue == 0) {
                        act_common_parse_type = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT;
                    } else if (iIntValue == 1) {
                        act_common_parse_type = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.GSON;
                    } else if (iIntValue == 2) {
                        act_common_parse_type = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.GET_JSON_FROM_STR;
                    } else {
                        act_common_parse_type = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.UNKNOWN;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getExtraConfig() parseType = ");
                    sb4.append(act_common_parse_type);
                    C1147990fs2.LIZLLL("LuckyHostDogAppConfig", StringBuilderCache.release(sb4));
                    builder2.LIZ.actCommonParseType = act_common_parse_type;
                    AppExtraConfig appExtraConfigBuild = builder2.build();
                    Intrinsics.checkNotNull(appExtraConfigBuild);
                    return appExtraConfigBuild;
                }
            };
            C1158850g9Y c1158850g9Y = c1159490gAa.LIZ;
            c1158850g9Y.LIZ = interfaceC1159680gAt;
            c1158850g9Y.LJI = new ILuckyDogDebugConfig() { // from class: X.153c
                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final String getGeckoPpeEnv() {
                    C204992153b.LIZ();
                    return "";
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final String getPpeEnv() {
                    C204992153b.LIZIZ();
                    return "";
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final void setGeckoEnv(int i) {
                    C204992153b.LIZJ(i);
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final void setGeckoPpeEnv(String env) {
                    Intrinsics.checkNotNullParameter(env, "env");
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final void setPpeEnv(String env) {
                    Intrinsics.checkNotNullParameter(env, "env");
                }
            };
            c1158850g9Y.LIZIZ = new ILuckyDogDialogConfig() { // from class: X.1CxZ
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig
                public final boolean isDialogQueueEmpty() {
                    return !LIZ();
                }

                public final synchronized boolean LIZ() {
                    boolean z2;
                    boolean z3;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    z2 = true;
                    if (currentActivity != null && Intrinsics.areEqual(currentActivity.getLocalClassName(), "ShareCommandActivity")) {
                        C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "isDialogShowing true，为分享弹窗，不能弹");
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zIsAnyTriggerRunning = PopViewManager.isAnyTriggerRunning();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("popShowing = ");
                    sb3.append(zIsAnyTriggerRunning);
                    C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", StringBuilderCache.release(sb3));
                    if (!zIsAnyTriggerRunning && !z3) {
                        z2 = false;
                    }
                    return z2;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig
                public final boolean showNotification(INotificationRequest notificationRequest) {
                    Intrinsics.checkNotNullParameter(notificationRequest, "notificationRequest");
                    notificationRequest.show(new INotificationCallback() { // from class: X.1Cxc
                        @Override // com.bytedance.ug.sdk.luckydog.api.callback.INotificationCallback
                        public final void onDismiss() {
                            getClass();
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "showNotification() onDismiss()");
                        }

                        @Override // com.bytedance.ug.sdk.luckydog.api.callback.INotificationCallback
                        public final void onNotificationNotShow() {
                            getClass();
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "showNotification() onNotificationNotShow()");
                        }

                        @Override // com.bytedance.ug.sdk.luckydog.api.callback.INotificationCallback
                        public final void onShow() {
                            getClass();
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "showNotification() onShow()");
                        }
                    });
                    return true;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig
                public final boolean showDialog(IDialogRequest dialogRequest) {
                    IGoldBoosterService iGoldBoosterServiceLIZ;
                    Intrinsics.checkNotNullParameter(dialogRequest, "dialogRequest");
                    if (LuckyDogDialogOptAB.LIZ()) {
                        C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "showDialog() 新逻辑，走新的逻辑");
                        Activity mainActivity = ActivityStack.getMainActivity();
                        if ((mainActivity instanceof FragmentActivity) && HomepageCommonService.LJII().isHomeDialogTriggerEnable((FragmentActivity) mainActivity)) {
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "showDialog()冷起队列还没开始触发，return false EnterHomeTrigger has not trigger");
                            return false;
                        }
                        Activity topActivity = ActivityStack.getTopActivity();
                        if (topActivity != 0 && !topActivity.isDestroyed() && (topActivity instanceof LifecycleOwner)) {
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "showDialog() 赋值dialogRequest，并触发trigger");
                            C2251421CxV.LIZIZ = dialogRequest;
                            C2251421CxV.LIZJ = System.currentTimeMillis();
                            String strValueOf = String.valueOf(dialogRequest.LIZIZ());
                            String strLIZ = dialogRequest.LIZ();
                            JSONObject jSONObject = new JSONObject();
                            if (strValueOf == null) {
                                strValueOf = "";
                            }
                            try {
                                jSONObject.put("pop_id", strValueOf);
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                jSONObject.put("pop_key", strLIZ);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("luckydog_dialog_dy_trigger", jSONObject, "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "onDialogTrigger", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                                C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "onDialogTrigger() luckydog_dialog_dy_trigger, params = " + jSONObject);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc9", "oditri", "java/lang/Throwable", ProfileManager.VERSION);
                                C1147990fs2.LIZIZ("LuckyDialogRegistryNew", th.getLocalizedMessage());
                            }
                            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, topActivity, (LifecycleOwner) topActivity), LuckyDogTrigger.LIZ);
                            return true;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("showDialog() activity条件不满足；activity is LifecycleOwner ? ");
                        sb3.append(topActivity instanceof LifecycleOwner);
                        C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", StringBuilderCache.release(sb3));
                        return false;
                    }
                    C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "showDialog() 没有命中实验，走旧逻辑");
                    if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceBusinessServiceImpl.LIZ().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                        Activity mainActivity2 = ActivityStack.getMainActivity();
                        if ((mainActivity2 instanceof FragmentActivity) && HomepageCommonService.LJII().isHomeDialogTriggerEnable((FragmentActivity) mainActivity2)) {
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "Unsafe State, EnterHomeTrigger has not trigger");
                            return false;
                        }
                        if (!Intrinsics.areEqual(GoldBoosterDowngradeImpl.LIZ().luckyCatVisibleChange().getValue(), Boolean.FALSE) && (iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ()) != null && iGoldBoosterServiceLIZ.isTaskTabPageVisible()) {
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "Optional State 且选中任务tab，不能弹");
                            return false;
                        }
                        if (LIZ()) {
                            C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "isDialogShowing true，不能弹");
                            return false;
                        }
                        C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "Safe State");
                        dialogRequest.show(new IDialogCallback() { // from class: X.19nR
                            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                            public final void onDialogNotShow() {
                                C21687519nS scene = C21687519nS.LIZ;
                                Intrinsics.checkNotNullParameter(scene, "scene");
                                PopViewManagerDelegate.LJIILL(scene);
                            }

                            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                            public final void onDismiss() {
                                C21687519nS scene = C21687519nS.LIZ;
                                Intrinsics.checkNotNullParameter(scene, "scene");
                                PopViewManagerDelegate.LJIILL(scene);
                            }

                            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
                            public final void onShow() {
                                C21687519nS scene = C21687519nS.LIZ;
                                Intrinsics.checkNotNullParameter(scene, "scene");
                                PopViewManagerDelegate.LJIJI(scene);
                            }
                        });
                        return true;
                    }
                    C1147990fs2.LIZLLL("LuckyDogDialogDyLiteConfig", "Unsafe State, Not allowed to show");
                    return false;
                }
            };
            c1158850g9Y.LIZJ = new ILuckyDogShakeConfig() { // from class: X.18QF
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig
                public final void startScanTask() {
                    if (BDLocationConfig.getContext() == null) {
                        C1147990fs2.LIZLLL("LuckyDogShakeConfig", "startScanTask() locationSDK没有初始化，返回");
                        return;
                    }
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-lucky-scantask");
                    tokenCertWith.auth("tjud");
                    BDShakeHelper.startScanTask(tokenCertWith);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig
                public final void stopScanTask() {
                    if (BDLocationConfig.getContext() == null) {
                        C1147990fs2.LIZLLL("LuckyDogShakeConfig", "stopScanTask() locationSDK没有初始化，返回");
                    } else {
                        BDShakeHelper.stopScanTask();
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig
                public final Set<String> getGlobalDetectorBlackActivityList() {
                    String[] strArrLIZ;
                    C18DU c18du = C18DV.LIZ;
                    HashSet hashSet = new HashSet();
                    C18DU c18du2 = (C18DU) SettingsManager.getInstance().getValueSafely("aweme_lite_luckydog_config", C18DU.class, C18DV.LIZ);
                    if (c18du2 != null) {
                        strArrLIZ = c18du2.LIZ();
                    } else {
                        strArrLIZ = C15OO.LIZ;
                    }
                    if (strArrLIZ != null && strArrLIZ.length != 0) {
                        Iterator it = ArrayIteratorKt.iterator(strArrLIZ);
                        while (it.hasNext()) {
                            hashSet.add(it.next());
                        }
                    }
                    return hashSet;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig
                public final void startShakeUpload(String str4, final ILocationCallback iLocationCallback) {
                    ShakeUploadCallback shakeUploadCallback = new ShakeUploadCallback() { // from class: X.18QH
                        @Override // com.bytedance.bdlocation_impl.shake.ShakeUploadCallback
                        public final void onSuccess() {
                            ILocationCallback iLocationCallback2 = iLocationCallback;
                            if (iLocationCallback2 != null) {
                                iLocationCallback2.onSuccess();
                            }
                        }

                        @Override // com.bytedance.bdlocation_impl.shake.ShakeUploadCallback
                        public final void onError(BDLocationException bDLocationException) {
                            ILocationCallback iLocationCallback2 = iLocationCallback;
                            if (iLocationCallback2 != null) {
                                if (bDLocationException != null) {
                                    iLocationCallback2.onFail(bDLocationException.getCode(), bDLocationException.getMessage());
                                } else {
                                    iLocationCallback2.onFail(GeckoXAdapter.INVALID_BUCKET_ID, "");
                                }
                            }
                        }
                    };
                    if (BDLocationConfig.getContext() == null) {
                        C1147990fs2.LIZLLL("LuckyDogShakeConfig", "startShakeUpload() locationSDK没有初始化，返回");
                        return;
                    }
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-lucky-upload");
                    tokenCertWith.auth("eqxw");
                    BDShakeHelper.startShakeUpload(tokenCertWith, str4, null, shakeUploadCallback);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig
                public final void LIZ(String str4, JSONObject jSONObject, final C1153410g0m c1153410g0m) {
                    ShakeUploadCallback shakeUploadCallback = new ShakeUploadCallback() { // from class: X.18QG
                        @Override // com.bytedance.bdlocation_impl.shake.ShakeUploadCallback
                        public final void onSuccess() {
                            ILocationCallback iLocationCallback = c1153410g0m;
                            if (iLocationCallback != null) {
                                iLocationCallback.onSuccess();
                            }
                        }

                        @Override // com.bytedance.bdlocation_impl.shake.ShakeUploadCallback
                        public final void onError(BDLocationException bDLocationException) {
                            ILocationCallback iLocationCallback = c1153410g0m;
                            if (iLocationCallback != null) {
                                if (bDLocationException != null) {
                                    iLocationCallback.onFail(bDLocationException.getCode(), bDLocationException.getMessage());
                                } else {
                                    iLocationCallback.onFail(GeckoXAdapter.INVALID_BUCKET_ID, "");
                                }
                            }
                        }
                    };
                    if (BDLocationConfig.getContext() == null) {
                        C1147990fs2.LIZLLL("LuckyDogShakeConfig", "startShakeUpload() locationSDK没有初始化，返回");
                        return;
                    }
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-lucky-upload");
                    tokenCertWith.auth("eqxw");
                    BDShakeHelper.startShakeUpload(tokenCertWith, str4, jSONObject, shakeUploadCallback);
                }
            };
            c1158850g9Y.LIZLLL = new ILuckyDogShakeSensorConfig() { // from class: X.0gDI
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeSensorConfig
                public final void removeShakeListener(String str4) {
                    ICampaignShakeService iCampaignShakeServiceLJ = CampaignShakeServiceImpl.LJ();
                    if (iCampaignShakeServiceLJ != null) {
                        iCampaignShakeServiceLJ.LIZLLL();
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeSensorConfig
                public final boolean addShakeListener(String str4, int i, IShakeListener iShakeListener) {
                    ICampaignShakeService iCampaignShakeServiceLJ = CampaignShakeServiceImpl.LJ();
                    if (iCampaignShakeServiceLJ != null) {
                        iCampaignShakeServiceLJ.LIZIZ(iShakeListener);
                        return true;
                    }
                    return true;
                }
            };
            c1158850g9Y.LJ = new AnonymousClass1517() { // from class: X.0gBM
                @Override // X.AnonymousClass1517
                public final void LIZ() {
                }
            };
            c1158850g9Y.LJFF = new ILuckyDogActionExecutorConfig() { // from class: X.0evo
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogActionExecutorConfig
                public final ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> getRegisteredActionExecutor() {
                    ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> concurrentHashMap = new ConcurrentHashMap<>();
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    callScope.getCallResult().value = concurrentHashMap.put("watch_video", VideoTaskExecutor.class);
                    callScope.setHasMatched(true);
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        C1147990fs2.LIZ("LuckyDogActionExecutorConfig", "LuckyDogActionExecutorConfig onDefault");
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    Map<String, Class<?>> flameTaskExecutors = ((IFlameService) ServiceManager.get().getService(IFlameService.class)).getFlameTaskExecutors();
                    if (flameTaskExecutors != null) {
                        for (Map.Entry<String, Class<?>> entry : flameTaskExecutors.entrySet()) {
                            Class<?> value = entry.getValue();
                            if ((value instanceof Class) && value != null) {
                                concurrentHashMap.put(entry.getKey(), value);
                            }
                        }
                    }
                    return concurrentHashMap;
                }
            };
            c1158850g9Y.LJII = new ILuckyDogPrecisionFuseConfig() { // from class: X.0ilo
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogPrecisionFuseConfig
                public final void preciseFuseDrillPublishTest(String testMsg) {
                    Intrinsics.checkNotNullParameter(testMsg, "testMsg");
                    Context applicationContext = ActivityStack.getTopActivity().getApplicationContext();
                    IPublishDrillService iPublishDrillServiceLIZJ = PublishDrillServiceImpl.LIZJ();
                    Intrinsics.checkNotNullExpressionValue(iPublishDrillServiceLIZJ, "getService(...)");
                    if (!TextUtils.isEmpty(testMsg)) {
                        iPublishDrillServiceLIZJ.LIZ(applicationContext, testMsg);
                    }
                }
            };
            c1158850g9Y.LJIIIIZZ = new InterfaceC1161840gEN() { // from class: X.0Kcp
                @Override // X.InterfaceC1161840gEN
                public final void LIZ(List<String> prefetchUrls) {
                    Intrinsics.checkNotNullParameter(prefetchUrls, "prefetchUrls");
                    C1147990fs2.LIZLLL("LuckyDogCleanDataConfig", "clearPrefetchData() called;");
                    HybridLogger.INSTANCE.i("XView", "clearPrefetchData called by business", null, null);
                    Iterator<T> it = prefetchUrls.iterator();
                    while (it.hasNext()) {
                        PrefetchV2.INSTANCE.deleteCache$anniex_release(new PrefetchRequest((String) it.next(), FetchV3Method.METHOD_GET, null, null, null, false));
                    }
                }

                @Override // X.InterfaceC1161840gEN
                public final void LIZIZ(Context context, String str4, List storageKeys) {
                    String userId;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(storageKeys, "storageKeys");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("clearNativeStorage() called; bid = ");
                    sb3.append(str4);
                    C1147990fs2.LIZLLL("LuckyDogCleanDataConfig", StringBuilderCache.release(sb3));
                    HybridLogger.INSTANCE.i("XView", "clearNativeStorage called by business", null, null);
                    IHostExternalStorageDepend iHostExternalStorageDependLIZIZ = C0KVJ.LIZIZ();
                    INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(context);
                    XBaseRuntime.INSTANCE.getClass();
                    IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
                    if (iHostUserDepend != null) {
                        userId = iHostUserDepend.getUserId();
                    } else {
                        userId = null;
                    }
                    IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(context);
                    Iterator it = storageKeys.iterator();
                    while (it.hasNext()) {
                        String str5 = (String) it.next();
                        if (iHostExternalStorageDependLIZIZ != null) {
                            iHostExternalStorageDependLIZIZ.removeStorageValue(str5);
                        }
                        C525710Kco.LIZ(iNativeStorageProviderNativeStorage, str4, str5);
                        if (userId != null && userId.length() != 0) {
                            iUserDomainNativeStorageProviderUserDomainNativeStorage.LIZIZ(userId, str5);
                        }
                    }
                }
            };
            c1158850g9Y.LJIIIZ = new InterfaceC1153250g0W() { // from class: X.0esm
                @Override // X.InterfaceC1153250g0W
                public final boolean isWidgetInstalled(String widgetId) {
                    Intrinsics.checkNotNullParameter(widgetId, "widgetId");
                    AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(widgetId);
                    if (appWidgetKeyLIZIZ != null) {
                        AppWidgetUtils.LIZ.getClass();
                        AppWidgetUtils.LIZIZ().getClass();
                        boolean zLJIIIIZZ = InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ);
                        if (zLJIIIIZZ) {
                            return true;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("isWidgetInstalled called; widgetKey = ");
                        sb3.append(appWidgetKeyLIZIZ);
                        sb3.append(", isWidgetInstalled = ");
                        sb3.append(zLJIIIIZZ);
                        C1147990fs2.LIZLLL("LuckyDogWidgetConfig", StringBuilderCache.release(sb3));
                        return false;
                    }
                    return false;
                }

                @Override // X.InterfaceC1153250g0W
                public final void LIZ(JSONObject widgetInstallData, C1153240g0V callback) {
                    JSONObject jSONObjectOptJSONObject;
                    Intrinsics.checkNotNullParameter(widgetInstallData, "widgetInstallData");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    try {
                        String strOptString = widgetInstallData.optString("scene_name", "");
                        String strOptString2 = widgetInstallData.optString("enter_from", "");
                        String strOptString3 = widgetInstallData.optString("pass_control_level", LiveAudienceAvatarConfig.DEFAULT);
                        String strOptString4 = widgetInstallData.optString("guide_style_type", "none_guide");
                        String strOptString5 = widgetInstallData.optString("need_loading", ProfileManager.VERSION);
                        if (widgetInstallData.has("extra_params")) {
                            jSONObjectOptJSONObject = widgetInstallData.optJSONObject("extra_params");
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                        boolean zOptBoolean = widgetInstallData.optBoolean("need_frequency", false);
                        Intrinsics.checkNotNull(strOptString);
                        Intrinsics.checkNotNull(strOptString2);
                        Intrinsics.checkNotNull(strOptString4);
                        Intrinsics.checkNotNull(strOptString3);
                        Intrinsics.checkNotNull(strOptString5);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Default_");
                        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                        if (strTryGetDeviceId == null) {
                            strTryGetDeviceId = "empty";
                        }
                        sb3.append(strTryGetDeviceId);
                        sb3.append('_');
                        sb3.append(System.currentTimeMillis());
                        DesktopRequestData desktopRequestData = new DesktopRequestData(strOptString, strOptString2, strOptString4, strOptString3, strOptString5, StringBuilderCache.release(sb3), jSONObjectOptJSONObject);
                        try {
                            DesktopAppServiceImpl.LJIIZILJ().LJIILIIL(desktopRequestData.LIZ, desktopRequestData.getEnterFrom(), new InterfaceC1110430etS(desktopRequestData, callback, this) { // from class: X.0esk
                                public final DesktopRequestData a;
                                public String b = "";
                                public final /* synthetic */ InterfaceC1110000esl c;
                                public final /* synthetic */ C1110010esm d;

                                @Override // X.InterfaceC1110430etS
                                public final void LJIILIIL(C1110350etK sceneInfo) {
                                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                }

                                @Override // X.InterfaceC1110430etS
                                public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                                    Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                                    String str4 = desktopAppStatusChangeInfo.LIZIZ;
                                    String str5 = desktopAppStatusChangeInfo.LIZJ;
                                    if (Intrinsics.areEqual(str4, this.b) && Intrinsics.areEqual(str5, "install")) {
                                        this.c.LIZ(true);
                                        IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
                                        DesktopRequestData desktopRequestData2 = this.a;
                                        iDesktopAppServiceLJIIZILJ.LJIILL(desktopRequestData2.LIZ, desktopRequestData2.getEnterFrom(), this);
                                    }
                                }

                                @Override // X.InterfaceC1110430etS
                                public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                                    C1105450elQ.LIZJ(c1110350etK, c1110230et8);
                                }

                                @Override // X.InterfaceC1110430etS
                                public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                                    C1105450elQ.LIZ(c1110350etK, c1110250etA);
                                }

                                @Override // X.InterfaceC1110430etS
                                public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                                    C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
                                }

                                @Override // X.InterfaceC1110430etS
                                public final void LJ(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                    Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                                    this.b = String.valueOf(sceneInfo.LIZJ.LIZIZ());
                                }

                                @Override // X.InterfaceC1110430etS
                                public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                    Intrinsics.checkNotNullParameter(failType, "failType");
                                    this.c.LIZ(false);
                                    getClass();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("DesktopListener, onDesktopShowFailed。sceneInfo: sceneName is ");
                                    sb4.append(sceneInfo.LIZLLL.LIZ);
                                    sb4.append(", failType is ");
                                    sb4.append(failType);
                                    C1147990fs2.LIZLLL("LuckyDogWidgetConfig", StringBuilderCache.release(sb4));
                                    IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
                                    DesktopRequestData desktopRequestData2 = sceneInfo.LIZLLL;
                                    iDesktopAppServiceLJIIZILJ.LJIILL(desktopRequestData2.LIZ, desktopRequestData2.getEnterFrom(), this);
                                }

                                @Override // X.InterfaceC1110430etS
                                public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                                    Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                                    if (Intrinsics.areEqual(this.b, String.valueOf(sceneInfo.LIZJ.LIZIZ()))) {
                                        String str4 = desktopAppGuideClickInfo.LIZJ;
                                        if (Intrinsics.areEqual(str4, "close") || Intrinsics.areEqual(str4, "cancel")) {
                                            this.c.LIZ(false);
                                            getClass();
                                            C1147990fs2.LIZLLL("LuckyDogWidgetConfig", "DesktopListener, onDesktopAppInstallClick cancel.");
                                            IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
                                            DesktopRequestData desktopRequestData2 = sceneInfo.LIZLLL;
                                            iDesktopAppServiceLJIIZILJ.LJIILL(desktopRequestData2.LIZ, desktopRequestData2.getEnterFrom(), this);
                                        }
                                    }
                                }

                                {
                                    this.c = callback;
                                    this.d = this;
                                    this.a = desktopRequestData;
                                }
                            });
                            DesktopAppManager.INSTANCE.getClass();
                            DesktopAppManager.LJIIZILJ(zOptBoolean, desktopRequestData);
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc24", "ins2wid", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("installWidget error: ");
                            sb4.append(e.getMessage());
                            C1147990fs2.LIZLLL("LuckyDogWidgetConfig", StringBuilderCache.release(sb4));
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }

                @Override // X.InterfaceC1153250g0W
                public final void LIZIZ(JSONObject widgetInstallGuideData, C1153230g0U callback) {
                    JSONObject jSONObjectOptJSONObject;
                    Intrinsics.checkNotNullParameter(widgetInstallGuideData, "widgetInstallGuideData");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    try {
                        String strOptString = widgetInstallGuideData.optString("scene_name", "");
                        String strOptString2 = widgetInstallGuideData.optString("enter_from", "");
                        String strOptString3 = widgetInstallGuideData.optString("pass_control_level", LiveAudienceAvatarConfig.DEFAULT);
                        String strOptString4 = widgetInstallGuideData.optString("guide_style_type", "none_guide");
                        String strOptString5 = widgetInstallGuideData.optString("need_loading", ProfileManager.VERSION);
                        if (widgetInstallGuideData.has("extra_params")) {
                            jSONObjectOptJSONObject = widgetInstallGuideData.optJSONObject("extra_params");
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                        Intrinsics.checkNotNull(strOptString);
                        Intrinsics.checkNotNull(strOptString2);
                        Intrinsics.checkNotNull(strOptString4);
                        Intrinsics.checkNotNull(strOptString3);
                        Intrinsics.checkNotNull(strOptString5);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Default_");
                        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                        if (strTryGetDeviceId == null) {
                            strTryGetDeviceId = "empty";
                        }
                        sb3.append(strTryGetDeviceId);
                        sb3.append('_');
                        sb3.append(System.currentTimeMillis());
                        DesktopRequestData desktopRequestData = new DesktopRequestData(strOptString, strOptString2, strOptString4, strOptString3, strOptString5, StringBuilderCache.release(sb3), jSONObjectOptJSONObject);
                        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                        ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(callback, 4);
                        desktopAppManager.getClass();
                        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS962S0100000_25);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc24", "canswidins2gu", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("canShowWidgetInstallGuide error: ");
                        sb4.append(e.getMessage());
                        C1147990fs2.LIZLLL("LuckyDogWidgetConfig", StringBuilderCache.release(sb4));
                    }
                }
            };
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = new C1160510gCE();
            }
            C1160510gCE c1160510gCE = (C1160510gCE) callScope.getCallResult().value;
            C1159470gAY c1159470gAY = new C1159470gAY();
            c1159470gAY.LIZ.LIZIZ = new InterfaceC1159910gBG() { // from class: X.0g98
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v47, types: [T, java.lang.Boolean] */
                /* JADX WARN: Type inference failed for: r0v52, types: [T, java.lang.Boolean] */
                /* JADX WARN: Type inference failed for: r4v0, types: [T, X.0gAU] */
                @Override // X.InterfaceC1159910gBG
                public final C1158610g9A getExtraConfig() {
                    boolean zLIZLLL;
                    boolean zLIZIZ;
                    boolean z2;
                    boolean zBooleanValue;
                    Boolean boolValueOf;
                    ?? c1159430gAU = new C1159430gAU();
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        CallResult callResult = callScope2.getCallResult();
                        c1159430gAU.LIZ.LJJIIZI = false;
                        callResult.value = c1159430gAU;
                    }
                    callScope2.getCallResult();
                    Lazy lazy = LuckySdkInterceptOpt.LIZIZ;
                    c1159430gAU.LIZ.LJJIJIL = ((C961700b1Z) lazy.getValue()).LIZ();
                    lazy.getValue().getClass();
                    c1159430gAU.LIZ.getClass();
                    boolean zLIZ = IncentivePopupExperiment.LIZ();
                    C1158610g9A c1158610g9A = c1159430gAU.LIZ;
                    c1158610g9A.LJJIJL = zLIZ;
                    c1158610g9A.LIZIZ = false;
                    c1158610g9A.LIZJ = false;
                    c1158610g9A.LIZLLL = false;
                    c1158610g9A.LJIIZILJ = 2;
                    c1158610g9A.LJJIIJ = "https://mon.snssdk.com";
                    c1158610g9A.LJJIIJZLJL = false;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("red_packet_style", ABManager.getInstance().getIntValue(true, "polaris_ui_optimize_experiment", 31744, 0));
                        jSONObject.put("is_pop", true);
                        jSONObject.put("amount", 3800);
                        jSONObject.put("task_status", 1);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc26", "gredpac2defd", "java/lang/Throwable", ProfileManager.VERSION);
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("AwemeDog_");
                        sb3.append("LuckyHostCatAppConfig");
                        ALog.i(StringBuilderCache.release(sb3), message);
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    C1158610g9A c1158610g9A2 = c1159430gAU.LIZ;
                    c1158610g9A2.LJFF = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    c1158610g9A2.LJI = true;
                    try {
                        c1159430gAU.LIZ.LJII = new JSONObject("{\"calendar_url\": \"content://com.android.calendar/calendars\",\"calendar_event_url\": \"content://com.android.calendar/events\",\"calendar_remind_url\": \"content://com.android.calendar/reminders\",\"calendar_name\": \"ttLiteCalendar\",\"calendar_account_name\": \"ttLiteApp@bytedance.com\",\"calendar_account_type\": \"com.ss.android.ugc.aweme.lite\",\"calendar_display_name\": \"抖音极速版\",}");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc26", "gexcon", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C1158610g9A c1158610g9A3 = c1159430gAU.LIZ;
                    c1158610g9A3.LJIIIIZZ = 20000;
                    c1158610g9A3.LJIIIZ = 50;
                    c1158610g9A3.LJIIJJI = false;
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("snssdk");
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    sb4.append(appContextManager2.getAppId());
                    arrayList.add(StringBuilderCache.release(sb4));
                    C1156560g5r c1156560g5r = new C1156560g5r();
                    c1156560g5r.LIZ.LJFF = String.valueOf(appContextManager2.getAppId());
                    c1156560g5r.LIZ.LIZIZ = appContextManager2.getChannel();
                    c1156560g5r.LIZ.LJ = Long.valueOf(appContextManager2.getUpdateVersionCode());
                    String.valueOf(appContextManager2.getUpdateVersionCode());
                    c1156560g5r.LIZ.getClass();
                    c1156560g5r.LIZ.LIZLLL = Long.valueOf(appContextManager2.getVersionCode());
                    c1156560g5r.LIZ.LIZJ = appContextManager2.getVersionName();
                    String appName = appContextManager2.getAppName();
                    C1156550g5q c1156550g5q = c1156560g5r.LIZ;
                    c1156550g5q.LIZ = appName;
                    c1156550g5q.LJI = arrayList;
                    C1158610g9A c1158610g9A4 = c1159430gAU.LIZ;
                    c1158610g9A4.LJIJJLI = c1156550g5q;
                    c1158610g9A4.LJ = false;
                    c1159430gAU.LIZ.LJIILIIL = UGClipboardUtils.INSTANCE.canReadClipboard();
                    UgTaskPageData ugTaskPageDataLIZ = C1147950fry.LIZ();
                    if (ugTaskPageDataLIZ != null) {
                        zLIZLLL = ugTaskPageDataLIZ.LIZLLL();
                    } else {
                        zLIZLLL = true;
                    }
                    c1159430gAU.LIZ.LJIIL = zLIZLLL;
                    int intValue = SettingsManager.getInstance().getIntValue("aweme_lite_webview_render_process_gone_mode", 3);
                    C1158610g9A c1158610g9A5 = c1159430gAU.LIZ;
                    c1158610g9A5.LJIJI = intValue;
                    c1158610g9A5.LJIILJJIL = true;
                    C2024907pk c2024907pk = C2025007pl.LIZIZ;
                    if (c2024907pk != null) {
                        zLIZIZ = c2024907pk.LIZIZ();
                    } else {
                        zLIZIZ = C2025007pl.LIZ.LIZIZ();
                    }
                    C1147990fs2.LIZLLL("LuckyHostCatAppConfig", "getExtraConfig() 自动读取邀请码开关，enableAutoReadInviteCode = " + zLIZIZ);
                    C1158610g9A c1158610g9A6 = c1159430gAU.LIZ;
                    c1158610g9A6.LJIILL = zLIZIZ;
                    c1158610g9A6.LJJIIZ = true;
                    int i = C237400p7.LIZ;
                    if ((4 & i) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c1158610g9A6.LJJIJIIJI = z2;
                    UgTaskPageData ugTaskPageDataLIZ2 = C1147950fry.LIZ();
                    if (ugTaskPageDataLIZ2 != null && (boolValueOf = Boolean.valueOf(ugTaskPageDataLIZ2.LJ())) != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else {
                        CallScope callScope3 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        callScope3.getCallResult().value = Boolean.TRUE;
                        callScope3.setHasMatched(true);
                        if (!callScope3.getHasMatched()) {
                            callScope3.getCallResult().value = Boolean.FALSE;
                        }
                        zBooleanValue = ((Boolean) callScope3.getCallResult().value).booleanValue();
                    }
                    C1147990fs2.LIZLLL("LuckyHostCatAppConfig", "getExtraConfig() forbidPreloadXBridge = " + zBooleanValue);
                    c1159430gAU.LIZ.LJJIJ = zBooleanValue;
                    if ((i & 8) > 0) {
                        c1159430gAU.LIZ.LJJIJIIJIL = true;
                    }
                    int i2 = C010F.LIZ;
                    if (C010F.LIZ(2)) {
                        c1159430gAU.LIZ.LJIIJ = true;
                    }
                    C1158610g9A c1158610g9A7 = c1159430gAU.LIZ;
                    Intrinsics.checkNotNull(c1158610g9A7);
                    return c1158610g9A7;
                }
            };
            LuckyCatShareConfig luckyCatShareConfig = new LuckyCatShareConfig();
            C1158790g9S c1158790g9S = c1159470gAY.LIZ;
            c1158790g9S.LIZLLL = luckyCatShareConfig;
            c1158790g9S.LJI = iLuckyCatUIConfigLIZJ;
            c1158790g9S.LJ = new InterfaceC1159610gAm() { // from class: X.0g9p
                @Override // X.InterfaceC1159610gAm
                public final void LIZ(Context context, String str4, String str5, String str6, int i, JSONObject jSONObject, InterfaceC1145480fnz interfaceC1145480fnz) {
                    ILuckyHostDependApi iLuckyHostDependApiLJII2;
                    Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(ILuckyHostDependApi.class, false);
                    if (serviceFromMap2 != null) {
                        iLuckyHostDependApiLJII2 = (ILuckyHostDependApi) serviceFromMap2;
                    } else {
                        iLuckyHostDependApiLJII2 = LuckyHostDependDefaultImpl.LJII();
                    }
                    if (iLuckyHostDependApiLJII2 != null) {
                        iLuckyHostDependApiLJII2.LJI(context, str4, str5, jSONObject, interfaceC1145480fnz);
                    }
                }
            };
            AwemeCalendarManagerConfig awemeCalendarManagerConfig = new AwemeCalendarManagerConfig(application);
            C1158790g9S c1158790g9S2 = c1159470gAY.LIZ;
            c1158790g9S2.LIZJ = awemeCalendarManagerConfig;
            c1158790g9S2.LJJIFFI = new InterfaceC1109490erw() { // from class: X.0eqC
                @Override // X.InterfaceC1109490erw
                public final Map getAppendSchemaParams() {
                    String launchMode;
                    Pair[] pairArr = new Pair[1];
                    ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
                    if (iCoinStrategyParamsServiceLIZ == null || (launchMode = iCoinStrategyParamsServiceLIZ.getLaunchMode()) == null) {
                        launchMode = "enter_launch";
                    }
                    pairArr[0] = TuplesKt.to("launchMethod", launchMode);
                    return MapsKt__MapsKt.mutableMapOf(pairArr);
                }
            };
            c1158790g9S2.LJII = new InterfaceC1158710g9K() { // from class: X.0q5H
                public C1554810qSC LIZ;

                @Override // X.InterfaceC1158710g9K
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1158710g9K
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1158710g9K
                public final Map<String, String> getPrefix2AKMap() {
                    Map<String, String> map;
                    HashMap map2 = new HashMap();
                    map2.put("/obj/gecko-internal/eden/react_lynx/aweme_lite", "89f1b07c15461b520068877f1f4f7fc8");
                    map2.put("/obj/gecko-internal/11098/gecko/resource", "8faff8f3dd93ed1d49fa82ab998c8822");
                    map2.put("/obj/byte-gurd-source/11097/gecko/resource", "ddbf1ed8ac706066a27f42ca4aa198d3");
                    boolean zAreEqual = Intrinsics.areEqual("online", GeckoUtils.getGeckoXDeployment());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getPrefix2AKMap() called 为线上，geckoOnline = ");
                    sb3.append(zAreEqual);
                    sb3.append(", 配置线上ak: ");
                    sb3.append("f223c6c03fc71345c464c6bac69ed8a8");
                    C1147990fs2.LIZLLL("LuckyCatGeckoConfig", StringBuilderCache.release(sb3));
                    map2.put("/obj/byte-gurd-source/eden/react_lynx/aweme_lite", "f223c6c03fc71345c464c6bac69ed8a8");
                    UgTaskPageData ugTaskPageDataLIZ = C1147950fry.LIZ();
                    if (ugTaskPageDataLIZ == null || (map = ugTaskPageDataLIZ.LJFF()) == null) {
                        map = new HashMap<>();
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getPrefix2AKMap() it.size = ");
                    sb4.append(map.size());
                    C1147990fs2.LIZLLL("LuckyCatGeckoConfig", StringBuilderCache.release(sb4));
                    map2.putAll(map);
                    return map2;
                }

                @Override // X.InterfaceC1158710g9K
                public final Map<String, String> getAk2FileDirMap() {
                    Map<String, String> map;
                    HashMap map2 = new HashMap();
                    StringBuilder sb3 = StringBuilderCache.get();
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager2.getApplicationContext()).getAbsolutePath());
                    sb3.append("/offlineX");
                    String strRelease = StringBuilderCache.release(sb3);
                    map2.put("89f1b07c15461b520068877f1f4f7fc8", strRelease);
                    map2.put("f223c6c03fc71345c464c6bac69ed8a8", strRelease);
                    map2.put("ddbf1ed8ac706066a27f42ca4aa198d3", strRelease);
                    map2.put("8faff8f3dd93ed1d49fa82ab998c8822", strRelease);
                    map2.put("2373bbcf94c1b893dad48961d0a2d086", strRelease);
                    map2.put("2d15e0aa4fe4a5c91eb47210a6ddf467", strRelease);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager2.getApplicationContext()).getAbsolutePath());
                    sb4.append("/luckycat_gecko_root_dir");
                    String strRelease2 = StringBuilderCache.release(sb4);
                    map2.put("5732db7721bbec6f51a3dde6714837a2", strRelease2);
                    map2.put("790726a9aad935da182d7f2de6d4140e", strRelease2);
                    UgTaskPageData ugTaskPageDataLIZ = C1147950fry.LIZ();
                    if (ugTaskPageDataLIZ == null || (map = ugTaskPageDataLIZ.LIZ()) == null) {
                        map = new HashMap<>();
                    }
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!map2.containsKey(entry.getKey())) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("getAk2FileDirMap() it.ak=");
                            sb5.append(entry.getKey());
                            sb5.append(", it.fileDir=");
                            sb5.append(entry.getValue());
                            C1147990fs2.LIZLLL("LuckyCatGeckoConfig", StringBuilderCache.release(sb5));
                            map2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    return map2;
                }

                @Override // X.InterfaceC1158710g9K
                public final void LIZLLL(String str4) {
                    if (!TextUtils.isEmpty(str4)) {
                        IHunterPreActiveService.LIZ.getClass();
                        C1561810qdU.LIZIZ.LIZ("lucky_page_show", str4, new ArrayList());
                    }
                }

                @Override // X.InterfaceC1158710g9K
                public final WebResourceResponse shouldInterceptRequest(WebView webView, String str4) {
                    WebResourceResponse webResourceResponseLIZ;
                    C1532150pre c1532150pre;
                    if (this.LIZ == null && (c1532150pre = C1532150pre.LJ) != null) {
                        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                        C1540570q5E c1540570q5E = new C1540570q5E(appContextManager2.getApplicationContext());
                        c1540570q5E.LIZIZ = c1532150pre.LIZ();
                        c1540570q5E.LIZJ = appContextManager2.getVersionName();
                        String str5 = C1532120prb.LIZ;
                        c1540570q5E.LJIIIZ = "gecko.zijieapi.com";
                        c1540570q5E.LJI = C1532150pre.LIZJ();
                        c1540570q5E.LJIIJ = C438890H2u.LIZIZ();
                        c1540570q5E.LJII = Arrays.asList(Uri.fromFile(c1532150pre.LJI()));
                        this.LIZ = new C1554810qSC(new C1540590q5G(c1540570q5E));
                    }
                    C1554810qSC c1554810qSC = this.LIZ;
                    if (c1554810qSC != null && (webResourceResponseLIZ = c1554810qSC.LIZ(webView, str4)) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("get cache from gecko: ");
                        sb3.append(str4);
                        C1147990fs2.LIZLLL("LuckyCatGeckoConfig", StringBuilderCache.release(sb3));
                        return webResourceResponseLIZ;
                    }
                    return null;
                }
            };
            c1158790g9S2.LJIIIIZZ = new InterfaceC1159520gAd() { // from class: X.0g9V
                @Override // X.InterfaceC1159520gAd
                public final void LIZ(Activity activity, JSONObject jSONObject, InterfaceC1159930gBI interfaceC1159930gBI) {
                    if (activity != null) {
                        C1147990fs2.LIZLLL("LuckyCatQrScanConfig", "startQrScan() called; extra = " + jSONObject);
                        IQrCodeService iQrCodeServiceLJIIJJI = QrCodeImpl.LJIIJJI();
                        if (jSONObject != null) {
                            try {
                                if (!jSONObject.optBoolean("dylite_auto_jump", true)) {
                                    C1158940g9h c1158940g9h = new C1158940g9h(this, interfaceC1159930gBI);
                                    C1158890g9c c1158890g9c = C1159590gAk.LIZ;
                                    synchronized (c1158890g9c) {
                                        c1158890g9c.LIZ = c1158940g9h;
                                    }
                                    if (iQrCodeServiceLJIIJJI != null) {
                                        iQrCodeServiceLJIIJJI.openQRCodeScanActivity(activity, true, 100010);
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc35", "stqrsca", "java/lang/Throwable", ProfileManager.VERSION);
                                C1147990fs2.LIZLLL("LuckyCatQrScanConfig", "startQrScan() called; e.msg" + th.getLocalizedMessage());
                            }
                        }
                        if (iQrCodeServiceLJIIJJI != null) {
                            iQrCodeServiceLJIIJJI.openQRCodeScanActivity(activity, true);
                        }
                    }
                }
            };
            c1158790g9S2.LJIIIZ = new InterfaceC1159630gAo() { // from class: X.0gAp
                @Override // X.InterfaceC1159630gAo
                public final void LIZ() {
                }

                @Override // X.InterfaceC1159630gAo
                public final void LIZIZ(String str4, final InterfaceC1159920gBH interfaceC1159920gBH) {
                    Activity currentActivity;
                    if (str4 != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                        TTCJPayUtils.Companion.getInstance().authAlipay(currentActivity, str4, true, new TTCJPayAlipayAuthCallback() { // from class: X.0gAq
                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback
                            public final void onAuthResult(final Map<String, String> map) {
                                final InterfaceC1159920gBH interfaceC1159920gBH2 = interfaceC1159920gBH;
                                Worker.postMain(new Runnable() { // from class: X.0gAr
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Map<String, String> map2 = map;
                                        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                        JSONObject jSONObject = new JSONObject(map2);
                                        InterfaceC1159920gBH interfaceC1159920gBH3 = interfaceC1159920gBH2;
                                        if (interfaceC1159920gBH3 != null) {
                                            interfaceC1159920gBH3.onSuccess(jSONObject);
                                        }
                                    }
                                });
                            }
                        });
                    }
                }
            };
            c1158790g9S2.LJIIJ = interfaceC1159620gAnLJFF;
            LuckyCatPermissionConfig luckyCatPermissionConfig = new LuckyCatPermissionConfig();
            C1158790g9S c1158790g9S3 = c1159470gAY.LIZ;
            c1158790g9S3.LJIIJJI = luckyCatPermissionConfig;
            c1158790g9S3.LJIILIIL = interfaceC968180bC1LIZIZ;
            c1158790g9S3.LJIIL = new InterfaceC1159380gAP() { // from class: X.0qp5
                @Override // X.InterfaceC1159380gAP
                public final AdWebViewDownloadManager LIZIZ() {
                    AdWebViewDownloadManager webViewDownloadManager = AppDownloadServiceDelegate.LJIIL().getWebViewDownloadManager();
                    Intrinsics.checkNotNullExpressionValue(webViewDownloadManager, "getWebViewDownloadManager(...)");
                    return webViewDownloadManager;
                }

                @Override // X.InterfaceC1159380gAP
                public final LuckyCatAppDownloadImpl LIZ(InterfaceC1525430pgo interfaceC1525430pgo) {
                    if (interfaceC1525430pgo != null) {
                        return new LuckyCatAppDownloadImpl(interfaceC1525430pgo);
                    }
                    return null;
                }
            };
            InterfaceC1158620g9B interfaceC1158620g9B = new InterfaceC1158620g9B() { // from class: X.0pj7
                {
                    new WeakHashMap();
                }

                @Override // X.InterfaceC1158620g9B
                public final void LJFF(Application application3) {
                    if (application3 != null) {
                        HybridMultiMonitor.getInstance().init(application3);
                    }
                }

                @Override // X.InterfaceC1158620g9B
                public final void destroy(WebView webView) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().destroy(webView);
                }

                @Override // X.InterfaceC1158620g9B
                public final void goBack(WebView webView) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().goBack(webView);
                }

                @Override // X.InterfaceC1158620g9B
                public final void handleViewCreate(WebView webView) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().handleViewCreate(webView);
                }

                @Override // X.InterfaceC1158620g9B
                public final void onAttachedToWindow(WebView webView) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().onAttachedToWindow(webView);
                }

                @Override // X.InterfaceC1158620g9B
                public final void reload(WebView webView) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().reload(webView);
                }

                @Override // X.InterfaceC1158620g9B
                public final void LIZIZ(WebView webView, String str4) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().onLoadUrl(webView, str4);
                }

                @Override // X.InterfaceC1158620g9B
                public final void forceReport(WebView webView, String str4) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().forceReport(webView, str4);
                }

                @Override // X.InterfaceC1158620g9B
                public final void onPageFinished(WebView webView, String str4) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().onPageFinished(webView, str4);
                }

                @Override // X.InterfaceC1158620g9B
                public final void onPageStarted(WebView webView, String str4) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().onPageStarted(webView, str4);
                }

                @Override // X.InterfaceC1158620g9B
                public final void onProgressChanged(WebView webView, int i) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().onProgressChanged(webView, i);
                }

                @Override // X.InterfaceC1158620g9B
                public final void LIZLLL(WebView webView, C1157870g7y c1157870g7y) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    FetchError fetchError = new FetchError();
                    if (c1157870g7y != null) {
                        int i = c1157870g7y.LIZLLL;
                        fetchError.requestErrorCode = i;
                        String str4 = c1157870g7y.LIZJ;
                        fetchError.requestErrorMsg = str4;
                        fetchError.errorCode = i;
                        fetchError.errorMessage = str4;
                        fetchError.method = c1157870g7y.LIZ;
                        fetchError.url = c1157870g7y.LIZIZ;
                    }
                    WebViewMonitorHelper.getInstance().handleFetchError(webView, fetchError);
                }

                @Override // X.InterfaceC1158620g9B
                public final void LIZ(WebView webView, String str4) {
                    String str5;
                    if (LuckyCatConfigManager.getInstance().getAppInfo() != null) {
                        str5 = "luckycat_webview";
                    } else {
                        str5 = "";
                    }
                    IWebViewMonitorHelper.Config configBuildConfig = WebViewMonitorHelper.getInstance().buildConfig();
                    configBuildConfig.setMonitor(new HybridMonitorDefault());
                    configBuildConfig.setWebViewObjKeys(webView);
                    configBuildConfig.setBid(str5);
                    configBuildConfig.setIsNeedMonitor(LuckyCatConfigManager.getInstance().enableHybridMonitor());
                    configBuildConfig.setPerformanceReportAfterTTI();
                    if (!TextUtils.isEmpty(str4)) {
                        configBuildConfig.setVirtualAID(str4);
                    }
                    WebViewMonitorHelper.getInstance().addConfig(configBuildConfig);
                }

                @Override // X.InterfaceC1158620g9B
                public final void LJ(WebView webView, String str4, int i) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().reportEvent(webView, str4, i);
                }

                @Override // X.InterfaceC1158620g9B
                public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().handleRequestHttpError(webView, webResourceRequest, webResourceResponse);
                }

                @Override // X.InterfaceC1158620g9B
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().handleRequestError(webView, webResourceRequest, webResourceError);
                }

                @Override // X.InterfaceC1158620g9B
                public final void onReceivedError(WebView webView, int i, String str4, String str5) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().handleRequestError(webView, i, str4, str5);
                }

                @Override // X.InterfaceC1158620g9B
                public final void LIZJ(WebView webView, String str4, String str5, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().customReport(webView, str4, str5, jSONObject, jSONObject2, jSONObject3, null, i);
                }

                @Override // X.InterfaceC1158620g9B
                public final void LJI(WebView webView, String str4, String str5, String str6, String str7, String str8, String str9) {
                    if (!LuckyCatConfigManager.getInstance().enableHybridMonitor()) {
                        return;
                    }
                    WebViewMonitorHelper.getInstance().customReport(webView, str4, str5, str6, str7, str8, str9);
                }
            };
            C1158790g9S c1158790g9S4 = c1159470gAY.LIZ;
            c1158790g9S4.LJIILJJIL = interfaceC1158620g9B;
            c1158790g9S4.LJIILL = interfaceC1159510gAcLIZ;
            InterfaceC1159940gBJ interfaceC1159940gBJ = new InterfaceC1159940gBJ() { // from class: X.0g6m
                @Override // X.InterfaceC1158690g9I
                public final void LIZ() {
                }

                @Override // X.InterfaceC1158690g9I
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1158690g9I
                public final void LJFF(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.InterfaceC1158690g9I
                public final PluginState LIZJ() {
                    return PluginState.LOADED;
                }

                @Override // X.InterfaceC1158690g9I
                public final List<String> LJII() {
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = null;
                    }
                    return (List) callScope2.getCallResult().value;
                }

                @Override // X.InterfaceC1159940gBJ
                public final void LIZLLL() {
                    C1147990fs2.LIZLLL("LuckyCatLynxConfig", "tryInitLynxAsync() called; ");
                    ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
                    if (iLynxServiceLIZLLL != null) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                        iLynxServiceLIZLLL.LIZIZ((Application) applicationContext, null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("tryInitBullet() 初始化lynx耗时: ");
                        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                        C1147990fs2.LIZLLL("LuckyCatLynxConfig", StringBuilderCache.release(sb3));
                        return;
                    }
                    C1147990fs2.LIZLLL("LuckyCatLynxConfig", "tryInitBullet() lynxService 为空了");
                }

                @Override // X.InterfaceC1158690g9I
                public final boolean LJ() {
                    ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
                    if (iLynxServiceLIZLLL != null) {
                        boolean zLIZ = iLynxServiceLIZLLL.LIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("isLynxInited() 是否初始化 isInit = ");
                        sb3.append(zLIZ);
                        C1147990fs2.LIZLLL("LuckyCatLynxConfig", StringBuilderCache.release(sb3));
                        boolean zIsDefaultBidReady = BulletSdk.INSTANCE.isDefaultBidReady();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("isLynxInited() bullet 是否初始化 = ");
                        sb4.append(zIsDefaultBidReady);
                        C1147990fs2.LIZLLL("LuckyCatLynxConfig", StringBuilderCache.release(sb4));
                        if (!zLIZ || !zIsDefaultBidReady) {
                            return false;
                        }
                        return true;
                    }
                    C1147990fs2.LIZLLL("LuckyCatLynxConfig", "isLynxInited() lynxService 为空了");
                    return false;
                }

                @Override // X.InterfaceC1158690g9I
                public final void onLynxViewCreated(Object obj) {
                    ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
                    if (iLynxServiceLIZLLL != null) {
                        iLynxServiceLIZLLL.onLynxViewCreated(obj);
                    }
                }

                @Override // X.InterfaceC1158690g9I
                public final void LJI(PageLoadReason reason, final InterfaceC1156970g6W initCallback) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(initCallback, "initCallback");
                    C1147990fs2.LIZLLL("LuckyCatLynxConfig", "tryInitLynxAsync() called; ");
                    ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
                    if (iLynxServiceLIZLLL != null) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                        iLynxServiceLIZLLL.LIZIZ((Application) applicationContext, new ILynxService.OnLynxInitialized() { // from class: X.0g6b
                            @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                            public final void onSuccess() {
                                initCallback.onInitSuccess();
                                getClass();
                                C1147990fs2.LIZLLL("LuckyCatLynxConfig", "init success in callback");
                            }

                            @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                            public final void onFailed(Throwable th) {
                                String message;
                                initCallback.LIZ();
                                getClass();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("init error ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb3.append(message);
                                C1147990fs2.LIZIZ("LuckyCatLynxConfig", StringBuilderCache.release(sb3));
                            }
                        });
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("tryInitBullet() 初始化lynx耗时: ");
                        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                        C1147990fs2.LIZLLL("LuckyCatLynxConfig", StringBuilderCache.release(sb3));
                        return;
                    }
                    C1147990fs2.LIZLLL("LuckyCatLynxConfig", "tryInitBullet() lynxService 为空了");
                }
            };
            C1158790g9S c1158790g9S5 = c1159470gAY.LIZ;
            c1158790g9S5.LJIIZILJ = interfaceC1159940gBJ;
            c1158790g9S5.LJIJ = new InterfaceC1159860gBB() { // from class: X.0g9u
                @Override // X.InterfaceC1159860gBB
                public final boolean isBulletInit() {
                    return BulletSdk.INSTANCE.isDefaultBidReady();
                }

                @Override // X.InterfaceC1159860gBB
                public final void tryInitBullet() {
                    BulletSdk.INSTANCE.ensureDefaultBidReady(AppContextManager.INSTANCE.getApplicationContext());
                }
            };
            c1158790g9S5.LJIILLIIL = c1160510gCE;
            c1158790g9S5.LJIJI = new InterfaceC1159890gBE() { // from class: X.0gAN
                /* JADX WARN: Type inference failed for: r1v0, types: [X.0gAO] */
                @Override // X.InterfaceC1159890gBE
                public final C1159370gAO LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    final LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
                    return new InterfaceC1157120g6l(lottieAnimationView) { // from class: X.0gAO
                        public final LottieAnimationView LIZ;

                        @Override // X.InterfaceC1157120g6l
                        public final LottieAnimationView getRealView() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC1157120g6l
                        public final void LIZ() {
                            this.LIZ.loop(true);
                        }

                        @Override // X.InterfaceC1157120g6l
                        public final void LIZIZ() {
                            this.LIZ.setAnimation("luckycat/luckycat_lynx_loading.json");
                        }

                        @Override // X.InterfaceC1157120g6l
                        public final void playAnimation() {
                            this.LIZ.playAnimation();
                        }

                        {
                            Intrinsics.checkNotNullParameter(lottieAnimationView, "lottieAnimationView");
                            this.LIZ = lottieAnimationView;
                        }
                    };
                }
            };
            c1158790g9S5.LJIJJ = new InterfaceC1159390gAQ() { // from class: X.153d
                @Override // X.InterfaceC1159390gAQ
                public final void getGeckoPpeEnv() {
                    C204992153b.LIZ();
                }

                @Override // X.InterfaceC1159390gAQ
                public final void getPpeEnv() {
                    C204992153b.LIZIZ();
                }

                @Override // X.InterfaceC1159390gAQ
                public final void setGeckoEnv(int i) {
                    C204992153b.LIZJ(i);
                }

                @Override // X.InterfaceC1159390gAQ
                public final void setGeckoPpeEnv(String env) {
                    Intrinsics.checkNotNullParameter(env, "env");
                }

                @Override // X.InterfaceC1159390gAQ
                public final void setPpeEnv(String env) {
                    Intrinsics.checkNotNullParameter(env, "env");
                }
            };
            InterfaceC1095680eVf interfaceC1095680eVf = new InterfaceC1095680eVf() { // from class: X.0gCw
                public final int LIZ = ScreenUtils.getStatusBarHeight();
                public final int LIZIZ = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);

                public static Map LIZ(Uri uri) {
                    String queryParameterSafely;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List<String> listSplit$default = null;
                    if (uri != null && (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "storage_keys")) != null) {
                        String strDecode = Uri.decode(queryParameterSafely);
                        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                        listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    }
                    INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(UGFileUtilsKt.getContext());
                    if (listSplit$default != null) {
                        for (String str4 : listSplit$default) {
                            Object storageItem = iNativeStorageProviderNativeStorage.getStorageItem(str4, "", "");
                            if (storageItem != null) {
                                linkedHashMap.put(str4, storageItem);
                            }
                        }
                    }
                    return linkedHashMap;
                }

                public static Map LIZIZ(Uri uri) {
                    String queryParameterSafely;
                    Object third;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List<String> listSplit$default = null;
                    if (uri != null) {
                        queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "user_domain_storage_keys");
                    } else {
                        queryParameterSafely = null;
                    }
                    ALog.i("getUserDomainStorage", queryParameterSafely);
                    if (queryParameterSafely != null) {
                        String strDecode = Uri.decode(queryParameterSafely);
                        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                        listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    }
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
                    if (listSplit$default != null) {
                        for (String str4 : listSplit$default) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str4);
                            sb3.append('-');
                            sb3.append(curUserId);
                            sb3.append("-nationalDay");
                            String strRelease = StringBuilderCache.release(sb3);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("storageKey:");
                            sb4.append(strRelease);
                            ALog.i("getUserDomainStorage", StringBuilderCache.release(sb4));
                            Triple<Boolean, Boolean, Object> userDomainStorageItem = iUserDomainNativeStorageProviderUserDomainNativeStorage.getUserDomainStorageItem("national-day-storage", strRelease, "getUserDomainStorage", "");
                            if (userDomainStorageItem != null && (third = userDomainStorageItem.getThird()) != null) {
                                linkedHashMap.put(str4, third);
                            }
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("user_domain_map:");
                    sb5.append(linkedHashMap);
                    ALog.i("getUserDomainStorage", StringBuilderCache.release(sb5));
                    return linkedHashMap;
                }

                @Override // X.InterfaceC1095680eVf
                public final Map<String, Object> getInjectData(String str4) {
                    int iLIZIZ;
                    Uri uri;
                    int iLIZIZ2;
                    int i;
                    String str5;
                    boolean z2;
                    FontMode fontMode;
                    String launchMode;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getInjectData() 链接url = ");
                    sb3.append(str4);
                    C1147990fs2.LIZLLL("LuckyCatLynxInjectDataConfig", StringBuilderCache.release(sb3));
                    HashMap map = new HashMap();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("LuckyCatLynxInjectDataConfig() getInjectData() 设置appVersinName和其他高度参数，appName = ");
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    sb4.append(appContextManager2.getVersionName());
                    C1147990fs2.LIZLLL("LuckyCatLynxInjectDataConfig", StringBuilderCache.release(sb4));
                    map.put("mainTabTotalHeight", Integer.valueOf(UIUtils.px2dip(appContextManager2.getApplicationContext(), this.LIZ + this.LIZIZ)));
                    map.put("mainTabNavbarHeight", Integer.valueOf(UIUtils.px2dip(appContextManager2.getApplicationContext(), this.LIZIZ)));
                    map.put("statusBarHeight", Integer.valueOf(UIUtils.px2dip(appContextManager2.getApplicationContext(), this.LIZ)));
                    Context applicationContext = appContextManager2.getApplicationContext();
                    int i2 = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Boolean bool = Boolean.TRUE;
                    c14he.getClass();
                    map.put("mainTabBottomBarHeight", Integer.valueOf(UIUtils.px2dip(applicationContext, C14HE.LJI(bool))));
                    C1147990fs2.LIZLLL("LuckyCatLynxInjectDataConfig", "GlobalProps inject data");
                    map.put("dylite_bottom_lucency", Boolean.valueOf(C14HE.LJJI()));
                    Context applicationContext2 = appContextManager2.getApplicationContext();
                    IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
                    int i3 = 0;
                    if (iHomepageServiceLJII != null) {
                        iLIZIZ = iHomepageServiceLJII.LIZIZ();
                    } else {
                        iLIZIZ = 0;
                    }
                    map.put("bottomTabBarHeight", Integer.valueOf(UIUtils.px2dip(applicationContext2, iLIZIZ)));
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc20", "ginjd", "java/lang/Exception", ProfileManager.VERSION);
                        C1147990fs2.LIZIZ("LuckyCatLynxInjectDataConfig", "Exception when parse schema");
                    }
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str4)) {
                        uri = Uri.parse(str4);
                    } else {
                        uri = null;
                    }
                    try {
                        int i4 = C1159270gAE.LIZ;
                        if (i4 > 0) {
                            map.put("mainTabNavbarHeight", Integer.valueOf(i4));
                        }
                        int i5 = C1159270gAE.LIZIZ;
                        if (i5 > 0) {
                            map.put("mainTabTotalHeight", Integer.valueOf(i5));
                        }
                        map.put("xTabHeight", Integer.valueOf(C1159270gAE.LIZJ));
                        AppContextManager appContextManager3 = AppContextManager.INSTANCE;
                        Context applicationContext3 = appContextManager3.getApplicationContext();
                        IHomepageService iHomepageServiceLJII2 = HomepageCommonService.LJII();
                        if (iHomepageServiceLJII2 != null) {
                            iLIZIZ2 = iHomepageServiceLJII2.LIZIZ();
                        } else {
                            iLIZIZ2 = 0;
                        }
                        map.put("bottomTabBarHeight", Integer.valueOf(UIUtils.px2dip(applicationContext3, iLIZIZ2)));
                        if (AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId())) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        map.put("isAssistRegister", Integer.valueOf(i));
                        ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
                        if (iCoinStrategyParamsServiceLIZ != null && (launchMode = iCoinStrategyParamsServiceLIZ.getLaunchMode()) != null) {
                            map.put("launchMethod", launchMode);
                        }
                        if (TiktokSkinHelper.isNightMode()) {
                            str5 = "DARK";
                        } else {
                            str5 = "LIGHT";
                        }
                        map.put("appTheme", str5);
                        map.put("channel", appContextManager3.getChannel());
                        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                            map.put("fontScale", Float.valueOf(fontMode.getFontScale()));
                            map.put("font_scale", Float.valueOf(fontMode.getFontScale()));
                            map.put("viewZoom", Float.valueOf(fontMode.getViewZoom()));
                        }
                        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
                        if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i3 = 1;
                        }
                        map.put("isPad", Integer.valueOf(i3));
                        map.putAll(C1542620q8X.LIZ(uri));
                        map.put("user_domain_storage_values", LIZIZ(uri));
                        map.put("storageValues", LIZ(uri));
                        map.put("is_android_fold", Integer.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() ? 1 : 0));
                        return map;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.awe1.luc20", "ginjd", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Exception when add props ");
                        sb5.append(e2);
                        C1147990fs2.LIZIZ("LuckyCatLynxInjectDataConfig", StringBuilderCache.release(sb5));
                        return map;
                    }
                }
            };
            C1158790g9S c1158790g9S6 = c1159470gAY.LIZ;
            c1158790g9S6.LJIJJLI = interfaceC1095680eVf;
            c1158790g9S6.LJIL = new InterfaceC1160050gBU() { // from class: X.0g9t
                @Override // X.InterfaceC1160050gBU
                public final void LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (SecLinkFacade.isSafeLinkEnable()) {
                        C1147990fs2.LIZLLL("LuckyCatSecLinkConfigure", "LuckyCatSecLinkConfigure() 已经可用，return");
                    } else {
                        C1147990fs2.LIZLLL("LuckyCatSecLinkConfigure", "LuckyCatSecLinkConfigure() 执行初始化");
                        SecLinkFacade.LIZIZ(context, String.valueOf(AppContextManager.INSTANCE.getAppId()), "zh");
                    }
                }
            };
            c1158790g9S6.LJJIII = new InterfaceC1566080qkN() { // from class: X.0qkM
                @Override // X.InterfaceC1566080qkN
                public final C776580URp LIZ(String openUrl) {
                    Intrinsics.checkNotNullParameter(openUrl, "openUrl");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("jumpAdPageThirdApp: openUrl=");
                    sb3.append(openUrl);
                    C1147990fs2.LIZLLL("LuckyCatAdTrackConfig", StringBuilderCache.release(sb3));
                    C1550150qKg c1550150qKg = new C1550150qKg();
                    c1550150qKg.LIZJ = openUrl;
                    C1549610qJo c1549610qJoLJIIJ = CommerceService.LJIILLIIL().LJIIJ(AppContextManager.INSTANCE.getApplicationContext(), c1550150qKg);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("jumpAdPageThirdApp: isSuccess=");
                    sb4.append(c1549610qJoLJIIJ.LIZ);
                    sb4.append(", code=");
                    sb4.append(c1549610qJoLJIIJ.LIZIZ);
                    C1147990fs2.LIZLLL("LuckyCatAdTrackConfig", StringBuilderCache.release(sb4));
                    return new C776580URp(c1549610qJoLJIIJ.LIZ, c1549610qJoLJIIJ.LIZIZ, "");
                }

                @Override // X.InterfaceC1566080qkN
                public final void LIZJ(String trackLabel, List<String> list) {
                    Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("reportAdMonitorEvent: trackLabel=");
                    sb3.append(trackLabel);
                    sb3.append(", trackUrlList=");
                    sb3.append(list.toString());
                    C1147990fs2.LIZLLL("LuckyCatAdTrackConfig", StringBuilderCache.release(sb3));
                    ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
                    if (iCommerceServiceLJIILLIIL != null) {
                        iCommerceServiceLJIILLIIL.LIZJ(trackLabel, list);
                    }
                }

                @Override // X.InterfaceC1566080qkN
                public final void LIZIZ(String midPageSchema, C1566100qkP callback) {
                    Intrinsics.checkNotNullParameter(midPageSchema, "midPageSchema");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("jumpAdMidPage: midPageSchema=");
                    sb3.append(midPageSchema);
                    C1147990fs2.LIZLLL("LuckyCatAdTrackConfig", StringBuilderCache.release(sb3));
                    Activity topActivity = LifecycleSDK.getTopActivity();
                    if (topActivity == null) {
                        C1147990fs2.LIZLLL("LuckyCatAdTrackConfig", "jumpAdMidPage: top activity is null");
                        callback.LIZ("top activity is null");
                        return;
                    }
                    IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                    if (iAdContainerServiceLIZIZ != null) {
                        C1550360qL1 c1550360qL1 = new C1550360qL1(topActivity);
                        c1550360qL1.LIZIZ = midPageSchema;
                        if (iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1) != null) {
                            C1147990fs2.LIZLLL("LuckyCatAdTrackConfig", "jumpAdMidPage: onSuccess");
                            callback.LIZIZ();
                            return;
                        }
                    }
                    C1147990fs2.LIZLLL("LuckyCatAdTrackConfig", "jumpAdMidPage: onLoadFail");
                    callback.LIZ("mid page load fail");
                }
            };
            c1158790g9S6.LJJ = new InterfaceC1160040gBT() { // from class: X.0WMW
                @Override // X.InterfaceC1160040gBT
                public final void LIZ() {
                    MSManager mSManager = MSManagerUtils.get(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    if (mSManager != null) {
                        mSManager.report("lucky_ug_container");
                    }
                }
            };
            c1158790g9S6.LJJII = new InterfaceC1151450fxc() { // from class: X.0gEB
                @Override // X.InterfaceC1151450fxc
                public final int LIZIZ() {
                    int i;
                    C19343610fH c19343610fH = C19343610fH.LIZIZ;
                    int iLIZLLL = c19343610fH.LIZIZ().LIZLLL();
                    int i2 = 0;
                    if (iLIZLLL == 3) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        C1147990fs2.LIZIZ("LuckyCatContactConfig", "context is null");
                        return i;
                    }
                    boolean z2 = !ActivityCompat.shouldShowRequestPermissionRationale(currentActivity, "android.permission.READ_CONTACTS");
                    boolean zLJIIIIZZ = c19343610fH.LIZIZ().LJIIIIZZ();
                    int i3 = 2;
                    if (iLIZLLL == 1) {
                        if (!zLJIIIIZZ) {
                            i2 = 2;
                        }
                        i = i2;
                    } else {
                        if (iLIZLLL != 2) {
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("checkPermission permission:");
                        sb3.append(i3);
                        sb3.append("state:");
                        sb3.append(iLIZLLL);
                        sb3.append("isForeverRefuse:");
                        sb3.append(z2);
                        sb3.append("isDidContactDialogRefused:");
                        sb3.append(zLJIIIIZZ);
                        C1147990fs2.LIZLLL("LuckyCatContactConfig", StringBuilderCache.release(sb3));
                        return i3;
                    }
                    i3 = i;
                    StringBuilder sb32 = StringBuilderCache.get();
                    sb32.append("checkPermission permission:");
                    sb32.append(i3);
                    sb32.append("state:");
                    sb32.append(iLIZLLL);
                    sb32.append("isForeverRefuse:");
                    sb32.append(z2);
                    sb32.append("isDidContactDialogRefused:");
                    sb32.append(zLJIIIIZZ);
                    C1147990fs2.LIZLLL("LuckyCatContactConfig", StringBuilderCache.release(sb32));
                    return i3;
                }

                @Override // X.InterfaceC1151450fxc
                public final void LIZ(C1151440fxb c1151440fxb) {
                    C19343610fH c19343610fH = C19343610fH.LIZIZ;
                    if (c19343610fH.LIZIZ().LIZLLL() != 3) {
                        c1151440fxb.LIZ(2);
                        return;
                    }
                    InterfaceC1161740gED interfaceC1161740gEDLJIILJJIL = c19343610fH.LJIILJJIL();
                    C821170W3c c821170W3c = new C821170W3c();
                    c821170W3c.LIZIZ = 3;
                    c821170W3c.LIZLLL = new ALambdaS550S0200000_25(this, c1151440fxb, 26);
                    c821170W3c.LJ = new ALambdaS498S0200000_25(c1151440fxb, this, 16);
                    c821170W3c.LJFF = new ALambdaS856S0100000_25(this, 122);
                    c821170W3c.LJI = new ALambdaS856S0100000_25(this, 123);
                    interfaceC1161740gEDLJIILJJIL.LIZ(new C821200W3f(c821170W3c));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1151450fxc
                public final void LIZLLL(final C1151430fxa c1151430fxa) {
                    C1147990fs2.LIZLLL("LuckyCatContactConfig", "requestContactsPermission start");
                    final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == 0) {
                        C1147990fs2.LIZIZ("LuckyCatContactConfig", "context is null");
                        return;
                    }
                    C19343610fH c19343610fH = C19343610fH.LIZIZ;
                    int iLIZLLL = c19343610fH.LIZIZ().LIZLLL();
                    boolean zLJIIIIZZ = c19343610fH.LIZIZ().LJIIIIZZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestContactsPermission start, state=");
                    sb3.append(iLIZLLL);
                    sb3.append(", isDidContactDialogRefused=");
                    sb3.append(zLJIIIIZZ);
                    C1147990fs2.LIZLLL("LuckyCatContactConfig", StringBuilderCache.release(sb3));
                    if (iLIZLLL == 1 && zLJIIIIZZ) {
                        if (currentActivity instanceof LifecycleOwner) {
                            c19343610fH.LIZIZ().LIZJ((LifecycleOwner) currentActivity, new ALambdaS498S0200000_25(this, c1151430fxa, 15));
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("requestContactsPermission activity:");
                            sb4.append(currentActivity);
                            C1147990fs2.LIZLLL("LuckyCatContactConfig", StringBuilderCache.release(sb4));
                        }
                        C0HAM.LJFF(currentActivity);
                        return;
                    }
                    C0W3K c0w3kLIZIZ = c19343610fH.LIZIZ();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contacts_luckydog_request_contacts_access");
                    tokenCertWith.auth("wsef");
                    C1146250fpE c1146250fpE = new C1146250fpE();
                    c1146250fpE.LIZJ("homepage_follow");
                    c1146250fpE.LJ("empty");
                    C0W32 c0w32 = new C0W32(currentActivity, tokenCertWith, c1146250fpE.LIZ());
                    c0w32.LJ = new InterfaceC19353310gq() { // from class: X.0gEC
                        @Override // X.InterfaceC19353310gq
                        public final void onSuccess() {
                            boolean z2 = !ActivityCompat.shouldShowRequestPermissionRationale(currentActivity, "android.permission.READ_CONTACTS");
                            getClass();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("request success");
                            sb5.append(z2);
                            C1147990fs2.LIZLLL("LuckyCatContactConfig", StringBuilderCache.release(sb5));
                            InterfaceC1161750gEE interfaceC1161750gEE = c1151430fxa;
                            if (interfaceC1161750gEE != null) {
                                interfaceC1161750gEE.LIZIZ(1);
                            }
                        }

                        @Override // X.InterfaceC19353310gq
                        public final void onFail() {
                            int iLIZLLL2 = C19343610fH.LIZIZ.LIZIZ().LIZLLL();
                            boolean z2 = !ActivityCompat.shouldShowRequestPermissionRationale(currentActivity, "android.permission.READ_CONTACTS");
                            getClass();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("requestContactsPermission fail isForeverRefuse:");
                            sb5.append(z2);
                            sb5.append("state:");
                            sb5.append(iLIZLLL2);
                            C1147990fs2.LIZLLL("LuckyCatContactConfig", StringBuilderCache.release(sb5));
                            if (iLIZLLL2 == 1) {
                                InterfaceC1161750gEE interfaceC1161750gEE = c1151430fxa;
                                if (interfaceC1161750gEE != null) {
                                    interfaceC1161750gEE.LIZIZ(0);
                                    return;
                                }
                                return;
                            }
                            InterfaceC1161750gEE interfaceC1161750gEE2 = c1151430fxa;
                            if (interfaceC1161750gEE2 == null) {
                                return;
                            }
                            interfaceC1161750gEE2.LIZIZ(2);
                        }
                    };
                    c0w32.LIZLLL = 3;
                    c0w32.LJFF = false;
                    c0w32.LJI = false;
                    c0w3kLIZIZ.LJI(c0w32.LIZ());
                }

                @Override // X.InterfaceC1151450fxc
                public final void LIZJ(List list, C1151460fxd c1151460fxd) throws JSONException {
                    String str4;
                    C1147990fs2.LIZLLL("LuckyCatContactConfig", "getDeviceContacts ");
                    int iLIZLLL = C19343610fH.LIZIZ.LIZIZ().LIZLLL();
                    if (iLIZLLL != 1 && iLIZLLL != 2) {
                        JSONObject jSONObject = new JSONObject();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            C968110bBu c968110bBuLIZJ = C19343610fH.LIZIZ.LJIILJJIL().LIZJ(str5);
                            JSONObject jSONObject2 = new JSONObject();
                            String str6 = null;
                            if (c968110bBuLIZJ != null) {
                                str4 = c968110bBuLIZJ.LIZIZ;
                            } else {
                                str4 = null;
                            }
                            jSONObject2.putOpt("phoneName", str4);
                            if (c968110bBuLIZJ != null) {
                                str6 = c968110bBuLIZJ.LIZJ;
                            }
                            jSONObject2.putOpt("phoneNumber", str6);
                            jSONObject.putOpt(str5, jSONObject2);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getDeviceContacts");
                        sb3.append(jSONObject);
                        C1147990fs2.LIZLLL("LuckyCatContactConfig", StringBuilderCache.release(sb3));
                        c1151460fxd.LIZJ(1, jSONObject);
                        return;
                    }
                    c1151460fxd.LIZJ(2, new JSONObject());
                    C1147990fs2.LIZLLL("LuckyCatContactConfig", "getDeviceContacts  no permission");
                }
            };
            c1158790g9S6.LJJI = new InterfaceC1159600gAl() { // from class: X.0g9v
                @Override // X.InterfaceC1159600gAl
                public final List<String> LIZ() {
                    return CollectionsKt__CollectionsKt.mutableListOf("x-text");
                }
            };
            c1158790g9S6.LIZ = new InterfaceC1159870gBC() { // from class: X.0gBD
                @Override // X.InterfaceC1159870gBC
                public final void LIZ() {
                    INativeMemoryCollectService iNativeMemoryCollectServiceLIZJ;
                    C1147990fs2.LIZLLL("LuckyMemoryCollectConfig", "startMemoryCollect");
                    Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(INativeMemoryCollectService.class, false);
                    if (serviceFromMap2 != null) {
                        iNativeMemoryCollectServiceLIZJ = (INativeMemoryCollectService) serviceFromMap2;
                    } else {
                        iNativeMemoryCollectServiceLIZJ = NativeMemoryCollectServiceImpl.LIZJ();
                    }
                    if (iNativeMemoryCollectServiceLIZJ != null) {
                        iNativeMemoryCollectServiceLIZJ.LIZ();
                    }
                }

                @Override // X.InterfaceC1159870gBC
                public final void LIZIZ() {
                    INativeMemoryCollectService iNativeMemoryCollectServiceLIZJ;
                    C1147990fs2.LIZLLL("LuckyMemoryCollectConfig", "stopMemoryCollect");
                    Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(INativeMemoryCollectService.class, false);
                    if (serviceFromMap2 != null) {
                        iNativeMemoryCollectServiceLIZJ = (INativeMemoryCollectService) serviceFromMap2;
                    } else {
                        iNativeMemoryCollectServiceLIZJ = NativeMemoryCollectServiceImpl.LIZJ();
                    }
                    if (iNativeMemoryCollectServiceLIZJ != null) {
                        iNativeMemoryCollectServiceLIZJ.LIZIZ();
                    }
                }
            };
            c1158790g9S6.LJFF = new InterfaceC1160030gBS() { // from class: X.0gA8
                @Override // X.InterfaceC1160030gBS
                public final void LIZ(C1160400gC3 callback) throws JSONException {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    RewardedAdSdkService.LIZ().ensureInitialized(UGFileUtilsKt.getContext());
                    callback.LIZ();
                }
            };
            C1159480gAZ c1159480gAZ = new C1159480gAZ();
            C1159010g9o c1159010g9o = c1159480gAZ.LIZ;
            c1159010g9o.LIZ = c1158880g9b2;
            c1159010g9o.LIZJ = c1158850g9Y;
            c1159010g9o.LIZIZ = c1158790g9S6;
            c1159010g9o.LIZLLL = false;
            c1159480gAZ.LIZ.LJ = false;
            c1159480gAZ.LIZ.LJFF = false;
            C1159010g9o c1159010g9o2 = c1159480gAZ.LIZ;
            Intrinsics.checkNotNullExpressionValue(c1159010g9o2, "build(...)");
            C1157360g79.LIZLLL(application, c1159010g9o2);
            C199997136y.LIZJ(application);
            if (LuckySdkInitAB.LIZ(128)) {
                LuckyDogSDK.tryPreloadSnapshot();
            }
            RouteMonitor.LJJJJLL().LJJJJL(new InterfaceC1254380idd() { // from class: X.0g7B
                @Override // X.InterfaceC1254380idd
                public final boolean LIZLLL(String str4) {
                    LuckyDogApiConfigManager.INSTANCE.getClass();
                    if ((LuckyDogApiConfigManager.LJIJJ != 8663 || (!Intrinsics.areEqual(str4, "shoot") && !Intrinsics.areEqual(str4, "publish"))) && C150M.LIZLLL.get(str4) == null) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1254380idd
                public void onEvent(String str4, JSONObject jSONObject, JSONObject jSONObject2) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    Boolean bool = Boolean.FALSE;
                    if (jSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    C1157360g79.onAppLogEvent("", str4, "", 0L, 0L, bool, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            });
            LuckyDogSDK.onDogPluginReady();
            C1160410gC4.LIZJ("LuckyCatSDK", "onLynxPluginReady");
            c1154750g2w.LJFF();
            XBaseRuntime.INSTANCE.setHostCacheDepend(new IHostCacheDepend() { // from class: X.0g9T
                public final LuckyCatShareConfig LIZ = new LuckyCatShareConfig();
                public final String LIZIZ = "LuckyDogHostCacheDepend";

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCacheDepend
                public final void onSaveText(Context context, boolean z2, String content) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(content, "content");
                    String str4 = this.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSaveText() called; isCached = ");
                    sb3.append(z2);
                    sb3.append(", content = ");
                    sb3.append(content);
                    C1147990fs2.LIZLLL(str4, StringBuilderCache.release(sb3));
                    if (z2) {
                        this.LIZ.LIZJ(content);
                    }
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCacheDepend
                public final void onSaveImage(Context context, boolean z2, String filePath) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    C1147990fs2.LIZLLL(this.LIZIZ, "onSaveImage() called; isCached = " + z2 + ", filePath = " + filePath);
                    if (z2 && !TextUtils.isEmpty(filePath)) {
                        try {
                            File file = new File(filePath);
                            LuckyCatShareConfig luckyCatShareConfig2 = this.LIZ;
                            file.getName();
                            luckyCatShareConfig2.LIZLLL(filePath);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.bul41", "osaim", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C1147990fs2.LIZLLL(this.LIZIZ, String.valueOf(thM1869exceptionOrNullimpl));
                        }
                    }
                }
            });
            LuckyDogSDK.onDogPluginReady();
            this.b = true;
            LJIJI();
            IMotionDetector iMotionDetector = C1161180gDJ.LIZ;
            Context applicationContext = application.getApplicationContext();
            if ((applicationContext instanceof Application) && (application2 = (Application) applicationContext) != null) {
                application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0gDK
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(outState, "outState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        Uri schema;
                        String string;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        AbsBulletContainerActivity absBulletContainerActivityLIZ = C1161180gDJ.LIZ(activity);
                        if (absBulletContainerActivityLIZ != null && (schema = absBulletContainerActivityLIZ.getSchema()) != null && (string = schema.toString()) != null && C1161180gDJ.LIZJ(string) && (activity instanceof LifecycleOwner)) {
                            C1147990fs2.LIZ("ShakeDisableUtils", "campaign share disable, intercept native shake");
                            C1161180gDJ.LIZIZ();
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        Uri schema;
                        String string;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        AbsBulletContainerActivity absBulletContainerActivityLIZ = C1161180gDJ.LIZ(activity);
                        if (absBulletContainerActivityLIZ != null && (schema = absBulletContainerActivityLIZ.getSchema()) != null && (string = schema.toString()) != null && C1161180gDJ.LIZJ(string)) {
                            C1147990fs2.LIZ("ShakeDisableUtils", "campaign share disable, intercept native shake");
                            C1161180gDJ.LIZIZ();
                            try {
                                if (activity instanceof LifecycleOwner) {
                                    C1147990fs2.LIZ("ShakeDisableUtils", "start create shake detector");
                                    C1161180gDJ.LIZ = C2250471Cvy.LIZIZ.LIZ((LifecycleOwner) activity, AFLambdaS329S0000000_31.get$arr$(249));
                                }
                                IMotionDetector iMotionDetector2 = C1161180gDJ.LIZ;
                                if (iMotionDetector2 != null) {
                                    iMotionDetector2.startWithLifeCycle(activity);
                                }
                                C1147990fs2.LIZ("ShakeDisableUtils", "registerShakeSensor. campaignShake is enable");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.ut.cam9", "regshasen1", "java/lang/Exception", ProfileManager.VERSION);
                                C1147990fs2.LIZIZ("ShakeDisableUtils", O.C("registerShakeSensor. error = ", e.getMessage()));
                            }
                        }
                    }
                });
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            String str4 = this.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryInit() 注册到初始化结束耗时：");
            sb3.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
            sb3.append("，初始化耗时：");
            sb3.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
            C1147990fs2.LIZLLL(str4, StringBuilderCache.release(sb3));
            ICampaignBaseService iCampaignBaseServiceLJFF = CampaignBaseServiceImpl.LJFF();
            if (iCampaignBaseServiceLJFF != null) {
                iCampaignBaseServiceLJFF.LIZJ();
            }
            if (interfaceC779850Ubk != null) {
                interfaceC779850Ubk.onSuccess();
            }
            UniteThermal.getInstance(appContextManager.getApplicationContext()).getThermalStatusManager().addThermalStatusListener(new IThermalStatusListener() { // from class: X.0g8H
                @Override // com.bytedance.unitm.api.IThermalStatusListener
                public final String getDescription() {
                    return "ThermalStatusManager";
                }

                @Override // com.bytedance.unitm.api.IThermalStatusListener
                public final void onThermalStatusChanged(int i) throws JSONException {
                    Bundle bundle = new Bundle();
                    bundle.putInt("status", i);
                    String str5 = this.LIZ.a;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onThermalStatusChanged:");
                    sb4.append(i);
                    C1147990fs2.LIZLLL(str5, StringBuilderCache.release(sb4));
                    LuckyDogSDK.onDeviceStatusChanged(0, bundle);
                }
            });
            RouteManager.getInstance().addGlobalStatusCallback(new OpenStatusCallback() { // from class: X.0g8G
                @Override // com.bytedance.router.OpenStatusCallback
                public final void onStart(String str5) {
                    String str6 = this.LIZ.a;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onHostRouteStart:");
                    sb4.append(str5);
                    C1147990fs2.LIZLLL(str6, StringBuilderCache.release(sb4));
                    C1157360g79.LIZ().onHostRouteStart(str5);
                }
            });
            RouteManager.getInstance().addGlobalResultCallback(new OpenResultCallback() { // from class: X.0g8E
                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str5, String str6) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str5) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str5) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str5) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    C1147990fs2.LIZLLL(this.LIZ.a, "onHostRouteSuccess");
                    C1157360g79.LIZ().onHostRouteSuccess("");
                }
            });
            boolean zIsAppForeground = LifecycleSDK.isAppForeground();
            String str5 = this.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onEnterForeground isForeground = ");
            sb4.append(zIsAppForeground);
            C1147990fs2.LIZLLL(str5, StringBuilderCache.release(sb4));
            LifecycleSDK.registerAppLifecycleCallback(this);
            LJIIZILJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc22", "hin", "java/lang/Exception", ProfileManager.VERSION);
            String str6 = this.a;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Exception when init lucky sdk ");
            sb5.append(e);
            ALog.e(str6, StringBuilderCache.release(sb5));
            if (interfaceC779850Ubk != null) {
                interfaceC779850Ubk.onFailed();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider
    public final void LIZ(final BulletContainerView bulletContainerView, String schema, final ContextProviderFactory contextProviderFactory, final IBulletLifeCycle.Base base) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (bulletContainerView == null) {
            ALog.i(this.a, "view is null, return");
            return;
        }
        try {
            final String redirectSchema = C1157360g79.LIZ().getRedirectSchema(schema);
            if (redirectSchema != null) {
                if (LJIJJ()) {
                    Uri uri = Uri.parse(redirectSchema);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    bulletContainerView.loadUri(uri, null, contextProviderFactory, base);
                    return;
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XSY
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Bundle c = null;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BulletContainerView bulletContainerView2 = bulletContainerView;
                        Uri uri2 = Uri.parse(redirectSchema);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        bulletContainerView2.loadUri(uri2, this.c, contextProviderFactory, base);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc22", "louri", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception when load uri ");
            sb.append(schema);
            sb.append(' ');
            sb.append(e);
            ALog.e(str, StringBuilderCache.release(sb));
        }
    }
}
