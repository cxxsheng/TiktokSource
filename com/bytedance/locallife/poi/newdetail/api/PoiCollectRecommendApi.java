package com.bytedance.locallife.poi.newdetail.api;

import X.C096B;
import com.bytedance.locallife.model.poi.resp.PoiCollectRecommendResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface PoiCollectRecommendApi {
    public static final C096B LIZ = C096B.LIZ;

    @GET("/aweme/v1/poi/recommend/similar/")
    Observable<PoiCollectRecommendResponse> requestCollectRecommendList(@Query("poi_id") String str, @Query("cursor") Integer num, @Query("count") Integer num2);
}
