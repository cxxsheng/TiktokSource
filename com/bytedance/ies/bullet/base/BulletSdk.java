package com.bytedance.ies.bullet.base;

import X.C1517240pTb;
import X.C1522350pbq;
import X.C1522520pc7;
import X.C1522530pc8;
import X.C1524750pfi;
import X.C1524760pfj;
import X.C1525810phQ;
import X.C1526230pi6;
import X.C1526290piC;
import X.C1526300piD;
import X.C1528930pmS;
import X.C967470bAs;
import X.ComponentCallbacks2C1526360piJ;
import X.InterfaceC1523220pdF;
import X.InterfaceC1524720pff;
import X.InterfaceC1525490pgu;
import X.InterfaceC1526320piF;
import X.InterfaceC522600KUt;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.argus.api.params.ArgusResourceFrom;
import com.bytedance.ies.argus.base.ArgusInitializer;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.bullet.base.storage.LocalStorage;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.LifeCycleManager;
import com.bytedance.ies.bullet.core.common.DebugConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.pool.PreRenderConfig;
import com.bytedance.ies.bullet.pool.PreRenderService;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.preloadv2.cache.ByteArrayPreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType;
import com.bytedance.ies.bullet.preloadv2.cache.TemplateMemCache;
import com.bytedance.ies.bullet.preloadv2.cache.TemplatePreloadItem;
import com.bytedance.ies.bullet.preloadv2.redirect.RedirectManager;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.bullet.secure.GeckoLoaderSecureManager;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IGlobalPropsInjectService;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.IPreRenderConfig;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.IPrefetchV2Service;
import com.bytedance.ies.bullet.service.base.IPreloadV2Service;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.settings.AppInfo;
import com.bytedance.ies.bullet.service.base.settings.BridgeAuthRecoveryConfig;
import com.bytedance.ies.bullet.service.base.settings.BulletSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.ResourceLoaderSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.bullet.service.monitor.BulletMonitor;
import com.bytedance.ies.bullet.service.monitor.deviceperf.CpuMemoryHelper;
import com.bytedance.ies.bullet.service.monitor.memorywarning.MemoryWarningNotice;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.popup.PopupConfig;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.ies.bullet.service.receiver.BulletReceiverCenter;
import com.bytedance.ies.bullet.service.router.DefaultRouterInterceptor;
import com.bytedance.ies.bullet.service.router.IRouterInterceptor;
import com.bytedance.ies.bullet.service.router.RouterService;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.settings.BulletSettingsService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.XBridgeAuthRecoveryManager;
import com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.runtime.utils.XDefaultHostNetworkDependImpl;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.utils.Logger;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletSdk {
    public static volatile boolean defaultBidReady;
    public static final BulletSdk INSTANCE = new BulletSdk();
    public static final Object lockObj = new Object();
    public static ComponentCallbacks2C1526360piJ componentCallbacks2 = new ComponentCallbacks2() { // from class: X.0piJ
        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration newConfig) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            long jLongValue;
            Long l;
            CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
            Map<String, Long> memory = cpuMemoryHelper.getMemory();
            if (memory != null && (l = memory.get("mem_java_used")) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            cpuMemoryHelper.setMemorySizeOnWaring(jLongValue);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("memory_warning  onTrimMemory mem: ");
            sb.append(cpuMemoryHelper.getMemorySizeOnWaring());
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "CpuMemoryPerfMetric");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MEMORY_WARNING  onTrimMemory level:");
            sb2.append(i);
            bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "CpuMemoryPerfMetric");
            if (i != 5) {
                if (i != 10) {
                    if (i == 15) {
                        MemoryWarningNotice.INSTANCE.notify(i);
                        return;
                    }
                    return;
                }
                MemoryWarningNotice.INSTANCE.notify(i);
                return;
            }
            MemoryWarningNotice.INSTANCE.notify(i);
        }
    };

    public final boolean isDefaultBidReady() {
        return defaultBidReady;
    }

    private final boolean initializeDefaultBid(String str) {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
            if (!(objNewInstance instanceof InterfaceC1526320piF)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initializeDefaultBid failed, class name = ");
                sb.append(str);
                sb.append(", error info = invalid initialize");
                C1526300piD.LIZ(StringBuilderCache.release(sb), null, false);
                return false;
            }
            ((InterfaceC1526320piF) objNewInstance).init();
            if (!defaultBidReady) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initializeDefaultBid failed, class name = ");
                sb2.append(str);
                sb2.append(", error info = initializer not work");
                C1526300piD.LIZ(StringBuilderCache.release(sb2), null, false);
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ba.bul57", "inidefbid", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initializeDefaultBid failed, class name = ");
            sb3.append(str);
            sb3.append(", error info = ");
            sb3.append(th.getMessage());
            C1526300piD.LIZ(StringBuilderCache.release(sb3), th, false);
            return false;
        }
    }

    public final void ensureDefaultBidReady(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (defaultBidReady) {
            return;
        }
        String packageName = context.getApplicationContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        if (StringsKt__StringsJVMKt.startsWith$default(packageName, "com.ss.android.ugc.aweme", false, 2, null) || packageName.equals("com.ss.android.ugc.live") || packageName.equals("com.ss.android.yumme.video") || packageName.equals("com.ss.android.ugc.livelite") || packageName.equals("my.maya.android")) {
            packageName = "com.ss.android.ugc.aweme";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append(".bullet.BulletDefaultInitializer");
        initializeDefaultBid(StringBuilderCache.release(sb));
    }

    public final void init(InitializeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletSdk:init start with ");
        sb.append(config.getBid());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XInit");
        if ("default_bid" != config.getBid()) {
            ensureDefaultBidReady(config.getApplication());
        }
        if ("default_bid" == config.getBid()) {
            if (defaultBidReady) {
                return;
            }
            synchronized (lockObj) {
                if (defaultBidReady) {
                    return;
                }
                INSTANCE.initInternal(config);
                defaultBidReady = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BulletSdk: init success with ");
                sb2.append(config.getBid());
                bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XInit");
                return;
            }
        }
        initInternal(config);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BulletSdk:init success with ");
        sb3.append(config.getBid());
        bulletLogger.printLog(StringBuilderCache.release(sb3), LogLevel.I, "XInit");
    }

    /* JADX WARN: Type inference failed for: r16v1, types: [X.0KUs] */
    /* JADX WARN: Type inference failed for: r7v9, types: [X.0pfx] */
    private final void initInternal(InitializeConfig initializeConfig) {
        boolean zBooleanValue;
        String updateVersion;
        AppInfo appInfo;
        String string;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SharedPreferences.Editor editorPutString;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletSdk:init internal start with ");
        sb.append(initializeConfig.getBid());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XInit");
        String bid = initializeConfig.getBid();
        ServiceMap serviceMap$anniex_release = initializeConfig.getServiceMap$anniex_release();
        Application application = initializeConfig.getApplication();
        DebugInfo debugInfo$anniex_release = initializeConfig.getDebugInfo$anniex_release();
        Boolean debuggable$anniex_release = initializeConfig.getDebuggable$anniex_release();
        if (debuggable$anniex_release != null) {
            zBooleanValue = debuggable$anniex_release.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ResourceLoaderConfig resourceLoaderConfig$anniex_release = initializeConfig.getResourceLoaderConfig$anniex_release();
        GlobalSchemaConfig schemaConfig$anniex_release = initializeConfig.getSchemaConfig$anniex_release();
        IRouterInterceptor routerInterceptor$anniex_release = initializeConfig.getRouterInterceptor$anniex_release();
        if (routerInterceptor$anniex_release == null) {
            routerInterceptor$anniex_release = new DefaultRouterInterceptor();
        }
        IPreRenderConfig preRenderConfig$anniex_release = initializeConfig.getPreRenderConfig$anniex_release();
        if (preRenderConfig$anniex_release == null) {
            preRenderConfig$anniex_release = new PreRenderConfig.Builder().build();
        }
        if (!defaultBidReady && Intrinsics.areEqual(bid, "default_bid")) {
            application.registerComponentCallbacks(componentCallbacks2);
            bulletLogger.setDebug(zBooleanValue);
            BulletEnv.Companion companion = BulletEnv.Companion;
            companion.getInstance().LIZ(application);
            companion.getInstance().LIZ = zBooleanValue;
            BulletMonitor.INSTANCE.setMonitor(AFLambdaS329S0000000_31.get$arr$(150));
            ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
            resourceLoader.init(application, zBooleanValue);
            if (resourceLoader.getPreloadLoader() == null) {
                resourceLoader.setPreloadLoader(new IXResourceLoader() { // from class: X.0pmU
                    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
                    public final void cancelLoad() {
                    }

                    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
                    public final ResourceInfo loadSync(ResourceInfo input, TaskConfig config) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intrinsics.checkNotNullParameter(config, "config");
                        ResourceInfo resourceInfoLIZ = LIZ(input, config);
                        if (resourceInfoLIZ == null) {
                            PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("PreloadLoader miss ");
                            sb2.append(input.getSrcUri());
                            String strRelease = StringBuilderCache.release(sb2);
                            preloadLogger.getClass();
                            PreloadLogger.LIZ(strRelease);
                            return resourceInfoLIZ;
                        }
                        PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("PreloadLoader hit ");
                        sb3.append(input.getSrcUri());
                        String strRelease2 = StringBuilderCache.release(sb3);
                        preloadLogger2.getClass();
                        PreloadLogger.LIZ(strRelease2);
                        return resourceInfoLIZ;
                    }

                    public static ResourceInfo LIZ(ResourceInfo resourceInfo, TaskConfig taskConfig) {
                        ResourceInfo resourceInfo2;
                        ByteArrayPreloadItem byteArrayPreloadItem;
                        PreloadV2.LIZ.getClass();
                        ResourceInfo resourceInfo3 = null;
                        bArr = null;
                        byte[] bArr = null;
                        resourceInfo3 = null;
                        resourceInfo3 = null;
                        resourceInfo3 = null;
                        byte[] bArr2 = null;
                        resourceInfo3 = null;
                        resourceInfo3 = null;
                        if (!PreloadV2.LIZIZ) {
                            resourceInfo.setPreloadFailMessage("disable by settings");
                            return null;
                        }
                        if (taskConfig.isPreload()) {
                            resourceInfo.setPreloadFailMessage("preload process");
                            return null;
                        }
                        String string2 = resourceInfo.getSrcUri().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "input.srcUri.toString()");
                        String strLIZIZ = C1528610plw.LIZIZ(taskConfig, string2);
                        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PreloadLoader ");
                        sb2.append(strLIZIZ);
                        String strRelease = StringBuilderCache.release(sb2);
                        preloadLogger.getClass();
                        PreloadLogger.LIZ(strRelease);
                        if (Intrinsics.areEqual(taskConfig.getResTag(), "template")) {
                            TemplateMemCache templateMemCache = TemplateMemCache.INSTANCE;
                            PreloadItem cache = templateMemCache.getCache(strLIZIZ);
                            if (cache != null) {
                                ResourceInfo resourceInfo4 = cache.LJIIJJI;
                                if (resourceInfo4 != null) {
                                    if ((cache instanceof TemplatePreloadItem) && (byteArrayPreloadItem = (ByteArrayPreloadItem) cache) != null) {
                                        bArr = byteArrayPreloadItem.LJIL;
                                    }
                                    resourceInfo4.setByteArray(bArr);
                                    resourceInfo4.setUsePreloadCache(true);
                                    resourceInfo4.setFromMemory(true);
                                    resourceInfo3 = resourceInfo4;
                                }
                                templateMemCache.LJFF(strLIZIZ);
                                if (resourceInfo3 == null) {
                                }
                            }
                            return resourceInfo3;
                        }
                        PreloadItem cache2 = C1530400pop.LIZLLL.getCache(strLIZIZ);
                        if (cache2 != null || (cache2 = C1530410poq.LIZLLL.getCache(strLIZIZ)) != null) {
                            if (cache2 instanceof ByteArrayPreloadItem) {
                                ResourceInfo resourceInfo5 = cache2.LJIIJJI;
                                if (resourceInfo5 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("命中内存缓存 byteArray ");
                                    sb3.append(cache2.LIZJ.getTag());
                                    sb3.append(' ');
                                    sb3.append(strLIZIZ);
                                    preloadLogger.i(StringBuilderCache.release(sb3));
                                    ByteArrayPreloadItem byteArrayPreloadItem2 = (ByteArrayPreloadItem) cache2;
                                    if (byteArrayPreloadItem2 != null) {
                                        bArr2 = byteArrayPreloadItem2.LJIL;
                                    }
                                    resourceInfo5.setByteArray(bArr2);
                                    resourceInfo5.setUsePreloadCache(true);
                                    resourceInfo5.setFromMemory(true);
                                    return resourceInfo5;
                                }
                            } else {
                                PreloadResourceType preloadResourceType = cache2.LIZJ;
                                if ((preloadResourceType == PreloadResourceType.Lottie || preloadResourceType == PreloadResourceType.Any) && (resourceInfo2 = cache2.LJIIJJI) != null) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("命中磁盘缓存 lottie ");
                                    sb4.append(cache2.LIZJ.getTag());
                                    sb4.append(' ');
                                    sb4.append(strLIZIZ);
                                    preloadLogger.i(StringBuilderCache.release(sb4));
                                    resourceInfo2.setUsePreloadCache(true);
                                    resourceInfo2.setFromMemory(true);
                                    return resourceInfo2;
                                }
                            }
                        }
                        resourceInfo.setPreloadFailMessage("preload mem miss");
                        return resourceInfo3;
                    }

                    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
                    public final void loadAsync(ResourceInfo input, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, Function1<? super Throwable, Unit> reject) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(resolve, "resolve");
                        Intrinsics.checkNotNullParameter(reject, "reject");
                        ResourceInfo resourceInfoLIZ = LIZ(input, config);
                        if (resourceInfoLIZ == null) {
                            PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("PreloadLoader miss ");
                            sb2.append(input.getSrcUri());
                            String strRelease = StringBuilderCache.release(sb2);
                            preloadLogger.getClass();
                            PreloadLogger.LIZ(strRelease);
                            reject.invoke(new Throwable(input.getPreloadFailMessage()));
                            return;
                        }
                        PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("PreloadLoader hit ");
                        sb3.append(input.getSrcUri());
                        String strRelease2 = StringBuilderCache.release(sb3);
                        preloadLogger2.getClass();
                        PreloadLogger.LIZ(strRelease2);
                        resolve.invoke(resourceInfoLIZ);
                    }
                });
            }
            LifeCycleManager.INSTANCE.register(application);
            XBridgeInject.INSTANCE.inject(new Logger() { // from class: X.0pTX
                @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
                public final void d(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BulletLogger.INSTANCE.onLog(msg, LogLevel.D);
                }

                @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
                public final void e(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BulletLogger.INSTANCE.onLog(msg, LogLevel.E);
                }

                @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
                public final void i(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BulletLogger.INSTANCE.onLog(msg, LogLevel.I);
                }

                @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
                public final void w(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BulletLogger.INSTANCE.onLog(msg, LogLevel.W);
                }
            });
            XBridgeAuthRecoveryManager.INSTANCE.setConfigProvider(new XBridgeRecoveryConfigProvider() { // from class: X.0ps0
                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final long authRequestInterval() {
                    return LIZ().getAuthRequestInterval();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final boolean enableAuthConfigRequest() {
                    return LIZ().getEnableAuthConfigRequest();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final boolean enableConfigUpdate() {
                    return LIZ().getEnableConfigUpdate();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final List<String> getCloseAuthUrls() {
                    return LIZ().getCloseAuthUrls();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final int getSettingsVersion() {
                    return LIZ().getSettingsVersion();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final boolean isCloseAllAuth() {
                    return LIZ().isCloseAllAuth();
                }

                public static BridgeAuthRecoveryConfig LIZ() {
                    CommonConfig commonConfig;
                    BridgeAuthRecoveryConfig bridgeAuthRecoveryConfig;
                    IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
                    if (iBulletSettingsService == null || (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) == null || (bridgeAuthRecoveryConfig = commonConfig.getBridgeAuthRecoveryConfig()) == null) {
                        return new BridgeAuthRecoveryConfig();
                    }
                    return bridgeAuthRecoveryConfig;
                }
            });
            Lazy lazy = LocalStorage.LIZ;
            SharedPreferences sharedPreferences2 = (SharedPreferences) lazy.getValue();
            if (sharedPreferences2 != null) {
                string = sharedPreferences2.getString("version_name", null);
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual("9.2.0", string) && (sharedPreferences = (SharedPreferences) lazy.getValue()) != null && (editorEdit = sharedPreferences.edit()) != null && (editorClear = editorEdit.clear()) != null && (editorPutString = editorClear.putString("version_name", "9.2.0")) != null) {
                editorPutString.apply();
            }
        }
        String name = ISettingService.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "ISettingService::class.java.name");
        IBulletService iBulletService = serviceMap$anniex_release.get(name);
        if (iBulletService != null) {
            ServiceCenter.Companion.instance().bind(initializeConfig.getBid(), ISettingService.class, iBulletService);
        }
        DebugConfig debugConfig = DebugConfig.INSTANCE;
        if (debugInfo$anniex_release == null) {
            debugInfo$anniex_release = debugConfig.getDefault();
        }
        debugConfig.bind(bid, debugInfo$anniex_release);
        if (resourceLoaderConfig$anniex_release != null) {
            ResourceLoader.INSTANCE.register(bid, resourceLoaderConfig$anniex_release);
            BulletEnv.Companion companion2 = BulletEnv.Companion;
            companion2.getInstance().LIZLLL = resourceLoaderConfig$anniex_release.getAppId();
            companion2.getInstance().LJFF = resourceLoaderConfig$anniex_release.getAppVersion();
            companion2.getInstance().LJI = resourceLoaderConfig$anniex_release.getDid();
        } else if (Intrinsics.areEqual("default_bid", bid)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(bid);
            sb2.append(" should have resourceLoaderConfig");
            C1526300piD.LIZ(StringBuilderCache.release(sb2), null, zBooleanValue);
        }
        if (schemaConfig$anniex_release != null) {
            SchemaService.Companion.getInstance().bindConfig(bid, schemaConfig$anniex_release);
        } else if (Intrinsics.areEqual("default_bid", bid)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(bid);
            sb3.append(" should have schemaConfig");
            C1526300piD.LIZ(StringBuilderCache.release(sb3), null, zBooleanValue);
        }
        BulletReceiverCenter.INSTANCE.registerAllReceiver(application);
        RouterService routerService = new RouterService(bid, routerInterceptor$anniex_release);
        StandardServiceManager standardServiceManager = StandardServiceManager.INSTANCE;
        standardServiceManager.put(bid, routerService);
        standardServiceManager.put(bid, new PreRenderService(bid, preRenderConfig$anniex_release), IPreRenderService.class);
        standardServiceManager.put(new C1525810phQ(), IWebPreCreateService.class);
        standardServiceManager.put(new C1526290piC(), InterfaceC1525490pgu.class);
        standardServiceManager.put(new C1526230pi6(), IPrefetchV2Service.class);
        standardServiceManager.put(new C1528930pmS(application), IPreloadV2Service.class);
        standardServiceManager.put(new IGlobalPropsInjectService() { // from class: X.0hrm
            @Override // com.bytedance.ies.bullet.service.base.IGlobalPropsInjectService
            public final Map<String, Object> getStorageValues(Uri uri, Context context) {
                if (context == null) {
                    return new LinkedHashMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String queryParameter = null;
                if (uri != null && uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("bullet_storage_keys");
                }
                if (LoaderUtils.INSTANCE.isNotNullOrEmpty(queryParameter)) {
                    String strDecode = Uri.decode(queryParameter);
                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(it)");
                    List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(context);
                    for (String str : listSplit$default) {
                        Object storageItem = iNativeStorageProviderNativeStorage.getStorageItem(str, "getStorageValues", "");
                        if (storageItem != null) {
                            linkedHashMap.put(str, storageItem);
                        }
                    }
                    BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("GlobalPropsInject-getStorageValues.user_domain_map:");
                    sb4.append(linkedHashMap);
                    bulletLogger2.printLog(StringBuilderCache.release(sb4), LogLevel.I, "");
                }
                return linkedHashMap;
            }

            @Override // com.bytedance.ies.bullet.service.base.IGlobalPropsInjectService
            public final Map<String, Object> getUserDomainStorageValues(Uri uri, Context context) {
                Boolean boolValueOf;
                String userId;
                String queryParameter;
                if (context == null) {
                    return new LinkedHashMap();
                }
                XBaseRuntime.INSTANCE.getClass();
                IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
                List<String> listSplit$default = null;
                if (iHostUserDepend != null) {
                    boolValueOf = Boolean.valueOf(iHostUserDepend.hasLogin());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    BulletLogger.INSTANCE.printLog("GlobalPropsInject:getUserDomainStorageValuesFail.Fail. user is not login ", LogLevel.I, "");
                    return new LinkedHashMap();
                }
                IHostUserDepend iHostUserDepend2 = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend2 != null && (userId = iHostUserDepend2.getUserId()) != null && userId.length() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (uri != null && uri.isHierarchical() && uri != null) {
                        queryParameter = uri.getQueryParameter("user_domain_storage_keys");
                    } else {
                        queryParameter = null;
                    }
                    if (LoaderUtils.INSTANCE.isNotNullOrEmpty(queryParameter)) {
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("GlobalPropsInjectgetUserDomainStorageValues,keyList:");
                        sb4.append(queryParameter);
                        bulletLogger2.printLog(StringBuilderCache.release(sb4), LogLevel.I, "");
                        if (queryParameter != null) {
                            String strDecode = Uri.decode(queryParameter);
                            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(it)");
                            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                        }
                        IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(context);
                        if (listSplit$default != null) {
                            for (String str : listSplit$default) {
                                Triple<Boolean, Boolean, Object> userDomainStorageItem = iUserDomainNativeStorageProviderUserDomainNativeStorage.getUserDomainStorageItem(userId, str, "getUserDomainStorageValues", "");
                                userDomainStorageItem.getFirst().booleanValue();
                                userDomainStorageItem.getSecond().booleanValue();
                                Object third = userDomainStorageItem.getThird();
                                if (third != null) {
                                    linkedHashMap.put(str, third);
                                }
                            }
                        }
                        BulletLogger bulletLogger3 = BulletLogger.INSTANCE;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("GlobalPropsInject-getUserDomainStorageValues.user_domain_map:");
                        sb5.append(linkedHashMap);
                        bulletLogger3.printLog(StringBuilderCache.release(sb5), LogLevel.I, "");
                    }
                    return linkedHashMap;
                }
                BulletLogger.INSTANCE.printLog("GlobalPropsInject:getUserDomainStorageValuesFail.Fail. userId is null or empty.", LogLevel.I, "");
                return new LinkedHashMap();
            }
        }, IGlobalPropsInjectService.class);
        PopUpService popUpService = new PopUpService(new PopupConfig(null));
        ServiceCenter.Companion companion3 = ServiceCenter.Companion;
        companion3.instance().bind(bid, IPopUpService.class, popUpService);
        companion3.instance().bind(bid, serviceMap$anniex_release);
        for (String str : serviceMap$anniex_release.getAllClazzName()) {
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("BulletSdk: insert service ");
            sb4.append(str);
            sb4.append(" for ");
            sb4.append(bid);
            bulletLogger2.printLog(StringBuilderCache.release(sb4), LogLevel.I, "XInit");
        }
        PreLoadService preLoadService = new PreLoadService(application, bid);
        StandardServiceManager standardServiceManager2 = StandardServiceManager.INSTANCE;
        standardServiceManager2.put(bid, preLoadService, IPreLoadService.class);
        if (initializeConfig.getSettingsConfig$anniex_release() != null) {
            BulletLogger.INSTANCE.onLog("BulletSdk, register settings service", LogLevel.I);
            BulletSettingsConfig settingsConfig$anniex_release = initializeConfig.getSettingsConfig$anniex_release();
            if (settingsConfig$anniex_release != null && (appInfo = settingsConfig$anniex_release.getAppInfo()) != null) {
                BulletEnv.Companion companion4 = BulletEnv.Companion;
                String str2 = companion4.getInstance().LIZLLL;
                if (str2 == null || str2.length() == 0) {
                    companion4.getInstance().LIZLLL = appInfo.getAppId();
                }
                companion4.getInstance().LJ = appInfo.getChannel();
                String str3 = companion4.getInstance().LJI;
                if (str3 == null || str3.length() == 0) {
                    companion4.getInstance().LJI = appInfo.getDid();
                }
            }
            BulletSettingsConfig settingsConfig$anniex_release2 = initializeConfig.getSettingsConfig$anniex_release();
            Intrinsics.checkNotNull(settingsConfig$anniex_release2);
            final BulletSettingsService bulletSettingsService = new BulletSettingsService(settingsConfig$anniex_release2);
            bulletSettingsService.c = new InterfaceC1523220pdF() { // from class: X.0pd8
                @Override // X.InterfaceC1523220pdF
                public final void onUpdate() {
                    boolean zBooleanValue2;
                    int iLLJJIJIIJIL;
                    String str4;
                    Boolean boolValueOf;
                    List<Integer> listEmptyList;
                    C1508300pFB c1508300pFBLJFF;
                    Map<String, Map<String, Object>> mapLIZ;
                    Map<String, C1522450pc0> mapLIZ2;
                    C1522350pbq c1522350pbq;
                    boolean z;
                    Boolean boolLJJIIJ;
                    CommonConfig commonConfig = (CommonConfig) bulletSettingsService.obtainSettings(CommonConfig.class);
                    if (commonConfig != null && (boolLJJIIJ = commonConfig.LJJIIJ()) != null) {
                        zBooleanValue2 = boolLJJIIJ.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    BulletLogger.INSTANCE.setDrop(zBooleanValue2);
                    XBridge.INSTANCE.getClass();
                    XBridge.LIZIZ = zBooleanValue2;
                    ResourceLoaderSettingsConfig resourceLoaderSettingsConfig = (ResourceLoaderSettingsConfig) bulletSettingsService.obtainSettings(ResourceLoaderSettingsConfig.class);
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    CommonConfig commonConfig2 = (CommonConfig) bulletSettingsService.obtainSettings(CommonConfig.class);
                    if (commonConfig2 != null) {
                        iLLJJIJIIJIL = commonConfig2.LLJJIJIIJIL();
                    } else {
                        iLLJJIJIIJIL = 4;
                    }
                    hybridLogger.getClass();
                    HybridLogger.LIZ = iLLJJIJIIJIL;
                    if (resourceLoaderSettingsConfig != null) {
                        boolean enableMemCache = resourceLoaderSettingsConfig.getEnableMemCache();
                        int memorySize = resourceLoaderSettingsConfig.getMemorySize();
                        boolean enableRemoteConfig = resourceLoaderSettingsConfig.getEnableRemoteConfig();
                        Map<String, String> prefix2ak = resourceLoaderSettingsConfig.getPrefix2ak();
                        if (prefix2ak == null) {
                            prefix2ak = new LinkedHashMap<>();
                        }
                        ResourceLoader.updateResourceLoaderConfig(enableMemCache, memorySize, enableRemoteConfig, prefix2ak);
                        PreloadV2 preloadV2 = PreloadV2.LIZ;
                        boolean enablePreload = resourceLoaderSettingsConfig.getEnablePreload();
                        preloadV2.getClass();
                        PreloadV2.LIZIZ = enablePreload;
                        PreloadV2.LIZJ = resourceLoaderSettingsConfig.getPreloadTemplateSize();
                        PreloadV2.LIZLLL = resourceLoaderSettingsConfig.getPreloadSubResMemSize() * 1048576;
                        PreloadV2.LJ = resourceLoaderSettingsConfig.LIZLLL();
                        RedirectManager redirectManager = RedirectManager.INSTANCE;
                        boolean zLIZ = resourceLoaderSettingsConfig.LIZ();
                        redirectManager.getClass();
                        RedirectManager.LIZ = zLIZ;
                        if (!resourceLoaderSettingsConfig.LIZIZ() && !IConditionCallKt.enableRedirectDefaultCache()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        RedirectManager.LIZIZ = z;
                    }
                    synchronized (C1523190pdC.LIZ) {
                        C1523190pdC.LIZIZ = Long.valueOf(System.currentTimeMillis());
                    }
                    C822910W9u c822910W9u = (C822910W9u) bulletSettingsService.obtainSettings(C822910W9u.class);
                    Map<String, Map<String, Object>> mapLIZIZ = null;
                    if (c822910W9u != null) {
                        str4 = c822910W9u.LIZ;
                    } else {
                        str4 = null;
                    }
                    Lazy<HybridSecureManager> lazy2 = HybridSecureManager.LIZJ;
                    HybridSecureManager hybridSecureManagerLIZ = C1517240pTb.LIZ();
                    if (str4 == null) {
                        hybridSecureManagerLIZ.getClass();
                        hybridLogger.i("HybridSecureManager", "updateArgusJSONConfig: config is null", null, null);
                    } else {
                        HybridSecureConfig hybridSecureConfig = hybridSecureManagerLIZ.LIZ;
                        if (hybridSecureConfig != null && hybridSecureConfig.LJ) {
                            C1522530pc8.LIZ.getClass();
                            Lazy<ArgusConfigManager> lazy3 = ArgusConfigManager.LJIIJJI;
                            C1522490pc4.LIZ().LJ(str4);
                        }
                    }
                    C1523160pd9 c1523160pd9 = (C1523160pd9) bulletSettingsService.obtainSettings(C1523160pd9.class);
                    if (c1523160pd9 != null) {
                        C1517240pTb.LIZ().getClass();
                        C1523170pdA c1523170pdA = new C1523170pdA();
                        C1523140pd7 c1523140pd7LIZIZ = c1523160pd9.LIZIZ();
                        if (c1523140pd7LIZIZ != null) {
                            new C8168030x();
                            c1523140pd7LIZIZ.LJI();
                            new C8167030w();
                            C1508300pFB c1508300pFBLJFF2 = c1523140pd7LIZIZ.LJFF();
                            if (c1508300pFBLJFF2 != null) {
                                c1508300pFBLJFF2.LIZ();
                            }
                            C1508300pFB c1508300pFBLJFF3 = c1523140pd7LIZIZ.LJFF();
                            if (c1508300pFBLJFF3 != null) {
                                c1508300pFBLJFF3.LIZIZ();
                            }
                            Map<String, C1522450pc0> mapLIZ3 = c1523140pd7LIZIZ.LIZ();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (mapLIZ3 != null) {
                                for (Map.Entry<String, C1522450pc0> entry : mapLIZ3.entrySet()) {
                                    String key = entry.getKey();
                                    C1522450pc0 value = entry.getValue();
                                    C0UQV c0uqv = new C0UQV();
                                    value.getClass();
                                    c0uqv.LIZ = value.LIZ();
                                    linkedHashMap.put(key, c0uqv);
                                }
                            }
                        }
                        C969910bEo c969910bEoLIZJ = c1523160pd9.LIZJ();
                        if (c969910bEoLIZJ != null) {
                            C1523200pdD c1523200pdD = new C1523200pdD();
                            c1523200pdD.LIZ = c969910bEoLIZJ.LIZ();
                            c1523170pdA.LIZ = c1523200pdD;
                        }
                        C2078207yL c2078207yLLIZLLL = c1523160pd9.LIZLLL();
                        if (c2078207yLLIZLLL != null) {
                            C1523180pdB c1523180pdB = new C1523180pdB();
                            c1523180pdB.LIZ = c2078207yLLIZLLL.LIZ();
                            c1523180pdB.LIZIZ = c2078207yLLIZLLL.LIZIZ();
                            c1523170pdA.LIZIZ = c1523180pdB;
                        }
                        C1522530pc8.LIZ.getClass();
                        Lazy<ArgusConfigManager> lazy4 = ArgusConfigManager.LJIIJJI;
                        ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
                        argusConfigManagerLIZ.getClass();
                        argusConfigManagerLIZ.LJII = c1523170pdA;
                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("updateJSBAuthConfig, enableJSBAuthV3: ");
                        C1523140pd7 c1523140pd7LIZIZ2 = c1523160pd9.LIZIZ();
                        if (c1523140pd7LIZIZ2 != null) {
                            boolValueOf = Boolean.valueOf(c1523140pd7LIZIZ2.LIZJ());
                        } else {
                            boolValueOf = null;
                        }
                        sb5.append(boolValueOf);
                        String strRelease = StringBuilderCache.release(sb5);
                        hybridLogger2.getClass();
                        HybridLogger.LIZIZ("HybridSecureManager", strRelease, null, null);
                        C1523140pd7 c1523140pd7LIZIZ3 = c1523160pd9.LIZIZ();
                        if (c1523140pd7LIZIZ3 != null) {
                            if (c1523140pd7LIZIZ3.LIZJ()) {
                                c1522350pbq = new C1522350pbq(false, false, 7);
                                c1522350pbq.LIZ = true;
                                Map<String, String[]> mapLJI = c1523140pd7LIZIZ3.LJI();
                                if (mapLJI == null) {
                                    mapLJI = MapsKt__MapsKt.emptyMap();
                                }
                                Intrinsics.checkNotNullParameter(mapLJI, "<set-?>");
                                c1522350pbq.LIZIZ = mapLJI;
                                c1522350pbq.LIZJ = c1523140pd7LIZIZ3.LIZIZ();
                            } else {
                                c1522350pbq = new C1522350pbq(false, false, 6);
                            }
                            C1522350pbq c1522350pbq2 = C1522520pc7.LIZ;
                            C1522520pc7.LIZIZ = c1522350pbq;
                        }
                        C969910bEo c969910bEoLIZJ2 = c1523160pd9.LIZJ();
                        C1522350pbq c1522350pbq3 = C1522520pc7.LIZ;
                        new C01LL(0);
                        if (c969910bEoLIZJ2 != null) {
                            c969910bEoLIZJ2.LIZIZ();
                        }
                        if (c969910bEoLIZJ2 == null || (listEmptyList = c969910bEoLIZJ2.LIZ()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
                        C1523140pd7 c1523140pd7LIZIZ4 = c1523160pd9.LIZIZ();
                        if (c1523140pd7LIZIZ4 != null && (mapLIZ2 = c1523140pd7LIZIZ4.LIZ()) != null) {
                            for (Map.Entry<String, C1522450pc0> entry2 : mapLIZ2.entrySet()) {
                                String key2 = entry2.getKey();
                                C1522450pc0 value2 = entry2.getValue();
                                Map<String, C1522320pbn> map = C1522520pc7.LIZJ;
                                C1522320pbn c1522320pbn = new C1522320pbn(null);
                                c1522320pbn.LIZ = value2.LIZJ();
                                String[] strArrLJ = value2.LJ();
                                if (strArrLJ == null) {
                                    strArrLJ = new String[0];
                                }
                                c1522320pbn.LIZIZ = strArrLJ;
                                c1522320pbn.LIZJ = value2.LIZIZ();
                                String[] strArrLIZLLL = value2.LIZLLL();
                                if (strArrLIZLLL == null) {
                                    strArrLIZLLL = new String[0];
                                }
                                c1522320pbn.LIZLLL = strArrLIZLLL;
                                Map<String, Integer> mapLIZ4 = value2.LIZ();
                                if (mapLIZ4 == null) {
                                    mapLIZ4 = MapsKt__MapsKt.emptyMap();
                                }
                                Intrinsics.checkNotNullParameter(mapLIZ4, "<set-?>");
                                c1522320pbn.LJ = mapLIZ4;
                                map.put(key2, c1522320pbn);
                            }
                        }
                        C1523140pd7 c1523140pd7LIZIZ5 = c1523160pd9.LIZIZ();
                        if (c1523140pd7LIZIZ5 != null) {
                            c1508300pFBLJFF = c1523140pd7LIZIZ5.LJFF();
                        } else {
                            c1508300pFBLJFF = null;
                        }
                        C1522350pbq c1522350pbq4 = C1522520pc7.LIZ;
                        if (c1508300pFBLJFF != null) {
                            mapLIZ = c1508300pFBLJFF.LIZ();
                        } else {
                            mapLIZ = null;
                        }
                        C1522520pc7.LIZLLL = mapLIZ;
                        if (c1508300pFBLJFF != null) {
                            mapLIZIZ = c1508300pFBLJFF.LIZIZ();
                        }
                        C1522520pc7.LJ = mapLIZIZ;
                        C1523210pdE c1523210pdELIZ = c1523160pd9.LIZ();
                        if (c1523210pdELIZ != null) {
                            GeckoLoaderSecureManager value3 = GeckoLoaderSecureManager.LIZIZ.getValue();
                            value3.getClass();
                            HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("update GeckoLoaderSecure config, mode: ");
                            sb6.append(c1523210pdELIZ.LIZ());
                            hybridLogger3.i("GeckoLoaderSecureManager", StringBuilderCache.release(sb6), null, null);
                            value3.LIZ = c1523210pdELIZ.LIZ();
                        }
                    }
                }
            };
            standardServiceManager2.put(bulletSettingsService, IBulletSettingsService.class);
        }
        HybridSecureConfig secureConfig$anniex_release = initializeConfig.getSecureConfig$anniex_release();
        if (secureConfig$anniex_release != null) {
            Lazy<HybridSecureManager> lazy2 = HybridSecureManager.LIZJ;
            final HybridSecureManager hybridSecureManagerLIZ = C1517240pTb.LIZ();
            hybridSecureManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(bid, "bid");
            BulletEnv.Companion companion5 = BulletEnv.Companion;
            String str4 = companion5.getInstance().LIZLLL;
            if (str4 != null) {
                C1522350pbq c1522350pbq = C1522520pc7.LIZ;
                if (C1522520pc7.LJFF.containsKey(str4)) {
                    C1522520pc7.LIZ = new C1522350pbq(true, true, 2);
                }
            }
            if (Intrinsics.areEqual("default_bid", bid)) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                Long lValueOf = null;
                hybridLogger.i("HybridSecureManager", "setSecureConfig: set global config", null, null);
                if (hybridSecureManagerLIZ.LIZ == null) {
                    hybridSecureManagerLIZ.LIZ = secureConfig$anniex_release;
                    if (secureConfig$anniex_release.LJ) {
                        IHostContextDepend hostContextDepend = XBaseRuntime.INSTANCE.getHostContextDepend();
                        if (hostContextDepend != null) {
                            updateVersion = hostContextDepend.getUpdateVersion();
                        } else {
                            updateVersion = null;
                        }
                        C1524760pfj c1524760pfj = secureConfig$anniex_release.LJFF;
                        if (c1524760pfj == null) {
                            c1524760pfj = new C1524760pfj(null, false, 7);
                        }
                        String str5 = companion5.getInstance().LIZLLL;
                        String str6 = companion5.getInstance().LJFF;
                        if (updateVersion != null) {
                            lValueOf = Long.valueOf(Long.parseLong(updateVersion));
                        }
                        C1524750pfi c1524750pfi = new C1524750pfi(c1524760pfj, secureConfig$anniex_release.LJI, new C967470bAs(lValueOf, str5, str6, companion5.getInstance().LJI, companion5.getInstance().LJ, companion5.getInstance().LIZ), companion5.getInstance().getApplication(), new InterfaceC522600KUt() { // from class: X.0KUs
                            @Override // X.InterfaceC522600KUt
                            public final void LIZ(final JSONObject reportInfo, final byte[] byteArray) {
                                Intrinsics.checkNotNullParameter(byteArray, "byteArray");
                                Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
                                XBaseRuntime.INSTANCE.getClass();
                                XBaseRuntime.LIZIZ().getNormalThreadExecutor().execute(new Runnable() { // from class: X.0KUr
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        Application application2 = BulletEnv.Companion.getInstance().getApplication();
                                        if (application2 != null) {
                                            JSONObject jSONObject = reportInfo;
                                            byte[] bArr = byteArray;
                                            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(application2);
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("temp_sign_failed_lynx_file_");
                                            sb5.append(System.currentTimeMillis());
                                            final File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, StringBuilderCache.release(sb5));
                                            if (!file.createNewFile()) {
                                                return;
                                            }
                                            try {
                                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                Throwable th = null;
                                                try {
                                                    fileOutputStream.write(bArr);
                                                    CloseableKt.closeFinally(fileOutputStream, null);
                                                    InterfaceC395501Yw interfaceC395501Yw = new InterfaceC395501Yw() { // from class: X.0KRm
                                                        @Override // X.InterfaceC395501Yw
                                                        public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                                                            Intrinsics.checkNotNullParameter(body, "body");
                                                            Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                                        }

                                                        @Override // X.InterfaceC395501Yw
                                                        public final void LIZJ(Integer num, LinkedHashMap<String, String> linkedHashMap, Throwable throwable, int i) {
                                                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                                        }

                                                        @Override // X.InterfaceC395501Yw
                                                        public final Unit LIZIZ(JSONObject jSONObject2, LinkedHashMap<String, String> linkedHashMap, String str7, Throwable th2, Integer num, int i) {
                                                            C521700KRh.LIZ(jSONObject2, linkedHashMap, str7, th2);
                                                            return null;
                                                        }
                                                    };
                                                    C0KYS c0kys = C0KYS.LIZ;
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    LinkedHashMap linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", file));
                                                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("reportInfo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                                                    XBaseRuntime.INSTANCE.getClass();
                                                    IHostNetworkDepend xDefaultHostNetworkDependImpl = XBaseRuntime.LJIIIZ;
                                                    if (xDefaultHostNetworkDependImpl == null) {
                                                        xDefaultHostNetworkDependImpl = new XDefaultHostNetworkDependImpl();
                                                    }
                                                    C0KYS.LJIILJJIL(c0kys, "https://security.zijieapi.com/api/hybrid/upload", linkedHashMap, linkedHashMapLinkedMapOf, mapMapOf, interfaceC395501Yw, xDefaultHostNetworkDependImpl, true, 128);
                                                } catch (Throwable th2) {
                                                    try {
                                                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.sec10.HybridSecureManager$initArgusSecurityModule$initConfig$1$upload$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        th = th2;
                                                        CloseableKt.closeFinally(fileOutputStream, th);
                                                        throw th;
                                                    }
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.ie.bul.sec10.HybridSecureManager$initArgusSecurityModule$initConfig$1$upload$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    }
                                });
                            }
                        }, new InterfaceC1524720pff() { // from class: X.0pfx
                            @Override // X.InterfaceC1524720pff
                            public final void LIZ(C1524890pfw c1524890pfw) {
                                if (c1524890pfw == null) {
                                    return;
                                }
                                ResourceFrom resourceFrom = null;
                                ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
                                hybridSecureManagerLIZ.getClass();
                                Uri uri = c1524890pfw.LJIIJJI;
                                ArgusResourceFrom argusResourceFrom = c1524890pfw.LJII;
                                if (argusResourceFrom != null) {
                                    int i = C1524920pfz.LIZ[argusResourceFrom.ordinal()];
                                    if (i != 1) {
                                        if (i == 2) {
                                            resourceFrom = ResourceFrom.GECKO;
                                        }
                                    } else {
                                        resourceFrom = ResourceFrom.CDN;
                                    }
                                }
                                ResourceInfo resourceInfo = new ResourceInfo(uri, null, null, resourceFrom, false, 0L, true, null, null, "", 0L, null);
                                resourceInfo.setCacheKey(c1524890pfw.LJIIIIZZ);
                                resourceInfo.setFilePath(c1524890pfw.LJIIIZ);
                                resourceInfo.setAccessKey(c1524890pfw.LJIIJ);
                                String str7 = c1524890pfw.LIZJ;
                                if (str7 != null) {
                                    resourceInfo.setChannel(str7);
                                }
                                resourceLoaderServiceWith.deleteResource(resourceInfo);
                            }
                        });
                        C1522530pc8.LIZ.getClass();
                        try {
                            if (Build.VERSION.SDK_INT >= 28) {
                                String processName = Application.getProcessName();
                                Intrinsics.checkNotNullExpressionValue(processName, "processName");
                                if (StringsKt__StringsKt.contains$default((CharSequence) processName, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("force close argus in process=");
                                    sb5.append(processName);
                                    hybridLogger.i("ArgusSecureManager", StringBuilderCache.release(sb5), null, null);
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.ar.api.ArgusSecureManager", "shouldInit", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        if (C1522530pc8.LIZIZ == null) {
                            synchronized (C1522530pc8.class) {
                                C1522530pc8.LIZ.getClass();
                                if (C1522530pc8.LIZIZ == null) {
                                    ArgusInitializer argusInitializer = new ArgusInitializer(c1524750pfi);
                                    C1522530pc8.LIZIZ = argusInitializer;
                                    argusInitializer.LIZ();
                                }
                            }
                        }
                    }
                }
            } else {
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("setSecureConfig: set config for ");
                sb6.append(bid);
                hybridLogger2.i("HybridSecureManager", StringBuilderCache.release(sb6), null, null);
                if (((LinkedHashMap) hybridSecureManagerLIZ.LIZIZ).get(bid) == null) {
                    hybridSecureManagerLIZ.LIZIZ.put(bid, secureConfig$anniex_release);
                }
            }
        }
        HybridLogger.INSTANCE.i("XInit", "init internal success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bid", initializeConfig.getBid())), null);
    }

    public final boolean init(String bid, Function0<Unit> initializeMethod) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(initializeMethod, "initializeMethod");
        return ServiceCenter.Companion.instance().bindInitializeMethod(bid, initializeMethod);
    }

    public final boolean close(String containerId, String bid) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletSdk close containerId:");
        sb.append(containerId);
        sb.append(",bid:");
        sb.append(bid);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XRouter");
        RouterService routerService = (RouterService) StandardServiceManager.INSTANCE.get(bid, RouterService.class);
        if (routerService != null) {
            return routerService.close(containerId, "");
        }
        return false;
    }

    public final boolean close(String containerId, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("containerID", containerId), TuplesKt.to("bid", bid));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", sessionId);
        hybridLogger.i("XRouter", "close call", mapMapOf, loggerContext);
        RouterService routerService = (RouterService) StandardServiceManager.INSTANCE.get(bid, RouterService.class);
        if (routerService == null) {
            return false;
        }
        return routerService.close(containerId, sessionId);
    }

    public final boolean open(Context context, Uri uri, RouterOpenConfig routerOpenConfig, String bid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uri, "mix_container_type"), "anniex")) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match  AnnieXDefault schema is: ");
            sb.append(uri);
            hybridLogger.i("BulletMixSwitch", StringBuilderCache.release(sb), null, null);
            return AnnieX.LJIIIIZZ(AnnieX.INSTANCE, context, uri);
        }
        ensureDefaultBidReady(context);
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("match  AnnieXBullet schema is: ");
        sb2.append(uri);
        hybridLogger2.i("BulletMixSwitch", StringBuilderCache.release(sb2), null, null);
        RouterService routerService = (RouterService) StandardServiceManager.INSTANCE.get(bid, RouterService.class);
        if (routerService != null) {
            if (routerOpenConfig == null) {
                routerOpenConfig = new RouterOpenConfig();
            }
            return routerService.open(context, uri, routerOpenConfig);
        }
        return false;
    }
}
