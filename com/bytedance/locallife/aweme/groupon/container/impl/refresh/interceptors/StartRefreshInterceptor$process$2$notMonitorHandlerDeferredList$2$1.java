package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.C972310bIg;
import X.C972460bIv;
import X.C973600bKl;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.StartRefreshInterceptor$process$2$notMonitorHandlerDeferredList$2$1", f = "StartRefreshInterceptor.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class StartRefreshInterceptor$process$2$notMonitorHandlerDeferredList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C972310bIg>, Object> {
    public final /* synthetic */ GrouponRefreshHandler<?, ?> $it;
    public final /* synthetic */ C972460bIv $trace;
    public int label;
    public final /* synthetic */ StartRefreshInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartRefreshInterceptor$process$2$notMonitorHandlerDeferredList$2$1(GrouponRefreshHandler<?, ?> grouponRefreshHandler, StartRefreshInterceptor startRefreshInterceptor, C972460bIv c972460bIv, Continuation<? super StartRefreshInterceptor$process$2$notMonitorHandlerDeferredList$2$1> continuation) {
        super(2, continuation);
        this.$it = grouponRefreshHandler;
        this.this$0 = startRefreshInterceptor;
        this.$trace = c972460bIv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StartRefreshInterceptor$process$2$notMonitorHandlerDeferredList$2$1(this.$it, this.this$0, this.$trace, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C972310bIg> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            GrouponRefreshHandler<?, ?> grouponRefreshHandler = this.$it;
            C973600bKl c973600bKl = this.this$0.LIZIZ;
            C972460bIv c972460bIv = this.$trace;
            this.label = 1;
            obj = grouponRefreshHandler.LIZIZ(c973600bKl, c972460bIv, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
