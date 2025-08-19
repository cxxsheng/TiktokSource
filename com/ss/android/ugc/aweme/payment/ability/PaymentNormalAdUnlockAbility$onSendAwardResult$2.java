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

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.ability.PaymentNormalAdUnlockAbility$onSendAwardResult$2", f = "PaymentNormalAdUnlockAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PaymentNormalAdUnlockAbility$onSendAwardResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PaymentNormalAdUnlockAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentNormalAdUnlockAbility$onSendAwardResult$2(PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility, Continuation<? super PaymentNormalAdUnlockAbility$onSendAwardResult$2> continuation) {
        super(2, continuation);
        this.this$0 = paymentNormalAdUnlockAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentNormalAdUnlockAbility$onSendAwardResult$2(this.this$0, continuation);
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
            PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility = this.this$0;
            QmiHandler.removeCallbacks2(paymentNormalAdUnlockAbility.LJJIJIL, paymentNormalAdUnlockAbility.LJJIJIIJIL);
            PaymentNormalAdUnlockAbility paymentNormalAdUnlockAbility2 = this.this$0;
            paymentNormalAdUnlockAbility2.LJJIJIL.postDelayed(paymentNormalAdUnlockAbility2.LJJIJIIJIL, 300L);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
