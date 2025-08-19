package com.ss.android.ugc.aweme.minigame.merge.views;

import X.C483820IrR;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.settings.util.SettingsUtil;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpHostMiniGameViewServiceImpl implements IBdpHostMiniGameViewService {
    public final String a = "BdpHostMiniGameViewServiceImpl";

    @Override // com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService
    public final void launchMiniGameView(Context context, String str, final BdpAppContainer gameContainer, String str2, String str3, final BdpAppStatusListener appStatusListener) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameContainer, "gameContainer");
        Intrinsics.checkNotNullParameter(appStatusListener, "appStatusListener");
        if (ProcessUtil.isMainProcess(context)) {
            BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
            bdpStartUpParam.setStartMode("host");
            bdpStartUpParam.setPluginName("miniapp_plugin");
            bdpStartUpParam.setPluginInstallContext(context);
            bdpStartUpParam.setAppContainer(gameContainer);
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("from", str2);
                jSONObject.put("start_process", "host");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.BdpHostMiniGameViewServiceImpl", "launchMiniGameView", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                appStatusListener.onLaunchFinish(-1, message, null);
            }
            bundle.putString("mini_game_view_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            bdpStartUpParam.setExtras(bundle);
            ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str, bdpStartUpParam, appStatusListener);
            return;
        }
        if (ProcessUtil.isMiniAppProcess(context)) {
            JSONObject hostJson = SettingsUtil.getHostJson("miniapp_process_enable_init_minigame");
            if (hostJson == null) {
                hostJson = new JSONObject();
            }
            if (!hostJson.optBoolean("enable", true)) {
                String code = ErrorCode.MAIN.SDK_INIT_ERROR.getCode();
                Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
                appStatusListener.onLaunchFinish(Integer.parseInt(code), "unable init minigame sdk in miniapp process", null);
                return;
            }
            BdpPool.execute(BdpTask.TaskType.CPU, AFLambdaS307S0000000_11.get$arr$(440));
        }
        C483820IrR.LIZIZ().openMiniGameView(str, str2, str3, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.BdpHostMiniGameViewServiceImpl.launchMiniGameView.2
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str4, Bundle bundle2) {
                if (i == 100 && bundle2 != null) {
                    BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS131S0400000_11(BdpHostMiniGameViewServiceImpl.this, bundle2, gameContainer, appStatusListener, 12));
                    return;
                }
                BdpLogger.e(BdpHostMiniGameViewServiceImpl.this.a, "openMiniGameView in minigame/miniappX process failed, onResponse result is null");
                BdpAppStatusListener bdpAppStatusListener = appStatusListener;
                if (str4 == null) {
                    str4 = "";
                }
                bdpAppStatusListener.onLaunchFinish(i, str4, bundle2);
            }
        });
    }
}
