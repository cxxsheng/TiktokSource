package com.bytedance.bdp.app.interactgame.process.ipc.host;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractDebugLocalDataHelper;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.util.ChannelUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractHostProcessProviderImpl implements InteractHostProcessProvider {
    @Override // com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProvider
    public void backAppAsync(boolean z, String str, boolean z2, boolean z3, String str2, boolean z4, IpcBaseCallback<Boolean> ipcBaseCallback) {
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProvider
    public void onMiniAppLifeCycleChange(String miniAppLifecycle, String dataJsonStr) {
        Intrinsics.checkNotNullParameter(miniAppLifecycle, "miniAppLifecycle");
        Intrinsics.checkNotNullParameter(dataJsonStr, "dataJsonStr");
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProvider
    public void initLocalTestData() {
        if (!ChannelUtil.isLocalTest()) {
            return;
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init local data, process=");
        sb.append(ProcessUtil.getCurProcessName(hostApplication));
        BdpLogger.i("InteractHostProcessProviderImpl", StringBuilderCache.release(sb));
        InteractDebugLocalDataHelper interactDebugLocalDataHelper = InteractDebugLocalDataHelper.INSTANCE;
        Context applicationContext = hostApplication.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "hostApplication.applicationContext");
        interactDebugLocalDataHelper.getClass();
        InteractDebugLocalDataHelper.LIZIZ(applicationContext);
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProvider
    public void logEventV3(String str, String str2) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pro3.ip.hos.InteractHostProcessProviderImpl", "logEventV3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            jSONObject = null;
        }
        BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
        if (bdpEventService == null) {
            if (DebugUtil.DEBUG) {
                BdpLogger.d("InteractHostProcessProviderImpl", "logEventV3 failure eventService is null");
                return;
            }
            return;
        }
        bdpEventService.sendEventV3(str, jSONObject);
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProvider
    public void restartApp(final String str, final String str2, String str3) {
        if (DebugUtil.DEBUG) {
            BdpLogger.d("InteractHostProcessProviderImpl", "restartApp");
        }
        if ((str == null || str.length() == 0) && TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId = ");
            sb.append(str);
            DebugUtil.outputError("InteractHostProcessProviderImpl", "restartApp callData == null", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.execute(BdpTask.TaskType.OWN, new Runnable() { // from class: X.0Iox
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LaunchInfo launchInfoLIZLLL;
                String str4 = str;
                if (str4 != null && str4.length() != 0 && (launchInfoLIZLLL = InteractLaunchInfoPool.LIZLLL(str)) != null) {
                    launchInfoLIZLLL.forceRelease();
                }
                BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
                bdpStartUpParam.setStartMode("child_shared");
                ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str2, bdpStartUpParam, null);
            }
        });
    }

    @Override // com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProvider
    public void notifyLifecycle(String appId, String lifecycle, String componentClassName, int i, Bundle extraParam) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(componentClassName, "componentClassName");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).notifyLifecycle(appId, lifecycle, componentClassName, i, extraParam);
    }
}
