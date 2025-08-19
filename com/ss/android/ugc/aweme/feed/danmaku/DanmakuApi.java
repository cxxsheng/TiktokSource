package com.ss.android.ugc.aweme.feed.danmaku;

import X.C398430Fd0;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuConfigResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuDiggResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuDislikeResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuListResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuListSResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPlatformConfig;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPrivilegeResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuUserPrivilegeResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.SendDanmakuResp;
import io.reactivex.Single;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes14.dex */
public interface DanmakuApi {
    public static final C398430Fd0 LIZ = C398430Fd0.LIZ;

    @GET("/aweme/v1/danmaku/privilege/")
    Single<BaseResponse> changeDanmakuPermission(@Query("aweme_id") long j, @Query("level") int i, @Query("highlight_item_id") String str, @Query("highlight_auth_token") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/danmaku/delete_v2/")
    Single<BaseDanmakuResp> deleteDanmakuV2(@Field("danmaku_id") String str, @Field("user_type") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/danmaku/delete_v2/")
    Object deleteDanmakuV2New(@Field("danmaku_id") String str, @Field("user_type") int i, Continuation<? super BaseDanmakuResp> continuation);

    @GET("/aweme/v1/danmaku/digg/")
    Single<DanmakuDiggResp> diggDanmaku(@Query("aweme_id") String str, @Query("danmaku_id") String str2, @Query("action_type") int i, @Query("enter_from") String str3, @Query("previous_page") String str4, @Query("ad_type") int i2, @Query("highlight_item_id") String str5, @Query("highlight_auth_token") String str6);

    @FormUrlEncoded
    @POST("/aweme/v1/danmaku/dislike/")
    Single<DanmakuDislikeResp> dislikeDanmaku(@Field("aweme_id") String str, @Field("danmaku_id") String str2, @Field("action_type") int i);

    @GET("/aweme/v1/danmaku/activity/get/")
    Object fetchDanmakuConfig(@Header("x-tt-request-tag") String str, Continuation<? super DanmakuPlatformConfig> continuation);

    @GET("/aweme/v1/danmaku/conf/get/")
    Single<DanmakuConfigResp> getDanmakuConfig(@Header("x-tt-request-tag") String str, @Query("end_types") String str2);

    @GET("/aweme/v1/danmaku/privilege/check_post/")
    Single<DanmakuPrivilegeResp> getDanmakuPrivilege(@Query("aweme_id") String str, @Query("highlight_item_id") String str2, @Query("highlight_auth_token") String str3);

    @GET("/aweme/v1/danmaku/privilege/user/")
    Object getDanmakuUserPrivilege(Continuation<? super DanmakuUserPrivilegeResp> continuation);

    @GET("/aweme/v1/danmaku/mget_by_ids/")
    Single<DanmakuResp> getDanmakus(@Query("item_id") String str, @Query("danmaku_ids") String str2);

    @GET("/aweme/v1/danmaku/mget_by_ids/")
    Object getDanmakusNew(@Query("item_id") String str, @Query("danmaku_ids") String str2, Continuation<? super DanmakuResp> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/danmaku/conf/set/")
    Single<BaseResponse> postDanmakuConfig(@FieldMap Map<String, String> map);

    @GET("/aweme/v1/danmaku/list/")
    Object queryDanmakuListS(@Query("item_id") String str, @Query("offset") long j, @Query("count") long j2, @Query("authentication_token") String str2, @Query("duration") int i, @Query("highlight_item_id") String str3, @Query("is_ad_flow") boolean z, Continuation<? super DanmakuListSResp> continuation);

    @GET("/aweme/v1/danmaku/get_v2/")
    Object queryDanmakuV2New(@Header("x-tt-request-tag") String str, @Query("item_id") String str2, @Query("start_time") long j, @Query("has_total") boolean z, @Query("total") long j2, @Query("danmaku_density") long j3, @Query("authentication_token") String str3, @Query("duration") int i, @Query("is_lvideo") boolean z2, @Query("highlight_item_id") String str4, @Query("highlight_auth_token") String str5, @Query("highlight_type") int i2, @Query("pass_through_params") String str6, @Query("use_smart_mode") boolean z3, @Query("is_ad_flow") boolean z4, Continuation<? super DanmakuListResp> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/danmaku/post_v2/")
    Single<SendDanmakuResp> sendDanmakuV2(@Field("item_id") String str, @Field("input_offset_time") long j, @Field("offset_time") long j2, @Field("text") CharSequence charSequence, @Field("user_id") String str2, @Field("bonus_scene_id") Integer num, @Field("pendant_id") Integer num2, @Field("pendant_material_id") Integer num3, @Field("enter_from") String str3, @Field("previous_page") String str4, @Field("ad_type") int i, @Field("author_danmaku") boolean z, @Field("highlight_item_id") String str5, @Field("highlight_auth_token") String str6, @Field("highlight_type") int i2, @Field("parent_danmaku_id") String str7, @Field("time_from_video_to_cmt") long j3, @Field("time_from_input_to_send") long j4);
}
