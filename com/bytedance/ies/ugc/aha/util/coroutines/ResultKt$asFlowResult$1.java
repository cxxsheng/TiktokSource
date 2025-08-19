package com.bytedance.ies.ugc.aha.util.coroutines;

import X.C09I5;
import com.bytedance.retrofit2.Call;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [T] */
@DebugMetadata(c = "com.bytedance.ies.ugc.aha.util.coroutines.ResultKt$asFlowResult$1", f = "Result.kt", i = {}, l = {76, 78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ResultKt$asFlowResult$1<T> extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends T>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Call<T> $this_asFlowResult;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultKt$asFlowResult$1(Call<T> call, Continuation<? super ResultKt$asFlowResult$1> continuation) {
        super(2, continuation);
        this.$this_asFlowResult = call;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ResultKt$asFlowResult$1 resultKt$asFlowResult$1 = new ResultKt$asFlowResult$1(this.$this_asFlowResult, continuation);
        resultKt$asFlowResult$1.L$0 = obj;
        return resultKt$asFlowResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I5<? extends T>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(obj);
        } else {
            kotlin.ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            if (this.$this_asFlowResult.isExecuted()) {
                Call<T> callM625clone = this.$this_asFlowResult.m625clone();
                Intrinsics.checkNotNullExpressionValue(callM625clone, "clone(...)");
                C09I5 c09i5LIZIZ = ResultKt.LIZIZ(callM625clone);
                this.label = 1;
                if (flowCollector.emit(c09i5LIZIZ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                C09I5 c09i5LIZIZ2 = ResultKt.LIZIZ(this.$this_asFlowResult);
                this.label = 2;
                if (flowCollector.emit(c09i5LIZIZ2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
