package com.ss.android.ugc.aweme.lvideo.filter.repo;

import X.C09I5;
import X.C2398709Li;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterResultResponse;
import com.ss.android.ugc.aweme.lvideo.filter.model.LoadMoreStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.repo.TheaterFilterRepository$queryFilms$3", f = "TheaterFilterRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterFilterRepository$queryFilms$3 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends FilterResultResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $loadMore;
    public int label;
    public final /* synthetic */ C2398709Li this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterFilterRepository$queryFilms$3(boolean z, C2398709Li c2398709Li, Continuation<? super TheaterFilterRepository$queryFilms$3> continuation) {
        super(3, continuation);
        this.$loadMore = z;
        this.this$0 = c2398709Li;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends FilterResultResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<FilterResultResponse>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<FilterResultResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new TheaterFilterRepository$queryFilms$3(this.$loadMore, this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$loadMore) {
                this.this$0.LJ = LoadMoreStatus.IDLE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
