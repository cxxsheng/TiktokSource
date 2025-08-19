package com.ss.android.ugc.aweme.payment.feed;

import X.C1694220u53;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import io.reactivex.disposables.Disposable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feed.PaymentVideoDelegate$paymentStatusListener$1$onHasFullRight$2", f = "PaymentVideoDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PaymentVideoDelegate$paymentStatusListener$1$onHasFullRight$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1694220u53 $params;
    public int label;
    public final /* synthetic */ PaymentVideoDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentVideoDelegate$paymentStatusListener$1$onHasFullRight$2(PaymentVideoDelegate paymentVideoDelegate, C1694220u53 c1694220u53, Continuation<? super PaymentVideoDelegate$paymentStatusListener$1$onHasFullRight$2> continuation) {
        super(2, continuation);
        this.this$0 = paymentVideoDelegate;
        this.$params = c1694220u53;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentVideoDelegate$paymentStatusListener$1$onHasFullRight$2(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iHashCode;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Disposable disposable = PaymentMonitor.LIZ;
            FragmentActivity fragmentActivityLIZ = this.this$0.LIZ();
            if (fragmentActivityLIZ != null) {
                iHashCode = fragmentActivityLIZ.hashCode();
            } else {
                iHashCode = 0;
            }
            String strValueOf = String.valueOf(iHashCode);
            C1694220u53 c1694220u53 = this.$params;
            PaymentMonitor.LJIJ(strValueOf, c1694220u53.LIZLLL, c1694220u53.LJI);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
