package com.bytedance.minigame.merge.app.miniapp.core;

import X.C472790IZe;
import X.C473260IaP;
import X.C477550IhK;
import X.C481550Inm;
import X.C482910Ipy;
import X.C482930Iq0;
import X.C482950Iq2;
import X.C484670Iso;
import X.C486280IvP;
import X.C486640Ivz;
import X.C491500J9d;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.byted.mgl.minigame.merge.interaction.context.InteractionAppContext;
import com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController;
import com.byted.mgl.minigame.merge.interaction.open.InteractionAppWrapper;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.MultiOptional2;
import com.bytedance.bdp.appbase.chain.MultiOptional4;
import com.bytedance.bdp.appbase.chain.MultiOptional4$appendJoin$1;
import com.bytedance.bdp.appbase.chain.MultiOptional6;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.event.BdpRouteType;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppInstance;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerManager;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB;
import com.minigame.merge.miniapp.base.file.transfer.MiniGameUserDirTransferManager;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.scene.BdpMiniGameSceneService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS0S0420000_11;
import kotlin.jvm.internal.ALambdaS0S0520000_11;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS30S0410000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS35S0600000_11;
import kotlin.jvm.internal.ALambdaS50S0310000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameStartUpManager {
    public static final MiniGameStartUpManager INSTANCE = new MiniGameStartUpManager();
    public static final Lazy init2OpenDuration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(264));
    public static boolean metaSpeedUpSwitch;
    public static volatile long sOpenTime;

    public final long getInit2OpenDuration() {
        return ((Number) init2OpenDuration$delegate.getValue()).longValue();
    }

    public final SafeBundle getProcessExtra() {
        SafeBundle safeBundle = new SafeBundle();
        safeBundle.putString(StartProcessKey.EntryType.key, PreloadEntryType.Launch.INSTANCE.name);
        safeBundle.putLong(StartProcessKey.StartTime.key, System.currentTimeMillis());
        String str = StartProcessKey.TriggerProcessId.key;
        int iMyPid = Process.myPid();
        synchronized (safeBundle) {
            safeBundle.a.putInt(str, iMyPid);
        }
        return safeBundle;
    }

    public final void prepareMetaAndPkgOnGameLaunch(SchemaInfo schemaInfo) {
        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).preload(new BdpAppPreloadEntity(schemaInfo, 2), null, null);
    }

    public final boolean onlyIpcLaunch(MiniAppLaunchConfig miniAppLaunchConfig) {
        boolean z;
        boolean z2;
        Bundle extras;
        Bundle extras2;
        BdpStartUpParam startUpParam = miniAppLaunchConfig.getStartUpParam();
        if (startUpParam != null && (extras2 = startUpParam.getExtras()) != null) {
            z = extras2.getBoolean("launch_from_feed_direct_play", false);
        } else {
            z = false;
        }
        BdpStartUpParam startUpParam2 = miniAppLaunchConfig.getStartUpParam();
        if (startUpParam2 != null && (extras = startUpParam2.getExtras()) != null) {
            z2 = extras.getBoolean("launch_from_feed_direct_play_preboot", false);
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    public final void reportMpFsOpen(SchemaInfo schemaInfo, boolean z) {
        BdpPool.executeQuickly(new ALambdaS124S0110000_11(schemaInfo, z, 0));
    }

    public final boolean needToTransferUserDir(Context context, String appId) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean zExists = new File(PathUtil.getUserDir(context), appId).exists();
        boolean zExists2 = PathUtil.getAppMglUserDir(context, appId).exists();
        if (!zExists && zExists2) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needToTransfer of appId ");
        sb.append(appId);
        sb.append(" = ");
        sb.append(z);
        sb.append(", bdpUserDirExist=");
        sb.append(zExists);
        sb.append(", mglUserDirExist=");
        sb.append(zExists2);
        BdpLogger.w("MiniGameStartUpManager", StringBuilderCache.release(sb));
        return z;
    }

    public final void uploadOpenMiniAppError(Throwable th, SchemaInfo schemaInfo) {
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 5000);
        ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "openMiniAppActivity Abnormal");
        JSONObject jSONObjectLIZ = c477550IhK.LIZ();
        C477550IhK c477550IhK2 = new C477550IhK();
        ((ArrayMap) c477550IhK2.LIZIZ).put("throwable", th.toString());
        C486640Ivz.LIZ(null, schemaInfo, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
        AppBrandLogger.eWithThrowable("MiniGameStartUpManager", "openMiniAppActivity", th);
        String appId = schemaInfo.getAppId();
        String launchFrom = schemaInfo.getLaunchFrom();
        String scene = schemaInfo.getScene();
        String subScene = MiniAppSchemaParseHelper.INSTANCE.getSubScene(schemaInfo);
        schemaInfo.isGame();
        C482950Iq2.LIZLLL(schemaInfo, appId, launchFrom, scene, subScene, -1L, "fail", "openMiniAppActivity exp");
    }

    private final void reportEntranceClick(final SchemaInfo schemaInfo, final boolean z, final String str) {
        final long jLongValue;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long firstPreloadTimestamp = AppContextManager.getFirstPreloadTimestamp();
        if (firstPreloadTimestamp != null) {
            jLongValue = jElapsedRealtime - firstPreloadTimestamp.longValue();
        } else {
            jLongValue = -1;
        }
        final String str2 = "";
        final long j = sOpenTime;
        BdpLogger.d("MiniGameStartUpManager", "reportEntranceClick", "", -1);
        final int i = -1;
        BdpPool.execute(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager.reportEntranceClick.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Long lValueOf = null;
                C473260IaP c473260IaP = new C473260IaP("mp_entrance_click", null, schemaInfo, null);
                c473260IaP.LIZ.kv("cold_launch", Boolean.valueOf(z));
                c473260IaP.LIZ.kv("open_app_time", Long.valueOf(j));
                c473260IaP.LIZ.kv("preload_to_open", Long.valueOf(jLongValue));
                if (1 == j) {
                    lValueOf = Long.valueOf(MiniGameStartUpManager.INSTANCE.getInit2OpenDuration());
                }
                c473260IaP.LIZ.kv("init_to_open", lValueOf);
                c473260IaP.LIZ.kv("forcelogin_before_openminiapp", Boolean.valueOf(((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).forceLoginBeforeOpenMiniApp()));
                c473260IaP.LIZ.kv("process_start_reason", str2);
                c473260IaP.LIZ.kv("process_start_to_open", Integer.valueOf(i));
                c473260IaP.LIZ.kv("start_mode", str);
                if (((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).isFromUG(schemaInfo.getLaunchFrom())) {
                    c473260IaP.LIZIZ(1, "growth_deepevent");
                }
                C482910Ipy c482910Ipy = C482930Iq0.LIZ.get(schemaInfo.getAppId());
                if (c482910Ipy != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        long j2 = c482910Ipy.LIZJ;
                        long j3 = c482910Ipy.LIZ;
                        long jNowDiff = j2 - j3;
                        if (jNowDiff == 0) {
                            jNowDiff = TimeMeter.nowDiff(j3);
                        }
                        jSONObject.put("total_preload_duration", jNowDiff);
                        jSONObject.put("result_type", c482910Ipy.LIZIZ);
                        jSONObject.put("total_duration", TimeMeter.nowDiff(c482910Ipy.LIZ));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.pre111", "gpreent1bapp7", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.e("PreloadResultUtil", e);
                    }
                    c473260IaP.LIZ.addKVJsonObject(jSONObject);
                }
                c473260IaP.LIZ();
            }
        });
    }

    public final void afterLaunch(Context context, SchemaInfo schemaInfo, boolean z, BdpStartUpParam bdpStartUpParam) {
        String startMode = bdpStartUpParam.getStartMode();
        Intrinsics.checkNotNullExpressionValue(startMode, "startUpParam.startMode");
        reportEntranceClick(schemaInfo, z, startMode);
        C491500J9d.LIZ();
        MiniAppPkgCleaner.clearCacheWhenAppLaunch(context, schemaInfo.getAppId());
        MiniGamePreload.sdkInitFromPreloadNext();
    }

    public final Chain<Unit> ipcLaunchPlugin(SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, boolean z) {
        String routeId;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#ipcLaunchPlugin appId=");
        sb.append(schemaInfo.getAppId());
        sb.append(" routeId=");
        BdpStartUpParam startUpParam = miniAppLaunchConfig.getStartUpParam();
        if (startUpParam != null) {
            routeId = startUpParam.getRouteId();
        } else {
            routeId = null;
        }
        sb.append(routeId);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MiniGameStartUpManager", objArr);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#processExit: ");
        sb2.append(launchInfo.getProcessMonitor().isProcessExist());
        sb2.append(" processBind: ");
        sb2.append(launchInfo.getProcessMonitor().isConnected());
        BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb2));
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onOWN();
        chainCreate.postOnTask(builder);
        return chainCreate.map(new ALambdaS50S0310000_11(launchInfo, miniAppLaunchConfig, z, schemaInfo, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void open(com.bytedance.bdp.bdpbase.schema.SchemaInfo r24, com.bytedance.bdp.bdpbase.core.BdpStartUpParam r25, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener r26, long r27) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager.open(com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.bytedance.bdp.bdpbase.core.BdpStartUpParam, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener, long):void");
    }

    public final Chain<Unit> ipcLaunch(SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, boolean z, BdpAppStatusListener bdpAppStatusListener) {
        String routeId;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#ipcLaunch appId=");
        sb.append(schemaInfo.getAppId());
        sb.append(" routeId=");
        BdpStartUpParam startUpParam = miniAppLaunchConfig.getStartUpParam();
        if (startUpParam != null) {
            routeId = startUpParam.getRouteId();
        } else {
            routeId = null;
        }
        sb.append(routeId);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MiniGameStartUpManager", objArr);
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onOWN();
        chainCreate.postOnTask(builder);
        return chainCreate.map(new ALambdaS30S0410000_11(launchInfo, miniAppLaunchConfig, z, schemaInfo, bdpAppStatusListener, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.tt.miniapp.process.manager.base.ProcessType] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.tt.miniapp.process.manager.base.ProcessType] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, com.tt.miniapp.process.manager.base.ProcessType] */
    private final boolean openMiniGameView(BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, ProcessType processType, BdpAppStatusListener bdpAppStatusListener) {
        String string;
        Bundle extras = bdpStartUpParam.getExtras();
        if (extras != null && (string = extras.getString("mini_game_view_config")) != null) {
            JSONObject jSONObject = new JSONObject(string);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = processType;
            Object objOpt = jSONObject.opt("start_process");
            if (Intrinsics.areEqual(objOpt, "host")) {
                objectRef.element = ProcessType.Host;
            } else if (Intrinsics.areEqual(objOpt, "minigame")) {
                objectRef.element = ProcessType.MiniGame;
            } else if (Intrinsics.areEqual(objOpt, "miniappX")) {
                objectRef.element = ProcessType.MiniAppX;
            }
            Chain chainJoin = Chain.Companion.create().map(new ALambdaS35S0600000_11(objectRef, (Ref.ObjectRef<ProcessType>) miniAppLaunchConfig, (MiniAppLaunchConfig) jSONObject, (JSONObject) schemaInfo, (SchemaInfo) bdpAppStatusListener, (BdpAppStatusListener) bdpStartUpParam, (BdpStartUpParam) 2)).join(new ALambdaS71S0500000_11(bdpStartUpParam, (BdpStartUpParam) objectRef, (Ref.ObjectRef<ProcessType>) schemaInfo, (SchemaInfo) miniAppLaunchConfig, (MiniAppLaunchConfig) bdpAppStatusListener, (BdpAppStatusListener) 10));
            final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(bdpStartUpParam, bdpAppStatusListener, 118);
            chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager$openMiniGameView$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow) {
                    Function2 function2 = aLambdaS587S0200000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).start();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean openUseInteractionSdk(final Context context, final SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, final BdpAppStatusListener bdpAppStatusListener, long j) {
        T tLIZIZ;
        if (!InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
            return false;
        }
        Object obj = MiniGameLaunchInfoPool.LIZ;
        MiniGameLaunchInfoPool.LIZLLL(ProcessType.Host, miniAppLaunchConfig, schemaInfo);
        MiniAppStatusListenerManager.INSTANCE.monitorAppStatusListener(schemaInfo.getAppId(), bdpAppStatusListener);
        final BdpStartUpParam startUpParam = miniAppLaunchConfig.getStartUpParam();
        if (startUpParam == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#openUseInteractionSdk routeId=");
        sb.append(startUpParam.getRouteId());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" context=");
        sb2.append(context);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" launchId=");
        sb3.append(schemaInfo.getAppId());
        sb3.append(" launchConfig=");
        sb3.append(miniAppLaunchConfig);
        BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        if (context instanceof Activity) {
            tLIZIZ = context;
        } else {
            tLIZIZ = C486280IvP.LIZIZ();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = context;
        if (tLIZIZ != 0) {
            objectRef.element = tLIZIZ;
        }
        final C484670Iso orCreateAppContext = InteractionAppContext.INSTANCE.getOrCreateAppContext(schemaInfo, schemaInfo.getAppId());
        InteractionAppWrapper interactionAppWrapper = InteractionAppWrapper.INSTANCE;
        Context applicationContext = ((Context) objectRef.element).getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        interactionAppWrapper.init((Application) applicationContext, null);
        orCreateAppContext.setSchemaInfo(schemaInfo);
        String startMode = startUpParam.getStartMode();
        Intrinsics.checkNotNullExpressionValue(startMode, "startUpParam.startMode");
        reportEntranceClick(schemaInfo, true, startMode);
        MiniAppPkgCleaner.clearCacheWhenAppLaunch(context, schemaInfo.getAppId());
        startUpParam.resetStartActivityTime();
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        String routeId = startUpParam.getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        String startMode2 = startUpParam.getStartMode();
        Intrinsics.checkNotNullExpressionValue(startMode2, "startUpParam.startMode");
        bdpPageTimelineService.openActivity(routeId, startMode2, BdpRouteType.ColdBoot.INSTANCE, j, null);
        final JSONObject query = schemaInfo.getQuery();
        if (query == null) {
            query = new JSONObject();
        }
        InteractionMetaController.INSTANCE.requestMeta(schemaInfo.toSchema(), new IInteractionGameAppInfoRequestListener<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent>() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager.openUseInteractionSdk.1
            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void requestAppInfoFail(ErrorCodeEvent code) {
                Intrinsics.checkNotNullParameter(code, "code");
                MiniGameStartUpManager.INSTANCE.uploadOpenMiniAppError(new Exception("open interaction sdk error because request meta fail"), schemaInfo);
                C481550Inm.LIZ(context, ErrorCode.MAIN.START_MINI_APP_ERROR.getCode());
            }

            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void requestAppInfoSuccess(MiniAppMetaInfo metaInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                if (TextUtils.isEmpty(metaInfo.getInteractionSchema())) {
                    MiniGameStartUpManager.INSTANCE.uploadOpenMiniAppError(new Exception("open interaction sdk error because has not url"), schemaInfo);
                    C481550Inm.LIZ(context, ErrorCode.MAIN.START_MINI_APP_ERROR.getCode());
                    return;
                }
                String interactionSchema = metaInfo.getInteractionSchema();
                if (interactionSchema != null) {
                    JSONObject jSONObject = query;
                    SchemaInfo schemaInfo2 = schemaInfo;
                    C484670Iso c484670Iso = orCreateAppContext;
                    Ref.ObjectRef<Context> objectRef2 = objectRef;
                    BdpStartUpParam bdpStartUpParam = startUpParam;
                    BdpAppStatusListener bdpAppStatusListener2 = bdpAppStatusListener;
                    jSONObject.putOpt("interactive_url", interactionSchema);
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaInfo2);
                    builder.query(jSONObject);
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild == null) {
                        return;
                    }
                    ((BdpInteractionSdkService) BdpManager.getInst().getService(BdpInteractionSdkService.class)).cacheInteractionLaunchInfo(metaInfo, schemaInfoBuild, null);
                    c484670Iso.setSchemaInfo(schemaInfoBuild);
                    c484670Iso.e.setMetaInfo(metaInfo);
                    InteractionAppWrapper interactionAppWrapper2 = InteractionAppWrapper.INSTANCE;
                    Context context2 = objectRef2.element;
                    Bundle extras = bdpStartUpParam.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    interactionAppWrapper2.open(context2, extras, schemaInfoBuild.toSchema());
                    if (bdpAppStatusListener2 != null) {
                        bdpAppStatusListener2.onAppCreate(new MiniAppInstance(schemaInfo2.getAppId(), schemaInfo2, bdpStartUpParam));
                        bdpAppStatusListener2.onLaunchFinish(0, "", null);
                    }
                    BdpPageTimelineService bdpPageTimelineService2 = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
                    String routeId2 = bdpStartUpParam.getRouteId();
                    Intrinsics.checkNotNullExpressionValue(routeId2, "startUpParam.routeId");
                    bdpPageTimelineService2.launchSuccess(routeId2);
                }
            }

            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void onAppInfoInvalid(MiniAppMetaInfo metaInfo, MetaInvalidEvent event) throws JSONException {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                Intrinsics.checkNotNullParameter(event, "event");
                if (TextUtils.isEmpty(metaInfo.getInteractionSchema())) {
                    MiniGameStartUpManager miniGameStartUpManager = MiniGameStartUpManager.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("open interaction sdk error because url is null both meta inValid ");
                    sb4.append(event);
                    miniGameStartUpManager.uploadOpenMiniAppError(new Exception(StringBuilderCache.release(sb4)), schemaInfo);
                    C481550Inm.LIZ(context, ErrorCode.MAIN.START_MINI_APP_ERROR.getCode());
                    return;
                }
                String interactionSchema = metaInfo.getInteractionSchema();
                if (interactionSchema != null) {
                    JSONObject jSONObject = query;
                    SchemaInfo schemaInfo2 = schemaInfo;
                    C484670Iso c484670Iso = orCreateAppContext;
                    Ref.ObjectRef<Context> objectRef2 = objectRef;
                    BdpStartUpParam bdpStartUpParam = startUpParam;
                    BdpAppStatusListener bdpAppStatusListener2 = bdpAppStatusListener;
                    jSONObject.putOpt("interactive_url", interactionSchema);
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaInfo2);
                    builder.query(jSONObject);
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild == null) {
                        return;
                    }
                    ((BdpInteractionSdkService) BdpManager.getInst().getService(BdpInteractionSdkService.class)).cacheInteractionLaunchInfo(metaInfo, schemaInfoBuild, event);
                    c484670Iso.setSchemaInfo(schemaInfoBuild);
                    c484670Iso.e.setMetaInfo(metaInfo);
                    InteractionAppWrapper interactionAppWrapper2 = InteractionAppWrapper.INSTANCE;
                    Context context2 = objectRef2.element;
                    Bundle extras = bdpStartUpParam.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    interactionAppWrapper2.open(context2, extras, schemaInfoBuild.toSchema());
                    if (bdpAppStatusListener2 != null) {
                        bdpAppStatusListener2.onLaunchFinish(0, "", null);
                    }
                }
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkLaunchInfoStatusAndStart(Context context, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, BdpAppStatusListener bdpAppStatusListener, long j) {
        boolean z;
        BdpRouteType bdpRouteType;
        MiniAppStatusListenerManager.INSTANCE.monitorAppStatusListener(schemaInfo.getAppId(), bdpAppStatusListener);
        BdpStartUpParam startUpParam = miniAppLaunchConfig.getStartUpParam();
        if (startUpParam == null) {
            return;
        }
        LaunchStatus launchStatusCurStatus = launchInfo.curStatus();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#checkLaunchInfoStatusAndStart routeId=");
        sb.append(startUpParam.getRouteId());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" startMode=");
        sb2.append(launchInfo.getProcessType());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("launchId=");
        sb3.append(schemaInfo.getAppId());
        sb3.append(" launchInfo=[index=");
        sb3.append(launchInfo.getIndex());
        sb3.append(",status=");
        sb3.append(launchStatusCurStatus.name);
        sb3.append(']');
        BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        if (launchStatusCurStatus.compareTo(LaunchStatus.Env.INSTANCE) < 0) {
            z = true;
        } else {
            z = false;
        }
        String startMode = startUpParam.getStartMode();
        Intrinsics.checkNotNullExpressionValue(startMode, "startUpParam.startMode");
        reportEntranceClick(schemaInfo, z, startMode);
        C491500J9d.LIZ();
        MiniAppPkgCleaner.clearCacheWhenAppLaunch(context, schemaInfo.getAppId());
        if (z) {
            bdpRouteType = BdpRouteType.ColdBoot.INSTANCE;
        } else {
            bdpRouteType = BdpRouteType.WarmBoot.INSTANCE;
        }
        startUpParam.resetStartActivityTime();
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        String routeId = startUpParam.getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        String startMode2 = startUpParam.getStartMode();
        Intrinsics.checkNotNullExpressionValue(startMode2, "startUpParam.startMode");
        bdpPageTimelineService.openActivity(routeId, startMode2, bdpRouteType, j, null);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("launch_lock_");
        sb4.append(schemaInfo.getAppId());
        String strRelease = StringBuilderCache.release(sb4);
        boolean zIsFoldDevice = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).isFoldDevice();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(strRelease);
        MultiOptional2 multiOptional2AppendJoin = chainCreate.asMulti().append(new ALambdaS587S0200000_11(context, schemaInfo, 114)).appendJoin(new ALambdaS587S0200000_11(schemaInfo, context, 115));
        ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(schemaInfo, 242);
        multiOptional2AppendJoin.getClass();
        MultiOptional4<Object, Object, Object, Object, N4> multiOptional4AppendJoin = new C472790IZe(multiOptional2AppendJoin, aLambdaS948S0100000_11, multiOptional2AppendJoin.LIZ, multiOptional2AppendJoin.LIZIZ).appendJoin(new ALambdaS0S0420000_11(z, schemaInfo, miniAppLaunchConfig, launchInfo, zIsFoldDevice, bdpAppStatusListener, 0));
        ALambdaS0S0520000_11 aLambdaS0S0520000_11 = new ALambdaS0S0520000_11(miniAppLaunchConfig, context, schemaInfo, launchInfo, startUpParam, z, zIsFoldDevice, 0);
        multiOptional4AppendJoin.getClass();
        final MultiOptional4$appendJoin$1 multiOptional4$appendJoin$1 = new MultiOptional4$appendJoin$1(multiOptional4AppendJoin, aLambdaS0S0520000_11, multiOptional4AppendJoin.LIZ, multiOptional4AppendJoin.LIZIZ);
        final ALambdaS948S0100000_11 aLambdaS948S0100000_112 = new ALambdaS948S0100000_11(schemaInfo, 243);
        final Chain<T> chain = multiOptional4$appendJoin$1.LIZ;
        final boolean z2 = multiOptional4$appendJoin$1.LIZIZ;
        Chain<R> chainLIZ = new MultiOptional6<Object, Object, Object, Object, Object, Object, Object>(chain, z2) { // from class: com.bytedance.bdp.appbase.chain.MultiOptional5$appendJoin$1
            @Override // com.bytedance.bdp.appbase.chain.MultiOptional6
            public final Chain<Object> LIZIZ(Object obj) {
                return multiOptional4$appendJoin$1.LIZIZ(obj);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional6
            public final Chain<Object> LIZJ(Object obj) {
                return multiOptional4$appendJoin$1.LIZJ(obj);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional6
            public final Chain<Object> LIZLLL(Object obj) {
                return multiOptional4$appendJoin$1.LIZLLL(obj);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional6
            public final Chain<Object> LJ(Object obj) {
                return multiOptional4$appendJoin$1.LJ(obj);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional6
            public final Chain<Object> LJFF(Object obj) {
                return multiOptional4$appendJoin$1.LJFF(obj);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional6
            public final Chain<Object> LJI(Object obj) {
                Chain chainSimple = Chain.Companion.simple(obj);
                multiOptional4$appendJoin$1.getClass();
                return chainSimple.join(new ALambdaS948S0100000_11((Function2) aLambdaS948S0100000_112, 218));
            }
        }.LIZ(new ALambdaS948S0100000_11(startUpParam, 244));
        chainLIZ.unlock(strRelease);
        final ALambdaS331S0300000_11 aLambdaS331S0300000_11 = new ALambdaS331S0300000_11(startUpParam, schemaInfo, context, 99);
        chainLIZ.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager$checkLaunchInfoStatusAndStart$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS331S0300000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppCreate(new MiniAppInstance(schemaInfo.getAppId(), schemaInfo, startUpParam));
            bdpAppStatusListener.onLaunchFinish(0, "", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkLaunchInfoStatusAndStartNew(Context context, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, BdpAppStatusListener bdpAppStatusListener, long j) {
        boolean z;
        BdpRouteType bdpRouteType;
        MiniAppStatusListenerManager.INSTANCE.monitorAppStatusListener(schemaInfo.getAppId(), bdpAppStatusListener);
        BdpStartUpParam startUpParam = miniAppLaunchConfig.getStartUpParam();
        if (startUpParam == null) {
            return;
        }
        LaunchStatus launchStatusCurStatus = launchInfo.curStatus();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#checkLaunchInfoStatusAndStartNew routeId=");
        sb.append(startUpParam.getRouteId());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" startMode=");
        sb2.append(launchInfo.getProcessType());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("launchId=");
        sb3.append(schemaInfo.getAppId());
        sb3.append(" launchInfo=[index=");
        sb3.append(launchInfo.getIndex());
        sb3.append(",status=");
        sb3.append(launchStatusCurStatus.name);
        sb3.append(']');
        BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        if (launchStatusCurStatus.compareTo(LaunchStatus.Env.INSTANCE) < 0) {
            z = true;
            bdpRouteType = BdpRouteType.ColdBoot.INSTANCE;
        } else {
            z = false;
            bdpRouteType = BdpRouteType.WarmBoot.INSTANCE;
        }
        startUpParam.resetStartActivityTime();
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        String routeId = startUpParam.getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        String startMode = startUpParam.getStartMode();
        Intrinsics.checkNotNullExpressionValue(startMode, "startUpParam.startMode");
        bdpPageTimelineService.openActivity(routeId, startMode, bdpRouteType, j, null);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("launch_lock_");
        sb4.append(schemaInfo.getAppId());
        String strRelease = StringBuilderCache.release(sb4);
        boolean zIsFoldDevice = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).isFoldDevice();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(strRelease);
        MultiOptional2 multiOptional2AppendJoin = chainCreate.asMulti().append(new ALambdaS587S0200000_11(context, schemaInfo, 116)).appendJoin(new ALambdaS587S0200000_11(schemaInfo, context, 117));
        ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(schemaInfo, 245);
        multiOptional2AppendJoin.getClass();
        MultiOptional4<Object, Object, Object, Object, N4> multiOptional4AppendJoin = new C472790IZe(multiOptional2AppendJoin, aLambdaS948S0100000_11, multiOptional2AppendJoin.LIZ, multiOptional2AppendJoin.LIZIZ).appendJoin(new ALambdaS0S0420000_11(z, launchInfo, miniAppLaunchConfig, schemaInfo, zIsFoldDevice, bdpAppStatusListener, 1));
        ALambdaS0S0520000_11 aLambdaS0S0520000_11 = new ALambdaS0S0520000_11(miniAppLaunchConfig, launchInfo, context, schemaInfo, startUpParam, z, zIsFoldDevice, 1);
        multiOptional4AppendJoin.getClass();
        Chain<R> chainLIZ = new MultiOptional4$appendJoin$1(multiOptional4AppendJoin, aLambdaS0S0520000_11, multiOptional4AppendJoin.LIZ, multiOptional4AppendJoin.LIZIZ).LIZ(new ALambdaS948S0100000_11(startUpParam, 246));
        chainLIZ.unlock(strRelease);
        final ALambdaS172S0400000_11 aLambdaS172S0400000_11 = new ALambdaS172S0400000_11(startUpParam, context, schemaInfo, bdpAppStatusListener, 20);
        chainLIZ.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager$checkLaunchInfoStatusAndStartNew$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS172S0400000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppCreate(new MiniAppInstance(schemaInfo.getAppId(), schemaInfo, startUpParam));
            bdpAppStatusListener.onLaunchFinish(0, "", null);
        }
    }

    public final Chain<Unit> startActivity(final Context context, final SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, final BdpStartUpParam bdpStartUpParam, final boolean z, boolean z2, final boolean z3) {
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.head();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onMain();
        chainCreate.runOnTask(builder);
        return chainCreate.map(new ALambdaS0S0420000_11(schemaInfo, miniAppLaunchConfig, launchInfo, context, z2, z, 2)).map(new Function2<Flow, Unit, Unit>() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager.startActivity.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Unit unit) {
                int iIntValue;
                Flow map = flow;
                Unit it = unit;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                if (z3) {
                    MiniGameStartUpManager.INSTANCE.afterLaunch(context, schemaInfo, z, bdpStartUpParam);
                } else {
                    Context context2 = context;
                    if (((Boolean) MiniGameNextProcessOptAB.LIZ.getValue()).booleanValue()) {
                        iIntValue = ((Number) MiniGameNextProcessOptAB.LIZLLL.getValue()).intValue();
                    } else {
                        iIntValue = 12000;
                    }
                    MiniGameLaunchInfoPool.LJIILLIIL(context2, iIntValue, PreloadEntryType.StartNextContext.INSTANCE);
                    BdpLogger.i("MiniGameStartUpManager", "miniapp startActivity with preload process...");
                    MiniGameUserDirTransferManager.LIZJ(context);
                    WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
                    Context context3 = context;
                    webGLUserDirTransferManager.getClass();
                    WebGLUserDirTransferManager.LJ(context3);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
