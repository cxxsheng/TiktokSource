package com.ss.android.ugc.aweme.comment.api;

import X.C1061450dcS;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.UserBox;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.CmtManagerListResp;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentShareableResponse;
import com.ss.android.ugc.aweme.comment.model.CommentVerifyResponse;
import com.ss.android.ugc.aweme.comment.model.DeleteCommentResponse;
import com.ss.android.ugc.aweme.comment.model.FastCommentAddResponse;
import com.ss.android.ugc.aweme.comment.model.FastCommentDeleteResponse;
import com.ss.android.ugc.aweme.comment.model.MultiDeleteCommentResp;
import com.ss.android.ugc.aweme.comment.model.MultiReplyCommentResp;
import com.ss.android.ugc.aweme.comment.model.PublishEvaluateResponse;
import com.ss.android.ugc.aweme.comment.model.TranslateBaseResponse;
import com.ss.android.ugc.aweme.comment.model.UploadAuthResponse;
import com.ss.android.ugc.aweme.comment.model.WatermarkBaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface CommentRealApi {
    @FormUrlEncoded
    @POST("/aweme/v1/comment/fast_comment/add/")
    Observable<FastCommentAddResponse> addFastComment(@Field("text") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/ai/exposure/")
    Observable<BaseResponse> commentAiExposure(@Field("ai_cmt_exposure") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/list/verify/")
    Observable<CommentVerifyResponse> commentOfflineVerify(@Field("channel_id") int i, @Field("comment_ids") String str);

    @GET("/aweme/v1/ug/comment/shareable/")
    ListenableFuture<CommentShareableResponse> commentShareable(@Query("comment_id") String str, @Query("item_id") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/translate/")
    Observable<TranslateBaseResponse> commentTranslate(@Field("comment_id") String str, @Field("target_language") String str2, @Field("comment_text") String str3, @Field("comment_text_extra") String str4);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/delete/")
    ListenableFuture<DeleteCommentResponse> deleteComment(@Field("cid") String str, @Field("channel_id") int i, @Field("service_id") String str2, @Field("comment_scene") String str3, @Field("hotspot_id") String str4);

    @GET("/aweme/v1/comment/fast_comment/delete/")
    Observable<FastCommentDeleteResponse> deleteFastComment(@Query("text_id") long j);

    @GET("/aweme/v1/comment/digg/")
    ListenableFuture<CommentDiggResponse> diggComment(@Query("cid") String str, @Query("aweme_id") String str2, @Query("digg_type") String str3, @Query("channel_id") int i, @Query("city") String str4, @Query("item_type") int i2, @Query("level") int i3, @Query("enter_from") String str5, @Query("previous_page") String str6, @Query("service_id") String str7, @Query("group_id") String str8, @Query("comment_scene") String str9, @Query("hotspot_id") String str10, @Query("channel_ext") String str11, @Query("is_user_tend_to_reply") boolean z, @Query("highlight_item_id") String str12, @Query("highlight_auth_token") String str13, @Query("merge_service_id") String str14);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/link/digg/")
    ListenableFuture<CommentDiggResponse> diggLinkComment(@Field("aweme_id") String str, @Field("digg_type") String str2, @Field("link_id") String str3);

    @GET("/aweme/v1/comment/list/select/")
    Observable<CmtManagerListResp> fetchCmtManagerList(@Query("aweme_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("comment_select_options") String str2, @Query("keyword") String str3, @Query("sort_options") Integer num, @Query("channel_id") int i2, @Query("opinion_id") String str4);

    @FormUrlEncoded
    @POST("aweme/v1/comment/intention/leave/")
    Observable<BaseResponse> fetchCommentIntentionComponentLeave(@Field("biz_type") String str, @Field(UserBox.TYPE) String str2, @Field("trigger") Integer num);

    @FormUrlEncoded
    @POST("/aweme/v2/comment/list/")
    Task<CommentItemList> fetchCommentListV2Post(@Query("aweme_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("insert_ids") String str2, @Query("address_book_access") Integer num, @Query("gps_access") Integer num2, @Query("forward_page_type") int i2, @Query("ad_creative_id") Long l, @Query("channel_id") int i3, @Query("city") String str3, @Query("hotsoon_filtered_count") int i4, @Query("hotsoon_has_more") int i5, @Query("follower_count") Integer num3, @Query("is_familiar") Integer num4, @Query("page_source") int i6, @Query("is_fold_list") boolean z, @Query("user_avatar_shrink") String str4, @Query("aweme_author") String str5, @Query("item_type") int i7, @ExtraInfo Object obj, @Query("comment_aggregation") int i8, @Query("top_query_word") String str6, @Query("is_preload") int i9, @Query("favorite_comment_timestamp") Long l2, @Query("channel_ext") String str7, @Query("authentication_token") String str8, @Query("use_url_optimize") int i10, @Query("current_l1_comment_count") int i11, @Query("service_id") String str9, @Query("group_id") String str10, @Query("comment_scene") String str11, @Query("hotspot_id") String str12, @Query("ad_info") String str13, @Query("preload_type") Integer num5, @Query("comment_count") Long l3, @Query("medium_shrink") String str14, @Query("need_management_hint") Integer num6, @Query("highlight_item_id") String str15, @Query("highlight_auth_token") String str16, @Query("use_light_optimize") int i12, @Field("comment_common_aweme_data") String str17, @Field("comment_common_user_data") String str18, @Field("comment_common_comment_data") String str19, @Query("friend_interaction") Integer num7, @Field("session_id") String str20, @Field("session_show_cids") String str21, @Field("ai_cmt_exposure") int i13, @Field("language") String str22, @Field("is_familiar_waterfall") Integer num8, @Query("need_whale_async") int i14, @Query("is_24_story") Integer num9, @Query("aweme_type") Integer num10, @Query("rhap_retriever_names") String str23, @Query("merge_service_id") String str24, @Query("insert_merge_ids") String str25, @Query("product_id") String str26, @Query("common_flags") String str27, @Query("common_data") String str28, @Query("is_need_reply_list_exposure") int i15);

    @FormUrlEncoded
    @POST("/aweme/v2/comment/list/stream/")
    @Streaming
    Task<ChunkDataStream<CommentItemList>> fetchCommentListV2Stream(@Query("aweme_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("insert_ids") String str2, @Query("address_book_access") Integer num, @Query("gps_access") Integer num2, @Query("forward_page_type") int i2, @Query("ad_creative_id") Long l, @Query("channel_id") int i3, @Query("city") String str3, @Query("hotsoon_filtered_count") int i4, @Query("hotsoon_has_more") int i5, @Query("follower_count") Integer num3, @Query("is_familiar") Integer num4, @Query("page_source") int i6, @Query("is_fold_list") boolean z, @Query("user_avatar_shrink") String str4, @Query("aweme_author") String str5, @Query("item_type") int i7, @ExtraInfo Object obj, @Query("comment_aggregation") int i8, @Query("top_query_word") String str6, @Query("is_preload") int i9, @Query("favorite_comment_timestamp") Long l2, @Query("channel_ext") String str7, @Query("authentication_token") String str8, @Query("use_url_optimize") int i10, @Query("current_l1_comment_count") int i11, @Query("need_chunk") int i12, @Query("service_id") String str9, @Query("group_id") String str10, @Query("comment_scene") String str11, @Query("hotspot_id") String str12, @Query("ad_info") String str13, @Query("preload_type") Integer num5, @Query("comment_count") Long l3, @Query("medium_shrink") String str14, @Query("need_management_hint") Integer num6, @Query("highlight_item_id") String str15, @Query("highlight_auth_token") String str16, @Query("use_light_optimize") int i13, @Field("comment_common_aweme_data") String str17, @Field("comment_common_user_data") String str18, @Field("comment_common_comment_data") String str19, @Query("friend_interaction") Integer num7, @Field("session_id") String str20, @Field("session_show_cids") String str21, @Field("ai_cmt_exposure") int i14, @Field("language") String str22, @Field("is_familiar_waterfall") Integer num8, @Query("is_24_story") Integer num9, @Query("aweme_type") Integer num10, @Query("rhap_retriever_names") String str23, @Query("merge_service_id") String str24, @Query("insert_merge_ids") String str25, @Query("product_id") String str26, @Query("common_flags") String str27, @Query("common_data") String str28, @Query("is_need_reply_list_exposure") int i15);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/list/reply/")
    Observable<CommentItemList> fetchReplyTreeListPOST(@Query("comment_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("top_ids") String str2, @Query("item_id") String str3, @Query("insert_ids") String str4, @Query("two_level_insert_ids") String str5, @Query("channel_id") int i2, @Query("city") String str6, @Query("follower_count") Integer num, @Query("is_familiar") Integer num2, @Query("user_avatar_shrink") String str7, @Query("aweme_author") String str8, @Query("item_type") int i3, @Query("top_query_word") String str9, @Query("comment_level") Integer num3, @Query("channel_ext") String str10, @Query("authentication_token") String str11, @Query("use_url_optimize") int i4, @Query("service_id") String str12, @Query("group_id") String str13, @Query("comment_scene") String str14, @Query("hotspot_id") String str15, @Query("ad_info") String str16, @Query("medium_shrink") String str17, @Query("comment_token") String str18, @Field("language") String str19, @Query("use_light_optimize") int i5, @Field("comment_common_aweme_data") String str20, @Field("comment_common_user_data") String str21, @Field("comment_common_comment_data") String str22, @Query("need_whale_async") int i6, @Query("is_24_story") Integer num4, @Query("aweme_type") Integer num5);

    @GET("/aweme/v1/comment/upload/auth/")
    Observable<UploadAuthResponse> fetchUploadAuth(@Query("content_type") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/hotspot/discussion/llm/viewpoint/")
    Task<CommentItemList> fetchViewPointListPost(@Query("aweme_id") String str, @Field("cursor") long j, @Field("count") int i, @Field("insert_ids") String str2, @Query("address_book_access") Integer num, @Query("gps_access") Integer num2, @Query("forward_page_type") int i2, @Query("ad_creative_id") Long l, @Query("channel_id") int i3, @Query("city") String str3, @Query("hotsoon_filtered_count") int i4, @Query("hotsoon_has_more") int i5, @Query("follower_count") Integer num3, @Query("is_familiar") Integer num4, @Query("page_source") int i6, @Query("is_fold_list") boolean z, @Query("user_avatar_shrink") String str4, @Query("aweme_author") String str5, @Query("item_type") int i7, @ExtraInfo Object obj, @Query("comment_aggregation") int i8, @Query("top_query_word") String str6, @Query("is_preload") int i9, @Query("favorite_comment_timestamp") Long l2, @Query("channel_ext") String str7, @Query("authentication_token") String str8, @Query("use_url_optimize") int i10, @Query("current_l1_comment_count") int i11, @Query("service_id") String str9, @Query("group_id") String str10, @Query("comment_scene") String str11, @Query("hotspot_id") String str12, @Query("ad_info") String str13, @Query("preload_type") Integer num5, @Query("comment_count") Long l3, @Query("medium_shrink") String str14, @Query("need_management_hint") Integer num6, @Query("highlight_item_id") String str15, @Query("highlight_auth_token") String str16, @Query("use_light_optimize") int i12, @Field(Scene.SCENE_SERVICE) String str17, @Field("viewpoint_id") String str18, @Field("sentence_id") String str19, @Field("insert_source") Integer num7, @Field("comment_common_aweme_data") String str20, @Field("comment_common_user_data") String str21, @Field("comment_common_comment_data") String str22, @Query("friend_interaction") Integer num8, @Field("session_id") String str23, @Field("session_show_cids") String str24, @Field("ai_cmt_exposure") int i13);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/list/reply/")
    Task<CommentItemList> loadMoreCommentListPOST(@Query("comment_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("top_ids") String str2, @Query("item_id") String str3, @Query("insert_ids") String str4, @Query("channel_id") int i2, @Query("city") String str5, @Query("follower_count") Integer num, @Query("is_familiar") Integer num2, @Query("user_avatar_shrink") String str6, @Query("aweme_author") String str7, @Query("item_type") int i3, @Query("top_query_word") String str8, @Query("comment_level") Integer num3, @Query("channel_ext") String str9, @Query("authentication_token") String str10, @Query("use_url_optimize") int i4, @Query("service_id") String str11, @Query("group_id") String str12, @Query("comment_scene") String str13, @Query("hotspot_id") String str14, @Query("ad_info") String str15, @Query("medium_shrink") String str16, @Query("viewed_comments") String str17, @Query("highlight_item_id") String str18, @Query("highlight_auth_token") String str19, @Query("comment_token") String str20, @Query("preload_type") Integer num4, @Query("use_light_optimize") int i5, @Field("comment_common_aweme_data") String str21, @Field("comment_common_user_data") String str22, @Field("comment_common_comment_data") String str23, @Field("ai_cmt_exposure") int i6, @Field("language") String str24, @Query("need_whale_async") int i7, @Query("is_24_story") Integer num5, @Query("aweme_type") Integer num6, @Query("rhap_retriever_names") String str25, @Query("common_flags") String str26, @Query("common_data") String str27);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/multi_delete/")
    ListenableFuture<MultiDeleteCommentResp> multiDeleteComment(@Field("cids") String str, @Field("channel_id") int i, @Field("need_block") boolean z);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/multi_publish/")
    ListenableFuture<MultiReplyCommentResp> multiPublishComment(@Field("aweme_id") String str, @Field("text") String str2, @Field("reply_to_comment_ids") String str3, @Field("text_extra") String str4, @Field("is_self_see") int i, @Field("reply_to_reply_id") String str5, @Field("sticker_id") String str6, @Field("sticker_type") int i2, @Field("origin_package_id") long j, @Field("sticker_uri") String str7, @Field("sticker_source") int i3, @Field("sticker_width") int i4, @Field("sticker_height") int i5, @Field("channel_id") int i6, @Field("city") String str8, @Field("action_type") int i7, @Field("ad_info") String str9, @Field("enter_from") String str10, @Field("previous_page") String str11, @Field("paste_edit_method") String str12);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/multi_delete/")
    Observable<BaseCommentResponse> mutualDeleteComment(@Field("delete_group_type") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/update_protection_mode/")
    Observable<BaseResponse> postCommentProtectionMode(@Field("aweme_id") String str, @Field("protection_mode") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/publish/")
    ListenableFuture<CommentResponse> publishComment(@Field("aweme_id") String str, @Field("text") String str2, @Field("reply_id") String str3, @Field("text_extra") String str4, @Field("is_self_see") int i, @Field("reply_to_reply_id") String str5, @Field("sticker_id") String str6, @Field("sticker_type") int i2, @Field("origin_package_id") long j, @Field("sticker_uri") String str7, @Field("sticker_source") int i3, @Field("sticker_width") int i4, @Field("sticker_height") int i5, @Field("sticker_format") String str8, @Field("sticker_author_sec_uid") String str9, @Field("channel_id") int i6, @Field("city") String str10, @Field("action_type") int i7, @Field("ad_info") String str11, @Field("publish_scene") String str12, @Field("need_risk_check") int i8, @Field("is_commerce") String str13, @Field("from_search_keyword") String str14, @Field("time_from_input_to_send") long j2, @Field("time_from_video_to_cmt") long j3, @Field("image_uri_list") String str15, @Field("image_widths") String str16, @Field("image_heights") String str17, @Field("image_formats") String str18, @Field("image_sources") String str19, @Field("live_vid_list") String str20, @Field("live_index") String str21, @Field("enter_from") String str22, @Field("previous_page") String str23, @Field("channel_obj_id") String str24, @Field("click_comment_time") long j4, @Field("click_comment_pct") float f, @Field("video_offset_time") long j5, @Field("video_offset_pct") float f2, @Field("unique_key") String str25, @Field("service_id") String str26, @Field("group_id") String str27, @Field("comment_scene") String str28, @Field("is_anonymous") Integer num, @Field("hotspot_id") String str29, @Field("current_comment_count") String str30, @Field("audio_vid") String str31, @Field("audio_duration") Long l, @Field("audio_wave") String str32, @Field("lite_task_key") String str33, @Field("highlight_item_id") String str34, @Field("highlight_auth_token") String str35, @Field("highlight_type") int i9, @Field("item_token") String str36, @Field("comment_token") String str37, @Field("no_need_user_info") int i10, @Field("paste_edit_method") String str38, @Field("one_level_comment_rank") int i11, @Field("launch_url") String str39, @Query("need_shark_async") int i12, @Query("common_flags") String str40, @Query("common_data") String str41);

    @FormUrlEncoded
    @POST("/aweme/v1/comment/publish_evaluate/")
    Observable<PublishEvaluateResponse> publishEvaluate(@Field("aweme_id") String str, @Field("text") String str2, @Field("reply_id") String str3, @Field("reply_comment_text") String str4, @Field("text_extra") String str5, @Field("is_self_see") int i, @Field("reply_to_reply_id") String str6, @Field("reply_to_reply_comment_text") String str7, @Field("sticker_id") String str8, @Field("sticker_type") int i2, @Field("origin_package_id") long j, @Field("sticker_uri") String str9, @Field("sticker_source") int i3, @Field("sticker_width") int i4, @Field("sticker_height") int i5, @Field("sticker_format") String str10, @Field("sticker_author_sec_uid") String str11, @Field("channel_id") int i6, @Field("city") String str12, @Field("action_type") int i7, @Field("ad_info") String str13, @Field("publish_scene") String str14, @Field("need_risk_check") int i8, @Field("is_commerce") String str15, @Field("from_search_keyword") String str16, @Field("time_from_input_to_send") long j2, @Field("time_from_video_to_cmt") long j3, @Field("image_uri_list") String str17, @Field("image_widths") String str18, @Field("image_heights") String str19, @Field("image_formats") String str20, @Field("image_sources") String str21, @Field("live_vid_list") String str22, @Field("live_index") String str23, @Field("enter_from") String str24, @Field("previous_page") String str25, @Field("channel_obj_id") String str26, @Field("click_comment_time") long j4, @Field("click_comment_pct") float f, @Field("video_offset_time") long j5, @Field("video_offset_pct") float f2, @Field("unique_key") String str27, @Field("service_id") String str28, @Field("group_id") String str29, @Field("comment_scene") String str30, @Field("is_anonymous") Integer num, @Field("hotspot_id") String str31, @Field("current_comment_count") String str32, @Field("audio_vid") String str33, @Field("audio_duration") Long l, @Field("audio_wave") String str34, @Field("lite_task_key") String str35, @Field("highlight_item_id") String str36, @Field("highlight_auth_token") String str37, @Field("highlight_type") int i9, @Field("item_token") String str38, @Field("comment_token") String str39, @Field("no_need_user_info") int i10, @Field("paste_edit_method") String str40, @Field("one_level_comment_rank") int i11, @Field("launch_url") String str41, @Query("need_shark_async") int i12, @Query("common_flags") String str42);

    @GET("/hwm/v1/wm_img")
    Observable<WatermarkBaseResponse> requestWatermark();

    @FormUrlEncoded
    @POST("/api/avatar/v1/comment/video_setting")
    Observable<C1061450dcS> setAwemeAiCloneEnable(@Field("video_id") String str, @Field("expect_state") int i);
}
