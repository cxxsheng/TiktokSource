package com.ss.android.ugc.aweme.app.launch.landing;

import X.C2249061Cth;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.lego.landing.LandingPageLaunchActivityFinder;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public final class LandingPageDeeplinkFinder extends LandingPageLaunchActivityFinder {

    /* loaded from: classes.dex */
    public static class PreloadRoute implements LegoTask {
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

        public PreloadRoute() {
        }

        public /* synthetic */ PreloadRoute(int i) {
            this();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            C2249061Cth.LIZLLL();
            SmartRouter.init(ApplicationHolder.getApplication());
        }
    }

    public static void LIZ() {
        if (LandingPageClientExperimentValue.INSTANCE.getRouteOpt()) {
            Lego.INSTANCE.commit(new PreloadRoute(0));
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder
    public final int findBefore(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            if (DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(component.getClassName())) {
                LandingPageChecker.getInstance().setIsDeeplinkHandlerActivity(true);
                LandingPageChecker.getInstance().setUseFastCheck(true);
                if (LandingPageClientExperimentValue.INSTANCE.getFrescoDeeplinkOpt()) {
                    boolean z = EnableFrescoLazyExperiment.LIZ;
                    EnableFrescoLazyExperiment.LIZ = true;
                    return 100;
                }
                return 100;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int find(android.content.Intent r9) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.launch.landing.LandingPageDeeplinkFinder.find(android.content.Intent):int");
    }
}
