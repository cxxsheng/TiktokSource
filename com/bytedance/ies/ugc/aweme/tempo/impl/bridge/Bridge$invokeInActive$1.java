package com.bytedance.ies.ugc.aweme.tempo.impl.bridge;

import X.AbstractC812540VnN;
import X.C1868210ybg;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.tempo.impl.bridge.Bridge$invokeInActive$1", f = "Bridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class Bridge$invokeInActive$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object[] $args;
    public final /* synthetic */ FunctionToken $this_invokeInActive;
    public int label;
    public final /* synthetic */ AbstractC812540VnN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bridge$invokeInActive$1(AbstractC812540VnN abstractC812540VnN, FunctionToken functionToken, Object[] objArr, Continuation<? super Bridge$invokeInActive$1> continuation) {
        super(1, continuation);
        this.this$0 = abstractC812540VnN;
        this.$this_invokeInActive = functionToken;
        this.$args = objArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Bridge$invokeInActive$1(this.this$0, this.$this_invokeInActive, this.$args, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Card card;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868210ybg c1868210ybg = this.this$0.LIZ;
            Object obj2 = null;
            if (c1868210ybg != null) {
                obj2 = c1868210ybg.LJFF;
            }
            if ((obj2 instanceof Card) && (card = (Card) obj2) != null && card.LJI()) {
                FunctionToken functionToken = this.$this_invokeInActive;
                Object[] objArr = this.$args;
                functionToken.invoke(Arrays.copyOf(objArr, objArr.length));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
