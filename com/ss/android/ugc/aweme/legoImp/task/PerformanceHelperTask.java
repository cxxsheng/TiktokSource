package com.ss.android.ugc.aweme.legoImp.task;

import X.C2367691HfY;
import X.C462190Hxe;
import X.C464000I1j;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class PerformanceHelperTask implements LegoTask {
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
    public final void run(Context context) throws Throwable {
        Pair pair;
        if (context != null) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "performance_sp", 0);
            if (sharedPreferences.getInt("update_version", -1) == 2) {
                if (sharedPreferences.contains("performance_poor_score")) {
                    C464000I1j.LIZIZ = sharedPreferences.getInt("performance_poor_score", 0);
                } else if (sharedPreferences.getBoolean("is_performance_poor", false)) {
                    C464000I1j.LIZIZ = 1;
                }
            } else {
                int i = Build.VERSION.SDK_INT;
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                long j = memoryInfo.totalMem;
                if (j <= 1287651328) {
                    pair = new Pair(-1, "1.2G RAM and below");
                } else if (j <= 1610612736) {
                    pair = new Pair(1, "1.5G RAM and below");
                } else {
                    int iLJ = C462190Hxe.LJ();
                    int iLIZJ = C462190Hxe.LIZJ();
                    if (iLJ <= 4 && iLIZJ <= 2048000) {
                        pair = new Pair(1, "4 core and below && The main frequency is lower than 2GHZ");
                    } else if (j <= 2147483648L && i < 24) {
                        pair = new Pair(1, "2G RAM and below && Android7.0 and below");
                    } else if (iLIZJ > 0 && iLIZJ <= 1620000) {
                        pair = new Pair(1, "The main frequency is lower than 1.6GHZ");
                    } else {
                        String str = Build.MODEL;
                        Iterator<String> it = C464000I1j.LIZ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next().equalsIgnoreCase(str)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("The filtering model is a low-end machine： ");
                                    sb.append(str);
                                    pair = new Pair(1, StringBuilderCache.release(sb));
                                    break;
                                }
                            } else {
                                pair = new Pair(0, "");
                                break;
                            }
                        }
                    }
                }
                C464000I1j.LIZIZ = ((Integer) pair.first).intValue();
                sharedPreferences.edit().putInt("update_version", 2).putInt("performance_poor_score", C464000I1j.LIZIZ).apply();
            }
        }
        C2367691HfY.LIZ = C464000I1j.LIZIZ();
    }
}
