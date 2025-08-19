package com.ss.android.ugc.aweme.payment.insert;

import X.C1695730u7U;
import X.C20028713Ic;
import X.C412230FzG;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.payment.api.EntertainmentPredictApi;
import com.ss.android.ugc.aweme.payment.api.EntertainmentPredictResponse;
import com.ss.ugc.aweme.AdSettingInfo;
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
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$3$response$2", f = "PlayletInsertAdUnionHelper.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class PlayletInsertAdUnionHelper$requestAd$3$response$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EntertainmentPredictResponse>, Object> {
    public final /* synthetic */ String $clientExtraParams;
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ C20028713Ic $param;
    public final /* synthetic */ Ref.LongRef $productId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInsertAdUnionHelper$requestAd$3$response$2(Aweme aweme, Ref.LongRef longRef, C20028713Ic c20028713Ic, String str, Continuation<? super PlayletInsertAdUnionHelper$requestAd$3$response$2> continuation) {
        super(2, continuation);
        this.$currentAweme = aweme;
        this.$productId = longRef;
        this.$param = c20028713Ic;
        this.$clientExtraParams = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletInsertAdUnionHelper$requestAd$3$response$2(this.$currentAweme, this.$productId, this.$param, this.$clientExtraParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EntertainmentPredictResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        long j;
        int duration;
        String str;
        SeriesStatsStruct seriesStatsStruct;
        AdSettingInfo adSettingInfo;
        Object objTryPredict = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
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
            Aweme aweme = this.$currentAweme;
            PlayProgressStruct playProgressStruct = aweme.playProgress;
            if (playProgressStruct != null) {
                j = playProgressStruct.playProgress;
            } else {
                j = 0;
            }
            int i2 = (int) (j / 1000);
            Video video = aweme.getVideo();
            int i3 = 0;
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            int i4 = duration / 1000;
            PlayletInsertAdUnionHelper playletInsertAdUnionHelper = PlayletInsertAdUnionHelper.LIZ;
            C20028713Ic c20028713Ic = this.$param;
            playletInsertAdUnionHelper.getClass();
            String strLIZ = PlayletInsertAdUnionHelper.LIZ(c20028713Ic);
            SeriesStructV2 seriesStructV2 = this.$currentAweme.seriesInfo;
            if (seriesStructV2 == null || (adSettingInfo = seriesStructV2.adSettingInfo) == null || (str = adSettingInfo.bizExtra) == null) {
                str = "";
            }
            if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                i3 = (int) seriesStatsStruct.totalEpisode;
            }
            int i5 = !Intrinsics.areEqual(this.$param.LJFF, "playlet") ? 1 : 0;
            C20028713Ic c20028713Ic2 = this.$param;
            String str2 = c20028713Ic2.LJII;
            String str3 = c20028713Ic2.LJI;
            String str4 = this.$clientExtraParams;
            int i6 = !Intrinsics.areEqual(c20028713Ic2.LJFF, "playlet") ? 1 : 0;
            this.label = 1;
            objTryPredict = entertainmentPredictApiLIZ.tryPredict(strLJJJIL, j2, seriesCurrentEpisode, i2, i4, strLIZ, str, i3, i5, str2, str3, str4, i6, this);
            if (objTryPredict == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objTryPredict;
    }
}
