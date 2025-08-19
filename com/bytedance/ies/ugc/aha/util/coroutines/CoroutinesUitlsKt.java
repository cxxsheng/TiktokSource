package com.bytedance.ies.ugc.aha.util.coroutines;

import Y.AConsumerS92S0100000_4;
import Y.AObjectS297S0100000_4;
import androidx.lifecycle.LifecycleCoroutineScope;
import io.reactivex.Observable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes45.dex */
public final class CoroutinesUitlsKt {
    public static final void LIZ(Flow flow, LifecycleCoroutineScope scope) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        scope.launchWhenCreated(new CoroutinesUitlsKt$launchWhenCreated$1(flow, null));
    }

    public static final <T> Job LIZIZ(Flow<? extends T> flow, LifecycleCoroutineScope scope) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return scope.launchWhenResumed(new CoroutinesUitlsKt$launchWhenResumed$1(flow, null));
    }

    public static final <T> Object LIZJ(Observable<T> observable, Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new AObjectS297S0100000_4(observable.subscribe(new AConsumerS92S0100000_4((Function1) new Function1<T, Unit>() { // from class: X.02SV
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Object obj) {
                CancellableContinuation<T> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(obj);
                cancellableContinuation.resumeWith(obj);
                return Unit.INSTANCE;
            }
        }, 5), new AConsumerS92S0100000_4((Function1) new Function1<Throwable, Unit>() { // from class: X.02SU
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Throwable th) {
                Throwable th2 = th;
                Continuation continuation2 = cancellableContinuationImpl;
                Intrinsics.checkNotNull(th2);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
                return Unit.INSTANCE;
            }
        }, 5)), 0));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
