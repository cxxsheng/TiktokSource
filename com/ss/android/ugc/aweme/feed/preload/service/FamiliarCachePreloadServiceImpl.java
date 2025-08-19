package com.ss.android.ugc.aweme.feed.preload.service;

import X.C08EA;
import X.C1023550cdK;
import X.C2132908Hc;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.performance.exp.FamiliarInflaterFixOpt;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarCachePreloadLegoTask;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedPreloadLegoTask;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedStatusViewInflate;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFragmentPreloadLogoTask;
import com.ss.android.ugc.aweme.familiar.performance.view.FeedFamiliarAsyncInflater;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFragmentPreCreateExp;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FamiliarCachePreloadServiceImpl implements IFamiliarCachePreloadService {
    public static volatile FamiliarCachePreloadServiceImpl LIZIZ;
    public FeedFamiliarAsyncInflater LIZ;

    public static FamiliarCachePreloadServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (FamiliarCachePreloadServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarCachePreloadServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final void LJIIJ() {
        C1023550cdK.LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.preload.service.FamiliarCachePreloadServiceImpl$getPreloadVideoLegoTask$1] */
    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final FamiliarCachePreloadServiceImpl$getPreloadVideoLegoTask$1 LJII() {
        return new LegoTask() { // from class: com.ss.android.ugc.aweme.feed.preload.service.FamiliarCachePreloadServiceImpl$getPreloadVideoLegoTask$1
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
            public final String key() {
                return "FamiliarPreloadAwemeVideoTask";
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ ProcessType process() {
                return ProcessType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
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
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final void LIZLLL() {
        FeedFamiliarAsyncInflater feedFamiliarAsyncInflaterLIZIZ = LIZIZ();
        if (feedFamiliarAsyncInflaterLIZIZ != null) {
            feedFamiliarAsyncInflaterLIZIZ.LJFF();
            this.LIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final void LJI() {
        FeedFamiliarAsyncInflater feedFamiliarAsyncInflaterLIZIZ = LIZIZ();
        if (feedFamiliarAsyncInflaterLIZIZ != null) {
            feedFamiliarAsyncInflaterLIZIZ.LJIIJ();
        }
    }

    public final FeedFamiliarAsyncInflater LIZIZ() {
        FeedFamiliarAsyncInflater feedFamiliarAsyncInflater;
        if (this.LIZ == null) {
            AhaUtil.Companion.activity().getClass();
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity == null) {
                feedFamiliarAsyncInflater = null;
            } else {
                feedFamiliarAsyncInflater = new FeedFamiliarAsyncInflater(mainActivity);
            }
            this.LIZ = feedFamiliarAsyncInflater;
        }
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final View LJIIIIZZ() {
        FeedFamiliarAsyncInflater feedFamiliarAsyncInflaterLIZIZ = LIZIZ();
        if (feedFamiliarAsyncInflaterLIZIZ == null || !feedFamiliarAsyncInflaterLIZIZ.hasView(R.layout.__res_0x7f0d0888)) {
            return null;
        }
        return feedFamiliarAsyncInflaterLIZIZ.LIZ(R.layout.__res_0x7f0d0888);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final List<LegoComponent> LJIIJJI() {
        ArrayList arrayList = new ArrayList();
        C2132908Hc.LIZ("commit");
        C08EA.LIZ("commit");
        if (((Boolean) FamiliarFragmentPreCreateExp.LIZ.getValue()).booleanValue()) {
            arrayList.add(new FamiliarFragmentPreloadLogoTask());
        }
        arrayList.add(new FamiliarCachePreloadLegoTask());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if ((FamiliarInflaterFixOpt.LIZ() & 2) > 0) {
                arrayList.add(new FamiliarFeedStatusViewInflate());
            } else if ((FamiliarInflaterFixOpt.LIZ() & 1) > 0) {
                arrayList.add(new FamiliarFeedPreloadLegoTask(new ALambdaS871S0100000_40(this, 123)));
                arrayList.add(new FamiliarFeedStatusViewInflate());
            } else {
                arrayList.add(new FamiliarFeedPreloadLegoTask(new ALambdaS871S0100000_40(LIZIZ(), 124)));
                arrayList.add(new FamiliarFeedStatusViewInflate());
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final void LIZJ(GsonBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.registerTypeAdapterFactory(new FamiliarFeedCollectionTypeAdapterFactory());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate] */
    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService
    public final View LJIIIZ(int i, Context context) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        FeedFamiliarAsyncInflater feedFamiliarAsyncInflaterLIZIZ = LIZIZ();
        if (feedFamiliarAsyncInflaterLIZIZ == null || !feedFamiliarAsyncInflaterLIZIZ.hasView(i) || (viewLIZ = feedFamiliarAsyncInflaterLIZIZ.LIZ(i)) == null) {
            X2CFragmentFeed x2CFragmentFeed = new X2CFragmentFeed();
            ?? r0 = (X2CBaseInflate) Lego.INSTANCE.getComponent(x2CFragmentFeed);
            if (r0 != 0) {
                x2CFragmentFeed = r0;
            }
            View view = x2CFragmentFeed.getView(context, i);
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            return view;
        }
        return viewLIZ;
    }
}
