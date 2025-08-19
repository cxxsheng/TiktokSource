package com.ss.android.ugc.aweme.shortvideo.payment;

import com.ss.android.ugc.aweme.shortvideo.payment.model.CheckResult;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentMusicCheckResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getMusicCheck$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {678}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentInfoSettingActivity$getMusicCheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PaymentInfoSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInfoSettingActivity$getMusicCheck$1(PaymentInfoSettingActivity paymentInfoSettingActivity, Continuation<? super PaymentInfoSettingActivity$getMusicCheck$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentInfoSettingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentInfoSettingActivity$getMusicCheck$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            Lazy lazy = PaymentSettingAPI.LIZ;
            PaymentSettingEnterParam paymentSettingEnterParam = this.this$0.e;
            if (paymentSettingEnterParam != null) {
                str = paymentSettingEnterParam.q;
            } else {
                str = null;
            }
            Flow flowLIZ = PaymentSettingAPI.LIZ(str);
            final PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.093x
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    Result result = (Result) obj2;
                    if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                        Object objM1875unboximpl = result.m1875unboximpl();
                        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                            objM1875unboximpl = null;
                        }
                        PaymentMusicCheckResponse paymentMusicCheckResponse = (PaymentMusicCheckResponse) objM1875unboximpl;
                        if (paymentMusicCheckResponse == null) {
                            paymentInfoSettingActivity.j4().u = CheckResult.NO_PASS.getValue();
                            return Unit.INSTANCE;
                        }
                        if (paymentMusicCheckResponse.status_code != 0) {
                            paymentInfoSettingActivity.j4().u = CheckResult.NO_PASS.getValue();
                            return Unit.INSTANCE;
                        }
                        C1389190m94 c1389190m94J4 = paymentInfoSettingActivity.j4();
                        String checkResult = paymentMusicCheckResponse.getCheckResult();
                        if (checkResult == null) {
                            checkResult = CheckResult.NO_PASS.getValue();
                        }
                        c1389190m94J4.u = checkResult;
                    } else {
                        paymentInfoSettingActivity.j4().u = CheckResult.NO_PASS.getValue();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
