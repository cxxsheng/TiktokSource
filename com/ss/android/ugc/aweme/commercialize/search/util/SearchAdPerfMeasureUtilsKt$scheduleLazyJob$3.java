package com.ss.android.ugc.aweme.commercialize.search.util;

import X.C877570YOa;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt$scheduleLazyJob$3", f = "SearchAdPerfMeasureUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SearchAdPerfMeasureUtilsKt$scheduleLazyJob$3 extends SuspendLambda implements Function3<FlowCollector<? super C877570YOa>, Throwable, Continuation<? super Unit>, Object> {
    public int label;

    public SearchAdPerfMeasureUtilsKt$scheduleLazyJob$3(Continuation<? super SearchAdPerfMeasureUtilsKt$scheduleLazyJob$3> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super C877570YOa> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new SearchAdPerfMeasureUtilsKt$scheduleLazyJob$3(continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
