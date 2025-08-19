package com.tt.miniapp.business.launch;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.tt.SafeBundle;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchAppServiceImpl extends LaunchAppService {
    public final String TAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchAppServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "LaunchAppServiceImpl";
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService
    public void navigateBackMiniApp(JSONObject jSONObject, final LaunchAppService.NavigateMiniAppCallback navigateMiniAppCallback) {
        Intrinsics.checkNotNullParameter(navigateMiniAppCallback, "navigateMiniAppCallback");
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (!TextUtils.equals("in_mp", appInfo.getLaunchFrom())) {
            navigateMiniAppCallback.onNavigateFail(1);
            return;
        }
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("appId", appInfo.getAppId());
        Object obj = jSONObject;
        if (jSONObject == null) {
            obj = "";
        }
        sandboxJsonObject.put("extraData", obj);
        InnerHostProcessBridge.backApp(appInfo.getAppId(), sandboxJsonObject.toString(), true, ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle(), false, true, new IpcBaseCallback<Boolean>() { // from class: com.tt.miniapp.business.launch.LaunchAppServiceImpl.navigateBackMiniApp.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                if (i == 100 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    ((LaunchScheduler) LaunchAppServiceImpl.this.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100);
                    navigateMiniAppCallback.onNavigateSuccess();
                } else {
                    navigateMiniAppCallback.onNavigateInternalError("client trigger navigateBack Fail");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService
    public void restartApp(boolean z, String restartReason) {
        Intrinsics.checkNotNullParameter(restartReason, "restartReason");
        if (getAppContext().getCurrentActivity() instanceof MiniAppBaseContainerActivity) {
            restartAppNew(z, restartReason);
            return;
        }
        BdpLogger.i(this.TAG, "restartApp", Boolean.valueOf(z));
        ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).setExitReason(ExitReason.RESTART, restartReason);
        if (z) {
            Application applicationContext = getAppContext().getApplicationContext();
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            MiniAppMetaLoader.loadUsableLocalMeta(applicationContext, appId, TriggerType.normal).map(new ALambdaS948S0100000_11(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)).start();
        }
        BdpPool.runOnMain(new ALambdaS187S1100000_11(this, restartReason, 22));
        LaunchScheduler launchScheduler = (LaunchScheduler) getAppContext().getService(LaunchScheduler.class);
        final SchemaInfo schemaInfoBuild = null;
        if (Intrinsics.areEqual(launchScheduler.getStartMode(), "host")) {
            SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo != null) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(schemeInfo);
                builder.customField("bdp_launch_type", "restart");
                schemaInfoBuild = builder.build();
            }
            AppContextManager.finishAppContext(getAppContext(), CameraPositionSearchWaitTime.DEFAULT);
            final String startMode = launchScheduler.getStartMode();
            BdpPool.postMain(1000L, new Runnable() { // from class: com.tt.miniapp.business.launch.LaunchAppServiceImpl.restartApp.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (schemaInfoBuild != null) {
                        BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
                        bdpStartUpParam.setStartMode(startMode);
                        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(schemaInfoBuild.toSchema(), bdpStartUpParam, null);
                    }
                }
            });
            return;
        }
        AppContextManager.finishAppContext(getAppContext(), CameraPositionSearchWaitTime.DEFAULT);
        Application applicationContext2 = getAppContext().getApplicationContext();
        IAppInfo appInfo = getAppContext().getAppInfo();
        BdpTask.Builder builder2 = new BdpTask.Builder();
        builder2.runnable(new ALambdaS285S0300000_11(applicationContext2, appInfo, launchScheduler, 42));
        builder2.delayed(1000L, TimeUnit.MILLISECONDS);
        builder2.taskType(BdpTask.TaskType.CPU);
        builder2.lifecycleOnlyDestroy(null);
        builder2.start();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService
    public void restartAppNew(boolean z, String restartReason) {
        Intrinsics.checkNotNullParameter(restartReason, "restartReason");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#restartAppNew miniapp, asyncUpdate=");
        sb.append(z);
        sb.append(", reason=");
        sb.append(restartReason);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        ExitReasonService exitReasonService = (ExitReasonService) getAppContext().getService(ExitReasonService.class);
        ExitReason exitReason = ExitReason.RESTART;
        exitReasonService.setExitReason(exitReason, restartReason);
        if (z) {
            Application applicationContext = getAppContext().getApplicationContext();
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            MiniAppMetaLoader.loadUsableLocalMeta(applicationContext, appId, TriggerType.normal).map(new ALambdaS948S0100000_11(this, 515)).start();
        }
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(schemeInfo);
        builder.customField("bdp_launch_type", "restart");
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            return;
        }
        SafeBundle launchBundleData = ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getLaunchBundleData();
        Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type com.tt.miniapp.container.MiniAppBaseContainerActivity");
        MiniAppBaseContainerActivity miniAppBaseContainerActivity = (MiniAppBaseContainerActivity) currentActivity;
        BdpPool.runOnMain(new ALambdaS187S1100000_11(this, restartReason, 23));
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(5, exitReason, restartReason);
        miniAppBaseContainerActivity.unbindContextAndRest();
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).setDestroyDelayTime(0L);
        AppContextManager.finishAppContext(getAppContext(), 5);
        BdpPool.runOnMain(new ALambdaS285S0300000_11(miniAppBaseContainerActivity, schemaInfoBuild, launchBundleData, 43));
    }
}
