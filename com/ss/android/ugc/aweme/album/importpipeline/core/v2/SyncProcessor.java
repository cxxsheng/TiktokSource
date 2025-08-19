package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.C1880220yv3;
import X.C1880290yvA;
import X.InterfaceC376400EiZ;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public abstract class SyncProcessor<T> extends TarotPipelineProcessor<T> {
    public final CoroutineScope LIZJ;
    public final TarotProcessorState LIZLLL;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor
    public final Object LIZJ(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, List<Pair<TarotProcessorScene, Deferred<Object>>> list, InterfaceC376400EiZ<T> interfaceC376400EiZ, Continuation<? super T> continuation) {
        return LJFF(this, c1880290yvA, c1880220yv3, list, interfaceC376400EiZ, continuation);
    }

    public abstract Object LIZLLL(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, T t2, InterfaceC376400EiZ<T> interfaceC376400EiZ, Continuation<? super T> continuation);

    public abstract Unit LJ(C1880290yvA c1880290yvA);

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorState getState() {
        return this.LIZLLL;
    }

    public SyncProcessor(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZJ = scope;
        this.LIZLLL = TarotProcessorState.ASYNC_PROCESSING;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <T> java.lang.Object LJFF(com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor<T> r8, X.C1880290yvA r9, X.C1880220yv3 r10, java.util.List<kotlin.Pair<com.ss.android.ugc.aweme.album.TarotProcessorScene, kotlinx.coroutines.Deferred<java.lang.Object>>> r11, X.InterfaceC376400EiZ<T> r12, kotlin.coroutines.Continuation<? super T> r13) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor.LJFF(com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor, X.0yvA, X.0yv3, java.util.List, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
