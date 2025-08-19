package com.ss.android.ugc.aweme.poi.rate.api;

import X.C1071820dtB;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface PoiRateApi {
    public static final C1071820dtB LIZ = C1071820dtB.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/poi/rate/")
    Observable<PoiRateResponse> ratePoi(@Field("poi_id") String str, @Field("rate_score") int i, @Field("object_type") int i2, @Field("object_id") String str2, @Field("spu_id") String str3, @Field("coupon_id") String str4);

    @GET("/aweme/v1/poi/rate/aweme/")
    Observable<PoiRateAwemeResponse> requestPoiSpuRateList(@Query("poi_id") String str, @Query("spu_id") String str2, @Query("cursor") long j, @Query("count") int i, @Query("item_has_more") int i2, @Query("rate_aweme_type") int i3);

    @GET("/aweme/v1/poi/rate/detail/")
    Observable<PoiRateResponse> requestRate(@Query("poi_id") String str, @Query("object_type") int i, @Query("object_id") String str2, @Query("spu_id") String str3, @Query("coupon_id") String str4);

    @GET("/aweme/v1/life/rate/meta/")
    Observable<PoiLynxStruct> requestRate(@Query("rate_id") String str, @Query("poi_id") String str2, @Query("rate_grade") int i, @Query("location_permission") boolean z);
}
