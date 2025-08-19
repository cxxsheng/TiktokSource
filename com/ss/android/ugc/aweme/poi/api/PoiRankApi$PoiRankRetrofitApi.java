package com.ss.android.ugc.aweme.poi.api;

import bolts.Task;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFilterResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PoiRankApi$PoiRankRetrofitApi {
    @GET("/aweme/v1/poi/rank/filter/")
    Task<PoiRankFilterResponse> getPoiRankFilter(@Query("location_permission") int i, @Query("count") int i2, @Query("cursor") long j, @Query("business_area_option_type") String str, @Query("class_option_type") String str2, @Query("city_code") String str3, @Query("poi_class_code") int i3, @Query("district_code") String str4, @Query("backend_type_code") String str5);
}
