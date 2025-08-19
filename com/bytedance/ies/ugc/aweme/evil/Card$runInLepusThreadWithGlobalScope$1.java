package com.bytedance.ies.ugc.aweme.evil;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [E] */
@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.Card$runInLepusThreadWithGlobalScope$1", f = "Card.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class Card$runInLepusThreadWithGlobalScope$1<E> extends SuspendLambda implements Function1<Continuation<? super E>, Object> {
    public final /* synthetic */ Function1 $block;
    public int label;
    public final /* synthetic */ Card this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Card$runInLepusThreadWithGlobalScope$1(Card card, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.this$0 = card;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new Card$runInLepusThreadWithGlobalScope$1(this.this$0, this.$block, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((BaseContinuationImpl) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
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
            Card card = this.this$0;
            Function1 function1 = this.$block;
            this.label = 1;
            obj = card.LJIIIIZZ(this, function1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
