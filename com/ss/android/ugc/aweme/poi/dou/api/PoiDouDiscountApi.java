package com.ss.android.ugc.aweme.poi.dou.api;

import X.C1908610zeq;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes32.dex */
public interface PoiDouDiscountApi {
    public static final C1908610zeq LIZ = C1908610zeq.LIZ;

    @GET("/aweme/v1/poi/feed/")
    Observable<PoiAwemeFeedResponse> requestDouDiscountAwemeList(@Query("scene_type") int i, @Query("cursor") long j, @Query("count") int i2, @Query("poi_id") String str, @Query("extra_params") String str2, @Query("remove_aweme_id") String str3);

    @GET("/aweme/v1/poi/feed/")
    Observable<PoiAwemeFeedResponse> requestIPPoiRankRecommendAwemeList(@Query("scene_type") int i, @Query("poi_id") String str, @Query("requested_poi_id") String str2, @Query("cursor") long j, @Query("count") int i2, @Query("extra_params") String str3);

    @GET("/aweme/v1/poi/feed/")
    Observable<PoiAwemeFeedResponse> requestPoiTradeGoodsFoodsRecommendAwemeList(@Query("scene_type") int i, @Query("poi_id") String str, @Query("cursor") long j, @Query("count") int i2, @Query("extra_params") String str2);
}
