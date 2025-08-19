package com.tt.miniapp;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.MiniAppStartUpManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.core.BdpApp;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.backuppage.BackupPageActivity;
import com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapphost.BundleManager;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.entity.DisableStateEntity;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppNew implements BdpApp {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void finishAll() {
        Companion.finishAll();
    }

    public static final class Companion {
        @JvmStatic
        public final void finishAll() {
            if (MiniAppBaseInit.isBaseInited()) {
                MiniAppLaunchInfoPool.finishAllApp();
            } else {
                BdpLogger.w("MiniAppNew", " miniapp not init, ignore finish all miniapp!");
            }
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public int[] getBdpAppTechTypes() {
        return new int[]{0, 1, 6};
    }

    public final void checkProcess() {
        boolean zIsSaas;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        BdpSaasService bdpSaasService = (BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class);
        if (bdpSaasService != null) {
            zIsSaas = bdpSaasService.isSaas();
        } else {
            zIsSaas = false;
        }
        if (!ProcessUtil.isMainProcess(application) && !zIsSaas) {
            if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
                BdpLogger.e("MiniAppNew", "the method should be called in main process");
                return;
            }
            throw new RuntimeException("the method should be called in main process");
        }
    }

    public final void checkSchemaEnter(Context context, String str) {
        Throwable th = new Throwable();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayedMillis(6000L);
        builder.priority(BdpTask.Priority.V_LOW);
        builder.runnable(new ALambdaS140S1200000_11(th, context, str, 17));
        builder.start();
    }

    public final void dispatchAppStatusError(BdpAppStatusListener bdpAppStatusListener, int i, String str) {
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(i, str, null);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public void open(final String schema, final BdpStartUpParam startUpParam, final BdpAppStatusListener bdpAppStatusListener) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        BdpPool.directRun("MiniAppNew open", new Callable() { // from class: com.tt.miniapp.MiniAppNew.open.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                MiniAppNew.this.checkProcess();
                String routeId = startUpParam.getRouteId();
                Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
                JSONObject jSONObjectLaunchWithBaseInit = MiniAppPreload.launchWithBaseInit();
                if (jSONObjectLaunchWithBaseInit != null) {
                    BdpLogger.e("MiniAppNew", "miniapp init failed");
                    MiniAppNew miniAppNew = MiniAppNew.this;
                    BdpAppStatusListener bdpAppStatusListener2 = bdpAppStatusListener;
                    ErrorCode.MAIN main = ErrorCode.MAIN.SDK_INIT_ERROR;
                    miniAppNew.dispatchAppStatusError(bdpAppStatusListener2, main.getMonitorStatus(), "miniapp init failed");
                    ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, new ErrorCodeEvent(main, "miniapp init failed", null, jSONObjectLaunchWithBaseInit));
                }
                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
                if (schemaInfo == null) {
                    BdpLogger.e("MiniAppNew", "schemaInfo is null");
                    MiniAppNew miniAppNew2 = MiniAppNew.this;
                    BdpAppStatusListener bdpAppStatusListener3 = bdpAppStatusListener;
                    ErrorCode.MAIN main2 = ErrorCode.MAIN.SCHEME_NULL_ERROR;
                    miniAppNew2.dispatchAppStatusError(bdpAppStatusListener3, main2.getMonitorStatus(), "schemaInfo is null");
                    ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, new ErrorCodeEvent(main2, "schemaInfo is null", null, null));
                    return;
                }
                if (TextUtils.isEmpty(schemaInfo.getAppId())) {
                    BdpLogger.e("MiniAppNew", "scheme is not ok, appId is null");
                    EventHelper.mpInitResult(schemaInfo, null, null, null, null, 0L, "fail", "app_id is empty");
                    MiniAppNew miniAppNew3 = MiniAppNew.this;
                    BdpAppStatusListener bdpAppStatusListener4 = bdpAppStatusListener;
                    ErrorCode.MAIN main3 = ErrorCode.MAIN.SCHEME_APPID_NULL;
                    miniAppNew3.dispatchAppStatusError(bdpAppStatusListener4, main3.getMonitorStatus(), "app_id is empty");
                    ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, new ErrorCodeEvent(main3, "app_id is empty", null, null));
                    return;
                }
                Application application = BdpBaseApp.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
                DisableStateEntity disableStateEntityCheckMiniAppDisableStateNew = BundleManager.getInstance().checkMiniAppDisableStateNew(1);
                if (disableStateEntityCheckMiniAppDisableStateNew != null) {
                    BdpLogger.e("MiniAppNew", "miniapp Disable:", disableStateEntityCheckMiniAppDisableStateNew.getHintMessage(), disableStateEntityCheckMiniAppDisableStateNew.getHintUrl());
                    if (!((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(null, application, schema)) {
                        Intent intent = new Intent(application, (Class<?>) BackupPageActivity.class);
                        intent.putExtra("key_url", disableStateEntityCheckMiniAppDisableStateNew.getHintUrl());
                        intent.addFlags(268435456);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("disable: ");
                    sb.append(disableStateEntityCheckMiniAppDisableStateNew.getHintMessage());
                    EventHelper.mpInitResult(schemaInfo, null, null, null, null, 0L, "fail", StringBuilderCache.release(sb));
                    BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
                    ErrorCode.MAIN main4 = ErrorCode.MAIN.DEVICE_BLACK_LIST;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("appbrand disable:");
                    sb2.append(disableStateEntityCheckMiniAppDisableStateNew.getHintMessage());
                    bdpPageTimelineService.loadFailed(routeId, new ErrorCodeEvent(main4, StringBuilderCache.release(sb2), null, null));
                    return;
                }
                if (schemaInfo.isLiveInteractTool() && !Intrinsics.areEqual(schemaInfo.getCustomField("origin_reference"), "native_live")) {
                    Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                    Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
                    ToastUtils.INSTANCE.showToast(hostApplication, "仅支持直播间内打开", 0);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("check reference fail, do not open ");
                    sb3.append(schemaInfo.getAppId());
                    BdpLogger.e("MiniAppNew", StringBuilderCache.release(sb3));
                    return;
                }
                MiniAppNew.this.doOpen(application, schemaInfo, startUpParam, bdpAppStatusListener);
                MiniAppNew.this.checkSchemaEnter(application, schema);
            }
        });
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public void preload(BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> params, BdpAppPreloadListener bdpAppPreloadListener) {
        SchemaInfo schemaInfo;
        String awemeId;
        Intrinsics.checkNotNullParameter(params, "params");
        checkProcess();
        ExtraParams extraParamsCreate = ExtraParams.Companion.create(params);
        extraParamsCreate.extraMap.remove("schema");
        PreloadDegradeStrategy.initStrategyInferValue(extraParamsCreate);
        BdpPreloadTimelineUtil bdpPreloadTimelineUtil = BdpPreloadTimelineUtil.INSTANCE;
        BdpPreloadTimelineUtil.LIZ.strategyInfer(extraParamsCreate.getPreloadId(), extraParamsCreate.isHighActiveness(), extraParamsCreate.isHighAvgLoad(), extraParamsCreate.isPythiaLowPerf());
        BdpAppStrategyService bdpAppStrategyService = (BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class);
        if (bdpAppPreloadEntity != null && (schemaInfo = bdpAppPreloadEntity.getSchemaInfo()) != null && (awemeId = schemaInfo.getAwemeId()) != null) {
            BdpPreloadTimelineUtil.ctrScore(extraParamsCreate.getPreloadId(), bdpAppStrategyService.getModelScore(BdpAppStrategyService.modelType.FEED_MP_CTR_PROB, awemeId), 0.0d);
        }
        doAppPreload(bdpAppPreloadEntity, extraParamsCreate, bdpAppPreloadListener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual("host", r6.processMode) != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void doAppPreload(com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity r10, com.bytedance.bdp.bdpbase.core.preload.ExtraParams r11, com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.MiniAppNew.doAppPreload(com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity, com.bytedance.bdp.bdpbase.core.preload.ExtraParams, com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener):void");
    }

    public final void doOpen(Context context, SchemaInfo schemaInfo, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener) {
        StartUpModeHelper.INSTANCE.getClass();
        String strLIZIZ = StartUpModeHelper.LIZIZ(bdpStartUpParam, schemaInfo, 3);
        bdpStartUpParam.setStartMode(strLIZIZ);
        MiniAppPreload.launchTryStartProcess(strLIZIZ, schemaInfo);
        if (Intrinsics.areEqual(strLIZIZ, "child_shared") && !MiniAppLaunchInfoPool.getAppXProcessMonitor().isConnected()) {
            WebImageCachePool.requestLcpImage(schemaInfo, false);
        }
        MiniAppLocalCacheManager.updateAppUsedTimeStamp(context, schemaInfo.getAppId());
        MiniAppStartUpManager.LIZ(schemaInfo, bdpStartUpParam, bdpAppStatusListener);
        MiniAppCloudSync.LJFF(schemaInfo);
    }
}
