package com.ss.android.ugc.aweme.socialnotice.api;

import X.C03OL;
import X.C1475705jM;
import X.C20461814vF;
import X.C2132508Gy;
import bolts.Task;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.MineCommentResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.MineDanmakuResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticePreloadConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes37.dex */
public interface NoticeApi {
    @POST("/aweme/v1/notice/del/")
    Observable<BaseResponse> deleteAllNotice(@Query("group") Integer num);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/delete/")
    Observable<BaseCommentResponse> deleteMineComment(@Field("cid") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/danmaku/delete_v2/")
    Observable<BaseResponse> deleteMineDanmaku(@Field("danmaku_id") String str, @Field("user_type") int i);

    @POST("/aweme/v1/notice/del/")
    Task<BaseResponse> deleteNotice(@Query("notice_id") String str);

    @POST("/aweme/v1/notice/del/")
    Observable<BaseResponse> deleteNotice(@Query("notice_id") String str, @Query("action_type") int i);

    @POST("/aweme/v1/notice/del/")
    Task<BaseResponse> deleteNoticeWithType(@Query("notice_id") String str, @Query("notice_type") int i);

    @GET("/aweme/v1/notice/action/dispatch/")
    Observable<C20461814vF> dispatchAction(@Query("action_type") int i, @Query("interactive_biz_id") Long l, @Query("disable_select_info") String str);

    @GET("/aweme/v1/notice/action/dispatch/")
    Observable<C20461814vF> dispatchAction(@Query("action_type") int i, @Query("item_disable") String str);

    @GET("/aweme/v1/notice/action/dispatch/")
    Observable<C20461814vF> dispatchAction(@Query("action_type") int i, @Query("item_disable") String str, @Query("notice_disable") String str2);

    @GET("/aweme/v1/notice/action/dispatch/")
    Observable<C20461814vF> dispatchAction(@Query("notice_id") String str, @Query("request_tag") String str2, @Query("request_extra") String str3, @Query("request_button") String str4);

    @GET("/aweme/v1/notice/action/dispatch/")
    Observable<C20461814vF> dispatchActionByFoldNotice(@Query("request_tag") String str, @Query("request_extra") String str2);

    @GET("/aweme/v1/notice/action/dispatch/")
    Observable<C20461814vF> dispatchActionByNoticeType(@Query("action_type") int i, @Query("notice_disable") String str);

    @GET("/aweme/v1/notice/action/dispatch/")
    Observable<C20461814vF> dispatchActionForCommonFriends(@Query("action_type") int i, @Query("request_tag") String str, @Query("request_extra") String str2);

    @GET("/aweme/v1/notice/async")
    Observable<MultiNoticeResponse> fetchAsyncMultiNotice(@Query("group_list") String str);

    @GET("/aweme/v1/notice/multi/")
    Observable<MultiNoticeResponse> fetchMultiNotice(@Query("group_list") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2, @Query("is_new_notice") int i, @Query("fetch_all") int i2);

    @GET("/aweme/v1/notice/multi/")
    Observable<MultiNoticeResponse> fetchMultiNotice(@Query("group_list") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2, @Query("is_new_notice") int i, @Query("fetch_all") int i2, @Query(Scene.SCENE_SERVICE) String str3);

    @GET("/aweme/v1/notice/multi/")
    Observable<MultiNoticeResponse> fetchMultiNoticeForSource(@Query(Constants.EXTRA_KEY_APP_VERSION) String str, @Query("is_new_notice") int i, @Query("agg_group") int i2);

    @GET("/aweme/v1/notice/multi/")
    Observable<MultiNoticeResponse> fetchMultiNoticeWithUnread(@Query("group_list") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2, @Query("is_new_notice") int i, @Query("fetch_all") int i2, @Query("unread_counts") String str3);

    @GET("/aweme/v1/notice/multi/")
    Observable<MultiNoticeResponse> fetchMultiNoticeWithUnread(@Query("group_list") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2, @Query("is_new_notice") int i, @Query("fetch_all") int i2, @Query("unread_counts") String str3, @Query(Scene.SCENE_SERVICE) String str4);

    @GET("https://aweme.snssdk.com/aweme/v1/notice/")
    ListenableFuture<NoticeResponse> fetchNotice(@Query("max_time") long j, @Query("min_time") long j2, @Query("count") int i, @Query("notice_group") int i2, @Query("top_group") Integer num, @Query("is_mark_read") int i3, @Query("address_book_access") Integer num2, @Query("gps_access") Integer num3, @Query("is_new_notice") int i4, @Query("user_avatar_shrink") String str, @Query("video_cover_shrink") String str2, @Query("pin_notice_id") String str3, @Query("sub_category") int i5, @Query(Scene.SCENE_SERVICE) String str4, @Query("interactive_disable_style") int i6, @Query("top_notice_ids") String str5, @Query("notice_unread_count") int i7, @Query("current_unread_count") int i8, @Query("del_notice_id") String str6, @Query("preload") int i9, @Query("enable_official_disable") int i10, @Query("notice_type") Integer num4, @Query("enable_type_filter") int i11);

    @GET("/aweme/v1/notice/aggregation/")
    Observable<NoticeResponse> getAggregateList(@Query("max_time") long j, @Query("min_time") long j2, @Query("count") int i, @Query("notice_id") long j3);

    @GET("/aweme/v1/comment/self/list/")
    Observable<MineCommentResponse> getMineComment(@Query("start_time") long j, @Query("count") int i);

    @GET("/aweme/v1/danmaku/list/self/notice")
    Observable<MineDanmakuResponse> getMineDanmaku(@Query("offset") int i, @Query("count") int i2);

    @GET("/aweme/v1/notice/detail/")
    Observable<NoticeDetailResponse> getNoticeDetail(@Query("id_list") String str, @Query("notice_group") int i);

    @GET("/aweme/v1/notice/fold_tips/")
    Observable<C1475705jM> getNoticeFoldGuide();

    @GET("aweme/v1/notice/preload/config/")
    Observable<NoticePreloadConfig> getNoticePreloadConfig();

    @GET("https://aweme.snssdk.com/aweme/v1/notice/")
    Observable<NoticeResponse> markAsRead(@Query("max_time") long j, @Query("min_time") long j2, @Query("count") int i, @Query("notice_group") int i2, @Query("top_group") Integer num, @Query("is_mark_read") int i3, @Query("address_book_access") Integer num2, @Query("gps_access") Integer num3, @Query("is_new_notice") int i4, @Query("user_avatar_shrink") String str, @Query("video_cover_shrink") String str2);

    @POST("/aweme/v1/notice/mark_read/")
    Observable<BaseResponse> markRead(@Query("group_list") String str);

    @GET("/aweme/v1/notice/follower/deny/")
    Observable<BaseResponse> rejectAccountMigrate(@Query("notice_id") long j, @Query("followee_secuid") String str);

    @POST("/aweme/v1/notice/trace")
    Observable<BaseResponse> reportNoticeArrive(@Body C03OL c03ol);

    @GET("/aweme/v1/notice/detail/")
    Observable<C2132508Gy> updateNotice(@Query("id_list") String str, @Query("notice_group") int i);
}
