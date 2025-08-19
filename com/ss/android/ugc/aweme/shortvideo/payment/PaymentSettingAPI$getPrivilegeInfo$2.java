package com.ss.android.ugc.aweme.shortvideo.payment;

import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI$getPrivilegeInfo$2", f = "PaymentSettingAPI.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentSettingAPI$getPrivilegeInfo$2 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends SubscribePrivilegeInfoResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public PaymentSettingAPI$getPrivilegeInfo$2(Continuation<? super PaymentSettingAPI$getPrivilegeInfo$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends SubscribePrivilegeInfoResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<SubscribePrivilegeInfoResponse>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<SubscribePrivilegeInfoResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        PaymentSettingAPI$getPrivilegeInfo$2 paymentSettingAPI$getPrivilegeInfo$2 = new PaymentSettingAPI$getPrivilegeInfo$2(continuation);
        paymentSettingAPI$getPrivilegeInfo$2.L$0 = flowCollector;
        paymentSettingAPI$getPrivilegeInfo$2.L$1 = th;
        return paymentSettingAPI$getPrivilegeInfo$2.invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object objCreateFailure = ResultKt.createFailure((Throwable) this.L$1);
            Result.m1866constructorimpl(objCreateFailure);
            Result resultM1865boximpl = Result.m1865boximpl(objCreateFailure);
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
