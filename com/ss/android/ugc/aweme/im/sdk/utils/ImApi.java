package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C1867300yaD;
import X.C368390EPq;
import X.C373830EeQ;
import X.C503790JiY;
import X.C781302ue;
import bolts.Task;
import com.bytedance.ies.im.core.api.model.RebootMiscModel;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.im.sdk.chat.seeonce.SeeOnceReportResponse;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.CommunicationResponse;
import com.ss.android.ugc.aweme.im.sdk.detail.model.FansGroupBadMemberResponse;
import com.ss.android.ugc.aweme.im.sdk.group.invite.GroupInviteAiResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.FollowBothUserModel;
import com.ss.android.ugc.aweme.im.sdk.group.model.FollowerSearchResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.GenerateGroupIdResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.GetJumpResourceRequestBody;
import com.ss.android.ugc.aweme.im.sdk.group.model.GetJumpResourceResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupTransferableMembersModel;
import com.ss.android.ugc.aweme.im.sdk.group.review.autocreate.AutoCreateInfoGetResponse;
import com.ss.android.ugc.aweme.im.sdk.group.review.autocreate.AutoCreateInfoSetRequest;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicResponse;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicUpdateResponse;
import com.ss.android.ugc.aweme.im.sdk.model.ActiveLevelResponse;
import com.ss.android.ugc.aweme.im.sdk.model.ReadSwitchStateListResp;
import com.ss.android.ugc.aweme.im.sdk.model.ShareStateResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupMemberActiveResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.RecomFoldGroupsResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SharePanelListResponse;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface ImApi {
    @GET("im/msg/feedback/")
    Observable<BaseResponse> feedBackMsg(@Query(MiPushMessage.KEY_CONTENT) String str, @Query("msg_type") String str2, @Query(Scene.SCENE_SERVICE) String str3, @Query("msg_id") Long l, @Query("con_short_id") Long l2);

    @POST("/aweme/v1/im_communication/misc/")
    Observable<CommunicationResponse> fetchImCommunication(@Body C1867300yaD c1867300yaD, @Header("x-tt-request-tag") String str);

    @Cacheable(cacheTime = 0)
    @GET("im/reboot/misc/")
    Observable<RebootMiscModel> fetchMixInit(@Header("x-tt-request-tag") String str, @Query("r_cell_status") int i, @Query("is_active_x") int i2, @Query("last_rec_hello_time") long j, @Query("im_token") int i3);

    @FormUrlEncoded
    @POST("im/group/get_group_number/")
    Task<GenerateGroupIdResponse> generateGroupNumber(@Field("conversation_short_id") String str);

    @POST("/aweme/v1/im/chatai/chat_topic/info/")
    Observable<AIDoubleTopicResponse> getAIDoubleTopicResponse(@Body C368390EPq c368390EPq);

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST("/aweme/v1/im/user/active_level/info")
    Observable<ActiveLevelResponse> getActiveLevelResponse(@Body C781302ue c781302ue, @Header("x-tt-request-tag") String str);

    @GET("/aweme/v1/im/group_v2/auto_create_info/get")
    ListenableFuture<AutoCreateInfoGetResponse> getAutoCreateFansGroupInfo(@Header("x-tt-request-tag") String str, @Query("source") int i);

    @GET("/aweme/v1/im_communication/related/feed/")
    Observable<FeedItemList> getFavoriteFriendsFeed(@Query("aweme_ids") String str, @Query("need_personal_recommend") String str2, @Query("related_aweme_id") String str3, @Query("related_rt") Integer num);

    @GET("/aweme/v1/im/group_v2/related_friends/get")
    Observable<FollowBothUserModel> getFollowBothUsers(@Query("active_uid") Long l, @Query("passive_uid") Long l2);

    @GET("im/group/members/specified")
    Observable<FansGroupBadMemberResponse> getGroupBadMemberList(@Query("conversation_short_id") long j, @Query("member_types") String str);

    @Cacheable(cacheTime = 0)
    @GET("/aweme/v1/im/chatbot_group/get_info_list")
    Observable<GroupInviteAiResponse> getGroupInviteAiListResponse(@Query("cursor") Long l);

    @Cacheable(cacheTime = 0, desc = "获取群成员活跃时间")
    @GET("im/user/group/online/")
    Observable<GroupMemberActiveResponse> getGroupMemberActiveStatus(@Query("group_id") Long l);

    @GET("/aweme/v1/im/group_v2/transferable_member_list/get")
    Observable<GroupTransferableMembersModel> getGroupTransferableMembers(@Query("conversation_short_id") Long l);

    @POST("/aweme/v1/im_communication/msg_read_switch/")
    Observable<ReadSwitchStateListResp> getMsgReadSwitch(@Body C503790JiY c503790JiY);

    @GET("/aweme/v1/im/group_v2/recom_fold_groups")
    Observable<RecomFoldGroupsResponse> getRecomFoldGroups(@Query("ab_value") String str);

    @Cacheable(cacheTime = 86400, desc = "拉取IM配置信息，如AC")
    @GET("/aweme/v1/im/config/")
    Observable<ResourceConfig> getResourceInfo(@Header("x-tt-request-tag") String str);

    @GET("im/group/webcast/share/list")
    Observable<SharePanelListResponse> getSharePanelList(@Query("get_all") boolean z);

    @GET("im/spotlight/multi_relation/")
    Task<ShareStateResponse> getShareUserCanSendMsg(@Query("sec_to_user_id") String str);

    @Cacheable(cacheTime = 0, desc = "拉取用户关系列表")
    @GET("spotlight/relation/")
    ListenableFuture<RelationFetchResponse> getSpotlightRelation(@Header("x-tt-request-tag") String str, @Query("last_update_active_timestamp") Long l, @Query("count") int i, @Query("source") String str2, @Query("with_fstatus") int i2, @Query("max_time") long j, @Query("min_time") long j2, @Query("address_book_access") int i3, @Query("new_user_login") int i4, @Query("need_sorted_info") Boolean bool, @Query("need_reduce_recommend_list") Boolean bool2, @Query("need_real_network") Boolean bool3, @Query("last_update_real_network_ts") long j3, @Query("need_network_recommend") Boolean bool4, @Query("need_remove_share_panel") Boolean bool5);

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST("im/platform/resource/jump/get")
    Observable<GetJumpResourceResponse> platformResourceJumpGet(@com.bytedance.retrofit2.http.Body GetJumpResourceRequestBody getJumpResourceRequestBody);

    @FormUrlEncoded
    @POST("/aweme/v1/im/read_once/switch/set/")
    Observable<SeeOnceReportResponse> reportReadOnceExp(@Field("switch") int i, @Header("x-tt-request-tag") String str);

    @Cacheable(cacheTime = 86400, desc = "上报多闪是否安装")
    @GET("im/dx/app/status/")
    Observable<BaseResponse> reportXInstall(@Header("x-tt-request-tag") String str, @Query("is_install") int i);

    @GET("im/follower/search/")
    Observable<FollowerSearchResponse> searchFollowers(@Query("keyword") String str, @Query("cursor") int i, @Query("count") int i2, @Query("search_source") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group/update/")
    Observable<BaseResponse> sendGroupUpdateRequest(@Field("group_id") Long l, @Field("type") int i, @Field("update_value") String str);

    @POST("/aweme/v1/im/group_v2/auto_create_info/set")
    Observable<Object> setAutoCreateFansGroupInfo(@Header("x-tt-request-tag") String str, @Body AutoCreateInfoSetRequest autoCreateInfoSetRequest);

    @GET("user/set/settings/")
    Observable<BaseResponse> setItem(@Query("field") String str, @Query("value") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/popup-settings/")
    Observable<BaseResponse> setSetting(@Field("field") String str, @Field("value") int i, @Field("notice_ids") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group_v2/transfer_owner")
    Observable<BaseResponse> transferGroupOwner(@Field("conversation_short_id") Long l, @Field("to_user_id") Long l2);

    @POST("/aweme/v1/im/chatai/chat_topic/update/")
    Observable<AIDoubleTopicUpdateResponse> updateAIDoubleTopic(@Body C373830EeQ c373830EeQ);
}
