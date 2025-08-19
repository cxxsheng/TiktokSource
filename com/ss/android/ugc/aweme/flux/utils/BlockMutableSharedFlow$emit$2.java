package com.ss.android.ugc.aweme.flux.utils;

import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow$emit$2", f = "BlockMutableSharedFlow.kt", i = {0, 0, 1, 1, 2}, l = {67, MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {"currentState", "$this$withLock_u24default$iv", "currentState", "$this$withLock_u24default$iv", "currentState"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
/* loaded from: classes2.dex */
public final class BlockMutableSharedFlow$emit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<T, Continuation<? super T>, Object> $block;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ BlockMutableSharedFlow<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlockMutableSharedFlow$emit$2(BlockMutableSharedFlow<T> blockMutableSharedFlow, Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super BlockMutableSharedFlow$emit$2> continuation) {
        super(2, continuation);
        this.this$0 = blockMutableSharedFlow;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlockMutableSharedFlow$emit$2(this.this$0, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r5 = 3
            r9 = 2
            r8 = 1
            r7 = 0
            if (r0 == 0) goto L59
            if (r0 == r8) goto L47
            if (r0 == r9) goto L3c
            if (r0 != r5) goto L9c
            java.lang.Object r4 = r10.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r3 = r10.L$1
            com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow r3 = (com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow) r3
            java.lang.Object r1 = r10.L$0
            kotlin.ResultKt.throwOnFailure(r11)
        L1f:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r2 = r4.next()
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            T r0 = r3.LIZJ
            r10.L$0 = r1
            r10.L$1 = r3
            r10.L$2 = r4
            r10.label = r5
            java.lang.Object r0 = r2.invoke(r1, r0, r10)
            if (r0 != r6) goto L1f
            return r6
        L3c:
            java.lang.Object r3 = r10.L$2
            com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow r3 = (com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow) r3
            java.lang.Object r2 = r10.L$1
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r1 = r10.L$0
            goto L88
        L47:
            java.lang.Object r4 = r10.L$3
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r3 = r10.L$2
            com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow r3 = (com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow) r3
            java.lang.Object r2 = r10.L$1
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r1 = r10.L$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L77
        L59:
            kotlin.ResultKt.throwOnFailure(r11)
            com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow<T> r0 = r10.this$0
            T r1 = r0.LIZJ
            com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow<T> r3 = r10.this$0
            kotlinx.coroutines.sync.Mutex r2 = r3.LIZIZ
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r4 = r10.$block
            r10.L$0 = r1
            r10.L$1 = r2
            r10.L$2 = r3
            r10.L$3 = r4
            r10.label = r8
            java.lang.Object r0 = r2.lock(r7, r10)
            if (r0 != r6) goto L77
            return r6
        L77:
            r10.L$0 = r1     // Catch: java.lang.Throwable -> La7
            r10.L$1 = r2     // Catch: java.lang.Throwable -> La7
            r10.L$2 = r3     // Catch: java.lang.Throwable -> La7
            r10.L$3 = r7     // Catch: java.lang.Throwable -> La7
            r10.label = r9     // Catch: java.lang.Throwable -> La7
            java.lang.Object r11 = r4.invoke(r1, r10)     // Catch: java.lang.Throwable -> La7
            if (r11 != r6) goto L8b
            goto La4
        L88:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> La5
        L8b:
            r3.LIZJ = r11     // Catch: java.lang.Throwable -> La5
            r2.unlock(r7)
            com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow<T> r3 = r10.this$0
            java.util.List<kotlin.jvm.functions.Function3<T, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object>> r0 = r3.LIZ
            java.util.Iterator r4 = r0.iterator()
            goto L1f
        L99:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La4:
            return r6
        La5:
            r0 = move-exception
            goto La8
        La7:
            r0 = move-exception
        La8:
            r2.unlock(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow$emit$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
