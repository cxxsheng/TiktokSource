package com.bytedance.bdp.app.interactgame.biz.launch;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge;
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
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractLaunchAppServiceImpl extends LaunchAppService {
    public final String a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getTAG() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractLaunchAppServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "LaunchAppServiceImpl";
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
        HostProcessBridge.LIZ(appInfo.getAppId(), sandboxJsonObject.toString(), true, false, true, new IpcBaseCallback<Boolean>() { // from class: com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchAppServiceImpl.navigateBackMiniApp.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                if (i == 100 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    ((InteractLaunchSchedulerService) InteractLaunchAppServiceImpl.this.getAppContext().getService(InteractLaunchSchedulerService.class)).tryFinishApp(100);
                    navigateMiniAppCallback.onNavigateSuccess();
                } else {
                    navigateMiniAppCallback.onNavigateInternalError("client trigger navigateBack Fail");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService
    public void restartApp(boolean z, String restartResaon) {
        Intrinsics.checkNotNullParameter(restartResaon, "restartResaon");
        BdpLogger.i(this.a, "restartApp", Boolean.valueOf(z));
        ExitReasonService exitReasonService = (ExitReasonService) getAppContext().getService(ExitReasonService.class);
        if (exitReasonService != null) {
            exitReasonService.setExitReason(ExitReason.RESTART, restartResaon);
        }
        if (z) {
            Application applicationContext = getAppContext().getApplicationContext();
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            MiniAppMetaLoader.loadUsableLocalMeta(applicationContext, appId, TriggerType.normal).map(new ALambdaS948S0100000_11(this, 43)).start();
        }
        final String mStartMode = ((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).getMStartMode();
        final SchemaInfo schemaInfoBuild = null;
        if (Intrinsics.areEqual(mStartMode, "host")) {
            SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo != null) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(schemeInfo);
                builder.customField("bdp_launch_type", "restart");
                schemaInfoBuild = builder.build();
            }
            AppContextManager.finishAppContext(getAppContext(), CameraPositionSearchWaitTime.DEFAULT);
            BdpPool.postMain(1000L, new Runnable() { // from class: X.0Iov
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (schemaInfoBuild != null) {
                        BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
                        bdpStartUpParam.setStartMode(mStartMode);
                        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(schemaInfoBuild.toSchema(), bdpStartUpParam, null);
                    }
                }
            });
            return;
        }
        AppContextManager.finishAppContext(getAppContext(), CameraPositionSearchWaitTime.DEFAULT);
        BdpTask.Builder builder2 = new BdpTask.Builder();
        builder2.runnable(new ALambdaS187S1100000_11(this, mStartMode, 2));
        builder2.delayed(1000L, TimeUnit.MILLISECONDS);
        builder2.taskType(BdpTask.TaskType.CPU);
        builder2.lifecycleOnlyDestroy(null);
        builder2.start();
    }
}
