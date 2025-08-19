package com.bytedance.live.artist.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

@DebugMetadata(c = "com.bytedance.live.artist.core.CoreEngine$update$1", f = "CoreEngine.kt", i = {0}, l = {107}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class CoreEngine$update$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ float $deltaTimeInMs;
    public Object L$0;
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ CoreEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreEngine$update$1(CoreEngine coreEngine, float f, Continuation continuation) {
        super(2, continuation);
        this.this$0 = coreEngine;
        this.$deltaTimeInMs = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoreEngine$update$1 coreEngine$update$1 = new CoreEngine$update$1(this.this$0, this.$deltaTimeInMs, continuation);
        coreEngine$update$1.p$ = (CoroutineScope) obj;
        return coreEngine$update$1;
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
            Channel<Float> channel = this.this$0.LJIIIZ;
            Float fBoxFloat = Boxing.boxFloat(this.$deltaTimeInMs);
            this.L$0 = coroutineScope;
            this.label = 1;
            if (channel.send(fBoxFloat, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
