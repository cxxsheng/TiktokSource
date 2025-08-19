package com.ss.android.ugc.aweme.smart;

import X.C13HJ;
import X.C1695730u7U;
import X.C19903112nK;
import X.C412230FzG;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.payment.api.EntertainmentPredictApi;
import com.ss.android.ugc.aweme.payment.api.EntertainmentPredictResponse;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.smart.EntertainmentServerPredictService$startPredict$response$1", f = "PlayletInsertAdPredictService.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class EntertainmentServerPredictService$startPredict$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EntertainmentPredictResponse>, Object> {
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ C19903112nK $param;
    public final /* synthetic */ Ref.LongRef $productId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntertainmentServerPredictService$startPredict$response$1(Aweme aweme, Ref.LongRef longRef, C19903112nK c19903112nK, Continuation<? super EntertainmentServerPredictService$startPredict$response$1> continuation) {
        super(2, continuation);
        this.$currentAweme = aweme;
        this.$productId = longRef;
        this.$param = c19903112nK;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntertainmentServerPredictService$startPredict$response$1(this.$currentAweme, this.$productId, this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EntertainmentPredictResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        int i;
        int duration;
        int i2;
        int i3;
        SeriesStatsStruct seriesStatsStruct;
        Object objTryPredict = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 == 1) {
                ResultKt.throwOnFailure(objTryPredict);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objTryPredict);
            EntertainmentPredictApi.LIZ.getClass();
            EntertainmentPredictApi entertainmentPredictApiLIZ = C412230FzG.LIZ();
            String strLJJJIL = C1695730u7U.LJJJIL(this.$currentAweme);
            long j2 = this.$productId.element;
            long seriesCurrentEpisode = this.$currentAweme.getSeriesCurrentEpisode();
            C19903112nK c19903112nK = this.$param;
            Intrinsics.checkNotNullParameter(c19903112nK, "<this>");
            if (c19903112nK.LIZIZ >= c19903112nK.LIZJ.size()) {
                i = 0;
            } else {
                PlayProgressStruct playProgressStruct = c19903112nK.LIZJ.get(c19903112nK.LIZIZ).playProgress;
                if (playProgressStruct != null) {
                    j = playProgressStruct.playProgress;
                } else {
                    j = 0;
                }
                i = (int) (j / 1000);
            }
            C19903112nK c19903112nK2 = this.$param;
            Intrinsics.checkNotNullParameter(c19903112nK2, "<this>");
            if (c19903112nK2.LIZIZ >= c19903112nK2.LIZJ.size()) {
                i2 = 0;
            } else {
                Video video = c19903112nK2.LIZJ.get(c19903112nK2.LIZIZ).getVideo();
                if (video != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                i2 = duration / 1000;
            }
            String strLIZ = C13HJ.LIZ(this.$param);
            String strLIZIZ = C13HJ.LIZIZ(this.$param);
            SeriesStructV2 seriesStructV2 = this.$currentAweme.seriesInfo;
            if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                i3 = (int) seriesStatsStruct.totalEpisode;
            } else {
                i3 = 0;
            }
            int i5 = !Intrinsics.areEqual(this.$param.LIZLLL, "playlet") ? 1 : 0;
            C19903112nK c19903112nK3 = this.$param;
            String str = c19903112nK3.LJ;
            int i6 = !Intrinsics.areEqual(c19903112nK3.LIZLLL, "playlet") ? 1 : 0;
            this.label = 1;
            objTryPredict = entertainmentPredictApiLIZ.tryPredict(strLJJJIL, j2, seriesCurrentEpisode, i, i2, strLIZ, strLIZIZ, i3, i5, str, "", "", i6, this);
            if (objTryPredict == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objTryPredict;
    }
}
