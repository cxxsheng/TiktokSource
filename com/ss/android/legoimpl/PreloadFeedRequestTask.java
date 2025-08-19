package com.ss.android.legoimpl;

import X.C1232970i56;
import X.C1238790iEU;
import X.C1238920iEh;
import X.C1276020jCX;
import X.C709802j7;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS160S0200000_27;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestLinkOptAB;
import com.ss.android.ugc.aweme.experiment.PushDetailOptAB;
import com.ss.android.ugc.aweme.feed.api.FeedModuleServiceImpl;
import com.ss.android.ugc.aweme.launch.ColdCacheLaunchHelper;
import com.ss.android.ugc.aweme.lego.Lego;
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
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Objects;
import kotlin.Lazy;

/* loaded from: classes21.dex */
public class PreloadFeedRequestTask implements LegoTask {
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

    public static class PreloadFeed implements LegoTask {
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
            return WorkType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final Condition getCondition() {
            if (LandingPageClientExperimentValue.INSTANCE.getPreloadFeedOpt()) {
                return this.a;
            }
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final int getPriority() {
            if (LandingPageClientExperimentValue.INSTANCE.getPreloadFeedOpt()) {
                return this.a.getPriority();
            }
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final ScheduleType getScheduleType() {
            if (LandingPageClientExperimentValue.INSTANCE.getPreloadFeedOpt() && (getState() & 3) == 0) {
                return ScheduleType.NORMAL_DEFAULT;
            }
            return ScheduleType.IMMEDIATELY;
        }

        public PreloadFeed() {
            LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
            LandingBaseCondition landingBaseCondition = landingPageConditions.get(7);
            Objects.requireNonNull(landingBaseCondition);
            LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(8);
            Objects.requireNonNull(landingBaseCondition2);
            LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(9);
            Objects.requireNonNull(landingBaseCondition3);
            LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(6);
            Objects.requireNonNull(landingBaseCondition4);
            LandingBaseCondition landingBaseCondition5 = landingPageConditions.get(3);
            Objects.requireNonNull(landingBaseCondition5);
            LandingBaseCondition landingBaseCondition6 = landingPageConditions.get(10);
            Objects.requireNonNull(landingBaseCondition6);
            LandingBaseCondition landingBaseCondition7 = landingPageConditions.get(11);
            Objects.requireNonNull(landingBaseCondition7);
            LandingBaseCondition landingBaseCondition8 = landingPageConditions.get(12);
            Objects.requireNonNull(landingBaseCondition8);
            LandingBaseCondition landingBaseCondition9 = landingPageConditions.get(13);
            Objects.requireNonNull(landingBaseCondition9);
            LandingBaseCondition landingBaseCondition10 = landingPageConditions.get(15);
            Objects.requireNonNull(landingBaseCondition10);
            this.a = new BaseLandingPageCondition(LandingPageFlushCondition.INSTANCE, landingBaseCondition, landingBaseCondition2, landingBaseCondition3, landingBaseCondition4, landingBaseCondition5, landingBaseCondition6, landingBaseCondition7, landingBaseCondition8, landingBaseCondition9, landingBaseCondition10);
        }

        public /* synthetic */ PreloadFeed(int i) {
            this();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            if (C1238920iEh.LIZ()) {
                if (PushDetailOptAB.LIZ && ((C1276020jCX) PushDetailOptAB.LIZJ.getValue()).LIZ()) {
                    return;
                }
                FeedModuleServiceImpl.LIZ().preloadFeedRequest();
                if (!AppContextManager.INSTANCE.isHotsoon()) {
                    return;
                }
                boolean z = C1232970i56.LIZ;
                synchronized (C1232970i56.class) {
                    if (C1232970i56.LIZLLL != 0) {
                        C1232970i56.LIZ = true;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (C1238790iEU.LIZ()) {
            ARunnableS160S0200000_27 aRunnableS160S0200000_27 = new ARunnableS160S0200000_27(this, context, 5);
            Lazy lazy = ColdCacheLaunchHelper.LIZ;
            ColdCacheLaunchHelper.LIZ(1, ColdCacheLaunchHelper.LIZIZ().LJII(aRunnableS160S0200000_27, "feed_preload", false));
            return;
        }
        LIZ(context);
    }

    public final void LIZ(Context context) {
        if (FeedPreloadRequestLinkOptAB.LIZ(1)) {
            InitAllServiceDefaultImpl.LJJI().LJIIZILJ(ApplicationHolder.getApplication());
            if (C709802j7.LIZIZ() && C1238920iEh.LIZ()) {
                ThreadPoolHelper.getIOExecutor().execute(new ARunnableS155S0000000_27(8));
            }
        }
        PreloadFeed preloadFeed = new PreloadFeed(0);
        if (preloadFeed.getScheduleType() == ScheduleType.IMMEDIATELY) {
            preloadFeed.run(context);
        } else {
            Lego.INSTANCE.commit(preloadFeed);
        }
    }
}
