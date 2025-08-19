package com.ss.android.legoimpl;

import X.C709802j7;
import android.content.Context;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.baseline.BaselineSwitch;
import com.ss.android.ugc.aweme.experiment.BaselineExperiment;
import com.ss.android.ugc.aweme.experiment.BaselineShuntExp;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BaselineSwitchTask implements LegoTask {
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        BaselineSwitch baselineSwitch = new BaselineSwitch();
        if (BaselineExperiment.LIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && baselineSwitch.LIZ(context)) {
            Lazy lazy = BaselineShuntExp.LIZ;
            if (C709802j7.LIZIZ()) {
                Keva.getRepo("baseline_profile_shunt").storeString("vid", (String) BaselineShuntExp.LIZ.getValue());
            }
            Log.INSTANCE.d("BaselineSwitch", "saveInGroupStatus");
        }
        if (BaselineExperiment.LIZ() != 0) {
            Keva repo = Keva.getRepo("baseline_profile_exp");
            if (repo.getLong("version", -1L) != AppContextManager.INSTANCE.getUpdateVersionCode() || (i = repo.getInt("switch", 0)) == 0 || i != BaselineExperiment.LIZ()) {
                if (BaselineExperiment.LIZ() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zLIZIZ = baselineSwitch.LIZIZ(context, z2);
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setBaselineEnable: ");
                if (BaselineExperiment.LIZ() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb.append(z3);
                sb.append(" res: ");
                sb.append(zLIZIZ);
                log.d("BaselineSwitch", StringBuilderCache.release(sb));
                Keva repo2 = Keva.getRepo("baseline_profile_exp");
                repo2.storeLong("version", AppContextManager.INSTANCE.getUpdateVersionCode());
                repo2.storeInt("switch", BaselineExperiment.LIZ());
            }
        }
        if (BaselineExperiment.LIZ() == 0) {
            Keva repo3 = Keva.getRepo("baseline_profile_exp");
            if (repo3.getInt("switch", 0) == -1) {
                repo3.clear();
                baselineSwitch.LIZIZ(context, true);
                Log.INSTANCE.d("BaselineSwitch", "recoverySwitch");
            }
        }
    }
}
