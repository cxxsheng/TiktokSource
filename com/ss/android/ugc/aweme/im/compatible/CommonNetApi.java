package com.ss.android.ugc.aweme.im.compatible;

import X.C01ML;
import X.C0MH4;
import X.C0MH5;
import X.C15IV;
import X.C15N0;
import X.C358301Ko;
import X.C407280FrH;
import X.C408800Ftj;
import bolts.Task;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.STShareResponse;
import com.ss.android.ugc.aweme.im.ShootTogetherResponse;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BatchDetailList;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgPrepareRes;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PrepareMergeMsgCardContentRequest;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMPlatformGlobalConf;
import com.ss.android.ugc.aweme.im.sdk.detail.model.GroupShareInfo;
import com.ss.android.ugc.aweme.im.sdk.detail.model.PriavteActiveSettingResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.FeedItemResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.FollowingResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupPFPBatchResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.TopKFriendListResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.UnfoldConversationResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.CreateGroupPromptResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupTagSettingGetResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.IntimateResponse;
import com.ss.android.ugc.aweme.im.sdk.model.BatchUpsertSettingExtResponse;
import com.ss.android.ugc.aweme.im.sdk.model.InfoOtherSceneResponse;
import com.ss.android.ugc.aweme.im.sdk.model.STGetShareResponse;
import com.ss.android.ugc.aweme.im.sdk.model.UpsertSettingsExtResponse;
import com.ss.android.ugc.aweme.im.sdk.model.UserInfo;
import com.ss.android.ugc.aweme.im.sdk.model.UserStruct;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveStatusUpdateResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupMemberActiveResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.model.CheckFloatingBarResponse;
import com.ss.android.ugc.aweme.im.service.model.CreatorAudioAuthResponse;
import com.ss.android.ugc.aweme.im.service.model.FansDiggInfoResponse;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarConfigsResponse;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.InvalidConvSwitchResponse;
import com.ss.android.ugc.aweme.im.utils.SenderExpResponse;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes31.dex */
public interface CommonNetApi {
    @FormUrlEncoded
    @POST("/aweme/v1/im/mix_photo_sync")
    Observable<BaseResponse> asyncMixPhoto(@Field("conv_short_id") Long l, @Field("task_id") String str, @Field("msg_id") Long l2, @Field("update_time") Long l3, @Field("status") Integer num, @Field("slot_number") Integer num2);

    @POST("/aweme/v1/im/infra/conversation/batch_upsert_biz_ext/")
    Observable<BatchUpsertSettingExtResponse> batchUpsertSettingsExt(@Body C01ML c01ml);

    @GET("/aweme/v1/im/conversation/floating_bar/check")
    Observable<CheckFloatingBarResponse> checkForFloatingBar(@Query("conversation_short_id") long j, @Query("bar_id") String str);

    @FormUrlEncoded
    @POST("im/user/info/")
    ListenableFuture<UserInfo> fetchUserInfoListenable(@Field("sec_user_ids") String str, @Field("need_user_label") boolean z, @Field("address_book_access") int i);

    @GET("/aweme/v1/user/thanks/interaction/auth/")
    Observable<CreatorAudioAuthResponse> getCreatorAudioSubmitToken();

    @GET("/aweme/v1/im/resources/video_emoji_rec/")
    Observable<AwemeEmojiReplyResponse> getEmojiReplyInfo(@Header("x-tt-request-tag") String str, @Query("aweme_id") String str2, @Query("topK") int i, @Query("sticker_type") int i2, @Query(MiPushMessage.KEY_TITLE) String str3, @Query("source") String str4, @Query("query_type") String str5, @Query("conv_id") String str6);

    @GET("/aweme/v1/user/thanks/interaction/get/")
    Observable<FansDiggInfoResponse> getFansDiggInfo();

    @GET("/aweme/v1/aweme/post/")
    Observable<FeedItemResponse> getFeedItemList(@Query("count") int i, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query("source") int i2, @Query("page_scene") int i3, @Query("publish_video_strategy_type") int i4);

    @GET("/aweme/v1/user/following/list/")
    Observable<FollowingResponse> getFollowingList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("min_time") long j2, @Query("count") int i, @Query("offset") int i2, @Query("source_type") int i3, @Query("address_book_access") int i4, @Query("gps_access") int i5, @Query("vcd_count") int i6, @Query("vcd_auth_first_time") int i7, @Query("relation_filter_type") int i8, @Query(Scene.SCENE_SERVICE) int i9);

    @GET("im/user/group/online/")
    Observable<GroupMemberActiveResponse> getGroupMemberActiveStatus(@Query("group_id") Long l);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<GroupPFPBatchResponse> getGroupPFPInfo(@Field("conversation_short_id") long j, @Field("pfp_req") String str);

    @GET("im/group/share/")
    Task<GroupShareInfo> getGroupShareInfo(@Query("share_scene") int i, @Query("share_type") int i2, @Query("group_id") String str);

    @GET("/aweme/v1/im/group_v2/tag/setting/get")
    Observable<GroupTagSettingGetResponse> getGroupTagSetting(@Query("conv_short_id") long j);

    @GET("/aweme/v1/im/punish/ban_info/")
    Observable<ImBanInfoResponse> getImBanInfo(@Header("x-tt-request-tag") String str);

    @GET("/aweme/v1/im/user/group/friend/sort")
    Observable<IntimateResponse> getIntimateResponse(@Query("conversation_id") String str, @Query("conversation_short_id") long j);

    @GET("/aweme/v1/im/mix_photo/get_share_info/")
    Observable<STGetShareResponse> getMixPhotoShareInfo(@Query("share_task_id") String str);

    @GET("/aweme/v1/im/user/active/config/get")
    Observable<PriavteActiveSettingResponse> getPrivateActiveSettingResponse();

    @Cacheable(cacheTime = 86400)
    @GET("im/group/prompt_info")
    Observable<CreateGroupPromptResponse> getPromptCreateGroupInfo(@Header("x-tt-request-tag") String str, @Query("cursor") long j, @Query("limit") int i);

    @GET("/aweme/v1/im/config/")
    Observable<ResourceConfig> getResourceInfo(@Header("x-tt-request-tag") String str, @Query("migrate_reboot_event") int i);

    @GET("/aweme/v1/im_communication/exp_hit/query/")
    Observable<SenderExpResponse> getSenderExpValue(@Header("x-tt-request-tag") String str, @Query("query_type") int i, @Query("sec_uids") String str2, @Query("source") String str3);

    @Cacheable(cacheTime = 86400)
    @GET("/aweme/v1/im/user/friend/topk/")
    Observable<TopKFriendListResponse> getTopKFriendList(@Query("num") long j, @Query("peoples_topK") long j2);

    @POST("/aweme/v1/im_communication/stranger_box/unfold/")
    Observable<UnfoldConversationResponse> getUnfoldConversation(@Query("short_id") long j);

    @GET("/aweme/v1/schema/trans/")
    Observable<Schema> getUrlSchema(@Query("url") String str, @Query("support_type") String str2);

    @POST("/aweme/v1/im/service/invalid_conv_switch_status")
    Observable<InvalidConvSwitchResponse> invalidConvSwitchStatus();

    @POST("/aweme/v1/im/mix_photo/share/")
    Observable<STShareResponse> mixPhotoShare(@Body C0MH4 c0mh4);

    @POST("/aweme/v1/im_communication/merge_msg_card/prepare/")
    Observable<MergeMsgPrepareRes> prepareMergeMsgCardContent(@Body PrepareMergeMsgCardContentRequest prepareMergeMsgCardContentRequest);

    @FormUrlEncoded
    @POST("im/user/active/status/")
    Observable<ActiveResponse> pullUserActiveStatus(@Header("x-tt-request-tag") String str, @Field("source") String str2, @Field("sec_user_ids") String str3, @Field("conv_ids") String str4);

    @GET("im/user/active/update/")
    Observable<ActiveStatusUpdateResponse> pushUserActiveStatus(@Header("x-tt-request-tag") String str, @Query("action") String str2, @Query("new_user_login") int i);

    @GET("im/user/active/update/")
    Observable<ActiveStatusUpdateResponse> pushUserActiveStatus(@Header("x-tt-request-tag") String str, @Query("action") String str2, @Query("new_user_login") int i, @Query("with_frontier") int i2);

    @POST("/aweme/v1/im/share_feed/info/")
    Task<Object> queryAwemeReplyStatus(@Body C358301Ko c358301Ko);

    @FormUrlEncoded
    @POST("multi/aweme/detail/")
    Observable<BatchDetailList> queryBatchAweme(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("request_source") int i, @Field("need_emoji_ids") String str3, @Field("conversation_short_id") String str4, @Field("need_fans_group_dig_info_ids") String str5, @Field("cids") String str6, @Field("selected_co_id") String str7);

    @FormUrlEncoded
    @POST("multi/aweme/detail/")
    Observable<BatchDetailList> queryBatchAweme(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("request_source") int i, @Field("need_emoji_ids") String str3, @Field("conversation_short_id") String str4, @Field("need_fans_group_dig_info_ids") String str5, @Field("cids") String str6, @Field("selected_co_id") String str7, @Field("verification_ids") String str8);

    @FormUrlEncoded
    @POST("/aweme/v1/im/aweme/detail/")
    Observable<BatchDetailList> queryBatchAwemeNew(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("request_source") int i, @Field("need_emoji_ids") String str3, @Field("conversation_short_id") String str4, @Field("need_fans_group_dig_info_ids") String str5, @Field("cids") String str6, @Field("selected_co_id") String str7);

    @FormUrlEncoded
    @POST("/aweme/v1/im/aweme/detail/")
    Observable<BatchDetailList> queryBatchAwemeNew(@Field("aweme_ids") String str, @Field("origin_type") String str2, @Field("request_source") int i, @Field("need_emoji_ids") String str3, @Field("conversation_short_id") String str4, @Field("need_fans_group_dig_info_ids") String str5, @Field("cids") String str6, @Field("selected_co_id") String str7, @Field("verification_ids") String str8);

    @GET("im/conversation/floating_bar/list")
    Observable<FloatingBarResponse> queryFloatingBar(@Query("conversation_short_id") long j, @Query("bar_types") String str);

    @GET("/aweme/v1/im/conversation/floating_bar/configs")
    Observable<FloatingBarConfigsResponse> queryFloatingBarConfigs(@Header("x-tt-request-tag") String str);

    @FormUrlEncoded
    @POST("im/user/info/")
    Task<UserInfo> queryIMUserList(@Field("sec_user_ids") String str);

    @GET("user/profile/scene/")
    Task<IMUser> queryIMUserWithScene(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("source") String str3, @Query("wish_flag") String str4, @Query(Scene.SCENE_SERVICE) int i, @Query("accept_downgrade") int i2);

    @GET("/aweme/v2/im/conversation/info/other/scene")
    Observable<InfoOtherSceneResponse> queryInfoOtherScene(@Query(Scene.SCENE_SERVICE) String str, @Query("conversation_short_id") long j, @Query("share_link_type") int i);

    @GET("user/")
    ListenableFuture<UserStruct> queryUser(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("source") String str3, @Query("wish_flag") String str4);

    @FormUrlEncoded
    @POST("/aweme/v1/im/user/recover/show/")
    Observable<BaseResponse> recoveryReduceRecommendUserRequest(@Field("sec_to_user_id") String str, @Field("group_short_id") String str2, @Field("passive_source") String str3);

    @FormUrlEncoded
    @POST("/aweme/v1/im/user/not/show/")
    Observable<BaseResponse> reduceRecommendUserRequset(@Field("sec_to_user_id") String str, @Field("group_short_id") String str2, @Field("passive_source") String str3);

    @POST("/aweme/v1/im_communication/consecutive_chat/report/")
    Observable<C15IV> reportContinuesChat(@Body C15N0 c15n0);

    @Cacheable(cacheTime = 86400)
    @GET("/aweme/v1/im/group_v2/group_feature_config/get")
    Observable<IMGroupChatConf> requestGroupDynamicConf(@Header("x-tt-request-tag") String str, @Query("with_message_type_setting_config") boolean z, @Query("with_group_setting_config") boolean z2);

    @Cacheable(cacheTime = 86400)
    @GET("/aweme/v1/im/platform/config/global/")
    Observable<IMPlatformGlobalConf> requestMessageConf(@Header("x-tt-request-tag") String str, @Query("with_message_type_setting_config") boolean z, @Query("with_group_setting_config") boolean z2);

    @GET("/ecom_member/facade_douyin/shop_guide/v1/get_shop_guide_info/")
    Observable<GetShopGuideInfoResponse> requestShopGuideInfo();

    @POST("/aweme/v1/user/thanks/interaction/set/")
    Observable<BaseResponse> sendCreatorFeedbackMessage(@Query("op_type") int i, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/aweme/v1/im/user/active/config/set")
    Observable<BaseResponse> sendPrivateActiveUpdateRequest(@Field("status_switch") int i, @Field("user_list") String str, @Field("force_set_type") int i2, @Field("uid_operation") int i3);

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST("/aweme/v1/im/set/chat_block/")
    Observable<BaseResponse> setChatBlock(@Body C408800Ftj c408800Ftj);

    @GET("user/set/settings/")
    Observable<BaseResponse> setItem(@Query("field") String str, @Query("value") int i);

    @FormUrlEncoded
    @POST("im_communication/notice/set_psort_result/")
    Observable<BaseResponse> setPsortResult(@Field("conv_short_id") Long l, @Field("message_id") Long l2, @Field("result") int i);

    @POST("/aweme/v1/im/mix_photo_game/")
    Observable<ShootTogetherResponse> shootTogether(@Body C0MH5 c0mh5);

    @FormUrlEncoded
    @POST("/aweme/v1/im/conversation/floating_bar/update")
    Observable<BaseResponse> updateFloatingBar(@Field("conversation_short_id") long j, @Field("bar_id") String str, @Field("operation") int i);

    @POST("/aweme/v1/im/infra/conversation/upsert_biz_ext/")
    Observable<UpsertSettingsExtResponse> upsertSettingsExt(@Body C407280FrH c407280FrH);
}
