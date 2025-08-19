package com.ss.android.ugc.aweme.poi.api;

import X.C095F;
import com.ss.android.ugc.aweme.poi.bean.PoiCollectRecommendResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface PoiCollectRecommendApi {
    public static final C095F LIZ = C095F.LIZ;

    @GET("/aweme/v1/poi/recommend/similar/")
    Observable<PoiCollectRecommendResponse> requestCollectRecommendList(@Query("poi_id") String str, @Query("cursor") Integer num, @Query("count") Integer num2);
}
