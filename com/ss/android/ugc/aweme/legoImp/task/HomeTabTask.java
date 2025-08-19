package com.ss.android.ugc.aweme.legoImp.task;

import X.C14VX;
import X.C1BPH;
import X.C1BTA;
import android.content.Context;
import com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingBaseCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.condition.LandingPageFlushCondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2720;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HomeTabTask implements LegoTask {
    public final BaseLandingPageCondition a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        if (LandingPageClientExperimentValueV2720.INSTANCE.getHomeTabOpt()) {
            return this.a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        if (LandingPageClientExperimentValueV2720.INSTANCE.getHomeTabOpt()) {
            return this.a.getPriority();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        if (LandingPageClientExperimentValueV2720.INSTANCE.getHomeTabOpt() && (LegoTask.CC.$default$getState(this) & 3) == 0) {
            return ScheduleType.NORMAL_DEFAULT;
        }
        return ScheduleType.IMMEDIATELY;
    }

    public HomeTabTask() {
        LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
        LandingBaseCondition landingBaseCondition = landingPageConditions.get(3);
        Intrinsics.checkNotNull(landingBaseCondition);
        LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(7);
        Intrinsics.checkNotNull(landingBaseCondition2);
        LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(8);
        Intrinsics.checkNotNull(landingBaseCondition3);
        LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(9);
        Intrinsics.checkNotNull(landingBaseCondition4);
        BaseLandingPageCondition baseLandingPageCondition = new BaseLandingPageCondition(landingBaseCondition, LandingPageFlushCondition.INSTANCE, landingBaseCondition2, landingBaseCondition3, landingBaseCondition4);
        this.a = baseLandingPageCondition;
        LandingPageClientExperimentValueV2720 landingPageClientExperimentValueV2720 = LandingPageClientExperimentValueV2720.INSTANCE;
        if (landingPageClientExperimentValueV2720.getHomeTabChatroomOpt()) {
            baseLandingPageCondition.addCondition(landingPageConditions.get(10));
        }
        if (landingPageClientExperimentValueV2720.getHomeTabLiveOpt()) {
            baseLandingPageCondition.addCondition(landingPageConditions.get(13));
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C1BPH.LIZJ.initData();
        C1BTA.LIZIZ.LJJIII();
        BootHomeStyleService.LIZ.getClass();
        if (!BootHomeStyleService.Companion.LIZ().LIZLLL("top_left") && !BootHomeStyleService.Companion.LIZ().LIZLLL("top_right")) {
            C14VX.LIZIZ.LIZLLL(null);
        }
        BootHomeStyleService.Companion.LIZ().LJIIJJI(new Runnable() { // from class: X.0ik5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C14VX.LIZIZ.LIZLLL(TopCornerLocation.Position.LEFT);
            }
        }, "top_left");
        BootHomeStyleService.Companion.LIZ().LJIIJJI(new Runnable() { // from class: X.0ik6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C14VX.LIZIZ.LIZLLL(TopCornerLocation.Position.RIGHT);
            }
        }, "top_right");
    }
}
