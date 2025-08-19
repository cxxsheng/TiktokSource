package com.ss.android.ugc.aweme.legoImp.task;

import X.C997103oM;
import android.content.Context;
import com.bytedance.common.jato.jit.ProfileSaverOpt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.AdaptiveDisableDex2oatExp;
import com.ss.android.ugc.aweme.experiment.DisableDex2oatExperiment;
import com.ss.android.ugc.aweme.experiment.DisableDex2oatRecoveryExperiment;
import com.ss.android.ugc.aweme.experiment.DisableProfileSaveExp;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes.dex */
public final class DisableDex2oatTask implements LegoTask {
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
        boolean z;
        if (context == null) {
            return;
        }
        if (AdaptiveDisableDex2oatExp.LIZJ() && Dex2oatUtils.LIZJ) {
            Dex2oatUtils.LIZ(context);
        } else if (((Boolean) DisableDex2oatExperiment.LIZ.getValue()).booleanValue() && !DisableDex2oatRecoveryExperiment.LIZ() && Dex2oatUtils.LIZJ) {
            Dex2oatUtils.LIZ(context);
        } else {
            z = false;
            DisableProfileSaveExp.LIZIZ = z;
            if ((((Number) DisableProfileSaveExp.LIZ.getValue()).intValue() & 4) != 4 && DisableProfileSaveExp.LIZ(z)) {
                int iDisableProfileSave = ProfileSaverOpt.disableProfileSave();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disableProfileSave: ");
                sb.append(iDisableProfileSave);
                StringBuilderCache.release(sb);
            }
            C997103oM.LIZ.LIZIZ("dex2oat_fail_count", Integer.valueOf(((Keva) Dex2oatRecorder.LIZ.getValue()).getInt("fail_count", 0)));
        }
        z = true;
        C997103oM.LIZ.LIZIZ("disable_profile", 1);
        Dex2oatRecorder.LIZIZ = true;
        DisableProfileSaveExp.LIZIZ = z;
        if ((((Number) DisableProfileSaveExp.LIZ.getValue()).intValue() & 4) != 4) {
            int iDisableProfileSave2 = ProfileSaverOpt.disableProfileSave();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("disableProfileSave: ");
            sb2.append(iDisableProfileSave2);
            StringBuilderCache.release(sb2);
        }
        C997103oM.LIZ.LIZIZ("dex2oat_fail_count", Integer.valueOf(((Keva) Dex2oatRecorder.LIZ.getValue()).getInt("fail_count", 0)));
    }
}
