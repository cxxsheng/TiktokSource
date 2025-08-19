package com.ss.android.ugc.aweme.lvideo.filter;

import X.C09I5;
import X.C1G07;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterResultResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$searchFilms$4", f = "TheaterFilterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterFilterViewModel$searchFilms$4 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends FilterResultResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public int label;

    public TheaterFilterViewModel$searchFilms$4(Continuation<? super TheaterFilterViewModel$searchFilms$4> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends FilterResultResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<FilterResultResponse>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<FilterResultResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new TheaterFilterViewModel$searchFilms$4(continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EventBusWrapper.post(new C1G07("page_render_finish"));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
