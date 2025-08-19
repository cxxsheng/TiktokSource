package com.ss.android.ugc.aweme.legoImp.task;

import X.C1260060imn;
import X.C1260070imo;
import X.C1265710ivu;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.ABufferFix;
import com.bytedance.sysoptimizer.DetachCurrentThreadOpt;
import com.bytedance.sysoptimizer.JitDebugInfoOptimizer;
import com.bytedance.sysoptimizer.PthreadKeyOpt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;

/* loaded from: classes21.dex */
public class SysOptimizerBootFinishTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    public static void LIZ(Context context) {
        C1260060imn c1260060imn = (C1260060imn) SettingsManager.getInstance().getValueSafely("liguang_test_key3", C1260060imn.class, null);
        if (c1260060imn != null && c1260060imn.LIZ) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "pthread_key_opt");
            file.mkdirs();
            PthreadKeyOpt.start(context, c1260060imn.LIZIZ, c1260060imn.LIZJ, file.getAbsolutePath());
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        try {
            if (ToolUtils.isMainProcess(context)) {
                LIZ(context);
                C1260060imn c1260060imn = (C1260060imn) SettingsManager.getInstance().getValueSafely("liguang_test_key3", C1260060imn.class, null);
                ALog.d("SysOptimizerBootFinishTask", "run() called with: params = [" + c1260060imn + "]");
                if (c1260060imn != null && c1260060imn.LIZ) {
                    C1265710ivu.LIZ(c1260060imn, new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "pthread_key_opt").getAbsolutePath(), context);
                }
                if (ABManager.getInstance().getIntValue(true, "jit_debug_info_opt", 31744, 0) == 1) {
                    JitDebugInfoOptimizer.install(context, false);
                }
                if (ABManager.getInstance().getIntValue(true, "abuffer_opt", 31744, 0) == 1) {
                    ABufferFix.start(context, true, true, true);
                }
                if (ABManager.getInstance().getIntValue(true, "detach_current_thread_opt", 31744, 0) == 1) {
                    DetachCurrentThreadOpt.fix(context);
                }
                C1260070imo.LIZ("BOOT_FINISH");
                SysOptimizerTask.LJ(context);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys22", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerBootFinishTask", "run: ", th);
        }
    }
}
