package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel$collectTabCheck$1", f = "SearchAiEntityViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SearchAiEntityViewModel$collectTabCheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<SearchAiEntityViewModel.EvaluationTab, Unit> $block;
    public int label;
    public final /* synthetic */ SearchAiEntityViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchAiEntityViewModel$collectTabCheck$1(SearchAiEntityViewModel searchAiEntityViewModel, Function1<? super SearchAiEntityViewModel.EvaluationTab, Unit> function1, Continuation<? super SearchAiEntityViewModel$collectTabCheck$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAiEntityViewModel;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiEntityViewModel$collectTabCheck$1(this.this$0, this.$block, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StateFlow<SearchAiEntityViewModel.EvaluationTab> stateFlow = this.this$0.e;
            final Function1<SearchAiEntityViewModel.EvaluationTab, Unit> function1 = this.$block;
            FlowCollector<? super SearchAiEntityViewModel.EvaluationTab> flowCollector = new FlowCollector() { // from class: X.0EeE
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    function1.invoke(obj2);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
