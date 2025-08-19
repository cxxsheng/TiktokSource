package com.bytedance.kmp.shopping.live.pop_card.card;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$startCountdown$1", f = "PopCardViewModel.kt", i = {0, 1}, l = {287, 290}, m = "invokeSuspend", n = {"remaining", "remaining"}, s = {"L$0", "L$0"})
/* loaded from: classes45.dex */
public final class PopCardViewModel$startCountdown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $endTime;
    public final /* synthetic */ Function3<Long, Function0<Unit>, Continuation<? super Unit>, Object> $onTick;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ long $step;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PopCardViewModel$startCountdown$1(long j, long j2, Function3<? super Long, ? super Function0<Unit>, ? super Continuation<? super Unit>, ? extends Object> function3, long j3, Continuation<? super PopCardViewModel$startCountdown$1> continuation) {
        super(2, continuation);
        this.$endTime = j;
        this.$startTime = j2;
        this.$onTick = function3;
        this.$step = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopCardViewModel$startCountdown$1(this.$endTime, this.$startTime, this.$onTick, this.$step, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public static Unit lambda$semisugar$invokeSuspend$lambda$0$0(Ref.LongRef longRef) {
        longRef.element = -1L;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004c -> B:7:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L4f
            if (r0 == r5) goto L3b
            if (r0 != r6) goto L62
            java.lang.Object r4 = r10.L$0
            kotlin.jvm.internal.Ref$LongRef r4 = (kotlin.jvm.internal.Ref.LongRef) r4
            kotlin.ResultKt.throwOnFailure(r11)
        L15:
            long r2 = r4.element
            long r0 = r10.$step
            long r2 = r2 - r0
            r4.element = r2
        L1c:
            long r0 = r4.element
            r8 = 0
            int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r2 < 0) goto L5f
            kotlin.jvm.functions.Function3<java.lang.Long, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r10.$onTick
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            Y.AObjectS487S0100000_4 r1 = new Y.AObjectS487S0100000_4
            r0 = 0
            r1.<init>(r4, r0)
            r10.L$0 = r4
            r10.label = r5
            java.lang.Object r0 = r3.invoke(r2, r1, r10)
            if (r0 != r7) goto L42
            return r7
        L3b:
            java.lang.Object r4 = r10.L$0
            kotlin.jvm.internal.Ref$LongRef r4 = (kotlin.jvm.internal.Ref.LongRef) r4
            kotlin.ResultKt.throwOnFailure(r11)
        L42:
            long r0 = r10.$step
            r10.L$0 = r4
            r10.label = r6
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r10)
            if (r0 != r7) goto L15
            return r7
        L4f:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.jvm.internal.Ref$LongRef r4 = new kotlin.jvm.internal.Ref$LongRef
            r4.<init>()
            long r2 = r10.$endTime
            long r0 = r10.$startTime
            long r2 = r2 - r0
            r4.element = r2
            goto L1c
        L5f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L62:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$startCountdown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
