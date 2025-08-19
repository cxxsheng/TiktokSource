package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C1238600iEB;
import X.C1259950imc;
import X.C1275440jBb;
import X.C1275590jBq;
import X.C1276870jDu;
import X.C1276930jE0;
import X.C1276940jE1;
import X.C19KB;
import X.C3247017q;
import X.C997103oM;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.experiment.FlowerInitExperiment;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.requesttask.p0.FetchPluginConfigRequest;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public final class MiraPluginServiceStartTask implements LegoTask {
    public static final AtomicBoolean a = new AtomicBoolean(false);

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
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z = true;
        if (!a.compareAndSet(false, true)) {
            return;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZLLL("method_mira_start_duration", false);
        Application application = ApplicationHolder.getApplication();
        FetchPluginConfigRequest.a = DeviceidManager.INSTANCE.tryGetDeviceId();
        IPluginInternalService iPluginInternalServiceLJIIL = MiraPluginInternalServiceImpl.LJIIL();
        if (((Number) FlowerInitExperiment.LIZ.getValue()).intValue() != 1) {
            C1276940jE1 c1276940jE1 = new C1276940jE1();
            c1276940jE1.LIZ = application;
            c1276940jE1.LIZIZ = C1238600iEB.LIZ;
            c1276940jE1.LIZJ = C3247017q.LIZ;
            c1276940jE1.LIZLLL = C19KB.LIZ;
            if ((C1275440jBb.LIZ & 4096) == 0) {
                z = false;
            }
            c1276940jE1.LJI = z;
            boolean zLIZIZ = C1275590jBq.LIZIZ();
            if (zLIZIZ) {
                c1276940jE1.LJ = C1276870jDu.LIZ().LIZ;
                c1276940jE1.LJFF = zLIZIZ;
            }
            if (iPluginInternalServiceLJIIL != null) {
                iPluginInternalServiceLJIIL.LIZLLL(new C1276930jE0(c1276940jE1));
            }
        }
        c1259950imc.LJI("method_mira_start_duration", false);
    }
}
