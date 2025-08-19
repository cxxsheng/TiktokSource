package com.tt.miniapp;

import X.C0IYK;
import X.C0IYQ;
import X.C473130IaC;
import X.C483300Iqb;
import android.app.Application;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppLogHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTaskError;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.settings.MiniAppInitAb;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.event.PreloadFinishType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpCrashCallback;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLogoutCallback;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.base.file.localcache.MiniAppCloudClear;
import com.tt.miniapp.debug.MiniAppTechType;
import com.tt.miniapp.debug.devtool.BdpDevToolDebugServer;
import com.tt.miniapp.entity.AppJumpListManager;
import com.tt.miniapp.event.ApiInvokeEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.manager.ActivityStackUtils;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.MiniAppLaunchPoolImpl;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.settings.unisus.UnisusSettingsProviderImpl;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapphost.util.ExceptionUtils;
import java.lang.Thread;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1000000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppBaseInit {
    public static PreloadEntryType baseInitType;
    public static volatile boolean extraInitialized;
    public static volatile Long initFinishTimestamp;
    public static volatile Long initStartTimestamp;
    public static volatile boolean initialized;
    public static volatile long receiveBundleUpdateTime;
    public static Long sChildBaseInitRealtime;
    public static Long sHostBaseInitRealtime;
    public static final MiniAppBaseInit INSTANCE = new MiniAppBaseInit();
    public static final Object baseInitLock = new Object();
    public static final Object initExtraLock = new Object();
    public static volatile String receiveBundleUpdateVersion = "";
    public static String baseInitPreloadId = "";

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

    public final Long getInitFinishTimestamp() {
        return initFinishTimestamp;
    }

    public final Long getInitStartTimestamp() {
        return initStartTimestamp;
    }

    public final long getReceiveBundleUpdateTime() {
        return receiveBundleUpdateTime;
    }

    public final String getReceiveBundleUpdateVersion() {
        return receiveBundleUpdateVersion;
    }

    @JvmStatic
    public static final boolean isBaseInited() {
        if (initialized && extraInitialized) {
            return true;
        }
        return false;
    }

    private final void registerBaseBundleUpdateListener() {
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        C0IYQ c0iyq = new C0IYQ() { // from class: com.tt.miniapp.MiniAppBaseInit.registerBaseBundleUpdateListener.1
            @Override // X.C0IYQ
            public void onBaseBundleUpdated(BaseBundleModel baseBundle) {
                Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
                MiniAppBaseInit miniAppBaseInit = MiniAppBaseInit.INSTANCE;
                miniAppBaseInit.setReceiveBundleUpdateTime(System.currentTimeMillis());
                String updateVersionStr = baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
                Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
                miniAppBaseInit.setReceiveBundleUpdateVersion(updateVersionStr);
                MiniAppBaseBundleManager.INSTANCE.getClass();
                boolean zLJI = MiniAppBaseBundleManager.LJI(baseBundle);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JsRuntimeCache onBaseBundleUpdated ");
                sb.append(zLJI);
                sb.append(' ');
                sb.append(C473130IaC.LIZ(baseBundle));
                BdpLogger.i("MiniAppBaseInit", StringBuilderCache.release(sb));
                if (!zLJI) {
                    Lazy lazy = MiniAppBaseBundleManager.LJII;
                    if (lazy.getValue() != MiniAppBaseBundleManager.OptType.MULTI_VERSION && (lazy.getValue() != MiniAppBaseBundleManager.OptType.FIX_VERSION_AFTER_START || !AppContextManager.getAllAppContext().isEmpty())) {
                        return;
                    }
                }
                synchronized (MiniAppBaseBundleManager.LIZLLL) {
                    MiniAppBaseBundleManager.LIZJ = null;
                }
                if (zLJI) {
                    for (final BdpAppContext bdpAppContext : AppContextManager.getAllAppContext()) {
                        if (((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).isBackground()) {
                            MiniAppBaseBundleManager miniAppBaseBundleManager2 = MiniAppBaseBundleManager.INSTANCE;
                            Application application = BdpBaseApp.getApplication();
                            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
                            BaseBundleModel baseBundle2 = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
                            miniAppBaseBundleManager2.getClass();
                            if (MiniAppBaseBundleManager.LJII(application, baseBundle2, baseBundle)) {
                                BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.MiniAppBaseInit$registerBaseBundleUpdateListener$1$onBaseBundleUpdated$1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        BdpLogger.i("MiniAppBaseInit", "JsRuntimeCache onBaseBundleUpdated KillApp ", bdpAppContext.getAppInfo().getAppId());
                                        AppContextManager.finishAppContext(bdpAppContext, 202);
                                    }
                                });
                            }
                        }
                    }
                }
                C0IYK c0iyk = new PreloadEntryType() { // from class: X.0IYK
                };
                String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(c0iyk);
                JsRuntimeCache.refreshJscByBaseBundle(strCreatePreloadId, c0iyk, baseBundle);
                JsRuntimeCache.INSTANCE.refreshJsWorkerByBaseBundle(strCreatePreloadId, baseBundle);
                WebPageCache webPageCache = WebPageCache.INSTANCE;
                webPageCache.refreshIdeWebWithBaseBundle(strCreatePreloadId, c0iyk, baseBundle);
                webPageCache.refreshAppWebWithBaseBundle(strCreatePreloadId, c0iyk, baseBundle);
                ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).refreshLynxBackgroundWithBaseBundle("baseBundle_refresh", baseBundle.getBaseBundleModel());
            }
        };
        miniAppBaseBundleManager.getClass();
        MiniAppBaseBundleManager.LJIIIZ.add(c0iyq);
    }

    private final boolean initMiniAppProcess() {
        initCommon();
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).bindHostIpcService();
        if (ChannelUtil.isLocalTest()) {
            ((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).initWrangler(application);
        }
        BdpPool.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.tt.miniapp.MiniAppBaseInit.initMiniAppProcess.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable e) {
                String traceString = BdpTrace.getTraceString();
                Object[] objArr = new Object[1];
                if (traceString == null) {
                    traceString = "";
                }
                Intrinsics.checkNotNullExpressionValue(e, "e");
                objArr[0] = Log.getStackTraceString(new BdpTaskError(traceString, e));
                BdpLogger.e("UNCAUGHT_ERROR", objArr);
                BdpLogger.flush();
                ExceptionUtils.reportCustomException(null, null, null, "threadpool-exception", e, null);
                if (!ChannelUtil.isLocalTest()) {
                } else {
                    throw new BdpTaskError("", e);
                }
            }
        });
        ((BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class)).addCrashCallback(new BdpCrashCallback() { // from class: com.tt.miniapp.MiniAppBaseInit.initMiniAppProcess.2
            @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpCrashCallback
            public final void onCrash(String str, String str2, Thread thread) {
                BlockALog.unblock();
                BdpLogger.e("MiniAppBaseInit", "BdpCrashCallback", str, str2);
                PageTimeline.Companion companion = PageTimeline.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeCrash type:");
                sb.append(str);
                sb.append(",msg:");
                sb.append(str2);
                companion.nativeFailed(StringBuilderCache.release(sb));
                ExceptionUtils.reportExceptionEvent(null, null, null, str, null, null, null);
                BdpPool.execute(new ALambdaS109S1000000_11(str2, 8));
                BdpLogger.flush();
                if (BlockALog.getBlockALogDur() > 0) {
                    try {
                        Thread.sleep(500L);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.tt.m.MiniAppBaseInit$initMiniAppProcess$2", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
        return true;
    }

    private final void initCommon() {
        System.currentTimeMillis();
        DebugUtil.debug();
        ProcessManager.setMiniAppLaunchPool(new MiniAppLaunchPoolImpl());
        ((BdpGlobalInitializerService) BdpManager.getInst().getService(BdpGlobalInitializerService.class)).init();
        MiniAppLogHelper.INSTANCE.initLogger();
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        ActivityStackUtils.INSTANCE.init(application);
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).initMiniApp(new BdpMiniAppService.InitCompleteListener() { // from class: com.tt.miniapp.MiniAppBaseInit.initCommon.1
            @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService.InitCompleteListener
            public final void onComplete() {
            }
        });
        if (Intrinsics.areEqual(baseInitType, PreloadEntryType.ActivityLaunch.INSTANCE)) {
            Application application2 = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application2, "getApplication()");
            UnisusIniter.LIZJ(application2);
            BdpPool.postIOQuickly(AFLambdaS307S0000000_11.get$arr$(486));
            registerBaseBundleUpdateListener();
        } else {
            ALambdaS842S0100000_11 aLambdaS842S0100000_11 = new ALambdaS842S0100000_11(application, 502);
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            MiniAppBaseBundleManager.LIZ = aLambdaS842S0100000_11;
            registerBaseBundleUpdateListener();
            MiniAppCloudSync miniAppCloudSync = MiniAppCloudSync.INSTANCE;
            MiniAppCloudSync.LJ = aLambdaS842S0100000_11;
            PluginManager.injectDependInit(new ALambdaS842S0100000_11(application, 501));
        }
        C483300Iqb.b.registerSpecificEventListener();
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).setStrategyConfig(null, false, AFLambdaS307S0000000_11.get$arr$(487));
        BdpOkClient.lazyConfig(AFLambdaS307S0000000_11.get$arr$(488));
        BdpAppEventReportRules.setEventLogReportConfigCallable(AFLambdaS307S0000000_11.get$arr$(489));
        BdpNetworkManager.Companion.setLazyDeviceScore(AFLambdaS307S0000000_11.get$arr$(490));
        if (BdpApiOptAb.isApiCostOpt()) {
            ApiInvokeEventHelper.preload();
        }
    }

    private final boolean initMainProcess() {
        initCommon();
        System.currentTimeMillis();
        final Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        UnisusSettingsProviderImpl.Companion.injectDependInit(new ALambdaS842S0100000_11(application, 503));
        HostActivityManager.registerHostLifecycleListener(application);
        AppJumpListManager.init();
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            BdpDevToolDebugServer bdpDevToolDebugServer = BdpDevToolDebugServer.INSTANCE;
            bdpDevToolDebugServer.addTechType("miniapp", new MiniAppTechType());
            bdpDevToolDebugServer.startServer();
        }
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).registerLogoutListener(new BdpLogoutCallback() { // from class: com.tt.miniapp.MiniAppBaseInit.initMainProcess.2
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLogoutCallback
            public final void logout() {
                BdpLogger.i("MiniAppBaseInit", "Logout, finish and clean all miniapps");
                MiniAppBaseInit.INSTANCE.finishAllMiniApp(application, "logout");
            }
        });
        String string = KVUtil.getSharedPreferences(application, "current_user_sec_uid").getString("secUid", "");
        String str = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").secUID;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, last sec uid:");
        sb.append(string);
        sb.append(", current sec uid:");
        sb.append(str);
        BdpLogger.i("MiniAppBaseInit", StringBuilderCache.release(sb));
        if (string != null && !StringsKt__StringsKt.isBlank(string) && str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(string, str)) {
            finishAllMiniApp(application, "sec uid change");
        }
        KVUtil.getSharedPreferences(application, "current_user_sec_uid").edit().putString("secUid", str).apply();
        MiniAppCloudClear.cloudCleanAppAndObserver(application);
        return true;
    }

    public final void setReceiveBundleUpdateTime(long j) {
        receiveBundleUpdateTime = j;
    }

    public final void setReceiveBundleUpdateVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        receiveBundleUpdateVersion = str;
    }

    public final void finishAllMiniApp(Application application, String str) {
        BdpPool.execute(new ALambdaS187S1100000_11(str, application, 18));
    }

    private final void initExtra(PreloadEntryType preloadEntryType, String str) {
        if (Intrinsics.areEqual(preloadEntryType.name, "outer_cloud_init") || extraInitialized) {
            return;
        }
        synchronized (initExtraLock) {
            if (extraInitialized) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initExtra: ");
            sb.append(preloadEntryType.name);
            sb.append(" preloadId:");
            sb.append(str);
            BdpLogger.i("MiniAppBaseInit", StringBuilderCache.release(sb));
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            if (ProcessUtils.isMainProcess() || ProcessUtils.isMiniAppProcess()) {
                MiniAppIndustrySdkManager.LJIILJJIL(application);
                if (MiniAppInitAb.getAsyncInitAd()) {
                    BdpPool.execute(new ALambdaS187S1100000_11(str, application, 19));
                } else {
                    BdpPool.execute(new ALambdaS187S1100000_11(str, application, 20));
                    BdpPreloadTimelineUtil.adDependInitStart(str);
                    ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).initAdDepend();
                    BdpPreloadTimelineUtil.adDependInitSuc(str);
                }
                if (ProcessUtils.isMainProcess()) {
                    MiniAppPkgCleaner.clearCacheWhenSdkInit$default(application, null, 2, null);
                }
                extraInitialized = true;
            }
        }
    }

    public final JSONObject baseInit(PreloadEntryType entryType, String preloadId, long j, int i) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        try {
            JSONObject jSONObjectInitBase = initBase(entryType, preloadId, j, i);
            initExtra(entryType, preloadId);
            return jSONObjectInitBase;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.min90", "basin", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniAppBaseInit", "init error:", th);
            PreloadFinishType.SdkInitFailed sdkInitFailed = PreloadFinishType.SdkInitFailed.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initialization exception:");
            sb.append(Log.getStackTraceString(th));
            BdpPreloadTimelineUtil.preloadFinish(preloadId, sdkInitFailed, StringBuilderCache.release(sb));
            return new JSONObject().put("error_reason", "initialization exception").put("stack_trace", Log.getStackTraceString(th));
        }
    }

    private final JSONObject initBase(PreloadEntryType preloadEntryType, String str, long j, int i) {
        if (initialized) {
            return null;
        }
        synchronized (baseInitLock) {
            if (initialized) {
                return null;
            }
            baseInitPreloadId = str;
            baseInitType = preloadEntryType;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init: ");
            sb.append(preloadEntryType.name);
            sb.append(" preloadId:");
            sb.append(str);
            BdpLogger.i("MiniAppBaseInit", StringBuilderCache.release(sb));
            BdpPreloadTimelineUtil.sdkInitStart(str);
            initStartTimestamp = Long.valueOf(System.currentTimeMillis());
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jCurrentTimeMillis = -1;
            if (ProcessUtils.isMainProcess()) {
                sHostBaseInitRealtime = Long.valueOf(jElapsedRealtime);
                INSTANCE.initMainProcess();
                initialized = true;
                BdpLogger.i("MiniAppBaseInit", "inited main...", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), preloadEntryType.name);
                BdpPreloadTimelineUtil.sdkInitSuc(str, -1L, "");
                initFinishTimestamp = Long.valueOf(System.currentTimeMillis());
                return null;
            }
            if (ProcessUtils.isMiniAppProcess()) {
                sChildBaseInitRealtime = Long.valueOf(jElapsedRealtime);
                if (j > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                }
                MiniAppLaunchInfoPool.updateProcessCreateInfo(j, i);
                INSTANCE.initMiniAppProcess();
                initialized = true;
                BdpLogger.i("MiniAppBaseInit", "inited miniappX...", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), preloadEntryType.name);
                BdpPreloadTimelineUtil.sdkInitSuc(str, jCurrentTimeMillis, "");
                initFinishTimestamp = Long.valueOf(System.currentTimeMillis());
                return null;
            }
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init error: current process is ");
            sb2.append(ProcessUtil.getCurProcessName(application));
            sb2.append(", not miniapp process or host process");
            BdpLogger.w("MiniAppBaseInit", StringBuilderCache.release(sb2));
            BdpPreloadTimelineUtil.preloadFinish(str, PreloadFinishType.SdkInitFailed.INSTANCE, "process mismatch");
            return new JSONObject().put("error_reason", "process mismatch");
        }
    }
}
