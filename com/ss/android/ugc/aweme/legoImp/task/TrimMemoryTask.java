package com.ss.android.ugc.aweme.legoImp.task;

import X.AbstractC1268480j0N;
import X.C1268490j0O;
import X.C1268510j0Q;
import X.C1277250jEW;
import X.C1278880jH9;
import Y.AObjectS120S0000000_27;
import android.content.Context;
import com.ss.android.ugc.aweme.experiment.MemOptTrimThreshold;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.LinkedHashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes21.dex */
public class TrimMemoryTask implements LegoTask {
    public final int a;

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
        return (WorkType) AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(14));
    }

    public TrimMemoryTask(int i) {
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        String str;
        CrashlyticsWrapper.log("TrimMemoryTask");
        C1278880jH9.LIZIZ(this.a);
        int i = this.a;
        Queue<StringBuilder> queue = C1277250jEW.LIZ;
        if (i >= ((Number) MemOptTrimThreshold.LIZ.getValue()).intValue()) {
            ((ArrayBlockingQueue) C1277250jEW.LIZ).clear();
        }
        C1268490j0O.LIZ.getClass();
        AbstractC1268480j0N abstractC1268480j0NLIZIZ = C1268490j0O.LIZIZ("ActivityLifecycleScenario");
        if (abstractC1268480j0NLIZIZ instanceof C1268510j0Q) {
            int i2 = this.a;
            abstractC1268480j0NLIZIZ.getClass();
            if (i2 != 5) {
                if (i2 != 10) {
                    if (i2 != 15) {
                        if (i2 != 20) {
                            if (i2 != 40) {
                                if (i2 != 60) {
                                    if (i2 != 80) {
                                        str = "unknown";
                                    } else {
                                        str = "TRIM_MEMORY_COMPLETE";
                                    }
                                } else {
                                    str = "TRIM_MEMORY_MODERATE";
                                }
                            } else {
                                str = "TRIM_MEMORY_BACKGROUND";
                            }
                        } else {
                            str = "TRIM_MEMORY_UI_HIDDEN";
                        }
                    } else {
                        str = "TRIM_MEMORY_RUNNING_CRITICAL";
                    }
                } else {
                    str = "TRIM_MEMORY_RUNNING_LOW";
                }
            } else {
                str = "TRIM_MEMORY_RUNNING_MODERATE";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("level", Integer.valueOf(i2));
            linkedHashMap.put("level_name", str);
            abstractC1268480j0NLIZIZ.LJJJIL().LJ("on_app_trim_memory", linkedHashMap);
            abstractC1268480j0NLIZIZ.onEvent("ActivityLifecycleScenario", 0, "onTrimMemory", linkedHashMap);
        }
    }
}
