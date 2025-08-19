package com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.watcher;

import X.C13BB;
import X.C20161513nu;
import X.C20161613nv;
import X.C20161813nx;
import android.content.Context;
import com.bytedance.jarvis.experiencemap.grading.LoadLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LoadWatcherTask implements LegoTask {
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
        C20161813nx c20161813nx;
        int i = C20161513nu.LIZ;
        C13BB c13bb = new C13BB() { // from class: X.13B8
            @Override // X.C13BB
            public final void LIZ(String indicatorId, LoadLevel newLevel, LoadLevel oldLevel, String resultType) {
                Intrinsics.checkNotNullParameter(indicatorId, "indicatorId");
                Intrinsics.checkNotNullParameter(newLevel, "newLevel");
                Intrinsics.checkNotNullParameter(oldLevel, "oldLevel");
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                if (Intrinsics.areEqual(indicatorId, "CPU")) {
                    C1268490j0O.LIZ.getClass();
                    AbstractC1268480j0N abstractC1268480j0NLIZIZ = C1268490j0O.LIZIZ("CpuStateScenario");
                    if ((abstractC1268480j0NLIZIZ instanceof C1276620jDV) && abstractC1268480j0NLIZIZ != null) {
                        String strName = newLevel.name();
                        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("old_level", oldLevel.name()), TuplesKt.to("new_level", newLevel.name()));
                        abstractC1268480j0NLIZIZ.LJJJIL().LJ("on_cpu_level", mapMapOf);
                        abstractC1268480j0NLIZIZ.LJJJIL().LJFF(strName, "cpu_level");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onCpuLevel_");
                        sb.append(strName);
                        abstractC1268480j0NLIZIZ.onEvent("CpuStateScenario", 0, StringBuilderCache.release(sb), mapMapOf);
                    }
                }
            }
        };
        if (CpuWatcherAB.LIZ().LIZIZ() && (c20161813nx = (C20161813nx) ((ConcurrentHashMap) C20161613nv.LIZ().LIZ).get("CPU")) != null) {
            ((CopyOnWriteArrayList) c20161813nx.LJ).add(c13bb);
        }
    }
}
