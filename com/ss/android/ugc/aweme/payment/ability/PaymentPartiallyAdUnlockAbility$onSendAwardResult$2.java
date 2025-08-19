package com.ss.android.ugc.aweme.payment.ability;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.ability.PaymentPartiallyAdUnlockAbility$onSendAwardResult$2", f = "PaymentPartiallyAdUnlockAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PaymentPartiallyAdUnlockAbility$onSendAwardResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PaymentPartiallyAdUnlockAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentPartiallyAdUnlockAbility$onSendAwardResult$2(PaymentPartiallyAdUnlockAbility paymentPartiallyAdUnlockAbility, Continuation<? super PaymentPartiallyAdUnlockAbility$onSendAwardResult$2> continuation) {
        super(2, continuation);
        this.this$0 = paymentPartiallyAdUnlockAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentPartiallyAdUnlockAbility$onSendAwardResult$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            String strLJJIJLIJ = this.this$0.LJJIJLIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResultBack: start toast ");
            sb.append(this.this$0.LJJIIZ);
            ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
            PaymentPartiallyAdUnlockAbility paymentPartiallyAdUnlockAbility = this.this$0;
            QmiHandler.removeCallbacks2(paymentPartiallyAdUnlockAbility.LJJIJIL, paymentPartiallyAdUnlockAbility.LJJIJIIJIL);
            PaymentPartiallyAdUnlockAbility paymentPartiallyAdUnlockAbility2 = this.this$0;
            paymentPartiallyAdUnlockAbility2.LJJIJIL.postDelayed(paymentPartiallyAdUnlockAbility2.LJJIJIIJIL, 300L);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
