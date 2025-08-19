package com.ss.android.ugc.aweme.recuser.core.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface RelationApi {
    @GET("/aweme/v1/recommend/user/dislike/")
    Observable<BaseResponse> dislikeRecommend(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("impr_channel") String str3, @Query("recall_type") int i);

    @FormUrlEncoded
    @POST("/aweme/v2/user/recommend/")
    Observable<RecommendList> recommendList(@Header("x-tt-request-tag") String str, @Field("count") Integer num, @Field("cursor") Integer num2, @Field("recommend_type") int i, @Field("target_user_id") String str2, @Field("sec_target_user_id") String str3, @Field("yellow_point_count") Integer num3, @Field("address_book_access") Integer num4, @Field("gps_access") Integer num5, @Field("rec_impr_users") String str4, @Field("push_user_id") String str5, @Field("sec_push_user_id") String str6, @Field("target_user_nickname") String str7, @Field("show_super_account_when_follow_empty") int i2, @Field("top_user_ids") String str8, @Field("unread_recommend_users") String str9, @Field("mutual_friend_count") int i3, @Field("filtered_ids") String str10, @Field("need_user_extra") int i4, @Field("need_show_story24") int i5);

    @FormUrlEncoded
    @POST("/aweme/v2/user/recommend/")
    Observable<RecommendList> recommendListV2(@Header("x-tt-request-tag") String str, @FieldMap Map<String, Object> map);
}
