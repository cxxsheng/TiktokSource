package com.ss.android.ugc.aweme.im.business.chat.root.roomapi;

import X.C2016607oP;
import X.C20950082n;
import X.C20951082o;
import X.C2121808Cv;
import X.C359201Kx;
import X.C368370EPo;
import X.C405620Fob;
import X.C407780Fs5;
import X.C408040FsV;
import X.C408090Fsa;
import X.C408150Fsg;
import X.C413010G1g;
import X.C446901ho;
import X.C581570Mki;
import bolts.Task;
import com.bd.im.model.group.groupchains.GroupChainsRangeResponse;
import com.bd.im.model.group.groupchains.GroupChainsResponse;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.model.GifSearchKeyResponse;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.model.SuggestMsgResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.PrivateConversationCheckResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.ActivityShareCardResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.GameShareInviteResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.LiveCardResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MLGameReportResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.RoomChannelResp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.ShopBlockBtnShowResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.chapter.ChapterMessageResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.groupinvite.GroupInviteCardResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.incentivechat.IncentiveCardResponseWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment.CommentStatusResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi.ShareCardResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.sharecomment.CommentShareStatusResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.sharecomment.HotspotCommentResponseWrapper;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.CheckResponse;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlusPanelCallbackResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.CollectsDetailResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.EncryptedGroupIdResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.NotifyFriendOpenPushResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.ShareDspMusicDetailList;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WatchBallMatchResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WebLinkCardInfoResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditInfoResponse;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.ResResponse;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.model.FileMetaResponse;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.model.FansGroupLikeListResponse;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.model.FansGroupUrgeCommitResponse;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.model.FansGroupUrgeListResponse;
import com.ss.android.ugc.aweme.im.business.group.model.B2CUrgeCommitResponse;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.textsticker.AiTextStickerResponse;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadAuthKeyConfigV2;
import com.ss.android.ugc.aweme.im.business.sharemergepage.MergeMsgCardGetObjUrlResponse;
import com.ss.android.ugc.aweme.im.business.sharemergepage.MergeMsgCardResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ImPlatformConf;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupPhotoConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyConfigData;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.ReplyFeedbackPopup;
import com.ss.android.ugc.aweme.im.sdk.group.model.EnterpriseEnterUserActionResponse2;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.resource.GetActionBarInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.GetActionBarRequest;
import com.ss.android.ugc.aweme.im.sdk.resource.GetDynamicStrategyRequest;
import com.ss.android.ugc.aweme.im.sdk.resource.GetDynamicStrategyResponse;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import com.ss.android.ugc.aweme.im.streak.model.WidgetFriendInfoResponse;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.Map;
import kotlinx.coroutines.Deferred;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface ChatRoomApi {
    @GET("/aweme/v1/im_communication/aigc/picture/")
    Task<AiTextStickerResponse> aiTextStickerRequest(@Query("uri") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im/b2c/urge/commit/")
    Observable<B2CUrgeCommitResponse> b2cUrgeCommit(@Field("target_user_sec_id") String str, @Field("conversation_id") long j, @Field("last_message_id") long j2, @Field("urge_commit_type") int i);

    @FormUrlEncoded
    @POST("im/conversation/private/check")
    ListenableFuture<PrivateConversationCheckResponse> canSendPic(@Field("conversation_id") String str, @Field("conversation_short_id") long j, @Field("check_type") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/im/platform/plus_panel_available")
    Observable<CheckResponse> checkPlusPanelEntrance(@Field("conversation_id") String str, @Field("conversation_type") Integer num, @Field("plus_panel_type") Integer num2, @Field("conversation_short_id") Long l, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("im/fast_replay/set")
    Observable<BaseResponse> commitActionBarChange(@Field("reply_text") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im_communication/frequency/report")
    ListenableFuture<BaseResponse> commitSendKeyTips(@Field("key") String str, @Field("conversation_short_id") long j);

    @GET("im/msg/feedback/")
    Observable<BaseResponse> feedBackMsg(@Query(MiPushMessage.KEY_CONTENT) String str, @Query("msg_type") String str2, @Query(Scene.SCENE_SERVICE) String str3, @Query("msg_id") Long l, @Query("con_short_id") Long l2);

    @GET("im/resources/hellosticker/")
    Task<GreetEmojiList> fetchFastReplyGreetEmoji(@Query("content_id") String str, @Query("situation_type") String str2);

    @GET("im/resources/hellosticker/")
    Task<GreetEmojiList> fetchGreetEmoji();

    @GET("im/resources/hellosticker/")
    Task<GreetEmojiList> fetchGreetEmoji(@Query("to_sec_uid") String str);

    @GET("/aweme/v1/im/chatai/stream/")
    @Streaming
    Observable<TypedInput> fetchMessageStream(@Query("stream_id") String str, @Query("range_offset") int i, @Query("sugg_idx_offset") int i2, @Header("is-retry") boolean z);

    @GET("im/resources/hellosticker/")
    Observable<GreetEmojiList> fetchMileStoneEmoji(@Query("situation_type") String str);

    @GET("im/resources/hellosticker/")
    Observable<GreetEmojiList> fetchMileStoneEmojiForSingle(@Query("to_sec_uid") String str, @Query("situation_type") String str2);

    @GET("/aweme/v1/im/chatai/stream/")
    @Streaming
    Observable<TypedInput> fetchPlogMessageStream(@Query("stream_id") String str, @Query("sugg_idx_offset") int i, @Query("sub_elements_offset") int i2, @Query("element_inner_offset") int i3, @Header("is-retry") boolean z);

    @GET("/aweme/v1/im/file/meta/")
    Observable<FileMetaResponse> geFileMeta(@Query("conv_short_id") long j, @Query("msg_id") long j2, @Query("uri") String str);

    @GET("/aweme/v1/im/collect_file/meta/get")
    Observable<FileMetaResponse> geFileMetaByFileId(@Query("conv_short_id") long j, @Query("file_id") String str);

    @GET("/aweme/v1/im/group_v2/mix_photo_style/get")
    Observable<AIGroupPhotoConfig> getAIPhotoTemplateData(@Query("conversation_short_id") long j, @Query("conversation_type") int i, @Query("conversation_id") String str);

    @POST("im/actionbar/get")
    ListenableFuture<GetActionBarInfoResponse> getActionBarCustomData(@Body GetActionBarRequest getActionBarRequest);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<ActivityShareCardResponse> getActivityInviteCardInfo(@Field("conversation_short_id") long j, @Field("scene_share_card_req") String str);

    @GET("im/resources/vocabs/")
    Deferred<GifSearchKeyResponse> getAutoEmojiHotwordsFromServer(@Query("source") int i, @Query("topK") int i2);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<ChapterMessageResponse> getChapterStatusInfo(@Field("chapter_share_info_req") String str, @Field("conversation_short_id") long j);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<CommentStatusResponse> getCommentStatus(@Field("conversation_short_id") long j, @Field("comments_status_req") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<CommentShareStatusResponse> getCommentStatusInfo(@Field("conversation_short_id") long j, @Field("comments_status_req") String str);

    @POST("/aweme/v1/im_communication/strategy/dynamic/")
    Observable<GetDynamicStrategyResponse> getDynamicStrategyConfig(@Body GetDynamicStrategyRequest getDynamicStrategyRequest);

    @GET("/aweme/v1/im/group_v2/encrypt_group_id/get/")
    Observable<EncryptedGroupIdResponse> getEncryptedGroupId(@Query("group_id") String str, @Query(Constants.APP_ID) String str2, @Header("x-tt-request-tag") String str3);

    @GET("/aweme/v1/saiyan/im/get/user/enter/action/")
    Observable<EnterpriseEnterUserActionResponse2> getEnterpriseEnterUserEnterAction2(@Header("x-tt-request-tag") String str, @Query("conversation_id") String str2, @Query("conversation_type") int i, @Query("conversation_short_id") Long l, @Query("self_user_id") Long l2, @Query("other_user_id") Long l3, @Query("enter_from") int i2);

    @GET("/aweme/v1/im_communication/related/feed/")
    Observable<FeedItemList> getFavoriteFriendsFeed(@Query("aweme_ids") String str, @Query("need_personal_recommend") String str2, @Query("related_aweme_id") String str3, @Query("related_rt") Integer num);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<GameShareInviteResponse> getGameShareInviteCardInfo(@Field("conversation_short_id") long j, @Field("game_card_status_req") String str);

    @GET("im/resources/reply_recommend/")
    Observable<GifReplyResponse> getGifRecomReplyResponse(@Query("to_uid") long j, @Query("sticker_uri") String str, @Query("sticker_type") int i, @Query("topK") int i2, @Query("display_name") String str2, @Query("source") String str3, @Query("sticker_url") String str4, @Query("has_avatar_emoji") int i3, @Query("gender") int i4, @Query("rec_age") int i5);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group_v2/group_chains_by_id/get")
    Observable<GroupChainsResponse> getGroupChains(@Field("conv_short_id") String str, @Field("chains_id") String str2, @Field("source") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<GroupInviteCardResponse> getGroupInviteCardInfo(@Field("conversation_short_id") long j, @Field("invite_card_req") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<HotspotCommentResponseWrapper> getHotspotCommentStatusInfo(@Field("conversation_short_id") long j, @Field("hotspot_comment_req") String str);

    @GET("/aweme/v1/im/widget/util/files")
    Observable<ResResponse> getImResInfo(@Query(Scene.SCENE_SERVICE) String str);

    @GET("/aweme/v1/im/widget/info")
    Observable<WidgetFriendInfoResponse> getImWidgetFriendInfo(@Query("sec_uids") String str, @Query("source") int i, @Query("ignore_unread_sec_uids") String str2, @Query("need_dynamic_pet_widget") boolean z);

    @GET("/aweme/v1/im/widget/setting")
    Observable<WidgetEditInfoResponse> getImWidgetSettingInfo(@Query("sec_uid") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<IncentiveCardResponseWrapper> getIncentiveCardInfo(@Field("conversation_short_id") long j, @Field("conversation_type") long j2, @Field("incentive_card_request") String str);

    @GET("/aweme/v1/im/group/invite/fans_list")
    Observable<RecommendFansResponse> getInviteFansList(@Query(Scene.SCENE_SERVICE) int i);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<LiveCardResponse> getLiveCardInfo(@Field("conversation_short_id") long j, @Field("live_card_req") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<RoomChannelResp> getLiveChannelInviteCardInfo(@Field("conversation_short_id") long j, @Field("room_channel_share_card_req") String str);

    @POST("/aweme/v1/im_communication/merge_msg_card/get/")
    Observable<MergeMsgCardResponse> getMergeMsgCardList(@Body C20951082o c20951082o);

    @POST("/aweme/v1/im_communication/merge_msg_card/get_object_url/")
    Observable<MergeMsgCardGetObjUrlResponse> getMergeMsgGetObjUrl(@Body C20950082n c20950082n);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group_v2/group_chains_by_range/get")
    Observable<GroupChainsRangeResponse> getRangeGroupChains(@Field("conv_short_id") String str, @Field("begin_version") int i, @Field("end_version") int i2);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<ShareCardResponse> getShareCardInfo(@Field("conversation_short_id") long j, @Field("share_dynamic_card_req") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/info/other")
    Observable<ShopBlockBtnShowResponse> getShopCardBlockInfo(@Field("conversation_short_id") long j, @Field("ec_msg_card_block_setting_req") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/im/b2c/assistant/answer/get/")
    Observable<SuggestMsgResponse> getSmartAssistantSuggestMsg(@Field("to_user_sec_id") String str);

    @GET("im/strategy/config/")
    Observable<StrategyConfigData> getStrategyConfig(@Header("x-tt-request-tag") String str, @Query("scenes") String str2, @Query("is_retry") int i);

    @GET("im/upload/config/v2")
    Observable<UploadAuthKeyConfigV2> getUploadAuthKeyConfigV2();

    @POST("/aweme/v1/im/strategy/dynamic_schema/")
    Observable<WatchBallMatchResponse> getWatchBallMatchResponse(@Body C446901ho c446901ho);

    @GET("/aweme/v1/im_communication/url_visual/get/")
    Observable<WebLinkCardInfoResponse> getWebLinkCardInfo(@Query("message_id") long j);

    @GET("/aweme/v1/im_communication/url_visual/get/")
    Observable<WebLinkCardInfoResponse> getWebLinkCardInfo(@Query("message_id") long j, @Query("conversation_short_id") long j2, @Query("conv_id") String str, @Query("conv_type") int i);

    @GET("im/group/recent_item/dig_list")
    Observable<FansGroupLikeListResponse> groupRecentItemDigList(@Query("group_id") long j, @Query("cursor") long j2, @Query("message_id") String str);

    @FormUrlEncoded
    @POST("im/group/urge/commit/")
    Observable<FansGroupUrgeCommitResponse> groupUrgeCommit(@Field("group_id") long j, @Field("urge_type") int i, @Field("request_urge_cycle_id") String str);

    @GET("im/group/urge/list/")
    Observable<FansGroupUrgeListResponse> groupUrgeList(@Query("group_id") long j, @Query("cursor") long j2, @Query("request_urge_cycle_id") String str);

    @POST("/aweme/v1/im/b2c/assistant/reply/modify/")
    Observable<BaseResponse> modifySmartAssistant(@Body C581570Mki c581570Mki);

    @FormUrlEncoded
    @POST("/aweme/v1/im_communication/msg_reactions/mark_read")
    Observable<BaseResponse> msgDmlikeMarkRead(@Field("conversation_short_id") long j);

    @GET("/aweme/v1/im_communication/notice/turn_push_on")
    Observable<NotifyFriendOpenPushResponse> notifyFriendTurnPushOn(@Query("conv_short_id") Long l, @Query("direction") String str);

    @FormUrlEncoded
    @POST("im/conversation/info/other")
    Observable<InfoOtherResponse> queryChatSimpleInfoOther(@Field("conversation_short_id") long j, @Field("conversation_type") int i, @Field("conversation_id") String str, @Field("ext") String str2, @Field("need_common_insert_notices") Integer num, @Field("need_special_insert_notices") Integer num2, @Field("need_dynamic_domain_info") Integer num3, @Field("need_to_user_status") Integer num4, @Field("need_expression") Integer num5, @Field("ab_results") String str3, @Field("user_roles") String str4, @Field("need_send_msg_preference_tips") Integer num6, @Field(MiPushMessage.KEY_EXTRA) String str5);

    @FormUrlEncoded
    @POST("im/conversation/info/other")
    ListenableFuture<InfoOtherResponse> queryGroupChatInfoOther(@Field("coupon_info_request") String str, @Field("urge_info_request") String str2, @Field("milestone_info_request") String str3, @Field("conversation_short_id") long j, @Field("is_nine_split_screen") boolean z, @Field("conversation_type") int i, @Field("conversation_id") String str4, @Field("get_show_group_create_prompt_request") String str5, @Field("get_notice_intensify_request") String str6, @Field("get_recommend_user_to_follow_request") String str7, @Field("get_to_user_push") int i2, @Field("precise_exposure_request") String str8, @Field("ai_bot_info_request") String str9, @Field("report_consecutive_chat_request") String str10, @Field("user_roles") String str11, @Field("incentive_chat_request") String str12, @Field("ext") String str13, @Field("invoke_scene") int i3, @Field("recent_pfp_version") long j2, @Field("chat_theme_type") String str14, @Field("chat_theme_key") String str15, @Field("chat_theme_version") Integer num, @Field("need_send_msg_preference_tips") Integer num2, @Field(MiPushMessage.KEY_EXTRA) String str16);

    @GET("/aweme/v1/collects/detail/")
    Observable<CollectsDetailResponse> queryShareCollects(@Query("collects_ids") String str, @Query("enter_from") int i);

    @GET("/aweme/v1/music/lite/infos/")
    Observable<ShareDspMusicDetailList> queryShareDspMusic(@Query("music_ids") String str, @Query(Scene.SCENE_SERVICE) int i);

    @FormUrlEncoded
    @POST("im/conversation/info/other")
    ListenableFuture<InfoOtherResponse> querySingleChatInfoOther(@Field("coupon_info_request") String str, @Field("urge_info_request") String str2, @Field("milestone_info_request") String str3, @Field("conversation_short_id") long j, @Field("is_nine_split_screen") boolean z, @Field("conversation_type") int i, @Field("conversation_id") String str4, @Field("get_show_group_create_prompt_request") String str5, @Field("get_notice_intensify_request") String str6, @Field("get_recommend_user_to_follow_request") String str7, @Field("get_to_user_push") int i2, @Field("precise_exposure_request") String str8, @Field("ai_bot_info_request") String str9, @Field("report_consecutive_chat_request") String str10, @Field("user_roles") String str11, @Field("incentive_chat_request") String str12, @Field("invoke_scene") int i3, @Field("need_common_insert_notices") Integer num, @Field("need_special_insert_notices") Integer num2, @Field("need_dynamic_domain_info") Integer num3, @Field("need_to_user_status") Integer num4, @Field("need_expression") Integer num5, @Field("ab_results") String str13, @Field("need_consulting_mode_data") Integer num6, @Field("ext") String str14, @Field("chat_theme_type") String str15, @Field("chat_theme_key") String str16, @Field("chat_theme_version") Integer num7, @Field("need_mate_banner_frequency") Integer num8, @Field("is_new_friend") Integer num9, @Field("chat_theme_bubble_id") String str17, @Field("need_send_msg_preference_tips") Integer num10, @Field(MiPushMessage.KEY_EXTRA) String str18);

    @POST("/aweme/v1/im_communication/url_visual/refresh")
    Observable<BaseResponse> refreshWebLinkCardInfo(@Body C368370EPo c368370EPo);

    @POST("/aweme/v1/im/chatai/reply_feedback/")
    Observable<BaseResponse> replyAIResponseFeedback(@Body C408090Fsa c408090Fsa);

    @POST("/aweme/v1/im/chatai/stream/reply_retry/")
    Observable<C359201Kx> replyAIResponseRetry(@Body C413010G1g c413010G1g);

    @POST("/aweme/v1/im/chatai/reply_feedback_popup/")
    Observable<ReplyFeedbackPopup> replyFeedPopup(@Body C408040FsV c408040FsV);

    @FormUrlEncoded
    @POST("/aweme/v1/im/message/mlbb/click/notice/")
    Observable<MLGameReportResponse> reportGameStatus(@Field(Constants.APP_ID) int i, @Field("room_id") String str, @Field("role_id") String str2, @Field("server_id") int i2);

    @POST("/aweme/v1/im_communication/incentive/report")
    Observable<BaseResponse> reportIncentiveComplete(@Body C407780Fs5 c407780Fs5);

    @GET("/aweme/v1/im/infra/jsb_source/report/")
    ListenableFuture<BaseResponse> reportJsbSendMsgSource(@Query("mail") String str);

    @Cacheable(cacheTime = 86400)
    @GET("/aweme/v1/im/platform/config/conversation/")
    ListenableFuture<ImPlatformConf> requestPlatformConf(@Query("conversation_id") String str, @Query("conversation_type") int i, @Query("conversation_short_id") Long l, @Query("with_plus_panel_config") boolean z, @Query("with_im_menu_config") boolean z2, @Query("with_dynamic_conv_setting_config") boolean z3, @Query("ab_results") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/im/platform/plus_panel_callback")
    Observable<PlusPanelCallbackResponse> requestPlusPanelCallback(@Field("conversation_id") String str, @Field("conversation_type") Integer num, @Field("plus_panel_type") Integer num2, @Field("conversation_short_id") Long l, @FieldMap Map<String, String> map);

    @POST("/aweme/v1/im/chatai/stream/interrupt/")
    Observable<BaseResponse> requestStreamInterrupt(@Body C408150Fsg c408150Fsg);

    @FormUrlEncoded
    @POST("/aweme/v2/video/safety/check/")
    Observable<C2121808Cv> requestVideoSafetyCheck(@Field("item_ids") String str, @Field("refer_string") String str2);

    @GET("im/resources/emoticon/search/")
    Observable<EmojisResponse> searchEmoticon(@Header("im-request-tag") String str, @Query("keyword") String str2, @Query("cursor") int i, @Query("source") String str3, @Query("need_avatar_emoji") Boolean bool, @Query("target_uid") String str4, @Query("conv_id") String str5, @Query("query_index") int i2, @Query("keyword_id") String str6, @Query("has_avatar") int i3, @Query("need_effect") int i4, @Query("timing") int i5, @Query("checksum") String str7, @Query("rec_age") int i6, @Query("gender") int i7);

    @POST("/aweme/v1/im/chatai/agreement_status/set/")
    Observable<BaseResponse> setAiChatAgreementStatusRequest(@Body C2016607oP c2016607oP);

    @POST("/aweme/v1/im_communication/msg_reactions/msg_ext/set")
    Observable<BaseResponse> setMessageExt(@Body C405620Fob c405620Fob);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group_v2/normal/school/verify")
    Observable<BaseResponse> verifyStudent(@Field("entry_year") int i, @Field("college") String str, @Field("conv_id") long j, @Field("is_need_send") boolean z);
}
