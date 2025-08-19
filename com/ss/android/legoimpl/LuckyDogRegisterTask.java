package com.ss.android.legoimpl;

import X.C1237930iD6;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.experiment.LuckySdkInitDelayOpt;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.condition.LandingPageFlushCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPagePayCondition;
import com.ss.android.ugc.aweme.lego.condition.MainIdleCondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2670;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2720;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LuckyDogRegisterTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        if (LandingPageClientExperimentValueV2670.INSTANCE.getLuckyDogOpt()) {
            return this.a.getPriority();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        Lazy lazy = LuckySdkInitDelayOpt.LIZIZ;
        if (((C1237930iD6) lazy.getValue()).LIZ() == 1) {
            return BootFinishCondition.INSTANCE;
        }
        if (((C1237930iD6) lazy.getValue()).LIZ() == 2) {
            return MainIdleCondition.INSTANCE;
        }
        if (LandingPageClientExperimentValueV2670.INSTANCE.getLuckyDogOpt()) {
            return this.a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        if (((C1237930iD6) LuckySdkInitDelayOpt.LIZIZ.getValue()).LIZIZ() == 1) {
            return ScheduleType.NORMAL_DEFAULT;
        }
        if (LandingPageClientExperimentValueV2670.INSTANCE.getLuckyDogOpt() && (LegoTask.CC.$default$getState(this) & 3) == 0) {
            return ScheduleType.NORMAL_DEFAULT;
        }
        return ScheduleType.IMMEDIATELY;
    }

    public LuckyDogRegisterTask() {
        BaseLandingPageCondition baseLandingPageCondition = new BaseLandingPageCondition(LandingPagePayCondition.INSTANCE, LandingPageFlushCondition.INSTANCE);
        this.a = baseLandingPageCondition;
        LandingPageClientExperimentValueV2720 landingPageClientExperimentValueV2720 = LandingPageClientExperimentValueV2720.INSTANCE;
        if (landingPageClientExperimentValueV2720.getLuckyDogOpt()) {
            LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
            baseLandingPageCondition.addCondition(landingPageConditions.get(9), landingPageConditions.get(8), landingPageConditions.get(7));
        }
        if (landingPageClientExperimentValueV2720.getLuckyDogChatOpt()) {
            baseLandingPageCondition.addCondition(LandingPageConditions.INSTANCE.get(10));
        }
        if (landingPageClientExperimentValueV2720.getLuckyDogLiveOpt()) {
            baseLandingPageCondition.addCondition(LandingPageConditions.INSTANCE.get(13));
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Application application;
        if (context instanceof Application) {
            application = (Application) context;
        } else {
            application = null;
        }
        if (application == null) {
            ALog.e("LuckyDogRegisterTask", "context is null");
            return;
        }
        ALog.i("LuckyDogRegisterTask", "获取service尝试执行");
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("执行service.tryInit，是否是主线程：");
            sb.append(Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
            ALog.i("LuckyDogRegisterTask", StringBuilderCache.release(sb));
            iLuckyDogServiceProviderLJIILJJIL.LJIILIIL(application, null, "LuckyDogRegisterTask");
        }
    }
}
