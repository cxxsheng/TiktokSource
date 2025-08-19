package com.ss.android.ugc.aweme.legoImp.task;

import X.AnonymousClass1373;
import X.C137I;
import X.C337901Cs;
import android.content.Context;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.experiment.PythiaFrescoMemoryCleanOpt;
import com.ss.android.ugc.aweme.experiment.PythiaFrescoMemoryCleanOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PythiaPolicyTask implements LegoTask {
    public long a;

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
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z = C337901Cs.LIZ;
        if (C337901Cs.LIZ) {
            PythiaFrescoMemoryCleanOpt pythiaFrescoMemoryCleanOpt = PythiaFrescoMemoryCleanOptAB.LIZ;
            final PythiaFrescoMemoryCleanOpt pythiaFrescoMemoryCleanOpt2 = (PythiaFrescoMemoryCleanOpt) PythiaFrescoMemoryCleanOptAB.LIZIZ.getValue();
            AnonymousClass1373.LIZJ(new C137I() { // from class: X.0iz9
                @Override // X.C137I
                public final void LIZIZ(C987680bhT profile) {
                    Intrinsics.checkNotNullParameter(profile, "profile");
                    float fLIZJ = profile.LIZ.LIZJ();
                    if (pythiaFrescoMemoryCleanOpt2.getEnable() && fLIZJ < pythiaFrescoMemoryCleanOpt2.getInstantValue()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j = this.a;
                        if (j == 0 || jCurrentTimeMillis - j > pythiaFrescoMemoryCleanOpt2.getInterval()) {
                            this.a = jCurrentTimeMillis;
                            Fresco.getImagePipeline().clearBitmapMemoryCaches();
                        }
                    }
                }
            });
        }
    }
}
