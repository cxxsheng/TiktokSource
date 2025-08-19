package com.ss.android.ugc.aweme.playlet.cinema.preload;

import X.C09I5;
import X.C1B0Z;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload$getCardFeedFlow$1", f = "PlayletCinemaTabDataPreload.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PlayletCinemaTabDataPreload$getCardFeedFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends PlayletCinemaResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1B0Z $callBack;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaTabDataPreload$getCardFeedFlow$1(C1B0Z c1b0z, Continuation<? super PlayletCinemaTabDataPreload$getCardFeedFlow$1> continuation) {
        super(2, continuation);
        this.$callBack = c1b0z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletCinemaTabDataPreload$getCardFeedFlow$1(this.$callBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends PlayletCinemaResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<PlayletCinemaResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<PlayletCinemaResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1B0Z c1b0z = this.$callBack;
            if (c1b0z != null) {
                c1b0z.onStart();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
