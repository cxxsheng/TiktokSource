package com.ss.android.ugc.aweme.plugin.autodownload.v2.control;

import X.AbstractC2318991FjC;
import X.AbstractC2319571Fk8;
import X.C0H73;
import X.C2319001FjD;
import X.C2319491Fk0;
import X.C2319611FkC;
import X.C2319621FkD;
import X.C2319631FkE;
import X.C2319721FkN;
import X.InterfaceC2318981FjB;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.TimeUnit;

/* loaded from: classes47.dex */
public final class FetchPluginsConfigTask implements LegoTask {
    public final InterfaceC2318981FjB<AbstractC2319571Fk8> a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ResourceType getResourceType() {
        return ResourceType.MIXED;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        IPluginExperiment.LIZ.getClass();
        PluginExperiment.LJIIJJI().LJII();
        return 0;
    }

    public FetchPluginsConfigTask() {
        PluginTraceService.TraceRecorder traceRecorder = (PluginTraceService.TraceRecorder) AbstractC2318991FjC.LIZIZ(new C2319001FjD("pre_fetch_task"));
        traceRecorder.LIZIZ(new C2319621FkD(), false);
        this.a = traceRecorder;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        IPluginExperiment.LIZ.getClass();
        PluginExperiment.LJIIJJI().LJII();
        int iLIZ = C0H73.LIZ() / 10000;
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    if (iLIZ != 4) {
                        return WorkType.APP_BACKGROUND;
                    }
                } else {
                    return WorkType.IDLE;
                }
            } else {
                return WorkType.BOOT_FINISH;
            }
        }
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        this.a.LIZIZ(new C2319631FkE(), false);
        C2319721FkN.LJI("FetchPluginsConfigTask run", true);
        if (C0H73.LIZ() / 10000 == 6) {
            C2319721FkN.LJI("FetchPluginsConfigTask disable", true);
            return;
        }
        int iLIZ = C0H73.LIZ() % 10000;
        if (iLIZ > 0) {
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1FkA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2319721FkN.LJI("FetchPluginsConfigTask trigger fetch", true);
                    C2319491Fk0.LIZ(false);
                }
            }, iLIZ, TimeUnit.SECONDS);
            return;
        }
        C2319721FkN.LJI("FetchPluginsConfigTask trigger fetch", true);
        C2319491Fk0.LIZ(false);
        this.a.LIZIZ(new C2319611FkC(), false);
    }
}
