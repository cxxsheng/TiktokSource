package com.ss.android.ugc.aweme.feed.cocreate;

import X.C09I5;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.GetCoCreatorListResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel$pagingCoCreator$2", f = "GetCoCreatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GetCoCreatorViewModel$pagingCoCreator$2 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends GetCoCreatorListResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GetCoCreatorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCoCreatorViewModel$pagingCoCreator$2(GetCoCreatorViewModel getCoCreatorViewModel, Continuation<? super GetCoCreatorViewModel$pagingCoCreator$2> continuation) {
        super(3, continuation);
        this.this$0 = getCoCreatorViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends GetCoCreatorListResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<GetCoCreatorListResponse>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<GetCoCreatorListResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new GetCoCreatorViewModel$pagingCoCreator$2(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.b = false;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
