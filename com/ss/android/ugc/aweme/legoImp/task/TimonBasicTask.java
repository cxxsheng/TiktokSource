package com.ss.android.ugc.aweme.legoImp.task;

import X.C385001Uv;
import android.app.Application;
import android.content.Context;
import com.bytedance.timonbase.pipeline.TimonBasicModeCenter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.TimonBasicTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class TimonBasicTask implements LegoTask {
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
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        AFLambdaS325S0000000_27 aLambdaS858S0100000_27;
        Application application;
        int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "timon_basic_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonBasicTask$TimonBasicEnable", "ExpGroup2");
        IMLog.LIZ("enable_timon_basic = " + iLIZJ);
        if ((iLIZJ & 2) == 2) {
            if (TimonBasicModeCenter.LJFF.get()) {
                Context applicationContext = null;
                if (context != null) {
                    applicationContext = context.getApplicationContext();
                }
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(application, 202);
                } else {
                    aLambdaS858S0100000_27 = AFLambdaS325S0000000_27.get$arr$(1245);
                }
                aLambdaS858S0100000_27.invoke();
                return;
            }
            TimonBasicModeCenter.LJ = new Runnable() { // from class: X.0iMK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AFLambdaS325S0000000_27 aLambdaS858S0100000_272;
                    Application application2;
                    TimonBasicTask timonBasicTask = this.a;
                    Context context2 = context;
                    timonBasicTask.getClass();
                    Context applicationContext2 = null;
                    if (context2 != null) {
                        applicationContext2 = context2.getApplicationContext();
                    }
                    if ((applicationContext2 instanceof Application) && (application2 = (Application) applicationContext2) != null) {
                        aLambdaS858S0100000_272 = new ALambdaS858S0100000_27(application2, 202);
                    } else {
                        aLambdaS858S0100000_272 = AFLambdaS325S0000000_27.get$arr$(1245);
                    }
                    aLambdaS858S0100000_272.invoke();
                }
            };
        }
    }
}
