package com.ss.android.ugc.aweme.legoImp.task;

import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingBaseCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FetchCombineSettingsTask extends BaseFetchCombineSettingsTask {
    public final BaseLandingPageCondition a;

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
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

    public FetchCombineSettingsTask() {
        LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
        LandingBaseCondition landingBaseCondition = landingPageConditions.get(1);
        Intrinsics.checkNotNull(landingBaseCondition);
        LandingBaseCondition landingBaseCondition2 = landingPageConditions.get(2);
        Intrinsics.checkNotNull(landingBaseCondition2);
        LandingBaseCondition landingBaseCondition3 = landingPageConditions.get(3);
        Intrinsics.checkNotNull(landingBaseCondition3);
        LandingBaseCondition landingBaseCondition4 = landingPageConditions.get(4);
        Intrinsics.checkNotNull(landingBaseCondition4);
        LandingBaseCondition landingBaseCondition5 = landingPageConditions.get(100);
        Intrinsics.checkNotNull(landingBaseCondition5);
        LandingBaseCondition landingBaseCondition6 = landingPageConditions.get(7);
        Intrinsics.checkNotNull(landingBaseCondition6);
        LandingBaseCondition landingBaseCondition7 = landingPageConditions.get(8);
        Intrinsics.checkNotNull(landingBaseCondition7);
        LandingBaseCondition landingBaseCondition8 = landingPageConditions.get(9);
        Intrinsics.checkNotNull(landingBaseCondition8);
        LandingBaseCondition landingBaseCondition9 = landingPageConditions.get(10);
        Intrinsics.checkNotNull(landingBaseCondition9);
        LandingBaseCondition landingBaseCondition10 = landingPageConditions.get(13);
        Intrinsics.checkNotNull(landingBaseCondition10);
        LandingBaseCondition landingBaseCondition11 = landingPageConditions.get(12);
        Intrinsics.checkNotNull(landingBaseCondition11);
        LandingBaseCondition landingBaseCondition12 = landingPageConditions.get(11);
        Intrinsics.checkNotNull(landingBaseCondition12);
        LandingBaseCondition landingBaseCondition13 = landingPageConditions.get(6);
        Intrinsics.checkNotNull(landingBaseCondition13);
        this.a = new BaseLandingPageCondition(landingBaseCondition, landingBaseCondition2, landingBaseCondition3, landingBaseCondition4, landingBaseCondition5, landingBaseCondition6, landingBaseCondition7, landingBaseCondition8, landingBaseCondition9, landingBaseCondition10, landingBaseCondition11, landingBaseCondition12, landingBaseCondition13);
    }
}
