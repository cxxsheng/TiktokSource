package com.bytedance.minigame.merge.app.miniapp.core.launch;

import X.C472780IZd;
import X.C482310Ip0;
import X.C482810Ipo;
import X.C483150IqM;
import X.C483210IqS;
import X.C483330Iqe;
import X.C486190IvG;
import X.C486760IwB;
import X.RunnableC473400Iad;
import android.app.Application;
import android.os.SystemClock;
import android.util.Log;
import com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppLogHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.event.PreloadFinishType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLogoutCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.core.MiniAppIpc;
import com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService;
import com.bytedance.minigame.merge.appbase.api.impl.BdpOpenApiUrlServiceImpl;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.i18n.DynamicAppAssetsCompat;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.debug.devtool.BdpDevToolDebugServer;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.settings.unisus.UnisusSettingsProviderImpl;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppbrandSupport;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameBaseIniter {
    public static final MiniGameBaseIniter INSTANCE = new MiniGameBaseIniter();
    public static final Object baseInitLock = new Object();
    public static String baseInitPreloadId = "";
    public static PreloadEntryType baseInitType;
    public static volatile Long initFinishTimestamp;
    public static volatile Long initStartTimestamp;
    public static volatile boolean initialized;
    public static Long sChildBaseInitRealtime;
    public static Long sHostBaseInitRealtime;

    @JvmStatic
    public static /* synthetic */ void getBaseInitPreloadId$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getBaseInitType$annotations() {
    }

    public static final String getBaseInitPreloadId() {
        return baseInitPreloadId;
    }

    public static final PreloadEntryType getBaseInitType() {
        return baseInitType;
    }

    @JvmStatic
    public static final Long getChildBaseInitRealtime() {
        return sChildBaseInitRealtime;
    }

    @JvmStatic
    public static final Long getHostBaseInitRealtime() {
        return sHostBaseInitRealtime;
    }

    @JvmStatic
    public static final boolean isBaseInited() {
        return initialized;
    }

    public final Long getInitFinishTimestamp() {
        return initFinishTimestamp;
    }

    public final Long getInitStartTimestamp() {
        return initStartTimestamp;
    }

    private final long getInitDuration() {
        if (initFinishTimestamp != null && initStartTimestamp != null) {
            Long l = initFinishTimestamp;
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            Long l2 = initStartTimestamp;
            Intrinsics.checkNotNull(l2);
            return jLongValue - l2.longValue();
        }
        return -1L;
    }

    private final boolean initMiniAppProcess() {
        initCommon();
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).bindHostIpcService();
        C486760IwB.LIZ(application);
        return true;
    }

    private final boolean initMainProcess() {
        initCommon();
        System.currentTimeMillis();
        final Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        UnisusSettingsProviderImpl.Companion.injectDependInit(new ALambdaS842S0100000_11(application, 313));
        application.registerActivityLifecycleCallbacks(new C486190IvG());
        MiniAppPkgCleaner.clearCacheWhenSdkInit$default(application, null, 2, null);
        ((BdpStarkMergeService) BdpManager.getInst().getService(BdpStarkMergeService.class)).triggerScGameManage("sdk_launch", "");
        MiniGameLaunchInfoPool.LIZ(new C483210IqS());
        if (DebugUtil.debug()) {
            BdpDevToolDebugServer bdpDevToolDebugServer = BdpDevToolDebugServer.INSTANCE;
            bdpDevToolDebugServer.addTechType("minigame", new C483150IqM());
            bdpDevToolDebugServer.startServer();
        }
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).registerLogoutListener(new BdpLogoutCallback() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameBaseIniter.initMainProcess.2
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLogoutCallback
            public final void logout() {
                BdpLogger.i("MiniGameBaseIniter", "Logout, finish and clean all miniapps");
                MiniGameBaseIniter.INSTANCE.finishAllMiniApp(application, "logout");
            }
        });
        clearDeprecatedMglDir(application);
        return true;
    }

    private final void initScProcess() {
        BdpLogger.d("MiniGameBaseIniter", "initScProcess");
        Application application = HostAppInfoUtil.getHostApplication();
        MiniAppLogHelper.INSTANCE.initLogger();
        ((BdpGlobalInitializerService) BdpManager.getInst().getService(BdpGlobalInitializerService.class)).init();
        if (application != null) {
            DynamicAppAssetsCompat.ensureDynamicFeatureAssets(application, application.getAssets());
        }
        MiniAppIpc miniAppIpc = MiniAppIpc.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        miniAppIpc.init(false, application);
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).initMiniApp(new BdpMiniAppService.InitCompleteListener() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameBaseIniter.initScProcess.1
            @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.InitCompleteListener
            public final void onComplete() {
            }
        });
        LocaleManager.getInst().notifyLangChange(application, ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).getInitLocale());
        C486760IwB.LIZ(application);
        AppbrandSupport.inst().setIsInit();
    }

    private final void initCommon() {
        DebugUtil.debug();
        ProcessManager.setMiniGameLaunchPool(new C483330Iqe());
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_init_async_ab");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("ignore_hotfix", false)) {
            BdpManager.getInst().checkHotfix();
        }
        ((BdpGlobalInitializerService) BdpManager.getInst().getService(BdpGlobalInitializerService.class)).init();
        MiniAppLogHelper.INSTANCE.initLogger();
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).initMiniApp(new BdpMiniAppService.InitCompleteListener() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameBaseIniter.initCommon.1
            @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.InitCompleteListener
            public final void onComplete() {
            }
        });
        Application application = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        UnisusIniter.init(application);
        ALambdaS842S0100000_11 aLambdaS842S0100000_11 = new ALambdaS842S0100000_11(application, 309);
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        MiniAppBaseBundleManager.LIZ = aLambdaS842S0100000_11;
        ALambdaS842S0100000_11 aLambdaS842S0100000_112 = new ALambdaS842S0100000_11(application, 310);
        MiniAppCloudSync miniAppCloudSync = MiniAppCloudSync.INSTANCE;
        MiniAppCloudSync.LJ = aLambdaS842S0100000_112;
        if (C482810Ipo.LIZ()) {
            BdpPool.execute(new ALambdaS842S0100000_11(application, 311));
        } else {
            BdpPool.execute(new ALambdaS842S0100000_11(application, 312));
            BdpPreloadTimelineUtil.adDependInitStart(baseInitPreloadId);
            ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).initAdDepend();
            BdpPreloadTimelineUtil.adDependInitSuc(baseInitPreloadId);
            BdpManager.getInst().registerService(BdpOpenApiUrlService.class, new BdpOpenApiUrlServiceImpl());
        }
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).setStrategyConfig(null, false, AFLambdaS307S0000000_11.get$arr$(267));
        BdpOkClient.lazyConfig(AFLambdaS307S0000000_11.get$arr$(268));
        BdpAppEventReportRules.setEventLogReportConfigCallable(AFLambdaS307S0000000_11.get$arr$(269));
        AppbrandSupport.inst().setIsInit();
    }

    private final void clearDeprecatedMglDir(Application application) {
        BdpPool.postIOQuickly(new ALambdaS842S0100000_11(application, 308));
    }

    private final boolean isScProcess(String str) {
        if (!StringsKt__StringsJVMKt.endsWith$default(str, ":minigame200", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, ":minigame201", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, ":minigame202", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, ":minigame203", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final void finishAllMiniApp(Application application, String str) {
        BdpPool.execute(new ALambdaS109S1000000_11(str, 6));
    }

    public final JSONObject baseInit(PreloadEntryType entryType, String preloadId, long j, int i) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (initialized) {
            return null;
        }
        try {
            synchronized (baseInitLock) {
                if (initialized) {
                    return null;
                }
                baseInitPreloadId = preloadId;
                baseInitType = entryType;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init: ");
                sb.append(entryType.name);
                sb.append(" preloadId:");
                sb.append(preloadId);
                BdpLogger.i("MiniGameBaseIniter", StringBuilderCache.release(sb));
                BdpPreloadTimelineUtil.sdkInitStart(preloadId);
                initStartTimestamp = Long.valueOf(System.currentTimeMillis());
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                boolean zIsMainProcess = ProcessUtils.isMainProcess();
                String processName = ProcessUtils.getCurProcessName(HostAppInfoUtil.getHostApplication());
                long jCurrentTimeMillis = -1;
                if (zIsMainProcess) {
                    sHostBaseInitRealtime = Long.valueOf(jElapsedRealtime);
                    MiniGameBaseIniter miniGameBaseIniter = INSTANCE;
                    miniGameBaseIniter.initMainProcess();
                    initialized = true;
                    BdpLogger.i("MiniGameBaseIniter", "inited main...", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), entryType.name);
                    BdpPreloadTimelineUtil.sdkInitSuc(preloadId, -1L, "");
                    initFinishTimestamp = Long.valueOf(System.currentTimeMillis());
                    String str = entryType.name;
                    long initDuration = miniGameBaseIniter.getInitDuration();
                    int i2 = C482310Ip0.LIZIZ;
                    BdpPool.runOnAsyncIfMain(new RunnableC473400Iad(str, initDuration));
                    return null;
                }
                MiniGameBaseIniter miniGameBaseIniter2 = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(processName, "processName");
                if (miniGameBaseIniter2.isScProcess(processName)) {
                    sHostBaseInitRealtime = Long.valueOf(jElapsedRealtime);
                    miniGameBaseIniter2.initScProcess();
                    initialized = true;
                    BdpLogger.i("MiniGameBaseIniter", "inited main...", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), entryType.name);
                    BdpPreloadTimelineUtil.sdkInitSuc(preloadId, -1L, "");
                    initFinishTimestamp = Long.valueOf(System.currentTimeMillis());
                    String str2 = entryType.name;
                    long initDuration2 = miniGameBaseIniter2.getInitDuration();
                    int i3 = C482310Ip0.LIZIZ;
                    BdpPool.runOnAsyncIfMain(new RunnableC473400Iad(str2, initDuration2));
                    return null;
                }
                if (ProcessUtils.isMiniGameProcess()) {
                    sChildBaseInitRealtime = Long.valueOf(jElapsedRealtime);
                    if (j > 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - j;
                    }
                    miniGameBaseIniter2.initMiniAppProcess();
                    initialized = true;
                    BdpLogger.i("MiniGameBaseIniter", "inited miniappX...", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), entryType.name);
                    BdpPreloadTimelineUtil.sdkInitSuc(preloadId, jCurrentTimeMillis, "");
                    initFinishTimestamp = Long.valueOf(System.currentTimeMillis());
                    String str3 = entryType.name;
                    long initDuration3 = miniGameBaseIniter2.getInitDuration();
                    int i4 = C482310Ip0.LIZIZ;
                    BdpPool.runOnAsyncIfMain(new RunnableC473400Iad(str3, initDuration3));
                    return null;
                }
                Application application = BdpBaseApp.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init error: current process is ");
                sb2.append(ProcessUtil.getCurProcessName(application));
                sb2.append(", not miniapp process or host process");
                BdpLogger.w("MiniGameBaseIniter", StringBuilderCache.release(sb2));
                BdpPreloadTimelineUtil.preloadFinish(preloadId, PreloadFinishType.SdkInitFailed.INSTANCE, "process mismatch");
                return new JSONObject().put("error_reason", "process mismatch");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.co.lau.min153", "basin", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameBaseIniter", "init error:", th);
            PreloadFinishType.SdkInitFailed sdkInitFailed = PreloadFinishType.SdkInitFailed.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initialization exception:");
            sb3.append(Log.getStackTraceString(th));
            BdpPreloadTimelineUtil.preloadFinish(preloadId, sdkInitFailed, StringBuilderCache.release(sb3));
            return new JSONObject().put("error_reason", "initialization exception").put("stack_trace", Log.getStackTraceString(th));
        }
    }
}
