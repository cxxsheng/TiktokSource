package com.bytedance.live.artist.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

@DebugMetadata(c = "com.bytedance.live.artist.core.CoreEngine$submitAsyncTask$1", f = "CoreEngine.kt", i = {0}, l = {117}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class CoreEngine$submitAsyncTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Runnable $runnable;
    public Object L$0;
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ CoreEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreEngine$submitAsyncTask$1(CoreEngine coreEngine, Runnable runnable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = coreEngine;
        this.$runnable = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoreEngine$submitAsyncTask$1 coreEngine$submitAsyncTask$1 = new CoreEngine$submitAsyncTask$1(this.this$0, this.$runnable, continuation);
        coreEngine$submitAsyncTask$1.p$ = (CoroutineScope) obj;
        return coreEngine$submitAsyncTask$1;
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
            CoroutineScope coroutineScope = this.p$;
            Channel<Runnable> channel = this.this$0.LJII;
            if (channel != null) {
                Runnable runnable = this.$runnable;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (channel.send(runnable, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
