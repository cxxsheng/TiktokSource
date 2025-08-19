package com.ss.android.ugc.aweme.memories.ui.guide;

import X.C0LCR;
import X.C1387660m6b;
import X.C2268221DjV;
import X.C676990QaE;
import android.app.Application;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$queryCover$2$1", f = "PastMemoryLoadingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PastMemoryLoadingFragment$queryCover$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ CancellableContinuation<LocalData> $con;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PastMemoryLoadingFragment$queryCover$2$1(C676990QaE c676990QaE, CancellableContinuation<? super LocalData> cancellableContinuation, Continuation<? super PastMemoryLoadingFragment$queryCover$2$1> continuation) {
        super(2, continuation);
        this.$aggregationInfo = c676990QaE;
        this.$con = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PastMemoryLoadingFragment$queryCover$2$1(this.$aggregationInfo, this.$con, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0LCR.LIZ.getClass();
            C0LCR c0lcrLIZ = C1387660m6b.LIZ();
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            Pair<Boolean, LocalData> pairLJI = c0lcrLIZ.LJI(applicationLIZIZ, this.$aggregationInfo, new ALambdaS896S0100000_12((CancellableContinuation) this.$con, (CancellableContinuation<Object>) 550));
            if (pairLJI.getFirst().booleanValue() && pairLJI.getSecond() != null && this.$con.isActive()) {
                CancellableContinuation<LocalData> cancellableContinuation = this.$con;
                LocalData second = pairLJI.getSecond();
                Result.m1866constructorimpl(second);
                cancellableContinuation.resumeWith(second);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
