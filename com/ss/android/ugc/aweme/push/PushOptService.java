package com.ss.android.ugc.aweme.push;

import X.RunnableC681202eV;
import android.content.Context;
import com.ss.android.ugc.aweme.degrade.experiment.PushSdkStartDegradeExp;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PushOptService implements IPushOptService {
    public static volatile PushOptService LIZ;

    public static PushOptService LIZLLL() {
        if (LIZ == null) {
            synchronized (PushOptService.class) {
                if (LIZ == null) {
                    LIZ = new PushOptService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.push.IPushOptService
    public final long LIZIZ() {
        return ((Number) PushSdkStartDegradeExp.LIZLLL.getValue()).longValue();
    }

    @Override // com.ss.android.ugc.aweme.push.IPushOptService
    public final boolean LIZJ() {
        return ((Boolean) PushSdkStartDegradeExp.LIZJ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.push.IPushOptService
    public final void LIZ(final RunnableC681202eV runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.push.PushOptService$commitPushStartBootFinishTask$1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoTask.CC.$default$doWork(this);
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
            public final String key() {
                return "PushSdkStartTask";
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

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final Condition getCondition() {
                return BootFinishCondition.INSTANCE;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BACKGROUND;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                runnable.run();
            }
        });
        transaction.commit();
    }
}
