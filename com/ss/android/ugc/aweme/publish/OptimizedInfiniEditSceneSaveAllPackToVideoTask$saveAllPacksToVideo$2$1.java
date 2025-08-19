package com.ss.android.ugc.aweme.publish;

import X.AbstractC752550TXe;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1", f = "OptimizedInfiniEditSceneSaveAllPackToVideoTask.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_16, 56}, m = "invokeSuspend", n = {"$this$launch", "downloadEffectJob", "start"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
public final class OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<AbstractC752550TXe> $cont;
    public final /* synthetic */ CreationData $creationData;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ OptimizedInfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1(CancellableContinuation<? super AbstractC752550TXe> cancellableContinuation, OptimizedInfiniEditSceneSaveAllPackToVideoTask optimizedInfiniEditSceneSaveAllPackToVideoTask, CreationData creationData, Continuation<? super OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1> continuation) {
        super(2, continuation);
        this.$cont = cancellableContinuation;
        this.this$0 = optimizedInfiniEditSceneSaveAllPackToVideoTask;
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1 optimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1 = new OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1(this.$cont, this.this$0, this.$creationData, continuation);
        optimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1.L$0 = obj;
        return optimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r18
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r4 = r17
            int r0 = r4.label
            java.lang.String r5 = "saveAllPacksToVideo"
            r2 = 2
            r9 = 0
            r6 = 1
            if (r0 == 0) goto L3b
            if (r0 == r6) goto L68
            if (r0 != r2) goto Lc4
            kotlin.ResultKt.throwOnFailure(r1)
        L18:
            if (r1 != 0) goto Lb1
            X.15wp r1 = X.C20726415wp.LIZIZ
            java.lang.String r0 = "infini compileToVideo failed, due to timeout!"
            X.C1G59.LJII(r1, r5, r0)
            kotlinx.coroutines.CancellableContinuation<X.0TXe> r0 = r4.$cont
            boolean r0 = r0.isActive()
            if (r0 == 0) goto L38
            kotlinx.coroutines.CancellableContinuation<X.0TXe> r2 = r4.$cont
            X.0GE5 r1 = new X.0GE5
            java.lang.String r0 = "compile2video_timeout"
            r1.<init>(r0)
            kotlin.Result.m1866constructorimpl(r1)
            r2.resumeWith(r1)
        L38:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3b:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r8 = r4.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            long r14 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$downloadEffectJob$1 r11 = new com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$downloadEffectJob$1
            com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask r0 = r4.this$0
            r11.<init>(r0, r9)
            r12 = 3
            r10 = r9
            r13 = r9
            kotlinx.coroutines.Deferred r13 = kotlinx.coroutines.BuildersKt.async$default(r8, r9, r10, r11, r12, r13)
            kotlinx.coroutines.Deferred[] r1 = new kotlinx.coroutines.Deferred[r6]
            r0 = 0
            r1[r0] = r13
            r4.L$0 = r8
            r4.L$1 = r13
            r4.J$0 = r14
            r4.label = r6
            java.lang.Object r0 = kotlinx.coroutines.AwaitKt.awaitAll(r1, r4)
            if (r0 != r3) goto L75
            return r3
        L68:
            long r14 = r4.J$0
            java.lang.Object r13 = r4.L$1
            kotlinx.coroutines.Deferred r13 = (kotlinx.coroutines.Deferred) r13
            java.lang.Object r8 = r4.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L75:
            X.15wp r7 = X.C20726415wp.LIZIZ
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "infini split compile total cost = "
            r6.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r14
            r6.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            X.C1G59.LIZLLL(r7, r5, r0)
            com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1 r10 = new com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$videoJob$1
            com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask r11 = r4.this$0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r12 = r4.$creationData
            r16 = r9
            r10.<init>(r11, r12, r13, r14, r16)
            r11 = 3
            r7 = r8
            r8 = r9
            r9 = r9
            r10 = r10
            r12 = r9
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r7, r8, r9, r10, r11, r12)
            r4.L$0 = r9
            r4.L$1 = r9
            r4.label = r2
            java.lang.Object r1 = r0.await(r4)
            if (r1 != r3) goto L18
            return r3
        Lb1:
            kotlinx.coroutines.CancellableContinuation<X.0TXe> r0 = r4.$cont
            boolean r0 = r0.isActive()
            if (r0 == 0) goto Lc1
            kotlinx.coroutines.CancellableContinuation<X.0TXe> r0 = r4.$cont
            kotlin.Result.m1866constructorimpl(r1)
            r0.resumeWith(r1)
        Lc1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
