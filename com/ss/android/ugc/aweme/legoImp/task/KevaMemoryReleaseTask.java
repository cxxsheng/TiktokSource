package com.ss.android.ugc.aweme.legoImp.task;

import X.InterfaceC1268560j0V;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.experiment.KevaMemoryFreeTimeOptExperiment;
import com.ss.android.ugc.aweme.experiment.KevaMemoryOptExperiment;
import com.ss.android.ugc.aweme.experiment.KevaMemoryOptV2Experiment;
import com.ss.android.ugc.aweme.experiment.LiveFoundationSettingOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.KevaMemoryReleaseTask;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public class KevaMemoryReleaseTask implements LegoTask {
    public long a;
    public long b;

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
        return WorkType.BOOT_FINISH;
    }

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.a < ((Number) KevaMemoryFreeTimeOptExperiment.LIZ.getValue()).longValue()) {
            return;
        }
        this.a = jCurrentTimeMillis;
        Keva.clearOnLowMemory(0);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!LiveFoundationSettingOptAB.LIZ().LIZJ()) {
            return;
        }
        final long jLongValue = ((Number) KevaMemoryOptV2Experiment.LIZ.getValue()).longValue();
        if (jLongValue > 0) {
            BlockCheckServiceImpl.LJI().LJ(new InterfaceC1268560j0V() { // from class: X.0ipz
                @Override // X.InterfaceC1268560j0V
                public final void LJJIL(C1263970it6 c1263970it6) {
                    if (c1263970it6.LIZ == 1) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        KevaMemoryReleaseTask kevaMemoryReleaseTask = this.b;
                        if (jCurrentTimeMillis - kevaMemoryReleaseTask.b < jLongValue) {
                            return;
                        }
                        kevaMemoryReleaseTask.b = jCurrentTimeMillis;
                        Keva.clearOnLowMemory(1);
                    }
                }
            });
            return;
        }
        final int iIntValue = ((Number) KevaMemoryOptExperiment.LIZ.getValue()).intValue();
        if (iIntValue <= 0) {
            return;
        }
        AnrManager.getInstance().registerListener(new AnrListener() { // from class: X.0iq0
            @Override // com.bytedance.sysoptimizer.anr.AnrListener
            public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
                if (z) {
                    int i2 = iIntValue;
                    if (i2 <= 5) {
                        if (i == i2) {
                            this.b.LIZ();
                        }
                    } else {
                        if ((anrReason.getReason() != 5 && anrReason.getReason() != 1) || iIntValue - 5 != i) {
                            return;
                        }
                        this.b.LIZ();
                    }
                }
            }
        });
    }
}
