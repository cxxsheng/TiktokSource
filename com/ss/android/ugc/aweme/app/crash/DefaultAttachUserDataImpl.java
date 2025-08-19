package com.ss.android.ugc.aweme.app.crash;

import X.InterfaceC1241640iJ5;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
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
import com.ss.android.ugc.aweme.lego.condition.LandingPagePayCondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.lego.task.crash.IAttachUserData;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes21.dex */
public class DefaultAttachUserDataImpl implements IAttachUserData {
    public static volatile DefaultAttachUserDataImpl LIZ;

    public static DefaultAttachUserDataImpl LIZ() {
        if (LIZ == null) {
            synchronized (DefaultAttachUserDataImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultAttachUserDataImpl();
                }
            }
        }
        return LIZ;
    }

    public static class PreloadLive implements LegoTask {
        public final BaseLandingPageCondition a;
        public final Map<String, String> b;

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
            if (LandingPageClientExperimentValue.INSTANCE.getLiveOpt()) {
                return this.a;
            }
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final int getPriority() {
            if (LandingPageClientExperimentValue.INSTANCE.getLiveOpt()) {
                return this.a.getPriority();
            }
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final ScheduleType getScheduleType() {
            if (LandingPageClientExperimentValue.INSTANCE.getLiveOpt() && (getState() & 3) == 0) {
                return ScheduleType.NORMAL_DEFAULT;
            }
            return ScheduleType.IMMEDIATELY;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && !LiveInitOptNewAB.LIZLLL()) {
                iLiveOuterServiceLLLLLLIL.getLive();
            }
            this.b.put("liveCoreSdk", DefaultAttachUserDataImpl.LIZIZ());
            LandingPageChecker.getInstance().setUseFastCheck(false);
        }

        public PreloadLive(Map<String, String> map) {
            LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
            LandingBaseCondition landingBaseCondition = landingPageConditions.get(7);
            Objects.requireNonNull(landingBaseCondition);
            LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(8);
            Objects.requireNonNull(landingBaseCondition2);
            LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(9);
            Objects.requireNonNull(landingBaseCondition3);
            LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(15);
            Objects.requireNonNull(landingBaseCondition4);
            this.a = new BaseLandingPageCondition(LandingPagePayCondition.INSTANCE, LandingPageFlushCondition.INSTANCE, landingBaseCondition, landingBaseCondition2, landingBaseCondition3, landingBaseCondition4);
            this.b = map;
        }
    }

    public static String LIZIZ() {
        String liveCoreVersion;
        if (LiveOuterService.LLLLLLIL().LLL() != null && !AppContextManager.INSTANCE.isDouyinLite()) {
            if (LiveInitOptNewABProxy.LIZ().LIZ()) {
                return LiveOuterService.LLLLLLIL().getLiveCoreVersion();
            }
            if (LiveInitOptNewAB.LIZLLL()) {
                LiveOuterService.LLLLLLIL().LLLLLIL().getClass();
                Live.preInitLiveInBoot("getLiveCoreVersion");
                InterfaceC1241640iJ5 interfaceC1241640iJ5 = (InterfaceC1241640iJ5) ServiceManager.getService(InterfaceC1241640iJ5.class);
                if (interfaceC1241640iJ5 != null && (liveCoreVersion = interfaceC1241640iJ5.getLiveCoreVersion()) != null) {
                    return liveCoreVersion;
                }
                return "";
            }
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live == null) {
                return "";
            }
            return live.getLiveCoreVersion();
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.lego.task.crash.IAttachUserData
    public final void attachLiveUserData(Context context, Map<String, String> map) {
        String strLIZIZ;
        if (LandingPageClientExperimentValue.INSTANCE.getLiveOpt()) {
            PreloadLive preloadLive = new PreloadLive(map);
            if (preloadLive.getScheduleType() == ScheduleType.IMMEDIATELY) {
                preloadLive.run(context);
                strLIZIZ = LIZIZ();
                LandingPageChecker.getInstance().setUseFastCheck(false);
            } else {
                Lego.INSTANCE.commit(preloadLive);
                strLIZIZ = "";
            }
        } else {
            strLIZIZ = LIZIZ();
            LandingPageChecker.getInstance().setUseFastCheck(false);
        }
        map.put("liveCoreSdk", strLIZIZ);
    }
}
