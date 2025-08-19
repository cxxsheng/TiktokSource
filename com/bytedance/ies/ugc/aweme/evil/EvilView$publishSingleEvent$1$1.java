package com.bytedance.ies.ugc.aweme.evil;

import X.C0UPQ;
import X.C802890VUu;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS148S1200000_19;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.EvilView$publishSingleEvent$1$1", f = "EvilView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class EvilView$publishSingleEvent$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ALambdaS148S1200000_19 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvilView$publishSingleEvent$1$1(ALambdaS148S1200000_19 aLambdaS148S1200000_19, Continuation continuation) {
        super(1, continuation);
        this.this$0 = aLambdaS148S1200000_19;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new EvilView$publishSingleEvent$1$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Card card = ((EvilView) this.this$0.l2).getCard();
            Integer numBoxInt = null;
            if (card == null || card.LIZ.getValue() == null) {
                return null;
            }
            ALambdaS148S1200000_19 aLambdaS148S1200000_19 = this.this$0;
            C0UPQ c0upq = new C0UPQ(aLambdaS148S1200000_19.s0, (Map) aLambdaS148S1200000_19.l1);
            Card card2 = ((EvilView) aLambdaS148S1200000_19.l2).getCard();
            if (card2 != null) {
                numBoxInt = Boxing.boxInt(card2.hashCode());
            }
            C802890VUu.LIZ(c0upq, String.valueOf(numBoxInt));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
