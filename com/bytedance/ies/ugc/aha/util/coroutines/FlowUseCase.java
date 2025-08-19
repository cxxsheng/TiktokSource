package com.bytedance.ies.ugc.aha.util.coroutines;

import X.C09I5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt;

/* loaded from: classes45.dex */
public abstract class FlowUseCase<P, R> {
    public final CoroutineDispatcher LIZ;

    public abstract Flow<C09I5<R>> LIZ(P p);

    public FlowUseCase(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.LIZ = coroutineDispatcher;
    }

    public final Flow<C09I5<R>> LIZIZ(P p) {
        return FlowKt.flowOn(FlowKt.cancellable(FlowKt.m3542catch(FlowKt__ErrorsKt.retry$default(LIZ(p), 3L, null, 2, null), new FlowUseCase$invoke$1(null))), this.LIZ);
    }
}
