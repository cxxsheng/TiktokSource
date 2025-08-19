package com.ss.android.ugc.aweme.commercialize.search.util;

import X.C877570YOa;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt$scheduleLazyJob$2", f = "SearchAdPerfMeasureUtils.kt", i = {0}, l = {51}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class SearchAdPerfMeasureUtilsKt$scheduleLazyJob$2 extends SuspendLambda implements Function2<C877570YOa, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C877570YOa, Unit> $realAction;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchAdPerfMeasureUtilsKt$scheduleLazyJob$2(Function1<? super C877570YOa, Unit> function1, Continuation<? super SearchAdPerfMeasureUtilsKt$scheduleLazyJob$2> continuation) {
        super(2, continuation);
        this.$realAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SearchAdPerfMeasureUtilsKt$scheduleLazyJob$2 searchAdPerfMeasureUtilsKt$scheduleLazyJob$2 = new SearchAdPerfMeasureUtilsKt$scheduleLazyJob$2(this.$realAction, continuation);
        searchAdPerfMeasureUtilsKt$scheduleLazyJob$2.L$0 = obj;
        return searchAdPerfMeasureUtilsKt$scheduleLazyJob$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C877570YOa c877570YOa, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c877570YOa, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C877570YOa c877570YOa;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Object obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                c877570YOa = obj2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C877570YOa c877570YOa2 = (C877570YOa) this.L$0;
            long jLongValue = c877570YOa2.LJIJ().getSecond().longValue();
            this.L$0 = c877570YOa2;
            this.label = 1;
            c877570YOa = c877570YOa2;
            if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$realAction.invoke(c877570YOa);
        return Unit.INSTANCE;
    }
}
