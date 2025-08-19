package com.bytedance.ies.android.rifle;

import X.C0KZV;
import X.C1239010iEq;
import X.C1256230igc;
import X.C1514640pPP;
import X.C1515000pPz;
import X.C1515510pQo;
import X.C1534990pwE;
import X.C1540850q5g;
import X.C1540900q5l;
import X.C1540920q5n;
import X.C1540950q5q;
import X.C1540980q5t;
import X.C1544500qBZ;
import X.C1548690qIK;
import X.InterfaceC1513470pNW;
import X.InterfaceC1514660pPR;
import X.InterfaceC1515020pQ1;
import X.InterfaceC1526670pio;
import X.InterfaceC1526700pir;
import X.InterfaceC1540880q5j;
import X.InterfaceC1540970q5s;
import X.InterfaceC1541350q6U;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.container.ContainerType;
import com.bytedance.ies.android.rifle.container.loader.RifleContainerLoaderDispatcher;
import com.bytedance.ies.android.rifle.initializer.BulletCoreManager;
import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulRifleBridgeFilter;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.global.OnUpdateListener;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.bytedance.ies.bullet.service.prefetch.PrefetchService;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.PrefetchProcessor;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RifleService implements IRifleService {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final C1540950q5q Companion;
    public static final String TAG;
    public C1540980q5t bulletHostDepend;
    public boolean bulletInitialized;
    public volatile boolean initAsyncEnable;
    public volatile boolean inited;
    public final C1256230igc rifleBuilder$delegate = new C1256230igc();

    private final RifleBuilder getRifleBuilder() {
        C1256230igc c1256230igc = this.rifleBuilder$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return c1256230igc.LIZ();
    }

    public final ILynxConfig getLynxConfig$rifle_impl_cnRelease() {
        return getRifleBuilder().LJII;
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public void initAsync() {
        if (this.initAsyncEnable) {
            checkInit();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0q5q] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleService.class), "rifleBuilder", "getRifleBuilder()Lcom/bytedance/ies/android/rifle/initializer/RifleBuilder;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        Companion = new Object() { // from class: X.0q5q
        };
        TAG = "RifleService";
    }

    private final C1540980q5t getBulletHostDepend() {
        C1540980q5t c1540980q5t = this.bulletHostDepend;
        if (c1540980q5t != null) {
            return c1540980q5t;
        }
        synchronized (RifleService.class) {
            C1540980q5t c1540980q5t2 = this.bulletHostDepend;
            if (c1540980q5t2 != null) {
                return c1540980q5t2;
            }
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend == null) {
                return null;
            }
            C1540980q5t c1540980q5t3 = new C1540980q5t(iHostContextDepend, getRifleBuilder());
            this.bulletHostDepend = c1540980q5t3;
            return c1540980q5t3;
        }
    }

    private final void initializeBullet() {
        if (this.bulletInitialized) {
            return;
        }
        synchronized (RifleService.class) {
            if (this.bulletInitialized) {
                return;
            }
            C1540980q5t bulletHostDepend = getBulletHostDepend();
            if (bulletHostDepend != null) {
                initializeBulletInternal(bulletHostDepend);
                this.bulletInitialized = true;
            }
        }
    }

    private final void checkInit() {
        String TAG2 = TAG;
        Intrinsics.checkExpressionValueIsNotNull(TAG2, "TAG");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkInit inited: ");
        sb.append(this.inited);
        StringBuilderCache.release(sb);
        C0KZV.LIZ(TAG2);
        if (this.inited) {
            return;
        }
        synchronized (RifleService.class) {
            if (this.inited) {
                return;
            }
            C0KZV.LIZ(TAG2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                initializeBullet();
                InterfaceC1526700pir interfaceC1526700pirLIZ = C1515510pQo.LIZ();
                if (interfaceC1526700pirLIZ != null) {
                    interfaceC1526700pirLIZ.initLynx(getRifleBuilder().LJII);
                }
                this.inited = true;
                InterfaceC1514660pPR interfaceC1514660pPR = (InterfaceC1514660pPR) ServiceCenter.Companion.instance().get("Rifle", InterfaceC1514660pPR.class);
                if (interfaceC1514660pPR != null) {
                    interfaceC1514660pPR.LJJLIIIJ();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init success, duration: ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilderCache.release(sb2);
                C0KZV.LIZ(TAG2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.RifleService", "chin", "java/lang/Throwable", ProfileManager.VERSION);
                String TAG3 = TAG;
                Intrinsics.checkExpressionValueIsNotNull(TAG3, "TAG");
                C0KZV.LIZIZ(TAG3);
            }
        }
    }

    private final void setRifleBuilder(RifleBuilder rifleBuilder) {
        C1256230igc c1256230igc = this.rifleBuilder$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        synchronized (c1256230igc) {
            c1256230igc.a = rifleBuilder;
            c1256230igc.b = true;
        }
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public void init(RifleBuilder rifleBuilder) {
        setRifleBuilder(rifleBuilder);
        rifleBuilder.getClass();
        C1239010iEq.LIZ(null, null, "init");
        checkInit();
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public IRifleContainerHandler load(RifleLoaderBuilder rifleLoaderBuilder) {
        C1239010iEq.LIZ(rifleLoaderBuilder.LJJIIJZLJL, rifleLoaderBuilder.LJJJ, TrackLoadSettingsAtom.TYPE);
        checkInit();
        BulletCoreManager.LIZLLL.getClass();
        BulletCoreManager.LIZ();
        Lazy lazy = rifleLoaderBuilder.LJJIII;
        KProperty[] kPropertyArr = RifleLoaderBuilder.LJJJIL;
        if (!((Map) lazy.getValue()).isEmpty()) {
            for (Map.Entry entry : ((Map) rifleLoaderBuilder.LJJIII.getValue()).entrySet()) {
                registerBridgeEventObserver((EventType) entry.getKey(), (InterfaceC1515020pQ1) entry.getValue());
            }
        }
        RifleContainerLoaderDispatcher.LIZJ.getClass();
        ContainerType type = rifleLoaderBuilder.LJJJI.getType();
        Lazy lazy2 = RifleContainerLoaderDispatcher.LIZIZ;
        KProperty[] kPropertyArr2 = RifleContainerLoaderDispatcher.LIZ;
        InterfaceC1540880q5j interfaceC1540880q5j = (InterfaceC1540880q5j) ((Map) lazy2.getValue()).get(type);
        if (interfaceC1540880q5j == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load dispatch failed for containerType:");
            sb.append(type);
            sb.append(" uri is ");
            sb.append(rifleLoaderBuilder.LJJJ);
            StringBuilderCache.release(sb);
            C0KZV.LIZIZ("ContainerLoaderDispatcher");
            return null;
        }
        return interfaceC1540880q5j.load(rifleLoaderBuilder);
    }

    private final void initializeBulletInternal(C1540980q5t c1540980q5t) {
        IWebGlobalConfigService webGlobalConfigService;
        ILynxGlobalConfigService lynxGlobalConfigService;
        InitializeConfig initializeConfig = new InitializeConfig(c1540980q5t.LIZLLL, c1540980q5t.LIZJ);
        initializeConfig.setDebuggable(c1540980q5t.LIZIZ);
        initializeConfig.setDebugInfo(c1540980q5t.LIZ);
        initializeConfig.setLynxConfig(c1540980q5t.LJ);
        initializeConfig.setPageConfig(c1540980q5t.LJII);
        initializeConfig.setSchemaConfig(c1540980q5t.LJIIIZ);
        initializeConfig.setResourceLoaderConfig(c1540980q5t.LJIIIIZZ);
        initializeConfig.setMonitorReportConfig(c1540980q5t.LJI, c1540980q5t.LJFF);
        initializeConfig.addService(IViewService.class, c1540980q5t.LJIIJ);
        C1540920q5n c1540920q5n = C1540920q5n.LIZJ;
        final IResourceLoadDepend iResourceLoadDepend = getRifleBuilder().LJIIJJI;
        c1540920q5n.getClass();
        PrefetchProcessor.EnvConfigurator envConfiguratorInitWith = PrefetchProcessor.Companion.initWith("rifle");
        envConfiguratorInitWith.setConfigProvider(new IConfigProvider() { // from class: X.0q5f
            @Override // com.bytedance.ies.tools.prefetch.IConfigProvider
            public final List<String> getConfigString() {
                boolean z;
                String strLoadPrefetchConfig;
                List<String> listListOf;
                C1540920q5n c1540920q5n2 = C1540920q5n.LIZJ;
                IResourceLoadDepend iResourceLoadDepend2 = iResourceLoadDepend;
                synchronized (c1540920q5n2) {
                    String TAG2 = C1540920q5n.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(TAG2, "TAG");
                    C0KZV.LIZ(TAG2);
                    String str = C1540920q5n.LIZIZ;
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        strLoadPrefetchConfig = C1540920q5n.LIZIZ;
                    } else {
                        if (iResourceLoadDepend2 != null) {
                            try {
                                IResourceLoadStrategy resourceLoadStrategy = iResourceLoadDepend2.getResourceLoadStrategy();
                                if (resourceLoadStrategy != null) {
                                    strLoadPrefetchConfig = resourceLoadStrategy.loadPrefetchConfig(iResourceLoadDepend2);
                                }
                                C1540920q5n.LIZIZ = strLoadPrefetchConfig;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.web.hyb11", "loadPrefetchConfig", "java/lang/Throwable", ProfileManager.VERSION);
                                String TAG3 = C1540920q5n.LIZ;
                                Intrinsics.checkExpressionValueIsNotNull(TAG3, "TAG");
                                C0KZV.LIZIZ(TAG3);
                                strLoadPrefetchConfig = null;
                            }
                        }
                        strLoadPrefetchConfig = null;
                        C1540920q5n.LIZIZ = strLoadPrefetchConfig;
                    }
                }
                if (strLoadPrefetchConfig != null && (listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLoadPrefetchConfig)) != null) {
                    return listListOf;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        envConfiguratorInitWith.setNetworkExecutor((INetworkExecutor) C1548690qIK.LIZIZ);
        Object value = ThreadUtils.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ioExecutorService>(...)");
        envConfiguratorInitWith.setWorkerExecutor((Executor) value);
        initializeConfig.addService(IPrefetchService.class, new PrefetchService(envConfiguratorInitWith.apply(), "__prefetch"));
        initializeConfig.addService(IPopUpService.class, new C1534990pwE());
        initializeConfig.addService(ISettingService.class, new C1540850q5g());
        InterfaceC1526670pio interfaceC1526670pioLIZIZ = C1515510pQo.LIZIZ();
        if (interfaceC1526670pioLIZIZ == null || (webGlobalConfigService = interfaceC1526670pioLIZIZ.getWebGlobalConfigService()) == null) {
            webGlobalConfigService = new BaseWebGlobalConfigService() { // from class: X.0q5p
            };
        }
        initializeConfig.addService(IWebGlobalConfigService.class, webGlobalConfigService);
        ILynxBehaviorProvider iLynxBehaviorProvider = getRifleBuilder().LJIIIZ;
        InterfaceC1526700pir interfaceC1526700pirLIZ = C1515510pQo.LIZ();
        if (interfaceC1526700pirLIZ == null || (lynxGlobalConfigService = interfaceC1526700pirLIZ.getLynxGlobalConfigService(iLynxBehaviorProvider)) == null) {
            lynxGlobalConfigService = new BaseLynxGlobalConfigService() { // from class: X.0q5o
            };
        }
        initializeConfig.addService(ILynxGlobalConfigService.class, lynxGlobalConfigService);
        initializeConfig.addService(InterfaceC1541350q6U.class, new C1540900q5l() { // from class: X.0q5k
            @Override // X.InterfaceC1541350q6U
            public final InterfaceC1541330q6S LIZ(ContextProviderFactory contextProviderFactory) {
                return new C1543260q9Z(contextProviderFactory);
            }
        });
        getRifleBuilder().getClass();
        initializeConfig.addService(IBridgeService.class, new BaseBridgeService() { // from class: X.0pNX
            public final /* synthetic */ IBridgeMethodProvider a = null;

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean useWebXBridge3() {
                RifleSettingManager.LIZJ.getClass();
                C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
                if (c1541010q5wLIZ != null) {
                    return c1541010q5wLIZ.LJII();
                }
                return super.useWebXBridge3();
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean useXBridge3() {
                RifleSettingManager.LIZJ.getClass();
                C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
                if (c1541010q5wLIZ != null) {
                    return c1541010q5wLIZ.LJIIIIZZ();
                }
                return super.useXBridge3();
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IBridgeMethod> createBridges(ContextProviderFactory contextProviderFactory) {
                List<IBridgeMethod> listCreateBridges;
                List<IBridgeMethod> listCreateBridges2;
                ArrayList arrayList = new ArrayList();
                IBridgeMethodProvider iBridgeMethodProvider = this.a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(C1514880pPn.LIZ(contextProviderFactory));
                arrayList2.add(new C1513520pNb(contextProviderFactory));
                arrayList2.add(new C1542000q7X(contextProviderFactory));
                arrayList2.add(new C1509230pGg(contextProviderFactory));
                arrayList2.add(new C1513570pNg(contextProviderFactory));
                arrayList2.add(new C1513420pNR(contextProviderFactory));
                arrayList2.add(new C1509580pHF(contextProviderFactory));
                arrayList2.add(new C1513550pNe(contextProviderFactory));
                arrayList2.add(new C1513540pNd(contextProviderFactory));
                if (iBridgeMethodProvider != null && (listCreateBridges2 = iBridgeMethodProvider.createBridges(contextProviderFactory)) != null && (!listCreateBridges2.isEmpty())) {
                    arrayList2.addAll(listCreateBridges2);
                }
                IBridgeMethodProvider iBridgeMethodProvider2 = (IBridgeMethodProvider) contextProviderFactory.provideInstance(IBridgeMethodProvider.class);
                if (iBridgeMethodProvider2 != null && (listCreateBridges = iBridgeMethodProvider2.createBridges(contextProviderFactory)) != null && (!listCreateBridges.isEmpty())) {
                    arrayList2.addAll(listCreateBridges);
                }
                arrayList.addAll(arrayList2);
                return arrayList;
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final List<IDLXBridgeMethod> createStatefulBridges(final ContextProviderFactory contextProviderFactory) throws IllegalAccessException, InstantiationException {
                ArrayList arrayList;
                Collection<Class<? extends XBridgeMethod>> collectionValues;
                List<IBridgeMethod> listCreateBridges;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(C1514880pPn.LIZ(contextProviderFactory));
                arrayList2.add(new C1513520pNb(contextProviderFactory));
                arrayList2.add(new C1542000q7X(contextProviderFactory));
                arrayList2.add(new C1509230pGg(contextProviderFactory));
                arrayList2.add(new C1513570pNg(contextProviderFactory));
                arrayList2.add(new C1513420pNR(contextProviderFactory));
                arrayList2.add(new C1509580pHF(contextProviderFactory));
                arrayList2.add(new C1513550pNe(contextProviderFactory));
                arrayList2.add(new C1513540pNd(contextProviderFactory));
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    IGenericBridgeMethod iGenericBridgeMethod = (IGenericBridgeMethod) next;
                    IStatefulRifleBridgeFilter iStatefulRifleBridgeFilter = (IStatefulRifleBridgeFilter) contextProviderFactory.provideInstance(IStatefulRifleBridgeFilter.class);
                    if (iStatefulRifleBridgeFilter == null || iStatefulRifleBridgeFilter.filter(iGenericBridgeMethod.getName())) {
                        arrayList3.add(next);
                    }
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(IDLBridgeTransformer.INSTANCE.bulletBridge2IDLXBridgeMethod((IBridgeMethod) it2.next()));
                }
                IStatefulBridgeMethodProvider iStatefulBridgeMethodProvider = (IStatefulBridgeMethodProvider) contextProviderFactory.provideInstance(IStatefulBridgeMethodProvider.class);
                if (iStatefulBridgeMethodProvider != null && (listCreateBridges = iStatefulBridgeMethodProvider.createBridges(contextProviderFactory)) != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listCreateBridges, 10));
                    Iterator<T> it3 = listCreateBridges.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(IDLBridgeTransformer.INSTANCE.bulletBridge2IDLXBridgeMethod((IBridgeMethod) it3.next()));
                    }
                } else {
                    arrayList = new ArrayList();
                }
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList);
                ArrayList arrayList5 = new ArrayList();
                XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
                xContextProviderFactory.registerWeakHolder(Context.class, contextProviderFactory.provideInstance(Context.class));
                xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, contextProviderFactory);
                xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pNY
                    @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
                    public final String getNameSpace() {
                        return "rifle_x_bridge";
                    }
                });
                RifleSettingManager.LIZJ.getClass();
                C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
                if (c1541010q5wLIZ != null) {
                    int iLIZ = c1541010q5wLIZ.LIZ();
                    if ((iLIZ & 1) == 1) {
                        xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0g1n
                            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
                            public final void sendJsEvent(String str, XReadableMap xReadableMap) {
                                IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                                if (iBulletContainer != null) {
                                    iBulletContainer.onEvent(new IEvent(str, xReadableMap) { // from class: X.0g1m
                                        public final String LIZ;
                                        public final JSONObject LIZIZ;
                                        public final /* synthetic */ XReadableMap LIZJ;

                                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                        public final String getName() {
                                            return this.LIZ;
                                        }

                                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                        public final Object getParams() {
                                            return this.LIZIZ;
                                        }

                                        {
                                            JSONObject jSONObjectXReadableMapToJSONObject;
                                            this.LIZJ = xReadableMap;
                                            this.LIZ = str;
                                            this.LIZIZ = (xReadableMap == null || (jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) ? new JSONObject() : jSONObjectXReadableMapToJSONObject;
                                        }
                                    });
                                }
                            }
                        });
                    }
                    if ((iLIZ & 2) == 2) {
                        xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0p5L
                            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
                            public final String provideContainerID() {
                                String sessionId;
                                IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                                if (iBulletContainer != null && (sessionId = iBulletContainer.getSessionId()) != null) {
                                    return sessionId;
                                }
                                return "";
                            }
                        });
                    }
                }
                Map<String, Class<? extends XBridgeMethod>> methodList = XBridge.INSTANCE.getMethodList(XBridgePlatformType.ALL, "rifle_x_bridge");
                if (methodList != null && (collectionValues = methodList.values()) != null) {
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                    Iterator<T> it4 = collectionValues.iterator();
                    while (it4.hasNext()) {
                        Class cls = (Class) it4.next();
                        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
                        Object objNewInstance = cls.newInstance();
                        XBridgeMethod xBridgeMethod = (XBridgeMethod) objNewInstance;
                        xBridgeMethod.setProviderFactory(xContextProviderFactory);
                        Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "it.newInstance().apply {…actory(contextProvider) }");
                        arrayList6.add(Boolean.valueOf(arrayList5.add(iDLBridgeTransformer.originXBridge2Xbridge3(xBridgeMethod))));
                    }
                }
                return CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList5);
            }
        });
        initializeConfig.addService(InterfaceC1514660pPR.class, new C1514640pPP());
        Lazy lazy = getRifleBuilder().LJIILL;
        KProperty[] kPropertyArr = RifleBuilder.LJIILLIIL;
        for (Map.Entry entry : ((Map) lazy.getValue()).entrySet()) {
            ServiceCenter.Companion.instance().bind((String) entry.getKey(), (ServiceMap) entry.getValue());
        }
        BulletSdk.INSTANCE.init(initializeConfig);
        BulletCoreManager.LIZLLL.getClass();
        BulletCoreManager.LIZIZ = true;
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public void dispatchEvent(EventType eventType, InterfaceC1513470pNW interfaceC1513470pNW) {
        RifleEventCenter.LIZLLL.getClass();
        C1515000pPz.LIZ().LIZ(eventType, interfaceC1513470pNW);
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public void unRegisterBridgeEventObserver(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1) {
        RifleEventCenter.LIZLLL.getClass();
        C1515000pPz.LIZ().LIZLLL(eventType, interfaceC1515020pQ1);
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public void registerBridgeEventObserver(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1) {
        RifleEventCenter.LIZLLL.getClass();
        RifleEventCenter rifleEventCenterLIZ = C1515000pPz.LIZ();
        synchronized (rifleEventCenterLIZ) {
            rifleEventCenterLIZ.LIZJ(eventType, interfaceC1515020pQ1, rifleEventCenterLIZ.LIZIZ());
        }
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public void preload(List<String> list, IResourceLoadDepend iResourceLoadDepend, OnUpdateListener onUpdateListener) {
        C1239010iEq.LIZ(null, null, "preload");
        checkInit();
        iResourceLoadDepend.getResourceLoadStrategy().checkUpdate(iResourceLoadDepend, list, onUpdateListener);
    }

    @Override // com.bytedance.ies.android.rifle.IRifleService
    public IRiflePreRenderHandler preRender(RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
        C1239010iEq.LIZ(rifleLoaderBuilder.LJJIIJZLJL, rifleLoaderBuilder.LJJJ, "preRender");
        checkInit();
        RifleContainerLoaderDispatcher.LIZJ.getClass();
        ContainerType type = rifleLoaderBuilder.LJJJI.getType();
        try {
            Lazy lazy = RifleContainerLoaderDispatcher.LIZIZ;
            KProperty[] kPropertyArr = RifleContainerLoaderDispatcher.LIZ;
            InterfaceC1540880q5j interfaceC1540880q5j = (InterfaceC1540880q5j) ((Map) lazy.getValue()).get(type);
            if (interfaceC1540880q5j != null) {
                return interfaceC1540880q5j.preRender(rifleLoaderBuilder, iPreRenderCallback, interfaceC1540970q5s);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.con.loa.RifleContainerLoaderDispatcher", "dispatchPreRender", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("containerType:");
            sb.append(type);
            sb.append(" is not supported preRender right now");
            StringBuilderCache.release(sb);
            C0KZV.LIZIZ("ContainerLoaderDispatcher");
            return null;
        }
    }
}
