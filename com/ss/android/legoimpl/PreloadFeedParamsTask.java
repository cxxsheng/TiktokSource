package com.ss.android.legoimpl;

import X.C1238790iEU;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS160S0200000_27;
import Y.ARunnableS340S0100000_1;
import android.content.Context;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestBusinessOptAB;
import com.ss.android.ugc.aweme.launch.ColdCacheLaunchHelper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;

/* loaded from: classes21.dex */
public class PreloadFeedParamsTask implements LegoTask {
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
        return WorkType.MAIN;
    }

    public final void LIZ(Context context) {
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0KGw
            @Override // java.lang.Runnable
            public final void run() {
                if (C501480Jep.LIZ) {
                    AwemeService.LJIJI().LJIIL();
                }
            }
        });
        ThreadPoolHelper.getIOExecutor().execute(new ARunnableS340S0100000_1(context, 1));
        FeedPreloadRequestBusinessOptAB feedPreloadRequestBusinessOptAB = FeedPreloadRequestBusinessOptAB.LIZ;
        if (FeedPreloadRequestBusinessOptAB.LIZ(2)) {
            ThreadPoolHelper.getIOExecutor().execute(new ARunnableS155S0000000_27(7));
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (C1238790iEU.LIZ()) {
            ARunnableS160S0200000_27 aRunnableS160S0200000_27 = new ARunnableS160S0200000_27(this, context, 4);
            Lazy lazy = ColdCacheLaunchHelper.LIZ;
            ColdCacheLaunchHelper.LIZ(1, ColdCacheLaunchHelper.LIZIZ().LJII(aRunnableS160S0200000_27, "feed_preload", false));
            return;
        }
        LIZ(context);
    }
}
