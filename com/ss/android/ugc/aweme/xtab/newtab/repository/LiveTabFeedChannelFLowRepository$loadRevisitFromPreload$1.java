package com.ss.android.ugc.aweme.xtab.newtab.repository;

import X.C09I5;
import X.C933560aIB;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.repository.LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$1", f = "LiveTabFeedChannelFLowRepository.kt", i = {0}, l = {75, 77}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends LiveTabFeedChannelResponse>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$1(Continuation<? super LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$1 liveTabFeedChannelFLowRepository$loadRevisitFromPreload$1 = new LiveTabFeedChannelFLowRepository$loadRevisitFromPreload$1(continuation);
        liveTabFeedChannelFLowRepository$loadRevisitFromPreload$1.L$0 = obj;
        return liveTabFeedChannelFLowRepository$loadRevisitFromPreload$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends LiveTabFeedChannelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<LiveTabFeedChannelResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<LiveTabFeedChannelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            Set<String> set = C933560aIB.LIZ;
            Deferred<? extends C09I5<LiveTabFeedChannelResponse>> deferred = C933560aIB.LJFF;
            if (deferred != null) {
                this.L$0 = flowCollector;
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (obj != null) {
            Set<String> set2 = C933560aIB.LIZ;
            C933560aIB.LJFF = null;
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
