package com.ss.android.ugc.aweme.playlet.cinema.repository;

import X.C09I5;
import X.C1297240jkl;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.CacheType;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.repository.PlayletCinemaCardFeedRepository$getSeriesCardFeedList$1", f = "PlayletCinemaCardFeedRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class PlayletCinemaCardFeedRepository$getSeriesCardFeedList$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends PlayletCinemaResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $requestFrom;
    public final /* synthetic */ Map<String, String> $requestMonitorLogExtra;
    public final /* synthetic */ PlayletCinemaRequestType $requestType;
    public final /* synthetic */ Ref.LongRef $startRequestTime;
    public int label;
    public final /* synthetic */ PlayletCinemaCardFeedRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaCardFeedRepository$getSeriesCardFeedList$1(Ref.LongRef longRef, PlayletCinemaCardFeedRepository playletCinemaCardFeedRepository, String str, PlayletCinemaRequestType playletCinemaRequestType, Map<String, String> map, Continuation<? super PlayletCinemaCardFeedRepository$getSeriesCardFeedList$1> continuation) {
        super(2, continuation);
        this.$startRequestTime = longRef;
        this.this$0 = playletCinemaCardFeedRepository;
        this.$requestFrom = str;
        this.$requestType = playletCinemaRequestType;
        this.$requestMonitorLogExtra = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletCinemaCardFeedRepository$getSeriesCardFeedList$1(this.$startRequestTime, this.this$0, this.$requestFrom, this.$requestType, this.$requestMonitorLogExtra, continuation);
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
            this.$startRequestTime.element = System.currentTimeMillis();
            PlayletCinemaCardFeedRepository playletCinemaCardFeedRepository = this.this$0;
            String str = this.$requestFrom;
            playletCinemaCardFeedRepository.getClass();
            if (TextUtils.equals(str, "homepage_playlet_cinema") && this.$requestType == PlayletCinemaRequestType.INIT && this.$startRequestTime.element <= PlayletCinemaTabDataPreload.LIZJ) {
                C1297240jkl.LIZIZ("homepage_playlet_cinema").LIZJ(CacheType.PRELOAD.getValue());
                this.$requestMonitorLogExtra.put("is_cache", ProfileManager.VERSION);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
