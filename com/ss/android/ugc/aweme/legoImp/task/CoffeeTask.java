package com.ss.android.ugc.aweme.legoImp.task;

import X.C0I7T;
import X.C385001Uv;
import X.C442330HGa;
import X.C457810Hqa;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.db.CursorWindowSize;
import com.bytedance.common.jato.threads.ThreadCore;
import com.ss.android.ugc.aweme.experiment.ApplogCursorWindowSizeOpt;
import com.ss.android.ugc.aweme.experiment.HandlerThreadLooperOpt;
import com.ss.android.ugc.aweme.experiment.MainThreadBiasedOpt;
import com.ss.android.ugc.aweme.experiment.PackageInfoOpt;
import com.ss.android.ugc.aweme.experiment.ThreadBiasedConfig;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.HandlerThreadOptUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;

/* loaded from: classes21.dex */
public class CoffeeTask implements LegoTask {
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
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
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
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("alog_pgo_opt", "com/ss/android/ugc/aweme/experiment/ALogPGOOptAB", "default", false)) {
            C0I7T.LIZJ.put("alog", Boolean.TRUE);
        }
        Lazy lazy = PackageInfoOpt.LIZ;
        if (((Boolean) PackageInfoOpt.LIZ.getValue()).booleanValue()) {
            C457810Hqa.LIZLLL = true;
        }
        Lazy lazy2 = HandlerThreadLooperOpt.LIZ;
        int iIntValue = ((Number) HandlerThreadLooperOpt.LIZ.getValue()).intValue();
        if (iIntValue != 0) {
            HandlerThreadOptUtils.initNative();
            HandlerThreadOptUtils.setOptCode(iIntValue);
        }
        ThreadBiasedConfig threadBiasedConfig = (ThreadBiasedConfig) MainThreadBiasedOpt.LIZIZ.getValue();
        if (threadBiasedConfig != null && ((threadBiasedConfig.main_m != 0 || threadBiasedConfig.main_n != 0 || threadBiasedConfig.background_m != 0 || threadBiasedConfig.background_n != 0) && ((Build.VERSION.SDK_INT < 35 || !C442330HGa.LJIIIIZZ()) && JatoNativeLoader.loadLibrary()))) {
            ThreadCore.biasedMainThread(threadBiasedConfig.main_m, threadBiasedConfig.main_n, threadBiasedConfig.background_m, threadBiasedConfig.background_n);
        }
        int iIntValue2 = ((Number) ApplogCursorWindowSizeOpt.LIZ.getValue()).intValue();
        if (iIntValue2 > 0) {
            CursorWindowSize.updateCursorWindowSize(context.getDatabasePath("ss_app_log.db").getAbsolutePath(), iIntValue2);
        }
    }
}
