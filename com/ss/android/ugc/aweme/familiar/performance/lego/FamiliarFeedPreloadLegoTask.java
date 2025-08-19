package com.ss.android.ugc.aweme.familiar.performance.lego;

import X.C1025160cfv;
import X.C2132908Hc;
import X.C674802dT;
import android.content.Context;
import com.ss.android.ugc.aweme.experiment.App32BitPreloadOpt;
import com.ss.android.ugc.aweme.familiar.performance.exp.FamiliarFirstFrameDurationOptExp;
import com.ss.android.ugc.aweme.familiar.performance.view.FeedFamiliarAsyncInflater;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarFeedPreloadLegoTask implements LegoTask {
    public static final /* synthetic */ int b = 0;
    public final Function0<FeedFamiliarAsyncInflater> a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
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
    public final String key() {
        return "FamiliarFeedPreloadTask";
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        if ((FamiliarFirstFrameDurationOptExp.LIZ() & 1) != 0) {
            return -1;
        }
        return LegoTask.CC.$default$getPriority(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if ((FamiliarFirstFrameDurationOptExp.LIZ() & 16) != 0) {
                t2 = WorkType.SPARSE;
            } else {
                t2 = WorkType.BOOT_FINISH;
            }
            callResult.value = t2;
        }
        return (WorkType) callScope.getCallResult().value;
    }

    public FamiliarFeedPreloadLegoTask(Function0<FeedFamiliarAsyncInflater> asyncInflater) {
        Intrinsics.checkNotNullParameter(asyncInflater, "asyncInflater");
        this.a = asyncInflater;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if ((!FTPortraitExp.LIZ() || !FTPortraitBuildManager.LJI()) && !C674802dT.LIZ && !App32BitPreloadOpt.LIZ()) {
            C2132908Hc.LIZ("execute");
            FeedFamiliarAsyncInflater feedFamiliarAsyncInflaterInvoke = this.a.invoke();
            if (feedFamiliarAsyncInflaterInvoke != null) {
                feedFamiliarAsyncInflaterInvoke.LJIIJ();
            }
            C1025160cfv.LIZ = new SoftReference<>(new FamiliarFullFeedFragmentPanel());
        }
    }
}
