package com.ss.android.ugc.aweme.shortvideo.payment;

import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentUserItemsResponse;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI$getPaidUserItems$1", f = "PaymentSettingAPI.kt", i = {}, l = {158, 158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentSettingAPI$getPaidUserItems$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends PaymentUserItemsResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ String $cursor;
    public final /* synthetic */ long $userId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentSettingAPI$getPaidUserItems$1(int i, String str, long j, Continuation<? super PaymentSettingAPI$getPaidUserItems$1> continuation) {
        super(2, continuation);
        this.$count = i;
        this.$cursor = str;
        this.$userId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PaymentSettingAPI$getPaidUserItems$1 paymentSettingAPI$getPaidUserItems$1 = new PaymentSettingAPI$getPaidUserItems$1(this.$count, this.$cursor, this.$userId, continuation);
        paymentSettingAPI$getPaidUserItems$1.L$0 = obj;
        return paymentSettingAPI$getPaidUserItems$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends PaymentUserItemsResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<PaymentUserItemsResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<PaymentUserItemsResponse>> flowCollector, Continuation<? super Unit> continuation) {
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
            int i2 = this.$count;
            String str = this.$cursor;
            long j = this.$userId;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = api.getPaidUserItems(i2, str, j, this);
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
