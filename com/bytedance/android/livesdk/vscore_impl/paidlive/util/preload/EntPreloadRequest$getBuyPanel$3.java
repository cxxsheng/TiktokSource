package com.bytedance.android.livesdk.vscore_impl.paidlive.util.preload;

import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.android.livesdk.vscore_impl.paidlive.util.preload.EntPreloadRequest$getBuyPanel$3", f = "EntPreloadRequest.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EntPreloadRequest$getBuyPanel$3 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends JsonObject>>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public EntPreloadRequest$getBuyPanel$3(Continuation<? super EntPreloadRequest$getBuyPanel$3> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends JsonObject>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<JsonObject>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<JsonObject>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        EntPreloadRequest$getBuyPanel$3 entPreloadRequest$getBuyPanel$3 = new EntPreloadRequest$getBuyPanel$3(continuation);
        entPreloadRequest$getBuyPanel$3.L$0 = flowCollector;
        entPreloadRequest$getBuyPanel$3.L$1 = th;
        return entPreloadRequest$getBuyPanel$3.invokeSuspend(Unit.INSTANCE);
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
