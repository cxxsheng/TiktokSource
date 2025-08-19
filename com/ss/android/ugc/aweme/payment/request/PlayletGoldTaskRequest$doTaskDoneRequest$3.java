package com.ss.android.ugc.aweme.payment.request;

import X.C0GGN;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest$doTaskDoneRequest$3", f = "PlayletGoldTaskRequest.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PlayletGoldTaskRequest$doTaskDoneRequest$3 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends C0GGN>>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public PlayletGoldTaskRequest$doTaskDoneRequest$3(Continuation<? super PlayletGoldTaskRequest$doTaskDoneRequest$3> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends C0GGN>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<C0GGN>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<C0GGN>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        PlayletGoldTaskRequest$doTaskDoneRequest$3 playletGoldTaskRequest$doTaskDoneRequest$3 = new PlayletGoldTaskRequest$doTaskDoneRequest$3(continuation);
        playletGoldTaskRequest$doTaskDoneRequest$3.L$0 = flowCollector;
        playletGoldTaskRequest$doTaskDoneRequest$3.L$1 = th;
        return playletGoldTaskRequest$doTaskDoneRequest$3.invokeSuspend(Unit.INSTANCE);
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
