package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet;

import X.C19873212iV;
import X.InterfaceC19892912lg;
import X.InterfaceC20134313jW;
import Y.AConsumerS126S0100000_39;
import Y.AContinuationS684S0100000_39;
import android.content.Context;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.SwitchNetSetting;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SwitchNetTask implements LegoTask {
    public static int d;
    public static boolean e;
    public long a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public static final Lazy<InterfaceC19892912lg> c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS337S0000000_39.get$arr$(554));
    public static final AtomicBoolean f = new AtomicBoolean();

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
            callScope.getCallResult().value = WorkType.BACKGROUND;
        }
        return (WorkType) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!f.compareAndSet(false, true) || !SwitchNetSetting.INSTANCE.isEnable()) {
            return;
        }
        AppMonitor.INSTANCE.getActivityStoppedOb().subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(210), 129));
        C19873212iV.LIZ().LJIIIIZZ(new InterfaceC20134313jW() { // from class: X.12iU
            @Override // X.InterfaceC20134313jW
            public final void LJFF(BlockType blockType, boolean z) {
                long j;
                Intrinsics.checkNotNullParameter(blockType, "blockType");
                if (this.LIZ.b.compareAndSet(false, true)) {
                    Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
                    int i = SwitchNetTask.d;
                    if (i != 6 && i != 0 && i != 1) {
                        if (System.currentTimeMillis() - this.LIZ.a > 60000) {
                            if (SwitchNetTask.d == 5) {
                                j = PageSessionHandleDelay.DEFAULT;
                            } else {
                                j = 0;
                            }
                            Task.delay(j).continueWith(new AContinuationS684S0100000_39(this.LIZ, 1), ThreadPoolHelper.getIOExecutor());
                            return;
                        }
                        return;
                    }
                    this.LIZ.b.set(false);
                }
            }
        });
    }
}
