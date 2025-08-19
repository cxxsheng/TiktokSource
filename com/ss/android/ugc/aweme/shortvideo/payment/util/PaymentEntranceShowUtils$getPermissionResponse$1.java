package com.ss.android.ugc.aweme.shortvideo.payment.util;

import X.InterfaceC2318208vx;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentEntranceShowUtils$getPermissionResponse$1", f = "PaymentApiExposeUtils.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentEntranceShowUtils$getPermissionResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC2318208vx $callback;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentEntranceShowUtils$getPermissionResponse$1(InterfaceC2318208vx interfaceC2318208vx, Continuation<? super PaymentEntranceShowUtils$getPermissionResponse$1> continuation) {
        super(2, continuation);
        this.$callback = interfaceC2318208vx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentEntranceShowUtils$getPermissionResponse$1(this.$callback, continuation);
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
            Flow flowLIZJ = PaymentSettingAPI.LIZJ(0);
            final InterfaceC2318208vx interfaceC2318208vx = this.$callback;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08vw
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    Result result = (Result) obj2;
                    if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                        Object objM1875unboximpl = result.m1875unboximpl();
                        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                            objM1875unboximpl = null;
                        }
                        PaymentChargePermissionResponse paymentChargePermissionResponse = (PaymentChargePermissionResponse) objM1875unboximpl;
                        if (paymentChargePermissionResponse == null) {
                            interfaceC2318208vx.onFailure();
                            return Unit.INSTANCE;
                        }
                        if (paymentChargePermissionResponse.status_code != 0) {
                            interfaceC2318208vx.onFailure();
                            return Unit.INSTANCE;
                        }
                        interfaceC2318208vx.LIZ(paymentChargePermissionResponse);
                    } else {
                        interfaceC2318208vx.onFailure();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLIZJ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
