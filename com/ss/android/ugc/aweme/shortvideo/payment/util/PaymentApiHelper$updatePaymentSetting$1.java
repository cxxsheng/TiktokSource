package com.ss.android.ugc.aweme.shortvideo.payment.util;

import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper$updatePaymentSetting$1", f = "PaymentApiHelper.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentApiHelper$updatePaymentSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $onFailure;
    public final /* synthetic */ Function0<Unit> $onSuccess;
    public final /* synthetic */ String $settings;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentApiHelper$updatePaymentSetting$1(String str, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super PaymentApiHelper$updatePaymentSetting$1> continuation) {
        super(2, continuation);
        this.$settings = str;
        this.$onSuccess = function0;
        this.$onFailure = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentApiHelper$updatePaymentSetting$1(this.$settings, this.$onSuccess, this.$onFailure, continuation);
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
            Lazy lazy = PaymentSettingAPI.LIZ;
            Flow flowLJ = PaymentSettingAPI.LJ(this.$settings);
            final Function0<Unit> function0 = this.$onSuccess;
            final Function0<Unit> function02 = this.$onFailure;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08vm
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    if (Result.m1873isSuccessimpl(((Result) obj2).m1875unboximpl())) {
                        function0.invoke();
                    } else {
                        function02.invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLJ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
