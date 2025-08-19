package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.C1791010wbA;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit$scheduleNextCountDownComponent$1", f = "PzContinuousShowUnConsumeLimit.kt", i = {0, 0, 1, 1}, l = {118, 119}, m = "invokeSuspend", n = {"hasShowTime", "delayTime", "hasShowTime", "delayTime"}, s = {"J$0", "J$1", "J$0", "J$1"})
/* loaded from: classes30.dex */
public final class PzContinuousShowUnConsumeLimit$scheduleNextCountDownComponent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1791010wbA $nextCountDownTask;
    public long J$0;
    public long J$1;
    public int label;
    public final /* synthetic */ PzContinuousShowUnConsumeLimit this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzContinuousShowUnConsumeLimit$scheduleNextCountDownComponent$1(C1791010wbA c1791010wbA, PzContinuousShowUnConsumeLimit pzContinuousShowUnConsumeLimit, Continuation<? super PzContinuousShowUnConsumeLimit$scheduleNextCountDownComponent$1> continuation) {
        super(2, continuation);
        this.$nextCountDownTask = c1791010wbA;
        this.this$0 = pzContinuousShowUnConsumeLimit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzContinuousShowUnConsumeLimit$scheduleNextCountDownComponent$1(this.$nextCountDownTask, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r7 = 0
            r6 = 2
            r9 = 1
            if (r0 == 0) goto L58
            if (r0 == r9) goto L7c
            if (r0 != r6) goto Lb3
            long r2 = r10.J$1
            long r4 = r10.J$0
            kotlin.ResultKt.throwOnFailure(r11)
        L16:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "real remove component, cid:"
            r1.append(r0)
            X.0wbA r0 = r10.$nextCountDownTask
            java.lang.ref.WeakReference<X.0wb4> r0 = r0.LIZ
            java.lang.Object r0 = r0.get()
            X.0wb4 r0 = (X.InterfaceC1790950wb4) r0
            if (r0 == 0) goto L2f
            java.lang.String r7 = r0.id()
        L2f:
            r1.append(r7)
            java.lang.String r0 = ", delayTime:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", hasShowTime:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PzContinuousShowUnConsumeLimit"
            X.AbstractC1790550waQ.LIZLLL(r0, r1)
            com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit r1 = r10.this$0
            r0 = 0
            r1.LIZLLL = r0
            com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit r0 = r10.this$0
            r0.LJIIIZ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L58:
            kotlin.ResultKt.throwOnFailure(r11)
            long r4 = android.os.SystemClock.elapsedRealtime()
            X.0wbA r0 = r10.$nextCountDownTask
            long r0 = r0.LIZIZ
            long r4 = r4 - r0
            com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit r0 = r10.this$0
            long r2 = r0.LIZJ
            long r2 = r2 - r4
            r0 = 0
            long r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            r10.J$0 = r4
            r10.J$1 = r2
            r10.label = r9
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r10)
            if (r0 != r8) goto L83
            return r8
        L7c:
            long r2 = r10.J$1
            long r4 = r10.J$0
            kotlin.ResultKt.throwOnFailure(r11)
        L83:
            com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit r1 = r10.this$0
            X.0wbA r0 = r10.$nextCountDownTask
            r10.J$0 = r4
            r10.J$1 = r2
            r10.label = r6
            r1.getClass()
            java.lang.ref.WeakReference<X.0wb4> r0 = r0.LIZ
            java.lang.Object r6 = r0.get()
            X.0wb4 r6 = (X.InterfaceC1790950wb4) r6
            if (r6 == 0) goto Lb0
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit$realRemoveComponent$2$1 r0 = new com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit$realRemoveComponent$2$1
            r0.<init>(r6, r7)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r10)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lb0
        Lad:
            if (r1 != r8) goto L16
            return r8
        Lb0:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto Lad
        Lb3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit$scheduleNextCountDownComponent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
