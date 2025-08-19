package com.ss.android.ugc.aweme.playlet.cinema.repository;

import X.C09I5;
import X.C09IA;
import X.C21575419Oz;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.repository.PlayletCinemaCardFeedRepository$getSeriesCardFeedList$3", f = "PlayletCinemaCardFeedRepository.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class PlayletCinemaCardFeedRepository$getSeriesCardFeedList$3 extends SuspendLambda implements Function3<FlowCollector<? super C09I5<? extends PlayletCinemaResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $requestFrom;
    public final /* synthetic */ Map<String, String> $requestMonitorLogExtra;
    public final /* synthetic */ PlayletCinemaRequestType $requestType;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaCardFeedRepository$getSeriesCardFeedList$3(String str, PlayletCinemaRequestType playletCinemaRequestType, Map<String, String> map, Continuation<? super PlayletCinemaCardFeedRepository$getSeriesCardFeedList$3> continuation) {
        super(3, continuation);
        this.$requestFrom = str;
        this.$requestType = playletCinemaRequestType;
        this.$requestMonitorLogExtra = map;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends PlayletCinemaResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<PlayletCinemaResponse>>) flowCollector, th, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<PlayletCinemaResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        PlayletCinemaCardFeedRepository$getSeriesCardFeedList$3 playletCinemaCardFeedRepository$getSeriesCardFeedList$3 = new PlayletCinemaCardFeedRepository$getSeriesCardFeedList$3(this.$requestFrom, this.$requestType, this.$requestMonitorLogExtra, continuation);
        playletCinemaCardFeedRepository$getSeriesCardFeedList$3.L$0 = flowCollector;
        playletCinemaCardFeedRepository$getSeriesCardFeedList$3.L$1 = th;
        return playletCinemaCardFeedRepository$getSeriesCardFeedList$3.invokeSuspend(Unit.INSTANCE);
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
            Throwable th = (Throwable) this.L$1;
            C21575419Oz.LIZ("/aweme/v1/series/card/feed/", this.$requestFrom, false, this.$requestMonitorLogExtra, 0, String.valueOf(this.$requestType.getValue()), 0L, GeckoXAdapter.INVALID_BUCKET_ID, th.toString());
            C09IA c09ia = new C09IA(new Exception(th));
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(c09ia, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
