package com.ss.android.ugc.aweme.shortvideo.payment.util;

import X.InterfaceC2318008vv;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentMusicCheckResponse;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentMusicCheckUtils$getMusicCheckResponse$1", f = "PaymentApiExposeUtils.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentMusicCheckUtils$getMusicCheckResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC2318008vv $callback;
    public final /* synthetic */ String $musicId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentMusicCheckUtils$getMusicCheckResponse$1(String str, InterfaceC2318008vv interfaceC2318008vv, Continuation<? super PaymentMusicCheckUtils$getMusicCheckResponse$1> continuation) {
        super(2, continuation);
        this.$musicId = str;
        this.$callback = interfaceC2318008vv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentMusicCheckUtils$getMusicCheckResponse$1(this.$musicId, this.$callback, continuation);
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
            Flow flowLIZ = PaymentSettingAPI.LIZ(this.$musicId);
            final InterfaceC2318008vv interfaceC2318008vv = this.$callback;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08vu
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
                            interfaceC2318008vv.onFailure();
                            return Unit.INSTANCE;
                        }
                        if (paymentMusicCheckResponse.status_code != 0) {
                            interfaceC2318008vv.onFailure();
                            return Unit.INSTANCE;
                        }
                        interfaceC2318008vv.LIZ(paymentMusicCheckResponse);
                    } else {
                        interfaceC2318008vv.onFailure();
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
