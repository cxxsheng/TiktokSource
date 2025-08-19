package com.ss.android.ugc.aweme.compliance.api.utils;

import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.api.utils.TimingCloseUtilsKt$countDown$1", f = "TimingCloseUtils.kt", i = {0, 0, 1, 1}, l = {MotionEventCompat.AXIS_TILT, 26}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes45.dex */
public final class TimingCloseUtilsKt$countDown$1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $interval;
    public final /* synthetic */ int $total;
    public int I$0;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimingCloseUtilsKt$countDown$1(int i, long j, Continuation<? super TimingCloseUtilsKt$countDown$1> continuation) {
        super(2, continuation);
        this.$total = i;
        this.$interval = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimingCloseUtilsKt$countDown$1 timingCloseUtilsKt$countDown$1 = new TimingCloseUtilsKt$countDown$1(this.$total, this.$interval, continuation);
        timingCloseUtilsKt$countDown$1.L$0 = obj;
        return timingCloseUtilsKt$countDown$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0042 -> B:7:0x0018). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = -1
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L45
            if (r0 == r4) goto L2d
            if (r0 != r5) goto L52
            int r3 = r8.I$0
            java.lang.Object r2 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r9)
        L18:
            int r3 = r3 + (-1)
        L1a:
            if (r6 >= r3) goto L4f
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r8.L$0 = r2
            r8.I$0 = r3
            r8.label = r4
            java.lang.Object r0 = r2.emit(r0, r8)
            if (r0 != r7) goto L36
            return r7
        L2d:
            int r3 = r8.I$0
            java.lang.Object r2 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r9)
        L36:
            long r0 = r8.$interval
            r8.L$0 = r2
            r8.I$0 = r3
            r8.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
            if (r0 != r7) goto L18
            return r7
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r2 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            int r3 = r8.$total
            goto L1a
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.api.utils.TimingCloseUtilsKt$countDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
