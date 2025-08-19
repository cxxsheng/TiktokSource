package com.ss.android.ugc.aweme.ad.base.component.async;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent$onUnBind$4$1", f = "CoroutineAdFeedComponent.kt", i = {0}, l = {229}, m = "invokeSuspend", n = {"$this$async"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class CoroutineAdFeedComponent$onUnBind$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CoroutineContext>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CoroutineAdFeedComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineAdFeedComponent$onUnBind$4$1(CoroutineAdFeedComponent coroutineAdFeedComponent, Continuation<? super CoroutineAdFeedComponent$onUnBind$4$1> continuation) {
        super(2, continuation);
        this.this$0 = coroutineAdFeedComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutineAdFeedComponent$onUnBind$4$1 coroutineAdFeedComponent$onUnBind$4$1 = new CoroutineAdFeedComponent$onUnBind$4$1(this.this$0, continuation);
        coroutineAdFeedComponent$onUnBind$4$1.L$0 = obj;
        return coroutineAdFeedComponent$onUnBind$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CoroutineContext> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            CoroutineAdFeedComponent coroutineAdFeedComponent = this.this$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (coroutineAdFeedComponent.LJJZZI(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
        if (coroutineContext != null) {
            JobKt__JobKt.cancel$default(coroutineContext, (CancellationException) null, 1, (Object) null);
        }
        return coroutineScope.getCoroutineContext().minusKey(Job.Key);
    }
}
