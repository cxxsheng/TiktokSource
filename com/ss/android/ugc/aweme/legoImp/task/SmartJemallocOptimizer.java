package com.ss.android.ugc.aweme.legoImp.task;

import X.C1257860ijF;
import X.C1269990j2o;
import X.C1288860jXF;
import X.InterfaceC1270050j2u;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.JemallocAllocatorOptimizer;
import com.bytedance.sysoptimizer.NativeAllocatorOptimizer;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.SmartJemallocOptimizer;
import com.ss.android.ugc.aweme.legoImp.task.SmartJemallocOptimizerConfig;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SmartJemallocOptimizer implements LegoTask {
    public boolean a;
    public long b;
    public SmartJemallocOptimizerConfig c;
    public C1288860jXF d;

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
    public final void run(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!NativeAllocatorOptimizer.isJemallocAllocator(context)) {
            return;
        }
        if (!C1257860ijF.LIZIZ) {
            C1257860ijF.LIZ = (SmartJemallocOptimizerConfig) ABManager.getInstance().getValueSafely(true, "smart_jemalloc_optimizer", 31744, SmartJemallocOptimizerConfig.class, null);
            C1257860ijF.LIZIZ = true;
        }
        SmartJemallocOptimizerConfig smartJemallocOptimizerConfig = C1257860ijF.LIZ;
        this.c = smartJemallocOptimizerConfig;
        if (smartJemallocOptimizerConfig != null && smartJemallocOptimizerConfig.getEnable()) {
            C1269990j2o c1269990j2oLIZIZ = C1269990j2o.LIZIZ();
            InterfaceC1270050j2u interfaceC1270050j2u = new InterfaceC1270050j2u() { // from class: X.0jXE
                @Override // X.InterfaceC1270050j2u
                public final void LIZ(C1283190jO6 c1283190jO6) {
                    int jemallocSetInterval;
                    SmartOutputData smartOutputDataRunSync;
                    SmartJemallocOptimizerConfig smartJemallocOptimizerConfig2;
                    String scene;
                    SmartJemallocOptimizer smartJemallocOptimizer = this.LIZ;
                    SmartJemallocOptimizerConfig smartJemallocOptimizerConfig3 = smartJemallocOptimizer.c;
                    if (!smartJemallocOptimizer.a) {
                        smartJemallocOptimizer.a = true;
                        C1288860jXF c1288860jXF = C1288870jXG.LIZ;
                        smartJemallocOptimizer.d = c1288860jXF;
                        if (c1288860jXF != null) {
                            if (!c1288860jXF.e) {
                                c1288860jXF.e = true;
                                if (smartJemallocOptimizerConfig3 == null || (scene = smartJemallocOptimizerConfig3.getScene()) == null) {
                                    scene = "smart_jemalloc_optimizer";
                                }
                                SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                                if (smartServiceLIZIZ != null) {
                                    c1288860jXF.f = smartServiceLIZIZ;
                                    SmartServiceConfig smartServiceConfig = new SmartServiceConfig(scene);
                                    smartServiceConfig.c = smartJemallocOptimizerConfig3;
                                    smartServiceLIZIZ.LJFF(smartServiceConfig);
                                }
                            }
                            C1288860jXF c1288860jXF2 = smartJemallocOptimizer.d;
                            if (c1288860jXF2 != null) {
                                c1288860jXF2.LJIIIZ();
                            }
                        }
                    }
                    SmartJemallocOptimizerConfig smartJemallocOptimizerConfig4 = this.LIZ.c;
                    if (smartJemallocOptimizerConfig4 != null) {
                        jemallocSetInterval = smartJemallocOptimizerConfig4.getJemallocSetInterval();
                    } else {
                        jemallocSetInterval = 3600;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                    SmartJemallocOptimizer smartJemallocOptimizer2 = this.LIZ;
                    long j = smartJemallocOptimizer2.b;
                    if (j != 0 && jElapsedRealtime - j <= jemallocSetInterval) {
                        return;
                    }
                    smartJemallocOptimizer2.b = jElapsedRealtime;
                    C1288860jXF c1288860jXF3 = smartJemallocOptimizer2.d;
                    if (c1288860jXF3 != null && c1288860jXF3.enable()) {
                        SmartInputData smartInputData = new SmartInputData(0, 1, null);
                        C1288860jXF c1288860jXF4 = this.LIZ.d;
                        if (c1288860jXF4 != null && (smartOutputDataRunSync = c1288860jXF4.runSync(smartInputData)) != null && smartOutputDataRunSync.success() && smartOutputDataRunSync.getValue() != null && (smartJemallocOptimizerConfig2 = this.LIZ.c) != null && smartJemallocOptimizerConfig2.getArenasDecayTimeEnable()) {
                            Context context2 = context;
                            Float value = smartOutputDataRunSync.getValue();
                            Intrinsics.checkNotNull(value);
                            JemallocAllocatorOptimizer.doJemallocArenasDecayTime(context2, (int) value.floatValue());
                        }
                    }
                }
            };
            c1269990j2oLIZIZ.getClass();
            C1269990j2o.LIZ(interfaceC1270050j2u);
        }
    }
}
