package com.tt.miniapp.process.manager;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.TechType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.ILaunchPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.process.manager.base.ProcessType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppLaunchPoolImpl implements ILaunchPool {
    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public void finishAllApp() {
        MiniAppLaunchInfoPool.finishAllApp();
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public boolean hasSubProcessExist() {
        return MiniAppLaunchInfoPool.getAppXProcessMonitor().isProcessExist();
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public Integer[] supportTechType() {
        return new Integer[]{Integer.valueOf(TechType.MINI_APP.toInt())};
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public void finishAllAppAndKillProcess() throws InterruptedException {
        int pidFromProcessName;
        MiniAppLaunchInfoPool.finishAllApp();
        if (hasSubProcessExist() && (pidFromProcessName = ProcessUtil.getPidFromProcessName(ProcessManager.getApplication(), MiniAppLaunchInfoPool.getAppXProcessMonitor().processName)) != 0) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.man.min95", "fin1alappandkilpr", "java/lang/InterruptedException", ProfileManager.VERSION);
                BdpLogger.i("MiniAppLaunchPoolImpl", "finishAllAppAndKillProcess, sleep catch exception", e);
            }
            BdpLogger.i("MiniAppLaunchPoolImpl", "kill miniappX process");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(pidFromProcessName);
        }
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public void addStatusListener(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MiniAppLaunchInfoPool.getAppXProcessMonitor().addStatusListener(listener);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public LaunchInfo getBindLaunchInfo(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return MiniAppLaunchInfoPool.getBindLaunchInfo(appId);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public void removeStatusListener(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MiniAppLaunchInfoPool.getAppXProcessMonitor().removeStatusListener(listener);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public ProcessMonitor getProcessMonitorWithProcessIdentify(String processIdentify) {
        Intrinsics.checkNotNullParameter(processIdentify, "processIdentify");
        if (Intrinsics.areEqual(MiniAppLaunchInfoPool.getAppXProcessMonitor().processIdentity, processIdentify)) {
            return MiniAppLaunchInfoPool.getAppXProcessMonitor();
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public ProcessMonitor getProcessMonitorWithProcessName(String processName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (Intrinsics.areEqual(MiniAppLaunchInfoPool.getAppXProcessMonitor().processName, processName)) {
            return MiniAppLaunchInfoPool.getAppXProcessMonitor();
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public LaunchInfo bindLaunchInfo(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return MiniAppLaunchInfoPool.bindLaunchInfo(processType, launchConfig, schema);
    }

    @Override // com.tt.miniapp.process.manager.base.ILaunchPool
    public LaunchInfo bindLaunchInfoByActivity(Class<? extends Activity> activity, ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return MiniAppLaunchInfoPool.bindLaunchInfoByActivity(activity, processType, launchConfig, schema);
    }
}
