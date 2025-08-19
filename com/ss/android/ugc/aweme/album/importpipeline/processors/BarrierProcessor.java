package com.ss.android.ugc.aweme.album.importpipeline.processors;

import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotProcessorState;
import kotlin.coroutines.SafeContinuation;

/* loaded from: classes54.dex */
public final class BarrierProcessor<T> extends TarotPipelineProcessor<T> {
    public SafeContinuation LIZJ;
    public boolean LIZLLL;
    public final TarotProcessorState LJ = TarotProcessorState.ASYNC_PROCESSING;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.BarrierProcessorScene;
    }

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorState getState() {
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C1880290yvA r14, X.C1880220yv3 r15, java.util.List<kotlin.Pair<com.ss.android.ugc.aweme.album.TarotProcessorScene, kotlinx.coroutines.Deferred<java.lang.Object>>> r16, X.InterfaceC376400EiZ<T> r17, kotlin.coroutines.Continuation<? super T> r18) {
        /*
            r13 = this;
            r3 = r18
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor$process$1
            r7 = r13
            if (r0 == 0) goto Lc1
            r12 = r3
            com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor$process$1 r12 = (com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor$process$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc1
            int r2 = r2 - r1
            r12.label = r2
        L15:
            java.lang.Object r4 = r12.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r6 = 2
            r0 = 1
            if (r1 == 0) goto L5b
            if (r1 == r0) goto L53
            if (r1 != r6) goto Lc8
            java.lang.Object r3 = r12.L$1
            java.lang.Object r5 = r12.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L2c:
            X.0UAS r2 = X.C0UAS.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tarot processor sync task "
            r1.append(r0)
            r5.getClass()
            com.ss.android.ugc.aweme.album.TarotProcessorScene r0 = com.ss.android.ugc.aweme.album.TarotProcessorScene.BarrierProcessorScene
            java.lang.String r0 = r0.getScene()
            r1.append(r0)
            java.lang.String r0 = ", output"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
            return r3
        L53:
            java.lang.Object r5 = r12.L$0
            com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor r5 = (com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L70
        L5b:
            kotlin.ResultKt.throwOnFailure(r4)
            r12.L$0 = r7
            r12.label = r0
            r11 = r17
            r10 = r16
            r9 = r15
            r8 = r14
            java.lang.Object r4 = super.LIZJ(r8, r9, r10, r11, r12)
            if (r4 != r3) goto L6f
            return r3
        L6f:
            r5 = r7
        L70:
            X.0UAS r2 = X.C0UAS.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tarot processor Barrier task "
            r1.append(r0)
            r5.getClass()
            com.ss.android.ugc.aweme.album.TarotProcessorScene r0 = com.ss.android.ugc.aweme.album.TarotProcessorScene.BarrierProcessorScene
            java.lang.String r0 = r0.getScene()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
            r12.L$0 = r5
            r12.L$1 = r4
            r12.label = r6
            boolean r0 = r5.LIZLLL
            if (r0 == 0) goto L9d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L9a:
            if (r1 != r3) goto Lbe
            return r3
        L9d:
            kotlin.coroutines.SafeContinuation r1 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r12)
            r1.<init>(r0)
            r5.LIZJ = r1
            java.lang.Object r1 = r1.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lb5
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r12)
        Lb5:
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L9a
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L9a
        Lbe:
            r3 = r4
            goto L2c
        Lc1:
            com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor$process$1 r12 = new com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor$process$1
            r12.<init>(r7, r3)
            goto L15
        Lc8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor.LIZJ(X.0yvA, X.0yv3, java.util.List, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
