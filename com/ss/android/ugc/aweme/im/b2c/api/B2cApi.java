package com.ss.android.ugc.aweme.im.b2c.api;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface B2cApi {
    @POST("/aweme/v1/im/consulting_mode/close")
    Observable<BaseResponse> closeEnterpriseMode();

    @GET("/aweme/v1/im/consulting_mode/qualified")
    Observable<ConsultingModeQualifiedResponse> getQualified(@Query("consulting_status") int i);

    @GET("/aweme/v1/im/consulting_mode/statistic/")
    Observable<ConsultingModeStatisticResponse> getStatistic();

    @FormUrlEncoded
    @POST("/aweme/v1/im/consulting_mode/tag")
    Observable<BaseResponse> mark(@Field("conversation_short_id") long j, @Field("tag") int i);

    @POST("/aweme/v1/im/consulting_mode/open")
    Observable<BaseResponse> openEnterpriseMode();

    @GET("/aweme/v1/im/platform/user/recommend/")
    Observable<EPRecommendList> recommendList(@Header("x-tt-request-tag") String str, @Query("count") Integer num, @Query("cursor") Integer num2, @Query("recommend_type") int i, @Query("total_count") Integer num3);

    @FormUrlEncoded
    @POST("/aweme/v1/im/platform/recommend/user/remove/")
    Observable<BaseResponse> removeRecommendList(@Header("x-tt-request-tag") String str, @Field("target_user_sec_id") String str2, @Field("request_type") int i);
}
