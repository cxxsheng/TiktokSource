package com.ss.android.ugc.aweme.main;

import android.content.Context;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DefaultMainFlavorService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingBaseCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.condition.LandingPageFlushCondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MainActivityPreloadTask implements LegoTask {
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

    /* loaded from: classes19.dex */
    public static final class MAGroupPreloadTask implements LegoTask {
        public static final AtomicBoolean a = new AtomicBoolean(false);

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
            return WorkType.BACKGROUND;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            if (a.compareAndSet(false, true)) {
                MAGroupPreloadManager.LIZJ.LIZLLL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        if (LandingPageClientExperimentValue.INSTANCE.getBaseOpt()) {
            return this.a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        if (LandingPageClientExperimentValue.INSTANCE.getBaseOpt()) {
            return this.a.getPriority();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        if (LandingPageClientExperimentValue.INSTANCE.getBaseOpt() && (LegoTask.CC.$default$getState(this) & 3) == 0) {
            return ScheduleType.NORMAL_DEFAULT;
        }
        return ScheduleType.IMMEDIATELY;
    }

    public MainActivityPreloadTask() {
        LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
        LandingBaseCondition landingBaseCondition = landingPageConditions.get(1);
        Intrinsics.checkNotNull(landingBaseCondition);
        LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(3);
        Intrinsics.checkNotNull(landingBaseCondition2);
        LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(4);
        Intrinsics.checkNotNull(landingBaseCondition3);
        LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(100);
        Intrinsics.checkNotNull(landingBaseCondition4);
        LandingBaseCondition landingBaseCondition5 = landingPageConditions.get(7);
        Intrinsics.checkNotNull(landingBaseCondition5);
        LandingBaseCondition landingBaseCondition6 = landingPageConditions.get(8);
        Intrinsics.checkNotNull(landingBaseCondition6);
        LandingBaseCondition landingBaseCondition7 = landingPageConditions.get(9);
        Intrinsics.checkNotNull(landingBaseCondition7);
        LandingBaseCondition landingBaseCondition8 = landingPageConditions.get(10);
        Intrinsics.checkNotNull(landingBaseCondition8);
        LandingBaseCondition landingBaseCondition9 = landingPageConditions.get(13);
        Intrinsics.checkNotNull(landingBaseCondition9);
        this.a = new BaseLandingPageCondition(landingBaseCondition, landingBaseCondition2, landingBaseCondition3, landingBaseCondition4, LandingPageFlushCondition.INSTANCE, landingBaseCondition5, landingBaseCondition6, landingBaseCondition7, landingBaseCondition8, landingBaseCondition9);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new MAGroupPreloadTask().run(context);
        HomepageComplexServiceImpl.LIZ().LIZJ();
        DefaultMainFlavorService.LJIILIIL().LIZIZ();
    }
}
