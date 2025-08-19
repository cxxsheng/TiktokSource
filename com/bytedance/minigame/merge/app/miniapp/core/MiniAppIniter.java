package com.bytedance.minigame.merge.app.miniapp.core;

import X.C0IYQ;
import X.C0IZ9;
import X.C0JTV;
import X.C21572419Nv;
import X.C472780IZd;
import X.C473130IaC;
import X.C473260IaP;
import X.C482310Ip0;
import X.C483150IqM;
import X.C483210IqS;
import X.C483230IqU;
import X.C483330Iqe;
import X.C485420Iu1;
import X.C486190IvG;
import X.C486760IwB;
import X.C830730Wbc;
import X.RunnableC473400Iad;
import X.RunnableC483260IqX;
import X.RunnableC486290IvQ;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.byted.mgl.merge.service.api.optimize.cpu.IMglOptimizeCpuService;
import com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppLogHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.launchcache.SilenceUpdateManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.event.PreloadFinishType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLogoutCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameOutProcessPreload;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.MicroGameCacheHelper;
import com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService;
import com.bytedance.minigame.merge.appbase.api.impl.BdpOpenApiUrlServiceImpl;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.i18n.DynamicAppAssetsCompat;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.jsbridge.GameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.debug.devtool.BdpDevToolDebugServer;
import com.tt.miniapp.manager.InnerDomainPreConnect;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.MiniGameSettings;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandSupport;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS109S1000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class MiniAppIniter {
    public static final MiniAppIniter INSTANCE = new MiniAppIniter();
    public static volatile String initFrom = "unknown";
    public static volatile boolean inited;
    public static Long sFirstInitTimestamp;
    public static Long sdkInitEndTimeStamp;
    public static Long sdkInitStartTimeStamp;

    public final Long getFistInitTimestamp() {
        return sFirstInitTimestamp;
    }

    public final String getInitFrom() {
        return initFrom;
    }

    public final boolean isInited() {
        return inited;
    }

    public final long getInitEndTime() {
        Long l = sdkInitEndTimeStamp;
        if (l != null) {
            return l.longValue();
        }
        return System.currentTimeMillis();
    }

    public final long getInitStartTime() {
        Long l = sdkInitStartTimeStamp;
        if (l != null) {
            return l.longValue();
        }
        return System.currentTimeMillis();
    }

    private final void clearDeprecatedMglDir(Application application) {
        BdpPool.postIOQuickly(new ALambdaS842S0100000_11(application, 304));
    }

    private final boolean isMiniAppProcess(String str) {
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ":miniapp", false, 2, (Object) null);
    }

    private final boolean isMiniProcess(String str) {
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ":minigame", false, 2, (Object) null);
    }

    private final void configNetwork(Application application) {
        BdpNetworkManager.Companion.with(application).config(MiniAppSettingsHelper.getSettings("bdp_inner_request_config", "minigame"));
    }

    private final void registerBaseBundleUpdateListener(boolean z) {
        if (z) {
            return;
        }
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        C0IYQ c0iyq = new C0IYQ() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter.registerBaseBundleUpdateListener.1
            @Override // X.C0IYQ
            public void onBaseBundleUpdated(BaseBundleModel baseBundle) {
                Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
                if (!AppContextManager.getAllAppContext().isEmpty()) {
                    return;
                }
                MiniAppBaseBundleManager.INSTANCE.getClass();
                boolean zLJI = MiniAppBaseBundleManager.LJI(baseBundle);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gameRuntimeCache onBaseBundleUpdated ");
                sb.append(zLJI);
                sb.append(' ');
                sb.append(C473130IaC.LIZ(baseBundle));
                BdpLogger.i("MergeMiniGameIniter", StringBuilderCache.release(sb));
                if (!zLJI) {
                    Lazy lazy = MiniAppBaseBundleManager.LJII;
                    if (lazy.getValue() != MiniAppBaseBundleManager.OptType.MULTI_VERSION && lazy.getValue() != MiniAppBaseBundleManager.OptType.FIX_VERSION_AFTER_START) {
                        return;
                    }
                } else {
                    MiniAppBaseBundleManager.LIZIZ(baseBundle);
                }
                NormalGameRuntimeCache normalGameRuntimeCache = GameRuntimeCache.LIZ;
                NormalGameRuntimeCache normalGameRuntimeCache2 = GameRuntimeCache.LIZ;
                normalGameRuntimeCache2.getClass();
                if (!NormalGameRuntimeCache.LJ.get()) {
                    if (NormalGameRuntimeCache.LIZJ != null) {
                        normalGameRuntimeCache2.LJFF(baseBundle, false);
                    }
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap<String, TMGRuntime> linkedHashMap = NormalGameRuntimeCache.LJIIIIZZ;
                    synchronized (linkedHashMap) {
                        Iterator<Map.Entry<String, TMGRuntime>> it = linkedHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            TMGRuntime value = it.next().getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "entry.next().value");
                            TMGRuntime tMGRuntime = value;
                            if (!NormalGameRuntimeCache.LIZ.LIZ(tMGRuntime, baseBundle)) {
                                it.remove();
                                MiniAppFileDao miniAppFileDao = tMGRuntime.LJIL;
                                if (miniAppFileDao != null) {
                                    arrayList.add(miniAppFileDao);
                                }
                                tMGRuntime.release();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("fileDao:");
                                sb2.append(arrayList);
                                BdpLogger.i("NormalGameRuntimeCache", "mgl--- refreshJscByBaseBundle release pdfJsc bundleVersion:", C473130IaC.LIZ(baseBundle), StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
                GameRuntimeCache.LIZIZ.LJIIIIZZ(baseBundle);
            }
        };
        miniAppBaseBundleManager.getClass();
        MiniAppBaseBundleManager.LJIIIZ.add(c0iyq);
    }

    private final void initMiniProcess(Application application) throws Exception {
        BdpPool.preStartPoolThreads();
        BdpLogger.i("MergeMiniGameIniter", "initMiniProcess MiniGame");
        BdpBaseApp.getApplication();
        if (C485420Iu1.LIZ(false, GameSettings.BdpCPUConfig.BIND_BIG_CORE)) {
            BdpLogger.i("MergeMiniGameIniter", "initCpuSetter inMiniProcess");
            IMglOptimizeCpuService iMglOptimizeCpuService = (IMglOptimizeCpuService) BdpManager.getInst().getService(IMglOptimizeCpuService.class);
            if (iMglOptimizeCpuService == null) {
                BdpLogger.i("MergeMiniGameIniter", "initCpuSetter inMiniProcess IMglOptimizeCpuService not found");
            } else {
                iMglOptimizeCpuService.initCpuSetter(application, BdpManager.getInst().isDebugMode(), ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).getIoExecutorService());
            }
        }
        initCommon(application, false);
        configNetwork(application);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(application, 306));
        C486760IwB.LIZ(application);
        AppContextManager.preloadContext(MiniGameContextCreator.Companion.getInstance(), "", "", null);
        MiniGameSettings.INSTANCE.updateSettings(true, "init_minigame_process", false, BdpSdkSettingsOptV1AB.LIZ("upt_game_from_game_init_on_game"));
        MiniAppSettingsHelper.updateSettings("game_init_minigame_process", false, false, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_game_init_on_game"));
    }

    public final synchronized boolean init(MiniAppInitParam initParam) {
        String processName;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(initParam, "initParam");
        if (inited) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        sdkInitStartTimeStamp = Long.valueOf(System.currentTimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: ");
        sb.append(initParam.entryType.name);
        BdpLogger.i("MergeMiniGameIniter", StringBuilderCache.release(sb), new RuntimeException());
        Application application = HostAppInfoUtil.getHostApplication();
        try {
            processName = ProcessUtil.getCurProcessName(application);
            jCurrentTimeMillis = -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.co.min159", "in", "java/lang/Throwable", ProfileManager.VERSION);
            String str = initParam.preloadId;
            Intrinsics.checkNotNullExpressionValue(str, "initParam.preloadId");
            PreloadFinishType.SdkInitFailed sdkInitFailed = PreloadFinishType.SdkInitFailed.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initialization exception:");
            sb2.append(Log.getStackTraceString(th));
            BdpPreloadTimelineUtil.preloadFinish(str, sdkInitFailed, StringBuilderCache.release(sb2));
            BdpLogger.e("MergeMiniGameIniter", "init error:", th);
        }
        if (ProcessUtil.isMainProcess(application)) {
            Intrinsics.checkNotNullExpressionValue(application, "application");
            initMainProcess(application, initParam);
            inited = true;
            initFrom = initParam.entryType.name;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            BdpLogger.i("MergeMiniGameIniter", "inited main...", Long.valueOf(jElapsedRealtime2), initFrom);
            String str2 = initParam.preloadId;
            Intrinsics.checkNotNullExpressionValue(str2, "initParam.preloadId");
            BdpPreloadTimelineUtil.sdkInitSuc(str2, -1L, "");
            String str3 = initFrom;
            int i = C482310Ip0.LIZIZ;
            BdpPool.runOnAsyncIfMain(new RunnableC473400Iad(str3, jElapsedRealtime2));
            sdkInitEndTimeStamp = Long.valueOf(System.currentTimeMillis());
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(processName, "processName");
        if (!isMiniProcess(processName) && !isMiniAppProcess(processName)) {
            Application application2 = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application2, "getApplication()");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("init error: current process is ");
            sb3.append(ProcessUtil.getCurProcessName(application2));
            sb3.append(", not miniapp process or host process");
            BdpLogger.w("MergeMiniGameIniter", StringBuilderCache.release(sb3));
            String str4 = initParam.preloadId;
            Intrinsics.checkNotNullExpressionValue(str4, "initParam.preloadId");
            BdpPreloadTimelineUtil.preloadFinish(str4, PreloadFinishType.SdkInitFailed.INSTANCE, "process mismatch");
            return false;
        }
        if (initParam.startTs > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - initParam.startTs;
        }
        MiniGameLaunchInfoPool.LJIJ(initParam.processId, initParam.index, initParam.startTs);
        Intrinsics.checkNotNullExpressionValue(application, "application");
        initMiniProcess(application);
        inited = true;
        initFrom = initParam.entryType.name;
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        BdpLogger.i("MergeMiniGameIniter", "inited mini...", Long.valueOf(jElapsedRealtime3), initFrom);
        String str5 = initParam.preloadId;
        Intrinsics.checkNotNullExpressionValue(str5, "initParam.preloadId");
        BdpPreloadTimelineUtil.sdkInitSuc(str5, jCurrentTimeMillis, "");
        String str6 = initFrom;
        int i2 = C482310Ip0.LIZIZ;
        BdpPool.runOnAsyncIfMain(new RunnableC473400Iad(str6, jElapsedRealtime3));
        sdkInitEndTimeStamp = Long.valueOf(System.currentTimeMillis());
        return true;
    }

    public final void finishAllMiniApp(Application application, String from) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(from, "from");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS109S1000000_11(from, 5));
    }

    private final void initCommon(Application app2, boolean z) throws Exception {
        ProcessManager.setMiniGameLaunchPool(new C483330Iqe());
        BdpManager.getInst().checkHotfix();
        C830730Wbc.LIZ.getClass();
        Intrinsics.checkNotNullParameter(app2, "app");
        app2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0Wbb
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(C830730Wbc.class)) {
                    C830730Wbc.LIZ.getClass();
                    C830730Wbc.LIZIZ.remove(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(C830730Wbc.class)) {
                    C830730Wbc.LIZ.getClass();
                    C830730Wbc.LIZJ.add(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(C830730Wbc.class)) {
                    C830730Wbc.LIZ.getClass();
                    C830730Wbc.LIZJ.remove(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(C830730Wbc.class)) {
                    C830730Wbc c830730Wbc = C830730Wbc.LIZ;
                    c830730Wbc.getClass();
                    LinkedList<Activity> linkedList = C830730Wbc.LIZIZ;
                    linkedList.remove(activity);
                    c830730Wbc.getClass();
                    linkedList.add(activity);
                }
            }
        });
        MiniAppLogHelper.INSTANCE.initLogger();
        BdpManager.getInst().registerService(BdpOpenApiUrlService.class, new BdpOpenApiUrlServiceImpl());
        ((BdpGlobalInitializerService) BdpManager.getInst().getService(BdpGlobalInitializerService.class)).init();
        ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).initAdDepend();
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).initMiniApp(new BdpMiniAppService.InitCompleteListener() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter.initCommon.1
            @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.InitCompleteListener
            public final void onComplete() {
            }
        });
        UnisusIniter.init(app2);
        MiniAppCloudSync.init(app2, z, false);
        MiniAppBaseBundleManager.INSTANCE.init(app2, z);
        registerBaseBundleUpdateListener(z);
        C0JTV.LIZIZ();
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(app2, app2.getAssets());
        MiniAppIpc.INSTANCE.init(z, app2);
        LocaleManager.getInst().notifyLangChange(app2, ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).getInitLocale());
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).setStrategyConfig(C472780IZd.LIZLLL("bdp_client_ai_config"), true);
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).init(app2);
        AppbrandSupport.inst().setIsInit();
    }

    private final void initMainProcess(final Application application, final MiniAppInitParam miniAppInitParam) throws Exception {
        BdpLogger.i("MergeMiniGameIniter", "initMainProcess MiniGame");
        if (sFirstInitTimestamp == null) {
            sFirstInitTimestamp = Long.valueOf(SystemClock.elapsedRealtime());
            BdpPool.execute(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter.initMainProcess.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long hostStartUpElapsedRealtime = HostAppInfoUtil.getHostInfo().getHostStartUpElapsedRealtime();
                    if (-1 != hostStartUpElapsedRealtime) {
                        Long l = MiniAppIniter.sFirstInitTimestamp;
                        Intrinsics.checkNotNull(l);
                        hostStartUpElapsedRealtime = l.longValue() - hostStartUpElapsedRealtime;
                    }
                    MiniAppInitParam miniAppInitParam2 = miniAppInitParam;
                    SchemaInfo schemaInfo = miniAppInitParam2.mSchemaInfo;
                    String str = miniAppInitParam2.entryType.name;
                    int i = C482310Ip0.LIZIZ;
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_hostprocess_init", null, schemaInfo, null);
                    c473260IaPLIZ.LIZ.kv("start_to_init", Long.valueOf(hostStartUpElapsedRealtime));
                    c473260IaPLIZ.LIZ.kv("trigger_from", str);
                    c473260IaPLIZ.LIZ();
                }
            });
        }
        initCommon(application, true);
        InnerDomainPreConnect.INSTANCE.preConnect();
        BdpTask.TaskType taskType = BdpTask.TaskType.IO;
        BdpPool.execute(taskType, new ALambdaS842S0100000_11(application, 305));
        AppBrandLogger.d("InnerEventHandler", "checkAndReportSavedEvents");
        BdpPool.execute(new RunnableC486290IvQ());
        application.registerActivityLifecycleCallbacks(new C486190IvG());
        MiniAppPkgCleaner.clearCacheWhenSdkInit$default(application, null, 2, null);
        File file = new File(C483230IqU.LIZ(application), ".prefetch_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        IOUtils.delete(file);
        ((BdpStarkMergeService) BdpManager.getInst().getService(BdpStarkMergeService.class)).triggerScGameManage("sdk_launch", "");
        SilenceUpdateManager.INSTANCE.updateForSdkLaunch(application);
        MiniGameLaunchInfoPool.LIZ(new C483210IqS());
        BdpPool.execute(taskType, new RunnableC483260IqX(application));
        OfflineZipManager.INSTANCE.init(application, "");
        boolean zIsHostProcessMode = StartUpModeHelper.INSTANCE.isHostProcessMode(miniAppInitParam.mStartUpParam, miniAppInitParam.mSchemaInfo);
        boolean zPreloadEmptyProcessOnInit = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).preloadEmptyProcessOnInit();
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null) {
            iBdpScGameService.preloadUnityNewProcessDelayTime();
        }
        if (!zIsHostProcessMode && zPreloadEmptyProcessOnInit) {
            PreloadEntryType preloadEntryType = miniAppInitParam.entryType;
            Intrinsics.checkNotNullExpressionValue(preloadEntryType, "initParam.entryType");
            MiniGameLaunchInfoPool.LJIILLIIL(application, 0, preloadEntryType);
            BdpLogger.i("MergeMiniGameIniter", "miniapp init with preload process...");
        } else {
            BdpLogger.i("MergeMiniGameIniter", "miniapp init without preload process...", Boolean.valueOf(zIsHostProcessMode), Boolean.valueOf(zPreloadEmptyProcessOnInit));
        }
        MiniGameSettings.INSTANCE.updateSettings(true, "init_maingame_process", false, BdpSdkSettingsOptV1AB.LIZ("upt_game_from_game_init_on_main"));
        MiniAppSettingsHelper.updateSettings("game_init_main_process", true, false, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_game_init_on_main"));
        final C21572419Nv c21572419NvLJFF = C21572419Nv.LJFF();
        c21572419NvLJFF.getClass();
        if (C0JTV.LIZIZ() && !c21572419NvLJFF.v) {
            c21572419NvLJFF.v = true;
            BdpLogger.i("DebugServer", "startServer");
            ThreadMethodProxy.start(c21572419NvLJFF);
            MiniGameLaunchInfoPool.LIZ(new ProcessStatusListener() { // from class: X.0IqO
                @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                public final void onAlive(ProcessMonitor processMonitor) {
                }

                @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                public final void onDied(List<String> list, ProcessMonitor processMonitor) {
                    int pidFromProcessName = ProcessUtil.getPidFromProcessName(processMonitor.context, processMonitor.processName);
                    ((ConcurrentHashMap) c21572419NvLJFF.x).remove(String.valueOf(pidFromProcessName));
                }
            });
        }
        if (DebugUtil.debug()) {
            BdpDevToolDebugServer bdpDevToolDebugServer = BdpDevToolDebugServer.INSTANCE;
            bdpDevToolDebugServer.addTechType("minigame", new C483150IqM());
            bdpDevToolDebugServer.startServer();
        }
        ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).registerLogoutListener(new BdpLogoutCallback() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter.initMainProcess.3
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLogoutCallback
            public final void logout() {
                MiniAppIniter.INSTANCE.finishAllMiniApp(application, "logout");
            }
        });
        clearDeprecatedMglDir(application);
        if (((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).getPluginPreloadDelayOpt() != 0) {
            MicroGameCacheHelper.INSTANCE.reportMicroGameLocalCahce();
        }
        try {
            MiniGameOutProcessPreload.INSTANCE.registerOutPreloadReceiver();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.co.min159", "initMainProcess", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MergeMiniGameIniter", "preload action error", th);
        }
    }
}
