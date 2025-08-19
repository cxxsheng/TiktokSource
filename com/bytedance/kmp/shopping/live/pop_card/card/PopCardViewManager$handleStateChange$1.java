package com.bytedance.kmp.shopping.live.pop_card.card;

import X.C0FG4;
import X.C0FGB;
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

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager$handleStateChange$1", f = "PopCardViewManager.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PopCardViewManager$handleStateChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0FG4 $newState;
    public int label;
    public final /* synthetic */ PopCardViewManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardViewManager$handleStateChange$1(PopCardViewManager popCardViewManager, C0FG4 c0fg4, Continuation<? super PopCardViewManager$handleStateChange$1> continuation) {
        super(2, continuation);
        this.this$0 = popCardViewManager;
        this.$newState = c0fg4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopCardViewManager$handleStateChange$1(this.this$0, this.$newState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        C0FGB c0fgb;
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
            PopCardViewManager popCardViewManager = this.this$0;
            C0FG4 c0fg4 = popCardViewManager.LJFF;
            if (c0fg4 != null && (c0fgb = c0fg4.LIZ) != null) {
                str = c0fgb.LIZ;
            } else {
                str = null;
            }
            popCardViewManager.LIZIZ(str, this.$newState.LIZIZ);
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LIZ(this.$newState.LIZ);
        return Unit.INSTANCE;
    }
}
