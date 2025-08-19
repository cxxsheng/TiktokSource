package com.ss.android.ugc.aweme.lvideo.filter;

import X.C09I5;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterCategoryResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$loadCategory$1", f = "TheaterFilterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterFilterViewModel$loadCategory$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends FilterCategoryResponse>>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TheaterFilterViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterFilterViewModel$loadCategory$1(TheaterFilterViewModel theaterFilterViewModel, Continuation<? super TheaterFilterViewModel$loadCategory$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterFilterViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TheaterFilterViewModel$loadCategory$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends FilterCategoryResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<FilterCategoryResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<FilterCategoryResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.setState(AFLambdaS413S0000000_53.get$arr$(300));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
