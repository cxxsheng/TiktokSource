package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware;

import X.C2202131B0m;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$2", f = "PadRefreshHistoryDataMiddleware.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2202131B0m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$2(C2202131B0m c2202131B0m, Continuation<? super PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$2> continuation) {
        super(2, continuation);
        this.this$0 = c2202131B0m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Job job2 = this.this$0.LIZIZ;
            if (job2 != null && job2.isActive() && (job = this.this$0.LIZIZ) != null) {
                this.label = 1;
                if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
