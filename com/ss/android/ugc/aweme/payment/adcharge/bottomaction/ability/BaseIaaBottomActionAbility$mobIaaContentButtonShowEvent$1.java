package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability;

import X.C03O8;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility$mobIaaContentButtonShowEvent$1", f = "BaseIaaBottomActionAbility.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseIaaBottomActionAbility$mobIaaContentButtonShowEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C03O8 $mobChain;
    public int label;
    public final /* synthetic */ BaseIaaBottomActionAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIaaBottomActionAbility$mobIaaContentButtonShowEvent$1(BaseIaaBottomActionAbility baseIaaBottomActionAbility, C03O8 c03o8, Continuation<? super BaseIaaBottomActionAbility$mobIaaContentButtonShowEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = baseIaaBottomActionAbility;
        this.$mobChain = c03o8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseIaaBottomActionAbility$mobIaaContentButtonShowEvent$1(this.this$0, this.$mobChain, continuation);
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
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseIaaBottomActionAbility baseIaaBottomActionAbility = this.this$0;
        if (baseIaaBottomActionAbility.b != null) {
            baseIaaBottomActionAbility.LIZJ(this.$mobChain);
        }
        return Unit.INSTANCE;
    }
}
