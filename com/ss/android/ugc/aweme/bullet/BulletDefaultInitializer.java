package com.ss.android.ugc.aweme.bullet;

import X.C1155060g3R;
import X.C1486230ofa;
import X.C1525980phh;
import X.C1529510pnO;
import X.C1532420ps5;
import X.C1532430ps6;
import X.C1532440ps7;
import X.C1532460ps9;
import X.C1534490pvQ;
import X.C1534600pvb;
import X.C1536060pxx;
import X.C1536160py7;
import X.C1536570pym;
import X.C1549330qJM;
import X.C1550160qKh;
import X.C2264311DdC;
import X.C417801d7;
import X.C465650I7s;
import X.C534850KrY;
import X.C790190UsQ;
import X.HandlerC789670Ura;
import X.InterfaceC1483320oat;
import X.InterfaceC1521590pac;
import X.InterfaceC1526320piF;
import X.InterfaceC1527560pkF;
import X.InterfaceC1529500pnN;
import X.InterfaceC1547770qGq;
import X.InterfaceC455900HnV;
import Y.ACListenerS67S0100000_30;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.business.web.AnnieXLiveWebGlobalConfigService;
import com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.xbridge.mix.StateMethodFinder;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXPiaMethodProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.utils.AnnieXSettings;
import com.bytedance.android.anniex.scene.core.SceneManager;
import com.bytedance.android.anniex.scene.settings.SwitchCenter;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IPageService;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.settings.BulletSettingsConfig;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebXExtensionService;
import com.bytedance.ies.bullet.service.page.PageConfig;
import com.bytedance.ies.bullet.service.page.PageService;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.prefetch.PrefetchService;
import com.bytedance.ies.bullet.service.schema.BulletSchemaMonitor;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.PrefetchProcessor;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.interaction.game.InteractiveGameSDK;
import com.bytedance.interaction.game.api.config.InteractiveConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.BulletHostProxy;
import com.ss.android.ugc.aweme.bullet.impl.AnnieXWebSchemaInterceptor;
import com.ss.android.ugc.aweme.bullet.impl.BulletAppHelper;
import com.ss.android.ugc.aweme.bullet.impl.DefaultAnnieXMonitorListener;
import com.ss.android.ugc.aweme.bullet.impl.LocalCacheHelper;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXActionService;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXContextProvider;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXPropsProvider;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultLynxGlobalConfigService;
import com.ss.android.ugc.aweme.bullet.network.DefaultPrefetchProcessor;
import com.ss.android.ugc.aweme.bullet.network.IBulletNetworkApi;
import com.ss.android.ugc.aweme.bullet.secure.HybridSecureHostManager;
import com.ss.android.ugc.aweme.bullet.settings.NationalDaySettingsModel;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class BulletDefaultInitializer implements InterfaceC1526320piF {
    public static final Lazy<MonitorConfig> defaultMonitorReportConfig$delegate;
    public static final Lazy<PageConfig> defaultPageConfig$delegate;
    public static final Lazy<ResourceLoaderConfig> defaultResourceLoaderConfig$delegate;
    public static final Lazy<GlobalSchemaConfig> defaultSchemaConfig$delegate;
    public static final Lazy<BulletSettingsConfig> defaultSettingsConfig$delegate;
    public static final Lazy<C1536160py7> defaultSettingsService$delegate;
    public static final Companion Companion = new Companion();
    public static final List<String> AD_BID_SET = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Rifle", "package_rifle_ad", "sif"});

    public static final class Companion {
        public final MonitorConfig getDefaultMonitorReportConfig() {
            return BulletDefaultInitializer.defaultMonitorReportConfig$delegate.getValue();
        }

        public final PageConfig getDefaultPageConfig() {
            return BulletDefaultInitializer.defaultPageConfig$delegate.getValue();
        }

        public final ResourceLoaderConfig getDefaultResourceLoaderConfig() {
            return BulletDefaultInitializer.defaultResourceLoaderConfig$delegate.getValue();
        }

        public final GlobalSchemaConfig getDefaultSchemaConfig() {
            return BulletDefaultInitializer.defaultSchemaConfig$delegate.getValue();
        }

        public final BulletSettingsConfig getDefaultSettingsConfig() {
            return BulletDefaultInitializer.defaultSettingsConfig$delegate.getValue();
        }

        public final ISettingService getDefaultSettingsService() {
            return BulletDefaultInitializer.defaultSettingsService$delegate.getValue();
        }
    }

    static {
        int iLIZ;
        boolean zLIZ;
        Forest.Companion companion = Forest.Companion;
        C1532460ps9 c1532460ps9 = (C1532460ps9) ABManager.getInstance().getValueSafely(true, "resource_cdn_cache_config", 31744, C1532460ps9.class, null);
        if (c1532460ps9 != null) {
            iLIZ = c1532460ps9.LIZ();
        } else {
            iLIZ = 0;
        }
        companion.setCDNCacheDiskMaxAge(iLIZ);
        C1532440ps7 c1532440ps7 = (C1532440ps7) ABManager.getInstance().getValueSafely(true, "forest_keva_opt", 31744, C1532440ps7.class, null);
        if (c1532440ps7 != null) {
            zLIZ = c1532440ps7.LIZ();
        } else {
            zLIZ = true;
        }
        companion.setKEVAOptimize(zLIZ);
        defaultResourceLoaderConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(253));
        defaultMonitorReportConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(251));
        defaultSchemaConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(254));
        defaultPageConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(252));
        defaultSettingsConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(255));
        defaultSettingsService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(256));
    }

    @Override // X.InterfaceC1526320piF
    public void init() {
        long delaySeconds;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        DebugInfo debugInfo = new DebugInfo();
        debugInfo.setShowDebugTagView(LocalTest.get().shouldBulletShowDebugTagView());
        InitializeConfig initializeConfig = new InitializeConfig(application, "default_bid");
        final int i = 0;
        initializeConfig.setDebuggable(false);
        initializeConfig.setDebugInfo(debugInfo);
        Companion companion = Companion;
        initializeConfig.setSchemaConfig(companion.getDefaultSchemaConfig());
        initializeConfig.setPageConfig(companion.getDefaultPageConfig());
        initializeConfig.setResourceLoaderConfig(companion.getDefaultResourceLoaderConfig());
        initializeConfig.setMonitorReportConfig(companion.getDefaultMonitorReportConfig());
        initializeConfig.setSecureConfig(HybridSecureHostManager.LIZ());
        initializeConfig.setSettingsConfig(companion.getDefaultSettingsConfig());
        C1549330qJM c1549330qJM = C1549330qJM.a;
        initializeConfig.addService(IViewService.class, c1549330qJM);
        initializeConfig.addService(ISettingService.class, companion.getDefaultSettingsService());
        PrefetchProcessor.EnvConfigurator envConfiguratorInitWith = PrefetchProcessor.Companion.initWith("bullet");
        envConfiguratorInitWith.setConfigProvider(new IConfigProvider() { // from class: X.02kH
            @Override // com.bytedance.ies.tools.prefetch.IConfigProvider
            public final List<String> getConfigString() {
                String strLIZ = C716902kG.LIZ.LIZ();
                if (strLIZ != null) {
                    return CollectionsKt__CollectionsJVMKt.listOf(strLIZ);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        envConfiguratorInitWith.setNetworkExecutor((INetworkExecutor) C465650I7s.LIZ);
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        envConfiguratorInitWith.setWorkerExecutor((Executor) iOExecutor);
        PrefetchService prefetchService = new PrefetchService(envConfiguratorInitWith.apply(), "__prefetch");
        prefetchService.setLocalCacheProcessor(LocalCacheHelper.INSTANCE);
        initializeConfig.addService(IPrefetchService.class, prefetchService);
        BulletSettings bulletSettingsProvideBulletSettings = null;
        WebKitService webKitService = new WebKitService(null, null);
        webKitService.setTTWeb(LocalTest.get().isTTWebView());
        initializeConfig.addService(IWebKitService.class, webKitService);
        initializeConfig.addService(IWebXExtensionService.class, new C1532420ps5());
        initializeConfig.addService(IWebGlobalConfigService.class, new C1534600pvb());
        initializeConfig.addService(C1536570pym.class, new DefaultAnnieXActionService());
        initializeConfig.addService(C1525980phh.class, new C1525980phh() { // from class: X.0psH
            @Override // X.C1525980phh
            public final C1525970phg LJJLIIIJLLLLLLLZ(C1529320pn5 container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new C1525970phg() { // from class: X.048D
                    public C048C LIZ;

                    @Override // X.C1525970phg
                    public final void LIZIZ(int i2) {
                        if (i2 == 100) {
                            C048C c048c = this.LIZ;
                            if (c048c != null) {
                                c048c.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        C048C c048c2 = this.LIZ;
                        if (c048c2 != null) {
                            c048c2.setVisibility(0);
                        }
                        C048C c048c3 = this.LIZ;
                        if (c048c3 == null) {
                            return;
                        }
                        c048c3.a = i2;
                        c048c3.postInvalidate();
                    }

                    @Override // X.C1525970phg
                    public final View LIZ(C1529320pn5 container2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(container2, "container");
                        C048C c048c = new C048C(context);
                        this.LIZ = c048c;
                        return c048c;
                    }
                };
            }

            @Override // X.C1525980phh
            public final C1430510nDi LJJLIIJ(IContainer container) {
                ISearchService iSearchService;
                C1430510nDi c1430510nDiLLIIIL;
                Intrinsics.checkNotNullParameter(container, "container");
                ISchemaData schemaData = container.getSchemaData();
                if (schemaData != null && (iSearchService = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class)) != null && (c1430510nDiLLIIIL = iSearchService.LLIIIL(schemaData.getOriginUrl())) != null) {
                    return c1430510nDiLLIIIL;
                }
                return new C1430510nDi() { // from class: X.0psI
                    public static C1566290qki LIZIZ(IContainer container2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(container2, "container");
                        return new C1566290qki("copy", R.string.__res_0x7f110608, R.drawable.__res_0x7f084907, new ALambdaS556S0200000_31(container2, context, 1));
                    }

                    public static C1566290qki LIZJ(IContainer container2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(container2, "container");
                        return new C1566290qki("open_browser", R.string.__res_0x7f110609, R.drawable.__res_0x7f084906, new ALambdaS556S0200000_31(container2, context, 2));
                    }

                    public final C1566290qki LIZLLL(IContainer container2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(container2, "container");
                        return new C1566290qki("refresh", R.string.__res_0x7f11060a, R.drawable.__res_0x7f084908, new ALambdaS862S0100000_31(container2, 32));
                    }

                    @Override // X.C1430510nDi
                    public final List LIZ(IContainer container2, Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(container2, "container");
                        if (IConditionCallKt.enableSecLinkReportEntry()) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new C1566290qki[]{LIZLLL(container2, context), LIZIZ(container2, context), new C1566290qki("report", R.string.__res_0x7f11060b, R.drawable.__res_0x7f084909, new ALambdaS556S0200000_31(container2, context, 3)), LIZJ(container2, context)});
                        }
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new C1566290qki[]{LIZLLL(container2, context), LIZIZ(container2, context), LIZJ(container2, context)});
                    }
                };
            }

            @Override // X.C1525980phh
            public final C1534970pwC LJJLIL(ContextProviderFactory contextProviderFactory, IContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                ISchemaData schemaData = container.getSchemaData();
                if (schemaData != null && Intrinsics.areEqual(new StringParam(schemaData, "entrance_form", null).getValue(), "search")) {
                    return new C1542660q8b() { // from class: X.0q8c
                        @Override // X.C1542660q8b, X.C1534970pwC
                        public final View LIZ(IContainer container2, Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(container2, "container");
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.addView(LJII(container2, context));
                            linearLayout.addView(LJIIIZ(container2, context));
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388611);
                            FrameLayout frameLayoutLLIZLLLIL = ((ISearchService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchService.class))).LLIZLLLIL(context);
                            if (frameLayoutLLIZLLLIL != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayoutLLIZLLLIL, new ACListenerS67S0100000_30(container2, 60));
                            } else {
                                frameLayoutLLIZLLLIL = null;
                            }
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 17);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.addView(LJIIJ(container2, context));
                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388613);
                            FrameLayout frameLayout = new FrameLayout(context);
                            if (frameLayoutLLIZLLLIL != null) {
                                frameLayout.addView(frameLayoutLLIZLLLIL, layoutParams2);
                            }
                            frameLayout.addView(linearLayout, layoutParams);
                            frameLayout.addView(linearLayout2, layoutParams3);
                            return frameLayout;
                        }
                    };
                }
                return new C1542660q8b();
            }
        });
        initializeConfig.addService(C1534490pvQ.class, new C1534490pvQ() { // from class: X.0pvR
            @Override // X.C1534490pvQ
            public final C1534510pvS LJJLIIIJLLLLLLLZ() {
                return new DefaultAnnieXMonitorListener();
            }
        });
        initializeConfig.addService(IBridgeService.class, new BaseBridgeService() { // from class: X.0pHp
            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean useWebXBridge3() {
                return true;
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean useXBridge3() {
                return true;
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final void initialize() {
                C1521810pay.LIZ(BulletEnv.Companion.getInstance().LIZ);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean usePiperData() {
                if (ABManager.getInstance().getIntValue(true, "xbridge_use_piper_data", 31744, 0) == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return BulletHostProxy.LIZ().createBridges(providerFactory);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final MethodFinder createEndMethodFinder(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return new StateMethodFinder(providerFactory);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IGenericBridgeMethod> createIDLBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return BulletHostProxy.LIZ().createIDLBridges(providerFactory);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IDLXBridgeMethod> defaultBridges2IDLXBridgeMethod(List<? extends IBridgeMethod> defaultBridges) {
                Intrinsics.checkNotNullParameter(defaultBridges, "defaultBridges");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IDLXBridgeMethod> defaultIDLBridges2IDLXBridgeMethod(List<? extends IGenericBridgeMethod> defaultBridges) {
                Intrinsics.checkNotNullParameter(defaultBridges, "defaultBridges");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<MethodFinder> createMethodFinder(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return CollectionsKt__CollectionsKt.mutableListOf(new C1430110nD4(providerFactory), new C1430090nD2(providerFactory), new C1430120nD5(providerFactory));
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final MethodFinder createFirstFinder(ContextProviderFactory providerFactory) {
                String bid;
                String strBid;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                BulletContext bulletContext = (BulletContext) providerFactory.provideInstance(BulletContext.class);
                if (bulletContext != null) {
                    bid = bulletContext.getBid();
                } else {
                    bid = null;
                }
                if (Intrinsics.areEqual(bid, "webcast")) {
                    return new StateMethodFinder(providerFactory);
                }
                IContainerInstance iContainerInstance = (IContainerInstance) providerFactory.provideInstance(IContainerInstance.class);
                if (iContainerInstance != null) {
                    strBid = iContainerInstance.bid();
                } else {
                    strBid = null;
                }
                if (!Intrinsics.areEqual(strBid, "webcast")) {
                    return null;
                }
                return new StateMethodFinder(providerFactory);
            }
        });
        ServiceCenter.Companion companion2 = ServiceCenter.Companion;
        companion2.instance().bind("bullet_l", ILynxGlobalConfigService.class, new DefaultLynxGlobalConfigService());
        companion2.instance().bind("bullet_l", IWebGlobalConfigService.class, new C1534600pvb() { // from class: X.0ps4
            @Override // X.C1534600pvb, com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1532510psE.class;
            }
        });
        companion2.instance().bind("bullet_l", IBridgeService.class, new BaseBridgeService() { // from class: X.0pHp
            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean useWebXBridge3() {
                return true;
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean useXBridge3() {
                return true;
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final void initialize() {
                C1521810pay.LIZ(BulletEnv.Companion.getInstance().LIZ);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean usePiperData() {
                if (ABManager.getInstance().getIntValue(true, "xbridge_use_piper_data", 31744, 0) == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return BulletHostProxy.LIZ().createBridges(providerFactory);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final MethodFinder createEndMethodFinder(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return new StateMethodFinder(providerFactory);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IGenericBridgeMethod> createIDLBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return BulletHostProxy.LIZ().createIDLBridges(providerFactory);
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IDLXBridgeMethod> defaultBridges2IDLXBridgeMethod(List<? extends IBridgeMethod> defaultBridges) {
                Intrinsics.checkNotNullParameter(defaultBridges, "defaultBridges");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IDLXBridgeMethod> defaultIDLBridges2IDLXBridgeMethod(List<? extends IGenericBridgeMethod> defaultBridges) {
                Intrinsics.checkNotNullParameter(defaultBridges, "defaultBridges");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<MethodFinder> createMethodFinder(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return CollectionsKt__CollectionsKt.mutableListOf(new C1430110nD4(providerFactory), new C1430090nD2(providerFactory), new C1430120nD5(providerFactory));
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final MethodFinder createFirstFinder(ContextProviderFactory providerFactory) {
                String bid;
                String strBid;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                BulletContext bulletContext = (BulletContext) providerFactory.provideInstance(BulletContext.class);
                if (bulletContext != null) {
                    bid = bulletContext.getBid();
                } else {
                    bid = null;
                }
                if (Intrinsics.areEqual(bid, "webcast")) {
                    return new StateMethodFinder(providerFactory);
                }
                IContainerInstance iContainerInstance = (IContainerInstance) providerFactory.provideInstance(IContainerInstance.class);
                if (iContainerInstance != null) {
                    strBid = iContainerInstance.bid();
                } else {
                    strBid = null;
                }
                if (!Intrinsics.areEqual(strBid, "webcast")) {
                    return null;
                }
                return new StateMethodFinder(providerFactory);
            }
        });
        companion2.instance().bind("bullet_l", IViewService.class, c1549330qJM);
        companion2.instance().bind("bullet_l", IPageService.class, new PageService(new PageConfig(BulletContainerActivity.class)));
        companion2.instance().bind("bullet_l", IPopUpService.class, new PopUpService(null));
        BulletAppHelper.INSTANCE.initAppListener();
        initializeConfig.addService(InterfaceC1521590pac.class, new C1486230ofa());
        IAdLandPageService.Companion.getClass();
        initializeConfig.addService(InterfaceC1547770qGq.class, C1550160qKh.LIZ().getDouplusRootContainerService());
        AnnieX.INSTANCE.getClass();
        if (!AnnieXSettings.LIZIZ()) {
            initializeConfig.addService(IAnnieXPropsProvider.class, new DefaultAnnieXPropsProvider());
            initializeConfig.addService(IAnnieXContextProvider.class, new DefaultAnnieXContextProvider());
        }
        initializeConfig.addService(IAnnieXPiaMethodProvider.class, new C534850KrY());
        GlobalPropsHelper.INSTANCE.getClass();
        Task.callInBackground(new Callable() { // from class: X.0pj6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TraceEvent.beginSection("GlobalPropsIdleHandler:queueIdle");
                try {
                    GlobalPropsHelper.INSTANCE.getClass();
                    GlobalPropsHelper.LJIILL();
                    TraceEvent.endSection("GlobalPropsIdleHandler:queueIdle");
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    TraceEvent.endSection("GlobalPropsIdleHandler:queueIdle");
                    throw th;
                }
            }
        });
        LynxInitializer lynxInitializer = LynxInitializer.INSTANCE;
        lynxInitializer.init(initializeConfig);
        PrefetchV2.INSTANCE.initialize(appContextManager.getApplicationContext(), new DefaultPrefetchProcessor());
        Task.callInBackground(new Callable() { // from class: X.0NI6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1521810pay.LIZ(false);
                return Unit.INSTANCE;
            }
        });
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        bulletSdk.init(initializeConfig);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        bulletLogger.printLog("=======BulletSdk start:init start with webcast", LogLevel.I, "XInit");
        AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
        Context applicationContext2 = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        Application context = (Application) applicationContext2;
        synchronized (annieXJSWorkerManager) {
            Intrinsics.checkNotNullParameter(context, "context");
            ISettingService iSettingService = (ISettingService) companion2.instance().get(ISettingService.class);
            if (iSettingService != null) {
                bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
            }
            if (!AnnieXJSWorkerManager.LIZIZ && !AnnieXJSWorkerManager.LJ && bulletSettingsProvideBulletSettings != null && bulletSettingsProvideBulletSettings.getAnnieXWorker() && bulletSettingsProvideBulletSettings.getEnableDefaultInit()) {
                int delaySeconds2 = bulletSettingsProvideBulletSettings.getDelaySeconds();
                if (delaySeconds2 < 0 || delaySeconds2 >= 101) {
                    delaySeconds = 0;
                } else {
                    delaySeconds = bulletSettingsProvideBulletSettings.getDelaySeconds() * 1000;
                }
                AnnieXJSWorkerManager.LJ = true;
                annieXJSWorkerManager.LIZ(context, "default", delaySeconds);
            }
        }
        InitializeConfig initializeConfig2 = new InitializeConfig(application, "webcast");
        DebugInfo debugInfo2 = new DebugInfo();
        debugInfo2.setShowDebugTagView(true);
        debugInfo2.setDebugTagPrefix("annie");
        initializeConfig2.setDebugInfo(debugInfo2);
        GlobalSchemaConfig globalSchemaConfig = new GlobalSchemaConfig(new BulletSchemaMonitor("webcast"));
        globalSchemaConfig.addInterceptor(new SchemaInterceptor() { // from class: X.0q1V
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final String getName() {
                return "AnnieXLive";
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x0410 A[PHI: r0
              0x0410: PHI (r0v88 java.lang.String) = (r0v87 java.lang.String), (r0v203 java.lang.String) binds: [B:106:0x03e9, B:110:0x040e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:182:0x0671  */
            /* JADX WARN: Removed duplicated region for block: B:184:0x067b  */
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData r24) {
                /*
                    Method dump skipped, instructions count: 1816
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1538260q1V.convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData):boolean");
            }

            public static boolean LIZIZ(String str, List list) {
                for (Object obj : list) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) obj, false, 2, (Object) null)) {
                        if (obj == null) {
                            return false;
                        }
                        return true;
                    }
                }
                return false;
            }

            public static void LIZ(ISchemaMutableData iSchemaMutableData, boolean z) {
                String str = "";
                if (z) {
                    if (Intrinsics.areEqual(new StringParam(iSchemaMutableData, "loader_name", "").getValue(), "forest")) {
                        iSchemaMutableData.removeParam("loader_name");
                        return;
                    }
                    return;
                }
                iSchemaMutableData.addParam("loader_name", new StringParam("forest"), true);
                String value = new StringParam(iSchemaMutableData, "url", "").getValue();
                if (value != null) {
                    str = value;
                }
                List<String> listLIZ = AnnieConfigSettingKeys.ANNIE_LOADER_TTNET_ENGINE_DISALLOW_LIST.LIZ();
                Intrinsics.checkNotNullExpressionValue(listLIZ, "ANNIE_LOADER_TTNET_ENGINE_DISALLOW_LIST.value");
                if (LIZIZ(str, listLIZ)) {
                    iSchemaMutableData.addParam("forest_download_engine", new StringParam("downloader"), true);
                } else {
                    iSchemaMutableData.addParam("forest_download_engine", new StringParam("ttnet"), true);
                }
            }
        });
        globalSchemaConfig.addInterceptor(new AnnieXWebSchemaInterceptor());
        globalSchemaConfig.addInterceptor(new BulletInterceptor("webcast"));
        initializeConfig2.setSchemaConfig(globalSchemaConfig);
        MonitorConfig monitorConfig = new MonitorConfig("AnnieX");
        monitorConfig.setVirtualAID("88888");
        initializeConfig2.setMonitorReportConfig(monitorConfig);
        lynxInitializer.initAnnieX(initializeConfig2);
        initializeConfig2.addService(IWebGlobalConfigService.class, new AnnieXLiveWebGlobalConfigService(UGFileUtilsKt.getContext()));
        Annie.LJIIL(InterfaceC1483320oat.class, new C1536060pxx(), "host");
        InterfaceC1527560pkF interfaceC1527560pkF = new InterfaceC1527560pkF(i) { // from class: X.0pyx
            public final String LIZ = "host";
            public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(17));
            public final Map<String, Pair<Boolean, Long>> LIZJ = new LinkedHashMap();
            public final C471610IUq LIZLLL = new C471610IUq();

            public static LatchProcessOptions LLIL(C1536710pz0 c1536710pz0) {
                LatchProcessOptions latchProcessOptions = new LatchProcessOptions();
                String str = c1536710pz0.LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                latchProcessOptions.LIZ = str;
                latchProcessOptions.LIZIZ = c1536710pz0.LIZIZ;
                String str2 = c1536710pz0.LIZJ;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                latchProcessOptions.LIZJ = str2;
                Map<String, String> map = c1536710pz0.LJI;
                Intrinsics.checkNotNullParameter(map, "<set-?>");
                latchProcessOptions.LJFF = map;
                LatchProcessOptions.PrefetchPartial prefetchPartial = LatchProcessOptions.PrefetchPartial.LATCH;
                Intrinsics.checkNotNullParameter(prefetchPartial, "<set-?>");
                latchProcessOptions.LJ = prefetchPartial;
                latchProcessOptions.LIZLLL = new C1537450q0C(c1536710pz0.LJ, c1536710pz0.LIZLLL, c1536710pz0.LJFF);
                return latchProcessOptions;
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final String LJIIJJI(Uri schema) {
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(schema, "schema");
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("AnnieBusinessLatchService", "============findUuid================", null, null);
                String queryParameter = schema.getQueryParameter("latch_id");
                if (queryParameter == null || !(!StringsKt__StringsKt.isBlank(queryParameter)) || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) == null) {
                    return null;
                }
                Pair pair = (Pair) ((LinkedHashMap) this.LIZLLL.LIZ).get(Integer.valueOf(intOrNull.intValue()));
                if (pair == null) {
                    return null;
                }
                return (String) pair.getSecond();
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final void LJJJJZ(Uri schema) {
                Integer intOrNull;
                InterfaceC1483710obW first;
                Intrinsics.checkNotNullParameter(schema, "schema");
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("AnnieBusinessLatchService", "============releaseLatchProcess================", null, null);
                String queryParameter = schema.getQueryParameter("latch_id");
                if (queryParameter != null && (!StringsKt__StringsKt.isBlank(queryParameter)) && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                    Pair<InterfaceC1483710obW, String> pairRemove = this.LIZLLL.LIZ.remove(Integer.valueOf(intOrNull.intValue()));
                    if (pairRemove != null && (first = pairRemove.getFirst()) != null) {
                        first.dispose();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final void LJII(String url, boolean z) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(url, "url");
                try {
                    objCreateFailure = Uri.parse(url).getPath();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.lat.ann34", "rcom2st", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    this.LIZJ.put(objCreateFailure, new Pair(Boolean.TRUE, Long.valueOf(SystemClock.elapsedRealtime())));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService.PrefetchStrategy, java.lang.String> LJFF(android.net.Uri r17, java.lang.String r18) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 283
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1536680pyx.LJFF(android.net.Uri, java.lang.String):kotlin.Pair");
            }

            public static String LLIIZ(Uri uri, String str, String str2) {
                boolean z;
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                String queryParameter = uri.getQueryParameter("loader_name");
                if (queryParameter != null) {
                    builderBuildUpon.appendQueryParameter("loader_name", queryParameter);
                    z = true;
                } else {
                    z = false;
                }
                String queryParameter2 = uri.getQueryParameter("lock_resource");
                if (queryParameter2 != null) {
                    builderBuildUpon.appendQueryParameter("lock_resource", queryParameter2);
                    String queryParameter3 = uri.getQueryParameter("forest_session_id");
                    if (queryParameter3 != null) {
                        if (!StringsKt__StringsKt.isBlank(queryParameter3)) {
                            str2 = queryParameter3;
                        }
                        builderBuildUpon.appendQueryParameter("forest_session_id", str2);
                    }
                } else if (!z) {
                    return str;
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n            uriBuilder…ld().toString()\n        }");
                return string;
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final C1536710pz0 LIZLLL(long j, String display, String errMsg, String str) {
                Intrinsics.checkNotNullParameter(display, "display");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("AnnieBusinessLatchService", "============createLatchProcessOptions================", null, null);
                C1536710pz0 c1536710pz0 = new C1536710pz0();
                c1536710pz0.LIZIZ = j;
                c1536710pz0.LIZJ = display;
                c1536710pz0.LIZ = errMsg;
                c1536710pz0.LJ = str;
                String str2 = this.LIZ;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c1536710pz0.LJFF = str2;
                return c1536710pz0;
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final int LLIIIJ(Context context2, String str, Uri schema, C1536710pz0 latchProcessOptions) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
                if (str == null) {
                    return -1;
                }
                Long longOrNull = null;
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("AnnieBusinessLatchService", "============prefetch================", null, null);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                latchProcessOptions.getClass();
                latchProcessOptions.LIZLLL = string;
                C1449170nho.LIZ("enableRegisterXBridge", latchProcessOptions.LJI, true);
                Map<String, String> map = latchProcessOptions.LJI;
                Boolean boolLIZ = AnnieConfigSettingKeys.LATCH_ENABLE_CHECK_VERSION.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "LATCH_ENABLE_CHECK_VERSION.value");
                C1449170nho.LIZ("enableCheckVersion", map, boolLIZ.booleanValue());
                C471610IUq c471610IUq = this.LIZLLL;
                InterfaceC1536750pz4 interfaceC1536750pz4 = (InterfaceC1536750pz4) this.LIZIZ.getValue();
                String strLLIIZ = LLIIZ(schema, str, string);
                String queryParameter = schema.getQueryParameter("open_time");
                if (queryParameter != null && (true ^ StringsKt__StringsKt.isBlank(queryParameter))) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter);
                }
                C1527600pkJ c1527600pkJ = new C1527600pkJ(interfaceC1536750pz4.LIZJ(context2, str, new C1429140nBV(context2, schema, strLLIIZ, longOrNull), LLIL(latchProcessOptions)));
                c471610IUq.getClass();
                int iIncrementAndGet = c471610IUq.LIZIZ.incrementAndGet();
                c471610IUq.LIZ.put(Integer.valueOf(iIncrementAndGet), TuplesKt.to(c1527600pkJ, string));
                return iIncrementAndGet;
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final InterfaceC1483710obW LJLLLL(Context context2, String originUrl, String uuid, Uri schema, long j, C1536710pz0 latchProcessOptions, boolean z) {
                String str;
                Integer intOrNull;
                InterfaceC1483710obW first;
                Intrinsics.checkNotNullParameter(originUrl, "originUrl");
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("============attachPage: enableLatch: ");
                sb.append(z);
                sb.append("================");
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AnnieBusinessLatchService", strRelease, null, null);
                if (!z) {
                    return new C1527600pkJ(((InterfaceC1536750pz4) this.LIZIZ.getValue()).LIZ(LLIL(latchProcessOptions)));
                }
                if (context2 == null) {
                    str = "context is null";
                } else {
                    str = "";
                }
                if (str.length() > 0) {
                    InterfaceC1536750pz4 interfaceC1536750pz4 = (InterfaceC1536750pz4) this.LIZIZ.getValue();
                    LatchProcessOptions latchProcessOptionsLLIL = LLIL(latchProcessOptions);
                    latchProcessOptionsLLIL.LIZ = str;
                    return new C1527600pkJ(interfaceC1536750pz4.LIZ(latchProcessOptionsLLIL));
                }
                String strLLIIZ = LLIIZ(schema, originUrl, uuid);
                String queryParameter = schema.getQueryParameter("latch_id");
                if (queryParameter != null && (!StringsKt__StringsKt.isBlank(queryParameter)) && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                    Pair<InterfaceC1483710obW, String> pairRemove = this.LIZLLL.LIZ.remove(Integer.valueOf(intOrNull.intValue()));
                    if (pairRemove != null && (first = pairRemove.getFirst()) != null) {
                        return first;
                    }
                }
                InterfaceC1536750pz4 interfaceC1536750pz42 = (InterfaceC1536750pz4) this.LIZIZ.getValue();
                Intrinsics.checkNotNull(context2);
                Intrinsics.checkNotNull(strLLIIZ);
                return new C1527600pkJ(interfaceC1536750pz42.LIZJ(context2, strLLIIZ, new C1429150nBW(context2, schema, strLLIIZ, Long.valueOf(j)), LLIL(latchProcessOptions)));
            }
        };
        Annie.LJIIL(IAnnieBusinessLatchService.class, interfaceC1527560pkF, "host");
        Annie.LJIIL(InterfaceC1527560pkF.class, interfaceC1527560pkF, "host");
        bulletSdk.init(initializeConfig2);
        bulletLogger.printLog("=======BulletSdk end:init start with webcast", LogLevel.I, "XInit");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(257));
        InteractiveConfig interactiveConfig = new InteractiveConfig();
        interactiveConfig.LIZJ = false;
        String strValueOf = String.valueOf(appContextManager.getAppId());
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "";
        }
        interactiveConfig.LIZ = new C1155060g3R(strValueOf, bussinessVersionName, serverDeviceId, appContextManager.getChannel());
        interactiveConfig.LJ = init$lambda$8(lazy);
        interactiveConfig.LIZIZ = new InterfaceC455900HnV() { // from class: X.0HnU
            @Override // X.InterfaceC455900HnV
            public final C455910HnW post(String url, Map<String, String> headers, Map<String, String> body) {
                SsResponse<String> ssResponseExecute;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(body, "body");
                IBulletNetworkApi iBulletNetworkApi = (IBulletNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needCommonParams(true).build().create(IBulletNetworkApi.class);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : ((LinkedHashMap) headers).entrySet()) {
                    arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                }
                if (iBulletNetworkApi != null) {
                    try {
                        Call<String> callDoPost = iBulletNetworkApi.doPost(url, body, arrayList);
                        if (callDoPost != null && (ssResponseExecute = callDoPost.execute()) != null) {
                            C455910HnW c455910HnW = new C455910HnW();
                            c455910HnW.LIZ = ssResponseExecute.body();
                            c455910HnW.LIZIZ = ssResponseExecute.code();
                            return c455910HnW;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.BulletDefaultInitializer$init$interactiveConfig$1$1", "po", "java/lang/Throwable", ProfileManager.VERSION);
                        BulletLogger.INSTANCE.onReject(th, "bullet settings request");
                    }
                }
                return new C455910HnW();
            }
        };
        InteractiveGameSDK interactiveGameSDK = InteractiveGameSDK.LIZ;
        InteractiveGameSDK.LIZIZ = false;
        interactiveGameSDK.init(application, interactiveConfig);
        C1532430ps6 c1532430ps6LJFF = CJApiServiceImpl.LJIIJ().LJFF();
        if (c1532430ps6LJFF != null) {
            bulletSdk.init(c1532430ps6LJFF.LIZLLL(), new ALambdaS862S0100000_31(c1532430ps6LJFF, 294));
            bulletSdk.init(c1532430ps6LJFF.LJ(), new ALambdaS862S0100000_31(c1532430ps6LJFF, 295));
        } else {
            HybridLogger.INSTANCE.i("XInit", "CJAnnieXHelper is null!!!", null, null);
        }
        bulletSdk.init("life_service", AFLambdaS311S0000000_14.get$arr$(506));
        clearNationalDayDate(UGFileUtilsKt.getContext());
        SceneManager sceneManagerLIZ = C790190UsQ.LIZ();
        sceneManagerLIZ.getClass();
        if (SwitchCenter.LIZ()) {
            if (!sceneManagerLIZ.LJIIJJI) {
                sceneManagerLIZ.LJI();
            }
            HandlerC789670Ura handlerC789670UraLIZLLL = SceneManager.LIZLLL();
            if (handlerC789670UraLIZLLL != null) {
                handlerC789670UraLIZLLL.sendEmptyMessageDelayed(3, ((Number) SwitchCenter.LIZIZ.getValue()).longValue());
            }
        }
        C1550160qKh.LIZ().adGlobalConfigRegisterAd();
        C1550160qKh.LIZ().adGlobalConfigRegisterDouPlus();
        C2264311DdC.LIZIZ.LJIIIIZZ();
    }

    public static final InterfaceC1529500pnN init$lambda$8(Lazy<C1529510pnO> lazy) {
        return lazy.getValue();
    }

    private final void clearNationalDayDate(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            return;
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        NationalDaySettingsModel nationalDaySettingsModel = C417801d7.LIZ;
        NationalDaySettingsModel nationalDaySettingsModel2 = (NationalDaySettingsModel) settingsManager.getValueSafely("flowe_user_domain_storage", NationalDaySettingsModel.class, nationalDaySettingsModel);
        if (nationalDaySettingsModel2 != null) {
            nationalDaySettingsModel = nationalDaySettingsModel2;
        }
        if (nationalDaySettingsModel != null && nationalDaySettingsModel.getNeedClearStorage() && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "national-day-storage", 0)) != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.clear();
            editorEdit.apply();
        }
    }
}
