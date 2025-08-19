package com.bytedance.minigame.merge.app.miniapp.core.launch;

import X.C482810Ipo;
import X.C489060Izt;
import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.settings.BdpAppSettings;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.core.MiniAppIpc;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.util.ProcessUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGamePreload {
    public static final MiniGamePreload INSTANCE = new MiniGamePreload();
    public static final AtomicBoolean sdkPreloadInited = new AtomicBoolean(false);
    public static final AtomicBoolean launchPreload = new AtomicBoolean(false);
    public static final AtomicBoolean applySettings = new AtomicBoolean(false);

    @JvmStatic
    public static /* synthetic */ void getApplySettings$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLaunchPreload$annotations() {
    }

    @JvmStatic
    public static final void preloadApplySettings() {
        if (!applySettings.compareAndSet(false, true)) {
            return;
        }
        JatoController.init();
        if (ProcessUtils.isMainProcess()) {
            C489060Izt.LIZIZ().getClass();
            C489060Izt.LIZ(2);
            C489060Izt.LIZIZ().getClass();
            C489060Izt.LIZ(7);
            StartUpModeHelper.INSTANCE.getStartUpProcessMode(null, null);
            BdpAppSettings.Companion companion = BdpAppSettings.Companion;
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
            companion.get(hostApplication, "com.bytedance.bdp.app.minigame").getSettings("custom_game_config");
            return;
        }
        BlockALog.getBlockALogDur();
        BlockALog.getBlockEventDur();
        AbsApiHandler.Companion.shouldReportBpea("");
        HttpRequestTask.ExtraParam extraParam = HttpRequestTask.ExtraParam.DEFAULT;
    }

    @JvmStatic
    public static final JSONObject sdkInitFromOpen() {
        if (!C482810Ipo.LJI()) {
            BdpLogger.i("MiniGamePreload", "sdkInitFromOpen error cause ad mismatch");
            return new JSONObject().putOpt("error_reason", "ab mismatch");
        }
        JSONObject jSONObjectBaseInit = MiniGameBaseIniter.INSTANCE.baseInit(PreloadEntryType.Launch.INSTANCE, "", 0L, 0);
        if (jSONObjectBaseInit != null) {
            return jSONObjectBaseInit;
        }
        if (!launchPreload.compareAndSet(false, true)) {
            return null;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.map(AFLambdaS424S0000000_11.get$arr$(108)).start();
        return null;
    }

    @JvmStatic
    public static final void sdkInitFromPreloadNext() {
        int iIntValue;
        BdpLogger.i("MiniGamePreload", "sdkInitFromPreloadNext");
        PreloadEntryType.StartNextContext startNextContext = PreloadEntryType.StartNextContext.INSTANCE;
        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(startNextContext);
        Chain<Object> chainCreate = Chain.Companion.create();
        if (((Boolean) MiniGameNextProcessOptAB.LIZ.getValue()).booleanValue()) {
            iIntValue = ((Number) MiniGameNextProcessOptAB.LIZLLL.getValue()).intValue();
        } else {
            iIntValue = 12000;
        }
        chainCreate.postOnCPU(iIntValue);
        Chain<N> chainJoin = chainCreate.join(new ALambdaS230S1100000_11(strCreatePreloadId, startNextContext, 62));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(111);
        chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload$sdkInitFromPreloadNext$$inlined$catch$1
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
    public static final JSONObject sdkInitFromOuter(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdkInitFromOuter entry: ");
        sb.append(from);
        BdpLogger.i("MiniGamePreload", StringBuilderCache.release(sb));
        if (!C482810Ipo.LJI()) {
            BdpLogger.i("MiniGamePreload", "sdkInitFromOuter error cause ad mismatch");
            return new JSONObject().putOpt("error_reason", "ab mismatch");
        }
        if (!ProcessUtils.isMainProcess() && !ProcessUtils.isMiniGameProcess()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("error_reason", "current process not main or minigame");
            return jSONObject;
        }
        DebugUtil.debug();
        if (TextUtils.isEmpty(from)) {
            from = "unknown";
        }
        PreloadEntryType.OuterInit outerInit = new PreloadEntryType.OuterInit(from);
        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(outerInit);
        BdpPreloadTimelineUtil.preStartOuterInit(strCreatePreloadId, outerInit, ProfileManager.VERSION);
        JSONObject jSONObjectBaseInit = MiniGameBaseIniter.INSTANCE.baseInit(outerInit, strCreatePreloadId, 0L, 0);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniGamePreload", "MiniGameBaseIniter failed", jSONObjectBaseInit);
            return jSONObjectBaseInit;
        }
        if (sdkPreloadInited.compareAndSet(false, true)) {
            BdpPreloadTimelineUtil.asyncSdkInitStart(strCreatePreloadId);
            Chain<N> map = getSdkInitPreloadTask(outerInit, strCreatePreloadId).map(new ALambdaS142S1000000_11(strCreatePreloadId, 25));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(109);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload$sdkInitFromOuter$$inlined$catch$1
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
    public static final JSONObject activityOnCreateInit(long j, int i) {
        BdpLogger.i("MiniGamePreload", "activityOnCreateInit");
        if (!C482810Ipo.LJI()) {
            BdpLogger.i("MiniGamePreload", "activityOnCreateInit error cause ad mismatch");
            return new JSONObject().putOpt("error_reason", "ab mismatch");
        }
        JSONObject jSONObjectBaseInit = MiniGameBaseIniter.INSTANCE.baseInit(PreloadEntryType.ActivityLaunch.INSTANCE, "", j, i);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniGamePreload", "activityOnCreateInit failed", jSONObjectBaseInit);
            return jSONObjectBaseInit;
        }
        try {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            UnisusIniter.init(application);
            if (sdkPreloadInited.compareAndSet(false, true)) {
                Chain<Unit> sdkInitPreloadTask = getSdkInitPreloadTask(PreloadEntryType.PreloadApp.INSTANCE, "");
                final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(102);
                sdkInitPreloadTask.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload$activityOnCreateInit$$inlined$catch$1
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final R call(Throwable param, Flow flow) {
                        Function2 function2 = aFLambdaS424S0000000_11;
                        Intrinsics.checkNotNullExpressionValue(flow, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return (R) function2.invoke(flow, param);
                    }
                }).start();
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.co.lau.min89", "acocin", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject().put("error_reason", "UnisusIniter exception").put("stack_trace", Log.getStackTraceString(th));
        }
    }

    @JvmStatic
    public static final Chain<Unit> getSdkInitPreloadTask(PreloadEntryType preloadEntryType, String str) {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (ProcessUtils.isMainProcess()) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU();
            Chain<N> map = chainCreate.map(new ALambdaS180S1200000_11(application, preloadEntryType, str, 27));
            map.postOnCPU(100L);
            Chain map2 = map.map(new ALambdaS948S0100000_11(application, 249));
            map2.postOnCPU(100L);
            Chain chainJoin = map2.map(new ALambdaS948S0100000_11(application, 250)).join(new ALambdaS948S0100000_11(application, 251));
            chainJoin.postOnCPU(100L);
            Chain map3 = chainJoin.map(AFLambdaS424S0000000_11.get$arr$(106));
            map3.postOnCPU(100L);
            Chain chainJoin2 = map3.join(new ALambdaS948S0100000_11(application, 252));
            chainJoin2.postOnCPU(100L);
            return chainJoin2.map(new ALambdaS948S0100000_11(application, 253)).map(new ALambdaS230S1100000_11(application, str, 61)).map(AFLambdaS424S0000000_11.get$arr$(107));
        }
        Chain<Object> chainCreate2 = Chain.Companion.create();
        chainCreate2.postOnCPU();
        return chainCreate2.map(AFLambdaS424S0000000_11.get$arr$(104)).map(new ALambdaS948S0100000_11(application, 247)).map(new ALambdaS948S0100000_11(application, 248)).map(new ALambdaS180S1200000_11(str, preloadEntryType, application, 26)).map(AFLambdaS424S0000000_11.get$arr$(105));
    }

    @JvmStatic
    public static final JSONObject sdkInitFromPreload(PreloadEntryType entryType, String preloadId) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdkInitFromPreload entry: ");
        sb.append(entryType.name);
        BdpLogger.i("MiniGamePreload", StringBuilderCache.release(sb));
        if (!C482810Ipo.LJI()) {
            BdpLogger.i("MiniGamePreload", "sdkInitFromPreload error cause ad mismatch");
            return new JSONObject().putOpt("error_reason", "ab mismatch");
        }
        if (!ProcessUtils.isMainProcess()) {
            return null;
        }
        DebugUtil.debug();
        JSONObject jSONObjectBaseInit = MiniGameBaseIniter.INSTANCE.baseInit(entryType, preloadId, 0L, 0);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniGamePreload", "sdkInitFromPreload failed", jSONObjectBaseInit);
            return jSONObjectBaseInit;
        }
        if (sdkPreloadInited.compareAndSet(false, true)) {
            BdpPreloadTimelineUtil.asyncSdkInitStart(preloadId);
            Chain<N> map = getSdkInitPreloadTask(entryType, preloadId).map(new ALambdaS142S1000000_11(preloadId, 26));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(110);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload$sdkInitFromPreload$$inlined$catch$1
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
    public static final JSONObject childServiceCreated(PreloadEntryType entryType, String preloadId, long j, boolean z, int i) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        BdpLogger.i("MiniGamePreload", "childServiceCreated");
        if (!C482810Ipo.LJI()) {
            BdpLogger.i("MiniGamePreload", "childServiceCreated error cause ad mismatch");
            return new JSONObject().putOpt("error_reason", "ab mismatch");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("childServiceCreated entryType: ");
        sb.append(entryType.name);
        sb.append(" preloadContext: ");
        sb.append(z);
        BdpLogger.i("MiniGamePreload", StringBuilderCache.release(sb));
        if (!ProcessUtils.isMiniGameProcess()) {
            return null;
        }
        JSONObject jSONObjectBaseInit = MiniGameBaseIniter.INSTANCE.baseInit(entryType, preloadId, j, i);
        if (jSONObjectBaseInit != null) {
            BdpLogger.i("MiniGamePreload", "childServiceCreated failed", jSONObjectBaseInit);
            return jSONObjectBaseInit;
        }
        if ((Intrinsics.areEqual(entryType, PreloadEntryType.Launch.INSTANCE) || z) && sdkPreloadInited.compareAndSet(false, true)) {
            BdpPreloadTimelineUtil.asyncSdkInitStart(preloadId);
            Chain<N> map = getSdkInitPreloadTask(PreloadEntryType.PreloadApp.INSTANCE, preloadId).map(new ALambdaS142S1000000_11(preloadId, 24));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(103);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload$childServiceCreated$$inlined$catch$1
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
    public static final boolean preloadChildProcess(BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo, PreloadEntryType entryType, boolean z, String preloadId) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (!ProcessUtils.isMainProcess()) {
            return false;
        }
        BdpLogger.i("MiniGamePreload", "preloadChildProcess");
        Application application = HostAppInfoUtil.getHostApplication();
        boolean zPreloadEmptyProcessOnInit = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).preloadEmptyProcessOnInit();
        boolean zIsHostProcessMode = StartUpModeHelper.INSTANCE.isHostProcessMode(bdpStartUpParam, schemaInfo);
        if (!zIsHostProcessMode && zPreloadEmptyProcessOnInit) {
            Intrinsics.checkNotNullExpressionValue(application, "application");
            MiniGameLaunchInfoPool.LJIILLIIL(application, 0, entryType);
            MiniAppIpc.INSTANCE.init(true, application);
            BdpLogger.i("MiniGamePreload", "miniapp init with preload process...");
            return true;
        }
        if (z) {
            BdpLogger.i("MiniGamePreload", "needPreloadHostProcessAppContext");
            AppContextManager.preloadContext(MiniGameContextCreator.Companion.getInstance(), preloadId, entryType.name, null);
        }
        BdpLogger.i("MiniGamePreload", "miniapp init without preload process...", Boolean.valueOf(zIsHostProcessMode), Boolean.valueOf(zPreloadEmptyProcessOnInit));
        return true;
    }
}
