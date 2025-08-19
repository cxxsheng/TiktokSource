package com.ss.android.ugc.aweme.follow.preload;

import X.AnonymousClass1401;
import X.C02IW;
import X.C143X;
import X.C202377140m;
import Y.AObjectS518S0100000_40;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FollowFeedPreloadTask implements LegoTask {
    public final FeedFollowAsyncInflater a;
    public final Function0<FeedFollowAsyncInflater> b;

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
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        FeedFollowAsyncInflater feedFollowAsyncInflater = this.a;
        Function0<FeedFollowAsyncInflater> followFeedInflaterProvider = this.b;
        Intrinsics.checkNotNullParameter(followFeedInflaterProvider, "followFeedInflaterProvider");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AnonymousClass1401.LIZ();
        if (C202377140m.LIZIZ) {
            C143X.LIZLLL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadViews enter, followFeedInflater=");
        sb.append(feedFollowAsyncInflater);
        C143X.LIZJ(StringBuilderCache.release(sb));
        if (((Boolean) BootFinishOptLowDeviceAB.LIZJ.getValue()).booleanValue()) {
            C143X.LIZJ("preloadViews disableFollowFeedPreload, return");
        } else if (C202377140m.LIZLLL) {
            FeedFollowAsyncInflater feedFollowAsyncInflaterInvoke = followFeedInflaterProvider.invoke();
            if (feedFollowAsyncInflaterInvoke != null) {
                feedFollowAsyncInflaterInvoke.LJIIIZ();
            }
        } else if (feedFollowAsyncInflater != null) {
            feedFollowAsyncInflater.LJIIIZ();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C02IW.LIZ = true;
        C02IW.LIZIZ = jCurrentTimeMillis2;
    }

    public FollowFeedPreloadTask(FeedFollowAsyncInflater feedFollowAsyncInflater, AObjectS518S0100000_40 inflaterProvider) {
        Intrinsics.checkNotNullParameter(inflaterProvider, "inflaterProvider");
        this.a = feedFollowAsyncInflater;
        this.b = inflaterProvider;
    }
}
