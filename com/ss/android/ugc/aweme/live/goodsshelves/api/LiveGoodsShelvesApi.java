package com.ss.android.ugc.aweme.live.goodsshelves.api;

import X.C1293920jfP;
import io.reactivex.Single;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes48.dex */
public interface LiveGoodsShelvesApi {
    public static final C1293920jfP LIZ = C1293920jfP.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/saiyan/live/coupon/collect")
    Single<String> getCouponInfo(@Field("room_id") String str, @Field("coupon_id") String str2, @Field("coupon_batch_id") String str3, @Field("coupon_type") Integer num, @Field("entry_point") Integer num2, @Field("launch_id") String str4, @Field("benefit_id") String str5, @Field("benefit_type") Integer num3, @Field("launch_type") Integer num4, @Field("idempotent_id") String str6, @Field("launch_id_v2") String str7, @FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("/data/life/live/coupon/collect")
    Single<String> getCouponInfoV2(@Field("coupon_infos") String str, @Field("collect_scene") int i, @Field("collect_source") int i2, @Field("enter_room_params") String str2);

    @GET("/data/life/live/agg/card/detail/")
    Single<String> getGoodsShelvesList(@Query("agg_card_id") String str, @Query("location_permission") String str2, @Query("room_id") String str3, @Query("anchor_id") String str4, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @GET
    Single<String> getGoodsShelvesListPrefetch(@Url String str, @Query("agg_card_id") String str2, @Query("location_permission") String str3, @Query("room_id") String str4, @Query("anchor_id") String str5, @Query("offset") Integer num, @Query("limit") Integer num2, @Query("selected_tab_id") Integer num3, @Query("default_tab_id") Integer num4, @Query("guess_like_limit") Integer num5, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @GET("/data/life/live/agg/card/detail/paged/")
    Single<String> getPagedGoodsShelvesList(@Query("agg_card_id") String str, @Query("location_permission") String str2, @Query("room_id") String str3, @Query("anchor_id") String str4, @Query("offset") Integer num, @Query("limit") Integer num2, @Query("selected_tab_id") Integer num3, @Query("default_tab_id") Integer num4, @Query("guess_like_limit") Integer num5, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @GET
    Single<String> getRequest(@Url String str, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST
    Single<String> postRequestForm(@Url String str, @FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @POST
    Single<String> postRequestJson(@Url String str, @Body Map<String, Object> map, @HeaderMap Map<String, String> map2);
}
