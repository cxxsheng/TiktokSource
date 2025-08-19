package com.ss.android.ugc.aweme.payment.request;

import com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest$requestSendAward$3", f = "CustomizedFreeStrategyRequest.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CustomizedFreeStrategyRequest$requestSendAward$3 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends SendAwardResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public CustomizedFreeStrategyRequest$requestSendAward$3(Continuation<? super CustomizedFreeStrategyRequest$requestSendAward$3> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends SendAwardResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<SendAwardResponse>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<SendAwardResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        CustomizedFreeStrategyRequest$requestSendAward$3 customizedFreeStrategyRequest$requestSendAward$3 = new CustomizedFreeStrategyRequest$requestSendAward$3(continuation);
        customizedFreeStrategyRequest$requestSendAward$3.L$0 = flowCollector;
        customizedFreeStrategyRequest$requestSendAward$3.L$1 = th;
        return customizedFreeStrategyRequest$requestSendAward$3.invokeSuspend(Unit.INSTANCE);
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
