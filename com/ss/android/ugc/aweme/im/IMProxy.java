package com.ss.android.ugc.aweme.im;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMService;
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
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Objects;

/* loaded from: classes21.dex */
public class IMProxy {

    public static class InitInSubTread implements LegoTask {
        public final BaseLandingPageCondition a;
        public final IIMService b;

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

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final Condition getCondition() {
            if (LandingPageClientExperimentValue.INSTANCE.getImOpt()) {
                return this.a;
            }
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final int getPriority() {
            if (LandingPageClientExperimentValue.INSTANCE.getImOpt()) {
                return this.a.getPriority();
            }
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final ScheduleType getScheduleType() {
            if (LandingPageClientExperimentValue.INSTANCE.getImOpt() && (getState() & 3) == 0) {
                return ScheduleType.NORMAL_DEFAULT;
            }
            return ScheduleType.IMMEDIATELY;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            try {
                this.b.initInSubThread();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.imp24", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        public InitInSubTread(IIMService iIMService) {
            LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
            LandingBaseCondition landingBaseCondition = landingPageConditions.get(1);
            Objects.requireNonNull(landingBaseCondition);
            LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(4);
            Objects.requireNonNull(landingBaseCondition2);
            LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(3);
            Objects.requireNonNull(landingBaseCondition3);
            LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(7);
            Objects.requireNonNull(landingBaseCondition4);
            LandingBaseCondition landingBaseCondition5 = landingPageConditions.get(9);
            Objects.requireNonNull(landingBaseCondition5);
            LandingBaseCondition landingBaseCondition6 = landingPageConditions.get(15);
            Objects.requireNonNull(landingBaseCondition6);
            this.a = new BaseLandingPageCondition(landingBaseCondition, landingBaseCondition2, landingBaseCondition3, LandingPageFlushCondition.INSTANCE, landingBaseCondition4, landingBaseCondition5, landingBaseCondition6);
            this.b = iIMService;
        }
    }

    public static IIMService get() {
        return get(true);
    }

    public static IIMService get(boolean z) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static void LIZ(Context context) {
        if (context != null && !ToolUtils.isMainProcess(context)) {
            return;
        }
        try {
            IIMService iIMService = get();
            if (iIMService != null) {
                IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null) {
                    iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.ensureIMInit(ApplicationHolder.getApplication());
                }
                InitInSubTread initInSubTread = new InitInSubTread(iIMService);
                if (initInSubTread.getScheduleType() == ScheduleType.IMMEDIATELY) {
                    initInSubTread.run(context);
                } else {
                    Lego.INSTANCE.commit(initInSubTread);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.imp18", "trpre", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
