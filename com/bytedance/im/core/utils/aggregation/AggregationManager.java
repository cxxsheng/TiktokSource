package com.bytedance.im.core.utils.aggregation;

import X.C774030UHu;
import android.os.Handler;
import android.os.Message;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AggregationManager extends MultiInstanceBaseObject {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregationManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 102));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 103));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 101));
    }

    public final void g3(final BaseAggregationTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        AggregationTaskProcessor aggregationTaskProcessor = (AggregationTaskProcessor) ((Map) this.c.getValue()).get(task.LIZ());
        if (aggregationTaskProcessor == null) {
            return;
        }
        int i = C774030UHu.LIZ[aggregationTaskProcessor.k0().ordinal()];
        if (i != 1) {
            if (i == 2) {
                final ManualTriggerAggregation manualTriggerAggregation = (ManualTriggerAggregation) this.b.getValue();
                manualTriggerAggregation.getClass();
                Handler handler = (Handler) manualTriggerAggregation.b.getValue();
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.bytedance.im.core.utils.aggregation.ManualTriggerAggregation$aggregate$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            manualTriggerAggregation.h3(task);
                        }
                    });
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        final BaseAggregation baseAggregation = (BaseAggregation) this.a.getValue();
        baseAggregation.getClass();
        Handler handler2 = (Handler) baseAggregation.b.getValue();
        if (handler2 == null) {
            return;
        }
        handler2.post(new Runnable() { // from class: com.bytedance.im.core.utils.aggregation.BaseAggregation$aggregate$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLLLLLLIL;
                BaseAggregation baseAggregation2 = baseAggregation;
                BaseAggregationTask task2 = task;
                baseAggregation2.getClass();
                Intrinsics.checkNotNullParameter(task2, "task");
                AggregationManager aggregationManager = baseAggregation2.getAggregationManager();
                AggregationTrigger trigger = task2.LIZ();
                aggregationManager.getClass();
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                AggregationTaskProcessor aggregationTaskProcessor2 = (AggregationTaskProcessor) ((Map) aggregationManager.c.getValue()).get(trigger);
                if (aggregationTaskProcessor2 == null) {
                    jLLLLLLIL = 2000;
                } else {
                    jLLLLLLIL = aggregationTaskProcessor2.LLLLLLIL(task2);
                }
                baseAggregation.h3(task);
                if (jLLLLLLIL > 0) {
                    BaseAggregation baseAggregation3 = baseAggregation;
                    BaseAggregationTask baseAggregationTask = task;
                    AggregationManager aggregationManager2 = baseAggregation3.getAggregationManager();
                    AggregationTrigger trigger2 = baseAggregationTask.LIZ();
                    aggregationManager2.getClass();
                    Intrinsics.checkNotNullParameter(trigger2, "trigger");
                    AggregationTaskProcessor aggregationTaskProcessor3 = (AggregationTaskProcessor) ((Map) aggregationManager2.c.getValue()).get(trigger2);
                    if (aggregationTaskProcessor3 == null || !aggregationTaskProcessor3.y(baseAggregation3.i3(baseAggregationTask.LIZ()))) {
                        int iOrdinal = task.LIZ().ordinal();
                        Handler handler3 = (Handler) baseAggregation.b.getValue();
                        if (handler3 != null && !QmiHandler.hasMessages2(handler3, iOrdinal)) {
                            Message messageObtainMessage = handler3.obtainMessage(iOrdinal);
                            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                            handler3.sendMessageDelayed(messageObtainMessage, jLLLLLLIL);
                            return;
                        }
                        return;
                    }
                }
                baseAggregation.g3(task.LIZ());
            }
        });
    }

    public final void h3(AggregationTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        AggregationTaskProcessor aggregationTaskProcessor = (AggregationTaskProcessor) ((Map) this.c.getValue()).get(trigger);
        if (aggregationTaskProcessor == null) {
            return;
        }
        int i = C774030UHu.LIZ[aggregationTaskProcessor.k0().ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((BaseAggregation) this.b.getValue()).g3(trigger);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ((BaseAggregation) this.a.getValue()).g3(trigger);
    }
}
