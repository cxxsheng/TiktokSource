package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$2", f = "PadHistoryPageLoadDataMiddleware.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$2(PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1, Continuation<? super PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$2> continuation) {
        super(2, continuation);
        this.this$0 = padHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$2(this.this$0, continuation);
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
            if (this.this$0.LIZLLL() && (job = this.this$0.LIZIZ) != null) {
                this.label = 1;
                if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
