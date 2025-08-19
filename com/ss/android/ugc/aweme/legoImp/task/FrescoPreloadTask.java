package com.ss.android.ugc.aweme.legoImp.task;

import X.C1238650iEG;
import X.C1238660iEH;
import X.InterfaceC1238670iEI;
import android.content.Context;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageFlushCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPagePayCondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2670;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ScheduleType;

/* loaded from: classes21.dex */
public class FrescoPreloadTask extends LegoRunStateTask {
    public final BaseLandingPageCondition a = new BaseLandingPageCondition(LandingPagePayCondition.INSTANCE, LandingPageFlushCondition.INSTANCE);

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        if (LandingPageClientExperimentValueV2670.INSTANCE.getFrescoOpt()) {
            return this.a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        if (LandingPageClientExperimentValueV2670.INSTANCE.getFrescoOpt()) {
            return this.a.getPriority();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        if (LandingPageClientExperimentValueV2670.INSTANCE.getFrescoOpt() && (getState() & 3) == 0) {
            return ScheduleType.NORMAL_DEFAULT;
        }
        return ScheduleType.IMMEDIATELY;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        InterfaceC1238670iEI interfaceC1238670iEI;
        C1238650iEG c1238650iEG = C1238660iEH.LIZ;
        if (c1238650iEG.LIZ == null && (interfaceC1238670iEI = c1238650iEG.LIZIZ) != null) {
            c1238650iEG.LIZ = interfaceC1238670iEI.getImagePipelineConfig();
        }
        Fresco.getDraweeControllerBuilderSupplier();
    }
}
