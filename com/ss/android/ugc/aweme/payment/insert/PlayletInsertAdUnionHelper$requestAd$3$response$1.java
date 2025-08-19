package com.ss.android.ugc.aweme.payment.insert;

import X.C1695730u7U;
import X.C20028713Ic;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$3$response$1", f = "PlayletInsertAdUnionHelper.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class PlayletInsertAdUnionHelper$requestAd$3$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EntertainmentPredictResponse>, Object> {
    public final /* synthetic */ String $clientExtraParams;
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ C20028713Ic $param;
    public final /* synthetic */ Ref.LongRef $productId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInsertAdUnionHelper$requestAd$3$response$1(Aweme aweme, C20028713Ic c20028713Ic, String str, Ref.LongRef longRef, Continuation<? super PlayletInsertAdUnionHelper$requestAd$3$response$1> continuation) {
        super(2, continuation);
        this.$currentAweme = aweme;
        this.$param = c20028713Ic;
        this.$clientExtraParams = str;
        this.$productId = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletInsertAdUnionHelper$requestAd$3$response$1(this.$currentAweme, this.$param, this.$clientExtraParams, this.$productId, continuation);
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
        int i;
        SeriesStatsStruct seriesStatsStruct;
        AdSettingInfo adSettingInfo;
        Object playletAd = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(playletAd);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(playletAd);
            EntertainmentInspireApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ad.zijieapi.com").build().create(EntertainmentInspireApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            EntertainmentInspireApi entertainmentInspireApi = (EntertainmentInspireApi) objCreate;
            String strLJJJIL = C1695730u7U.LJJJIL(this.$currentAweme);
            String strLJJJI = C1695730u7U.LJJJI(this.$currentAweme);
            String aid = this.$currentAweme.getAid();
            Integer numBoxInt = Boxing.boxInt(this.$param.LIZIZ);
            C20028713Ic c20028713Ic = this.$param;
            String str2 = c20028713Ic.LJII;
            String str3 = c20028713Ic.LJI;
            String str4 = this.$clientExtraParams;
            String strLJJJIL2 = C1695730u7U.LJJJIL(this.$currentAweme);
            Long lBoxLong = Boxing.boxLong(this.$productId.element);
            Long lBoxLong2 = Boxing.boxLong(this.$currentAweme.getSeriesCurrentEpisode());
            PlayProgressStruct playProgressStruct = this.$currentAweme.playProgress;
            if (playProgressStruct != null) {
                j = playProgressStruct.playProgress;
            } else {
                j = 0;
            }
            Integer numBoxInt2 = Boxing.boxInt((int) (j / 1000));
            Video video = this.$currentAweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            Integer numBoxInt3 = Boxing.boxInt(duration / 1000);
            PlayletInsertAdUnionHelper playletInsertAdUnionHelper = PlayletInsertAdUnionHelper.LIZ;
            C20028713Ic c20028713Ic2 = this.$param;
            playletInsertAdUnionHelper.getClass();
            String strLIZ = PlayletInsertAdUnionHelper.LIZ(c20028713Ic2);
            SeriesStructV2 seriesStructV2 = this.$currentAweme.seriesInfo;
            if (seriesStructV2 == null || (adSettingInfo = seriesStructV2.adSettingInfo) == null || (str = adSettingInfo.bizExtra) == null) {
                str = "";
            }
            if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                i = (int) seriesStatsStruct.totalEpisode;
            } else {
                i = 0;
            }
            Integer numBoxInt4 = Boxing.boxInt(i);
            this.label = 1;
            playletAd = entertainmentInspireApi.getPlayletAd(strLJJJIL, strLJJJI, aid, numBoxInt, str2, str3, str4, strLJJJIL2, lBoxLong, lBoxLong2, numBoxInt2, numBoxInt3, strLIZ, str, numBoxInt4, this);
            if (playletAd == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return playletAd;
    }
}
