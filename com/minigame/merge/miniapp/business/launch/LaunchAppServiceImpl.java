package com.minigame.merge.miniapp.business.launch;

import X.C483820IrR;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchAppServiceImpl extends LaunchAppService {
    public final String a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getTAG() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchAppServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "LaunchAppServiceImpl";
    }

    public final String getAutoRecordRestartSchemaInfo(String str, SchemaInfo schemaInfo) {
        if (schemaInfo == null) {
            return null;
        }
        if (((SwitchManager) getAppContext().getService(SwitchManager.class)).isInAutoRecordWhiteList()) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaInfo);
            if (Intrinsics.areEqual(str, "auto-record")) {
                builder.customField("auto_record", ((SwitchManager) getAppContext().getService(SwitchManager.class)).getAutoRecordSwitchState());
            } else {
                String customField = schemaInfo.getCustomField("auto_record");
                if (customField != null && customField.length() != 0) {
                    builder.removeCustomField("auto_record");
                }
            }
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild == null) {
                return null;
            }
            return schemaInfoBuild.toSchema();
        }
        return schemaInfo.toSchema();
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
        boolean zIsLaunchWithFloatStyle = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle();
        String appId = appInfo.getAppId();
        C483820IrR.LIZIZ().backApp(true, sandboxJsonObject.toString(), zIsLaunchWithFloatStyle, false, appId, true, new IpcBaseCallback<Boolean>() { // from class: com.minigame.merge.miniapp.business.launch.LaunchAppServiceImpl.navigateBackMiniApp.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                if (i == 100 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    ((LaunchScheduler) LaunchAppServiceImpl.this.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.API, "navigateBackMiniApp");
                    navigateMiniAppCallback.onNavigateSuccess();
                } else {
                    navigateMiniAppCallback.onNavigateInternalError("client trigger navigateBack Fail");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService
    public void restartAppNew(boolean z, String restartReason) {
        Intrinsics.checkNotNullParameter(restartReason, "restartReason");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#restartAppNew minigame, asyncUpdate=");
        sb.append(z);
        sb.append(", reason=");
        sb.append(restartReason);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (z) {
            Application applicationContext = getAppContext().getApplicationContext();
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            MiniAppMetaLoader.loadUsableLocalMeta(applicationContext, appId, TriggerType.normal).map(new ALambdaS948S0100000_11(this, 343)).start();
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
        BdpPool.runOnMain(new ALambdaS140S1200000_11(this, restartReason, schemaInfoBuild, 13));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c2, code lost:
    
        if (r0 != false) goto L28;
     */
    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void restartApp(boolean r7, final java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.launch.LaunchAppServiceImpl.restartApp(boolean, java.lang.String):void");
    }
}
