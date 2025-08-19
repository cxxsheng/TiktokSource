package com.tt.miniapp.process.manager.base;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.launch.MiniAppLaunchConfig;

/* loaded from: classes4.dex */
public interface ILaunchPool {

    public static final class DefaultImpls {
        public static void finishAllAppAndKillProcess(ILaunchPool iLaunchPool) {
        }
    }

    void addStatusListener(ProcessStatusListener processStatusListener);

    LaunchInfo bindLaunchInfo(ProcessType processType, MiniAppLaunchConfig miniAppLaunchConfig, SchemaInfo schemaInfo);

    LaunchInfo bindLaunchInfoByActivity(Class<? extends Activity> cls, ProcessType processType, MiniAppLaunchConfig miniAppLaunchConfig, SchemaInfo schemaInfo);

    void finishAllApp();

    void finishAllAppAndKillProcess();

    LaunchInfo getBindLaunchInfo(String str);

    ProcessMonitor getProcessMonitorWithProcessIdentify(String str);

    ProcessMonitor getProcessMonitorWithProcessName(String str);

    boolean hasSubProcessExist();

    void removeStatusListener(ProcessStatusListener processStatusListener);

    Integer[] supportTechType();
}
