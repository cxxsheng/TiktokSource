package com.ss.android.ugc.aweme.shortvideo.payment;

import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI;
import com.ss.android.ugc.aweme.shortvideo.payment.model.QueryAuthorSettingsResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI$getPaymentSetting$1", f = "PaymentSettingAPI.kt", i = {}, l = {142, 142}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentSettingAPI$getPaymentSetting$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends QueryAuthorSettingsResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $settingKeys;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentSettingAPI$getPaymentSetting$1(String str, Continuation<? super PaymentSettingAPI$getPaymentSetting$1> continuation) {
        super(2, continuation);
        this.$settingKeys = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PaymentSettingAPI$getPaymentSetting$1 paymentSettingAPI$getPaymentSetting$1 = new PaymentSettingAPI$getPaymentSetting$1(this.$settingKeys, continuation);
        paymentSettingAPI$getPaymentSetting$1.L$0 = obj;
        return paymentSettingAPI$getPaymentSetting$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends QueryAuthorSettingsResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<QueryAuthorSettingsResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<QueryAuthorSettingsResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            PaymentSettingAPI.API api = (PaymentSettingAPI.API) PaymentSettingAPI.LIZIZ.getValue();
            String str = this.$settingKeys;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = api.getPaymentSetting(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        Result resultM1865boximpl = Result.m1865boximpl(obj);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
