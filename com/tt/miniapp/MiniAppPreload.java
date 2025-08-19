package com.tt.miniapp;

import X.C482860Ipt;
import X.C486520Ivn;
import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.tt.miniapp.PreTaskDefine;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.BundleManager;
import com.vivo.push.BuildConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppPreload {
    public static final MiniAppPreload INSTANCE = new MiniAppPreload();
    public static final AtomicBoolean sdkPreloadInited = new AtomicBoolean(false);
    public static final AtomicBoolean cloudInit = new AtomicBoolean(false);
    public static final AtomicBoolean launchPreload = new AtomicBoolean(false);
    public static final AtomicBoolean applySettings = new AtomicBoolean(false);

    @JvmStatic
    public static final void childApplicationCreate(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @JvmStatic
    public static /* synthetic */ void getApplySettings$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCloudInit$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLaunchPreload$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSdkPreloadInited$annotations() {
    }

    @JvmStatic
    public static final JSONObject launchWithBaseInit() {
        JSONObject jSONObjectBaseInit = MiniAppBaseInit.INSTANCE.baseInit(PreloadEntryType.Launch.INSTANCE, "", 0L, 0);
        if (jSONObjectBaseInit != null) {
            return jSONObjectBaseInit;
        }
        if (!launchPreload.compareAndSet(false, true)) {
            return null;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.map(AFLambdaS424S0000000_11.get$arr$(181)).start();
        return null;
    }

    @JvmStatic
    public static final void preloadApplySettings() {
        if (!applySettings.compareAndSet(false, true)) {
            return;
        }
        JatoController.init();
        if (ProcessUtils.isMainProcess()) {
            BundleManager.getInstance().checkMiniAppDisableStateNew(1);
            StartUpModeHelper.INSTANCE.getClass();
            StartUpModeHelper.LIZIZ(null, null, 3);
        } else {
            BlockALog.getBlockALogDur();
            BlockALog.getBlockEventDur();
            AbsApiHandler.Companion.shouldReportBpea("");
            HttpRequestTask.ExtraParam extraParam = HttpRequestTask.ExtraParam.DEFAULT;
        }
    }

    @JvmStatic
    public static final void mainCloudInitPreload() {
        if (ProcessUtils.isMainProcess() && cloudInit.compareAndSet(false, true)) {
            BdpLogger.i("MiniAppPreload", "mainCloudInitPreload start");
            DebugUtil.debug();
            PreloadEntryType.OuterInit outerInit = new PreloadEntryType.OuterInit("cloud_init");
            String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(outerInit);
            BdpPreloadTimelineUtil.preStartOuterInit(strCreatePreloadId, outerInit, ProfileManager.VERSION);
            MiniAppBaseInit.INSTANCE.baseInit(outerInit, strCreatePreloadId, 0L, 0);
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            BdpPreloadTimelineUtil.cloudInitStart(strCreatePreloadId);
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU();
            Chain map = chainCreate.map(new ALambdaS948S0100000_11(application, 509)).map(new ALambdaS142S1000000_11(strCreatePreloadId, 45));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(182);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.MiniAppPreload$mainCloudInitPreload$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow) {
                    Function2 function2 = aFLambdaS424S0000000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).start();
        }
    }

    @JvmStatic
    public static final void outerSdkInitPreload(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!ProcessUtils.isMainProcess() && !ProcessUtils.isMiniAppProcess()) {
            return;
        }
        DebugUtil.debug();
        if (TextUtils.isEmpty(from)) {
            from = "unknown";
        }
        PreloadEntryType.OuterInit outerInit = new PreloadEntryType.OuterInit(from);
        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(outerInit);
        BdpPreloadTimelineUtil.preStartOuterInit(strCreatePreloadId, outerInit, ProfileManager.VERSION);
        JSONObject jSONObjectBaseInit = MiniAppBaseInit.INSTANCE.baseInit(outerInit, strCreatePreloadId, 0L, 0);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniAppPreload", "MiniAppBaseInit failed", jSONObjectBaseInit);
        } else if (sdkPreloadInited.compareAndSet(false, true)) {
            BdpPreloadTimelineUtil.asyncSdkInitStart(strCreatePreloadId);
            Chain<N> map = getSdkInitPreloadTask(outerInit, strCreatePreloadId, null, null).map(new ALambdaS142S1000000_11(strCreatePreloadId, 47));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(184);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.MiniAppPreload$outerSdkInitPreload$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow) {
                    Function2 function2 = aFLambdaS424S0000000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).start();
        }
    }

    @JvmStatic
    public static final void launchTryStartProcess(String startMode, SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(startMode, "startMode");
        if (!ProcessUtils.isMainProcess()) {
            return;
        }
        BdpPool.execute(new ALambdaS187S1100000_11(startMode, schemaInfo, 21));
    }

    @JvmStatic
    public static final void afterFirstLaunchPreload(ProcessType launchProcessType, SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(launchProcessType, "launchProcessType");
        PreloadEntryType.StartNextContext startNextContext = PreloadEntryType.StartNextContext.INSTANCE;
        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(startNextContext);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU(5000L);
        Chain map = chainCreate.join(new ALambdaS180S1200000_11(strCreatePreloadId, startNextContext, schemaInfo, 33)).map(new ALambdaS180S1200000_11(launchProcessType, schemaInfo, strCreatePreloadId, 34));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(176);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.MiniAppPreload$afterFirstLaunchPreload$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @JvmStatic
    public static final JSONObject mainPreloadApp(ExtraParams extraParams, SchemaInfo schemaInfo) {
        String appId;
        String appId2;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (!ProcessUtils.isMainProcess()) {
            return null;
        }
        DebugUtil.debug();
        String preloadId = extraParams.getPreloadId();
        boolean zIsBaseInited = MiniAppBaseInit.isBaseInited();
        MiniAppBaseInit miniAppBaseInit = MiniAppBaseInit.INSTANCE;
        PreloadEntryType.PreloadApp preloadApp = PreloadEntryType.PreloadApp.INSTANCE;
        JSONObject jSONObjectBaseInit = miniAppBaseInit.baseInit(preloadApp, preloadId, 0L, 0);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniAppPreload", "mainPreloadApp failed", jSONObjectBaseInit);
            return jSONObjectBaseInit;
        }
        String str = "";
        if (!zIsBaseInited) {
            SchemaInfo schemaInfo2 = extraParams.getSchemaInfo();
            if (schemaInfo2 == null || (appId2 = schemaInfo2.getAppId()) == null) {
                appId2 = "";
            }
            PreloadRecordUtil.triggerSourcesPreload(appId2, PreloadRecordUtil.PreloadSources.MainInit);
        }
        if (PreloadDegradeStrategy.isTaskEnable(extraParams, PreTaskDefine.MAIN_ASYNC_INIT.INSTANCE) && sdkPreloadInited.compareAndSet(false, true)) {
            SchemaInfo schemaInfo3 = extraParams.getSchemaInfo();
            if (schemaInfo3 != null && (appId = schemaInfo3.getAppId()) != null) {
                str = appId;
            }
            PreloadRecordUtil.triggerSourcesPreload(str, PreloadRecordUtil.PreloadSources.MainAsyncInit);
            BdpPreloadTimelineUtil.asyncSdkInitStart(preloadId);
            Chain<N> map = getSdkInitPreloadTask(preloadApp, preloadId, extraParams, schemaInfo).map(new ALambdaS142S1000000_11(preloadId, 46));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(183);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.MiniAppPreload$mainPreloadApp$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow) {
                    Function2 function2 = aFLambdaS424S0000000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).start();
        }
        return null;
    }

    @JvmStatic
    public static final JSONObject activityOnCreateInit(SchemaInfo schemaInfo, long j, int i) {
        JSONObject jSONObjectBaseInit = MiniAppBaseInit.INSTANCE.baseInit(PreloadEntryType.ActivityLaunch.INSTANCE, "", j, i);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniAppPreload", "activityOnCreateInit failed", jSONObjectBaseInit);
            return jSONObjectBaseInit;
        }
        try {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            UnisusIniter.LIZJ(application);
            BdpPool.postIOQuickly(AFLambdaS307S0000000_11.get$arr$(492));
            if (sdkPreloadInited.compareAndSet(false, true)) {
                Chain<Unit> sdkInitPreloadTask = getSdkInitPreloadTask(PreloadEntryType.Launch.INSTANCE, "", null, schemaInfo);
                final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(175);
                sdkInitPreloadTask.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.MiniAppPreload$activityOnCreateInit$$inlined$catch$1
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final R call(Throwable param, Flow flow) {
                        Function2 function2 = aFLambdaS424S0000000_11;
                        Intrinsics.checkNotNullExpressionValue(flow, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return (R) function2.invoke(flow, param);
                    }
                }).start();
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.min97", "acocin", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject().put("error_reason", "UnisusIniter exception").put("stack_trace", Log.getStackTraceString(th));
        }
    }

    @JvmStatic
    public static final Chain<Unit> getSdkInitPreloadTask(PreloadEntryType preloadEntryType, String str, ExtraParams extraParams, SchemaInfo schemaInfo) {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (ProcessUtils.isMainProcess()) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU();
            Chain<N> map = chainCreate.map(new ALambdaS48S1400000_11(application, schemaInfo, preloadEntryType, extraParams, str, 4));
            map.postOnCPU();
            Chain map2 = map.map(new ALambdaS948S0100000_11(application, 502)).map(new ALambdaS948S0100000_11(application, 503));
            map2.postOnCPU();
            Chain chainJoin = map2.map(new ALambdaS948S0100000_11(application, BuildConfig.VERSION_CODE)).join(new ALambdaS948S0100000_11(application, 505)).join(new ALambdaS948S0100000_11(application, 506));
            chainJoin.postOnCPU();
            Chain chainJoin2 = chainJoin.join(AFLambdaS424S0000000_11.get$arr$(180));
            chainJoin2.postOnCPU();
            Chain chainJoin3 = chainJoin2.join(new ALambdaS948S0100000_11(application, 507));
            chainJoin3.postOnCPU();
            Chain map3 = chainJoin3.join(new ALambdaS948S0100000_11(application, 508)).join(new ALambdaS230S1100000_11(application, str, 78)).map(new ALambdaS142S1000000_11(str, 44));
            map3.postOnCPU();
            return map3.join(new ALambdaS948S0100000_11(application, 495)).join(new ALambdaS948S0100000_11(application, 496)).join(new ALambdaS948S0100000_11(application, 497));
        }
        Chain<Object> chainCreate2 = Chain.Companion.create();
        chainCreate2.postOnCPU();
        return chainCreate2.map(AFLambdaS424S0000000_11.get$arr$(178)).map(new ALambdaS948S0100000_11(application, 498)).map(new ALambdaS948S0100000_11(application, 499)).map(new ALambdaS948S0100000_11(application, LivePhotoEditExperiments.DEFAULT)).map(new ALambdaS109S1300000_11(str, preloadEntryType, extraParams, application, 8)).join(new ALambdaS948S0100000_11(application, 501)).map(AFLambdaS424S0000000_11.get$arr$(179));
    }

    @JvmStatic
    public static final JSONObject childServiceCreated(PreloadEntryType entryType, String preloadId, long j, ExtraParams extraParams, int i) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (!ProcessUtils.isMiniAppProcess()) {
            return null;
        }
        JSONObject jSONObjectBaseInit = MiniAppBaseInit.INSTANCE.baseInit(entryType, preloadId, j, i);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniAppPreload", "childServiceCreated failed", jSONObjectBaseInit);
            return jSONObjectBaseInit;
        }
        if ((Intrinsics.areEqual(entryType, PreloadEntryType.Launch.INSTANCE) || extraParams == null || PreloadDegradeStrategy.isTaskEnable(extraParams, PreTaskDefine.CHILD_ASYNC_INIT.INSTANCE)) && sdkPreloadInited.compareAndSet(false, true)) {
            BdpPreloadTimelineUtil.asyncSdkInitStart(preloadId);
            Chain<N> map = getSdkInitPreloadTask(entryType, preloadId, extraParams, null).map(new ALambdaS142S1000000_11(preloadId, 43));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(177);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.MiniAppPreload$childServiceCreated$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow) {
                    Function2 function2 = aFLambdaS424S0000000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).start();
        }
        return null;
    }

    @JvmStatic
    public static final boolean preloadChildProcess(BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo, PreloadEntryType entryType, ExtraParams extraParams, String preloadId) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (!ProcessUtils.isMainProcess()) {
            return false;
        }
        if (!((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).preloadEmptyProcessOnInit()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadChildProcess host not allow!!! from:");
            sb.append(entryType.name);
            BdpLogger.i("MiniAppPreload", StringBuilderCache.release(sb));
            return false;
        }
        StartUpModeHelper.INSTANCE.getClass();
        if (Intrinsics.areEqual(StartUpModeHelper.LIZIZ(bdpStartUpParam, schemaInfo, 2), "child_shared")) {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            C486520Ivn.LIZIZ(application);
            Application application2 = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application2, "getApplication()");
            return MiniAppLaunchInfoPool.preloadChildProcess(application2, entryType, preloadId, extraParams);
        }
        if (schemaInfo != null && schemaInfo.isLiveInteractTool()) {
            return true;
        }
        Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
        AppContextManager.preloadContext(C482860Ipt.LIZ(), preloadId, entryType.name, extraParams);
        return true;
    }
}
