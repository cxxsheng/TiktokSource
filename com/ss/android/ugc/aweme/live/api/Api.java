package com.ss.android.ugc.aweme.live.api;

import X.C02AM;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.model.AutoCollectCouponResponse;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes48.dex */
public interface Api {
    @FormUrlEncoded
    @POST("/aweme/v1/saiyan/live/coupon/auto/draw/")
    Single<AutoCollectCouponResponse> autoCollectCoupon(@Field("room_id") String str, @Field("coupon_id") String str2, @Field("anchor_id") String str3, @Field("launch_id") String str4, @Field("assign_record_id") String str5, @Field("coupon_type") String str6, @Field("benefit_id") String str7, @Field("benefit_type") String str8, @Field("launch_type") String str9, @Field("idempotent_id") String str10, @Field("launch_id_v2") String str11, @Field("draw_ticket_params") String str12, @HeaderMap Map<String, String> map);

    @GET
    Observable<String> getLifeComponentInfo(@Url String str, @Query("from") String str2, @Query("room_id") long j, @Query("action_extra") String str3, @Query("location_permission") String str4, @Query(Scene.SCENE_SERVICE) String str5, @Query("address_info") String str6, @Query("anchor_id") String str7, @Query("enter_from_merge") String str8, @Query("enter_method") String str9, @Query("action_type") String str10, @Query("sale_channel") String str11, @Query("guess_like_schema_type") Integer num, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @GET("/data/v1/life/marketing/play/share/get")
    Single<C02AM> getShareCouponInfo(@Query("type") Integer num, @Query(Scene.SCENE_SERVICE) int i, @Query("anchor_id") String str, @Query("play_share_id") String str2, @Query("life_share_id") String str3, @HeaderMap Map<String, String> map);
}
