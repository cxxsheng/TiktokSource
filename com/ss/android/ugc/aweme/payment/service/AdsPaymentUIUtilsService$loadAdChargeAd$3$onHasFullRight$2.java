package com.ss.android.ugc.aweme.payment.service;

import X.C1694220u53;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.service.AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$2", f = "AdsPaymentUIUtilsService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ HashMap<String, String> $mobParams;
    public final /* synthetic */ C1694220u53 $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$2(FragmentActivity fragmentActivity, C1694220u53 c1694220u53, HashMap<String, String> map, Continuation<? super AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$2> continuation) {
        super(2, continuation);
        this.$activity = fragmentActivity;
        this.$params = c1694220u53;
        this.$mobParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$2(this.$activity, this.$params, this.$mobParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Disposable disposable = PaymentMonitor.LIZ;
            FragmentActivity fragmentActivity = this.$activity;
            if (fragmentActivity != null) {
                numBoxInt = Boxing.boxInt(fragmentActivity.hashCode());
            } else {
                numBoxInt = null;
            }
            PaymentMonitor.LJIJ(String.valueOf(numBoxInt), this.$params.LIZLLL, this.$mobParams);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
