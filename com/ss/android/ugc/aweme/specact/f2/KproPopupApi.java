package com.ss.android.ugc.aweme.specact.f2;

import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface KproPopupApi {
    @FormUrlEncoded
    @POST("/aweme/ughun/incentive/lottery/")
    Observable<GrantAdRewardResponse> grantAdReward(@Field("req_from") String str, @Field("token") String str2, @Field("client_err_code") Integer num, @Query("launch_method") String str3);

    @GET("/aweme/v2/activity/settings/")
    Observable<KproActivityResponse> obtainPopupSettings(@Header("x-tt-request-tag") String str, @Query("resource_type") String str2, @Query("pullback") boolean z, @Query("launch_method") String str3, @Query("diversion_channel") String str4, @Query("diversion_user_type") String str5, @Query("luckydog_cross_token") String str6, @Query("luckydog_task_type") String str7, @Query("gd_label") String str8, @Query("diversion_channel_type") String str9, @Query("open_gold_pendant") Boolean bool);

    @GET("/aweme/ughun/incentive/ad/info")
    Observable<AdRewardResponse> requestAdReward(@Query("req_from") String str, @Query("need_next") boolean z, @Query("launch_method") String str2);
}
