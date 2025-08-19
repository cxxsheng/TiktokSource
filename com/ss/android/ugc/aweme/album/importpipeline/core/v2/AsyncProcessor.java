package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.C1880220yv3;
import X.C1880290yvA;
import X.InterfaceC376400EiZ;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public abstract class AsyncProcessor<T> extends TarotPipelineProcessor<T> {
    public final CoroutineScope LIZJ;
    public final TarotProcessorState LIZLLL;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor
    public final Object LIZJ(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, List<Pair<TarotProcessorScene, Deferred<Object>>> list, InterfaceC376400EiZ<T> interfaceC376400EiZ, Continuation<? super T> continuation) {
        return LJFF(this, c1880290yvA, c1880220yv3, list, interfaceC376400EiZ, continuation);
    }

    public abstract Object LIZLLL(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, T t2, Continuation<? super Unit> continuation);

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorState getState() {
        return this.LIZLLL;
    }

    public CoroutineDispatcher LJ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    }

    public List<TarotProcessorScene> LJI() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public AsyncProcessor(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZJ = scope;
        this.LIZLLL = TarotProcessorState.ASYNC_PROCESSING;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <T> java.lang.Object LJFF(com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor<T> r13, X.C1880290yvA r14, X.C1880220yv3 r15, java.util.List<kotlin.Pair<com.ss.android.ugc.aweme.album.TarotProcessorScene, kotlinx.coroutines.Deferred<java.lang.Object>>> r16, X.InterfaceC376400EiZ<T> r17, kotlin.coroutines.Continuation<? super T> r18) {
        /*
            r4 = r18
            r7 = r13
            r10 = r15
            r8 = r16
            r9 = r14
            r12 = r17
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$1
            if (r0 == 0) goto Lbf
            r3 = r4
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$1 r3 = (com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbf
            int r2 = r2 - r1
            r3.label = r2
        L1b:
            java.lang.Object r11 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 2
            r6 = 1
            if (r0 == 0) goto L2f
            if (r0 == r6) goto L6b
            if (r0 != r1) goto Lc6
            kotlin.ResultKt.throwOnFailure(r11)
        L2e:
            return r11
        L2f:
            kotlin.ResultKt.throwOnFailure(r11)
            X.0UAS r5 = X.C0UAS.LIZIZ
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tarot processor start async task "
            r4.append(r0)
            com.ss.android.ugc.aweme.album.TarotProcessorScene r0 = r7.LIZ()
            java.lang.String r0 = r0.getScene()
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r5, r0)
            r3.L$0 = r7
            r3.L$1 = r9
            r3.L$2 = r10
            r3.L$3 = r8
            r3.L$4 = r12
            r3.label = r6
            r13 = r7
            r14 = r9
            r15 = r10
            r16 = r8
            r17 = r12
            r18 = r3
            java.lang.Object r11 = super.LIZJ(r14, r15, r16, r17, r18)
            if (r11 != r2) goto L82
            return r2
        L6b:
            java.lang.Object r12 = r3.L$4
            X.0EiZ r12 = (X.InterfaceC376400EiZ) r12
            java.lang.Object r8 = r3.L$3
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r10 = r3.L$2
            X.0yv3 r10 = (X.C1880220yv3) r10
            java.lang.Object r9 = r3.L$1
            X.0yvA r9 = (X.C1880290yvA) r9
            java.lang.Object r7 = r3.L$0
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor r7 = (com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor) r7
            kotlin.ResultKt.throwOnFailure(r11)
        L82:
            r12.LIZJ(r7)
            X.0UAS r5 = X.C0UAS.LIZIZ
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tarot processor async task "
            r4.append(r0)
            com.ss.android.ugc.aweme.album.TarotProcessorScene r0 = r7.LIZ()
            java.lang.String r0 = r0.getScene()
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r5, r0)
            kotlinx.coroutines.CoroutineDispatcher r0 = r7.LJ()
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$2 r6 = new com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$2
            r13 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r3.L$0 = r13
            r3.L$1 = r13
            r3.L$2 = r13
            r3.L$3 = r13
            r3.L$4 = r13
            r3.label = r1
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r0, r6, r3)
            if (r11 != r2) goto L2e
            return r2
        Lbf:
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$1 r3 = new com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$1
            r3.<init>(r7, r4)
            goto L1b
        Lc6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor.LJFF(com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor, X.0yvA, X.0yv3, java.util.List, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
