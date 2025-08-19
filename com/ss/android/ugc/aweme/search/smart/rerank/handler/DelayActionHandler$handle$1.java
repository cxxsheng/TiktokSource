package com.ss.android.ugc.aweme.search.smart.rerank.handler;

import X.C1213000hYt;
import X.C1213190hZC;
import X.InterfaceC1213230hZG;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.smart.rerank.handler.DelayActionHandler$handle$1", f = "DelayActionHandler.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class DelayActionHandler$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> $callback;
    public final /* synthetic */ C1213190hZC<C1213000hYt> $chain;
    public int label;
    public final /* synthetic */ DelayActionHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelayActionHandler$handle$1(DelayActionHandler delayActionHandler, C1213190hZC<C1213000hYt> c1213190hZC, InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG, Continuation<? super DelayActionHandler$handle$1> continuation) {
        super(2, continuation);
        this.this$0 = delayActionHandler;
        this.$chain = c1213190hZC;
        this.$callback = interfaceC1213230hZG;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DelayActionHandler$handle$1(this.this$0, this.$chain, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            long j = this.this$0.LIZIZ;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$chain.LIZ(this.$callback);
        return Unit.INSTANCE;
    }
}
