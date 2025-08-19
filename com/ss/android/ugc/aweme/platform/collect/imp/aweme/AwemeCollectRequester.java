package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1341050ktQ;
import X.C16EP;
import X.C19512111Fk;
import X.C368601On;
import X.InterfaceC1340790kt0;
import Y.AConsumerS115S0100000_28;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.experiment.FavoriteFansLikeAB;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeVideoLikeCollectInfoKt;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS11S0120000_28;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AwemeCollectRequester extends DefaultCollectRequester<C1341050ktQ, CollectsResponse> {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(348));

    public interface IApi {
        @GET("/aweme/v1/aweme/collect/")
        Single<CollectsResponse> collectAwemeByAwemeType(@Query("aweme_id") String str, @Query("aweme_type") int i, @Query("action") int i2, @Query("check_collects") boolean z, @Query("need_advice_tag") boolean z2, @Query("channel_id") int i3, @Query("channel_obj_id") String str2, @Query("source") int i4, @Query(MiPushMessage.KEY_EXTRA) String str3, @Query("need_collects_info") boolean z3, @Query("enter_from") String str4, @Query("author_id") String str5, @Query("item_duration") int i5, @Query("item_digg_count") long j, @Query("item_collect_count") long j2, @Query("item_share_count") long j3, @Query("highlight_item_id") String str6, @Query("highlight_auth_token") String str7, @Query("highlight_type") int i6, @Query("nearby_life_video_collect_info") String str8, @Query("launch_url") String str9, @Query("biz_scene") String str10);
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester
    public final Function0 LIZJ(InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, String enterFrom, Function2<? super Boolean, ? super CollectsResponse, Unit> function2, Function2 function22) {
        int i;
        String json;
        String str;
        int duration;
        long diggCount;
        long collectCount;
        String highlightItemId;
        String highlightAuthToken;
        int highlightType;
        C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int iLIZ = C16EP.LIZ(enterFrom);
        if (!TextUtils.equals(enterFrom, "fanstong_homepage") && !TextUtils.equals(enterFrom, "fanstong_homepage_favourite")) {
            i = 0;
        } else {
            i = 1;
        }
        String parentAid = "";
        if (!FavoriteFansLikeAB.LIZIZ) {
            json = "";
        } else {
            json = GsonProtectorUtils.toJson(GsonUtil.getGson(), new C368601On(true));
        }
        String strLJIJ = NationalTaskServiceImpl.LJJIIJZLJL().LJIJ(iLIZ);
        boolean zNeedCollectsInfoWhenCollect = C19512111Fk.LIZIZ.needCollectsInfoWhenCollect();
        Aweme aweme = collectData.LIZ;
        String aid = aweme.getAid();
        if (aid != null) {
            parentAid = aid;
        }
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme);
        if (videoHighLightIdsLIZ != null) {
            parentAid = videoHighLightIdsLIZ.getParentAid();
        }
        String strLIZ = NearbyLifeVideoLikeCollectInfoKt.LIZ(aweme, enterFrom);
        String strLJIILLIIL = CommonFeedService.LIZ().LJIILLIIL(parentAid);
        if (!Intrinsics.areEqual(enterFrom, "homepage_mediumvideo") && !Intrinsics.areEqual(enterFrom, "homepage_mediumvideo_landscape_mode")) {
            str = null;
        } else {
            str = "mid_chan";
        }
        IApi iApi = (IApi) this.LJFF.getValue();
        int awemeType = aweme.getAwemeType();
        String authorUid = aweme.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        long shareCount = 0;
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        AwemeStatistics statistics2 = aweme.getStatistics();
        if (statistics2 != null) {
            collectCount = statistics2.getCollectCount();
        } else {
            collectCount = 0;
        }
        AwemeStatistics statistics3 = aweme.getStatistics();
        if (statistics3 != null) {
            shareCount = statistics3.getShareCount();
        }
        if (videoHighLightIdsLIZ != null) {
            highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
            highlightAuthToken = videoHighLightIdsLIZ.getHighlightAuthToken();
            highlightType = videoHighLightIdsLIZ.getHighlightType();
        } else {
            highlightItemId = null;
            highlightAuthToken = null;
            highlightType = 0;
        }
        Disposable disposableSubscribe = iApi.collectAwemeByAwemeType(parentAid, awemeType, z ? 1 : 0, true, false, iLIZ, strLJIJ, i, json, zNeedCollectsInfoWhenCollect, enterFrom, authorUid, duration, diggCount, collectCount, shareCount, highlightItemId, highlightAuthToken, highlightType, strLIZ, strLJIILLIIL, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS11S0120000_28(zNeedCollectsInfoWhenCollect, (boolean) function2, (Function2<? super Boolean, ? super CollectsResponse, Unit>) z, false), 79), new AConsumerS115S0100000_28((Function1) new ALambdaS75S0110000_4(function22, (Function2<? super Boolean, ? super Exception, Unit>) z, true), 79));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return new ALambdaS859S0100000_28(disposableSubscribe, 543);
    }
}
