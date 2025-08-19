package com.ss.android.ugc.aweme.xtab.newtab.repository;

import X.C09I5;
import X.C09IA;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.repository.LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$2", f = "LiveTabFeedChannelFLowRepository.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$2 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends LiveTabFeedChannelResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$2(Continuation<? super LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends LiveTabFeedChannelResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<LiveTabFeedChannelResponse>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<LiveTabFeedChannelResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$2 liveTabFeedChannelFLowRepository$loadRevisitFromPreload$2 = new LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$2(continuation);
        liveTabFeedChannelFLowRepository$loadRevisitFromPreload$2.L$0 = flowCollector;
        liveTabFeedChannelFLowRepository$loadRevisitFromPreload$2.L$1 = th;
        return liveTabFeedChannelFLowRepository$loadRevisitFromPreload$2.invokeSuspend(Unit.INSTANCE);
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
            C09IA c09ia = new C09IA(new Exception((Throwable) this.L$1));
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(c09ia, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
