package com.ss.android.legoimpl;

import X.C0I1Z;
import X.C997103oM;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.Process;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.PrefetchJobExperiment;
import com.ss.android.ugc.aweme.jobscheduler.PrefetchService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class PrefetchJobTask implements LegoTask {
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
        if (PrefetchJobExperiment.LIZ() == 0 || Build.VERSION.SDK_INT < 28) {
            return;
        }
        C0I1Z c0i1z = new C0I1Z(context);
        if (Keva.getRepo("prefetch_job_repo").getBoolean("prefetch_job_scheduled_key", false)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - Keva.getRepo("prefetch_job_repo").getLong("prefetch_job_schedule_time_key", System.currentTimeMillis());
            if (((Number) PrefetchJobExperiment.LIZIZ.getValue()).intValue() == 0 || jCurrentTimeMillis <= ((Number) r1.getValue()).intValue() * 86400000) {
                return;
            }
        }
        JobInfo.Builder builder = new JobInfo.Builder(539165218, new ComponentName(context.getPackageName(), PrefetchService.class.getName()));
        builder.setPrefetch(true);
        if (((Number) PrefetchJobExperiment.LIZJ.getValue()).intValue() > 1) {
            builder.setMinimumLatency(((Number) r1.getValue()).intValue() * 1000);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("appLaunchTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date(C997103oM.LIZ.LJIIIIZZ)));
        persistableBundle.putString("scheduleTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date(System.currentTimeMillis())));
        persistableBundle.putInt("scheduleProcessID", Process.myPid());
        builder.setExtras(persistableBundle);
        if (c0i1z.LIZ == null) {
            return;
        }
        Keva.getRepo("prefetch_job_repo").storeBoolean("prefetch_job_scheduled_key", true);
        Keva.getRepo("prefetch_job_repo").storeLong("prefetch_job_schedule_time_key", System.currentTimeMillis());
        c0i1z.LIZ.schedule(builder.build());
    }
}
