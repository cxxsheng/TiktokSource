package com.bytedance.minigame.merge.app.miniapp.core.launch;

import X.C0IX0;
import X.C482810Ipo;
import X.C482950Iq2;
import X.C489060Izt;
import X.C491400J8t;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.core.BdpApp;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.startupmode.AppStartUpModeConfig;
import com.bytedance.minigame.merge.app.miniapp.core.MiniAppIpc;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.GamePkgPreloadHandler;
import com.minigame.merge.miniapp.base.file.transfer.MiniGameUserDirTransferManager;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.tt.miniapp.settings.data.MiniGameSettings;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.entity.DisableStateEntity;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameNew implements BdpApp {
    public final String TAG = "MiniGameNew";

    public final void checkMainProcess() {
        if (ProcessUtils.isMainProcess(HostAppInfoUtil.getHostApplication())) {
        } else {
            throw new RuntimeException("this method should be called in main process");
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public int[] getBdpAppTechTypes() {
        if (!C482810Ipo.LJI()) {
            return new int[]{-1};
        }
        if (C482810Ipo.LIZLLL()) {
            return new int[]{2, 7, 17, 30};
        }
        return new int[]{2, 17, 30};
    }

    public final void checkSchemaValid(Context context, String str) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO(6000L);
        chainCreate.map(new ALambdaS230S1100000_11(context, str, 60)).start();
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public void open(final String schema, final BdpStartUpParam startUpParam, final BdpAppStatusListener bdpAppStatusListener) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        BdpPool.directRun("MiniGameNew Open", new Callable() { // from class: com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameNew.open.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                BdpLogger.i(MiniGameNew.this.TAG, "minigame open inner");
                MiniGameNew.this.checkMainProcess();
                Application application = HostAppInfoUtil.getHostApplication();
                String routeId = startUpParam.getRouteId();
                Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
                JSONObject jSONObjectSdkInitFromOpen = MiniGamePreload.sdkInitFromOpen();
                Object obj5 = null;
                if (jSONObjectSdkInitFromOpen != null) {
                    BdpLogger.e(MiniGameNew.this.TAG, "miniapp init failed");
                    BdpAppStatusListener bdpAppStatusListener2 = bdpAppStatusListener;
                    if (bdpAppStatusListener2 != null) {
                        bdpAppStatusListener2.onLaunchFinish(ErrorCode.MAIN.SDK_INIT_ERROR.getMonitorStatus(), "minigame init failed", null);
                    }
                    ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, BdpLoadFailedType.OtherFailed.INSTANCE, "minigame init failed", jSONObjectSdkInitFromOpen);
                }
                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
                if (schemaInfo == null) {
                    BdpLogger.e(MiniGameNew.this.TAG, "schemaInfo is null");
                    BdpAppStatusListener bdpAppStatusListener3 = bdpAppStatusListener;
                    if (bdpAppStatusListener3 != null) {
                        bdpAppStatusListener3.onLaunchFinish(ErrorCode.MAIN.SCHEME_NULL_ERROR.getMonitorStatus(), "schemaInfo is null", null);
                    }
                    BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
                    BdpLoadFailedType.OtherFailed otherFailed = BdpLoadFailedType.OtherFailed.INSTANCE;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String code = ErrorCode.MAIN.SCHEME_NULL_ERROR.getCode();
                        Intrinsics.checkNotNullExpressionValue(code, "SCHEME_NULL_ERROR.code");
                        jSONObject.put("error_code", Integer.parseInt(code));
                        Result.m1866constructorimpl(jSONObject);
                        obj4 = jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.co.lau.MiniGameNew$open$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj4 = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(obj4)) {
                        obj5 = obj4;
                    }
                    bdpPageTimelineService.loadFailed(routeId, otherFailed, "schemaInfo is null", (JSONObject) obj5);
                    return;
                }
                if (!schemaInfo.isGame()) {
                    BdpLogger.e(MiniGameNew.this.TAG, "schemaInfo is not game");
                    BdpAppStatusListener bdpAppStatusListener4 = bdpAppStatusListener;
                    if (bdpAppStatusListener4 != null) {
                        bdpAppStatusListener4.onLaunchFinish(ErrorCode.MAIN.SCHEME_NOT_MATCH.getMonitorStatus(), "schemaInfo is not game", null);
                    }
                    BdpPageTimelineService bdpPageTimelineService2 = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
                    BdpLoadFailedType.OtherFailed otherFailed2 = BdpLoadFailedType.OtherFailed.INSTANCE;
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        String code2 = ErrorCode.MAIN.SCHEME_NOT_MATCH.getCode();
                        Intrinsics.checkNotNullExpressionValue(code2, "SCHEME_NOT_MATCH.code");
                        jSONObject2.put("error_code", Integer.parseInt(code2));
                        Result.m1866constructorimpl(jSONObject2);
                        obj3 = jSONObject2;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.mi.me.ap.m.co.lau.MiniGameNew$open$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                        obj3 = objCreateFailure2;
                    }
                    if (!Result.m1872isFailureimpl(obj3)) {
                        obj5 = obj3;
                    }
                    bdpPageTimelineService2.loadFailed(routeId, otherFailed2, "schemaInfo is not game", (JSONObject) obj5);
                    return;
                }
                if (TextUtils.isEmpty(schemaInfo.getAppId())) {
                    BdpLogger.e(MiniGameNew.this.TAG, "scheme is not ok, appId is null");
                    C482950Iq2.LIZLLL(schemaInfo, null, null, null, null, 0L, "fail", "app_id is empty");
                    BdpAppStatusListener bdpAppStatusListener5 = bdpAppStatusListener;
                    if (bdpAppStatusListener5 != null) {
                        bdpAppStatusListener5.onLaunchFinish(ErrorCode.MAIN.SCHEME_APPID_NULL.getMonitorStatus(), "app_id is empty", null);
                    }
                    BdpPageTimelineService bdpPageTimelineService3 = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
                    BdpLoadFailedType.OtherFailed otherFailed3 = BdpLoadFailedType.OtherFailed.INSTANCE;
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        String code3 = ErrorCode.MAIN.SCHEME_APPID_NULL.getCode();
                        Intrinsics.checkNotNullExpressionValue(code3, "SCHEME_APPID_NULL.code");
                        jSONObject3.put("error_code", Integer.parseInt(code3));
                        Result.m1866constructorimpl(jSONObject3);
                        obj2 = jSONObject3;
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.mi.me.ap.m.co.lau.MiniGameNew$open$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure3 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure3);
                        obj2 = objCreateFailure3;
                    }
                    if (!Result.m1872isFailureimpl(obj2)) {
                        obj5 = obj2;
                    }
                    bdpPageTimelineService3.loadFailed(routeId, otherFailed3, "app_id is empty", (JSONObject) obj5);
                    return;
                }
                C489060Izt c489060IztLIZIZ = C489060Izt.LIZIZ();
                int techType = schemaInfo.getTechType();
                c489060IztLIZIZ.getClass();
                DisableStateEntity disableStateEntityLIZ = C489060Izt.LIZ(techType);
                if (disableStateEntityLIZ != null) {
                    BdpLogger.e(MiniGameNew.this.TAG, "appbrand Disable:", disableStateEntityLIZ.getHintMessage(), disableStateEntityLIZ.getHintUrl());
                    if (!((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(application, schema)) {
                        C491400J8t.LIZIZ(application, disableStateEntityLIZ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("disable: ");
                    sb.append(disableStateEntityLIZ.getHintMessage());
                    C482950Iq2.LIZLLL(schemaInfo, null, null, null, null, 0L, "fail", StringBuilderCache.release(sb));
                    MiniGameSettings.INSTANCE.updateSettings(false, "miniapp_disable", false, 0L);
                    BdpPageTimelineService bdpPageTimelineService4 = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
                    BdpLoadFailedType.DisableSchema disableSchema = BdpLoadFailedType.DisableSchema.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("appbrand disable:");
                    sb2.append(disableStateEntityLIZ.getHintMessage());
                    String strRelease = StringBuilderCache.release(sb2);
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        String code4 = ErrorCode.MAIN.DEVICE_BLACK_LIST.getCode();
                        Intrinsics.checkNotNullExpressionValue(code4, "DEVICE_BLACK_LIST.code");
                        jSONObject4.put("error_code", Integer.parseInt(code4));
                        Result.m1866constructorimpl(jSONObject4);
                        obj = jSONObject4;
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.mi.me.ap.m.co.lau.MiniGameNew$open$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure4 = ResultKt.createFailure(th4);
                        Result.m1866constructorimpl(objCreateFailure4);
                        obj = objCreateFailure4;
                    }
                    boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                    Object obj6 = obj;
                    if (zM1872isFailureimpl) {
                        obj6 = null;
                    }
                    bdpPageTimelineService4.loadFailed(routeId, disableSchema, strRelease, (JSONObject) obj6);
                    return;
                }
                C0IX0 c0ix0 = C0IX0.LIZ;
                Intrinsics.checkNotNullExpressionValue(application, "application");
                SchemaInfo schemaInfoLIZ = c0ix0.LIZ(application, schemaInfo);
                String startUpProcessMode = StartUpModeHelper.INSTANCE.getStartUpProcessMode(startUpParam, schemaInfoLIZ);
                startUpParam.setStartMode(startUpProcessMode);
                if (Intrinsics.areEqual(startUpProcessMode, "child_shared")) {
                    MiniAppIpc.INSTANCE.init(true, application);
                }
                MiniGameStartUpManager.INSTANCE.open(schemaInfoLIZ, startUpParam, bdpAppStatusListener, 0L);
                MiniGameNew.this.checkSchemaValid(application, schema);
            }
        });
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public void preload(BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> extraParams, BdpAppPreloadListener bdpAppPreloadListener) {
        String appId;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        boolean z = true;
        boolean z2 = false;
        BdpLogger.e(this.TAG, "minigame preload inner");
        checkMainProcess();
        PreloadEntryType.PreloadApp preloadApp = PreloadEntryType.PreloadApp.INSTANCE;
        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(preloadApp);
        boolean zIsBaseInited = MiniGameBaseIniter.isBaseInited();
        JSONObject jSONObjectSdkInitFromPreload = MiniGamePreload.sdkInitFromPreload(preloadApp, strCreatePreloadId);
        if (jSONObjectSdkInitFromPreload != null) {
            if (bdpAppPreloadEntity != null) {
                String appId2 = bdpAppPreloadEntity.getAppId();
                Intrinsics.checkNotNullExpressionValue(appId2, "it.appId");
                PreloadRecordUtil.setCancelReason(appId2, "baseInit_error");
            }
            BdpLogger.e(this.TAG, "doAppPreload init failed");
            if (bdpAppPreloadListener != null) {
                bdpAppPreloadListener.onPreloadFinish(-1, "sdk init error", jSONObjectSdkInitFromPreload);
                return;
            }
            return;
        }
        List listSingletonList = null;
        if (!zIsBaseInited) {
            if (bdpAppPreloadEntity == null || (appId = bdpAppPreloadEntity.getAppId()) == null) {
                appId = "";
            }
            PreloadRecordUtil.triggerSourcesPreload(appId, PreloadRecordUtil.PreloadSources.MainInit);
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (bdpAppPreloadEntity != null) {
            C0IX0 c0ix0 = C0IX0.LIZ;
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
            SchemaInfo schemaInfo = bdpAppPreloadEntity.getSchemaInfo();
            Intrinsics.checkNotNullExpressionValue(schemaInfo, "entity.schemaInfo");
            SchemaInfo schemaInfoLIZ = c0ix0.LIZ(hostApplication, schemaInfo);
            BdpAppPreloadEntity bdpAppPreloadEntity2 = new BdpAppPreloadEntity(schemaInfoLIZ, bdpAppPreloadEntity.getOriginDownloadPriority());
            if (bdpAppPreloadEntity.getAppType() == 7) {
                z2 = true;
            } else {
                z2 = false;
            }
            listSingletonList = Collections.singletonList(bdpAppPreloadEntity2);
            AppStartUpModeConfig startUpConfigByBySchema = StartUpModeHelper.INSTANCE.getStartUpConfigByBySchema(schemaInfoLIZ);
            if (Intrinsics.areEqual("host", startUpConfigByBySchema.processMode)) {
                if (startUpConfigByBySchema.preload) {
                    booleanRef.element = true;
                }
                z = false;
            }
        }
        boolean z3 = booleanRef.element;
        BdpPreloadTimelineUtil.preloadModeConfig(strCreatePreloadId, z3, z3);
        if (z) {
            BdpPool.runOnAsyncIfMain(new ALambdaS81S1300000_11(bdpAppPreloadEntity, preloadApp, booleanRef, strCreatePreloadId, 0));
        } else if (booleanRef.element) {
            AppContextManager.preloadContext(MiniGameContextCreator.Companion.getInstance(), strCreatePreloadId, preloadApp.name, null);
        }
        GamePkgPreloadHandler.LIZ(listSingletonList, ExtraParams.Companion.create(extraParams), z2, bdpAppPreloadListener);
        Application hostApplication2 = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication2, "getHostApplication()");
        MiniGameUserDirTransferManager.LIZJ(hostApplication2);
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        Application hostApplication3 = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication3, "getHostApplication()");
        webGLUserDirTransferManager.getClass();
        WebGLUserDirTransferManager.LJ(hostApplication3);
    }
}
