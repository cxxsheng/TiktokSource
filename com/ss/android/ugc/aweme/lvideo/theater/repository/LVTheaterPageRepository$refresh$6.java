package com.ss.android.ugc.aweme.lvideo.theater.repository;

import X.C09I5;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$refresh$6", f = "LVTheaterPageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageRepository$refresh$6 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends RecommendResp>>, Throwable, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LVTheaterPageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageRepository$refresh$6(LVTheaterPageRepository lVTheaterPageRepository, Continuation<? super LVTheaterPageRepository$refresh$6> continuation) {
        super(3, continuation);
        this.this$0 = lVTheaterPageRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends RecommendResp>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<RecommendResp>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<RecommendResp>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new LVTheaterPageRepository$refresh$6(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LVTheaterPageRepository lVTheaterPageRepository = this.this$0;
            lVTheaterPageRepository.LJIIJJI = true;
            lVTheaterPageRepository.LIZ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
