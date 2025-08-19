package com.ss.android.ugc.aweme.launch;

import X.C1523430pda;
import X.C1902970zVk;
import android.content.Context;
import com.bytedance.locallife.service.ILocalLifeService;
import com.bytedance.locallife.service.LocalLifeService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.poi.experiment.LocalLifeGeckoSettings;
import com.ss.android.ugc.aweme.poi.experiment.LocalLifeTemplatePreOptimizeExperiment;
import com.ss.android.ugc.aweme.poi.experiment.PrefetchConfig;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes26.dex */
public final class LocalLifeTemplateInitOptimizeTask implements LegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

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
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        PrefetchConfig prefetchConfig;
        List<String> coldStart;
        if (!a.compareAndSet(false, true)) {
            return;
        }
        ALog.i("LifeServiceGeckoResOptManager", "-----LocalLifeTemplateInitOptimizeTask  run");
        synchronized (C1523430pda.LIZ) {
            ILocalLifeService iLocalLifeServiceLIZIZ = LocalLifeService.LIZIZ();
            if (iLocalLifeServiceLIZIZ != null) {
                iLocalLifeServiceLIZIZ.LJIIIIZZ();
                C1902970zVk.LIZ.LJIIJ();
            }
            if (!C1523430pda.LIZJ && !LocalLifeTemplatePreOptimizeExperiment.LIZ()) {
                C1523430pda.LIZJ = true;
                LocalLifeGeckoSettings localLifeGeckoSettings = (LocalLifeGeckoSettings) LocalLifeTemplatePreOptimizeExperiment.LIZ.getValue();
                if (localLifeGeckoSettings != null && (prefetchConfig = localLifeGeckoSettings.getPrefetchConfig()) != null && (coldStart = prefetchConfig.getColdStart()) != null && (true ^ coldStart.isEmpty())) {
                    C1523430pda.LIZJ(coldStart);
                }
            }
        }
    }
}
