package com.ss.android.ugc.aweme.main.smartclient;

import X.C1267800izH;
import X.C1294050jfc;
import Y.ACallableS414S0100000_27;
import Y.AContinuationS663S0100000_12;
import android.content.Context;
import bolts.Task;
import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.Lego;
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
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SmartClientPreInitTask implements LegoTask {
    public static int b = -1;
    public static int c;
    public final String a = "PreInitTask";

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.lego.WorkType] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = WorkType.SPARSE;
        }
        return (WorkType) callScope.getCallResult().value;
    }

    public final void LIZ() {
        boolean zLIZLLL = C1294050jfc.LIZ().LIZLLL();
        if (!Lego.INSTANCE.isBootFinish() && !C1267800izH.LIZ && zLIZLLL) {
            if (c < 15) {
                SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delay check : bootFinishAttempts = ");
                sb.append(c);
                smartClientLog.i(str, StringBuilderCache.release(sb));
                Task<Void> taskDelay = Task.delay(300L);
                Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
                Intrinsics.checkNotNullExpressionValue(taskDelay.continueWith(new AContinuationS663S0100000_12(this, 18), Task.BACKGROUND_EXECUTOR), "continueWith(...)");
                return;
            }
            return;
        }
        Task.callInBackground(new ACallableS414S0100000_27(this, 26));
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
        smartClientLog.i(this.a, "enter run");
        if (SmartClientExperiment.isOpenSmartClient() && C1294050jfc.LIZ().LIZIZ()) {
            if (b == -1) {
                b = C1294050jfc.LIZ().LIZ();
            }
            Task<Void> taskDelay = Task.delay(b * 1000);
            Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
            Intrinsics.checkNotNullExpressionValue(taskDelay.continueWith(new AContinuationS663S0100000_12(this, 19), Task.BACKGROUND_EXECUTOR), "continueWith(...)");
            return;
        }
        smartClientLog.i(this.a, "isOpenSmartClient = false");
    }
}
