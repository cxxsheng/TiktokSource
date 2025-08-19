package com.ss.android.ugc.aweme.ad.base.component.async;

import X.InterfaceC374620Efh;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent$offer$1", f = "CoroutineAdFeedComponent.kt", i = {}, l = {315}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CoroutineAdFeedComponent$offer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC374620Efh $lifecycle;
    public int label;
    public final /* synthetic */ CoroutineAdFeedComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineAdFeedComponent$offer$1(CoroutineAdFeedComponent coroutineAdFeedComponent, InterfaceC374620Efh interfaceC374620Efh, Continuation<? super CoroutineAdFeedComponent$offer$1> continuation) {
        super(2, continuation);
        this.this$0 = coroutineAdFeedComponent;
        this.$lifecycle = interfaceC374620Efh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutineAdFeedComponent$offer$1(this.this$0, this.$lifecycle, continuation);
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
            Channel<InterfaceC374620Efh> channel = this.this$0.A;
            if (channel != null) {
                InterfaceC374620Efh interfaceC374620Efh = this.$lifecycle;
                this.label = 1;
                if (channel.send(interfaceC374620Efh, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
