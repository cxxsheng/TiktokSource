package com.ss.android.ugc.aweme.feed.api;

import X.C20779916Da;
import X.C965780b89;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface FeedBottomBarTradeDouApi {
    public static final C20779916Da LIZ = C20779916Da.LIZ;

    @GET("/aweme/v1/poi/feed/")
    Single<PoiAwemeFeedResponse> preloadInnerPoiTradeDouAwemeList(@Query("scene_type") int i, @Query("poi_id") String str, @Query("cursor") long j, @Query("count") int i2, @Query("extra_params") String str2);

    @GET("/aweme/v1/poi/feed/bar/")
    Single<C965780b89> requestPoiTradeGoodsFoodsRecommendBottomBar(@Query("scene_type") int i, @Query("poi_id") String str, @Query("location_permission") boolean z, @Query("dou_discount_req") String str2, @Query("poi_rank_req") String str3);
}
