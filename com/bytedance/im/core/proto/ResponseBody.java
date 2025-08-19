package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ResponseBody extends Message<ResponseBody, Builder> {
    public static final ProtoAdapter<ResponseBody> ADAPTER = new ProtoAdapter_ResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AckConversationApplyResponseBody#ADAPTER", tag = 2025)
    public final AckConversationApplyResponseBody ack_conversation_apply_body;

    @WireField(adapter = "com.bytedance.im.core.proto.AddUserToBlackResponseBody#ADAPTER", tag = 20019)
    public final AddUserToBlackResponseBody add_user_to_black_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.AudioRecognitionResponseBody#ADAPTER", tag = 2059)
    public final AudioRecognitionResponseBody audio_recognition_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchGetAccountInfoByUserIdResponseBody#ADAPTER", tag = 20010)
    public final BatchGetAccountInfoByUserIdResponseBody batch_account_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchDeleteConversationResponseBody#ADAPTER", tag = 619)
    public final BatchDeleteConversationResponseBody batch_delete_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchDeleteStrangerConversationResponseBody#ADAPTER", tag = 1009)
    public final BatchDeleteStrangerConversationResponseBody batch_delete_stranger_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchGetConversationAuditUnreadResponseBody#ADAPTER", tag = 2042)
    public final BatchGetConversationAuditUnreadResponseBody batch_get_conversation_audit_unread_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchGetConversationMemberListResponseBody#ADAPTER", tag = 12061)
    public final BatchGetConversationMemberListResponseBody batch_get_conversation_member_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchGetConversationParticipantsReadIndexResponseBody#ADAPTER", tag = 2038)
    public final BatchGetConversationParticipantsReadIndexResponseBody batch_get_conversation_participants_readindex;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchGetUserConvListReadIndexResponseBody#ADAPTER", tag = 12049)
    public final BatchGetUserConvListReadIndexResponseBody batch_get_user_convlist_readindex;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchUnmarkMessageResponseBody#ADAPTER", tag = 2056)
    public final BatchUnmarkMessageResponseBody batch_unmark_message;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchUpdateBlockConversationWhiteMemberListResponseBody#ADAPTER", tag = 20007)
    public final BatchUpdateBlockConversationWhiteMemberListResponseBody batch_update_block_conversation_white_member_list_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchUpdateConversationParticipantResponseBody#ADAPTER", tag = 656)
    public final BatchUpdateConversationParticipantResponseBody batch_update_conversation_participant_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchUpsertConversationSettingExtInfoResponseBody#ADAPTER", tag = 924)
    public final BatchUpsertConversationSettingExtInfoResponseBody batch_upsert_conversation_setting_ext_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockConversationResponseBody#ADAPTER", tag = 2020)
    public final BlockConversationResponseBody block_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockMembersResponseBody#ADAPTER", tag = 2019)
    public final BlockMembersResponseBody block_members_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BroadcastRecvMessageResponseBody#ADAPTER", tag = 2008)
    public final BroadcastRecvMessageResponseBody broadcast_recv_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BroadcastSendMessageResponseBody#ADAPTER", tag = 2007)
    public final BroadcastSendMessageResponseBody broadcast_send_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BroadcastUserCounterResponseBody#ADAPTER", tag = 2009)
    public final BroadcastUserCounterResponseBody broadcast_user_counter_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CallVoipResponseBody#ADAPTER", tag = 2012)
    public final CallVoipResponseBody call_voip_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CancelAccountResponseBody#ADAPTER", tag = 20011)
    public final CancelAccountResponseBody cancel_account_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CheckInBlockListResponseBody#ADAPTER", tag = 2034)
    public final CheckInBlockListResponseBody check_in_blocklist_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CheckMessagesPerUserResponseBody#ADAPTER", tag = 210)
    public final CheckMessagesPerUserResponseBody check_messages_per_user_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CheckTokenResponseBody#ADAPTER", tag = 20012)
    public final CheckTokenResponseBody check_token_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ClearConversationAuditUnreadResponseBody#ADAPTER", tag = 2029)
    public final ClearConversationAuditUnreadResponseBody clear_conversation_audit_unread_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ClearConversationMessageResponseBody#ADAPTER", tag = 20031)
    public final ClearConversationMessageResponseBody clear_conversation_message_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ClearConversationMessageV2ResponseBody#ADAPTER", tag = 620)
    public final ClearConversationMessageV2ResponseBody clear_conversation_message_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ClearDeletedConversationResponseBody#ADAPTER", tag = 622)
    public final ClearDeletedConversationResponseBody clear_deleted_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ClientBatchACKResponseBody#ADAPTER", tag = 2057)
    public final ClientBatchACKResponseBody client_batch_ack_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationAddBotsResponseBody#ADAPTER", tag = 670)
    public final ConversationAddBotsResponseBody conversation_add_bots_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationAddParticipantsResponseBody#ADAPTER", tag = 650)
    public final ConversationAddParticipantsResponseBody conversation_add_participants_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCoreSearchResponseBody#ADAPTER", tag = 2101)
    public final ConversationCoreSearchResponseBody conversation_core_search_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationGetBlockMemberListResponseBody#ADAPTER", tag = 20004)
    public final ConversationGetBlockMemberListResponseBody conversation_get_block_member_list;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMessagePreViewResponseBody#ADAPTER", tag = 2103)
    public final ConversationMessagePreViewResponseBody conversation_message_pre_view_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMessageSearchResponseBody#ADAPTER", tag = 2102)
    public final ConversationMessageSearchResponseBody conversation_message_search_body;

    @WireField(adapter = "com.bytedance.im.core.proto.BatchGetConversationOnlineCountResponseBody#ADAPTER", tag = 20008)
    public final BatchGetConversationOnlineCountResponseBody conversation_online_count_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationOnlineParticipantsResponseBody#ADAPTER", tag = 20005)
    public final ConversationOnlineParticipantsResponseBody conversation_online_participants;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationParticipantsListResponseBody#ADAPTER", tag = 605)
    public final ConversationParticipantsListResponseBody conversation_participants_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationPingResponseBody#ADAPTER", tag = 20001)
    public final ConversationPingResponseBody conversation_ping;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationRemoveBotsResponseBody#ADAPTER", tag = 671)
    public final ConversationRemoveBotsResponseBody conversation_remove_bots_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationRemoveParticipantsResponseBody#ADAPTER", tag = 651)
    public final ConversationRemoveParticipantsResponseBody conversation_remove_participants_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationSpecifiedMessageListResponseBody#ADAPTER", tag = 12050)
    public final GetConversationSpecifiedMessageListResponseBody conversation_specified_message_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationUpdateBotResponseBody#ADAPTER", tag = 672)
    public final ConversationUpdateBotResponseBody conversation_update_bot_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CreateConversationV2ResponseBody#ADAPTER", tag = 609)
    public final CreateConversationV2ResponseBody create_conversation_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CreateSubConversationResponseBody#ADAPTER", tag = 616)
    public final CreateSubConversationResponseBody create_sub_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.CreateVoipResponseBody#ADAPTER", tag = 2011)
    public final CreateVoipResponseBody create_voip_body;

    @WireField(adapter = "com.bytedance.im.core.proto.DeleteFriendResponseBody#ADAPTER", tag = 2051)
    public final DeleteFriendResponseBody delete_friend_body;

    @WireField(adapter = "com.bytedance.im.core.proto.FriendInitResponseBody#ADAPTER", tag = 20014)
    public final FriendInitResponseBody friend_init_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetAllRobotsResponseBody#ADAPTER", tag = 20032)
    public final GetAllRobotsResponseBody get_all_robots_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetBlackListResponseBody#ADAPTER", tag = 20023)
    public final GetBlackListResponseBody get_black_list_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetBlockConversationWhiteMemberListResponseBody#ADAPTER", tag = 20006)
    public final GetBlockConversationWhiteMemberListResponseBody get_block_conversation_white_member_list_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetBlockListResponseBody#ADAPTER", tag = 2032)
    public final GetBlockListResponseBody get_blocklist_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCmdMessageRespBody#ADAPTER", tag = 2040)
    public final GetCmdMessageRespBody get_cmd_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCmdMessageRangeResponseBody#ADAPTER", tag = 12040)
    public final GetCmdMessageRangeResponseBody get_cmd_message_range_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConfigsResponseBody#ADAPTER", tag = 2017)
    public final GetConfigsResponseBody get_configs_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationAuditListResponseBody#ADAPTER", tag = 2027)
    public final GetConversationAuditListResponseBody get_conversation_audit_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationAuditSwitchResponseBody#ADAPTER", tag = 2022)
    public final GetConversationAuditSwitchResponseBody get_conversation_audit_switch_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationAuditUnreadResponseBody#ADAPTER", tag = 2028)
    public final GetConversationAuditUnreadResponseBody get_conversation_audit_unread_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationCoreInfoExtResponseBody#ADAPTER", tag = 12051)
    public final GetConversationCoreInfoExtResponseBody get_conversation_core_info_ext_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationInfoListByFavoriteV2ResponseBody#ADAPTER", tag = 611)
    public final GetConversationInfoListByFavoriteV2ResponseBody get_conversation_info_list_by_favorite_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationInfoListByTopV2ResponseBody#ADAPTER", tag = 612)
    public final GetConversationInfoListByTopV2ResponseBody get_conversation_info_list_by_top_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationInfoListV2ResponseBody#ADAPTER", tag = 610)
    public final GetConversationInfoListV2ResponseBody get_conversation_info_list_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationInfoV2ResponseBody#ADAPTER", tag = 608)
    public final GetConversationInfoV2ResponseBody get_conversation_info_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetUserConversationListResponseBody#ADAPTER", tag = 2006)
    public final GetUserConversationListResponseBody get_conversation_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationMarkTypeResponseBody#ADAPTER", tag = 20027)
    public final GetConversationMarkTypeResponseBody get_conversation_mark_type_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationMemberListResponseBody#ADAPTER", tag = 12060)
    public final GetConversationMemberListResponseBody get_conversation_member_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationMessagesByTimeResponseBody#ADAPTER", tag = 310)
    public final GetConversationMessagesByTimeResponseBody get_conversation_messages_by_time_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationSettingInfoExtResponseBody#ADAPTER", tag = 12052)
    public final GetConversationSettingInfoExtResponseBody get_conversation_setting_info_ext_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationsByTagResponseBody#ADAPTER", tag = 2203)
    public final GetConversationsByTagResponseBody get_conversations_by_tag_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationsCheckInfoResponseBody#ADAPTER", tag = 615)
    public final GetConversationsCheckInfoResponseBody get_conversations_checkinfo_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationsCheckInfoV2RespBody#ADAPTER", tag = 12046)
    public final GetConversationsCheckInfoV2RespBody get_conversations_checkinfo_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCSBConversationInfoResponseBody#ADAPTER", tag = 3050)
    public final GetCSBConversationInfoResponseBody get_csb_conv_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCSBUserMessageResponseBody#ADAPTER", tag = 3048)
    public final GetCSBUserMessageResponseBody get_csb_user_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCSBMessageByInitResponseBody#ADAPTER", tag = 3049)
    public final GetCSBMessageByInitResponseBody get_csb_user_message_by_init;

    @WireField(adapter = "com.bytedance.im.core.proto.GetFriendApplyListResponseBody#ADAPTER", tag = 2047)
    public final GetFriendApplyListResponseBody get_friend_apply_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetFriendListResponseBody#ADAPTER", tag = 2050)
    public final GetFriendListResponseBody get_friend_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetFriendReceiveApplyListResponseBody#ADAPTER", tag = 2048)
    public final GetFriendReceiveApplyListResponseBody get_friend_receive_apply_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetGroupManagerInfoResponseBody#ADAPTER", tag = 12044)
    public final GetGroupManagerInfoResponseBody get_group_manager_info;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMediaUrlsResponseBody#ADAPTER", tag = 2004)
    public final GetMediaUrlsResponseBody get_media_urls_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMessageByIdResponseBody#ADAPTER", tag = 211)
    public final GetMessageByIdResponseBody get_message_by_id_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMessageInfoByIndexV2ResponseBody#ADAPTER", tag = 2035)
    public final GetMessageInfoByIndexV2ResponseBody get_message_info_by_index_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMessageInfoByIndexV2RangeResponseBody#ADAPTER", tag = 2041)
    public final GetMessageInfoByIndexV2RangeResponseBody get_message_info_by_index_v2_range_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMessageReadResponseBody#ADAPTER", tag = 20029)
    public final GetMessageReadResponseBody get_message_read_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMessagesByIdListResponseBody#ADAPTER", tag = 212)
    public final GetMessagesByIdListResponseBody get_messages_by_id_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMessagesByUserWithOpenConvsResponseBody#ADAPTER", tag = 16002)
    public final GetMessagesByUserWithOpenConvsResponseBody get_messages_by_user_with_open_convs_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMessagesCheckInfoInConversationResponseBody#ADAPTER", tag = 302)
    public final GetMessagesCheckInfoInConversationResponseBody get_messages_checkinfo_in_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetOpenConvsResponseBody#ADAPTER", tag = 16001)
    public final GetOpenConvsResponseBody get_open_convs_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentCmdConvResponseBody#ADAPTER", tag = 12062)
    public final GetRecentCmdConvResponseBody get_recent_cmd_conv;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentMessageRespBody#ADAPTER", tag = 2039)
    public final GetRecentMessageRespBody get_recent_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentStrangerMessageRespBody#ADAPTER", tag = 12047)
    public final GetRecentStrangerMessageRespBody get_recent_stranger_message;

    @WireField(adapter = "com.bytedance.im.core.proto.GetStrangerConversationListResponseBody#ADAPTER", tag = 1000)
    public final GetStrangerConversationListResponseBody get_stranger_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetStrangerMessagesResponseBody#ADAPTER", tag = 1001)
    public final GetStrangerMessagesResponseBody get_stranger_messages_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetSubConversationResponseBody#ADAPTER", tag = 617)
    public final GetSubConversationResponseBody get_sub_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetSubConversationListResponseBody#ADAPTER", tag = 618)
    public final GetSubConversationListResponseBody get_sub_conversation_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetTagMetaInfoResponseBody#ADAPTER", tag = 2200)
    public final GetTagMetaInfoResponseBody get_tag_meta_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetTicketResponseBody#ADAPTER", tag = 2005)
    public final GetTicketResponseBody get_ticket_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetTotalUnreadCountResponseBody#ADAPTER", tag = 2075)
    public final GetTotalUnreadCountResponseBody get_total_unread_count_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetUploadTokenResponseBody#ADAPTER", tag = 2003)
    public final GetUploadTokenResponseBody get_upload_token_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetUserConversationsByTagResponseBody#ADAPTER", tag = 17001)
    public final GetUserConversationsByTagResponseBody get_user_conversations_by_tag_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetUserMessageResponseBody#ADAPTER", tag = 12048)
    public final GetUserMessageResponseBody get_user_message;

    @WireField(adapter = "com.bytedance.im.core.proto.GetUserMessageWithOpenConvsResponseBody#ADAPTER", tag = 16003)
    public final GetUserMessageWithOpenConvsResponseBody get_user_message_with_open_convs_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GlobalMessageSearchResponseBody#ADAPTER", tag = 2100)
    public final GlobalMessageSearchResponseBody global_message_search_body;

    @WireField(adapter = "com.bytedance.im.core.proto.NewCSBMessageNotify#ADAPTER", tag = MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)
    public final NewCSBMessageNotify has_new_csb_message_notify;

    @WireField(adapter = "com.bytedance.im.core.proto.NewMassChatMessageNotify#ADAPTER", tag = 550)
    public final NewMassChatMessageNotify has_new_mass_chat_message_notify;

    @WireField(adapter = "com.bytedance.im.core.proto.NewMessageNotify#ADAPTER", tag = LivePhotoEditExperiments.DEFAULT)
    public final NewMessageNotify has_new_message_notify;

    @WireField(adapter = "com.bytedance.im.core.proto.NewP2PMessageNotify#ADAPTER", tag = BuildConfig.VERSION_CODE)
    public final NewP2PMessageNotify has_new_p2p_message_notify;

    @WireField(adapter = "com.bytedance.im.core.proto.IsConvsMemberResponseBody#ADAPTER", tag = 2104)
    public final IsConvsMemberResponseBody is_convs_member_body;

    @WireField(adapter = "com.bytedance.im.core.proto.JoinVoipResponseBody#ADAPTER", tag = 2058)
    public final JoinVoipResponseBody join_voip_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ListCommandMessageResponseBody#ADAPTER", tag = 20015)
    public final ListCommandMessageResponseBody list_command_message_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.LoadDeletedConversationResponseBody#ADAPTER", tag = 621)
    public final LoadDeletedConversationResponseBody load_deleted_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ManageTagMetaInfoResponseBody#ADAPTER", tag = 2202)
    public final ManageTagMetaInfoResponseBody manage_tag_meta_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkConversationMessageReadResponseBody#ADAPTER", tag = 20030)
    public final MarkConversationMessageReadResponseBody mark_conversation_message_read;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkConversationReadNotify#ADAPTER", tag = 501)
    public final MarkConversationReadNotify mark_conversation_read_notify;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkConversationResponseBody#ADAPTER", tag = 20026)
    public final MarkConversationResponseBody mark_conversation_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkFriendApplyReadResponseBody#ADAPTER", tag = 20013)
    public final MarkFriendApplyReadResponseBody mark_friend_apply_read_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkMessageResponseBody#ADAPTER", tag = 2036)
    public final MarkMessageResponseBody mark_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkMessageReadResponseBody#ADAPTER", tag = 20028)
    public final MarkMessageReadResponseBody mark_message_read_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkMsgGetUnreadCountResponseBody#ADAPTER", tag = 2055)
    public final MarkMsgGetUnreadCountResponseBody mark_msg_get_unread_count;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkMsgUnreadCountReportResponseBody#ADAPTER", tag = 2054)
    public final MarkMsgUnreadCountReportResponseBody mark_msg_unread_count_report;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkNewChatResponseBody#ADAPTER", tag = 20033)
    public final MarkNewChatResponseBody mark_new_chat_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MassConversationMessageWithoutCommandResponseBody#ADAPTER", tag = 20018)
    public final MassConversationMessageWithoutCommandResponseBody mass_message_without_command_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetMassConversationMemberInfoResponseBody#ADAPTER", tag = 20009)
    public final GetMassConversationMemberInfoResponseBody member_info_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageByInitResponseBody#ADAPTER", tag = 2043)
    public final MessageByInitResponseBody message_by_init;

    @WireField(adapter = "com.bytedance.im.core.proto.MessagesInConversationResponseBody#ADAPTER", tag = 301)
    public final MessagesInConversationResponseBody messages_in_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MessagesPerUserResponseBody#ADAPTER", tag = CameraPositionSearchWaitTime.DEFAULT)
    public final MessagesPerUserResponseBody messages_per_user_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MessagesPerUserInitV2ResponseBody#ADAPTER", tag = 203)
    public final MessagesPerUserInitV2ResponseBody messages_per_user_init_v2_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ModifyMessageExtResponseBody#ADAPTER", tag = 2021)
    public final ModifyMessageExtResponseBody modify_message_ext_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ModifyMessagePropertyResponseBody#ADAPTER", tag = 705)
    public final ModifyMessagePropertyResponseBody modify_message_property_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MultiAckConversationApplyResponseBody#ADAPTER", tag = 12055)
    public final MultiAckConversationApplyResponseBody multi_ack_conversation_apply_body;

    @WireField(adapter = "com.bytedance.im.core.proto.NewFriendMessageNotify#ADAPTER", tag = 507)
    public final NewFriendMessageNotify new_friend_message_notify;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationParticipantsMinIndexV3ResponseBody#ADAPTER", tag = 2001)
    public final GetConversationParticipantsMinIndexV3ResponseBody participants_min_index_body;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationParticipantsReadIndexV3ResponseBody#ADAPTER", tag = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL)
    public final GetConversationParticipantsReadIndexV3ResponseBody participants_read_index_body;

    @WireField(adapter = "com.bytedance.im.core.proto.PreviewerGetConversationInfoListResponseBody#ADAPTER", tag = 2045)
    public final PreviewerGetConversationInfoListResponseBody previewer_get_conversation_info_list_body;

    @WireField(adapter = "com.bytedance.im.core.proto.PreviewerMessagesInConversationResponseBody#ADAPTER", tag = 2044)
    public final PreviewerMessagesInConversationResponseBody previewer_messages_in_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ProfileBatchGetInfoResponseBody#ADAPTER", tag = 2052)
    public final ProfileBatchGetInfoResponseBody profile_batch_get_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ProfileGetInfoResponseBody#ADAPTER", tag = 2015)
    public final ProfileGetInfoResponseBody profile_get_info;

    @WireField(adapter = "com.bytedance.im.core.proto.ProfileSearchInfoResponseBody#ADAPTER", tag = 2053)
    public final ProfileSearchInfoResponseBody profile_search_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.PullMarkMessageResponseBody#ADAPTER", tag = 2037)
    public final PullMarkMessageResponseBody pull_mark_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.RecallMessageResponseBody#ADAPTER", tag = 702)
    public final RecallMessageResponseBody recall_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.RemoveUserFromBlackResponseBody#ADAPTER", tag = 20020)
    public final RemoveUserFromBlackResponseBody remove_user_from_black_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ReplyFriendApplyResponseBody#ADAPTER", tag = 2049)
    public final ReplyFriendApplyResponseBody reply_friend_apply_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ReportClientMetricsResponseBody#ADAPTER", tag = 2016)
    public final ReportClientMetricsResponseBody report_client_metrics_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ReportConversationCoreInfoExtResponseBody#ADAPTER", tag = 12053)
    public final ReportConversationCoreInfoExtResponseBody report_conversation_core_info_ext_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ReportConversationSettingInfoExtResponseBody#ADAPTER", tag = 12054)
    public final ReportConversationSettingInfoExtResponseBody report_conversation_setting_info_ext_body;

    @WireField(adapter = "com.bytedance.im.core.proto.RestoreDeletedConversationResponseBody#ADAPTER", tag = 623)
    public final RestoreDeletedConversationResponseBody restore_deleted_conversation_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SendConversationApplyResponseBody#ADAPTER", tag = 2024)
    public final SendConversationApplyResponseBody send_conversation_apply_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SendFriendApplyResponseBody#ADAPTER", tag = 2046)
    public final SendFriendApplyResponseBody send_friend_apply_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SendMessageResponseBody#ADAPTER", tag = 100)
    public final SendMessageResponseBody send_message_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SendUserActionResponseBody#ADAPTER", tag = 410)
    public final SendUserActionResponseBody send_user_action_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SetBlocklistResponseBody#ADAPTER", tag = 2033)
    public final SetBlocklistResponseBody set_blocklist_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SetConversationCoreInfoResponseBody#ADAPTER", tag = 902)
    public final SetConversationCoreInfoResponseBody set_conversation_core_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SetConversationSettingInfoResponseBody#ADAPTER", tag = 921)
    public final SetConversationSettingInfoResponseBody set_conversation_setting_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SetConversationTagResponseBody#ADAPTER", tag = 2201)
    public final SetConversationTagResponseBody set_conversation_tag_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SetUserAllConversationsSettingsResponseBody#ADAPTER", tag = 17002)
    public final SetUserAllConversationsSettingsResponseBody set_user_all_conversations_settings_body;

    @WireField(adapter = "com.bytedance.im.core.proto.SetUserProfileResponseBody#ADAPTER", tag = 20024)
    public final SetUserProfileResponseBody set_user_profile_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.StrangerNewMessageNotify#ADAPTER", tag = 503)
    public final StrangerNewMessageNotify stranger_has_new_message_notify;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageByInitResponseBody#ADAPTER", tag = 2204)
    public final MessageByInitResponseBody thread_message_by_init;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateBlackUserStateResponseBody#ADAPTER", tag = 20022)
    public final UpdateBlackUserStateResponseBody update_black_user_state_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateConversationAuditSwitchResponseBody#ADAPTER", tag = 2023)
    public final UpdateConversationAuditSwitchResponseBody update_conversation_audit_switch_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateConversationParticipantResponseBody#ADAPTER", tag = 655)
    public final UpdateConversationParticipantResponseBody update_conversation_participant_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateFriendApplyResponseBody#ADAPTER", tag = 20016)
    public final UpdateFriendApplyResponseBody update_friend_apply_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateFriendResponseBody#ADAPTER", tag = 20017)
    public final UpdateFriendResponseBody update_friend_response_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateGroupResponseBody#ADAPTER", tag = 12045)
    public final UpdateGroupResponseBody update_group_info;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateThreadSubscribeStatusResponseBody#ADAPTER", tag = 2205)
    public final UpdateThreadSubscribeStatusResponseBody update_thread_subscribe_status;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateVoipResponseBody#ADAPTER", tag = 2013)
    public final UpdateVoipResponseBody update_voip_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UpsertConversationCoreExtInfoResponseBody#ADAPTER", tag = 904)
    public final UpsertConversationCoreExtInfoResponseBody upsert_conversation_core_ext_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UpsertConversationSettingExtInfoResponseBody#ADAPTER", tag = 922)
    public final UpsertConversationSettingExtInfoResponseBody upsert_conversation_setting_ext_info_body;

    @WireField(adapter = "com.bytedance.im.core.proto.UserIsInMyBlackResponseBody#ADAPTER", tag = 20021)
    public final UserIsInMyBlackResponseBody user_is_in_my_black_response_body;

    public ResponseBody(SendMessageResponseBody sendMessageResponseBody, MessagesPerUserResponseBody messagesPerUserResponseBody, MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody, CheckMessagesPerUserResponseBody checkMessagesPerUserResponseBody, GetMessageByIdResponseBody getMessageByIdResponseBody, GetMessagesByIdListResponseBody getMessagesByIdListResponseBody, MessagesInConversationResponseBody messagesInConversationResponseBody, GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody, GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody, SendUserActionResponseBody sendUserActionResponseBody, NewMessageNotify newMessageNotify, MarkConversationReadNotify markConversationReadNotify, StrangerNewMessageNotify strangerNewMessageNotify, NewP2PMessageNotify newP2PMessageNotify, NewFriendMessageNotify newFriendMessageNotify, NewCSBMessageNotify newCSBMessageNotify, NewMassChatMessageNotify newMassChatMessageNotify, GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody, CreateSubConversationResponseBody createSubConversationResponseBody, GetSubConversationResponseBody getSubConversationResponseBody, GetSubConversationListResponseBody getSubConversationListResponseBody, BatchDeleteConversationResponseBody batchDeleteConversationResponseBody, ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody, LoadDeletedConversationResponseBody loadDeletedConversationResponseBody, ClearDeletedConversationResponseBody clearDeletedConversationResponseBody, RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody, GetConversationInfoV2ResponseBody getConversationInfoV2ResponseBody, CreateConversationV2ResponseBody createConversationV2ResponseBody, GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody, GetConversationInfoListByFavoriteV2ResponseBody getConversationInfoListByFavoriteV2ResponseBody, GetConversationInfoListByTopV2ResponseBody getConversationInfoListByTopV2ResponseBody, ConversationParticipantsListResponseBody conversationParticipantsListResponseBody, ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody, ConversationRemoveParticipantsResponseBody conversationRemoveParticipantsResponseBody, UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody, BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody, ConversationAddBotsResponseBody conversationAddBotsResponseBody, ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody, ConversationUpdateBotResponseBody conversationUpdateBotResponseBody, RecallMessageResponseBody recallMessageResponseBody, ModifyMessagePropertyResponseBody modifyMessagePropertyResponseBody, SetConversationCoreInfoResponseBody setConversationCoreInfoResponseBody, UpsertConversationCoreExtInfoResponseBody upsertConversationCoreExtInfoResponseBody, SetConversationSettingInfoResponseBody setConversationSettingInfoResponseBody, UpsertConversationSettingExtInfoResponseBody upsertConversationSettingExtInfoResponseBody, BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody, GetStrangerConversationListResponseBody getStrangerConversationListResponseBody, GetStrangerMessagesResponseBody getStrangerMessagesResponseBody, BatchDeleteStrangerConversationResponseBody batchDeleteStrangerConversationResponseBody, GetConversationParticipantsReadIndexV3ResponseBody getConversationParticipantsReadIndexV3ResponseBody, GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody, GetUploadTokenResponseBody getUploadTokenResponseBody, GetMediaUrlsResponseBody getMediaUrlsResponseBody, GetTicketResponseBody getTicketResponseBody, GetUserConversationListResponseBody getUserConversationListResponseBody, BroadcastSendMessageResponseBody broadcastSendMessageResponseBody, BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody, BroadcastUserCounterResponseBody broadcastUserCounterResponseBody, CreateVoipResponseBody createVoipResponseBody, CallVoipResponseBody callVoipResponseBody, UpdateVoipResponseBody updateVoipResponseBody, ProfileGetInfoResponseBody profileGetInfoResponseBody, ReportClientMetricsResponseBody reportClientMetricsResponseBody, GetConfigsResponseBody getConfigsResponseBody, BlockMembersResponseBody blockMembersResponseBody, BlockConversationResponseBody blockConversationResponseBody, ModifyMessageExtResponseBody modifyMessageExtResponseBody, GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody, UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody, SendConversationApplyResponseBody sendConversationApplyResponseBody, AckConversationApplyResponseBody ackConversationApplyResponseBody, GetConversationAuditListResponseBody getConversationAuditListResponseBody, GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody, ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody, GetBlockListResponseBody getBlockListResponseBody, SetBlocklistResponseBody setBlocklistResponseBody, CheckInBlockListResponseBody checkInBlockListResponseBody, GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody, MarkMessageResponseBody markMessageResponseBody, PullMarkMessageResponseBody pullMarkMessageResponseBody, BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody, GetRecentMessageRespBody getRecentMessageRespBody, GetCmdMessageRespBody getCmdMessageRespBody, GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody, BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody, MessageByInitResponseBody messageByInitResponseBody, PreviewerMessagesInConversationResponseBody previewerMessagesInConversationResponseBody, PreviewerGetConversationInfoListResponseBody previewerGetConversationInfoListResponseBody, SendFriendApplyResponseBody sendFriendApplyResponseBody, GetFriendApplyListResponseBody getFriendApplyListResponseBody, GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody, ReplyFriendApplyResponseBody replyFriendApplyResponseBody, GetFriendListResponseBody getFriendListResponseBody, DeleteFriendResponseBody deleteFriendResponseBody, ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody, ProfileSearchInfoResponseBody profileSearchInfoResponseBody, MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody, MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody, BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody, ClientBatchACKResponseBody clientBatchACKResponseBody, JoinVoipResponseBody joinVoipResponseBody, AudioRecognitionResponseBody audioRecognitionResponseBody, GlobalMessageSearchResponseBody globalMessageSearchResponseBody, ConversationCoreSearchResponseBody conversationCoreSearchResponseBody, ConversationMessageSearchResponseBody conversationMessageSearchResponseBody, ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody, IsConvsMemberResponseBody isConvsMemberResponseBody, MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody, GetTagMetaInfoResponseBody getTagMetaInfoResponseBody, SetConversationTagResponseBody setConversationTagResponseBody, ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody, GetConversationsByTagResponseBody getConversationsByTagResponseBody, MessageByInitResponseBody messageByInitResponseBody2, UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody, GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody, GetGroupManagerInfoResponseBody getGroupManagerInfoResponseBody, UpdateGroupResponseBody updateGroupResponseBody, GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody, GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody, GetUserMessageResponseBody getUserMessageResponseBody, BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody, GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody, GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody, GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody, ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody, ReportConversationSettingInfoExtResponseBody reportConversationSettingInfoExtResponseBody, GetConversationMemberListResponseBody getConversationMemberListResponseBody, BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody, GetRecentCmdConvResponseBody getRecentCmdConvResponseBody, GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody, ConversationPingResponseBody conversationPingResponseBody, ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody, ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody, GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody, BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody, GetOpenConvsResponseBody getOpenConvsResponseBody, GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody, GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody, GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody, SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody, BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody, GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody, BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody, CancelAccountResponseBody cancelAccountResponseBody, CheckTokenResponseBody checkTokenResponseBody, MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody, FriendInitResponseBody friendInitResponseBody, ListCommandMessageResponseBody listCommandMessageResponseBody, UpdateFriendApplyResponseBody updateFriendApplyResponseBody, UpdateFriendResponseBody updateFriendResponseBody, MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody, AddUserToBlackResponseBody addUserToBlackResponseBody, RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody, UserIsInMyBlackResponseBody userIsInMyBlackResponseBody, UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody, GetBlackListResponseBody getBlackListResponseBody, SetUserProfileResponseBody setUserProfileResponseBody, MarkConversationResponseBody markConversationResponseBody, GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody, MarkMessageReadResponseBody markMessageReadResponseBody, GetMessageReadResponseBody getMessageReadResponseBody, MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody, ClearConversationMessageResponseBody clearConversationMessageResponseBody, GetAllRobotsResponseBody getAllRobotsResponseBody, MarkNewChatResponseBody markNewChatResponseBody, GetCSBUserMessageResponseBody getCSBUserMessageResponseBody, GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody, GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody) {
        this(sendMessageResponseBody, messagesPerUserResponseBody, messagesPerUserInitV2ResponseBody, checkMessagesPerUserResponseBody, getMessageByIdResponseBody, getMessagesByIdListResponseBody, messagesInConversationResponseBody, getMessagesCheckInfoInConversationResponseBody, getConversationMessagesByTimeResponseBody, sendUserActionResponseBody, newMessageNotify, markConversationReadNotify, strangerNewMessageNotify, newP2PMessageNotify, newFriendMessageNotify, newCSBMessageNotify, newMassChatMessageNotify, getConversationsCheckInfoResponseBody, createSubConversationResponseBody, getSubConversationResponseBody, getSubConversationListResponseBody, batchDeleteConversationResponseBody, clearConversationMessageV2ResponseBody, loadDeletedConversationResponseBody, clearDeletedConversationResponseBody, restoreDeletedConversationResponseBody, getConversationInfoV2ResponseBody, createConversationV2ResponseBody, getConversationInfoListV2ResponseBody, getConversationInfoListByFavoriteV2ResponseBody, getConversationInfoListByTopV2ResponseBody, conversationParticipantsListResponseBody, conversationAddParticipantsResponseBody, conversationRemoveParticipantsResponseBody, updateConversationParticipantResponseBody, batchUpdateConversationParticipantResponseBody, conversationAddBotsResponseBody, conversationRemoveBotsResponseBody, conversationUpdateBotResponseBody, recallMessageResponseBody, modifyMessagePropertyResponseBody, setConversationCoreInfoResponseBody, upsertConversationCoreExtInfoResponseBody, setConversationSettingInfoResponseBody, upsertConversationSettingExtInfoResponseBody, batchUpsertConversationSettingExtInfoResponseBody, getStrangerConversationListResponseBody, getStrangerMessagesResponseBody, batchDeleteStrangerConversationResponseBody, getConversationParticipantsReadIndexV3ResponseBody, getConversationParticipantsMinIndexV3ResponseBody, getUploadTokenResponseBody, getMediaUrlsResponseBody, getTicketResponseBody, getUserConversationListResponseBody, broadcastSendMessageResponseBody, broadcastRecvMessageResponseBody, broadcastUserCounterResponseBody, createVoipResponseBody, callVoipResponseBody, updateVoipResponseBody, profileGetInfoResponseBody, reportClientMetricsResponseBody, getConfigsResponseBody, blockMembersResponseBody, blockConversationResponseBody, modifyMessageExtResponseBody, getConversationAuditSwitchResponseBody, updateConversationAuditSwitchResponseBody, sendConversationApplyResponseBody, ackConversationApplyResponseBody, getConversationAuditListResponseBody, getConversationAuditUnreadResponseBody, clearConversationAuditUnreadResponseBody, getBlockListResponseBody, setBlocklistResponseBody, checkInBlockListResponseBody, getMessageInfoByIndexV2ResponseBody, markMessageResponseBody, pullMarkMessageResponseBody, batchGetConversationParticipantsReadIndexResponseBody, getRecentMessageRespBody, getCmdMessageRespBody, getMessageInfoByIndexV2RangeResponseBody, batchGetConversationAuditUnreadResponseBody, messageByInitResponseBody, previewerMessagesInConversationResponseBody, previewerGetConversationInfoListResponseBody, sendFriendApplyResponseBody, getFriendApplyListResponseBody, getFriendReceiveApplyListResponseBody, replyFriendApplyResponseBody, getFriendListResponseBody, deleteFriendResponseBody, profileBatchGetInfoResponseBody, profileSearchInfoResponseBody, markMsgUnreadCountReportResponseBody, markMsgGetUnreadCountResponseBody, batchUnmarkMessageResponseBody, clientBatchACKResponseBody, joinVoipResponseBody, audioRecognitionResponseBody, globalMessageSearchResponseBody, conversationCoreSearchResponseBody, conversationMessageSearchResponseBody, conversationMessagePreViewResponseBody, isConvsMemberResponseBody, multiAckConversationApplyResponseBody, getTagMetaInfoResponseBody, setConversationTagResponseBody, manageTagMetaInfoResponseBody, getConversationsByTagResponseBody, messageByInitResponseBody2, updateThreadSubscribeStatusResponseBody, getCmdMessageRangeResponseBody, getGroupManagerInfoResponseBody, updateGroupResponseBody, getConversationsCheckInfoV2RespBody, getRecentStrangerMessageRespBody, getUserMessageResponseBody, batchGetUserConvListReadIndexResponseBody, getConversationSpecifiedMessageListResponseBody, getConversationCoreInfoExtResponseBody, getConversationSettingInfoExtResponseBody, reportConversationCoreInfoExtResponseBody, reportConversationSettingInfoExtResponseBody, getConversationMemberListResponseBody, batchGetConversationMemberListResponseBody, getRecentCmdConvResponseBody, getTotalUnreadCountResponseBody, conversationPingResponseBody, conversationGetBlockMemberListResponseBody, conversationOnlineParticipantsResponseBody, getBlockConversationWhiteMemberListResponseBody, batchUpdateBlockConversationWhiteMemberListResponseBody, getOpenConvsResponseBody, getMessagesByUserWithOpenConvsResponseBody, getUserMessageWithOpenConvsResponseBody, getUserConversationsByTagResponseBody, setUserAllConversationsSettingsResponseBody, batchGetConversationOnlineCountResponseBody, getMassConversationMemberInfoResponseBody, batchGetAccountInfoByUserIdResponseBody, cancelAccountResponseBody, checkTokenResponseBody, markFriendApplyReadResponseBody, friendInitResponseBody, listCommandMessageResponseBody, updateFriendApplyResponseBody, updateFriendResponseBody, massConversationMessageWithoutCommandResponseBody, addUserToBlackResponseBody, removeUserFromBlackResponseBody, userIsInMyBlackResponseBody, updateBlackUserStateResponseBody, getBlackListResponseBody, setUserProfileResponseBody, markConversationResponseBody, getConversationMarkTypeResponseBody, markMessageReadResponseBody, getMessageReadResponseBody, markConversationMessageReadResponseBody, clearConversationMessageResponseBody, getAllRobotsResponseBody, markNewChatResponseBody, getCSBUserMessageResponseBody, getCSBMessageByInitResponseBody, getCSBConversationInfoResponseBody, ByteString.EMPTY);
    }

    public ResponseBody(SendMessageResponseBody sendMessageResponseBody, MessagesPerUserResponseBody messagesPerUserResponseBody, MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody, CheckMessagesPerUserResponseBody checkMessagesPerUserResponseBody, GetMessageByIdResponseBody getMessageByIdResponseBody, GetMessagesByIdListResponseBody getMessagesByIdListResponseBody, MessagesInConversationResponseBody messagesInConversationResponseBody, GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody, GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody, SendUserActionResponseBody sendUserActionResponseBody, NewMessageNotify newMessageNotify, MarkConversationReadNotify markConversationReadNotify, StrangerNewMessageNotify strangerNewMessageNotify, NewP2PMessageNotify newP2PMessageNotify, NewFriendMessageNotify newFriendMessageNotify, NewCSBMessageNotify newCSBMessageNotify, NewMassChatMessageNotify newMassChatMessageNotify, GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody, CreateSubConversationResponseBody createSubConversationResponseBody, GetSubConversationResponseBody getSubConversationResponseBody, GetSubConversationListResponseBody getSubConversationListResponseBody, BatchDeleteConversationResponseBody batchDeleteConversationResponseBody, ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody, LoadDeletedConversationResponseBody loadDeletedConversationResponseBody, ClearDeletedConversationResponseBody clearDeletedConversationResponseBody, RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody, GetConversationInfoV2ResponseBody getConversationInfoV2ResponseBody, CreateConversationV2ResponseBody createConversationV2ResponseBody, GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody, GetConversationInfoListByFavoriteV2ResponseBody getConversationInfoListByFavoriteV2ResponseBody, GetConversationInfoListByTopV2ResponseBody getConversationInfoListByTopV2ResponseBody, ConversationParticipantsListResponseBody conversationParticipantsListResponseBody, ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody, ConversationRemoveParticipantsResponseBody conversationRemoveParticipantsResponseBody, UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody, BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody, ConversationAddBotsResponseBody conversationAddBotsResponseBody, ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody, ConversationUpdateBotResponseBody conversationUpdateBotResponseBody, RecallMessageResponseBody recallMessageResponseBody, ModifyMessagePropertyResponseBody modifyMessagePropertyResponseBody, SetConversationCoreInfoResponseBody setConversationCoreInfoResponseBody, UpsertConversationCoreExtInfoResponseBody upsertConversationCoreExtInfoResponseBody, SetConversationSettingInfoResponseBody setConversationSettingInfoResponseBody, UpsertConversationSettingExtInfoResponseBody upsertConversationSettingExtInfoResponseBody, BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody, GetStrangerConversationListResponseBody getStrangerConversationListResponseBody, GetStrangerMessagesResponseBody getStrangerMessagesResponseBody, BatchDeleteStrangerConversationResponseBody batchDeleteStrangerConversationResponseBody, GetConversationParticipantsReadIndexV3ResponseBody getConversationParticipantsReadIndexV3ResponseBody, GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody, GetUploadTokenResponseBody getUploadTokenResponseBody, GetMediaUrlsResponseBody getMediaUrlsResponseBody, GetTicketResponseBody getTicketResponseBody, GetUserConversationListResponseBody getUserConversationListResponseBody, BroadcastSendMessageResponseBody broadcastSendMessageResponseBody, BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody, BroadcastUserCounterResponseBody broadcastUserCounterResponseBody, CreateVoipResponseBody createVoipResponseBody, CallVoipResponseBody callVoipResponseBody, UpdateVoipResponseBody updateVoipResponseBody, ProfileGetInfoResponseBody profileGetInfoResponseBody, ReportClientMetricsResponseBody reportClientMetricsResponseBody, GetConfigsResponseBody getConfigsResponseBody, BlockMembersResponseBody blockMembersResponseBody, BlockConversationResponseBody blockConversationResponseBody, ModifyMessageExtResponseBody modifyMessageExtResponseBody, GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody, UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody, SendConversationApplyResponseBody sendConversationApplyResponseBody, AckConversationApplyResponseBody ackConversationApplyResponseBody, GetConversationAuditListResponseBody getConversationAuditListResponseBody, GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody, ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody, GetBlockListResponseBody getBlockListResponseBody, SetBlocklistResponseBody setBlocklistResponseBody, CheckInBlockListResponseBody checkInBlockListResponseBody, GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody, MarkMessageResponseBody markMessageResponseBody, PullMarkMessageResponseBody pullMarkMessageResponseBody, BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody, GetRecentMessageRespBody getRecentMessageRespBody, GetCmdMessageRespBody getCmdMessageRespBody, GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody, BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody, MessageByInitResponseBody messageByInitResponseBody, PreviewerMessagesInConversationResponseBody previewerMessagesInConversationResponseBody, PreviewerGetConversationInfoListResponseBody previewerGetConversationInfoListResponseBody, SendFriendApplyResponseBody sendFriendApplyResponseBody, GetFriendApplyListResponseBody getFriendApplyListResponseBody, GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody, ReplyFriendApplyResponseBody replyFriendApplyResponseBody, GetFriendListResponseBody getFriendListResponseBody, DeleteFriendResponseBody deleteFriendResponseBody, ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody, ProfileSearchInfoResponseBody profileSearchInfoResponseBody, MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody, MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody, BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody, ClientBatchACKResponseBody clientBatchACKResponseBody, JoinVoipResponseBody joinVoipResponseBody, AudioRecognitionResponseBody audioRecognitionResponseBody, GlobalMessageSearchResponseBody globalMessageSearchResponseBody, ConversationCoreSearchResponseBody conversationCoreSearchResponseBody, ConversationMessageSearchResponseBody conversationMessageSearchResponseBody, ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody, IsConvsMemberResponseBody isConvsMemberResponseBody, MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody, GetTagMetaInfoResponseBody getTagMetaInfoResponseBody, SetConversationTagResponseBody setConversationTagResponseBody, ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody, GetConversationsByTagResponseBody getConversationsByTagResponseBody, MessageByInitResponseBody messageByInitResponseBody2, UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody, GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody, GetGroupManagerInfoResponseBody getGroupManagerInfoResponseBody, UpdateGroupResponseBody updateGroupResponseBody, GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody, GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody, GetUserMessageResponseBody getUserMessageResponseBody, BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody, GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody, GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody, GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody, ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody, ReportConversationSettingInfoExtResponseBody reportConversationSettingInfoExtResponseBody, GetConversationMemberListResponseBody getConversationMemberListResponseBody, BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody, GetRecentCmdConvResponseBody getRecentCmdConvResponseBody, GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody, ConversationPingResponseBody conversationPingResponseBody, ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody, ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody, GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody, BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody, GetOpenConvsResponseBody getOpenConvsResponseBody, GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody, GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody, GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody, SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody, BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody, GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody, BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody, CancelAccountResponseBody cancelAccountResponseBody, CheckTokenResponseBody checkTokenResponseBody, MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody, FriendInitResponseBody friendInitResponseBody, ListCommandMessageResponseBody listCommandMessageResponseBody, UpdateFriendApplyResponseBody updateFriendApplyResponseBody, UpdateFriendResponseBody updateFriendResponseBody, MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody, AddUserToBlackResponseBody addUserToBlackResponseBody, RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody, UserIsInMyBlackResponseBody userIsInMyBlackResponseBody, UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody, GetBlackListResponseBody getBlackListResponseBody, SetUserProfileResponseBody setUserProfileResponseBody, MarkConversationResponseBody markConversationResponseBody, GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody, MarkMessageReadResponseBody markMessageReadResponseBody, GetMessageReadResponseBody getMessageReadResponseBody, MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody, ClearConversationMessageResponseBody clearConversationMessageResponseBody, GetAllRobotsResponseBody getAllRobotsResponseBody, MarkNewChatResponseBody markNewChatResponseBody, GetCSBUserMessageResponseBody getCSBUserMessageResponseBody, GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody, GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody, ByteString byteString) {
        super(ADAPTER, byteString);
        this.send_message_body = sendMessageResponseBody;
        this.messages_per_user_body = messagesPerUserResponseBody;
        this.messages_per_user_init_v2_body = messagesPerUserInitV2ResponseBody;
        this.check_messages_per_user_body = checkMessagesPerUserResponseBody;
        this.get_message_by_id_body = getMessageByIdResponseBody;
        this.get_messages_by_id_list_body = getMessagesByIdListResponseBody;
        this.messages_in_conversation_body = messagesInConversationResponseBody;
        this.get_messages_checkinfo_in_conversation_body = getMessagesCheckInfoInConversationResponseBody;
        this.get_conversation_messages_by_time_body = getConversationMessagesByTimeResponseBody;
        this.send_user_action_body = sendUserActionResponseBody;
        this.has_new_message_notify = newMessageNotify;
        this.mark_conversation_read_notify = markConversationReadNotify;
        this.stranger_has_new_message_notify = strangerNewMessageNotify;
        this.has_new_p2p_message_notify = newP2PMessageNotify;
        this.new_friend_message_notify = newFriendMessageNotify;
        this.has_new_csb_message_notify = newCSBMessageNotify;
        this.has_new_mass_chat_message_notify = newMassChatMessageNotify;
        this.get_conversations_checkinfo_body = getConversationsCheckInfoResponseBody;
        this.create_sub_conversation_body = createSubConversationResponseBody;
        this.get_sub_conversation_body = getSubConversationResponseBody;
        this.get_sub_conversation_list_body = getSubConversationListResponseBody;
        this.batch_delete_conversation_body = batchDeleteConversationResponseBody;
        this.clear_conversation_message_v2_body = clearConversationMessageV2ResponseBody;
        this.load_deleted_conversation_body = loadDeletedConversationResponseBody;
        this.clear_deleted_conversation_body = clearDeletedConversationResponseBody;
        this.restore_deleted_conversation_body = restoreDeletedConversationResponseBody;
        this.get_conversation_info_v2_body = getConversationInfoV2ResponseBody;
        this.create_conversation_v2_body = createConversationV2ResponseBody;
        this.get_conversation_info_list_v2_body = getConversationInfoListV2ResponseBody;
        this.get_conversation_info_list_by_favorite_v2_body = getConversationInfoListByFavoriteV2ResponseBody;
        this.get_conversation_info_list_by_top_v2_body = getConversationInfoListByTopV2ResponseBody;
        this.conversation_participants_body = conversationParticipantsListResponseBody;
        this.conversation_add_participants_body = conversationAddParticipantsResponseBody;
        this.conversation_remove_participants_body = conversationRemoveParticipantsResponseBody;
        this.update_conversation_participant_body = updateConversationParticipantResponseBody;
        this.batch_update_conversation_participant_body = batchUpdateConversationParticipantResponseBody;
        this.conversation_add_bots_body = conversationAddBotsResponseBody;
        this.conversation_remove_bots_body = conversationRemoveBotsResponseBody;
        this.conversation_update_bot_body = conversationUpdateBotResponseBody;
        this.recall_message_body = recallMessageResponseBody;
        this.modify_message_property_body = modifyMessagePropertyResponseBody;
        this.set_conversation_core_info_body = setConversationCoreInfoResponseBody;
        this.upsert_conversation_core_ext_info_body = upsertConversationCoreExtInfoResponseBody;
        this.set_conversation_setting_info_body = setConversationSettingInfoResponseBody;
        this.upsert_conversation_setting_ext_info_body = upsertConversationSettingExtInfoResponseBody;
        this.batch_upsert_conversation_setting_ext_info_body = batchUpsertConversationSettingExtInfoResponseBody;
        this.get_stranger_conversation_body = getStrangerConversationListResponseBody;
        this.get_stranger_messages_body = getStrangerMessagesResponseBody;
        this.batch_delete_stranger_conversation_body = batchDeleteStrangerConversationResponseBody;
        this.participants_read_index_body = getConversationParticipantsReadIndexV3ResponseBody;
        this.participants_min_index_body = getConversationParticipantsMinIndexV3ResponseBody;
        this.get_upload_token_body = getUploadTokenResponseBody;
        this.get_media_urls_body = getMediaUrlsResponseBody;
        this.get_ticket_body = getTicketResponseBody;
        this.get_conversation_list_body = getUserConversationListResponseBody;
        this.broadcast_send_message_body = broadcastSendMessageResponseBody;
        this.broadcast_recv_message_body = broadcastRecvMessageResponseBody;
        this.broadcast_user_counter_body = broadcastUserCounterResponseBody;
        this.create_voip_body = createVoipResponseBody;
        this.call_voip_body = callVoipResponseBody;
        this.update_voip_body = updateVoipResponseBody;
        this.profile_get_info = profileGetInfoResponseBody;
        this.report_client_metrics_body = reportClientMetricsResponseBody;
        this.get_configs_body = getConfigsResponseBody;
        this.block_members_body = blockMembersResponseBody;
        this.block_conversation_body = blockConversationResponseBody;
        this.modify_message_ext_body = modifyMessageExtResponseBody;
        this.get_conversation_audit_switch_body = getConversationAuditSwitchResponseBody;
        this.update_conversation_audit_switch_body = updateConversationAuditSwitchResponseBody;
        this.send_conversation_apply_body = sendConversationApplyResponseBody;
        this.ack_conversation_apply_body = ackConversationApplyResponseBody;
        this.get_conversation_audit_list_body = getConversationAuditListResponseBody;
        this.get_conversation_audit_unread_body = getConversationAuditUnreadResponseBody;
        this.clear_conversation_audit_unread_body = clearConversationAuditUnreadResponseBody;
        this.get_blocklist_body = getBlockListResponseBody;
        this.set_blocklist_body = setBlocklistResponseBody;
        this.check_in_blocklist_body = checkInBlockListResponseBody;
        this.get_message_info_by_index_v2_body = getMessageInfoByIndexV2ResponseBody;
        this.mark_message_body = markMessageResponseBody;
        this.pull_mark_message_body = pullMarkMessageResponseBody;
        this.batch_get_conversation_participants_readindex = batchGetConversationParticipantsReadIndexResponseBody;
        this.get_recent_message_body = getRecentMessageRespBody;
        this.get_cmd_message_body = getCmdMessageRespBody;
        this.get_message_info_by_index_v2_range_body = getMessageInfoByIndexV2RangeResponseBody;
        this.batch_get_conversation_audit_unread_body = batchGetConversationAuditUnreadResponseBody;
        this.message_by_init = messageByInitResponseBody;
        this.previewer_messages_in_conversation_body = previewerMessagesInConversationResponseBody;
        this.previewer_get_conversation_info_list_body = previewerGetConversationInfoListResponseBody;
        this.send_friend_apply_body = sendFriendApplyResponseBody;
        this.get_friend_apply_list_body = getFriendApplyListResponseBody;
        this.get_friend_receive_apply_list_body = getFriendReceiveApplyListResponseBody;
        this.reply_friend_apply_body = replyFriendApplyResponseBody;
        this.get_friend_list_body = getFriendListResponseBody;
        this.delete_friend_body = deleteFriendResponseBody;
        this.profile_batch_get_info_body = profileBatchGetInfoResponseBody;
        this.profile_search_info_body = profileSearchInfoResponseBody;
        this.mark_msg_unread_count_report = markMsgUnreadCountReportResponseBody;
        this.mark_msg_get_unread_count = markMsgGetUnreadCountResponseBody;
        this.batch_unmark_message = batchUnmarkMessageResponseBody;
        this.client_batch_ack_body = clientBatchACKResponseBody;
        this.join_voip_body = joinVoipResponseBody;
        this.audio_recognition_body = audioRecognitionResponseBody;
        this.global_message_search_body = globalMessageSearchResponseBody;
        this.conversation_core_search_body = conversationCoreSearchResponseBody;
        this.conversation_message_search_body = conversationMessageSearchResponseBody;
        this.conversation_message_pre_view_body = conversationMessagePreViewResponseBody;
        this.is_convs_member_body = isConvsMemberResponseBody;
        this.multi_ack_conversation_apply_body = multiAckConversationApplyResponseBody;
        this.get_tag_meta_info_body = getTagMetaInfoResponseBody;
        this.set_conversation_tag_body = setConversationTagResponseBody;
        this.manage_tag_meta_info_body = manageTagMetaInfoResponseBody;
        this.get_conversations_by_tag_body = getConversationsByTagResponseBody;
        this.thread_message_by_init = messageByInitResponseBody2;
        this.update_thread_subscribe_status = updateThreadSubscribeStatusResponseBody;
        this.get_cmd_message_range_body = getCmdMessageRangeResponseBody;
        this.get_group_manager_info = getGroupManagerInfoResponseBody;
        this.update_group_info = updateGroupResponseBody;
        this.get_conversations_checkinfo_v2 = getConversationsCheckInfoV2RespBody;
        this.get_recent_stranger_message = getRecentStrangerMessageRespBody;
        this.get_user_message = getUserMessageResponseBody;
        this.batch_get_user_convlist_readindex = batchGetUserConvListReadIndexResponseBody;
        this.conversation_specified_message_list_body = getConversationSpecifiedMessageListResponseBody;
        this.get_conversation_core_info_ext_body = getConversationCoreInfoExtResponseBody;
        this.get_conversation_setting_info_ext_body = getConversationSettingInfoExtResponseBody;
        this.report_conversation_core_info_ext_body = reportConversationCoreInfoExtResponseBody;
        this.report_conversation_setting_info_ext_body = reportConversationSettingInfoExtResponseBody;
        this.get_conversation_member_list_body = getConversationMemberListResponseBody;
        this.batch_get_conversation_member_list_body = batchGetConversationMemberListResponseBody;
        this.get_recent_cmd_conv = getRecentCmdConvResponseBody;
        this.get_total_unread_count_body = getTotalUnreadCountResponseBody;
        this.conversation_ping = conversationPingResponseBody;
        this.conversation_get_block_member_list = conversationGetBlockMemberListResponseBody;
        this.conversation_online_participants = conversationOnlineParticipantsResponseBody;
        this.get_block_conversation_white_member_list_response_body = getBlockConversationWhiteMemberListResponseBody;
        this.batch_update_block_conversation_white_member_list_response_body = batchUpdateBlockConversationWhiteMemberListResponseBody;
        this.get_open_convs_body = getOpenConvsResponseBody;
        this.get_messages_by_user_with_open_convs_body = getMessagesByUserWithOpenConvsResponseBody;
        this.get_user_message_with_open_convs_body = getUserMessageWithOpenConvsResponseBody;
        this.get_user_conversations_by_tag_body = getUserConversationsByTagResponseBody;
        this.set_user_all_conversations_settings_body = setUserAllConversationsSettingsResponseBody;
        this.conversation_online_count_response_body = batchGetConversationOnlineCountResponseBody;
        this.member_info_response_body = getMassConversationMemberInfoResponseBody;
        this.batch_account_response_body = batchGetAccountInfoByUserIdResponseBody;
        this.cancel_account_response_body = cancelAccountResponseBody;
        this.check_token_response_body = checkTokenResponseBody;
        this.mark_friend_apply_read_response_body = markFriendApplyReadResponseBody;
        this.friend_init_response_body = friendInitResponseBody;
        this.list_command_message_response_body = listCommandMessageResponseBody;
        this.update_friend_apply_response_body = updateFriendApplyResponseBody;
        this.update_friend_response_body = updateFriendResponseBody;
        this.mass_message_without_command_response_body = massConversationMessageWithoutCommandResponseBody;
        this.add_user_to_black_response_body = addUserToBlackResponseBody;
        this.remove_user_from_black_response_body = removeUserFromBlackResponseBody;
        this.user_is_in_my_black_response_body = userIsInMyBlackResponseBody;
        this.update_black_user_state_response_body = updateBlackUserStateResponseBody;
        this.get_black_list_response_body = getBlackListResponseBody;
        this.set_user_profile_response_body = setUserProfileResponseBody;
        this.mark_conversation_response_body = markConversationResponseBody;
        this.get_conversation_mark_type_response_body = getConversationMarkTypeResponseBody;
        this.mark_message_read_response_body = markMessageReadResponseBody;
        this.get_message_read_response_body = getMessageReadResponseBody;
        this.mark_conversation_message_read = markConversationMessageReadResponseBody;
        this.clear_conversation_message_response_body = clearConversationMessageResponseBody;
        this.get_all_robots_response_body = getAllRobotsResponseBody;
        this.mark_new_chat_response_body = markNewChatResponseBody;
        this.get_csb_user_message_body = getCSBUserMessageResponseBody;
        this.get_csb_user_message_by_init = getCSBMessageByInitResponseBody;
        this.get_csb_conv_info_body = getCSBConversationInfoResponseBody;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        SendMessageResponseBody sendMessageResponseBody = this.send_message_body;
        int iHashCode2 = (iHashCode + (sendMessageResponseBody != null ? sendMessageResponseBody.hashCode() : 0)) * 37;
        MessagesPerUserResponseBody messagesPerUserResponseBody = this.messages_per_user_body;
        int iHashCode3 = (iHashCode2 + (messagesPerUserResponseBody != null ? messagesPerUserResponseBody.hashCode() : 0)) * 37;
        MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody = this.messages_per_user_init_v2_body;
        int iHashCode4 = (iHashCode3 + (messagesPerUserInitV2ResponseBody != null ? messagesPerUserInitV2ResponseBody.hashCode() : 0)) * 37;
        CheckMessagesPerUserResponseBody checkMessagesPerUserResponseBody = this.check_messages_per_user_body;
        int iHashCode5 = (iHashCode4 + (checkMessagesPerUserResponseBody != null ? checkMessagesPerUserResponseBody.hashCode() : 0)) * 37;
        GetMessageByIdResponseBody getMessageByIdResponseBody = this.get_message_by_id_body;
        int iHashCode6 = (iHashCode5 + (getMessageByIdResponseBody != null ? getMessageByIdResponseBody.hashCode() : 0)) * 37;
        GetMessagesByIdListResponseBody getMessagesByIdListResponseBody = this.get_messages_by_id_list_body;
        int iHashCode7 = (iHashCode6 + (getMessagesByIdListResponseBody != null ? getMessagesByIdListResponseBody.hashCode() : 0)) * 37;
        MessagesInConversationResponseBody messagesInConversationResponseBody = this.messages_in_conversation_body;
        int iHashCode8 = (iHashCode7 + (messagesInConversationResponseBody != null ? messagesInConversationResponseBody.hashCode() : 0)) * 37;
        GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody = this.get_messages_checkinfo_in_conversation_body;
        int iHashCode9 = (iHashCode8 + (getMessagesCheckInfoInConversationResponseBody != null ? getMessagesCheckInfoInConversationResponseBody.hashCode() : 0)) * 37;
        GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody = this.get_conversation_messages_by_time_body;
        int iHashCode10 = (iHashCode9 + (getConversationMessagesByTimeResponseBody != null ? getConversationMessagesByTimeResponseBody.hashCode() : 0)) * 37;
        SendUserActionResponseBody sendUserActionResponseBody = this.send_user_action_body;
        int iHashCode11 = (iHashCode10 + (sendUserActionResponseBody != null ? sendUserActionResponseBody.hashCode() : 0)) * 37;
        NewMessageNotify newMessageNotify = this.has_new_message_notify;
        int iHashCode12 = (iHashCode11 + (newMessageNotify != null ? newMessageNotify.hashCode() : 0)) * 37;
        MarkConversationReadNotify markConversationReadNotify = this.mark_conversation_read_notify;
        int iHashCode13 = (iHashCode12 + (markConversationReadNotify != null ? markConversationReadNotify.hashCode() : 0)) * 37;
        StrangerNewMessageNotify strangerNewMessageNotify = this.stranger_has_new_message_notify;
        int iHashCode14 = (iHashCode13 + (strangerNewMessageNotify != null ? strangerNewMessageNotify.hashCode() : 0)) * 37;
        NewP2PMessageNotify newP2PMessageNotify = this.has_new_p2p_message_notify;
        int iHashCode15 = (iHashCode14 + (newP2PMessageNotify != null ? newP2PMessageNotify.hashCode() : 0)) * 37;
        NewFriendMessageNotify newFriendMessageNotify = this.new_friend_message_notify;
        int iHashCode16 = (iHashCode15 + (newFriendMessageNotify != null ? newFriendMessageNotify.hashCode() : 0)) * 37;
        NewCSBMessageNotify newCSBMessageNotify = this.has_new_csb_message_notify;
        int iHashCode17 = (iHashCode16 + (newCSBMessageNotify != null ? newCSBMessageNotify.hashCode() : 0)) * 37;
        NewMassChatMessageNotify newMassChatMessageNotify = this.has_new_mass_chat_message_notify;
        int iHashCode18 = (iHashCode17 + (newMassChatMessageNotify != null ? newMassChatMessageNotify.hashCode() : 0)) * 37;
        GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody = this.get_conversations_checkinfo_body;
        int iHashCode19 = (iHashCode18 + (getConversationsCheckInfoResponseBody != null ? getConversationsCheckInfoResponseBody.hashCode() : 0)) * 37;
        CreateSubConversationResponseBody createSubConversationResponseBody = this.create_sub_conversation_body;
        int iHashCode20 = (iHashCode19 + (createSubConversationResponseBody != null ? createSubConversationResponseBody.hashCode() : 0)) * 37;
        GetSubConversationResponseBody getSubConversationResponseBody = this.get_sub_conversation_body;
        int iHashCode21 = (iHashCode20 + (getSubConversationResponseBody != null ? getSubConversationResponseBody.hashCode() : 0)) * 37;
        GetSubConversationListResponseBody getSubConversationListResponseBody = this.get_sub_conversation_list_body;
        int iHashCode22 = (iHashCode21 + (getSubConversationListResponseBody != null ? getSubConversationListResponseBody.hashCode() : 0)) * 37;
        BatchDeleteConversationResponseBody batchDeleteConversationResponseBody = this.batch_delete_conversation_body;
        int iHashCode23 = (iHashCode22 + (batchDeleteConversationResponseBody != null ? batchDeleteConversationResponseBody.hashCode() : 0)) * 37;
        ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody = this.clear_conversation_message_v2_body;
        int iHashCode24 = (iHashCode23 + (clearConversationMessageV2ResponseBody != null ? clearConversationMessageV2ResponseBody.hashCode() : 0)) * 37;
        LoadDeletedConversationResponseBody loadDeletedConversationResponseBody = this.load_deleted_conversation_body;
        int iHashCode25 = (iHashCode24 + (loadDeletedConversationResponseBody != null ? loadDeletedConversationResponseBody.hashCode() : 0)) * 37;
        ClearDeletedConversationResponseBody clearDeletedConversationResponseBody = this.clear_deleted_conversation_body;
        int iHashCode26 = (iHashCode25 + (clearDeletedConversationResponseBody != null ? clearDeletedConversationResponseBody.hashCode() : 0)) * 37;
        RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody = this.restore_deleted_conversation_body;
        int iHashCode27 = (iHashCode26 + (restoreDeletedConversationResponseBody != null ? restoreDeletedConversationResponseBody.hashCode() : 0)) * 37;
        GetConversationInfoV2ResponseBody getConversationInfoV2ResponseBody = this.get_conversation_info_v2_body;
        int iHashCode28 = (iHashCode27 + (getConversationInfoV2ResponseBody != null ? getConversationInfoV2ResponseBody.hashCode() : 0)) * 37;
        CreateConversationV2ResponseBody createConversationV2ResponseBody = this.create_conversation_v2_body;
        int iHashCode29 = (iHashCode28 + (createConversationV2ResponseBody != null ? createConversationV2ResponseBody.hashCode() : 0)) * 37;
        GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody = this.get_conversation_info_list_v2_body;
        int iHashCode30 = (iHashCode29 + (getConversationInfoListV2ResponseBody != null ? getConversationInfoListV2ResponseBody.hashCode() : 0)) * 37;
        GetConversationInfoListByFavoriteV2ResponseBody getConversationInfoListByFavoriteV2ResponseBody = this.get_conversation_info_list_by_favorite_v2_body;
        int iHashCode31 = (iHashCode30 + (getConversationInfoListByFavoriteV2ResponseBody != null ? getConversationInfoListByFavoriteV2ResponseBody.hashCode() : 0)) * 37;
        GetConversationInfoListByTopV2ResponseBody getConversationInfoListByTopV2ResponseBody = this.get_conversation_info_list_by_top_v2_body;
        int iHashCode32 = (iHashCode31 + (getConversationInfoListByTopV2ResponseBody != null ? getConversationInfoListByTopV2ResponseBody.hashCode() : 0)) * 37;
        ConversationParticipantsListResponseBody conversationParticipantsListResponseBody = this.conversation_participants_body;
        int iHashCode33 = (iHashCode32 + (conversationParticipantsListResponseBody != null ? conversationParticipantsListResponseBody.hashCode() : 0)) * 37;
        ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody = this.conversation_add_participants_body;
        int iHashCode34 = (iHashCode33 + (conversationAddParticipantsResponseBody != null ? conversationAddParticipantsResponseBody.hashCode() : 0)) * 37;
        ConversationRemoveParticipantsResponseBody conversationRemoveParticipantsResponseBody = this.conversation_remove_participants_body;
        int iHashCode35 = (iHashCode34 + (conversationRemoveParticipantsResponseBody != null ? conversationRemoveParticipantsResponseBody.hashCode() : 0)) * 37;
        UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody = this.update_conversation_participant_body;
        int iHashCode36 = (iHashCode35 + (updateConversationParticipantResponseBody != null ? updateConversationParticipantResponseBody.hashCode() : 0)) * 37;
        BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody = this.batch_update_conversation_participant_body;
        int iHashCode37 = (iHashCode36 + (batchUpdateConversationParticipantResponseBody != null ? batchUpdateConversationParticipantResponseBody.hashCode() : 0)) * 37;
        ConversationAddBotsResponseBody conversationAddBotsResponseBody = this.conversation_add_bots_body;
        int iHashCode38 = (iHashCode37 + (conversationAddBotsResponseBody != null ? conversationAddBotsResponseBody.hashCode() : 0)) * 37;
        ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody = this.conversation_remove_bots_body;
        int iHashCode39 = (iHashCode38 + (conversationRemoveBotsResponseBody != null ? conversationRemoveBotsResponseBody.hashCode() : 0)) * 37;
        ConversationUpdateBotResponseBody conversationUpdateBotResponseBody = this.conversation_update_bot_body;
        int iHashCode40 = (iHashCode39 + (conversationUpdateBotResponseBody != null ? conversationUpdateBotResponseBody.hashCode() : 0)) * 37;
        RecallMessageResponseBody recallMessageResponseBody = this.recall_message_body;
        int iHashCode41 = (iHashCode40 + (recallMessageResponseBody != null ? recallMessageResponseBody.hashCode() : 0)) * 37;
        ModifyMessagePropertyResponseBody modifyMessagePropertyResponseBody = this.modify_message_property_body;
        int iHashCode42 = (iHashCode41 + (modifyMessagePropertyResponseBody != null ? modifyMessagePropertyResponseBody.hashCode() : 0)) * 37;
        SetConversationCoreInfoResponseBody setConversationCoreInfoResponseBody = this.set_conversation_core_info_body;
        int iHashCode43 = (iHashCode42 + (setConversationCoreInfoResponseBody != null ? setConversationCoreInfoResponseBody.hashCode() : 0)) * 37;
        UpsertConversationCoreExtInfoResponseBody upsertConversationCoreExtInfoResponseBody = this.upsert_conversation_core_ext_info_body;
        int iHashCode44 = (iHashCode43 + (upsertConversationCoreExtInfoResponseBody != null ? upsertConversationCoreExtInfoResponseBody.hashCode() : 0)) * 37;
        SetConversationSettingInfoResponseBody setConversationSettingInfoResponseBody = this.set_conversation_setting_info_body;
        int iHashCode45 = (iHashCode44 + (setConversationSettingInfoResponseBody != null ? setConversationSettingInfoResponseBody.hashCode() : 0)) * 37;
        UpsertConversationSettingExtInfoResponseBody upsertConversationSettingExtInfoResponseBody = this.upsert_conversation_setting_ext_info_body;
        int iHashCode46 = (iHashCode45 + (upsertConversationSettingExtInfoResponseBody != null ? upsertConversationSettingExtInfoResponseBody.hashCode() : 0)) * 37;
        BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody = this.batch_upsert_conversation_setting_ext_info_body;
        int iHashCode47 = (iHashCode46 + (batchUpsertConversationSettingExtInfoResponseBody != null ? batchUpsertConversationSettingExtInfoResponseBody.hashCode() : 0)) * 37;
        GetStrangerConversationListResponseBody getStrangerConversationListResponseBody = this.get_stranger_conversation_body;
        int iHashCode48 = (iHashCode47 + (getStrangerConversationListResponseBody != null ? getStrangerConversationListResponseBody.hashCode() : 0)) * 37;
        GetStrangerMessagesResponseBody getStrangerMessagesResponseBody = this.get_stranger_messages_body;
        int iHashCode49 = (iHashCode48 + (getStrangerMessagesResponseBody != null ? getStrangerMessagesResponseBody.hashCode() : 0)) * 37;
        BatchDeleteStrangerConversationResponseBody batchDeleteStrangerConversationResponseBody = this.batch_delete_stranger_conversation_body;
        int iHashCode50 = (iHashCode49 + (batchDeleteStrangerConversationResponseBody != null ? batchDeleteStrangerConversationResponseBody.hashCode() : 0)) * 37;
        GetConversationParticipantsReadIndexV3ResponseBody getConversationParticipantsReadIndexV3ResponseBody = this.participants_read_index_body;
        int iHashCode51 = (iHashCode50 + (getConversationParticipantsReadIndexV3ResponseBody != null ? getConversationParticipantsReadIndexV3ResponseBody.hashCode() : 0)) * 37;
        GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody = this.participants_min_index_body;
        int iHashCode52 = (iHashCode51 + (getConversationParticipantsMinIndexV3ResponseBody != null ? getConversationParticipantsMinIndexV3ResponseBody.hashCode() : 0)) * 37;
        GetUploadTokenResponseBody getUploadTokenResponseBody = this.get_upload_token_body;
        int iHashCode53 = (iHashCode52 + (getUploadTokenResponseBody != null ? getUploadTokenResponseBody.hashCode() : 0)) * 37;
        GetMediaUrlsResponseBody getMediaUrlsResponseBody = this.get_media_urls_body;
        int iHashCode54 = (iHashCode53 + (getMediaUrlsResponseBody != null ? getMediaUrlsResponseBody.hashCode() : 0)) * 37;
        GetTicketResponseBody getTicketResponseBody = this.get_ticket_body;
        int iHashCode55 = (iHashCode54 + (getTicketResponseBody != null ? getTicketResponseBody.hashCode() : 0)) * 37;
        GetUserConversationListResponseBody getUserConversationListResponseBody = this.get_conversation_list_body;
        int iHashCode56 = (iHashCode55 + (getUserConversationListResponseBody != null ? getUserConversationListResponseBody.hashCode() : 0)) * 37;
        BroadcastSendMessageResponseBody broadcastSendMessageResponseBody = this.broadcast_send_message_body;
        int iHashCode57 = (iHashCode56 + (broadcastSendMessageResponseBody != null ? broadcastSendMessageResponseBody.hashCode() : 0)) * 37;
        BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody = this.broadcast_recv_message_body;
        int iHashCode58 = (iHashCode57 + (broadcastRecvMessageResponseBody != null ? broadcastRecvMessageResponseBody.hashCode() : 0)) * 37;
        BroadcastUserCounterResponseBody broadcastUserCounterResponseBody = this.broadcast_user_counter_body;
        int iHashCode59 = (iHashCode58 + (broadcastUserCounterResponseBody != null ? broadcastUserCounterResponseBody.hashCode() : 0)) * 37;
        CreateVoipResponseBody createVoipResponseBody = this.create_voip_body;
        int iHashCode60 = (iHashCode59 + (createVoipResponseBody != null ? createVoipResponseBody.hashCode() : 0)) * 37;
        CallVoipResponseBody callVoipResponseBody = this.call_voip_body;
        int iHashCode61 = (iHashCode60 + (callVoipResponseBody != null ? callVoipResponseBody.hashCode() : 0)) * 37;
        UpdateVoipResponseBody updateVoipResponseBody = this.update_voip_body;
        int iHashCode62 = (iHashCode61 + (updateVoipResponseBody != null ? updateVoipResponseBody.hashCode() : 0)) * 37;
        ProfileGetInfoResponseBody profileGetInfoResponseBody = this.profile_get_info;
        int iHashCode63 = (iHashCode62 + (profileGetInfoResponseBody != null ? profileGetInfoResponseBody.hashCode() : 0)) * 37;
        ReportClientMetricsResponseBody reportClientMetricsResponseBody = this.report_client_metrics_body;
        int iHashCode64 = (iHashCode63 + (reportClientMetricsResponseBody != null ? reportClientMetricsResponseBody.hashCode() : 0)) * 37;
        GetConfigsResponseBody getConfigsResponseBody = this.get_configs_body;
        int iHashCode65 = (iHashCode64 + (getConfigsResponseBody != null ? getConfigsResponseBody.hashCode() : 0)) * 37;
        BlockMembersResponseBody blockMembersResponseBody = this.block_members_body;
        int iHashCode66 = (iHashCode65 + (blockMembersResponseBody != null ? blockMembersResponseBody.hashCode() : 0)) * 37;
        BlockConversationResponseBody blockConversationResponseBody = this.block_conversation_body;
        int iHashCode67 = (iHashCode66 + (blockConversationResponseBody != null ? blockConversationResponseBody.hashCode() : 0)) * 37;
        ModifyMessageExtResponseBody modifyMessageExtResponseBody = this.modify_message_ext_body;
        int iHashCode68 = (iHashCode67 + (modifyMessageExtResponseBody != null ? modifyMessageExtResponseBody.hashCode() : 0)) * 37;
        GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody = this.get_conversation_audit_switch_body;
        int iHashCode69 = (iHashCode68 + (getConversationAuditSwitchResponseBody != null ? getConversationAuditSwitchResponseBody.hashCode() : 0)) * 37;
        UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody = this.update_conversation_audit_switch_body;
        int iHashCode70 = (iHashCode69 + (updateConversationAuditSwitchResponseBody != null ? updateConversationAuditSwitchResponseBody.hashCode() : 0)) * 37;
        SendConversationApplyResponseBody sendConversationApplyResponseBody = this.send_conversation_apply_body;
        int iHashCode71 = (iHashCode70 + (sendConversationApplyResponseBody != null ? sendConversationApplyResponseBody.hashCode() : 0)) * 37;
        AckConversationApplyResponseBody ackConversationApplyResponseBody = this.ack_conversation_apply_body;
        int iHashCode72 = (iHashCode71 + (ackConversationApplyResponseBody != null ? ackConversationApplyResponseBody.hashCode() : 0)) * 37;
        GetConversationAuditListResponseBody getConversationAuditListResponseBody = this.get_conversation_audit_list_body;
        int iHashCode73 = (iHashCode72 + (getConversationAuditListResponseBody != null ? getConversationAuditListResponseBody.hashCode() : 0)) * 37;
        GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody = this.get_conversation_audit_unread_body;
        int iHashCode74 = (iHashCode73 + (getConversationAuditUnreadResponseBody != null ? getConversationAuditUnreadResponseBody.hashCode() : 0)) * 37;
        ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody = this.clear_conversation_audit_unread_body;
        int iHashCode75 = (iHashCode74 + (clearConversationAuditUnreadResponseBody != null ? clearConversationAuditUnreadResponseBody.hashCode() : 0)) * 37;
        GetBlockListResponseBody getBlockListResponseBody = this.get_blocklist_body;
        int iHashCode76 = (iHashCode75 + (getBlockListResponseBody != null ? getBlockListResponseBody.hashCode() : 0)) * 37;
        SetBlocklistResponseBody setBlocklistResponseBody = this.set_blocklist_body;
        int iHashCode77 = (iHashCode76 + (setBlocklistResponseBody != null ? setBlocklistResponseBody.hashCode() : 0)) * 37;
        CheckInBlockListResponseBody checkInBlockListResponseBody = this.check_in_blocklist_body;
        int iHashCode78 = (iHashCode77 + (checkInBlockListResponseBody != null ? checkInBlockListResponseBody.hashCode() : 0)) * 37;
        GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody = this.get_message_info_by_index_v2_body;
        int iHashCode79 = (iHashCode78 + (getMessageInfoByIndexV2ResponseBody != null ? getMessageInfoByIndexV2ResponseBody.hashCode() : 0)) * 37;
        MarkMessageResponseBody markMessageResponseBody = this.mark_message_body;
        int iHashCode80 = (iHashCode79 + (markMessageResponseBody != null ? markMessageResponseBody.hashCode() : 0)) * 37;
        PullMarkMessageResponseBody pullMarkMessageResponseBody = this.pull_mark_message_body;
        int iHashCode81 = (iHashCode80 + (pullMarkMessageResponseBody != null ? pullMarkMessageResponseBody.hashCode() : 0)) * 37;
        BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody = this.batch_get_conversation_participants_readindex;
        int iHashCode82 = (iHashCode81 + (batchGetConversationParticipantsReadIndexResponseBody != null ? batchGetConversationParticipantsReadIndexResponseBody.hashCode() : 0)) * 37;
        GetRecentMessageRespBody getRecentMessageRespBody = this.get_recent_message_body;
        int iHashCode83 = (iHashCode82 + (getRecentMessageRespBody != null ? getRecentMessageRespBody.hashCode() : 0)) * 37;
        GetCmdMessageRespBody getCmdMessageRespBody = this.get_cmd_message_body;
        int iHashCode84 = (iHashCode83 + (getCmdMessageRespBody != null ? getCmdMessageRespBody.hashCode() : 0)) * 37;
        GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody = this.get_message_info_by_index_v2_range_body;
        int iHashCode85 = (iHashCode84 + (getMessageInfoByIndexV2RangeResponseBody != null ? getMessageInfoByIndexV2RangeResponseBody.hashCode() : 0)) * 37;
        BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody = this.batch_get_conversation_audit_unread_body;
        int iHashCode86 = (iHashCode85 + (batchGetConversationAuditUnreadResponseBody != null ? batchGetConversationAuditUnreadResponseBody.hashCode() : 0)) * 37;
        MessageByInitResponseBody messageByInitResponseBody = this.message_by_init;
        int iHashCode87 = (iHashCode86 + (messageByInitResponseBody != null ? messageByInitResponseBody.hashCode() : 0)) * 37;
        PreviewerMessagesInConversationResponseBody previewerMessagesInConversationResponseBody = this.previewer_messages_in_conversation_body;
        int iHashCode88 = (iHashCode87 + (previewerMessagesInConversationResponseBody != null ? previewerMessagesInConversationResponseBody.hashCode() : 0)) * 37;
        PreviewerGetConversationInfoListResponseBody previewerGetConversationInfoListResponseBody = this.previewer_get_conversation_info_list_body;
        int iHashCode89 = (iHashCode88 + (previewerGetConversationInfoListResponseBody != null ? previewerGetConversationInfoListResponseBody.hashCode() : 0)) * 37;
        SendFriendApplyResponseBody sendFriendApplyResponseBody = this.send_friend_apply_body;
        int iHashCode90 = (iHashCode89 + (sendFriendApplyResponseBody != null ? sendFriendApplyResponseBody.hashCode() : 0)) * 37;
        GetFriendApplyListResponseBody getFriendApplyListResponseBody = this.get_friend_apply_list_body;
        int iHashCode91 = (iHashCode90 + (getFriendApplyListResponseBody != null ? getFriendApplyListResponseBody.hashCode() : 0)) * 37;
        GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody = this.get_friend_receive_apply_list_body;
        int iHashCode92 = (iHashCode91 + (getFriendReceiveApplyListResponseBody != null ? getFriendReceiveApplyListResponseBody.hashCode() : 0)) * 37;
        ReplyFriendApplyResponseBody replyFriendApplyResponseBody = this.reply_friend_apply_body;
        int iHashCode93 = (iHashCode92 + (replyFriendApplyResponseBody != null ? replyFriendApplyResponseBody.hashCode() : 0)) * 37;
        GetFriendListResponseBody getFriendListResponseBody = this.get_friend_list_body;
        int iHashCode94 = (iHashCode93 + (getFriendListResponseBody != null ? getFriendListResponseBody.hashCode() : 0)) * 37;
        DeleteFriendResponseBody deleteFriendResponseBody = this.delete_friend_body;
        int iHashCode95 = (iHashCode94 + (deleteFriendResponseBody != null ? deleteFriendResponseBody.hashCode() : 0)) * 37;
        ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody = this.profile_batch_get_info_body;
        int iHashCode96 = (iHashCode95 + (profileBatchGetInfoResponseBody != null ? profileBatchGetInfoResponseBody.hashCode() : 0)) * 37;
        ProfileSearchInfoResponseBody profileSearchInfoResponseBody = this.profile_search_info_body;
        int iHashCode97 = (iHashCode96 + (profileSearchInfoResponseBody != null ? profileSearchInfoResponseBody.hashCode() : 0)) * 37;
        MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody = this.mark_msg_unread_count_report;
        int iHashCode98 = (iHashCode97 + (markMsgUnreadCountReportResponseBody != null ? markMsgUnreadCountReportResponseBody.hashCode() : 0)) * 37;
        MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody = this.mark_msg_get_unread_count;
        int iHashCode99 = (iHashCode98 + (markMsgGetUnreadCountResponseBody != null ? markMsgGetUnreadCountResponseBody.hashCode() : 0)) * 37;
        BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody = this.batch_unmark_message;
        int iHashCode100 = (iHashCode99 + (batchUnmarkMessageResponseBody != null ? batchUnmarkMessageResponseBody.hashCode() : 0)) * 37;
        ClientBatchACKResponseBody clientBatchACKResponseBody = this.client_batch_ack_body;
        int iHashCode101 = (iHashCode100 + (clientBatchACKResponseBody != null ? clientBatchACKResponseBody.hashCode() : 0)) * 37;
        JoinVoipResponseBody joinVoipResponseBody = this.join_voip_body;
        int iHashCode102 = (iHashCode101 + (joinVoipResponseBody != null ? joinVoipResponseBody.hashCode() : 0)) * 37;
        AudioRecognitionResponseBody audioRecognitionResponseBody = this.audio_recognition_body;
        int iHashCode103 = (iHashCode102 + (audioRecognitionResponseBody != null ? audioRecognitionResponseBody.hashCode() : 0)) * 37;
        GlobalMessageSearchResponseBody globalMessageSearchResponseBody = this.global_message_search_body;
        int iHashCode104 = (iHashCode103 + (globalMessageSearchResponseBody != null ? globalMessageSearchResponseBody.hashCode() : 0)) * 37;
        ConversationCoreSearchResponseBody conversationCoreSearchResponseBody = this.conversation_core_search_body;
        int iHashCode105 = (iHashCode104 + (conversationCoreSearchResponseBody != null ? conversationCoreSearchResponseBody.hashCode() : 0)) * 37;
        ConversationMessageSearchResponseBody conversationMessageSearchResponseBody = this.conversation_message_search_body;
        int iHashCode106 = (iHashCode105 + (conversationMessageSearchResponseBody != null ? conversationMessageSearchResponseBody.hashCode() : 0)) * 37;
        ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody = this.conversation_message_pre_view_body;
        int iHashCode107 = (iHashCode106 + (conversationMessagePreViewResponseBody != null ? conversationMessagePreViewResponseBody.hashCode() : 0)) * 37;
        IsConvsMemberResponseBody isConvsMemberResponseBody = this.is_convs_member_body;
        int iHashCode108 = (iHashCode107 + (isConvsMemberResponseBody != null ? isConvsMemberResponseBody.hashCode() : 0)) * 37;
        MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody = this.multi_ack_conversation_apply_body;
        int iHashCode109 = (iHashCode108 + (multiAckConversationApplyResponseBody != null ? multiAckConversationApplyResponseBody.hashCode() : 0)) * 37;
        GetTagMetaInfoResponseBody getTagMetaInfoResponseBody = this.get_tag_meta_info_body;
        int iHashCode110 = (iHashCode109 + (getTagMetaInfoResponseBody != null ? getTagMetaInfoResponseBody.hashCode() : 0)) * 37;
        SetConversationTagResponseBody setConversationTagResponseBody = this.set_conversation_tag_body;
        int iHashCode111 = (iHashCode110 + (setConversationTagResponseBody != null ? setConversationTagResponseBody.hashCode() : 0)) * 37;
        ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody = this.manage_tag_meta_info_body;
        int iHashCode112 = (iHashCode111 + (manageTagMetaInfoResponseBody != null ? manageTagMetaInfoResponseBody.hashCode() : 0)) * 37;
        GetConversationsByTagResponseBody getConversationsByTagResponseBody = this.get_conversations_by_tag_body;
        int iHashCode113 = (iHashCode112 + (getConversationsByTagResponseBody != null ? getConversationsByTagResponseBody.hashCode() : 0)) * 37;
        MessageByInitResponseBody messageByInitResponseBody2 = this.thread_message_by_init;
        int iHashCode114 = (iHashCode113 + (messageByInitResponseBody2 != null ? messageByInitResponseBody2.hashCode() : 0)) * 37;
        UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody = this.update_thread_subscribe_status;
        int iHashCode115 = (iHashCode114 + (updateThreadSubscribeStatusResponseBody != null ? updateThreadSubscribeStatusResponseBody.hashCode() : 0)) * 37;
        GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody = this.get_cmd_message_range_body;
        int iHashCode116 = (iHashCode115 + (getCmdMessageRangeResponseBody != null ? getCmdMessageRangeResponseBody.hashCode() : 0)) * 37;
        GetGroupManagerInfoResponseBody getGroupManagerInfoResponseBody = this.get_group_manager_info;
        int iHashCode117 = (iHashCode116 + (getGroupManagerInfoResponseBody != null ? getGroupManagerInfoResponseBody.hashCode() : 0)) * 37;
        UpdateGroupResponseBody updateGroupResponseBody = this.update_group_info;
        int iHashCode118 = (iHashCode117 + (updateGroupResponseBody != null ? updateGroupResponseBody.hashCode() : 0)) * 37;
        GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody = this.get_conversations_checkinfo_v2;
        int iHashCode119 = (iHashCode118 + (getConversationsCheckInfoV2RespBody != null ? getConversationsCheckInfoV2RespBody.hashCode() : 0)) * 37;
        GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody = this.get_recent_stranger_message;
        int iHashCode120 = (iHashCode119 + (getRecentStrangerMessageRespBody != null ? getRecentStrangerMessageRespBody.hashCode() : 0)) * 37;
        GetUserMessageResponseBody getUserMessageResponseBody = this.get_user_message;
        int iHashCode121 = (iHashCode120 + (getUserMessageResponseBody != null ? getUserMessageResponseBody.hashCode() : 0)) * 37;
        BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody = this.batch_get_user_convlist_readindex;
        int iHashCode122 = (iHashCode121 + (batchGetUserConvListReadIndexResponseBody != null ? batchGetUserConvListReadIndexResponseBody.hashCode() : 0)) * 37;
        GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody = this.conversation_specified_message_list_body;
        int iHashCode123 = (iHashCode122 + (getConversationSpecifiedMessageListResponseBody != null ? getConversationSpecifiedMessageListResponseBody.hashCode() : 0)) * 37;
        GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody = this.get_conversation_core_info_ext_body;
        int iHashCode124 = (iHashCode123 + (getConversationCoreInfoExtResponseBody != null ? getConversationCoreInfoExtResponseBody.hashCode() : 0)) * 37;
        GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody = this.get_conversation_setting_info_ext_body;
        int iHashCode125 = (iHashCode124 + (getConversationSettingInfoExtResponseBody != null ? getConversationSettingInfoExtResponseBody.hashCode() : 0)) * 37;
        ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody = this.report_conversation_core_info_ext_body;
        int iHashCode126 = (iHashCode125 + (reportConversationCoreInfoExtResponseBody != null ? reportConversationCoreInfoExtResponseBody.hashCode() : 0)) * 37;
        ReportConversationSettingInfoExtResponseBody reportConversationSettingInfoExtResponseBody = this.report_conversation_setting_info_ext_body;
        int iHashCode127 = (iHashCode126 + (reportConversationSettingInfoExtResponseBody != null ? reportConversationSettingInfoExtResponseBody.hashCode() : 0)) * 37;
        GetConversationMemberListResponseBody getConversationMemberListResponseBody = this.get_conversation_member_list_body;
        int iHashCode128 = (iHashCode127 + (getConversationMemberListResponseBody != null ? getConversationMemberListResponseBody.hashCode() : 0)) * 37;
        BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody = this.batch_get_conversation_member_list_body;
        int iHashCode129 = (iHashCode128 + (batchGetConversationMemberListResponseBody != null ? batchGetConversationMemberListResponseBody.hashCode() : 0)) * 37;
        GetRecentCmdConvResponseBody getRecentCmdConvResponseBody = this.get_recent_cmd_conv;
        int iHashCode130 = (iHashCode129 + (getRecentCmdConvResponseBody != null ? getRecentCmdConvResponseBody.hashCode() : 0)) * 37;
        GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody = this.get_total_unread_count_body;
        int iHashCode131 = (iHashCode130 + (getTotalUnreadCountResponseBody != null ? getTotalUnreadCountResponseBody.hashCode() : 0)) * 37;
        ConversationPingResponseBody conversationPingResponseBody = this.conversation_ping;
        int iHashCode132 = (iHashCode131 + (conversationPingResponseBody != null ? conversationPingResponseBody.hashCode() : 0)) * 37;
        ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody = this.conversation_get_block_member_list;
        int iHashCode133 = (iHashCode132 + (conversationGetBlockMemberListResponseBody != null ? conversationGetBlockMemberListResponseBody.hashCode() : 0)) * 37;
        ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody = this.conversation_online_participants;
        int iHashCode134 = (iHashCode133 + (conversationOnlineParticipantsResponseBody != null ? conversationOnlineParticipantsResponseBody.hashCode() : 0)) * 37;
        GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody = this.get_block_conversation_white_member_list_response_body;
        int iHashCode135 = (iHashCode134 + (getBlockConversationWhiteMemberListResponseBody != null ? getBlockConversationWhiteMemberListResponseBody.hashCode() : 0)) * 37;
        BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody = this.batch_update_block_conversation_white_member_list_response_body;
        int iHashCode136 = (iHashCode135 + (batchUpdateBlockConversationWhiteMemberListResponseBody != null ? batchUpdateBlockConversationWhiteMemberListResponseBody.hashCode() : 0)) * 37;
        GetOpenConvsResponseBody getOpenConvsResponseBody = this.get_open_convs_body;
        int iHashCode137 = (iHashCode136 + (getOpenConvsResponseBody != null ? getOpenConvsResponseBody.hashCode() : 0)) * 37;
        GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody = this.get_messages_by_user_with_open_convs_body;
        int iHashCode138 = (iHashCode137 + (getMessagesByUserWithOpenConvsResponseBody != null ? getMessagesByUserWithOpenConvsResponseBody.hashCode() : 0)) * 37;
        GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody = this.get_user_message_with_open_convs_body;
        int iHashCode139 = (iHashCode138 + (getUserMessageWithOpenConvsResponseBody != null ? getUserMessageWithOpenConvsResponseBody.hashCode() : 0)) * 37;
        GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody = this.get_user_conversations_by_tag_body;
        int iHashCode140 = (iHashCode139 + (getUserConversationsByTagResponseBody != null ? getUserConversationsByTagResponseBody.hashCode() : 0)) * 37;
        SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody = this.set_user_all_conversations_settings_body;
        int iHashCode141 = (iHashCode140 + (setUserAllConversationsSettingsResponseBody != null ? setUserAllConversationsSettingsResponseBody.hashCode() : 0)) * 37;
        BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody = this.conversation_online_count_response_body;
        int iHashCode142 = (iHashCode141 + (batchGetConversationOnlineCountResponseBody != null ? batchGetConversationOnlineCountResponseBody.hashCode() : 0)) * 37;
        GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody = this.member_info_response_body;
        int iHashCode143 = (iHashCode142 + (getMassConversationMemberInfoResponseBody != null ? getMassConversationMemberInfoResponseBody.hashCode() : 0)) * 37;
        BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody = this.batch_account_response_body;
        int iHashCode144 = (iHashCode143 + (batchGetAccountInfoByUserIdResponseBody != null ? batchGetAccountInfoByUserIdResponseBody.hashCode() : 0)) * 37;
        CancelAccountResponseBody cancelAccountResponseBody = this.cancel_account_response_body;
        int iHashCode145 = (iHashCode144 + (cancelAccountResponseBody != null ? cancelAccountResponseBody.hashCode() : 0)) * 37;
        CheckTokenResponseBody checkTokenResponseBody = this.check_token_response_body;
        int iHashCode146 = (iHashCode145 + (checkTokenResponseBody != null ? checkTokenResponseBody.hashCode() : 0)) * 37;
        MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody = this.mark_friend_apply_read_response_body;
        int iHashCode147 = (iHashCode146 + (markFriendApplyReadResponseBody != null ? markFriendApplyReadResponseBody.hashCode() : 0)) * 37;
        FriendInitResponseBody friendInitResponseBody = this.friend_init_response_body;
        int iHashCode148 = (iHashCode147 + (friendInitResponseBody != null ? friendInitResponseBody.hashCode() : 0)) * 37;
        ListCommandMessageResponseBody listCommandMessageResponseBody = this.list_command_message_response_body;
        int iHashCode149 = (iHashCode148 + (listCommandMessageResponseBody != null ? listCommandMessageResponseBody.hashCode() : 0)) * 37;
        UpdateFriendApplyResponseBody updateFriendApplyResponseBody = this.update_friend_apply_response_body;
        int iHashCode150 = (iHashCode149 + (updateFriendApplyResponseBody != null ? updateFriendApplyResponseBody.hashCode() : 0)) * 37;
        UpdateFriendResponseBody updateFriendResponseBody = this.update_friend_response_body;
        int iHashCode151 = (iHashCode150 + (updateFriendResponseBody != null ? updateFriendResponseBody.hashCode() : 0)) * 37;
        MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody = this.mass_message_without_command_response_body;
        int iHashCode152 = (iHashCode151 + (massConversationMessageWithoutCommandResponseBody != null ? massConversationMessageWithoutCommandResponseBody.hashCode() : 0)) * 37;
        AddUserToBlackResponseBody addUserToBlackResponseBody = this.add_user_to_black_response_body;
        int iHashCode153 = (iHashCode152 + (addUserToBlackResponseBody != null ? addUserToBlackResponseBody.hashCode() : 0)) * 37;
        RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody = this.remove_user_from_black_response_body;
        int iHashCode154 = (iHashCode153 + (removeUserFromBlackResponseBody != null ? removeUserFromBlackResponseBody.hashCode() : 0)) * 37;
        UserIsInMyBlackResponseBody userIsInMyBlackResponseBody = this.user_is_in_my_black_response_body;
        int iHashCode155 = (iHashCode154 + (userIsInMyBlackResponseBody != null ? userIsInMyBlackResponseBody.hashCode() : 0)) * 37;
        UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody = this.update_black_user_state_response_body;
        int iHashCode156 = (iHashCode155 + (updateBlackUserStateResponseBody != null ? updateBlackUserStateResponseBody.hashCode() : 0)) * 37;
        GetBlackListResponseBody getBlackListResponseBody = this.get_black_list_response_body;
        int iHashCode157 = (iHashCode156 + (getBlackListResponseBody != null ? getBlackListResponseBody.hashCode() : 0)) * 37;
        SetUserProfileResponseBody setUserProfileResponseBody = this.set_user_profile_response_body;
        int iHashCode158 = (iHashCode157 + (setUserProfileResponseBody != null ? setUserProfileResponseBody.hashCode() : 0)) * 37;
        MarkConversationResponseBody markConversationResponseBody = this.mark_conversation_response_body;
        int iHashCode159 = (iHashCode158 + (markConversationResponseBody != null ? markConversationResponseBody.hashCode() : 0)) * 37;
        GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody = this.get_conversation_mark_type_response_body;
        int iHashCode160 = (iHashCode159 + (getConversationMarkTypeResponseBody != null ? getConversationMarkTypeResponseBody.hashCode() : 0)) * 37;
        MarkMessageReadResponseBody markMessageReadResponseBody = this.mark_message_read_response_body;
        int iHashCode161 = (iHashCode160 + (markMessageReadResponseBody != null ? markMessageReadResponseBody.hashCode() : 0)) * 37;
        GetMessageReadResponseBody getMessageReadResponseBody = this.get_message_read_response_body;
        int iHashCode162 = (iHashCode161 + (getMessageReadResponseBody != null ? getMessageReadResponseBody.hashCode() : 0)) * 37;
        MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody = this.mark_conversation_message_read;
        int iHashCode163 = (iHashCode162 + (markConversationMessageReadResponseBody != null ? markConversationMessageReadResponseBody.hashCode() : 0)) * 37;
        ClearConversationMessageResponseBody clearConversationMessageResponseBody = this.clear_conversation_message_response_body;
        int iHashCode164 = (iHashCode163 + (clearConversationMessageResponseBody != null ? clearConversationMessageResponseBody.hashCode() : 0)) * 37;
        GetAllRobotsResponseBody getAllRobotsResponseBody = this.get_all_robots_response_body;
        int iHashCode165 = (iHashCode164 + (getAllRobotsResponseBody != null ? getAllRobotsResponseBody.hashCode() : 0)) * 37;
        MarkNewChatResponseBody markNewChatResponseBody = this.mark_new_chat_response_body;
        int iHashCode166 = (iHashCode165 + (markNewChatResponseBody != null ? markNewChatResponseBody.hashCode() : 0)) * 37;
        GetCSBUserMessageResponseBody getCSBUserMessageResponseBody = this.get_csb_user_message_body;
        int iHashCode167 = (iHashCode166 + (getCSBUserMessageResponseBody != null ? getCSBUserMessageResponseBody.hashCode() : 0)) * 37;
        GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody = this.get_csb_user_message_by_init;
        int iHashCode168 = (iHashCode167 + (getCSBMessageByInitResponseBody != null ? getCSBMessageByInitResponseBody.hashCode() : 0)) * 37;
        GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody = this.get_csb_conv_info_body;
        int iHashCode169 = iHashCode168 + (getCSBConversationInfoResponseBody != null ? getCSBConversationInfoResponseBody.hashCode() : 0);
        this.hashCode = iHashCode169;
        return iHashCode169;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.send_message_body != null) {
            sb.append(", send_message_body=");
            sb.append(this.send_message_body);
        }
        if (this.messages_per_user_body != null) {
            sb.append(", messages_per_user_body=");
            sb.append(this.messages_per_user_body);
        }
        if (this.messages_per_user_init_v2_body != null) {
            sb.append(", messages_per_user_init_v2_body=");
            sb.append(this.messages_per_user_init_v2_body);
        }
        if (this.check_messages_per_user_body != null) {
            sb.append(", check_messages_per_user_body=");
            sb.append(this.check_messages_per_user_body);
        }
        if (this.get_message_by_id_body != null) {
            sb.append(", get_message_by_id_body=");
            sb.append(this.get_message_by_id_body);
        }
        if (this.get_messages_by_id_list_body != null) {
            sb.append(", get_messages_by_id_list_body=");
            sb.append(this.get_messages_by_id_list_body);
        }
        if (this.messages_in_conversation_body != null) {
            sb.append(", messages_in_conversation_body=");
            sb.append(this.messages_in_conversation_body);
        }
        if (this.get_messages_checkinfo_in_conversation_body != null) {
            sb.append(", get_messages_checkinfo_in_conversation_body=");
            sb.append(this.get_messages_checkinfo_in_conversation_body);
        }
        if (this.get_conversation_messages_by_time_body != null) {
            sb.append(", get_conversation_messages_by_time_body=");
            sb.append(this.get_conversation_messages_by_time_body);
        }
        if (this.send_user_action_body != null) {
            sb.append(", send_user_action_body=");
            sb.append(this.send_user_action_body);
        }
        if (this.has_new_message_notify != null) {
            sb.append(", has_new_message_notify=");
            sb.append(this.has_new_message_notify);
        }
        if (this.mark_conversation_read_notify != null) {
            sb.append(", mark_conversation_read_notify=");
            sb.append(this.mark_conversation_read_notify);
        }
        if (this.stranger_has_new_message_notify != null) {
            sb.append(", stranger_has_new_message_notify=");
            sb.append(this.stranger_has_new_message_notify);
        }
        if (this.has_new_p2p_message_notify != null) {
            sb.append(", has_new_p2p_message_notify=");
            sb.append(this.has_new_p2p_message_notify);
        }
        if (this.new_friend_message_notify != null) {
            sb.append(", new_friend_message_notify=");
            sb.append(this.new_friend_message_notify);
        }
        if (this.has_new_csb_message_notify != null) {
            sb.append(", has_new_csb_message_notify=");
            sb.append(this.has_new_csb_message_notify);
        }
        if (this.has_new_mass_chat_message_notify != null) {
            sb.append(", has_new_mass_chat_message_notify=");
            sb.append(this.has_new_mass_chat_message_notify);
        }
        if (this.get_conversations_checkinfo_body != null) {
            sb.append(", get_conversations_checkinfo_body=");
            sb.append(this.get_conversations_checkinfo_body);
        }
        if (this.create_sub_conversation_body != null) {
            sb.append(", create_sub_conversation_body=");
            sb.append(this.create_sub_conversation_body);
        }
        if (this.get_sub_conversation_body != null) {
            sb.append(", get_sub_conversation_body=");
            sb.append(this.get_sub_conversation_body);
        }
        if (this.get_sub_conversation_list_body != null) {
            sb.append(", get_sub_conversation_list_body=");
            sb.append(this.get_sub_conversation_list_body);
        }
        if (this.batch_delete_conversation_body != null) {
            sb.append(", batch_delete_conversation_body=");
            sb.append(this.batch_delete_conversation_body);
        }
        if (this.clear_conversation_message_v2_body != null) {
            sb.append(", clear_conversation_message_v2_body=");
            sb.append(this.clear_conversation_message_v2_body);
        }
        if (this.load_deleted_conversation_body != null) {
            sb.append(", load_deleted_conversation_body=");
            sb.append(this.load_deleted_conversation_body);
        }
        if (this.clear_deleted_conversation_body != null) {
            sb.append(", clear_deleted_conversation_body=");
            sb.append(this.clear_deleted_conversation_body);
        }
        if (this.restore_deleted_conversation_body != null) {
            sb.append(", restore_deleted_conversation_body=");
            sb.append(this.restore_deleted_conversation_body);
        }
        if (this.get_conversation_info_v2_body != null) {
            sb.append(", get_conversation_info_v2_body=");
            sb.append(this.get_conversation_info_v2_body);
        }
        if (this.create_conversation_v2_body != null) {
            sb.append(", create_conversation_v2_body=");
            sb.append(this.create_conversation_v2_body);
        }
        if (this.get_conversation_info_list_v2_body != null) {
            sb.append(", get_conversation_info_list_v2_body=");
            sb.append(this.get_conversation_info_list_v2_body);
        }
        if (this.get_conversation_info_list_by_favorite_v2_body != null) {
            sb.append(", get_conversation_info_list_by_favorite_v2_body=");
            sb.append(this.get_conversation_info_list_by_favorite_v2_body);
        }
        if (this.get_conversation_info_list_by_top_v2_body != null) {
            sb.append(", get_conversation_info_list_by_top_v2_body=");
            sb.append(this.get_conversation_info_list_by_top_v2_body);
        }
        if (this.conversation_participants_body != null) {
            sb.append(", conversation_participants_body=");
            sb.append(this.conversation_participants_body);
        }
        if (this.conversation_add_participants_body != null) {
            sb.append(", conversation_add_participants_body=");
            sb.append(this.conversation_add_participants_body);
        }
        if (this.conversation_remove_participants_body != null) {
            sb.append(", conversation_remove_participants_body=");
            sb.append(this.conversation_remove_participants_body);
        }
        if (this.update_conversation_participant_body != null) {
            sb.append(", update_conversation_participant_body=");
            sb.append(this.update_conversation_participant_body);
        }
        if (this.batch_update_conversation_participant_body != null) {
            sb.append(", batch_update_conversation_participant_body=");
            sb.append(this.batch_update_conversation_participant_body);
        }
        if (this.conversation_add_bots_body != null) {
            sb.append(", conversation_add_bots_body=");
            sb.append(this.conversation_add_bots_body);
        }
        if (this.conversation_remove_bots_body != null) {
            sb.append(", conversation_remove_bots_body=");
            sb.append(this.conversation_remove_bots_body);
        }
        if (this.conversation_update_bot_body != null) {
            sb.append(", conversation_update_bot_body=");
            sb.append(this.conversation_update_bot_body);
        }
        if (this.recall_message_body != null) {
            sb.append(", recall_message_body=");
            sb.append(this.recall_message_body);
        }
        if (this.modify_message_property_body != null) {
            sb.append(", modify_message_property_body=");
            sb.append(this.modify_message_property_body);
        }
        if (this.set_conversation_core_info_body != null) {
            sb.append(", set_conversation_core_info_body=");
            sb.append(this.set_conversation_core_info_body);
        }
        if (this.upsert_conversation_core_ext_info_body != null) {
            sb.append(", upsert_conversation_core_ext_info_body=");
            sb.append(this.upsert_conversation_core_ext_info_body);
        }
        if (this.set_conversation_setting_info_body != null) {
            sb.append(", set_conversation_setting_info_body=");
            sb.append(this.set_conversation_setting_info_body);
        }
        if (this.upsert_conversation_setting_ext_info_body != null) {
            sb.append(", upsert_conversation_setting_ext_info_body=");
            sb.append(this.upsert_conversation_setting_ext_info_body);
        }
        if (this.batch_upsert_conversation_setting_ext_info_body != null) {
            sb.append(", batch_upsert_conversation_setting_ext_info_body=");
            sb.append(this.batch_upsert_conversation_setting_ext_info_body);
        }
        if (this.get_stranger_conversation_body != null) {
            sb.append(", get_stranger_conversation_body=");
            sb.append(this.get_stranger_conversation_body);
        }
        if (this.get_stranger_messages_body != null) {
            sb.append(", get_stranger_messages_body=");
            sb.append(this.get_stranger_messages_body);
        }
        if (this.batch_delete_stranger_conversation_body != null) {
            sb.append(", batch_delete_stranger_conversation_body=");
            sb.append(this.batch_delete_stranger_conversation_body);
        }
        if (this.participants_read_index_body != null) {
            sb.append(", participants_read_index_body=");
            sb.append(this.participants_read_index_body);
        }
        if (this.participants_min_index_body != null) {
            sb.append(", participants_min_index_body=");
            sb.append(this.participants_min_index_body);
        }
        if (this.get_upload_token_body != null) {
            sb.append(", get_upload_token_body=");
            sb.append(this.get_upload_token_body);
        }
        if (this.get_media_urls_body != null) {
            sb.append(", get_media_urls_body=");
            sb.append(this.get_media_urls_body);
        }
        if (this.get_ticket_body != null) {
            sb.append(", get_ticket_body=");
            sb.append(this.get_ticket_body);
        }
        if (this.get_conversation_list_body != null) {
            sb.append(", get_conversation_list_body=");
            sb.append(this.get_conversation_list_body);
        }
        if (this.broadcast_send_message_body != null) {
            sb.append(", broadcast_send_message_body=");
            sb.append(this.broadcast_send_message_body);
        }
        if (this.broadcast_recv_message_body != null) {
            sb.append(", broadcast_recv_message_body=");
            sb.append(this.broadcast_recv_message_body);
        }
        if (this.broadcast_user_counter_body != null) {
            sb.append(", broadcast_user_counter_body=");
            sb.append(this.broadcast_user_counter_body);
        }
        if (this.create_voip_body != null) {
            sb.append(", create_voip_body=");
            sb.append(this.create_voip_body);
        }
        if (this.call_voip_body != null) {
            sb.append(", call_voip_body=");
            sb.append(this.call_voip_body);
        }
        if (this.update_voip_body != null) {
            sb.append(", update_voip_body=");
            sb.append(this.update_voip_body);
        }
        if (this.profile_get_info != null) {
            sb.append(", profile_get_info=");
            sb.append(this.profile_get_info);
        }
        if (this.report_client_metrics_body != null) {
            sb.append(", report_client_metrics_body=");
            sb.append(this.report_client_metrics_body);
        }
        if (this.get_configs_body != null) {
            sb.append(", get_configs_body=");
            sb.append(this.get_configs_body);
        }
        if (this.block_members_body != null) {
            sb.append(", block_members_body=");
            sb.append(this.block_members_body);
        }
        if (this.block_conversation_body != null) {
            sb.append(", block_conversation_body=");
            sb.append(this.block_conversation_body);
        }
        if (this.modify_message_ext_body != null) {
            sb.append(", modify_message_ext_body=");
            sb.append(this.modify_message_ext_body);
        }
        if (this.get_conversation_audit_switch_body != null) {
            sb.append(", get_conversation_audit_switch_body=");
            sb.append(this.get_conversation_audit_switch_body);
        }
        if (this.update_conversation_audit_switch_body != null) {
            sb.append(", update_conversation_audit_switch_body=");
            sb.append(this.update_conversation_audit_switch_body);
        }
        if (this.send_conversation_apply_body != null) {
            sb.append(", send_conversation_apply_body=");
            sb.append(this.send_conversation_apply_body);
        }
        if (this.ack_conversation_apply_body != null) {
            sb.append(", ack_conversation_apply_body=");
            sb.append(this.ack_conversation_apply_body);
        }
        if (this.get_conversation_audit_list_body != null) {
            sb.append(", get_conversation_audit_list_body=");
            sb.append(this.get_conversation_audit_list_body);
        }
        if (this.get_conversation_audit_unread_body != null) {
            sb.append(", get_conversation_audit_unread_body=");
            sb.append(this.get_conversation_audit_unread_body);
        }
        if (this.clear_conversation_audit_unread_body != null) {
            sb.append(", clear_conversation_audit_unread_body=");
            sb.append(this.clear_conversation_audit_unread_body);
        }
        if (this.get_blocklist_body != null) {
            sb.append(", get_blocklist_body=");
            sb.append(this.get_blocklist_body);
        }
        if (this.set_blocklist_body != null) {
            sb.append(", set_blocklist_body=");
            sb.append(this.set_blocklist_body);
        }
        if (this.check_in_blocklist_body != null) {
            sb.append(", check_in_blocklist_body=");
            sb.append(this.check_in_blocklist_body);
        }
        if (this.get_message_info_by_index_v2_body != null) {
            sb.append(", get_message_info_by_index_v2_body=");
            sb.append(this.get_message_info_by_index_v2_body);
        }
        if (this.mark_message_body != null) {
            sb.append(", mark_message_body=");
            sb.append(this.mark_message_body);
        }
        if (this.pull_mark_message_body != null) {
            sb.append(", pull_mark_message_body=");
            sb.append(this.pull_mark_message_body);
        }
        if (this.batch_get_conversation_participants_readindex != null) {
            sb.append(", batch_get_conversation_participants_readindex=");
            sb.append(this.batch_get_conversation_participants_readindex);
        }
        if (this.get_recent_message_body != null) {
            sb.append(", get_recent_message_body=");
            sb.append(this.get_recent_message_body);
        }
        if (this.get_cmd_message_body != null) {
            sb.append(", get_cmd_message_body=");
            sb.append(this.get_cmd_message_body);
        }
        if (this.get_message_info_by_index_v2_range_body != null) {
            sb.append(", get_message_info_by_index_v2_range_body=");
            sb.append(this.get_message_info_by_index_v2_range_body);
        }
        if (this.batch_get_conversation_audit_unread_body != null) {
            sb.append(", batch_get_conversation_audit_unread_body=");
            sb.append(this.batch_get_conversation_audit_unread_body);
        }
        if (this.message_by_init != null) {
            sb.append(", message_by_init=");
            sb.append(this.message_by_init);
        }
        if (this.previewer_messages_in_conversation_body != null) {
            sb.append(", previewer_messages_in_conversation_body=");
            sb.append(this.previewer_messages_in_conversation_body);
        }
        if (this.previewer_get_conversation_info_list_body != null) {
            sb.append(", previewer_get_conversation_info_list_body=");
            sb.append(this.previewer_get_conversation_info_list_body);
        }
        if (this.send_friend_apply_body != null) {
            sb.append(", send_friend_apply_body=");
            sb.append(this.send_friend_apply_body);
        }
        if (this.get_friend_apply_list_body != null) {
            sb.append(", get_friend_apply_list_body=");
            sb.append(this.get_friend_apply_list_body);
        }
        if (this.get_friend_receive_apply_list_body != null) {
            sb.append(", get_friend_receive_apply_list_body=");
            sb.append(this.get_friend_receive_apply_list_body);
        }
        if (this.reply_friend_apply_body != null) {
            sb.append(", reply_friend_apply_body=");
            sb.append(this.reply_friend_apply_body);
        }
        if (this.get_friend_list_body != null) {
            sb.append(", get_friend_list_body=");
            sb.append(this.get_friend_list_body);
        }
        if (this.delete_friend_body != null) {
            sb.append(", delete_friend_body=");
            sb.append(this.delete_friend_body);
        }
        if (this.profile_batch_get_info_body != null) {
            sb.append(", profile_batch_get_info_body=");
            sb.append(this.profile_batch_get_info_body);
        }
        if (this.profile_search_info_body != null) {
            sb.append(", profile_search_info_body=");
            sb.append(this.profile_search_info_body);
        }
        if (this.mark_msg_unread_count_report != null) {
            sb.append(", mark_msg_unread_count_report=");
            sb.append(this.mark_msg_unread_count_report);
        }
        if (this.mark_msg_get_unread_count != null) {
            sb.append(", mark_msg_get_unread_count=");
            sb.append(this.mark_msg_get_unread_count);
        }
        if (this.batch_unmark_message != null) {
            sb.append(", batch_unmark_message=");
            sb.append(this.batch_unmark_message);
        }
        if (this.client_batch_ack_body != null) {
            sb.append(", client_batch_ack_body=");
            sb.append(this.client_batch_ack_body);
        }
        if (this.join_voip_body != null) {
            sb.append(", join_voip_body=");
            sb.append(this.join_voip_body);
        }
        if (this.audio_recognition_body != null) {
            sb.append(", audio_recognition_body=");
            sb.append(this.audio_recognition_body);
        }
        if (this.global_message_search_body != null) {
            sb.append(", global_message_search_body=");
            sb.append(this.global_message_search_body);
        }
        if (this.conversation_core_search_body != null) {
            sb.append(", conversation_core_search_body=");
            sb.append(this.conversation_core_search_body);
        }
        if (this.conversation_message_search_body != null) {
            sb.append(", conversation_message_search_body=");
            sb.append(this.conversation_message_search_body);
        }
        if (this.conversation_message_pre_view_body != null) {
            sb.append(", conversation_message_pre_view_body=");
            sb.append(this.conversation_message_pre_view_body);
        }
        if (this.is_convs_member_body != null) {
            sb.append(", is_convs_member_body=");
            sb.append(this.is_convs_member_body);
        }
        if (this.multi_ack_conversation_apply_body != null) {
            sb.append(", multi_ack_conversation_apply_body=");
            sb.append(this.multi_ack_conversation_apply_body);
        }
        if (this.get_tag_meta_info_body != null) {
            sb.append(", get_tag_meta_info_body=");
            sb.append(this.get_tag_meta_info_body);
        }
        if (this.set_conversation_tag_body != null) {
            sb.append(", set_conversation_tag_body=");
            sb.append(this.set_conversation_tag_body);
        }
        if (this.manage_tag_meta_info_body != null) {
            sb.append(", manage_tag_meta_info_body=");
            sb.append(this.manage_tag_meta_info_body);
        }
        if (this.get_conversations_by_tag_body != null) {
            sb.append(", get_conversations_by_tag_body=");
            sb.append(this.get_conversations_by_tag_body);
        }
        if (this.thread_message_by_init != null) {
            sb.append(", thread_message_by_init=");
            sb.append(this.thread_message_by_init);
        }
        if (this.update_thread_subscribe_status != null) {
            sb.append(", update_thread_subscribe_status=");
            sb.append(this.update_thread_subscribe_status);
        }
        if (this.get_cmd_message_range_body != null) {
            sb.append(", get_cmd_message_range_body=");
            sb.append(this.get_cmd_message_range_body);
        }
        if (this.get_group_manager_info != null) {
            sb.append(", get_group_manager_info=");
            sb.append(this.get_group_manager_info);
        }
        if (this.update_group_info != null) {
            sb.append(", update_group_info=");
            sb.append(this.update_group_info);
        }
        if (this.get_conversations_checkinfo_v2 != null) {
            sb.append(", get_conversations_checkinfo_v2=");
            sb.append(this.get_conversations_checkinfo_v2);
        }
        if (this.get_recent_stranger_message != null) {
            sb.append(", get_recent_stranger_message=");
            sb.append(this.get_recent_stranger_message);
        }
        if (this.get_user_message != null) {
            sb.append(", get_user_message=");
            sb.append(this.get_user_message);
        }
        if (this.batch_get_user_convlist_readindex != null) {
            sb.append(", batch_get_user_convlist_readindex=");
            sb.append(this.batch_get_user_convlist_readindex);
        }
        if (this.conversation_specified_message_list_body != null) {
            sb.append(", conversation_specified_message_list_body=");
            sb.append(this.conversation_specified_message_list_body);
        }
        if (this.get_conversation_core_info_ext_body != null) {
            sb.append(", get_conversation_core_info_ext_body=");
            sb.append(this.get_conversation_core_info_ext_body);
        }
        if (this.get_conversation_setting_info_ext_body != null) {
            sb.append(", get_conversation_setting_info_ext_body=");
            sb.append(this.get_conversation_setting_info_ext_body);
        }
        if (this.report_conversation_core_info_ext_body != null) {
            sb.append(", report_conversation_core_info_ext_body=");
            sb.append(this.report_conversation_core_info_ext_body);
        }
        if (this.report_conversation_setting_info_ext_body != null) {
            sb.append(", report_conversation_setting_info_ext_body=");
            sb.append(this.report_conversation_setting_info_ext_body);
        }
        if (this.get_conversation_member_list_body != null) {
            sb.append(", get_conversation_member_list_body=");
            sb.append(this.get_conversation_member_list_body);
        }
        if (this.batch_get_conversation_member_list_body != null) {
            sb.append(", batch_get_conversation_member_list_body=");
            sb.append(this.batch_get_conversation_member_list_body);
        }
        if (this.get_recent_cmd_conv != null) {
            sb.append(", get_recent_cmd_conv=");
            sb.append(this.get_recent_cmd_conv);
        }
        if (this.get_total_unread_count_body != null) {
            sb.append(", get_total_unread_count_body=");
            sb.append(this.get_total_unread_count_body);
        }
        if (this.conversation_ping != null) {
            sb.append(", conversation_ping=");
            sb.append(this.conversation_ping);
        }
        if (this.conversation_get_block_member_list != null) {
            sb.append(", conversation_get_block_member_list=");
            sb.append(this.conversation_get_block_member_list);
        }
        if (this.conversation_online_participants != null) {
            sb.append(", conversation_online_participants=");
            sb.append(this.conversation_online_participants);
        }
        if (this.get_block_conversation_white_member_list_response_body != null) {
            sb.append(", get_block_conversation_white_member_list_response_body=");
            sb.append(this.get_block_conversation_white_member_list_response_body);
        }
        if (this.batch_update_block_conversation_white_member_list_response_body != null) {
            sb.append(", batch_update_block_conversation_white_member_list_response_body=");
            sb.append(this.batch_update_block_conversation_white_member_list_response_body);
        }
        if (this.get_open_convs_body != null) {
            sb.append(", get_open_convs_body=");
            sb.append(this.get_open_convs_body);
        }
        if (this.get_messages_by_user_with_open_convs_body != null) {
            sb.append(", get_messages_by_user_with_open_convs_body=");
            sb.append(this.get_messages_by_user_with_open_convs_body);
        }
        if (this.get_user_message_with_open_convs_body != null) {
            sb.append(", get_user_message_with_open_convs_body=");
            sb.append(this.get_user_message_with_open_convs_body);
        }
        if (this.get_user_conversations_by_tag_body != null) {
            sb.append(", get_user_conversations_by_tag_body=");
            sb.append(this.get_user_conversations_by_tag_body);
        }
        if (this.set_user_all_conversations_settings_body != null) {
            sb.append(", set_user_all_conversations_settings_body=");
            sb.append(this.set_user_all_conversations_settings_body);
        }
        if (this.conversation_online_count_response_body != null) {
            sb.append(", conversation_online_count_response_body=");
            sb.append(this.conversation_online_count_response_body);
        }
        if (this.member_info_response_body != null) {
            sb.append(", member_info_response_body=");
            sb.append(this.member_info_response_body);
        }
        if (this.batch_account_response_body != null) {
            sb.append(", batch_account_response_body=");
            sb.append(this.batch_account_response_body);
        }
        if (this.cancel_account_response_body != null) {
            sb.append(", cancel_account_response_body=");
            sb.append(this.cancel_account_response_body);
        }
        if (this.check_token_response_body != null) {
            sb.append(", check_token_response_body=");
            sb.append(this.check_token_response_body);
        }
        if (this.mark_friend_apply_read_response_body != null) {
            sb.append(", mark_friend_apply_read_response_body=");
            sb.append(this.mark_friend_apply_read_response_body);
        }
        if (this.friend_init_response_body != null) {
            sb.append(", friend_init_response_body=");
            sb.append(this.friend_init_response_body);
        }
        if (this.list_command_message_response_body != null) {
            sb.append(", list_command_message_response_body=");
            sb.append(this.list_command_message_response_body);
        }
        if (this.update_friend_apply_response_body != null) {
            sb.append(", update_friend_apply_response_body=");
            sb.append(this.update_friend_apply_response_body);
        }
        if (this.update_friend_response_body != null) {
            sb.append(", update_friend_response_body=");
            sb.append(this.update_friend_response_body);
        }
        if (this.mass_message_without_command_response_body != null) {
            sb.append(", mass_message_without_command_response_body=");
            sb.append(this.mass_message_without_command_response_body);
        }
        if (this.add_user_to_black_response_body != null) {
            sb.append(", add_user_to_black_response_body=");
            sb.append(this.add_user_to_black_response_body);
        }
        if (this.remove_user_from_black_response_body != null) {
            sb.append(", remove_user_from_black_response_body=");
            sb.append(this.remove_user_from_black_response_body);
        }
        if (this.user_is_in_my_black_response_body != null) {
            sb.append(", user_is_in_my_black_response_body=");
            sb.append(this.user_is_in_my_black_response_body);
        }
        if (this.update_black_user_state_response_body != null) {
            sb.append(", update_black_user_state_response_body=");
            sb.append(this.update_black_user_state_response_body);
        }
        if (this.get_black_list_response_body != null) {
            sb.append(", get_black_list_response_body=");
            sb.append(this.get_black_list_response_body);
        }
        if (this.set_user_profile_response_body != null) {
            sb.append(", set_user_profile_response_body=");
            sb.append(this.set_user_profile_response_body);
        }
        if (this.mark_conversation_response_body != null) {
            sb.append(", mark_conversation_response_body=");
            sb.append(this.mark_conversation_response_body);
        }
        if (this.get_conversation_mark_type_response_body != null) {
            sb.append(", get_conversation_mark_type_response_body=");
            sb.append(this.get_conversation_mark_type_response_body);
        }
        if (this.mark_message_read_response_body != null) {
            sb.append(", mark_message_read_response_body=");
            sb.append(this.mark_message_read_response_body);
        }
        if (this.get_message_read_response_body != null) {
            sb.append(", get_message_read_response_body=");
            sb.append(this.get_message_read_response_body);
        }
        if (this.mark_conversation_message_read != null) {
            sb.append(", mark_conversation_message_read=");
            sb.append(this.mark_conversation_message_read);
        }
        if (this.clear_conversation_message_response_body != null) {
            sb.append(", clear_conversation_message_response_body=");
            sb.append(this.clear_conversation_message_response_body);
        }
        if (this.get_all_robots_response_body != null) {
            sb.append(", get_all_robots_response_body=");
            sb.append(this.get_all_robots_response_body);
        }
        if (this.mark_new_chat_response_body != null) {
            sb.append(", mark_new_chat_response_body=");
            sb.append(this.mark_new_chat_response_body);
        }
        if (this.get_csb_user_message_body != null) {
            sb.append(", get_csb_user_message_body=");
            sb.append(this.get_csb_user_message_body);
        }
        if (this.get_csb_user_message_by_init != null) {
            sb.append(", get_csb_user_message_by_init=");
            sb.append(this.get_csb_user_message_by_init);
        }
        if (this.get_csb_conv_info_body != null) {
            sb.append(", get_csb_conv_info_body=");
            sb.append(this.get_csb_conv_info_body);
        }
        sb.replace(0, 2, "ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public static final class ProtoAdapter_ResponseBody extends ProtoAdapter<ResponseBody> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 100:
                            builder.send_message_body(SendMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                            builder.messages_per_user_body(MessagesPerUserResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 203:
                            builder.messages_per_user_init_v2_body(MessagesPerUserInitV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 210:
                            builder.check_messages_per_user_body(CheckMessagesPerUserResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 211:
                            builder.get_message_by_id_body(GetMessageByIdResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 212:
                            builder.get_messages_by_id_list_body(GetMessagesByIdListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 301:
                            builder.messages_in_conversation_body(MessagesInConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 302:
                            builder.get_messages_checkinfo_in_conversation_body(GetMessagesCheckInfoInConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 310:
                            builder.get_conversation_messages_by_time_body(GetConversationMessagesByTimeResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 410:
                            builder.send_user_action_body(SendUserActionResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case LivePhotoEditExperiments.DEFAULT /* 500 */:
                            builder.has_new_message_notify(NewMessageNotify.ADAPTER.decode(protoReader));
                            break;
                        case 501:
                            builder.mark_conversation_read_notify(MarkConversationReadNotify.ADAPTER.decode(protoReader));
                            break;
                        case 503:
                            builder.stranger_has_new_message_notify(StrangerNewMessageNotify.ADAPTER.decode(protoReader));
                            break;
                        case BuildConfig.VERSION_CODE /* 504 */:
                            builder.has_new_p2p_message_notify(NewP2PMessageNotify.ADAPTER.decode(protoReader));
                            break;
                        case 507:
                            builder.new_friend_message_notify(NewFriendMessageNotify.ADAPTER.decode(protoReader));
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                            builder.has_new_csb_message_notify(NewCSBMessageNotify.ADAPTER.decode(protoReader));
                            break;
                        case 550:
                            builder.has_new_mass_chat_message_notify(NewMassChatMessageNotify.ADAPTER.decode(protoReader));
                            break;
                        case 605:
                            builder.conversation_participants_body(ConversationParticipantsListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 608:
                            builder.get_conversation_info_v2_body(GetConversationInfoV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 609:
                            builder.create_conversation_v2_body(CreateConversationV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 610:
                            builder.get_conversation_info_list_v2_body(GetConversationInfoListV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 611:
                            builder.get_conversation_info_list_by_favorite_v2_body(GetConversationInfoListByFavoriteV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 612:
                            builder.get_conversation_info_list_by_top_v2_body(GetConversationInfoListByTopV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 615:
                            builder.get_conversations_checkinfo_body(GetConversationsCheckInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 616:
                            builder.create_sub_conversation_body(CreateSubConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 617:
                            builder.get_sub_conversation_body(GetSubConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 618:
                            builder.get_sub_conversation_list_body(GetSubConversationListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 619:
                            builder.batch_delete_conversation_body(BatchDeleteConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 620:
                            builder.clear_conversation_message_v2_body(ClearConversationMessageV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 621:
                            builder.load_deleted_conversation_body(LoadDeletedConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 622:
                            builder.clear_deleted_conversation_body(ClearDeletedConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 623:
                            builder.restore_deleted_conversation_body(RestoreDeletedConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 650:
                            builder.conversation_add_participants_body(ConversationAddParticipantsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 651:
                            builder.conversation_remove_participants_body(ConversationRemoveParticipantsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 655:
                            builder.update_conversation_participant_body(UpdateConversationParticipantResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 656:
                            builder.batch_update_conversation_participant_body(BatchUpdateConversationParticipantResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 670:
                            builder.conversation_add_bots_body(ConversationAddBotsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 671:
                            builder.conversation_remove_bots_body(ConversationRemoveBotsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 672:
                            builder.conversation_update_bot_body(ConversationUpdateBotResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 702:
                            builder.recall_message_body(RecallMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 705:
                            builder.modify_message_property_body(ModifyMessagePropertyResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 902:
                            builder.set_conversation_core_info_body(SetConversationCoreInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 904:
                            builder.upsert_conversation_core_ext_info_body(UpsertConversationCoreExtInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 921:
                            builder.set_conversation_setting_info_body(SetConversationSettingInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 922:
                            builder.upsert_conversation_setting_ext_info_body(UpsertConversationSettingExtInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 924:
                            builder.batch_upsert_conversation_setting_ext_info_body(BatchUpsertConversationSettingExtInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 1000:
                            builder.get_stranger_conversation_body(GetStrangerConversationListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 1001:
                            builder.get_stranger_messages_body(GetStrangerMessagesResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 1009:
                            builder.batch_delete_stranger_conversation_body(BatchDeleteStrangerConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                            builder.participants_read_index_body(GetConversationParticipantsReadIndexV3ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2001:
                            builder.participants_min_index_body(GetConversationParticipantsMinIndexV3ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2003:
                            builder.get_upload_token_body(GetUploadTokenResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2004:
                            builder.get_media_urls_body(GetMediaUrlsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2005:
                            builder.get_ticket_body(GetTicketResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2006:
                            builder.get_conversation_list_body(GetUserConversationListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2007:
                            builder.broadcast_send_message_body(BroadcastSendMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2008:
                            builder.broadcast_recv_message_body(BroadcastRecvMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2009:
                            builder.broadcast_user_counter_body(BroadcastUserCounterResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2011:
                            builder.create_voip_body(CreateVoipResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2012:
                            builder.call_voip_body(CallVoipResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2013:
                            builder.update_voip_body(UpdateVoipResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2015:
                            builder.profile_get_info(ProfileGetInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2016:
                            builder.report_client_metrics_body(ReportClientMetricsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2017:
                            builder.get_configs_body(GetConfigsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2019:
                            builder.block_members_body(BlockMembersResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2020:
                            builder.block_conversation_body(BlockConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2021:
                            builder.modify_message_ext_body(ModifyMessageExtResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2022:
                            builder.get_conversation_audit_switch_body(GetConversationAuditSwitchResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2023:
                            builder.update_conversation_audit_switch_body(UpdateConversationAuditSwitchResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2024:
                            builder.send_conversation_apply_body(SendConversationApplyResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2025:
                            builder.ack_conversation_apply_body(AckConversationApplyResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2027:
                            builder.get_conversation_audit_list_body(GetConversationAuditListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2028:
                            builder.get_conversation_audit_unread_body(GetConversationAuditUnreadResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2029:
                            builder.clear_conversation_audit_unread_body(ClearConversationAuditUnreadResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2032:
                            builder.get_blocklist_body(GetBlockListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2033:
                            builder.set_blocklist_body(SetBlocklistResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2034:
                            builder.check_in_blocklist_body(CheckInBlockListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2035:
                            builder.get_message_info_by_index_v2_body(GetMessageInfoByIndexV2ResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2036:
                            builder.mark_message_body(MarkMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2037:
                            builder.pull_mark_message_body(PullMarkMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2038:
                            builder.batch_get_conversation_participants_readindex(BatchGetConversationParticipantsReadIndexResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2039:
                            builder.get_recent_message_body(GetRecentMessageRespBody.ADAPTER.decode(protoReader));
                            break;
                        case 2040:
                            builder.get_cmd_message_body(GetCmdMessageRespBody.ADAPTER.decode(protoReader));
                            break;
                        case 2041:
                            builder.get_message_info_by_index_v2_range_body(GetMessageInfoByIndexV2RangeResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2042:
                            builder.batch_get_conversation_audit_unread_body(BatchGetConversationAuditUnreadResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2043:
                            builder.message_by_init(MessageByInitResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2044:
                            builder.previewer_messages_in_conversation_body(PreviewerMessagesInConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2045:
                            builder.previewer_get_conversation_info_list_body(PreviewerGetConversationInfoListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2046:
                            builder.send_friend_apply_body(SendFriendApplyResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2047:
                            builder.get_friend_apply_list_body(GetFriendApplyListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2048:
                            builder.get_friend_receive_apply_list_body(GetFriendReceiveApplyListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2049:
                            builder.reply_friend_apply_body(ReplyFriendApplyResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2050:
                            builder.get_friend_list_body(GetFriendListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2051:
                            builder.delete_friend_body(DeleteFriendResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2052:
                            builder.profile_batch_get_info_body(ProfileBatchGetInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2053:
                            builder.profile_search_info_body(ProfileSearchInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2054:
                            builder.mark_msg_unread_count_report(MarkMsgUnreadCountReportResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2055:
                            builder.mark_msg_get_unread_count(MarkMsgGetUnreadCountResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2056:
                            builder.batch_unmark_message(BatchUnmarkMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2057:
                            builder.client_batch_ack_body(ClientBatchACKResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2058:
                            builder.join_voip_body(JoinVoipResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2059:
                            builder.audio_recognition_body(AudioRecognitionResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2075:
                            builder.get_total_unread_count_body(GetTotalUnreadCountResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2100:
                            builder.global_message_search_body(GlobalMessageSearchResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2101:
                            builder.conversation_core_search_body(ConversationCoreSearchResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2102:
                            builder.conversation_message_search_body(ConversationMessageSearchResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2103:
                            builder.conversation_message_pre_view_body(ConversationMessagePreViewResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2104:
                            builder.is_convs_member_body(IsConvsMemberResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2200:
                            builder.get_tag_meta_info_body(GetTagMetaInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2201:
                            builder.set_conversation_tag_body(SetConversationTagResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2202:
                            builder.manage_tag_meta_info_body(ManageTagMetaInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2203:
                            builder.get_conversations_by_tag_body(GetConversationsByTagResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2204:
                            builder.thread_message_by_init(MessageByInitResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 2205:
                            builder.update_thread_subscribe_status(UpdateThreadSubscribeStatusResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 3048:
                            builder.get_csb_user_message_body(GetCSBUserMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 3049:
                            builder.get_csb_user_message_by_init(GetCSBMessageByInitResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 3050:
                            builder.get_csb_conv_info_body(GetCSBConversationInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12040:
                            builder.get_cmd_message_range_body(GetCmdMessageRangeResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12044:
                            builder.get_group_manager_info(GetGroupManagerInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12045:
                            builder.update_group_info(UpdateGroupResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12046:
                            builder.get_conversations_checkinfo_v2(GetConversationsCheckInfoV2RespBody.ADAPTER.decode(protoReader));
                            break;
                        case 12047:
                            builder.get_recent_stranger_message(GetRecentStrangerMessageRespBody.ADAPTER.decode(protoReader));
                            break;
                        case 12048:
                            builder.get_user_message(GetUserMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12049:
                            builder.batch_get_user_convlist_readindex(BatchGetUserConvListReadIndexResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12050:
                            builder.conversation_specified_message_list_body(GetConversationSpecifiedMessageListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12051:
                            builder.get_conversation_core_info_ext_body(GetConversationCoreInfoExtResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12052:
                            builder.get_conversation_setting_info_ext_body(GetConversationSettingInfoExtResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12053:
                            builder.report_conversation_core_info_ext_body(ReportConversationCoreInfoExtResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12054:
                            builder.report_conversation_setting_info_ext_body(ReportConversationSettingInfoExtResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12055:
                            builder.multi_ack_conversation_apply_body(MultiAckConversationApplyResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12060:
                            builder.get_conversation_member_list_body(GetConversationMemberListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12061:
                            builder.batch_get_conversation_member_list_body(BatchGetConversationMemberListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 12062:
                            builder.get_recent_cmd_conv(GetRecentCmdConvResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 16001:
                            builder.get_open_convs_body(GetOpenConvsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 16002:
                            builder.get_messages_by_user_with_open_convs_body(GetMessagesByUserWithOpenConvsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 16003:
                            builder.get_user_message_with_open_convs_body(GetUserMessageWithOpenConvsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 17001:
                            builder.get_user_conversations_by_tag_body(GetUserConversationsByTagResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 17002:
                            builder.set_user_all_conversations_settings_body(SetUserAllConversationsSettingsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20001:
                            builder.conversation_ping(ConversationPingResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20004:
                            builder.conversation_get_block_member_list(ConversationGetBlockMemberListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20005:
                            builder.conversation_online_participants(ConversationOnlineParticipantsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20006:
                            builder.get_block_conversation_white_member_list_response_body(GetBlockConversationWhiteMemberListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20007:
                            builder.batch_update_block_conversation_white_member_list_response_body(BatchUpdateBlockConversationWhiteMemberListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20008:
                            builder.conversation_online_count_response_body(BatchGetConversationOnlineCountResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20009:
                            builder.member_info_response_body(GetMassConversationMemberInfoResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20010:
                            builder.batch_account_response_body(BatchGetAccountInfoByUserIdResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20011:
                            builder.cancel_account_response_body(CancelAccountResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20012:
                            builder.check_token_response_body(CheckTokenResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20013:
                            builder.mark_friend_apply_read_response_body(MarkFriendApplyReadResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20014:
                            builder.friend_init_response_body(FriendInitResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20015:
                            builder.list_command_message_response_body(ListCommandMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20016:
                            builder.update_friend_apply_response_body(UpdateFriendApplyResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20017:
                            builder.update_friend_response_body(UpdateFriendResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20018:
                            builder.mass_message_without_command_response_body(MassConversationMessageWithoutCommandResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20019:
                            builder.add_user_to_black_response_body(AddUserToBlackResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20020:
                            builder.remove_user_from_black_response_body(RemoveUserFromBlackResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20021:
                            builder.user_is_in_my_black_response_body(UserIsInMyBlackResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20022:
                            builder.update_black_user_state_response_body(UpdateBlackUserStateResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20023:
                            builder.get_black_list_response_body(GetBlackListResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20024:
                            builder.set_user_profile_response_body(SetUserProfileResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20026:
                            builder.mark_conversation_response_body(MarkConversationResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20027:
                            builder.get_conversation_mark_type_response_body(GetConversationMarkTypeResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20028:
                            builder.mark_message_read_response_body(MarkMessageReadResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20029:
                            builder.get_message_read_response_body(GetMessageReadResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20030:
                            builder.mark_conversation_message_read(MarkConversationMessageReadResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20031:
                            builder.clear_conversation_message_response_body(ClearConversationMessageResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20032:
                            builder.get_all_robots_response_body(GetAllRobotsResponseBody.ADAPTER.decode(protoReader));
                            break;
                        case 20033:
                            builder.mark_new_chat_response_body(MarkNewChatResponseBody.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ResponseBody redact(ResponseBody responseBody) {
            Builder builderNewBuilder = responseBody.newBuilder();
            SendMessageResponseBody sendMessageResponseBody = builderNewBuilder.send_message_body;
            if (sendMessageResponseBody != null) {
                builderNewBuilder.send_message_body = SendMessageResponseBody.ADAPTER.redact(sendMessageResponseBody);
            }
            MessagesPerUserResponseBody messagesPerUserResponseBody = builderNewBuilder.messages_per_user_body;
            if (messagesPerUserResponseBody != null) {
                builderNewBuilder.messages_per_user_body = MessagesPerUserResponseBody.ADAPTER.redact(messagesPerUserResponseBody);
            }
            MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody = builderNewBuilder.messages_per_user_init_v2_body;
            if (messagesPerUserInitV2ResponseBody != null) {
                builderNewBuilder.messages_per_user_init_v2_body = MessagesPerUserInitV2ResponseBody.ADAPTER.redact(messagesPerUserInitV2ResponseBody);
            }
            CheckMessagesPerUserResponseBody checkMessagesPerUserResponseBody = builderNewBuilder.check_messages_per_user_body;
            if (checkMessagesPerUserResponseBody != null) {
                builderNewBuilder.check_messages_per_user_body = CheckMessagesPerUserResponseBody.ADAPTER.redact(checkMessagesPerUserResponseBody);
            }
            GetMessageByIdResponseBody getMessageByIdResponseBody = builderNewBuilder.get_message_by_id_body;
            if (getMessageByIdResponseBody != null) {
                builderNewBuilder.get_message_by_id_body = GetMessageByIdResponseBody.ADAPTER.redact(getMessageByIdResponseBody);
            }
            GetMessagesByIdListResponseBody getMessagesByIdListResponseBody = builderNewBuilder.get_messages_by_id_list_body;
            if (getMessagesByIdListResponseBody != null) {
                builderNewBuilder.get_messages_by_id_list_body = GetMessagesByIdListResponseBody.ADAPTER.redact(getMessagesByIdListResponseBody);
            }
            MessagesInConversationResponseBody messagesInConversationResponseBody = builderNewBuilder.messages_in_conversation_body;
            if (messagesInConversationResponseBody != null) {
                builderNewBuilder.messages_in_conversation_body = MessagesInConversationResponseBody.ADAPTER.redact(messagesInConversationResponseBody);
            }
            GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody = builderNewBuilder.get_messages_checkinfo_in_conversation_body;
            if (getMessagesCheckInfoInConversationResponseBody != null) {
                builderNewBuilder.get_messages_checkinfo_in_conversation_body = GetMessagesCheckInfoInConversationResponseBody.ADAPTER.redact(getMessagesCheckInfoInConversationResponseBody);
            }
            GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody = builderNewBuilder.get_conversation_messages_by_time_body;
            if (getConversationMessagesByTimeResponseBody != null) {
                builderNewBuilder.get_conversation_messages_by_time_body = GetConversationMessagesByTimeResponseBody.ADAPTER.redact(getConversationMessagesByTimeResponseBody);
            }
            SendUserActionResponseBody sendUserActionResponseBody = builderNewBuilder.send_user_action_body;
            if (sendUserActionResponseBody != null) {
                builderNewBuilder.send_user_action_body = SendUserActionResponseBody.ADAPTER.redact(sendUserActionResponseBody);
            }
            NewMessageNotify newMessageNotify = builderNewBuilder.has_new_message_notify;
            if (newMessageNotify != null) {
                builderNewBuilder.has_new_message_notify = NewMessageNotify.ADAPTER.redact(newMessageNotify);
            }
            MarkConversationReadNotify markConversationReadNotify = builderNewBuilder.mark_conversation_read_notify;
            if (markConversationReadNotify != null) {
                builderNewBuilder.mark_conversation_read_notify = MarkConversationReadNotify.ADAPTER.redact(markConversationReadNotify);
            }
            StrangerNewMessageNotify strangerNewMessageNotify = builderNewBuilder.stranger_has_new_message_notify;
            if (strangerNewMessageNotify != null) {
                builderNewBuilder.stranger_has_new_message_notify = StrangerNewMessageNotify.ADAPTER.redact(strangerNewMessageNotify);
            }
            NewP2PMessageNotify newP2PMessageNotify = builderNewBuilder.has_new_p2p_message_notify;
            if (newP2PMessageNotify != null) {
                builderNewBuilder.has_new_p2p_message_notify = NewP2PMessageNotify.ADAPTER.redact(newP2PMessageNotify);
            }
            NewFriendMessageNotify newFriendMessageNotify = builderNewBuilder.new_friend_message_notify;
            if (newFriendMessageNotify != null) {
                builderNewBuilder.new_friend_message_notify = NewFriendMessageNotify.ADAPTER.redact(newFriendMessageNotify);
            }
            NewCSBMessageNotify newCSBMessageNotify = builderNewBuilder.has_new_csb_message_notify;
            if (newCSBMessageNotify != null) {
                builderNewBuilder.has_new_csb_message_notify = NewCSBMessageNotify.ADAPTER.redact(newCSBMessageNotify);
            }
            NewMassChatMessageNotify newMassChatMessageNotify = builderNewBuilder.has_new_mass_chat_message_notify;
            if (newMassChatMessageNotify != null) {
                builderNewBuilder.has_new_mass_chat_message_notify = NewMassChatMessageNotify.ADAPTER.redact(newMassChatMessageNotify);
            }
            GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody = builderNewBuilder.get_conversations_checkinfo_body;
            if (getConversationsCheckInfoResponseBody != null) {
                builderNewBuilder.get_conversations_checkinfo_body = GetConversationsCheckInfoResponseBody.ADAPTER.redact(getConversationsCheckInfoResponseBody);
            }
            CreateSubConversationResponseBody createSubConversationResponseBody = builderNewBuilder.create_sub_conversation_body;
            if (createSubConversationResponseBody != null) {
                builderNewBuilder.create_sub_conversation_body = CreateSubConversationResponseBody.ADAPTER.redact(createSubConversationResponseBody);
            }
            GetSubConversationResponseBody getSubConversationResponseBody = builderNewBuilder.get_sub_conversation_body;
            if (getSubConversationResponseBody != null) {
                builderNewBuilder.get_sub_conversation_body = GetSubConversationResponseBody.ADAPTER.redact(getSubConversationResponseBody);
            }
            GetSubConversationListResponseBody getSubConversationListResponseBody = builderNewBuilder.get_sub_conversation_list_body;
            if (getSubConversationListResponseBody != null) {
                builderNewBuilder.get_sub_conversation_list_body = GetSubConversationListResponseBody.ADAPTER.redact(getSubConversationListResponseBody);
            }
            BatchDeleteConversationResponseBody batchDeleteConversationResponseBody = builderNewBuilder.batch_delete_conversation_body;
            if (batchDeleteConversationResponseBody != null) {
                builderNewBuilder.batch_delete_conversation_body = BatchDeleteConversationResponseBody.ADAPTER.redact(batchDeleteConversationResponseBody);
            }
            ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody = builderNewBuilder.clear_conversation_message_v2_body;
            if (clearConversationMessageV2ResponseBody != null) {
                builderNewBuilder.clear_conversation_message_v2_body = ClearConversationMessageV2ResponseBody.ADAPTER.redact(clearConversationMessageV2ResponseBody);
            }
            LoadDeletedConversationResponseBody loadDeletedConversationResponseBody = builderNewBuilder.load_deleted_conversation_body;
            if (loadDeletedConversationResponseBody != null) {
                builderNewBuilder.load_deleted_conversation_body = LoadDeletedConversationResponseBody.ADAPTER.redact(loadDeletedConversationResponseBody);
            }
            ClearDeletedConversationResponseBody clearDeletedConversationResponseBody = builderNewBuilder.clear_deleted_conversation_body;
            if (clearDeletedConversationResponseBody != null) {
                builderNewBuilder.clear_deleted_conversation_body = ClearDeletedConversationResponseBody.ADAPTER.redact(clearDeletedConversationResponseBody);
            }
            RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody = builderNewBuilder.restore_deleted_conversation_body;
            if (restoreDeletedConversationResponseBody != null) {
                builderNewBuilder.restore_deleted_conversation_body = RestoreDeletedConversationResponseBody.ADAPTER.redact(restoreDeletedConversationResponseBody);
            }
            GetConversationInfoV2ResponseBody getConversationInfoV2ResponseBody = builderNewBuilder.get_conversation_info_v2_body;
            if (getConversationInfoV2ResponseBody != null) {
                builderNewBuilder.get_conversation_info_v2_body = GetConversationInfoV2ResponseBody.ADAPTER.redact(getConversationInfoV2ResponseBody);
            }
            CreateConversationV2ResponseBody createConversationV2ResponseBody = builderNewBuilder.create_conversation_v2_body;
            if (createConversationV2ResponseBody != null) {
                builderNewBuilder.create_conversation_v2_body = CreateConversationV2ResponseBody.ADAPTER.redact(createConversationV2ResponseBody);
            }
            GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody = builderNewBuilder.get_conversation_info_list_v2_body;
            if (getConversationInfoListV2ResponseBody != null) {
                builderNewBuilder.get_conversation_info_list_v2_body = GetConversationInfoListV2ResponseBody.ADAPTER.redact(getConversationInfoListV2ResponseBody);
            }
            GetConversationInfoListByFavoriteV2ResponseBody getConversationInfoListByFavoriteV2ResponseBody = builderNewBuilder.get_conversation_info_list_by_favorite_v2_body;
            if (getConversationInfoListByFavoriteV2ResponseBody != null) {
                builderNewBuilder.get_conversation_info_list_by_favorite_v2_body = GetConversationInfoListByFavoriteV2ResponseBody.ADAPTER.redact(getConversationInfoListByFavoriteV2ResponseBody);
            }
            GetConversationInfoListByTopV2ResponseBody getConversationInfoListByTopV2ResponseBody = builderNewBuilder.get_conversation_info_list_by_top_v2_body;
            if (getConversationInfoListByTopV2ResponseBody != null) {
                builderNewBuilder.get_conversation_info_list_by_top_v2_body = GetConversationInfoListByTopV2ResponseBody.ADAPTER.redact(getConversationInfoListByTopV2ResponseBody);
            }
            ConversationParticipantsListResponseBody conversationParticipantsListResponseBody = builderNewBuilder.conversation_participants_body;
            if (conversationParticipantsListResponseBody != null) {
                builderNewBuilder.conversation_participants_body = ConversationParticipantsListResponseBody.ADAPTER.redact(conversationParticipantsListResponseBody);
            }
            ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody = builderNewBuilder.conversation_add_participants_body;
            if (conversationAddParticipantsResponseBody != null) {
                builderNewBuilder.conversation_add_participants_body = ConversationAddParticipantsResponseBody.ADAPTER.redact(conversationAddParticipantsResponseBody);
            }
            ConversationRemoveParticipantsResponseBody conversationRemoveParticipantsResponseBody = builderNewBuilder.conversation_remove_participants_body;
            if (conversationRemoveParticipantsResponseBody != null) {
                builderNewBuilder.conversation_remove_participants_body = ConversationRemoveParticipantsResponseBody.ADAPTER.redact(conversationRemoveParticipantsResponseBody);
            }
            UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody = builderNewBuilder.update_conversation_participant_body;
            if (updateConversationParticipantResponseBody != null) {
                builderNewBuilder.update_conversation_participant_body = UpdateConversationParticipantResponseBody.ADAPTER.redact(updateConversationParticipantResponseBody);
            }
            BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody = builderNewBuilder.batch_update_conversation_participant_body;
            if (batchUpdateConversationParticipantResponseBody != null) {
                builderNewBuilder.batch_update_conversation_participant_body = BatchUpdateConversationParticipantResponseBody.ADAPTER.redact(batchUpdateConversationParticipantResponseBody);
            }
            ConversationAddBotsResponseBody conversationAddBotsResponseBody = builderNewBuilder.conversation_add_bots_body;
            if (conversationAddBotsResponseBody != null) {
                builderNewBuilder.conversation_add_bots_body = ConversationAddBotsResponseBody.ADAPTER.redact(conversationAddBotsResponseBody);
            }
            ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody = builderNewBuilder.conversation_remove_bots_body;
            if (conversationRemoveBotsResponseBody != null) {
                builderNewBuilder.conversation_remove_bots_body = ConversationRemoveBotsResponseBody.ADAPTER.redact(conversationRemoveBotsResponseBody);
            }
            ConversationUpdateBotResponseBody conversationUpdateBotResponseBody = builderNewBuilder.conversation_update_bot_body;
            if (conversationUpdateBotResponseBody != null) {
                builderNewBuilder.conversation_update_bot_body = ConversationUpdateBotResponseBody.ADAPTER.redact(conversationUpdateBotResponseBody);
            }
            RecallMessageResponseBody recallMessageResponseBody = builderNewBuilder.recall_message_body;
            if (recallMessageResponseBody != null) {
                builderNewBuilder.recall_message_body = RecallMessageResponseBody.ADAPTER.redact(recallMessageResponseBody);
            }
            ModifyMessagePropertyResponseBody modifyMessagePropertyResponseBody = builderNewBuilder.modify_message_property_body;
            if (modifyMessagePropertyResponseBody != null) {
                builderNewBuilder.modify_message_property_body = ModifyMessagePropertyResponseBody.ADAPTER.redact(modifyMessagePropertyResponseBody);
            }
            SetConversationCoreInfoResponseBody setConversationCoreInfoResponseBody = builderNewBuilder.set_conversation_core_info_body;
            if (setConversationCoreInfoResponseBody != null) {
                builderNewBuilder.set_conversation_core_info_body = SetConversationCoreInfoResponseBody.ADAPTER.redact(setConversationCoreInfoResponseBody);
            }
            UpsertConversationCoreExtInfoResponseBody upsertConversationCoreExtInfoResponseBody = builderNewBuilder.upsert_conversation_core_ext_info_body;
            if (upsertConversationCoreExtInfoResponseBody != null) {
                builderNewBuilder.upsert_conversation_core_ext_info_body = UpsertConversationCoreExtInfoResponseBody.ADAPTER.redact(upsertConversationCoreExtInfoResponseBody);
            }
            SetConversationSettingInfoResponseBody setConversationSettingInfoResponseBody = builderNewBuilder.set_conversation_setting_info_body;
            if (setConversationSettingInfoResponseBody != null) {
                builderNewBuilder.set_conversation_setting_info_body = SetConversationSettingInfoResponseBody.ADAPTER.redact(setConversationSettingInfoResponseBody);
            }
            UpsertConversationSettingExtInfoResponseBody upsertConversationSettingExtInfoResponseBody = builderNewBuilder.upsert_conversation_setting_ext_info_body;
            if (upsertConversationSettingExtInfoResponseBody != null) {
                builderNewBuilder.upsert_conversation_setting_ext_info_body = UpsertConversationSettingExtInfoResponseBody.ADAPTER.redact(upsertConversationSettingExtInfoResponseBody);
            }
            BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody = builderNewBuilder.batch_upsert_conversation_setting_ext_info_body;
            if (batchUpsertConversationSettingExtInfoResponseBody != null) {
                builderNewBuilder.batch_upsert_conversation_setting_ext_info_body = BatchUpsertConversationSettingExtInfoResponseBody.ADAPTER.redact(batchUpsertConversationSettingExtInfoResponseBody);
            }
            GetStrangerConversationListResponseBody getStrangerConversationListResponseBody = builderNewBuilder.get_stranger_conversation_body;
            if (getStrangerConversationListResponseBody != null) {
                builderNewBuilder.get_stranger_conversation_body = GetStrangerConversationListResponseBody.ADAPTER.redact(getStrangerConversationListResponseBody);
            }
            GetStrangerMessagesResponseBody getStrangerMessagesResponseBody = builderNewBuilder.get_stranger_messages_body;
            if (getStrangerMessagesResponseBody != null) {
                builderNewBuilder.get_stranger_messages_body = GetStrangerMessagesResponseBody.ADAPTER.redact(getStrangerMessagesResponseBody);
            }
            BatchDeleteStrangerConversationResponseBody batchDeleteStrangerConversationResponseBody = builderNewBuilder.batch_delete_stranger_conversation_body;
            if (batchDeleteStrangerConversationResponseBody != null) {
                builderNewBuilder.batch_delete_stranger_conversation_body = BatchDeleteStrangerConversationResponseBody.ADAPTER.redact(batchDeleteStrangerConversationResponseBody);
            }
            GetConversationParticipantsReadIndexV3ResponseBody getConversationParticipantsReadIndexV3ResponseBody = builderNewBuilder.participants_read_index_body;
            if (getConversationParticipantsReadIndexV3ResponseBody != null) {
                builderNewBuilder.participants_read_index_body = GetConversationParticipantsReadIndexV3ResponseBody.ADAPTER.redact(getConversationParticipantsReadIndexV3ResponseBody);
            }
            GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody = builderNewBuilder.participants_min_index_body;
            if (getConversationParticipantsMinIndexV3ResponseBody != null) {
                builderNewBuilder.participants_min_index_body = GetConversationParticipantsMinIndexV3ResponseBody.ADAPTER.redact(getConversationParticipantsMinIndexV3ResponseBody);
            }
            GetUploadTokenResponseBody getUploadTokenResponseBody = builderNewBuilder.get_upload_token_body;
            if (getUploadTokenResponseBody != null) {
                builderNewBuilder.get_upload_token_body = GetUploadTokenResponseBody.ADAPTER.redact(getUploadTokenResponseBody);
            }
            GetMediaUrlsResponseBody getMediaUrlsResponseBody = builderNewBuilder.get_media_urls_body;
            if (getMediaUrlsResponseBody != null) {
                builderNewBuilder.get_media_urls_body = GetMediaUrlsResponseBody.ADAPTER.redact(getMediaUrlsResponseBody);
            }
            GetTicketResponseBody getTicketResponseBody = builderNewBuilder.get_ticket_body;
            if (getTicketResponseBody != null) {
                builderNewBuilder.get_ticket_body = GetTicketResponseBody.ADAPTER.redact(getTicketResponseBody);
            }
            GetUserConversationListResponseBody getUserConversationListResponseBody = builderNewBuilder.get_conversation_list_body;
            if (getUserConversationListResponseBody != null) {
                builderNewBuilder.get_conversation_list_body = GetUserConversationListResponseBody.ADAPTER.redact(getUserConversationListResponseBody);
            }
            BroadcastSendMessageResponseBody broadcastSendMessageResponseBody = builderNewBuilder.broadcast_send_message_body;
            if (broadcastSendMessageResponseBody != null) {
                builderNewBuilder.broadcast_send_message_body = BroadcastSendMessageResponseBody.ADAPTER.redact(broadcastSendMessageResponseBody);
            }
            BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody = builderNewBuilder.broadcast_recv_message_body;
            if (broadcastRecvMessageResponseBody != null) {
                builderNewBuilder.broadcast_recv_message_body = BroadcastRecvMessageResponseBody.ADAPTER.redact(broadcastRecvMessageResponseBody);
            }
            BroadcastUserCounterResponseBody broadcastUserCounterResponseBody = builderNewBuilder.broadcast_user_counter_body;
            if (broadcastUserCounterResponseBody != null) {
                builderNewBuilder.broadcast_user_counter_body = BroadcastUserCounterResponseBody.ADAPTER.redact(broadcastUserCounterResponseBody);
            }
            CreateVoipResponseBody createVoipResponseBody = builderNewBuilder.create_voip_body;
            if (createVoipResponseBody != null) {
                builderNewBuilder.create_voip_body = CreateVoipResponseBody.ADAPTER.redact(createVoipResponseBody);
            }
            CallVoipResponseBody callVoipResponseBody = builderNewBuilder.call_voip_body;
            if (callVoipResponseBody != null) {
                builderNewBuilder.call_voip_body = CallVoipResponseBody.ADAPTER.redact(callVoipResponseBody);
            }
            UpdateVoipResponseBody updateVoipResponseBody = builderNewBuilder.update_voip_body;
            if (updateVoipResponseBody != null) {
                builderNewBuilder.update_voip_body = UpdateVoipResponseBody.ADAPTER.redact(updateVoipResponseBody);
            }
            ProfileGetInfoResponseBody profileGetInfoResponseBody = builderNewBuilder.profile_get_info;
            if (profileGetInfoResponseBody != null) {
                builderNewBuilder.profile_get_info = ProfileGetInfoResponseBody.ADAPTER.redact(profileGetInfoResponseBody);
            }
            ReportClientMetricsResponseBody reportClientMetricsResponseBody = builderNewBuilder.report_client_metrics_body;
            if (reportClientMetricsResponseBody != null) {
                builderNewBuilder.report_client_metrics_body = ReportClientMetricsResponseBody.ADAPTER.redact(reportClientMetricsResponseBody);
            }
            GetConfigsResponseBody getConfigsResponseBody = builderNewBuilder.get_configs_body;
            if (getConfigsResponseBody != null) {
                builderNewBuilder.get_configs_body = GetConfigsResponseBody.ADAPTER.redact(getConfigsResponseBody);
            }
            BlockMembersResponseBody blockMembersResponseBody = builderNewBuilder.block_members_body;
            if (blockMembersResponseBody != null) {
                builderNewBuilder.block_members_body = BlockMembersResponseBody.ADAPTER.redact(blockMembersResponseBody);
            }
            BlockConversationResponseBody blockConversationResponseBody = builderNewBuilder.block_conversation_body;
            if (blockConversationResponseBody != null) {
                builderNewBuilder.block_conversation_body = BlockConversationResponseBody.ADAPTER.redact(blockConversationResponseBody);
            }
            ModifyMessageExtResponseBody modifyMessageExtResponseBody = builderNewBuilder.modify_message_ext_body;
            if (modifyMessageExtResponseBody != null) {
                builderNewBuilder.modify_message_ext_body = ModifyMessageExtResponseBody.ADAPTER.redact(modifyMessageExtResponseBody);
            }
            GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody = builderNewBuilder.get_conversation_audit_switch_body;
            if (getConversationAuditSwitchResponseBody != null) {
                builderNewBuilder.get_conversation_audit_switch_body = GetConversationAuditSwitchResponseBody.ADAPTER.redact(getConversationAuditSwitchResponseBody);
            }
            UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody = builderNewBuilder.update_conversation_audit_switch_body;
            if (updateConversationAuditSwitchResponseBody != null) {
                builderNewBuilder.update_conversation_audit_switch_body = UpdateConversationAuditSwitchResponseBody.ADAPTER.redact(updateConversationAuditSwitchResponseBody);
            }
            SendConversationApplyResponseBody sendConversationApplyResponseBody = builderNewBuilder.send_conversation_apply_body;
            if (sendConversationApplyResponseBody != null) {
                builderNewBuilder.send_conversation_apply_body = SendConversationApplyResponseBody.ADAPTER.redact(sendConversationApplyResponseBody);
            }
            AckConversationApplyResponseBody ackConversationApplyResponseBody = builderNewBuilder.ack_conversation_apply_body;
            if (ackConversationApplyResponseBody != null) {
                builderNewBuilder.ack_conversation_apply_body = AckConversationApplyResponseBody.ADAPTER.redact(ackConversationApplyResponseBody);
            }
            GetConversationAuditListResponseBody getConversationAuditListResponseBody = builderNewBuilder.get_conversation_audit_list_body;
            if (getConversationAuditListResponseBody != null) {
                builderNewBuilder.get_conversation_audit_list_body = GetConversationAuditListResponseBody.ADAPTER.redact(getConversationAuditListResponseBody);
            }
            GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody = builderNewBuilder.get_conversation_audit_unread_body;
            if (getConversationAuditUnreadResponseBody != null) {
                builderNewBuilder.get_conversation_audit_unread_body = GetConversationAuditUnreadResponseBody.ADAPTER.redact(getConversationAuditUnreadResponseBody);
            }
            ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody = builderNewBuilder.clear_conversation_audit_unread_body;
            if (clearConversationAuditUnreadResponseBody != null) {
                builderNewBuilder.clear_conversation_audit_unread_body = ClearConversationAuditUnreadResponseBody.ADAPTER.redact(clearConversationAuditUnreadResponseBody);
            }
            GetBlockListResponseBody getBlockListResponseBody = builderNewBuilder.get_blocklist_body;
            if (getBlockListResponseBody != null) {
                builderNewBuilder.get_blocklist_body = GetBlockListResponseBody.ADAPTER.redact(getBlockListResponseBody);
            }
            SetBlocklistResponseBody setBlocklistResponseBody = builderNewBuilder.set_blocklist_body;
            if (setBlocklistResponseBody != null) {
                builderNewBuilder.set_blocklist_body = SetBlocklistResponseBody.ADAPTER.redact(setBlocklistResponseBody);
            }
            CheckInBlockListResponseBody checkInBlockListResponseBody = builderNewBuilder.check_in_blocklist_body;
            if (checkInBlockListResponseBody != null) {
                builderNewBuilder.check_in_blocklist_body = CheckInBlockListResponseBody.ADAPTER.redact(checkInBlockListResponseBody);
            }
            GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody = builderNewBuilder.get_message_info_by_index_v2_body;
            if (getMessageInfoByIndexV2ResponseBody != null) {
                builderNewBuilder.get_message_info_by_index_v2_body = GetMessageInfoByIndexV2ResponseBody.ADAPTER.redact(getMessageInfoByIndexV2ResponseBody);
            }
            MarkMessageResponseBody markMessageResponseBody = builderNewBuilder.mark_message_body;
            if (markMessageResponseBody != null) {
                builderNewBuilder.mark_message_body = MarkMessageResponseBody.ADAPTER.redact(markMessageResponseBody);
            }
            PullMarkMessageResponseBody pullMarkMessageResponseBody = builderNewBuilder.pull_mark_message_body;
            if (pullMarkMessageResponseBody != null) {
                builderNewBuilder.pull_mark_message_body = PullMarkMessageResponseBody.ADAPTER.redact(pullMarkMessageResponseBody);
            }
            BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody = builderNewBuilder.batch_get_conversation_participants_readindex;
            if (batchGetConversationParticipantsReadIndexResponseBody != null) {
                builderNewBuilder.batch_get_conversation_participants_readindex = BatchGetConversationParticipantsReadIndexResponseBody.ADAPTER.redact(batchGetConversationParticipantsReadIndexResponseBody);
            }
            GetRecentMessageRespBody getRecentMessageRespBody = builderNewBuilder.get_recent_message_body;
            if (getRecentMessageRespBody != null) {
                builderNewBuilder.get_recent_message_body = GetRecentMessageRespBody.ADAPTER.redact(getRecentMessageRespBody);
            }
            GetCmdMessageRespBody getCmdMessageRespBody = builderNewBuilder.get_cmd_message_body;
            if (getCmdMessageRespBody != null) {
                builderNewBuilder.get_cmd_message_body = GetCmdMessageRespBody.ADAPTER.redact(getCmdMessageRespBody);
            }
            GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody = builderNewBuilder.get_message_info_by_index_v2_range_body;
            if (getMessageInfoByIndexV2RangeResponseBody != null) {
                builderNewBuilder.get_message_info_by_index_v2_range_body = GetMessageInfoByIndexV2RangeResponseBody.ADAPTER.redact(getMessageInfoByIndexV2RangeResponseBody);
            }
            BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody = builderNewBuilder.batch_get_conversation_audit_unread_body;
            if (batchGetConversationAuditUnreadResponseBody != null) {
                builderNewBuilder.batch_get_conversation_audit_unread_body = BatchGetConversationAuditUnreadResponseBody.ADAPTER.redact(batchGetConversationAuditUnreadResponseBody);
            }
            MessageByInitResponseBody messageByInitResponseBody = builderNewBuilder.message_by_init;
            if (messageByInitResponseBody != null) {
                builderNewBuilder.message_by_init = MessageByInitResponseBody.ADAPTER.redact(messageByInitResponseBody);
            }
            PreviewerMessagesInConversationResponseBody previewerMessagesInConversationResponseBody = builderNewBuilder.previewer_messages_in_conversation_body;
            if (previewerMessagesInConversationResponseBody != null) {
                builderNewBuilder.previewer_messages_in_conversation_body = PreviewerMessagesInConversationResponseBody.ADAPTER.redact(previewerMessagesInConversationResponseBody);
            }
            PreviewerGetConversationInfoListResponseBody previewerGetConversationInfoListResponseBody = builderNewBuilder.previewer_get_conversation_info_list_body;
            if (previewerGetConversationInfoListResponseBody != null) {
                builderNewBuilder.previewer_get_conversation_info_list_body = PreviewerGetConversationInfoListResponseBody.ADAPTER.redact(previewerGetConversationInfoListResponseBody);
            }
            SendFriendApplyResponseBody sendFriendApplyResponseBody = builderNewBuilder.send_friend_apply_body;
            if (sendFriendApplyResponseBody != null) {
                builderNewBuilder.send_friend_apply_body = SendFriendApplyResponseBody.ADAPTER.redact(sendFriendApplyResponseBody);
            }
            GetFriendApplyListResponseBody getFriendApplyListResponseBody = builderNewBuilder.get_friend_apply_list_body;
            if (getFriendApplyListResponseBody != null) {
                builderNewBuilder.get_friend_apply_list_body = GetFriendApplyListResponseBody.ADAPTER.redact(getFriendApplyListResponseBody);
            }
            GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody = builderNewBuilder.get_friend_receive_apply_list_body;
            if (getFriendReceiveApplyListResponseBody != null) {
                builderNewBuilder.get_friend_receive_apply_list_body = GetFriendReceiveApplyListResponseBody.ADAPTER.redact(getFriendReceiveApplyListResponseBody);
            }
            ReplyFriendApplyResponseBody replyFriendApplyResponseBody = builderNewBuilder.reply_friend_apply_body;
            if (replyFriendApplyResponseBody != null) {
                builderNewBuilder.reply_friend_apply_body = ReplyFriendApplyResponseBody.ADAPTER.redact(replyFriendApplyResponseBody);
            }
            GetFriendListResponseBody getFriendListResponseBody = builderNewBuilder.get_friend_list_body;
            if (getFriendListResponseBody != null) {
                builderNewBuilder.get_friend_list_body = GetFriendListResponseBody.ADAPTER.redact(getFriendListResponseBody);
            }
            DeleteFriendResponseBody deleteFriendResponseBody = builderNewBuilder.delete_friend_body;
            if (deleteFriendResponseBody != null) {
                builderNewBuilder.delete_friend_body = DeleteFriendResponseBody.ADAPTER.redact(deleteFriendResponseBody);
            }
            ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody = builderNewBuilder.profile_batch_get_info_body;
            if (profileBatchGetInfoResponseBody != null) {
                builderNewBuilder.profile_batch_get_info_body = ProfileBatchGetInfoResponseBody.ADAPTER.redact(profileBatchGetInfoResponseBody);
            }
            ProfileSearchInfoResponseBody profileSearchInfoResponseBody = builderNewBuilder.profile_search_info_body;
            if (profileSearchInfoResponseBody != null) {
                builderNewBuilder.profile_search_info_body = ProfileSearchInfoResponseBody.ADAPTER.redact(profileSearchInfoResponseBody);
            }
            MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody = builderNewBuilder.mark_msg_unread_count_report;
            if (markMsgUnreadCountReportResponseBody != null) {
                builderNewBuilder.mark_msg_unread_count_report = MarkMsgUnreadCountReportResponseBody.ADAPTER.redact(markMsgUnreadCountReportResponseBody);
            }
            MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody = builderNewBuilder.mark_msg_get_unread_count;
            if (markMsgGetUnreadCountResponseBody != null) {
                builderNewBuilder.mark_msg_get_unread_count = MarkMsgGetUnreadCountResponseBody.ADAPTER.redact(markMsgGetUnreadCountResponseBody);
            }
            BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody = builderNewBuilder.batch_unmark_message;
            if (batchUnmarkMessageResponseBody != null) {
                builderNewBuilder.batch_unmark_message = BatchUnmarkMessageResponseBody.ADAPTER.redact(batchUnmarkMessageResponseBody);
            }
            ClientBatchACKResponseBody clientBatchACKResponseBody = builderNewBuilder.client_batch_ack_body;
            if (clientBatchACKResponseBody != null) {
                builderNewBuilder.client_batch_ack_body = ClientBatchACKResponseBody.ADAPTER.redact(clientBatchACKResponseBody);
            }
            JoinVoipResponseBody joinVoipResponseBody = builderNewBuilder.join_voip_body;
            if (joinVoipResponseBody != null) {
                builderNewBuilder.join_voip_body = JoinVoipResponseBody.ADAPTER.redact(joinVoipResponseBody);
            }
            AudioRecognitionResponseBody audioRecognitionResponseBody = builderNewBuilder.audio_recognition_body;
            if (audioRecognitionResponseBody != null) {
                builderNewBuilder.audio_recognition_body = AudioRecognitionResponseBody.ADAPTER.redact(audioRecognitionResponseBody);
            }
            GlobalMessageSearchResponseBody globalMessageSearchResponseBody = builderNewBuilder.global_message_search_body;
            if (globalMessageSearchResponseBody != null) {
                builderNewBuilder.global_message_search_body = GlobalMessageSearchResponseBody.ADAPTER.redact(globalMessageSearchResponseBody);
            }
            ConversationCoreSearchResponseBody conversationCoreSearchResponseBody = builderNewBuilder.conversation_core_search_body;
            if (conversationCoreSearchResponseBody != null) {
                builderNewBuilder.conversation_core_search_body = ConversationCoreSearchResponseBody.ADAPTER.redact(conversationCoreSearchResponseBody);
            }
            ConversationMessageSearchResponseBody conversationMessageSearchResponseBody = builderNewBuilder.conversation_message_search_body;
            if (conversationMessageSearchResponseBody != null) {
                builderNewBuilder.conversation_message_search_body = ConversationMessageSearchResponseBody.ADAPTER.redact(conversationMessageSearchResponseBody);
            }
            ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody = builderNewBuilder.conversation_message_pre_view_body;
            if (conversationMessagePreViewResponseBody != null) {
                builderNewBuilder.conversation_message_pre_view_body = ConversationMessagePreViewResponseBody.ADAPTER.redact(conversationMessagePreViewResponseBody);
            }
            IsConvsMemberResponseBody isConvsMemberResponseBody = builderNewBuilder.is_convs_member_body;
            if (isConvsMemberResponseBody != null) {
                builderNewBuilder.is_convs_member_body = IsConvsMemberResponseBody.ADAPTER.redact(isConvsMemberResponseBody);
            }
            MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody = builderNewBuilder.multi_ack_conversation_apply_body;
            if (multiAckConversationApplyResponseBody != null) {
                builderNewBuilder.multi_ack_conversation_apply_body = MultiAckConversationApplyResponseBody.ADAPTER.redact(multiAckConversationApplyResponseBody);
            }
            GetTagMetaInfoResponseBody getTagMetaInfoResponseBody = builderNewBuilder.get_tag_meta_info_body;
            if (getTagMetaInfoResponseBody != null) {
                builderNewBuilder.get_tag_meta_info_body = GetTagMetaInfoResponseBody.ADAPTER.redact(getTagMetaInfoResponseBody);
            }
            SetConversationTagResponseBody setConversationTagResponseBody = builderNewBuilder.set_conversation_tag_body;
            if (setConversationTagResponseBody != null) {
                builderNewBuilder.set_conversation_tag_body = SetConversationTagResponseBody.ADAPTER.redact(setConversationTagResponseBody);
            }
            ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody = builderNewBuilder.manage_tag_meta_info_body;
            if (manageTagMetaInfoResponseBody != null) {
                builderNewBuilder.manage_tag_meta_info_body = ManageTagMetaInfoResponseBody.ADAPTER.redact(manageTagMetaInfoResponseBody);
            }
            GetConversationsByTagResponseBody getConversationsByTagResponseBody = builderNewBuilder.get_conversations_by_tag_body;
            if (getConversationsByTagResponseBody != null) {
                builderNewBuilder.get_conversations_by_tag_body = GetConversationsByTagResponseBody.ADAPTER.redact(getConversationsByTagResponseBody);
            }
            MessageByInitResponseBody messageByInitResponseBody2 = builderNewBuilder.thread_message_by_init;
            if (messageByInitResponseBody2 != null) {
                builderNewBuilder.thread_message_by_init = MessageByInitResponseBody.ADAPTER.redact(messageByInitResponseBody2);
            }
            UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody = builderNewBuilder.update_thread_subscribe_status;
            if (updateThreadSubscribeStatusResponseBody != null) {
                builderNewBuilder.update_thread_subscribe_status = UpdateThreadSubscribeStatusResponseBody.ADAPTER.redact(updateThreadSubscribeStatusResponseBody);
            }
            GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody = builderNewBuilder.get_cmd_message_range_body;
            if (getCmdMessageRangeResponseBody != null) {
                builderNewBuilder.get_cmd_message_range_body = GetCmdMessageRangeResponseBody.ADAPTER.redact(getCmdMessageRangeResponseBody);
            }
            GetGroupManagerInfoResponseBody getGroupManagerInfoResponseBody = builderNewBuilder.get_group_manager_info;
            if (getGroupManagerInfoResponseBody != null) {
                builderNewBuilder.get_group_manager_info = GetGroupManagerInfoResponseBody.ADAPTER.redact(getGroupManagerInfoResponseBody);
            }
            UpdateGroupResponseBody updateGroupResponseBody = builderNewBuilder.update_group_info;
            if (updateGroupResponseBody != null) {
                builderNewBuilder.update_group_info = UpdateGroupResponseBody.ADAPTER.redact(updateGroupResponseBody);
            }
            GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody = builderNewBuilder.get_conversations_checkinfo_v2;
            if (getConversationsCheckInfoV2RespBody != null) {
                builderNewBuilder.get_conversations_checkinfo_v2 = GetConversationsCheckInfoV2RespBody.ADAPTER.redact(getConversationsCheckInfoV2RespBody);
            }
            GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody = builderNewBuilder.get_recent_stranger_message;
            if (getRecentStrangerMessageRespBody != null) {
                builderNewBuilder.get_recent_stranger_message = GetRecentStrangerMessageRespBody.ADAPTER.redact(getRecentStrangerMessageRespBody);
            }
            GetUserMessageResponseBody getUserMessageResponseBody = builderNewBuilder.get_user_message;
            if (getUserMessageResponseBody != null) {
                builderNewBuilder.get_user_message = GetUserMessageResponseBody.ADAPTER.redact(getUserMessageResponseBody);
            }
            BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody = builderNewBuilder.batch_get_user_convlist_readindex;
            if (batchGetUserConvListReadIndexResponseBody != null) {
                builderNewBuilder.batch_get_user_convlist_readindex = BatchGetUserConvListReadIndexResponseBody.ADAPTER.redact(batchGetUserConvListReadIndexResponseBody);
            }
            GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody = builderNewBuilder.conversation_specified_message_list_body;
            if (getConversationSpecifiedMessageListResponseBody != null) {
                builderNewBuilder.conversation_specified_message_list_body = GetConversationSpecifiedMessageListResponseBody.ADAPTER.redact(getConversationSpecifiedMessageListResponseBody);
            }
            GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody = builderNewBuilder.get_conversation_core_info_ext_body;
            if (getConversationCoreInfoExtResponseBody != null) {
                builderNewBuilder.get_conversation_core_info_ext_body = GetConversationCoreInfoExtResponseBody.ADAPTER.redact(getConversationCoreInfoExtResponseBody);
            }
            GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody = builderNewBuilder.get_conversation_setting_info_ext_body;
            if (getConversationSettingInfoExtResponseBody != null) {
                builderNewBuilder.get_conversation_setting_info_ext_body = GetConversationSettingInfoExtResponseBody.ADAPTER.redact(getConversationSettingInfoExtResponseBody);
            }
            ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody = builderNewBuilder.report_conversation_core_info_ext_body;
            if (reportConversationCoreInfoExtResponseBody != null) {
                builderNewBuilder.report_conversation_core_info_ext_body = ReportConversationCoreInfoExtResponseBody.ADAPTER.redact(reportConversationCoreInfoExtResponseBody);
            }
            ReportConversationSettingInfoExtResponseBody reportConversationSettingInfoExtResponseBody = builderNewBuilder.report_conversation_setting_info_ext_body;
            if (reportConversationSettingInfoExtResponseBody != null) {
                builderNewBuilder.report_conversation_setting_info_ext_body = ReportConversationSettingInfoExtResponseBody.ADAPTER.redact(reportConversationSettingInfoExtResponseBody);
            }
            GetConversationMemberListResponseBody getConversationMemberListResponseBody = builderNewBuilder.get_conversation_member_list_body;
            if (getConversationMemberListResponseBody != null) {
                builderNewBuilder.get_conversation_member_list_body = GetConversationMemberListResponseBody.ADAPTER.redact(getConversationMemberListResponseBody);
            }
            BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody = builderNewBuilder.batch_get_conversation_member_list_body;
            if (batchGetConversationMemberListResponseBody != null) {
                builderNewBuilder.batch_get_conversation_member_list_body = BatchGetConversationMemberListResponseBody.ADAPTER.redact(batchGetConversationMemberListResponseBody);
            }
            GetRecentCmdConvResponseBody getRecentCmdConvResponseBody = builderNewBuilder.get_recent_cmd_conv;
            if (getRecentCmdConvResponseBody != null) {
                builderNewBuilder.get_recent_cmd_conv = GetRecentCmdConvResponseBody.ADAPTER.redact(getRecentCmdConvResponseBody);
            }
            GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody = builderNewBuilder.get_total_unread_count_body;
            if (getTotalUnreadCountResponseBody != null) {
                builderNewBuilder.get_total_unread_count_body = GetTotalUnreadCountResponseBody.ADAPTER.redact(getTotalUnreadCountResponseBody);
            }
            ConversationPingResponseBody conversationPingResponseBody = builderNewBuilder.conversation_ping;
            if (conversationPingResponseBody != null) {
                builderNewBuilder.conversation_ping = ConversationPingResponseBody.ADAPTER.redact(conversationPingResponseBody);
            }
            ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody = builderNewBuilder.conversation_get_block_member_list;
            if (conversationGetBlockMemberListResponseBody != null) {
                builderNewBuilder.conversation_get_block_member_list = ConversationGetBlockMemberListResponseBody.ADAPTER.redact(conversationGetBlockMemberListResponseBody);
            }
            ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody = builderNewBuilder.conversation_online_participants;
            if (conversationOnlineParticipantsResponseBody != null) {
                builderNewBuilder.conversation_online_participants = ConversationOnlineParticipantsResponseBody.ADAPTER.redact(conversationOnlineParticipantsResponseBody);
            }
            GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody = builderNewBuilder.get_block_conversation_white_member_list_response_body;
            if (getBlockConversationWhiteMemberListResponseBody != null) {
                builderNewBuilder.get_block_conversation_white_member_list_response_body = GetBlockConversationWhiteMemberListResponseBody.ADAPTER.redact(getBlockConversationWhiteMemberListResponseBody);
            }
            BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody = builderNewBuilder.batch_update_block_conversation_white_member_list_response_body;
            if (batchUpdateBlockConversationWhiteMemberListResponseBody != null) {
                builderNewBuilder.batch_update_block_conversation_white_member_list_response_body = BatchUpdateBlockConversationWhiteMemberListResponseBody.ADAPTER.redact(batchUpdateBlockConversationWhiteMemberListResponseBody);
            }
            GetOpenConvsResponseBody getOpenConvsResponseBody = builderNewBuilder.get_open_convs_body;
            if (getOpenConvsResponseBody != null) {
                builderNewBuilder.get_open_convs_body = GetOpenConvsResponseBody.ADAPTER.redact(getOpenConvsResponseBody);
            }
            GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody = builderNewBuilder.get_messages_by_user_with_open_convs_body;
            if (getMessagesByUserWithOpenConvsResponseBody != null) {
                builderNewBuilder.get_messages_by_user_with_open_convs_body = GetMessagesByUserWithOpenConvsResponseBody.ADAPTER.redact(getMessagesByUserWithOpenConvsResponseBody);
            }
            GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody = builderNewBuilder.get_user_message_with_open_convs_body;
            if (getUserMessageWithOpenConvsResponseBody != null) {
                builderNewBuilder.get_user_message_with_open_convs_body = GetUserMessageWithOpenConvsResponseBody.ADAPTER.redact(getUserMessageWithOpenConvsResponseBody);
            }
            GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody = builderNewBuilder.get_user_conversations_by_tag_body;
            if (getUserConversationsByTagResponseBody != null) {
                builderNewBuilder.get_user_conversations_by_tag_body = GetUserConversationsByTagResponseBody.ADAPTER.redact(getUserConversationsByTagResponseBody);
            }
            SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody = builderNewBuilder.set_user_all_conversations_settings_body;
            if (setUserAllConversationsSettingsResponseBody != null) {
                builderNewBuilder.set_user_all_conversations_settings_body = SetUserAllConversationsSettingsResponseBody.ADAPTER.redact(setUserAllConversationsSettingsResponseBody);
            }
            BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody = builderNewBuilder.conversation_online_count_response_body;
            if (batchGetConversationOnlineCountResponseBody != null) {
                builderNewBuilder.conversation_online_count_response_body = BatchGetConversationOnlineCountResponseBody.ADAPTER.redact(batchGetConversationOnlineCountResponseBody);
            }
            GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody = builderNewBuilder.member_info_response_body;
            if (getMassConversationMemberInfoResponseBody != null) {
                builderNewBuilder.member_info_response_body = GetMassConversationMemberInfoResponseBody.ADAPTER.redact(getMassConversationMemberInfoResponseBody);
            }
            BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody = builderNewBuilder.batch_account_response_body;
            if (batchGetAccountInfoByUserIdResponseBody != null) {
                builderNewBuilder.batch_account_response_body = BatchGetAccountInfoByUserIdResponseBody.ADAPTER.redact(batchGetAccountInfoByUserIdResponseBody);
            }
            CancelAccountResponseBody cancelAccountResponseBody = builderNewBuilder.cancel_account_response_body;
            if (cancelAccountResponseBody != null) {
                builderNewBuilder.cancel_account_response_body = CancelAccountResponseBody.ADAPTER.redact(cancelAccountResponseBody);
            }
            CheckTokenResponseBody checkTokenResponseBody = builderNewBuilder.check_token_response_body;
            if (checkTokenResponseBody != null) {
                builderNewBuilder.check_token_response_body = CheckTokenResponseBody.ADAPTER.redact(checkTokenResponseBody);
            }
            MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody = builderNewBuilder.mark_friend_apply_read_response_body;
            if (markFriendApplyReadResponseBody != null) {
                builderNewBuilder.mark_friend_apply_read_response_body = MarkFriendApplyReadResponseBody.ADAPTER.redact(markFriendApplyReadResponseBody);
            }
            FriendInitResponseBody friendInitResponseBody = builderNewBuilder.friend_init_response_body;
            if (friendInitResponseBody != null) {
                builderNewBuilder.friend_init_response_body = FriendInitResponseBody.ADAPTER.redact(friendInitResponseBody);
            }
            ListCommandMessageResponseBody listCommandMessageResponseBody = builderNewBuilder.list_command_message_response_body;
            if (listCommandMessageResponseBody != null) {
                builderNewBuilder.list_command_message_response_body = ListCommandMessageResponseBody.ADAPTER.redact(listCommandMessageResponseBody);
            }
            UpdateFriendApplyResponseBody updateFriendApplyResponseBody = builderNewBuilder.update_friend_apply_response_body;
            if (updateFriendApplyResponseBody != null) {
                builderNewBuilder.update_friend_apply_response_body = UpdateFriendApplyResponseBody.ADAPTER.redact(updateFriendApplyResponseBody);
            }
            UpdateFriendResponseBody updateFriendResponseBody = builderNewBuilder.update_friend_response_body;
            if (updateFriendResponseBody != null) {
                builderNewBuilder.update_friend_response_body = UpdateFriendResponseBody.ADAPTER.redact(updateFriendResponseBody);
            }
            MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody = builderNewBuilder.mass_message_without_command_response_body;
            if (massConversationMessageWithoutCommandResponseBody != null) {
                builderNewBuilder.mass_message_without_command_response_body = MassConversationMessageWithoutCommandResponseBody.ADAPTER.redact(massConversationMessageWithoutCommandResponseBody);
            }
            AddUserToBlackResponseBody addUserToBlackResponseBody = builderNewBuilder.add_user_to_black_response_body;
            if (addUserToBlackResponseBody != null) {
                builderNewBuilder.add_user_to_black_response_body = AddUserToBlackResponseBody.ADAPTER.redact(addUserToBlackResponseBody);
            }
            RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody = builderNewBuilder.remove_user_from_black_response_body;
            if (removeUserFromBlackResponseBody != null) {
                builderNewBuilder.remove_user_from_black_response_body = RemoveUserFromBlackResponseBody.ADAPTER.redact(removeUserFromBlackResponseBody);
            }
            UserIsInMyBlackResponseBody userIsInMyBlackResponseBody = builderNewBuilder.user_is_in_my_black_response_body;
            if (userIsInMyBlackResponseBody != null) {
                builderNewBuilder.user_is_in_my_black_response_body = UserIsInMyBlackResponseBody.ADAPTER.redact(userIsInMyBlackResponseBody);
            }
            UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody = builderNewBuilder.update_black_user_state_response_body;
            if (updateBlackUserStateResponseBody != null) {
                builderNewBuilder.update_black_user_state_response_body = UpdateBlackUserStateResponseBody.ADAPTER.redact(updateBlackUserStateResponseBody);
            }
            GetBlackListResponseBody getBlackListResponseBody = builderNewBuilder.get_black_list_response_body;
            if (getBlackListResponseBody != null) {
                builderNewBuilder.get_black_list_response_body = GetBlackListResponseBody.ADAPTER.redact(getBlackListResponseBody);
            }
            SetUserProfileResponseBody setUserProfileResponseBody = builderNewBuilder.set_user_profile_response_body;
            if (setUserProfileResponseBody != null) {
                builderNewBuilder.set_user_profile_response_body = SetUserProfileResponseBody.ADAPTER.redact(setUserProfileResponseBody);
            }
            MarkConversationResponseBody markConversationResponseBody = builderNewBuilder.mark_conversation_response_body;
            if (markConversationResponseBody != null) {
                builderNewBuilder.mark_conversation_response_body = MarkConversationResponseBody.ADAPTER.redact(markConversationResponseBody);
            }
            GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody = builderNewBuilder.get_conversation_mark_type_response_body;
            if (getConversationMarkTypeResponseBody != null) {
                builderNewBuilder.get_conversation_mark_type_response_body = GetConversationMarkTypeResponseBody.ADAPTER.redact(getConversationMarkTypeResponseBody);
            }
            MarkMessageReadResponseBody markMessageReadResponseBody = builderNewBuilder.mark_message_read_response_body;
            if (markMessageReadResponseBody != null) {
                builderNewBuilder.mark_message_read_response_body = MarkMessageReadResponseBody.ADAPTER.redact(markMessageReadResponseBody);
            }
            GetMessageReadResponseBody getMessageReadResponseBody = builderNewBuilder.get_message_read_response_body;
            if (getMessageReadResponseBody != null) {
                builderNewBuilder.get_message_read_response_body = GetMessageReadResponseBody.ADAPTER.redact(getMessageReadResponseBody);
            }
            MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody = builderNewBuilder.mark_conversation_message_read;
            if (markConversationMessageReadResponseBody != null) {
                builderNewBuilder.mark_conversation_message_read = MarkConversationMessageReadResponseBody.ADAPTER.redact(markConversationMessageReadResponseBody);
            }
            ClearConversationMessageResponseBody clearConversationMessageResponseBody = builderNewBuilder.clear_conversation_message_response_body;
            if (clearConversationMessageResponseBody != null) {
                builderNewBuilder.clear_conversation_message_response_body = ClearConversationMessageResponseBody.ADAPTER.redact(clearConversationMessageResponseBody);
            }
            GetAllRobotsResponseBody getAllRobotsResponseBody = builderNewBuilder.get_all_robots_response_body;
            if (getAllRobotsResponseBody != null) {
                builderNewBuilder.get_all_robots_response_body = GetAllRobotsResponseBody.ADAPTER.redact(getAllRobotsResponseBody);
            }
            MarkNewChatResponseBody markNewChatResponseBody = builderNewBuilder.mark_new_chat_response_body;
            if (markNewChatResponseBody != null) {
                builderNewBuilder.mark_new_chat_response_body = MarkNewChatResponseBody.ADAPTER.redact(markNewChatResponseBody);
            }
            GetCSBUserMessageResponseBody getCSBUserMessageResponseBody = builderNewBuilder.get_csb_user_message_body;
            if (getCSBUserMessageResponseBody != null) {
                builderNewBuilder.get_csb_user_message_body = GetCSBUserMessageResponseBody.ADAPTER.redact(getCSBUserMessageResponseBody);
            }
            GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody = builderNewBuilder.get_csb_user_message_by_init;
            if (getCSBMessageByInitResponseBody != null) {
                builderNewBuilder.get_csb_user_message_by_init = GetCSBMessageByInitResponseBody.ADAPTER.redact(getCSBMessageByInitResponseBody);
            }
            GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody = builderNewBuilder.get_csb_conv_info_body;
            if (getCSBConversationInfoResponseBody != null) {
                builderNewBuilder.get_csb_conv_info_body = GetCSBConversationInfoResponseBody.ADAPTER.redact(getCSBConversationInfoResponseBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        public ProtoAdapter_ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ResponseBody responseBody) {
            int iEncodedSizeWithTag = SendMessageResponseBody.ADAPTER.encodedSizeWithTag(100, responseBody.send_message_body) + MessagesPerUserResponseBody.ADAPTER.encodedSizeWithTag(CameraPositionSearchWaitTime.DEFAULT, responseBody.messages_per_user_body) + MessagesPerUserInitV2ResponseBody.ADAPTER.encodedSizeWithTag(203, responseBody.messages_per_user_init_v2_body) + CheckMessagesPerUserResponseBody.ADAPTER.encodedSizeWithTag(210, responseBody.check_messages_per_user_body) + GetMessageByIdResponseBody.ADAPTER.encodedSizeWithTag(211, responseBody.get_message_by_id_body) + GetMessagesByIdListResponseBody.ADAPTER.encodedSizeWithTag(212, responseBody.get_messages_by_id_list_body) + MessagesInConversationResponseBody.ADAPTER.encodedSizeWithTag(301, responseBody.messages_in_conversation_body) + GetMessagesCheckInfoInConversationResponseBody.ADAPTER.encodedSizeWithTag(302, responseBody.get_messages_checkinfo_in_conversation_body) + GetConversationMessagesByTimeResponseBody.ADAPTER.encodedSizeWithTag(310, responseBody.get_conversation_messages_by_time_body) + SendUserActionResponseBody.ADAPTER.encodedSizeWithTag(410, responseBody.send_user_action_body) + NewMessageNotify.ADAPTER.encodedSizeWithTag(LivePhotoEditExperiments.DEFAULT, responseBody.has_new_message_notify) + MarkConversationReadNotify.ADAPTER.encodedSizeWithTag(501, responseBody.mark_conversation_read_notify) + StrangerNewMessageNotify.ADAPTER.encodedSizeWithTag(503, responseBody.stranger_has_new_message_notify) + NewP2PMessageNotify.ADAPTER.encodedSizeWithTag(BuildConfig.VERSION_CODE, responseBody.has_new_p2p_message_notify) + NewFriendMessageNotify.ADAPTER.encodedSizeWithTag(507, responseBody.new_friend_message_notify) + NewCSBMessageNotify.ADAPTER.encodedSizeWithTag(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, responseBody.has_new_csb_message_notify) + NewMassChatMessageNotify.ADAPTER.encodedSizeWithTag(550, responseBody.has_new_mass_chat_message_notify) + GetConversationsCheckInfoResponseBody.ADAPTER.encodedSizeWithTag(615, responseBody.get_conversations_checkinfo_body) + CreateSubConversationResponseBody.ADAPTER.encodedSizeWithTag(616, responseBody.create_sub_conversation_body) + GetSubConversationResponseBody.ADAPTER.encodedSizeWithTag(617, responseBody.get_sub_conversation_body) + GetSubConversationListResponseBody.ADAPTER.encodedSizeWithTag(618, responseBody.get_sub_conversation_list_body) + BatchDeleteConversationResponseBody.ADAPTER.encodedSizeWithTag(619, responseBody.batch_delete_conversation_body) + ClearConversationMessageV2ResponseBody.ADAPTER.encodedSizeWithTag(620, responseBody.clear_conversation_message_v2_body) + LoadDeletedConversationResponseBody.ADAPTER.encodedSizeWithTag(621, responseBody.load_deleted_conversation_body) + ClearDeletedConversationResponseBody.ADAPTER.encodedSizeWithTag(622, responseBody.clear_deleted_conversation_body) + RestoreDeletedConversationResponseBody.ADAPTER.encodedSizeWithTag(623, responseBody.restore_deleted_conversation_body) + GetConversationInfoV2ResponseBody.ADAPTER.encodedSizeWithTag(608, responseBody.get_conversation_info_v2_body) + CreateConversationV2ResponseBody.ADAPTER.encodedSizeWithTag(609, responseBody.create_conversation_v2_body) + GetConversationInfoListV2ResponseBody.ADAPTER.encodedSizeWithTag(610, responseBody.get_conversation_info_list_v2_body) + GetConversationInfoListByFavoriteV2ResponseBody.ADAPTER.encodedSizeWithTag(611, responseBody.get_conversation_info_list_by_favorite_v2_body) + GetConversationInfoListByTopV2ResponseBody.ADAPTER.encodedSizeWithTag(612, responseBody.get_conversation_info_list_by_top_v2_body) + ConversationParticipantsListResponseBody.ADAPTER.encodedSizeWithTag(605, responseBody.conversation_participants_body) + ConversationAddParticipantsResponseBody.ADAPTER.encodedSizeWithTag(650, responseBody.conversation_add_participants_body) + ConversationRemoveParticipantsResponseBody.ADAPTER.encodedSizeWithTag(651, responseBody.conversation_remove_participants_body) + UpdateConversationParticipantResponseBody.ADAPTER.encodedSizeWithTag(655, responseBody.update_conversation_participant_body) + BatchUpdateConversationParticipantResponseBody.ADAPTER.encodedSizeWithTag(656, responseBody.batch_update_conversation_participant_body) + ConversationAddBotsResponseBody.ADAPTER.encodedSizeWithTag(670, responseBody.conversation_add_bots_body) + ConversationRemoveBotsResponseBody.ADAPTER.encodedSizeWithTag(671, responseBody.conversation_remove_bots_body) + ConversationUpdateBotResponseBody.ADAPTER.encodedSizeWithTag(672, responseBody.conversation_update_bot_body) + RecallMessageResponseBody.ADAPTER.encodedSizeWithTag(702, responseBody.recall_message_body) + ModifyMessagePropertyResponseBody.ADAPTER.encodedSizeWithTag(705, responseBody.modify_message_property_body) + SetConversationCoreInfoResponseBody.ADAPTER.encodedSizeWithTag(902, responseBody.set_conversation_core_info_body) + UpsertConversationCoreExtInfoResponseBody.ADAPTER.encodedSizeWithTag(904, responseBody.upsert_conversation_core_ext_info_body) + SetConversationSettingInfoResponseBody.ADAPTER.encodedSizeWithTag(921, responseBody.set_conversation_setting_info_body) + UpsertConversationSettingExtInfoResponseBody.ADAPTER.encodedSizeWithTag(922, responseBody.upsert_conversation_setting_ext_info_body) + BatchUpsertConversationSettingExtInfoResponseBody.ADAPTER.encodedSizeWithTag(924, responseBody.batch_upsert_conversation_setting_ext_info_body) + GetStrangerConversationListResponseBody.ADAPTER.encodedSizeWithTag(1000, responseBody.get_stranger_conversation_body) + GetStrangerMessagesResponseBody.ADAPTER.encodedSizeWithTag(1001, responseBody.get_stranger_messages_body) + BatchDeleteStrangerConversationResponseBody.ADAPTER.encodedSizeWithTag(1009, responseBody.batch_delete_stranger_conversation_body) + GetConversationParticipantsReadIndexV3ResponseBody.ADAPTER.encodedSizeWithTag(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, responseBody.participants_read_index_body) + GetConversationParticipantsMinIndexV3ResponseBody.ADAPTER.encodedSizeWithTag(2001, responseBody.participants_min_index_body) + GetUploadTokenResponseBody.ADAPTER.encodedSizeWithTag(2003, responseBody.get_upload_token_body) + GetMediaUrlsResponseBody.ADAPTER.encodedSizeWithTag(2004, responseBody.get_media_urls_body) + GetTicketResponseBody.ADAPTER.encodedSizeWithTag(2005, responseBody.get_ticket_body) + GetUserConversationListResponseBody.ADAPTER.encodedSizeWithTag(2006, responseBody.get_conversation_list_body) + BroadcastSendMessageResponseBody.ADAPTER.encodedSizeWithTag(2007, responseBody.broadcast_send_message_body) + BroadcastRecvMessageResponseBody.ADAPTER.encodedSizeWithTag(2008, responseBody.broadcast_recv_message_body) + BroadcastUserCounterResponseBody.ADAPTER.encodedSizeWithTag(2009, responseBody.broadcast_user_counter_body) + CreateVoipResponseBody.ADAPTER.encodedSizeWithTag(2011, responseBody.create_voip_body) + CallVoipResponseBody.ADAPTER.encodedSizeWithTag(2012, responseBody.call_voip_body) + UpdateVoipResponseBody.ADAPTER.encodedSizeWithTag(2013, responseBody.update_voip_body) + ProfileGetInfoResponseBody.ADAPTER.encodedSizeWithTag(2015, responseBody.profile_get_info) + ReportClientMetricsResponseBody.ADAPTER.encodedSizeWithTag(2016, responseBody.report_client_metrics_body) + GetConfigsResponseBody.ADAPTER.encodedSizeWithTag(2017, responseBody.get_configs_body) + BlockMembersResponseBody.ADAPTER.encodedSizeWithTag(2019, responseBody.block_members_body) + BlockConversationResponseBody.ADAPTER.encodedSizeWithTag(2020, responseBody.block_conversation_body) + ModifyMessageExtResponseBody.ADAPTER.encodedSizeWithTag(2021, responseBody.modify_message_ext_body) + GetConversationAuditSwitchResponseBody.ADAPTER.encodedSizeWithTag(2022, responseBody.get_conversation_audit_switch_body) + UpdateConversationAuditSwitchResponseBody.ADAPTER.encodedSizeWithTag(2023, responseBody.update_conversation_audit_switch_body) + SendConversationApplyResponseBody.ADAPTER.encodedSizeWithTag(2024, responseBody.send_conversation_apply_body) + AckConversationApplyResponseBody.ADAPTER.encodedSizeWithTag(2025, responseBody.ack_conversation_apply_body) + GetConversationAuditListResponseBody.ADAPTER.encodedSizeWithTag(2027, responseBody.get_conversation_audit_list_body) + GetConversationAuditUnreadResponseBody.ADAPTER.encodedSizeWithTag(2028, responseBody.get_conversation_audit_unread_body) + ClearConversationAuditUnreadResponseBody.ADAPTER.encodedSizeWithTag(2029, responseBody.clear_conversation_audit_unread_body) + GetBlockListResponseBody.ADAPTER.encodedSizeWithTag(2032, responseBody.get_blocklist_body) + SetBlocklistResponseBody.ADAPTER.encodedSizeWithTag(2033, responseBody.set_blocklist_body) + CheckInBlockListResponseBody.ADAPTER.encodedSizeWithTag(2034, responseBody.check_in_blocklist_body) + GetMessageInfoByIndexV2ResponseBody.ADAPTER.encodedSizeWithTag(2035, responseBody.get_message_info_by_index_v2_body) + MarkMessageResponseBody.ADAPTER.encodedSizeWithTag(2036, responseBody.mark_message_body) + PullMarkMessageResponseBody.ADAPTER.encodedSizeWithTag(2037, responseBody.pull_mark_message_body) + BatchGetConversationParticipantsReadIndexResponseBody.ADAPTER.encodedSizeWithTag(2038, responseBody.batch_get_conversation_participants_readindex) + GetRecentMessageRespBody.ADAPTER.encodedSizeWithTag(2039, responseBody.get_recent_message_body) + GetCmdMessageRespBody.ADAPTER.encodedSizeWithTag(2040, responseBody.get_cmd_message_body) + GetMessageInfoByIndexV2RangeResponseBody.ADAPTER.encodedSizeWithTag(2041, responseBody.get_message_info_by_index_v2_range_body) + BatchGetConversationAuditUnreadResponseBody.ADAPTER.encodedSizeWithTag(2042, responseBody.batch_get_conversation_audit_unread_body);
            ProtoAdapter<MessageByInitResponseBody> protoAdapter = MessageByInitResponseBody.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2043, responseBody.message_by_init) + PreviewerMessagesInConversationResponseBody.ADAPTER.encodedSizeWithTag(2044, responseBody.previewer_messages_in_conversation_body) + PreviewerGetConversationInfoListResponseBody.ADAPTER.encodedSizeWithTag(2045, responseBody.previewer_get_conversation_info_list_body) + SendFriendApplyResponseBody.ADAPTER.encodedSizeWithTag(2046, responseBody.send_friend_apply_body) + GetFriendApplyListResponseBody.ADAPTER.encodedSizeWithTag(2047, responseBody.get_friend_apply_list_body) + GetFriendReceiveApplyListResponseBody.ADAPTER.encodedSizeWithTag(2048, responseBody.get_friend_receive_apply_list_body) + ReplyFriendApplyResponseBody.ADAPTER.encodedSizeWithTag(2049, responseBody.reply_friend_apply_body) + GetFriendListResponseBody.ADAPTER.encodedSizeWithTag(2050, responseBody.get_friend_list_body) + DeleteFriendResponseBody.ADAPTER.encodedSizeWithTag(2051, responseBody.delete_friend_body) + ProfileBatchGetInfoResponseBody.ADAPTER.encodedSizeWithTag(2052, responseBody.profile_batch_get_info_body) + ProfileSearchInfoResponseBody.ADAPTER.encodedSizeWithTag(2053, responseBody.profile_search_info_body) + MarkMsgUnreadCountReportResponseBody.ADAPTER.encodedSizeWithTag(2054, responseBody.mark_msg_unread_count_report) + MarkMsgGetUnreadCountResponseBody.ADAPTER.encodedSizeWithTag(2055, responseBody.mark_msg_get_unread_count) + BatchUnmarkMessageResponseBody.ADAPTER.encodedSizeWithTag(2056, responseBody.batch_unmark_message) + ClientBatchACKResponseBody.ADAPTER.encodedSizeWithTag(2057, responseBody.client_batch_ack_body) + JoinVoipResponseBody.ADAPTER.encodedSizeWithTag(2058, responseBody.join_voip_body) + AudioRecognitionResponseBody.ADAPTER.encodedSizeWithTag(2059, responseBody.audio_recognition_body) + GlobalMessageSearchResponseBody.ADAPTER.encodedSizeWithTag(2100, responseBody.global_message_search_body) + ConversationCoreSearchResponseBody.ADAPTER.encodedSizeWithTag(2101, responseBody.conversation_core_search_body) + ConversationMessageSearchResponseBody.ADAPTER.encodedSizeWithTag(2102, responseBody.conversation_message_search_body) + ConversationMessagePreViewResponseBody.ADAPTER.encodedSizeWithTag(2103, responseBody.conversation_message_pre_view_body) + IsConvsMemberResponseBody.ADAPTER.encodedSizeWithTag(2104, responseBody.is_convs_member_body) + MultiAckConversationApplyResponseBody.ADAPTER.encodedSizeWithTag(12055, responseBody.multi_ack_conversation_apply_body) + GetTagMetaInfoResponseBody.ADAPTER.encodedSizeWithTag(2200, responseBody.get_tag_meta_info_body) + SetConversationTagResponseBody.ADAPTER.encodedSizeWithTag(2201, responseBody.set_conversation_tag_body) + ManageTagMetaInfoResponseBody.ADAPTER.encodedSizeWithTag(2202, responseBody.manage_tag_meta_info_body) + GetConversationsByTagResponseBody.ADAPTER.encodedSizeWithTag(2203, responseBody.get_conversations_by_tag_body) + protoAdapter.encodedSizeWithTag(2204, responseBody.thread_message_by_init) + UpdateThreadSubscribeStatusResponseBody.ADAPTER.encodedSizeWithTag(2205, responseBody.update_thread_subscribe_status) + GetCmdMessageRangeResponseBody.ADAPTER.encodedSizeWithTag(12040, responseBody.get_cmd_message_range_body) + GetGroupManagerInfoResponseBody.ADAPTER.encodedSizeWithTag(12044, responseBody.get_group_manager_info) + UpdateGroupResponseBody.ADAPTER.encodedSizeWithTag(12045, responseBody.update_group_info) + GetConversationsCheckInfoV2RespBody.ADAPTER.encodedSizeWithTag(12046, responseBody.get_conversations_checkinfo_v2) + GetRecentStrangerMessageRespBody.ADAPTER.encodedSizeWithTag(12047, responseBody.get_recent_stranger_message) + GetUserMessageResponseBody.ADAPTER.encodedSizeWithTag(12048, responseBody.get_user_message) + BatchGetUserConvListReadIndexResponseBody.ADAPTER.encodedSizeWithTag(12049, responseBody.batch_get_user_convlist_readindex) + GetConversationSpecifiedMessageListResponseBody.ADAPTER.encodedSizeWithTag(12050, responseBody.conversation_specified_message_list_body) + GetConversationCoreInfoExtResponseBody.ADAPTER.encodedSizeWithTag(12051, responseBody.get_conversation_core_info_ext_body) + GetConversationSettingInfoExtResponseBody.ADAPTER.encodedSizeWithTag(12052, responseBody.get_conversation_setting_info_ext_body) + ReportConversationCoreInfoExtResponseBody.ADAPTER.encodedSizeWithTag(12053, responseBody.report_conversation_core_info_ext_body) + ReportConversationSettingInfoExtResponseBody.ADAPTER.encodedSizeWithTag(12054, responseBody.report_conversation_setting_info_ext_body) + GetConversationMemberListResponseBody.ADAPTER.encodedSizeWithTag(12060, responseBody.get_conversation_member_list_body) + BatchGetConversationMemberListResponseBody.ADAPTER.encodedSizeWithTag(12061, responseBody.batch_get_conversation_member_list_body) + GetRecentCmdConvResponseBody.ADAPTER.encodedSizeWithTag(12062, responseBody.get_recent_cmd_conv) + GetTotalUnreadCountResponseBody.ADAPTER.encodedSizeWithTag(2075, responseBody.get_total_unread_count_body) + ConversationPingResponseBody.ADAPTER.encodedSizeWithTag(20001, responseBody.conversation_ping) + ConversationGetBlockMemberListResponseBody.ADAPTER.encodedSizeWithTag(20004, responseBody.conversation_get_block_member_list) + ConversationOnlineParticipantsResponseBody.ADAPTER.encodedSizeWithTag(20005, responseBody.conversation_online_participants) + GetBlockConversationWhiteMemberListResponseBody.ADAPTER.encodedSizeWithTag(20006, responseBody.get_block_conversation_white_member_list_response_body) + BatchUpdateBlockConversationWhiteMemberListResponseBody.ADAPTER.encodedSizeWithTag(20007, responseBody.batch_update_block_conversation_white_member_list_response_body) + GetOpenConvsResponseBody.ADAPTER.encodedSizeWithTag(16001, responseBody.get_open_convs_body) + GetMessagesByUserWithOpenConvsResponseBody.ADAPTER.encodedSizeWithTag(16002, responseBody.get_messages_by_user_with_open_convs_body) + GetUserMessageWithOpenConvsResponseBody.ADAPTER.encodedSizeWithTag(16003, responseBody.get_user_message_with_open_convs_body) + GetUserConversationsByTagResponseBody.ADAPTER.encodedSizeWithTag(17001, responseBody.get_user_conversations_by_tag_body) + SetUserAllConversationsSettingsResponseBody.ADAPTER.encodedSizeWithTag(17002, responseBody.set_user_all_conversations_settings_body) + BatchGetConversationOnlineCountResponseBody.ADAPTER.encodedSizeWithTag(20008, responseBody.conversation_online_count_response_body) + GetMassConversationMemberInfoResponseBody.ADAPTER.encodedSizeWithTag(20009, responseBody.member_info_response_body) + BatchGetAccountInfoByUserIdResponseBody.ADAPTER.encodedSizeWithTag(20010, responseBody.batch_account_response_body) + CancelAccountResponseBody.ADAPTER.encodedSizeWithTag(20011, responseBody.cancel_account_response_body) + CheckTokenResponseBody.ADAPTER.encodedSizeWithTag(20012, responseBody.check_token_response_body) + MarkFriendApplyReadResponseBody.ADAPTER.encodedSizeWithTag(20013, responseBody.mark_friend_apply_read_response_body) + FriendInitResponseBody.ADAPTER.encodedSizeWithTag(20014, responseBody.friend_init_response_body) + ListCommandMessageResponseBody.ADAPTER.encodedSizeWithTag(20015, responseBody.list_command_message_response_body) + UpdateFriendApplyResponseBody.ADAPTER.encodedSizeWithTag(20016, responseBody.update_friend_apply_response_body) + UpdateFriendResponseBody.ADAPTER.encodedSizeWithTag(20017, responseBody.update_friend_response_body) + MassConversationMessageWithoutCommandResponseBody.ADAPTER.encodedSizeWithTag(20018, responseBody.mass_message_without_command_response_body) + AddUserToBlackResponseBody.ADAPTER.encodedSizeWithTag(20019, responseBody.add_user_to_black_response_body) + RemoveUserFromBlackResponseBody.ADAPTER.encodedSizeWithTag(20020, responseBody.remove_user_from_black_response_body) + UserIsInMyBlackResponseBody.ADAPTER.encodedSizeWithTag(20021, responseBody.user_is_in_my_black_response_body) + UpdateBlackUserStateResponseBody.ADAPTER.encodedSizeWithTag(20022, responseBody.update_black_user_state_response_body) + GetBlackListResponseBody.ADAPTER.encodedSizeWithTag(20023, responseBody.get_black_list_response_body) + SetUserProfileResponseBody.ADAPTER.encodedSizeWithTag(20024, responseBody.set_user_profile_response_body) + MarkConversationResponseBody.ADAPTER.encodedSizeWithTag(20026, responseBody.mark_conversation_response_body) + GetConversationMarkTypeResponseBody.ADAPTER.encodedSizeWithTag(20027, responseBody.get_conversation_mark_type_response_body) + MarkMessageReadResponseBody.ADAPTER.encodedSizeWithTag(20028, responseBody.mark_message_read_response_body) + GetMessageReadResponseBody.ADAPTER.encodedSizeWithTag(20029, responseBody.get_message_read_response_body) + MarkConversationMessageReadResponseBody.ADAPTER.encodedSizeWithTag(20030, responseBody.mark_conversation_message_read) + ClearConversationMessageResponseBody.ADAPTER.encodedSizeWithTag(20031, responseBody.clear_conversation_message_response_body) + GetAllRobotsResponseBody.ADAPTER.encodedSizeWithTag(20032, responseBody.get_all_robots_response_body) + MarkNewChatResponseBody.ADAPTER.encodedSizeWithTag(20033, responseBody.mark_new_chat_response_body) + GetCSBUserMessageResponseBody.ADAPTER.encodedSizeWithTag(3048, responseBody.get_csb_user_message_body) + GetCSBMessageByInitResponseBody.ADAPTER.encodedSizeWithTag(3049, responseBody.get_csb_user_message_by_init) + GetCSBConversationInfoResponseBody.ADAPTER.encodedSizeWithTag(3050, responseBody.get_csb_conv_info_body) + responseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ResponseBody responseBody) {
            SendMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 100, responseBody.send_message_body);
            MessagesPerUserResponseBody.ADAPTER.encodeWithTag(protoWriter, CameraPositionSearchWaitTime.DEFAULT, responseBody.messages_per_user_body);
            MessagesPerUserInitV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 203, responseBody.messages_per_user_init_v2_body);
            CheckMessagesPerUserResponseBody.ADAPTER.encodeWithTag(protoWriter, 210, responseBody.check_messages_per_user_body);
            GetMessageByIdResponseBody.ADAPTER.encodeWithTag(protoWriter, 211, responseBody.get_message_by_id_body);
            GetMessagesByIdListResponseBody.ADAPTER.encodeWithTag(protoWriter, 212, responseBody.get_messages_by_id_list_body);
            MessagesInConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 301, responseBody.messages_in_conversation_body);
            GetMessagesCheckInfoInConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 302, responseBody.get_messages_checkinfo_in_conversation_body);
            GetConversationMessagesByTimeResponseBody.ADAPTER.encodeWithTag(protoWriter, 310, responseBody.get_conversation_messages_by_time_body);
            SendUserActionResponseBody.ADAPTER.encodeWithTag(protoWriter, 410, responseBody.send_user_action_body);
            NewMessageNotify.ADAPTER.encodeWithTag(protoWriter, LivePhotoEditExperiments.DEFAULT, responseBody.has_new_message_notify);
            MarkConversationReadNotify.ADAPTER.encodeWithTag(protoWriter, 501, responseBody.mark_conversation_read_notify);
            StrangerNewMessageNotify.ADAPTER.encodeWithTag(protoWriter, 503, responseBody.stranger_has_new_message_notify);
            NewP2PMessageNotify.ADAPTER.encodeWithTag(protoWriter, BuildConfig.VERSION_CODE, responseBody.has_new_p2p_message_notify);
            NewFriendMessageNotify.ADAPTER.encodeWithTag(protoWriter, 507, responseBody.new_friend_message_notify);
            NewCSBMessageNotify.ADAPTER.encodeWithTag(protoWriter, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, responseBody.has_new_csb_message_notify);
            NewMassChatMessageNotify.ADAPTER.encodeWithTag(protoWriter, 550, responseBody.has_new_mass_chat_message_notify);
            GetConversationsCheckInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 615, responseBody.get_conversations_checkinfo_body);
            CreateSubConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 616, responseBody.create_sub_conversation_body);
            GetSubConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 617, responseBody.get_sub_conversation_body);
            GetSubConversationListResponseBody.ADAPTER.encodeWithTag(protoWriter, 618, responseBody.get_sub_conversation_list_body);
            BatchDeleteConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 619, responseBody.batch_delete_conversation_body);
            ClearConversationMessageV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 620, responseBody.clear_conversation_message_v2_body);
            LoadDeletedConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 621, responseBody.load_deleted_conversation_body);
            ClearDeletedConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 622, responseBody.clear_deleted_conversation_body);
            RestoreDeletedConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 623, responseBody.restore_deleted_conversation_body);
            GetConversationInfoV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 608, responseBody.get_conversation_info_v2_body);
            CreateConversationV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 609, responseBody.create_conversation_v2_body);
            GetConversationInfoListV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 610, responseBody.get_conversation_info_list_v2_body);
            GetConversationInfoListByFavoriteV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 611, responseBody.get_conversation_info_list_by_favorite_v2_body);
            GetConversationInfoListByTopV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 612, responseBody.get_conversation_info_list_by_top_v2_body);
            ConversationParticipantsListResponseBody.ADAPTER.encodeWithTag(protoWriter, 605, responseBody.conversation_participants_body);
            ConversationAddParticipantsResponseBody.ADAPTER.encodeWithTag(protoWriter, 650, responseBody.conversation_add_participants_body);
            ConversationRemoveParticipantsResponseBody.ADAPTER.encodeWithTag(protoWriter, 651, responseBody.conversation_remove_participants_body);
            UpdateConversationParticipantResponseBody.ADAPTER.encodeWithTag(protoWriter, 655, responseBody.update_conversation_participant_body);
            BatchUpdateConversationParticipantResponseBody.ADAPTER.encodeWithTag(protoWriter, 656, responseBody.batch_update_conversation_participant_body);
            ConversationAddBotsResponseBody.ADAPTER.encodeWithTag(protoWriter, 670, responseBody.conversation_add_bots_body);
            ConversationRemoveBotsResponseBody.ADAPTER.encodeWithTag(protoWriter, 671, responseBody.conversation_remove_bots_body);
            ConversationUpdateBotResponseBody.ADAPTER.encodeWithTag(protoWriter, 672, responseBody.conversation_update_bot_body);
            RecallMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 702, responseBody.recall_message_body);
            ModifyMessagePropertyResponseBody.ADAPTER.encodeWithTag(protoWriter, 705, responseBody.modify_message_property_body);
            SetConversationCoreInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 902, responseBody.set_conversation_core_info_body);
            UpsertConversationCoreExtInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 904, responseBody.upsert_conversation_core_ext_info_body);
            SetConversationSettingInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 921, responseBody.set_conversation_setting_info_body);
            UpsertConversationSettingExtInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 922, responseBody.upsert_conversation_setting_ext_info_body);
            BatchUpsertConversationSettingExtInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 924, responseBody.batch_upsert_conversation_setting_ext_info_body);
            GetStrangerConversationListResponseBody.ADAPTER.encodeWithTag(protoWriter, 1000, responseBody.get_stranger_conversation_body);
            GetStrangerMessagesResponseBody.ADAPTER.encodeWithTag(protoWriter, 1001, responseBody.get_stranger_messages_body);
            BatchDeleteStrangerConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 1009, responseBody.batch_delete_stranger_conversation_body);
            GetConversationParticipantsReadIndexV3ResponseBody.ADAPTER.encodeWithTag(protoWriter, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, responseBody.participants_read_index_body);
            GetConversationParticipantsMinIndexV3ResponseBody.ADAPTER.encodeWithTag(protoWriter, 2001, responseBody.participants_min_index_body);
            GetUploadTokenResponseBody.ADAPTER.encodeWithTag(protoWriter, 2003, responseBody.get_upload_token_body);
            GetMediaUrlsResponseBody.ADAPTER.encodeWithTag(protoWriter, 2004, responseBody.get_media_urls_body);
            GetTicketResponseBody.ADAPTER.encodeWithTag(protoWriter, 2005, responseBody.get_ticket_body);
            GetUserConversationListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2006, responseBody.get_conversation_list_body);
            BroadcastSendMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 2007, responseBody.broadcast_send_message_body);
            BroadcastRecvMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 2008, responseBody.broadcast_recv_message_body);
            BroadcastUserCounterResponseBody.ADAPTER.encodeWithTag(protoWriter, 2009, responseBody.broadcast_user_counter_body);
            CreateVoipResponseBody.ADAPTER.encodeWithTag(protoWriter, 2011, responseBody.create_voip_body);
            CallVoipResponseBody.ADAPTER.encodeWithTag(protoWriter, 2012, responseBody.call_voip_body);
            UpdateVoipResponseBody.ADAPTER.encodeWithTag(protoWriter, 2013, responseBody.update_voip_body);
            ProfileGetInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 2015, responseBody.profile_get_info);
            ReportClientMetricsResponseBody.ADAPTER.encodeWithTag(protoWriter, 2016, responseBody.report_client_metrics_body);
            GetConfigsResponseBody.ADAPTER.encodeWithTag(protoWriter, 2017, responseBody.get_configs_body);
            BlockMembersResponseBody.ADAPTER.encodeWithTag(protoWriter, 2019, responseBody.block_members_body);
            BlockConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 2020, responseBody.block_conversation_body);
            ModifyMessageExtResponseBody.ADAPTER.encodeWithTag(protoWriter, 2021, responseBody.modify_message_ext_body);
            GetConversationAuditSwitchResponseBody.ADAPTER.encodeWithTag(protoWriter, 2022, responseBody.get_conversation_audit_switch_body);
            UpdateConversationAuditSwitchResponseBody.ADAPTER.encodeWithTag(protoWriter, 2023, responseBody.update_conversation_audit_switch_body);
            SendConversationApplyResponseBody.ADAPTER.encodeWithTag(protoWriter, 2024, responseBody.send_conversation_apply_body);
            AckConversationApplyResponseBody.ADAPTER.encodeWithTag(protoWriter, 2025, responseBody.ack_conversation_apply_body);
            GetConversationAuditListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2027, responseBody.get_conversation_audit_list_body);
            GetConversationAuditUnreadResponseBody.ADAPTER.encodeWithTag(protoWriter, 2028, responseBody.get_conversation_audit_unread_body);
            ClearConversationAuditUnreadResponseBody.ADAPTER.encodeWithTag(protoWriter, 2029, responseBody.clear_conversation_audit_unread_body);
            GetBlockListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2032, responseBody.get_blocklist_body);
            SetBlocklistResponseBody.ADAPTER.encodeWithTag(protoWriter, 2033, responseBody.set_blocklist_body);
            CheckInBlockListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2034, responseBody.check_in_blocklist_body);
            GetMessageInfoByIndexV2ResponseBody.ADAPTER.encodeWithTag(protoWriter, 2035, responseBody.get_message_info_by_index_v2_body);
            MarkMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 2036, responseBody.mark_message_body);
            PullMarkMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 2037, responseBody.pull_mark_message_body);
            BatchGetConversationParticipantsReadIndexResponseBody.ADAPTER.encodeWithTag(protoWriter, 2038, responseBody.batch_get_conversation_participants_readindex);
            GetRecentMessageRespBody.ADAPTER.encodeWithTag(protoWriter, 2039, responseBody.get_recent_message_body);
            GetCmdMessageRespBody.ADAPTER.encodeWithTag(protoWriter, 2040, responseBody.get_cmd_message_body);
            GetMessageInfoByIndexV2RangeResponseBody.ADAPTER.encodeWithTag(protoWriter, 2041, responseBody.get_message_info_by_index_v2_range_body);
            BatchGetConversationAuditUnreadResponseBody.ADAPTER.encodeWithTag(protoWriter, 2042, responseBody.batch_get_conversation_audit_unread_body);
            ProtoAdapter<MessageByInitResponseBody> protoAdapter = MessageByInitResponseBody.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 2043, responseBody.message_by_init);
            PreviewerMessagesInConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 2044, responseBody.previewer_messages_in_conversation_body);
            PreviewerGetConversationInfoListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2045, responseBody.previewer_get_conversation_info_list_body);
            SendFriendApplyResponseBody.ADAPTER.encodeWithTag(protoWriter, 2046, responseBody.send_friend_apply_body);
            GetFriendApplyListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2047, responseBody.get_friend_apply_list_body);
            GetFriendReceiveApplyListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2048, responseBody.get_friend_receive_apply_list_body);
            ReplyFriendApplyResponseBody.ADAPTER.encodeWithTag(protoWriter, 2049, responseBody.reply_friend_apply_body);
            GetFriendListResponseBody.ADAPTER.encodeWithTag(protoWriter, 2050, responseBody.get_friend_list_body);
            DeleteFriendResponseBody.ADAPTER.encodeWithTag(protoWriter, 2051, responseBody.delete_friend_body);
            ProfileBatchGetInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 2052, responseBody.profile_batch_get_info_body);
            ProfileSearchInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 2053, responseBody.profile_search_info_body);
            MarkMsgUnreadCountReportResponseBody.ADAPTER.encodeWithTag(protoWriter, 2054, responseBody.mark_msg_unread_count_report);
            MarkMsgGetUnreadCountResponseBody.ADAPTER.encodeWithTag(protoWriter, 2055, responseBody.mark_msg_get_unread_count);
            BatchUnmarkMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 2056, responseBody.batch_unmark_message);
            ClientBatchACKResponseBody.ADAPTER.encodeWithTag(protoWriter, 2057, responseBody.client_batch_ack_body);
            JoinVoipResponseBody.ADAPTER.encodeWithTag(protoWriter, 2058, responseBody.join_voip_body);
            AudioRecognitionResponseBody.ADAPTER.encodeWithTag(protoWriter, 2059, responseBody.audio_recognition_body);
            GlobalMessageSearchResponseBody.ADAPTER.encodeWithTag(protoWriter, 2100, responseBody.global_message_search_body);
            ConversationCoreSearchResponseBody.ADAPTER.encodeWithTag(protoWriter, 2101, responseBody.conversation_core_search_body);
            ConversationMessageSearchResponseBody.ADAPTER.encodeWithTag(protoWriter, 2102, responseBody.conversation_message_search_body);
            ConversationMessagePreViewResponseBody.ADAPTER.encodeWithTag(protoWriter, 2103, responseBody.conversation_message_pre_view_body);
            IsConvsMemberResponseBody.ADAPTER.encodeWithTag(protoWriter, 2104, responseBody.is_convs_member_body);
            MultiAckConversationApplyResponseBody.ADAPTER.encodeWithTag(protoWriter, 12055, responseBody.multi_ack_conversation_apply_body);
            GetTagMetaInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 2200, responseBody.get_tag_meta_info_body);
            SetConversationTagResponseBody.ADAPTER.encodeWithTag(protoWriter, 2201, responseBody.set_conversation_tag_body);
            ManageTagMetaInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 2202, responseBody.manage_tag_meta_info_body);
            GetConversationsByTagResponseBody.ADAPTER.encodeWithTag(protoWriter, 2203, responseBody.get_conversations_by_tag_body);
            protoAdapter.encodeWithTag(protoWriter, 2204, responseBody.thread_message_by_init);
            UpdateThreadSubscribeStatusResponseBody.ADAPTER.encodeWithTag(protoWriter, 2205, responseBody.update_thread_subscribe_status);
            GetCmdMessageRangeResponseBody.ADAPTER.encodeWithTag(protoWriter, 12040, responseBody.get_cmd_message_range_body);
            GetGroupManagerInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 12044, responseBody.get_group_manager_info);
            UpdateGroupResponseBody.ADAPTER.encodeWithTag(protoWriter, 12045, responseBody.update_group_info);
            GetConversationsCheckInfoV2RespBody.ADAPTER.encodeWithTag(protoWriter, 12046, responseBody.get_conversations_checkinfo_v2);
            GetRecentStrangerMessageRespBody.ADAPTER.encodeWithTag(protoWriter, 12047, responseBody.get_recent_stranger_message);
            GetUserMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 12048, responseBody.get_user_message);
            BatchGetUserConvListReadIndexResponseBody.ADAPTER.encodeWithTag(protoWriter, 12049, responseBody.batch_get_user_convlist_readindex);
            GetConversationSpecifiedMessageListResponseBody.ADAPTER.encodeWithTag(protoWriter, 12050, responseBody.conversation_specified_message_list_body);
            GetConversationCoreInfoExtResponseBody.ADAPTER.encodeWithTag(protoWriter, 12051, responseBody.get_conversation_core_info_ext_body);
            GetConversationSettingInfoExtResponseBody.ADAPTER.encodeWithTag(protoWriter, 12052, responseBody.get_conversation_setting_info_ext_body);
            ReportConversationCoreInfoExtResponseBody.ADAPTER.encodeWithTag(protoWriter, 12053, responseBody.report_conversation_core_info_ext_body);
            ReportConversationSettingInfoExtResponseBody.ADAPTER.encodeWithTag(protoWriter, 12054, responseBody.report_conversation_setting_info_ext_body);
            GetConversationMemberListResponseBody.ADAPTER.encodeWithTag(protoWriter, 12060, responseBody.get_conversation_member_list_body);
            BatchGetConversationMemberListResponseBody.ADAPTER.encodeWithTag(protoWriter, 12061, responseBody.batch_get_conversation_member_list_body);
            GetRecentCmdConvResponseBody.ADAPTER.encodeWithTag(protoWriter, 12062, responseBody.get_recent_cmd_conv);
            GetTotalUnreadCountResponseBody.ADAPTER.encodeWithTag(protoWriter, 2075, responseBody.get_total_unread_count_body);
            ConversationPingResponseBody.ADAPTER.encodeWithTag(protoWriter, 20001, responseBody.conversation_ping);
            ConversationGetBlockMemberListResponseBody.ADAPTER.encodeWithTag(protoWriter, 20004, responseBody.conversation_get_block_member_list);
            ConversationOnlineParticipantsResponseBody.ADAPTER.encodeWithTag(protoWriter, 20005, responseBody.conversation_online_participants);
            GetBlockConversationWhiteMemberListResponseBody.ADAPTER.encodeWithTag(protoWriter, 20006, responseBody.get_block_conversation_white_member_list_response_body);
            BatchUpdateBlockConversationWhiteMemberListResponseBody.ADAPTER.encodeWithTag(protoWriter, 20007, responseBody.batch_update_block_conversation_white_member_list_response_body);
            GetOpenConvsResponseBody.ADAPTER.encodeWithTag(protoWriter, 16001, responseBody.get_open_convs_body);
            GetMessagesByUserWithOpenConvsResponseBody.ADAPTER.encodeWithTag(protoWriter, 16002, responseBody.get_messages_by_user_with_open_convs_body);
            GetUserMessageWithOpenConvsResponseBody.ADAPTER.encodeWithTag(protoWriter, 16003, responseBody.get_user_message_with_open_convs_body);
            GetUserConversationsByTagResponseBody.ADAPTER.encodeWithTag(protoWriter, 17001, responseBody.get_user_conversations_by_tag_body);
            SetUserAllConversationsSettingsResponseBody.ADAPTER.encodeWithTag(protoWriter, 17002, responseBody.set_user_all_conversations_settings_body);
            BatchGetConversationOnlineCountResponseBody.ADAPTER.encodeWithTag(protoWriter, 20008, responseBody.conversation_online_count_response_body);
            GetMassConversationMemberInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 20009, responseBody.member_info_response_body);
            BatchGetAccountInfoByUserIdResponseBody.ADAPTER.encodeWithTag(protoWriter, 20010, responseBody.batch_account_response_body);
            CancelAccountResponseBody.ADAPTER.encodeWithTag(protoWriter, 20011, responseBody.cancel_account_response_body);
            CheckTokenResponseBody.ADAPTER.encodeWithTag(protoWriter, 20012, responseBody.check_token_response_body);
            MarkFriendApplyReadResponseBody.ADAPTER.encodeWithTag(protoWriter, 20013, responseBody.mark_friend_apply_read_response_body);
            FriendInitResponseBody.ADAPTER.encodeWithTag(protoWriter, 20014, responseBody.friend_init_response_body);
            ListCommandMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 20015, responseBody.list_command_message_response_body);
            UpdateFriendApplyResponseBody.ADAPTER.encodeWithTag(protoWriter, 20016, responseBody.update_friend_apply_response_body);
            UpdateFriendResponseBody.ADAPTER.encodeWithTag(protoWriter, 20017, responseBody.update_friend_response_body);
            MassConversationMessageWithoutCommandResponseBody.ADAPTER.encodeWithTag(protoWriter, 20018, responseBody.mass_message_without_command_response_body);
            AddUserToBlackResponseBody.ADAPTER.encodeWithTag(protoWriter, 20019, responseBody.add_user_to_black_response_body);
            RemoveUserFromBlackResponseBody.ADAPTER.encodeWithTag(protoWriter, 20020, responseBody.remove_user_from_black_response_body);
            UserIsInMyBlackResponseBody.ADAPTER.encodeWithTag(protoWriter, 20021, responseBody.user_is_in_my_black_response_body);
            UpdateBlackUserStateResponseBody.ADAPTER.encodeWithTag(protoWriter, 20022, responseBody.update_black_user_state_response_body);
            GetBlackListResponseBody.ADAPTER.encodeWithTag(protoWriter, 20023, responseBody.get_black_list_response_body);
            SetUserProfileResponseBody.ADAPTER.encodeWithTag(protoWriter, 20024, responseBody.set_user_profile_response_body);
            MarkConversationResponseBody.ADAPTER.encodeWithTag(protoWriter, 20026, responseBody.mark_conversation_response_body);
            GetConversationMarkTypeResponseBody.ADAPTER.encodeWithTag(protoWriter, 20027, responseBody.get_conversation_mark_type_response_body);
            MarkMessageReadResponseBody.ADAPTER.encodeWithTag(protoWriter, 20028, responseBody.mark_message_read_response_body);
            GetMessageReadResponseBody.ADAPTER.encodeWithTag(protoWriter, 20029, responseBody.get_message_read_response_body);
            MarkConversationMessageReadResponseBody.ADAPTER.encodeWithTag(protoWriter, 20030, responseBody.mark_conversation_message_read);
            ClearConversationMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 20031, responseBody.clear_conversation_message_response_body);
            GetAllRobotsResponseBody.ADAPTER.encodeWithTag(protoWriter, 20032, responseBody.get_all_robots_response_body);
            MarkNewChatResponseBody.ADAPTER.encodeWithTag(protoWriter, 20033, responseBody.mark_new_chat_response_body);
            GetCSBUserMessageResponseBody.ADAPTER.encodeWithTag(protoWriter, 3048, responseBody.get_csb_user_message_body);
            GetCSBMessageByInitResponseBody.ADAPTER.encodeWithTag(protoWriter, 3049, responseBody.get_csb_user_message_by_init);
            GetCSBConversationInfoResponseBody.ADAPTER.encodeWithTag(protoWriter, 3050, responseBody.get_csb_conv_info_body);
            protoWriter.writeBytes(responseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ResponseBody, Builder> {
        public AckConversationApplyResponseBody ack_conversation_apply_body;
        public AddUserToBlackResponseBody add_user_to_black_response_body;
        public AudioRecognitionResponseBody audio_recognition_body;
        public BatchGetAccountInfoByUserIdResponseBody batch_account_response_body;
        public BatchDeleteConversationResponseBody batch_delete_conversation_body;
        public BatchDeleteStrangerConversationResponseBody batch_delete_stranger_conversation_body;
        public BatchGetConversationAuditUnreadResponseBody batch_get_conversation_audit_unread_body;
        public BatchGetConversationMemberListResponseBody batch_get_conversation_member_list_body;
        public BatchGetConversationParticipantsReadIndexResponseBody batch_get_conversation_participants_readindex;
        public BatchGetUserConvListReadIndexResponseBody batch_get_user_convlist_readindex;
        public BatchUnmarkMessageResponseBody batch_unmark_message;
        public BatchUpdateBlockConversationWhiteMemberListResponseBody batch_update_block_conversation_white_member_list_response_body;
        public BatchUpdateConversationParticipantResponseBody batch_update_conversation_participant_body;
        public BatchUpsertConversationSettingExtInfoResponseBody batch_upsert_conversation_setting_ext_info_body;
        public BlockConversationResponseBody block_conversation_body;
        public BlockMembersResponseBody block_members_body;
        public BroadcastRecvMessageResponseBody broadcast_recv_message_body;
        public BroadcastSendMessageResponseBody broadcast_send_message_body;
        public BroadcastUserCounterResponseBody broadcast_user_counter_body;
        public CallVoipResponseBody call_voip_body;
        public CancelAccountResponseBody cancel_account_response_body;
        public CheckInBlockListResponseBody check_in_blocklist_body;
        public CheckMessagesPerUserResponseBody check_messages_per_user_body;
        public CheckTokenResponseBody check_token_response_body;
        public ClearConversationAuditUnreadResponseBody clear_conversation_audit_unread_body;
        public ClearConversationMessageResponseBody clear_conversation_message_response_body;
        public ClearConversationMessageV2ResponseBody clear_conversation_message_v2_body;
        public ClearDeletedConversationResponseBody clear_deleted_conversation_body;
        public ClientBatchACKResponseBody client_batch_ack_body;
        public ConversationAddBotsResponseBody conversation_add_bots_body;
        public ConversationAddParticipantsResponseBody conversation_add_participants_body;
        public ConversationCoreSearchResponseBody conversation_core_search_body;
        public ConversationGetBlockMemberListResponseBody conversation_get_block_member_list;
        public ConversationMessagePreViewResponseBody conversation_message_pre_view_body;
        public ConversationMessageSearchResponseBody conversation_message_search_body;
        public BatchGetConversationOnlineCountResponseBody conversation_online_count_response_body;
        public ConversationOnlineParticipantsResponseBody conversation_online_participants;
        public ConversationParticipantsListResponseBody conversation_participants_body;
        public ConversationPingResponseBody conversation_ping;
        public ConversationRemoveBotsResponseBody conversation_remove_bots_body;
        public ConversationRemoveParticipantsResponseBody conversation_remove_participants_body;
        public GetConversationSpecifiedMessageListResponseBody conversation_specified_message_list_body;
        public ConversationUpdateBotResponseBody conversation_update_bot_body;
        public CreateConversationV2ResponseBody create_conversation_v2_body;
        public CreateSubConversationResponseBody create_sub_conversation_body;
        public CreateVoipResponseBody create_voip_body;
        public DeleteFriendResponseBody delete_friend_body;
        public FriendInitResponseBody friend_init_response_body;
        public GetAllRobotsResponseBody get_all_robots_response_body;
        public GetBlackListResponseBody get_black_list_response_body;
        public GetBlockConversationWhiteMemberListResponseBody get_block_conversation_white_member_list_response_body;
        public GetBlockListResponseBody get_blocklist_body;
        public GetCmdMessageRespBody get_cmd_message_body;
        public GetCmdMessageRangeResponseBody get_cmd_message_range_body;
        public GetConfigsResponseBody get_configs_body;
        public GetConversationAuditListResponseBody get_conversation_audit_list_body;
        public GetConversationAuditSwitchResponseBody get_conversation_audit_switch_body;
        public GetConversationAuditUnreadResponseBody get_conversation_audit_unread_body;
        public GetConversationCoreInfoExtResponseBody get_conversation_core_info_ext_body;
        public GetConversationInfoListByFavoriteV2ResponseBody get_conversation_info_list_by_favorite_v2_body;
        public GetConversationInfoListByTopV2ResponseBody get_conversation_info_list_by_top_v2_body;
        public GetConversationInfoListV2ResponseBody get_conversation_info_list_v2_body;
        public GetConversationInfoV2ResponseBody get_conversation_info_v2_body;
        public GetUserConversationListResponseBody get_conversation_list_body;
        public GetConversationMarkTypeResponseBody get_conversation_mark_type_response_body;
        public GetConversationMemberListResponseBody get_conversation_member_list_body;
        public GetConversationMessagesByTimeResponseBody get_conversation_messages_by_time_body;
        public GetConversationSettingInfoExtResponseBody get_conversation_setting_info_ext_body;
        public GetConversationsByTagResponseBody get_conversations_by_tag_body;
        public GetConversationsCheckInfoResponseBody get_conversations_checkinfo_body;
        public GetConversationsCheckInfoV2RespBody get_conversations_checkinfo_v2;
        public GetCSBConversationInfoResponseBody get_csb_conv_info_body;
        public GetCSBUserMessageResponseBody get_csb_user_message_body;
        public GetCSBMessageByInitResponseBody get_csb_user_message_by_init;
        public GetFriendApplyListResponseBody get_friend_apply_list_body;
        public GetFriendListResponseBody get_friend_list_body;
        public GetFriendReceiveApplyListResponseBody get_friend_receive_apply_list_body;
        public GetGroupManagerInfoResponseBody get_group_manager_info;
        public GetMediaUrlsResponseBody get_media_urls_body;
        public GetMessageByIdResponseBody get_message_by_id_body;
        public GetMessageInfoByIndexV2ResponseBody get_message_info_by_index_v2_body;
        public GetMessageInfoByIndexV2RangeResponseBody get_message_info_by_index_v2_range_body;
        public GetMessageReadResponseBody get_message_read_response_body;
        public GetMessagesByIdListResponseBody get_messages_by_id_list_body;
        public GetMessagesByUserWithOpenConvsResponseBody get_messages_by_user_with_open_convs_body;
        public GetMessagesCheckInfoInConversationResponseBody get_messages_checkinfo_in_conversation_body;
        public GetOpenConvsResponseBody get_open_convs_body;
        public GetRecentCmdConvResponseBody get_recent_cmd_conv;
        public GetRecentMessageRespBody get_recent_message_body;
        public GetRecentStrangerMessageRespBody get_recent_stranger_message;
        public GetStrangerConversationListResponseBody get_stranger_conversation_body;
        public GetStrangerMessagesResponseBody get_stranger_messages_body;
        public GetSubConversationResponseBody get_sub_conversation_body;
        public GetSubConversationListResponseBody get_sub_conversation_list_body;
        public GetTagMetaInfoResponseBody get_tag_meta_info_body;
        public GetTicketResponseBody get_ticket_body;
        public GetTotalUnreadCountResponseBody get_total_unread_count_body;
        public GetUploadTokenResponseBody get_upload_token_body;
        public GetUserConversationsByTagResponseBody get_user_conversations_by_tag_body;
        public GetUserMessageResponseBody get_user_message;
        public GetUserMessageWithOpenConvsResponseBody get_user_message_with_open_convs_body;
        public GlobalMessageSearchResponseBody global_message_search_body;
        public NewCSBMessageNotify has_new_csb_message_notify;
        public NewMassChatMessageNotify has_new_mass_chat_message_notify;
        public NewMessageNotify has_new_message_notify;
        public NewP2PMessageNotify has_new_p2p_message_notify;
        public IsConvsMemberResponseBody is_convs_member_body;
        public JoinVoipResponseBody join_voip_body;
        public ListCommandMessageResponseBody list_command_message_response_body;
        public LoadDeletedConversationResponseBody load_deleted_conversation_body;
        public ManageTagMetaInfoResponseBody manage_tag_meta_info_body;
        public MarkConversationMessageReadResponseBody mark_conversation_message_read;
        public MarkConversationReadNotify mark_conversation_read_notify;
        public MarkConversationResponseBody mark_conversation_response_body;
        public MarkFriendApplyReadResponseBody mark_friend_apply_read_response_body;
        public MarkMessageResponseBody mark_message_body;
        public MarkMessageReadResponseBody mark_message_read_response_body;
        public MarkMsgGetUnreadCountResponseBody mark_msg_get_unread_count;
        public MarkMsgUnreadCountReportResponseBody mark_msg_unread_count_report;
        public MarkNewChatResponseBody mark_new_chat_response_body;
        public MassConversationMessageWithoutCommandResponseBody mass_message_without_command_response_body;
        public GetMassConversationMemberInfoResponseBody member_info_response_body;
        public MessageByInitResponseBody message_by_init;
        public MessagesInConversationResponseBody messages_in_conversation_body;
        public MessagesPerUserResponseBody messages_per_user_body;
        public MessagesPerUserInitV2ResponseBody messages_per_user_init_v2_body;
        public ModifyMessageExtResponseBody modify_message_ext_body;
        public ModifyMessagePropertyResponseBody modify_message_property_body;
        public MultiAckConversationApplyResponseBody multi_ack_conversation_apply_body;
        public NewFriendMessageNotify new_friend_message_notify;
        public GetConversationParticipantsMinIndexV3ResponseBody participants_min_index_body;
        public GetConversationParticipantsReadIndexV3ResponseBody participants_read_index_body;
        public PreviewerGetConversationInfoListResponseBody previewer_get_conversation_info_list_body;
        public PreviewerMessagesInConversationResponseBody previewer_messages_in_conversation_body;
        public ProfileBatchGetInfoResponseBody profile_batch_get_info_body;
        public ProfileGetInfoResponseBody profile_get_info;
        public ProfileSearchInfoResponseBody profile_search_info_body;
        public PullMarkMessageResponseBody pull_mark_message_body;
        public RecallMessageResponseBody recall_message_body;
        public RemoveUserFromBlackResponseBody remove_user_from_black_response_body;
        public ReplyFriendApplyResponseBody reply_friend_apply_body;
        public ReportClientMetricsResponseBody report_client_metrics_body;
        public ReportConversationCoreInfoExtResponseBody report_conversation_core_info_ext_body;
        public ReportConversationSettingInfoExtResponseBody report_conversation_setting_info_ext_body;
        public RestoreDeletedConversationResponseBody restore_deleted_conversation_body;
        public SendConversationApplyResponseBody send_conversation_apply_body;
        public SendFriendApplyResponseBody send_friend_apply_body;
        public SendMessageResponseBody send_message_body;
        public SendUserActionResponseBody send_user_action_body;
        public SetBlocklistResponseBody set_blocklist_body;
        public SetConversationCoreInfoResponseBody set_conversation_core_info_body;
        public SetConversationSettingInfoResponseBody set_conversation_setting_info_body;
        public SetConversationTagResponseBody set_conversation_tag_body;
        public SetUserAllConversationsSettingsResponseBody set_user_all_conversations_settings_body;
        public SetUserProfileResponseBody set_user_profile_response_body;
        public StrangerNewMessageNotify stranger_has_new_message_notify;
        public MessageByInitResponseBody thread_message_by_init;
        public UpdateBlackUserStateResponseBody update_black_user_state_response_body;
        public UpdateConversationAuditSwitchResponseBody update_conversation_audit_switch_body;
        public UpdateConversationParticipantResponseBody update_conversation_participant_body;
        public UpdateFriendApplyResponseBody update_friend_apply_response_body;
        public UpdateFriendResponseBody update_friend_response_body;
        public UpdateGroupResponseBody update_group_info;
        public UpdateThreadSubscribeStatusResponseBody update_thread_subscribe_status;
        public UpdateVoipResponseBody update_voip_body;
        public UpsertConversationCoreExtInfoResponseBody upsert_conversation_core_ext_info_body;
        public UpsertConversationSettingExtInfoResponseBody upsert_conversation_setting_ext_info_body;
        public UserIsInMyBlackResponseBody user_is_in_my_black_response_body;

        @Override // com.squareup.wire.Message.Builder
        public ResponseBody build() {
            return new ResponseBody(this.send_message_body, this.messages_per_user_body, this.messages_per_user_init_v2_body, this.check_messages_per_user_body, this.get_message_by_id_body, this.get_messages_by_id_list_body, this.messages_in_conversation_body, this.get_messages_checkinfo_in_conversation_body, this.get_conversation_messages_by_time_body, this.send_user_action_body, this.has_new_message_notify, this.mark_conversation_read_notify, this.stranger_has_new_message_notify, this.has_new_p2p_message_notify, this.new_friend_message_notify, this.has_new_csb_message_notify, this.has_new_mass_chat_message_notify, this.get_conversations_checkinfo_body, this.create_sub_conversation_body, this.get_sub_conversation_body, this.get_sub_conversation_list_body, this.batch_delete_conversation_body, this.clear_conversation_message_v2_body, this.load_deleted_conversation_body, this.clear_deleted_conversation_body, this.restore_deleted_conversation_body, this.get_conversation_info_v2_body, this.create_conversation_v2_body, this.get_conversation_info_list_v2_body, this.get_conversation_info_list_by_favorite_v2_body, this.get_conversation_info_list_by_top_v2_body, this.conversation_participants_body, this.conversation_add_participants_body, this.conversation_remove_participants_body, this.update_conversation_participant_body, this.batch_update_conversation_participant_body, this.conversation_add_bots_body, this.conversation_remove_bots_body, this.conversation_update_bot_body, this.recall_message_body, this.modify_message_property_body, this.set_conversation_core_info_body, this.upsert_conversation_core_ext_info_body, this.set_conversation_setting_info_body, this.upsert_conversation_setting_ext_info_body, this.batch_upsert_conversation_setting_ext_info_body, this.get_stranger_conversation_body, this.get_stranger_messages_body, this.batch_delete_stranger_conversation_body, this.participants_read_index_body, this.participants_min_index_body, this.get_upload_token_body, this.get_media_urls_body, this.get_ticket_body, this.get_conversation_list_body, this.broadcast_send_message_body, this.broadcast_recv_message_body, this.broadcast_user_counter_body, this.create_voip_body, this.call_voip_body, this.update_voip_body, this.profile_get_info, this.report_client_metrics_body, this.get_configs_body, this.block_members_body, this.block_conversation_body, this.modify_message_ext_body, this.get_conversation_audit_switch_body, this.update_conversation_audit_switch_body, this.send_conversation_apply_body, this.ack_conversation_apply_body, this.get_conversation_audit_list_body, this.get_conversation_audit_unread_body, this.clear_conversation_audit_unread_body, this.get_blocklist_body, this.set_blocklist_body, this.check_in_blocklist_body, this.get_message_info_by_index_v2_body, this.mark_message_body, this.pull_mark_message_body, this.batch_get_conversation_participants_readindex, this.get_recent_message_body, this.get_cmd_message_body, this.get_message_info_by_index_v2_range_body, this.batch_get_conversation_audit_unread_body, this.message_by_init, this.previewer_messages_in_conversation_body, this.previewer_get_conversation_info_list_body, this.send_friend_apply_body, this.get_friend_apply_list_body, this.get_friend_receive_apply_list_body, this.reply_friend_apply_body, this.get_friend_list_body, this.delete_friend_body, this.profile_batch_get_info_body, this.profile_search_info_body, this.mark_msg_unread_count_report, this.mark_msg_get_unread_count, this.batch_unmark_message, this.client_batch_ack_body, this.join_voip_body, this.audio_recognition_body, this.global_message_search_body, this.conversation_core_search_body, this.conversation_message_search_body, this.conversation_message_pre_view_body, this.is_convs_member_body, this.multi_ack_conversation_apply_body, this.get_tag_meta_info_body, this.set_conversation_tag_body, this.manage_tag_meta_info_body, this.get_conversations_by_tag_body, this.thread_message_by_init, this.update_thread_subscribe_status, this.get_cmd_message_range_body, this.get_group_manager_info, this.update_group_info, this.get_conversations_checkinfo_v2, this.get_recent_stranger_message, this.get_user_message, this.batch_get_user_convlist_readindex, this.conversation_specified_message_list_body, this.get_conversation_core_info_ext_body, this.get_conversation_setting_info_ext_body, this.report_conversation_core_info_ext_body, this.report_conversation_setting_info_ext_body, this.get_conversation_member_list_body, this.batch_get_conversation_member_list_body, this.get_recent_cmd_conv, this.get_total_unread_count_body, this.conversation_ping, this.conversation_get_block_member_list, this.conversation_online_participants, this.get_block_conversation_white_member_list_response_body, this.batch_update_block_conversation_white_member_list_response_body, this.get_open_convs_body, this.get_messages_by_user_with_open_convs_body, this.get_user_message_with_open_convs_body, this.get_user_conversations_by_tag_body, this.set_user_all_conversations_settings_body, this.conversation_online_count_response_body, this.member_info_response_body, this.batch_account_response_body, this.cancel_account_response_body, this.check_token_response_body, this.mark_friend_apply_read_response_body, this.friend_init_response_body, this.list_command_message_response_body, this.update_friend_apply_response_body, this.update_friend_response_body, this.mass_message_without_command_response_body, this.add_user_to_black_response_body, this.remove_user_from_black_response_body, this.user_is_in_my_black_response_body, this.update_black_user_state_response_body, this.get_black_list_response_body, this.set_user_profile_response_body, this.mark_conversation_response_body, this.get_conversation_mark_type_response_body, this.mark_message_read_response_body, this.get_message_read_response_body, this.mark_conversation_message_read, this.clear_conversation_message_response_body, this.get_all_robots_response_body, this.mark_new_chat_response_body, this.get_csb_user_message_body, this.get_csb_user_message_by_init, this.get_csb_conv_info_body, buildUnknownFields());
        }

        public Builder ack_conversation_apply_body(AckConversationApplyResponseBody ackConversationApplyResponseBody) {
            this.ack_conversation_apply_body = ackConversationApplyResponseBody;
            return this;
        }

        public Builder add_user_to_black_response_body(AddUserToBlackResponseBody addUserToBlackResponseBody) {
            this.add_user_to_black_response_body = addUserToBlackResponseBody;
            return this;
        }

        public Builder audio_recognition_body(AudioRecognitionResponseBody audioRecognitionResponseBody) {
            this.audio_recognition_body = audioRecognitionResponseBody;
            return this;
        }

        public Builder batch_account_response_body(BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody) {
            this.batch_account_response_body = batchGetAccountInfoByUserIdResponseBody;
            return this;
        }

        public Builder batch_delete_conversation_body(BatchDeleteConversationResponseBody batchDeleteConversationResponseBody) {
            this.batch_delete_conversation_body = batchDeleteConversationResponseBody;
            return this;
        }

        public Builder batch_delete_stranger_conversation_body(BatchDeleteStrangerConversationResponseBody batchDeleteStrangerConversationResponseBody) {
            this.batch_delete_stranger_conversation_body = batchDeleteStrangerConversationResponseBody;
            return this;
        }

        public Builder batch_get_conversation_audit_unread_body(BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody) {
            this.batch_get_conversation_audit_unread_body = batchGetConversationAuditUnreadResponseBody;
            return this;
        }

        public Builder batch_get_conversation_member_list_body(BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody) {
            this.batch_get_conversation_member_list_body = batchGetConversationMemberListResponseBody;
            return this;
        }

        public Builder batch_get_conversation_participants_readindex(BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody) {
            this.batch_get_conversation_participants_readindex = batchGetConversationParticipantsReadIndexResponseBody;
            return this;
        }

        public Builder batch_get_user_convlist_readindex(BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody) {
            this.batch_get_user_convlist_readindex = batchGetUserConvListReadIndexResponseBody;
            return this;
        }

        public Builder batch_unmark_message(BatchUnmarkMessageResponseBody batchUnmarkMessageResponseBody) {
            this.batch_unmark_message = batchUnmarkMessageResponseBody;
            return this;
        }

        public Builder batch_update_block_conversation_white_member_list_response_body(BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody) {
            this.batch_update_block_conversation_white_member_list_response_body = batchUpdateBlockConversationWhiteMemberListResponseBody;
            return this;
        }

        public Builder batch_update_conversation_participant_body(BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody) {
            this.batch_update_conversation_participant_body = batchUpdateConversationParticipantResponseBody;
            return this;
        }

        public Builder batch_upsert_conversation_setting_ext_info_body(BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody) {
            this.batch_upsert_conversation_setting_ext_info_body = batchUpsertConversationSettingExtInfoResponseBody;
            return this;
        }

        public Builder block_conversation_body(BlockConversationResponseBody blockConversationResponseBody) {
            this.block_conversation_body = blockConversationResponseBody;
            return this;
        }

        public Builder block_members_body(BlockMembersResponseBody blockMembersResponseBody) {
            this.block_members_body = blockMembersResponseBody;
            return this;
        }

        public Builder broadcast_recv_message_body(BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody) {
            this.broadcast_recv_message_body = broadcastRecvMessageResponseBody;
            return this;
        }

        public Builder broadcast_send_message_body(BroadcastSendMessageResponseBody broadcastSendMessageResponseBody) {
            this.broadcast_send_message_body = broadcastSendMessageResponseBody;
            return this;
        }

        public Builder broadcast_user_counter_body(BroadcastUserCounterResponseBody broadcastUserCounterResponseBody) {
            this.broadcast_user_counter_body = broadcastUserCounterResponseBody;
            return this;
        }

        public Builder call_voip_body(CallVoipResponseBody callVoipResponseBody) {
            this.call_voip_body = callVoipResponseBody;
            return this;
        }

        public Builder cancel_account_response_body(CancelAccountResponseBody cancelAccountResponseBody) {
            this.cancel_account_response_body = cancelAccountResponseBody;
            return this;
        }

        public Builder check_in_blocklist_body(CheckInBlockListResponseBody checkInBlockListResponseBody) {
            this.check_in_blocklist_body = checkInBlockListResponseBody;
            return this;
        }

        public Builder check_messages_per_user_body(CheckMessagesPerUserResponseBody checkMessagesPerUserResponseBody) {
            this.check_messages_per_user_body = checkMessagesPerUserResponseBody;
            return this;
        }

        public Builder check_token_response_body(CheckTokenResponseBody checkTokenResponseBody) {
            this.check_token_response_body = checkTokenResponseBody;
            return this;
        }

        public Builder clear_conversation_audit_unread_body(ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody) {
            this.clear_conversation_audit_unread_body = clearConversationAuditUnreadResponseBody;
            return this;
        }

        public Builder clear_conversation_message_response_body(ClearConversationMessageResponseBody clearConversationMessageResponseBody) {
            this.clear_conversation_message_response_body = clearConversationMessageResponseBody;
            return this;
        }

        public Builder clear_conversation_message_v2_body(ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody) {
            this.clear_conversation_message_v2_body = clearConversationMessageV2ResponseBody;
            return this;
        }

        public Builder clear_deleted_conversation_body(ClearDeletedConversationResponseBody clearDeletedConversationResponseBody) {
            this.clear_deleted_conversation_body = clearDeletedConversationResponseBody;
            return this;
        }

        public Builder client_batch_ack_body(ClientBatchACKResponseBody clientBatchACKResponseBody) {
            this.client_batch_ack_body = clientBatchACKResponseBody;
            return this;
        }

        public Builder conversation_add_bots_body(ConversationAddBotsResponseBody conversationAddBotsResponseBody) {
            this.conversation_add_bots_body = conversationAddBotsResponseBody;
            return this;
        }

        public Builder conversation_add_participants_body(ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody) {
            this.conversation_add_participants_body = conversationAddParticipantsResponseBody;
            return this;
        }

        public Builder conversation_core_search_body(ConversationCoreSearchResponseBody conversationCoreSearchResponseBody) {
            this.conversation_core_search_body = conversationCoreSearchResponseBody;
            return this;
        }

        public Builder conversation_get_block_member_list(ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody) {
            this.conversation_get_block_member_list = conversationGetBlockMemberListResponseBody;
            return this;
        }

        public Builder conversation_message_pre_view_body(ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody) {
            this.conversation_message_pre_view_body = conversationMessagePreViewResponseBody;
            return this;
        }

        public Builder conversation_message_search_body(ConversationMessageSearchResponseBody conversationMessageSearchResponseBody) {
            this.conversation_message_search_body = conversationMessageSearchResponseBody;
            return this;
        }

        public Builder conversation_online_count_response_body(BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody) {
            this.conversation_online_count_response_body = batchGetConversationOnlineCountResponseBody;
            return this;
        }

        public Builder conversation_online_participants(ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody) {
            this.conversation_online_participants = conversationOnlineParticipantsResponseBody;
            return this;
        }

        public Builder conversation_participants_body(ConversationParticipantsListResponseBody conversationParticipantsListResponseBody) {
            this.conversation_participants_body = conversationParticipantsListResponseBody;
            return this;
        }

        public Builder conversation_ping(ConversationPingResponseBody conversationPingResponseBody) {
            this.conversation_ping = conversationPingResponseBody;
            return this;
        }

        public Builder conversation_remove_bots_body(ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody) {
            this.conversation_remove_bots_body = conversationRemoveBotsResponseBody;
            return this;
        }

        public Builder conversation_remove_participants_body(ConversationRemoveParticipantsResponseBody conversationRemoveParticipantsResponseBody) {
            this.conversation_remove_participants_body = conversationRemoveParticipantsResponseBody;
            return this;
        }

        public Builder conversation_specified_message_list_body(GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody) {
            this.conversation_specified_message_list_body = getConversationSpecifiedMessageListResponseBody;
            return this;
        }

        public Builder conversation_update_bot_body(ConversationUpdateBotResponseBody conversationUpdateBotResponseBody) {
            this.conversation_update_bot_body = conversationUpdateBotResponseBody;
            return this;
        }

        public Builder create_conversation_v2_body(CreateConversationV2ResponseBody createConversationV2ResponseBody) {
            this.create_conversation_v2_body = createConversationV2ResponseBody;
            return this;
        }

        public Builder create_sub_conversation_body(CreateSubConversationResponseBody createSubConversationResponseBody) {
            this.create_sub_conversation_body = createSubConversationResponseBody;
            return this;
        }

        public Builder create_voip_body(CreateVoipResponseBody createVoipResponseBody) {
            this.create_voip_body = createVoipResponseBody;
            return this;
        }

        public Builder delete_friend_body(DeleteFriendResponseBody deleteFriendResponseBody) {
            this.delete_friend_body = deleteFriendResponseBody;
            return this;
        }

        public Builder friend_init_response_body(FriendInitResponseBody friendInitResponseBody) {
            this.friend_init_response_body = friendInitResponseBody;
            return this;
        }

        public Builder get_all_robots_response_body(GetAllRobotsResponseBody getAllRobotsResponseBody) {
            this.get_all_robots_response_body = getAllRobotsResponseBody;
            return this;
        }

        public Builder get_black_list_response_body(GetBlackListResponseBody getBlackListResponseBody) {
            this.get_black_list_response_body = getBlackListResponseBody;
            return this;
        }

        public Builder get_block_conversation_white_member_list_response_body(GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody) {
            this.get_block_conversation_white_member_list_response_body = getBlockConversationWhiteMemberListResponseBody;
            return this;
        }

        public Builder get_blocklist_body(GetBlockListResponseBody getBlockListResponseBody) {
            this.get_blocklist_body = getBlockListResponseBody;
            return this;
        }

        public Builder get_cmd_message_body(GetCmdMessageRespBody getCmdMessageRespBody) {
            this.get_cmd_message_body = getCmdMessageRespBody;
            return this;
        }

        public Builder get_cmd_message_range_body(GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody) {
            this.get_cmd_message_range_body = getCmdMessageRangeResponseBody;
            return this;
        }

        public Builder get_configs_body(GetConfigsResponseBody getConfigsResponseBody) {
            this.get_configs_body = getConfigsResponseBody;
            return this;
        }

        public Builder get_conversation_audit_list_body(GetConversationAuditListResponseBody getConversationAuditListResponseBody) {
            this.get_conversation_audit_list_body = getConversationAuditListResponseBody;
            return this;
        }

        public Builder get_conversation_audit_switch_body(GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody) {
            this.get_conversation_audit_switch_body = getConversationAuditSwitchResponseBody;
            return this;
        }

        public Builder get_conversation_audit_unread_body(GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody) {
            this.get_conversation_audit_unread_body = getConversationAuditUnreadResponseBody;
            return this;
        }

        public Builder get_conversation_core_info_ext_body(GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody) {
            this.get_conversation_core_info_ext_body = getConversationCoreInfoExtResponseBody;
            return this;
        }

        public Builder get_conversation_info_list_by_favorite_v2_body(GetConversationInfoListByFavoriteV2ResponseBody getConversationInfoListByFavoriteV2ResponseBody) {
            this.get_conversation_info_list_by_favorite_v2_body = getConversationInfoListByFavoriteV2ResponseBody;
            return this;
        }

        public Builder get_conversation_info_list_by_top_v2_body(GetConversationInfoListByTopV2ResponseBody getConversationInfoListByTopV2ResponseBody) {
            this.get_conversation_info_list_by_top_v2_body = getConversationInfoListByTopV2ResponseBody;
            return this;
        }

        public Builder get_conversation_info_list_v2_body(GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody) {
            this.get_conversation_info_list_v2_body = getConversationInfoListV2ResponseBody;
            return this;
        }

        public Builder get_conversation_info_v2_body(GetConversationInfoV2ResponseBody getConversationInfoV2ResponseBody) {
            this.get_conversation_info_v2_body = getConversationInfoV2ResponseBody;
            return this;
        }

        public Builder get_conversation_list_body(GetUserConversationListResponseBody getUserConversationListResponseBody) {
            this.get_conversation_list_body = getUserConversationListResponseBody;
            return this;
        }

        public Builder get_conversation_mark_type_response_body(GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody) {
            this.get_conversation_mark_type_response_body = getConversationMarkTypeResponseBody;
            return this;
        }

        public Builder get_conversation_member_list_body(GetConversationMemberListResponseBody getConversationMemberListResponseBody) {
            this.get_conversation_member_list_body = getConversationMemberListResponseBody;
            return this;
        }

        public Builder get_conversation_messages_by_time_body(GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody) {
            this.get_conversation_messages_by_time_body = getConversationMessagesByTimeResponseBody;
            return this;
        }

        public Builder get_conversation_setting_info_ext_body(GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody) {
            this.get_conversation_setting_info_ext_body = getConversationSettingInfoExtResponseBody;
            return this;
        }

        public Builder get_conversations_by_tag_body(GetConversationsByTagResponseBody getConversationsByTagResponseBody) {
            this.get_conversations_by_tag_body = getConversationsByTagResponseBody;
            return this;
        }

        public Builder get_conversations_checkinfo_body(GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody) {
            this.get_conversations_checkinfo_body = getConversationsCheckInfoResponseBody;
            return this;
        }

        public Builder get_conversations_checkinfo_v2(GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody) {
            this.get_conversations_checkinfo_v2 = getConversationsCheckInfoV2RespBody;
            return this;
        }

        public Builder get_csb_conv_info_body(GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody) {
            this.get_csb_conv_info_body = getCSBConversationInfoResponseBody;
            return this;
        }

        public Builder get_csb_user_message_body(GetCSBUserMessageResponseBody getCSBUserMessageResponseBody) {
            this.get_csb_user_message_body = getCSBUserMessageResponseBody;
            return this;
        }

        public Builder get_csb_user_message_by_init(GetCSBMessageByInitResponseBody getCSBMessageByInitResponseBody) {
            this.get_csb_user_message_by_init = getCSBMessageByInitResponseBody;
            return this;
        }

        public Builder get_friend_apply_list_body(GetFriendApplyListResponseBody getFriendApplyListResponseBody) {
            this.get_friend_apply_list_body = getFriendApplyListResponseBody;
            return this;
        }

        public Builder get_friend_list_body(GetFriendListResponseBody getFriendListResponseBody) {
            this.get_friend_list_body = getFriendListResponseBody;
            return this;
        }

        public Builder get_friend_receive_apply_list_body(GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody) {
            this.get_friend_receive_apply_list_body = getFriendReceiveApplyListResponseBody;
            return this;
        }

        public Builder get_group_manager_info(GetGroupManagerInfoResponseBody getGroupManagerInfoResponseBody) {
            this.get_group_manager_info = getGroupManagerInfoResponseBody;
            return this;
        }

        public Builder get_media_urls_body(GetMediaUrlsResponseBody getMediaUrlsResponseBody) {
            this.get_media_urls_body = getMediaUrlsResponseBody;
            return this;
        }

        public Builder get_message_by_id_body(GetMessageByIdResponseBody getMessageByIdResponseBody) {
            this.get_message_by_id_body = getMessageByIdResponseBody;
            return this;
        }

        public Builder get_message_info_by_index_v2_body(GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody) {
            this.get_message_info_by_index_v2_body = getMessageInfoByIndexV2ResponseBody;
            return this;
        }

        public Builder get_message_info_by_index_v2_range_body(GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody) {
            this.get_message_info_by_index_v2_range_body = getMessageInfoByIndexV2RangeResponseBody;
            return this;
        }

        public Builder get_message_read_response_body(GetMessageReadResponseBody getMessageReadResponseBody) {
            this.get_message_read_response_body = getMessageReadResponseBody;
            return this;
        }

        public Builder get_messages_by_id_list_body(GetMessagesByIdListResponseBody getMessagesByIdListResponseBody) {
            this.get_messages_by_id_list_body = getMessagesByIdListResponseBody;
            return this;
        }

        public Builder get_messages_by_user_with_open_convs_body(GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody) {
            this.get_messages_by_user_with_open_convs_body = getMessagesByUserWithOpenConvsResponseBody;
            return this;
        }

        public Builder get_messages_checkinfo_in_conversation_body(GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody) {
            this.get_messages_checkinfo_in_conversation_body = getMessagesCheckInfoInConversationResponseBody;
            return this;
        }

        public Builder get_open_convs_body(GetOpenConvsResponseBody getOpenConvsResponseBody) {
            this.get_open_convs_body = getOpenConvsResponseBody;
            return this;
        }

        public Builder get_recent_cmd_conv(GetRecentCmdConvResponseBody getRecentCmdConvResponseBody) {
            this.get_recent_cmd_conv = getRecentCmdConvResponseBody;
            return this;
        }

        public Builder get_recent_message_body(GetRecentMessageRespBody getRecentMessageRespBody) {
            this.get_recent_message_body = getRecentMessageRespBody;
            return this;
        }

        public Builder get_recent_stranger_message(GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody) {
            this.get_recent_stranger_message = getRecentStrangerMessageRespBody;
            return this;
        }

        public Builder get_stranger_conversation_body(GetStrangerConversationListResponseBody getStrangerConversationListResponseBody) {
            this.get_stranger_conversation_body = getStrangerConversationListResponseBody;
            return this;
        }

        public Builder get_stranger_messages_body(GetStrangerMessagesResponseBody getStrangerMessagesResponseBody) {
            this.get_stranger_messages_body = getStrangerMessagesResponseBody;
            return this;
        }

        public Builder get_sub_conversation_body(GetSubConversationResponseBody getSubConversationResponseBody) {
            this.get_sub_conversation_body = getSubConversationResponseBody;
            return this;
        }

        public Builder get_sub_conversation_list_body(GetSubConversationListResponseBody getSubConversationListResponseBody) {
            this.get_sub_conversation_list_body = getSubConversationListResponseBody;
            return this;
        }

        public Builder get_tag_meta_info_body(GetTagMetaInfoResponseBody getTagMetaInfoResponseBody) {
            this.get_tag_meta_info_body = getTagMetaInfoResponseBody;
            return this;
        }

        public Builder get_ticket_body(GetTicketResponseBody getTicketResponseBody) {
            this.get_ticket_body = getTicketResponseBody;
            return this;
        }

        public Builder get_total_unread_count_body(GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody) {
            this.get_total_unread_count_body = getTotalUnreadCountResponseBody;
            return this;
        }

        public Builder get_upload_token_body(GetUploadTokenResponseBody getUploadTokenResponseBody) {
            this.get_upload_token_body = getUploadTokenResponseBody;
            return this;
        }

        public Builder get_user_conversations_by_tag_body(GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody) {
            this.get_user_conversations_by_tag_body = getUserConversationsByTagResponseBody;
            return this;
        }

        public Builder get_user_message(GetUserMessageResponseBody getUserMessageResponseBody) {
            this.get_user_message = getUserMessageResponseBody;
            return this;
        }

        public Builder get_user_message_with_open_convs_body(GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody) {
            this.get_user_message_with_open_convs_body = getUserMessageWithOpenConvsResponseBody;
            return this;
        }

        public Builder global_message_search_body(GlobalMessageSearchResponseBody globalMessageSearchResponseBody) {
            this.global_message_search_body = globalMessageSearchResponseBody;
            return this;
        }

        public Builder has_new_csb_message_notify(NewCSBMessageNotify newCSBMessageNotify) {
            this.has_new_csb_message_notify = newCSBMessageNotify;
            return this;
        }

        public Builder has_new_mass_chat_message_notify(NewMassChatMessageNotify newMassChatMessageNotify) {
            this.has_new_mass_chat_message_notify = newMassChatMessageNotify;
            return this;
        }

        public Builder has_new_message_notify(NewMessageNotify newMessageNotify) {
            this.has_new_message_notify = newMessageNotify;
            return this;
        }

        public Builder has_new_p2p_message_notify(NewP2PMessageNotify newP2PMessageNotify) {
            this.has_new_p2p_message_notify = newP2PMessageNotify;
            return this;
        }

        public Builder is_convs_member_body(IsConvsMemberResponseBody isConvsMemberResponseBody) {
            this.is_convs_member_body = isConvsMemberResponseBody;
            return this;
        }

        public Builder join_voip_body(JoinVoipResponseBody joinVoipResponseBody) {
            this.join_voip_body = joinVoipResponseBody;
            return this;
        }

        public Builder list_command_message_response_body(ListCommandMessageResponseBody listCommandMessageResponseBody) {
            this.list_command_message_response_body = listCommandMessageResponseBody;
            return this;
        }

        public Builder load_deleted_conversation_body(LoadDeletedConversationResponseBody loadDeletedConversationResponseBody) {
            this.load_deleted_conversation_body = loadDeletedConversationResponseBody;
            return this;
        }

        public Builder manage_tag_meta_info_body(ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody) {
            this.manage_tag_meta_info_body = manageTagMetaInfoResponseBody;
            return this;
        }

        public Builder mark_conversation_message_read(MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody) {
            this.mark_conversation_message_read = markConversationMessageReadResponseBody;
            return this;
        }

        public Builder mark_conversation_read_notify(MarkConversationReadNotify markConversationReadNotify) {
            this.mark_conversation_read_notify = markConversationReadNotify;
            return this;
        }

        public Builder mark_conversation_response_body(MarkConversationResponseBody markConversationResponseBody) {
            this.mark_conversation_response_body = markConversationResponseBody;
            return this;
        }

        public Builder mark_friend_apply_read_response_body(MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody) {
            this.mark_friend_apply_read_response_body = markFriendApplyReadResponseBody;
            return this;
        }

        public Builder mark_message_body(MarkMessageResponseBody markMessageResponseBody) {
            this.mark_message_body = markMessageResponseBody;
            return this;
        }

        public Builder mark_message_read_response_body(MarkMessageReadResponseBody markMessageReadResponseBody) {
            this.mark_message_read_response_body = markMessageReadResponseBody;
            return this;
        }

        public Builder mark_msg_get_unread_count(MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody) {
            this.mark_msg_get_unread_count = markMsgGetUnreadCountResponseBody;
            return this;
        }

        public Builder mark_msg_unread_count_report(MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody) {
            this.mark_msg_unread_count_report = markMsgUnreadCountReportResponseBody;
            return this;
        }

        public Builder mark_new_chat_response_body(MarkNewChatResponseBody markNewChatResponseBody) {
            this.mark_new_chat_response_body = markNewChatResponseBody;
            return this;
        }

        public Builder mass_message_without_command_response_body(MassConversationMessageWithoutCommandResponseBody massConversationMessageWithoutCommandResponseBody) {
            this.mass_message_without_command_response_body = massConversationMessageWithoutCommandResponseBody;
            return this;
        }

        public Builder member_info_response_body(GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody) {
            this.member_info_response_body = getMassConversationMemberInfoResponseBody;
            return this;
        }

        public Builder message_by_init(MessageByInitResponseBody messageByInitResponseBody) {
            this.message_by_init = messageByInitResponseBody;
            return this;
        }

        public Builder messages_in_conversation_body(MessagesInConversationResponseBody messagesInConversationResponseBody) {
            this.messages_in_conversation_body = messagesInConversationResponseBody;
            return this;
        }

        public Builder messages_per_user_body(MessagesPerUserResponseBody messagesPerUserResponseBody) {
            this.messages_per_user_body = messagesPerUserResponseBody;
            return this;
        }

        public Builder messages_per_user_init_v2_body(MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody) {
            this.messages_per_user_init_v2_body = messagesPerUserInitV2ResponseBody;
            return this;
        }

        public Builder modify_message_ext_body(ModifyMessageExtResponseBody modifyMessageExtResponseBody) {
            this.modify_message_ext_body = modifyMessageExtResponseBody;
            return this;
        }

        public Builder modify_message_property_body(ModifyMessagePropertyResponseBody modifyMessagePropertyResponseBody) {
            this.modify_message_property_body = modifyMessagePropertyResponseBody;
            return this;
        }

        public Builder multi_ack_conversation_apply_body(MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody) {
            this.multi_ack_conversation_apply_body = multiAckConversationApplyResponseBody;
            return this;
        }

        public Builder new_friend_message_notify(NewFriendMessageNotify newFriendMessageNotify) {
            this.new_friend_message_notify = newFriendMessageNotify;
            return this;
        }

        public Builder participants_min_index_body(GetConversationParticipantsMinIndexV3ResponseBody getConversationParticipantsMinIndexV3ResponseBody) {
            this.participants_min_index_body = getConversationParticipantsMinIndexV3ResponseBody;
            return this;
        }

        public Builder participants_read_index_body(GetConversationParticipantsReadIndexV3ResponseBody getConversationParticipantsReadIndexV3ResponseBody) {
            this.participants_read_index_body = getConversationParticipantsReadIndexV3ResponseBody;
            return this;
        }

        public Builder previewer_get_conversation_info_list_body(PreviewerGetConversationInfoListResponseBody previewerGetConversationInfoListResponseBody) {
            this.previewer_get_conversation_info_list_body = previewerGetConversationInfoListResponseBody;
            return this;
        }

        public Builder previewer_messages_in_conversation_body(PreviewerMessagesInConversationResponseBody previewerMessagesInConversationResponseBody) {
            this.previewer_messages_in_conversation_body = previewerMessagesInConversationResponseBody;
            return this;
        }

        public Builder profile_batch_get_info_body(ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody) {
            this.profile_batch_get_info_body = profileBatchGetInfoResponseBody;
            return this;
        }

        public Builder profile_get_info(ProfileGetInfoResponseBody profileGetInfoResponseBody) {
            this.profile_get_info = profileGetInfoResponseBody;
            return this;
        }

        public Builder profile_search_info_body(ProfileSearchInfoResponseBody profileSearchInfoResponseBody) {
            this.profile_search_info_body = profileSearchInfoResponseBody;
            return this;
        }

        public Builder pull_mark_message_body(PullMarkMessageResponseBody pullMarkMessageResponseBody) {
            this.pull_mark_message_body = pullMarkMessageResponseBody;
            return this;
        }

        public Builder recall_message_body(RecallMessageResponseBody recallMessageResponseBody) {
            this.recall_message_body = recallMessageResponseBody;
            return this;
        }

        public Builder remove_user_from_black_response_body(RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody) {
            this.remove_user_from_black_response_body = removeUserFromBlackResponseBody;
            return this;
        }

        public Builder reply_friend_apply_body(ReplyFriendApplyResponseBody replyFriendApplyResponseBody) {
            this.reply_friend_apply_body = replyFriendApplyResponseBody;
            return this;
        }

        public Builder report_client_metrics_body(ReportClientMetricsResponseBody reportClientMetricsResponseBody) {
            this.report_client_metrics_body = reportClientMetricsResponseBody;
            return this;
        }

        public Builder report_conversation_core_info_ext_body(ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody) {
            this.report_conversation_core_info_ext_body = reportConversationCoreInfoExtResponseBody;
            return this;
        }

        public Builder report_conversation_setting_info_ext_body(ReportConversationSettingInfoExtResponseBody reportConversationSettingInfoExtResponseBody) {
            this.report_conversation_setting_info_ext_body = reportConversationSettingInfoExtResponseBody;
            return this;
        }

        public Builder restore_deleted_conversation_body(RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody) {
            this.restore_deleted_conversation_body = restoreDeletedConversationResponseBody;
            return this;
        }

        public Builder send_conversation_apply_body(SendConversationApplyResponseBody sendConversationApplyResponseBody) {
            this.send_conversation_apply_body = sendConversationApplyResponseBody;
            return this;
        }

        public Builder send_friend_apply_body(SendFriendApplyResponseBody sendFriendApplyResponseBody) {
            this.send_friend_apply_body = sendFriendApplyResponseBody;
            return this;
        }

        public Builder send_message_body(SendMessageResponseBody sendMessageResponseBody) {
            this.send_message_body = sendMessageResponseBody;
            return this;
        }

        public Builder send_user_action_body(SendUserActionResponseBody sendUserActionResponseBody) {
            this.send_user_action_body = sendUserActionResponseBody;
            return this;
        }

        public Builder set_blocklist_body(SetBlocklistResponseBody setBlocklistResponseBody) {
            this.set_blocklist_body = setBlocklistResponseBody;
            return this;
        }

        public Builder set_conversation_core_info_body(SetConversationCoreInfoResponseBody setConversationCoreInfoResponseBody) {
            this.set_conversation_core_info_body = setConversationCoreInfoResponseBody;
            return this;
        }

        public Builder set_conversation_setting_info_body(SetConversationSettingInfoResponseBody setConversationSettingInfoResponseBody) {
            this.set_conversation_setting_info_body = setConversationSettingInfoResponseBody;
            return this;
        }

        public Builder set_conversation_tag_body(SetConversationTagResponseBody setConversationTagResponseBody) {
            this.set_conversation_tag_body = setConversationTagResponseBody;
            return this;
        }

        public Builder set_user_all_conversations_settings_body(SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody) {
            this.set_user_all_conversations_settings_body = setUserAllConversationsSettingsResponseBody;
            return this;
        }

        public Builder set_user_profile_response_body(SetUserProfileResponseBody setUserProfileResponseBody) {
            this.set_user_profile_response_body = setUserProfileResponseBody;
            return this;
        }

        public Builder stranger_has_new_message_notify(StrangerNewMessageNotify strangerNewMessageNotify) {
            this.stranger_has_new_message_notify = strangerNewMessageNotify;
            return this;
        }

        public Builder thread_message_by_init(MessageByInitResponseBody messageByInitResponseBody) {
            this.thread_message_by_init = messageByInitResponseBody;
            return this;
        }

        public Builder update_black_user_state_response_body(UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody) {
            this.update_black_user_state_response_body = updateBlackUserStateResponseBody;
            return this;
        }

        public Builder update_conversation_audit_switch_body(UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody) {
            this.update_conversation_audit_switch_body = updateConversationAuditSwitchResponseBody;
            return this;
        }

        public Builder update_conversation_participant_body(UpdateConversationParticipantResponseBody updateConversationParticipantResponseBody) {
            this.update_conversation_participant_body = updateConversationParticipantResponseBody;
            return this;
        }

        public Builder update_friend_apply_response_body(UpdateFriendApplyResponseBody updateFriendApplyResponseBody) {
            this.update_friend_apply_response_body = updateFriendApplyResponseBody;
            return this;
        }

        public Builder update_friend_response_body(UpdateFriendResponseBody updateFriendResponseBody) {
            this.update_friend_response_body = updateFriendResponseBody;
            return this;
        }

        public Builder update_group_info(UpdateGroupResponseBody updateGroupResponseBody) {
            this.update_group_info = updateGroupResponseBody;
            return this;
        }

        public Builder update_thread_subscribe_status(UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody) {
            this.update_thread_subscribe_status = updateThreadSubscribeStatusResponseBody;
            return this;
        }

        public Builder update_voip_body(UpdateVoipResponseBody updateVoipResponseBody) {
            this.update_voip_body = updateVoipResponseBody;
            return this;
        }

        public Builder upsert_conversation_core_ext_info_body(UpsertConversationCoreExtInfoResponseBody upsertConversationCoreExtInfoResponseBody) {
            this.upsert_conversation_core_ext_info_body = upsertConversationCoreExtInfoResponseBody;
            return this;
        }

        public Builder upsert_conversation_setting_ext_info_body(UpsertConversationSettingExtInfoResponseBody upsertConversationSettingExtInfoResponseBody) {
            this.upsert_conversation_setting_ext_info_body = upsertConversationSettingExtInfoResponseBody;
            return this;
        }

        public Builder user_is_in_my_black_response_body(UserIsInMyBlackResponseBody userIsInMyBlackResponseBody) {
            this.user_is_in_my_black_response_body = userIsInMyBlackResponseBody;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.send_message_body = this.send_message_body;
        builder.messages_per_user_body = this.messages_per_user_body;
        builder.messages_per_user_init_v2_body = this.messages_per_user_init_v2_body;
        builder.check_messages_per_user_body = this.check_messages_per_user_body;
        builder.get_message_by_id_body = this.get_message_by_id_body;
        builder.get_messages_by_id_list_body = this.get_messages_by_id_list_body;
        builder.messages_in_conversation_body = this.messages_in_conversation_body;
        builder.get_messages_checkinfo_in_conversation_body = this.get_messages_checkinfo_in_conversation_body;
        builder.get_conversation_messages_by_time_body = this.get_conversation_messages_by_time_body;
        builder.send_user_action_body = this.send_user_action_body;
        builder.has_new_message_notify = this.has_new_message_notify;
        builder.mark_conversation_read_notify = this.mark_conversation_read_notify;
        builder.stranger_has_new_message_notify = this.stranger_has_new_message_notify;
        builder.has_new_p2p_message_notify = this.has_new_p2p_message_notify;
        builder.new_friend_message_notify = this.new_friend_message_notify;
        builder.has_new_csb_message_notify = this.has_new_csb_message_notify;
        builder.has_new_mass_chat_message_notify = this.has_new_mass_chat_message_notify;
        builder.get_conversations_checkinfo_body = this.get_conversations_checkinfo_body;
        builder.create_sub_conversation_body = this.create_sub_conversation_body;
        builder.get_sub_conversation_body = this.get_sub_conversation_body;
        builder.get_sub_conversation_list_body = this.get_sub_conversation_list_body;
        builder.batch_delete_conversation_body = this.batch_delete_conversation_body;
        builder.clear_conversation_message_v2_body = this.clear_conversation_message_v2_body;
        builder.load_deleted_conversation_body = this.load_deleted_conversation_body;
        builder.clear_deleted_conversation_body = this.clear_deleted_conversation_body;
        builder.restore_deleted_conversation_body = this.restore_deleted_conversation_body;
        builder.get_conversation_info_v2_body = this.get_conversation_info_v2_body;
        builder.create_conversation_v2_body = this.create_conversation_v2_body;
        builder.get_conversation_info_list_v2_body = this.get_conversation_info_list_v2_body;
        builder.get_conversation_info_list_by_favorite_v2_body = this.get_conversation_info_list_by_favorite_v2_body;
        builder.get_conversation_info_list_by_top_v2_body = this.get_conversation_info_list_by_top_v2_body;
        builder.conversation_participants_body = this.conversation_participants_body;
        builder.conversation_add_participants_body = this.conversation_add_participants_body;
        builder.conversation_remove_participants_body = this.conversation_remove_participants_body;
        builder.update_conversation_participant_body = this.update_conversation_participant_body;
        builder.batch_update_conversation_participant_body = this.batch_update_conversation_participant_body;
        builder.conversation_add_bots_body = this.conversation_add_bots_body;
        builder.conversation_remove_bots_body = this.conversation_remove_bots_body;
        builder.conversation_update_bot_body = this.conversation_update_bot_body;
        builder.recall_message_body = this.recall_message_body;
        builder.modify_message_property_body = this.modify_message_property_body;
        builder.set_conversation_core_info_body = this.set_conversation_core_info_body;
        builder.upsert_conversation_core_ext_info_body = this.upsert_conversation_core_ext_info_body;
        builder.set_conversation_setting_info_body = this.set_conversation_setting_info_body;
        builder.upsert_conversation_setting_ext_info_body = this.upsert_conversation_setting_ext_info_body;
        builder.batch_upsert_conversation_setting_ext_info_body = this.batch_upsert_conversation_setting_ext_info_body;
        builder.get_stranger_conversation_body = this.get_stranger_conversation_body;
        builder.get_stranger_messages_body = this.get_stranger_messages_body;
        builder.batch_delete_stranger_conversation_body = this.batch_delete_stranger_conversation_body;
        builder.participants_read_index_body = this.participants_read_index_body;
        builder.participants_min_index_body = this.participants_min_index_body;
        builder.get_upload_token_body = this.get_upload_token_body;
        builder.get_media_urls_body = this.get_media_urls_body;
        builder.get_ticket_body = this.get_ticket_body;
        builder.get_conversation_list_body = this.get_conversation_list_body;
        builder.broadcast_send_message_body = this.broadcast_send_message_body;
        builder.broadcast_recv_message_body = this.broadcast_recv_message_body;
        builder.broadcast_user_counter_body = this.broadcast_user_counter_body;
        builder.create_voip_body = this.create_voip_body;
        builder.call_voip_body = this.call_voip_body;
        builder.update_voip_body = this.update_voip_body;
        builder.profile_get_info = this.profile_get_info;
        builder.report_client_metrics_body = this.report_client_metrics_body;
        builder.get_configs_body = this.get_configs_body;
        builder.block_members_body = this.block_members_body;
        builder.block_conversation_body = this.block_conversation_body;
        builder.modify_message_ext_body = this.modify_message_ext_body;
        builder.get_conversation_audit_switch_body = this.get_conversation_audit_switch_body;
        builder.update_conversation_audit_switch_body = this.update_conversation_audit_switch_body;
        builder.send_conversation_apply_body = this.send_conversation_apply_body;
        builder.ack_conversation_apply_body = this.ack_conversation_apply_body;
        builder.get_conversation_audit_list_body = this.get_conversation_audit_list_body;
        builder.get_conversation_audit_unread_body = this.get_conversation_audit_unread_body;
        builder.clear_conversation_audit_unread_body = this.clear_conversation_audit_unread_body;
        builder.get_blocklist_body = this.get_blocklist_body;
        builder.set_blocklist_body = this.set_blocklist_body;
        builder.check_in_blocklist_body = this.check_in_blocklist_body;
        builder.get_message_info_by_index_v2_body = this.get_message_info_by_index_v2_body;
        builder.mark_message_body = this.mark_message_body;
        builder.pull_mark_message_body = this.pull_mark_message_body;
        builder.batch_get_conversation_participants_readindex = this.batch_get_conversation_participants_readindex;
        builder.get_recent_message_body = this.get_recent_message_body;
        builder.get_cmd_message_body = this.get_cmd_message_body;
        builder.get_message_info_by_index_v2_range_body = this.get_message_info_by_index_v2_range_body;
        builder.batch_get_conversation_audit_unread_body = this.batch_get_conversation_audit_unread_body;
        builder.message_by_init = this.message_by_init;
        builder.previewer_messages_in_conversation_body = this.previewer_messages_in_conversation_body;
        builder.previewer_get_conversation_info_list_body = this.previewer_get_conversation_info_list_body;
        builder.send_friend_apply_body = this.send_friend_apply_body;
        builder.get_friend_apply_list_body = this.get_friend_apply_list_body;
        builder.get_friend_receive_apply_list_body = this.get_friend_receive_apply_list_body;
        builder.reply_friend_apply_body = this.reply_friend_apply_body;
        builder.get_friend_list_body = this.get_friend_list_body;
        builder.delete_friend_body = this.delete_friend_body;
        builder.profile_batch_get_info_body = this.profile_batch_get_info_body;
        builder.profile_search_info_body = this.profile_search_info_body;
        builder.mark_msg_unread_count_report = this.mark_msg_unread_count_report;
        builder.mark_msg_get_unread_count = this.mark_msg_get_unread_count;
        builder.batch_unmark_message = this.batch_unmark_message;
        builder.client_batch_ack_body = this.client_batch_ack_body;
        builder.join_voip_body = this.join_voip_body;
        builder.audio_recognition_body = this.audio_recognition_body;
        builder.global_message_search_body = this.global_message_search_body;
        builder.conversation_core_search_body = this.conversation_core_search_body;
        builder.conversation_message_search_body = this.conversation_message_search_body;
        builder.conversation_message_pre_view_body = this.conversation_message_pre_view_body;
        builder.is_convs_member_body = this.is_convs_member_body;
        builder.multi_ack_conversation_apply_body = this.multi_ack_conversation_apply_body;
        builder.get_tag_meta_info_body = this.get_tag_meta_info_body;
        builder.set_conversation_tag_body = this.set_conversation_tag_body;
        builder.manage_tag_meta_info_body = this.manage_tag_meta_info_body;
        builder.get_conversations_by_tag_body = this.get_conversations_by_tag_body;
        builder.thread_message_by_init = this.thread_message_by_init;
        builder.update_thread_subscribe_status = this.update_thread_subscribe_status;
        builder.get_cmd_message_range_body = this.get_cmd_message_range_body;
        builder.get_group_manager_info = this.get_group_manager_info;
        builder.update_group_info = this.update_group_info;
        builder.get_conversations_checkinfo_v2 = this.get_conversations_checkinfo_v2;
        builder.get_recent_stranger_message = this.get_recent_stranger_message;
        builder.get_user_message = this.get_user_message;
        builder.batch_get_user_convlist_readindex = this.batch_get_user_convlist_readindex;
        builder.conversation_specified_message_list_body = this.conversation_specified_message_list_body;
        builder.get_conversation_core_info_ext_body = this.get_conversation_core_info_ext_body;
        builder.get_conversation_setting_info_ext_body = this.get_conversation_setting_info_ext_body;
        builder.report_conversation_core_info_ext_body = this.report_conversation_core_info_ext_body;
        builder.report_conversation_setting_info_ext_body = this.report_conversation_setting_info_ext_body;
        builder.get_conversation_member_list_body = this.get_conversation_member_list_body;
        builder.batch_get_conversation_member_list_body = this.batch_get_conversation_member_list_body;
        builder.get_recent_cmd_conv = this.get_recent_cmd_conv;
        builder.get_total_unread_count_body = this.get_total_unread_count_body;
        builder.conversation_ping = this.conversation_ping;
        builder.conversation_get_block_member_list = this.conversation_get_block_member_list;
        builder.conversation_online_participants = this.conversation_online_participants;
        builder.get_block_conversation_white_member_list_response_body = this.get_block_conversation_white_member_list_response_body;
        builder.batch_update_block_conversation_white_member_list_response_body = this.batch_update_block_conversation_white_member_list_response_body;
        builder.get_open_convs_body = this.get_open_convs_body;
        builder.get_messages_by_user_with_open_convs_body = this.get_messages_by_user_with_open_convs_body;
        builder.get_user_message_with_open_convs_body = this.get_user_message_with_open_convs_body;
        builder.get_user_conversations_by_tag_body = this.get_user_conversations_by_tag_body;
        builder.set_user_all_conversations_settings_body = this.set_user_all_conversations_settings_body;
        builder.conversation_online_count_response_body = this.conversation_online_count_response_body;
        builder.member_info_response_body = this.member_info_response_body;
        builder.batch_account_response_body = this.batch_account_response_body;
        builder.cancel_account_response_body = this.cancel_account_response_body;
        builder.check_token_response_body = this.check_token_response_body;
        builder.mark_friend_apply_read_response_body = this.mark_friend_apply_read_response_body;
        builder.friend_init_response_body = this.friend_init_response_body;
        builder.list_command_message_response_body = this.list_command_message_response_body;
        builder.update_friend_apply_response_body = this.update_friend_apply_response_body;
        builder.update_friend_response_body = this.update_friend_response_body;
        builder.mass_message_without_command_response_body = this.mass_message_without_command_response_body;
        builder.add_user_to_black_response_body = this.add_user_to_black_response_body;
        builder.remove_user_from_black_response_body = this.remove_user_from_black_response_body;
        builder.user_is_in_my_black_response_body = this.user_is_in_my_black_response_body;
        builder.update_black_user_state_response_body = this.update_black_user_state_response_body;
        builder.get_black_list_response_body = this.get_black_list_response_body;
        builder.set_user_profile_response_body = this.set_user_profile_response_body;
        builder.mark_conversation_response_body = this.mark_conversation_response_body;
        builder.get_conversation_mark_type_response_body = this.get_conversation_mark_type_response_body;
        builder.mark_message_read_response_body = this.mark_message_read_response_body;
        builder.get_message_read_response_body = this.get_message_read_response_body;
        builder.mark_conversation_message_read = this.mark_conversation_message_read;
        builder.clear_conversation_message_response_body = this.clear_conversation_message_response_body;
        builder.get_all_robots_response_body = this.get_all_robots_response_body;
        builder.mark_new_chat_response_body = this.mark_new_chat_response_body;
        builder.get_csb_user_message_body = this.get_csb_user_message_body;
        builder.get_csb_user_message_by_init = this.get_csb_user_message_by_init;
        builder.get_csb_conv_info_body = this.get_csb_conv_info_body;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ResponseBody)) {
            return false;
        }
        ResponseBody responseBody = (ResponseBody) obj;
        if (unknownFields().equals(responseBody.unknownFields()) && Internal.equals(this.send_message_body, responseBody.send_message_body) && Internal.equals(this.messages_per_user_body, responseBody.messages_per_user_body) && Internal.equals(this.messages_per_user_init_v2_body, responseBody.messages_per_user_init_v2_body) && Internal.equals(this.check_messages_per_user_body, responseBody.check_messages_per_user_body) && Internal.equals(this.get_message_by_id_body, responseBody.get_message_by_id_body) && Internal.equals(this.get_messages_by_id_list_body, responseBody.get_messages_by_id_list_body) && Internal.equals(this.messages_in_conversation_body, responseBody.messages_in_conversation_body) && Internal.equals(this.get_messages_checkinfo_in_conversation_body, responseBody.get_messages_checkinfo_in_conversation_body) && Internal.equals(this.get_conversation_messages_by_time_body, responseBody.get_conversation_messages_by_time_body) && Internal.equals(this.send_user_action_body, responseBody.send_user_action_body) && Internal.equals(this.has_new_message_notify, responseBody.has_new_message_notify) && Internal.equals(this.mark_conversation_read_notify, responseBody.mark_conversation_read_notify) && Internal.equals(this.stranger_has_new_message_notify, responseBody.stranger_has_new_message_notify) && Internal.equals(this.has_new_p2p_message_notify, responseBody.has_new_p2p_message_notify) && Internal.equals(this.new_friend_message_notify, responseBody.new_friend_message_notify) && Internal.equals(this.has_new_csb_message_notify, responseBody.has_new_csb_message_notify) && Internal.equals(this.has_new_mass_chat_message_notify, responseBody.has_new_mass_chat_message_notify) && Internal.equals(this.get_conversations_checkinfo_body, responseBody.get_conversations_checkinfo_body) && Internal.equals(this.create_sub_conversation_body, responseBody.create_sub_conversation_body) && Internal.equals(this.get_sub_conversation_body, responseBody.get_sub_conversation_body) && Internal.equals(this.get_sub_conversation_list_body, responseBody.get_sub_conversation_list_body) && Internal.equals(this.batch_delete_conversation_body, responseBody.batch_delete_conversation_body) && Internal.equals(this.clear_conversation_message_v2_body, responseBody.clear_conversation_message_v2_body) && Internal.equals(this.load_deleted_conversation_body, responseBody.load_deleted_conversation_body) && Internal.equals(this.clear_deleted_conversation_body, responseBody.clear_deleted_conversation_body) && Internal.equals(this.restore_deleted_conversation_body, responseBody.restore_deleted_conversation_body) && Internal.equals(this.get_conversation_info_v2_body, responseBody.get_conversation_info_v2_body) && Internal.equals(this.create_conversation_v2_body, responseBody.create_conversation_v2_body) && Internal.equals(this.get_conversation_info_list_v2_body, responseBody.get_conversation_info_list_v2_body) && Internal.equals(this.get_conversation_info_list_by_favorite_v2_body, responseBody.get_conversation_info_list_by_favorite_v2_body) && Internal.equals(this.get_conversation_info_list_by_top_v2_body, responseBody.get_conversation_info_list_by_top_v2_body) && Internal.equals(this.conversation_participants_body, responseBody.conversation_participants_body) && Internal.equals(this.conversation_add_participants_body, responseBody.conversation_add_participants_body) && Internal.equals(this.conversation_remove_participants_body, responseBody.conversation_remove_participants_body) && Internal.equals(this.update_conversation_participant_body, responseBody.update_conversation_participant_body) && Internal.equals(this.batch_update_conversation_participant_body, responseBody.batch_update_conversation_participant_body) && Internal.equals(this.conversation_add_bots_body, responseBody.conversation_add_bots_body) && Internal.equals(this.conversation_remove_bots_body, responseBody.conversation_remove_bots_body) && Internal.equals(this.conversation_update_bot_body, responseBody.conversation_update_bot_body) && Internal.equals(this.recall_message_body, responseBody.recall_message_body) && Internal.equals(this.modify_message_property_body, responseBody.modify_message_property_body) && Internal.equals(this.set_conversation_core_info_body, responseBody.set_conversation_core_info_body) && Internal.equals(this.upsert_conversation_core_ext_info_body, responseBody.upsert_conversation_core_ext_info_body) && Internal.equals(this.set_conversation_setting_info_body, responseBody.set_conversation_setting_info_body) && Internal.equals(this.upsert_conversation_setting_ext_info_body, responseBody.upsert_conversation_setting_ext_info_body) && Internal.equals(this.batch_upsert_conversation_setting_ext_info_body, responseBody.batch_upsert_conversation_setting_ext_info_body) && Internal.equals(this.get_stranger_conversation_body, responseBody.get_stranger_conversation_body) && Internal.equals(this.get_stranger_messages_body, responseBody.get_stranger_messages_body) && Internal.equals(this.batch_delete_stranger_conversation_body, responseBody.batch_delete_stranger_conversation_body) && Internal.equals(this.participants_read_index_body, responseBody.participants_read_index_body) && Internal.equals(this.participants_min_index_body, responseBody.participants_min_index_body) && Internal.equals(this.get_upload_token_body, responseBody.get_upload_token_body) && Internal.equals(this.get_media_urls_body, responseBody.get_media_urls_body) && Internal.equals(this.get_ticket_body, responseBody.get_ticket_body) && Internal.equals(this.get_conversation_list_body, responseBody.get_conversation_list_body) && Internal.equals(this.broadcast_send_message_body, responseBody.broadcast_send_message_body) && Internal.equals(this.broadcast_recv_message_body, responseBody.broadcast_recv_message_body) && Internal.equals(this.broadcast_user_counter_body, responseBody.broadcast_user_counter_body) && Internal.equals(this.create_voip_body, responseBody.create_voip_body) && Internal.equals(this.call_voip_body, responseBody.call_voip_body) && Internal.equals(this.update_voip_body, responseBody.update_voip_body) && Internal.equals(this.profile_get_info, responseBody.profile_get_info) && Internal.equals(this.report_client_metrics_body, responseBody.report_client_metrics_body) && Internal.equals(this.get_configs_body, responseBody.get_configs_body) && Internal.equals(this.block_members_body, responseBody.block_members_body) && Internal.equals(this.block_conversation_body, responseBody.block_conversation_body) && Internal.equals(this.modify_message_ext_body, responseBody.modify_message_ext_body) && Internal.equals(this.get_conversation_audit_switch_body, responseBody.get_conversation_audit_switch_body) && Internal.equals(this.update_conversation_audit_switch_body, responseBody.update_conversation_audit_switch_body) && Internal.equals(this.send_conversation_apply_body, responseBody.send_conversation_apply_body) && Internal.equals(this.ack_conversation_apply_body, responseBody.ack_conversation_apply_body) && Internal.equals(this.get_conversation_audit_list_body, responseBody.get_conversation_audit_list_body) && Internal.equals(this.get_conversation_audit_unread_body, responseBody.get_conversation_audit_unread_body) && Internal.equals(this.clear_conversation_audit_unread_body, responseBody.clear_conversation_audit_unread_body) && Internal.equals(this.get_blocklist_body, responseBody.get_blocklist_body) && Internal.equals(this.set_blocklist_body, responseBody.set_blocklist_body) && Internal.equals(this.check_in_blocklist_body, responseBody.check_in_blocklist_body) && Internal.equals(this.get_message_info_by_index_v2_body, responseBody.get_message_info_by_index_v2_body) && Internal.equals(this.mark_message_body, responseBody.mark_message_body) && Internal.equals(this.pull_mark_message_body, responseBody.pull_mark_message_body) && Internal.equals(this.batch_get_conversation_participants_readindex, responseBody.batch_get_conversation_participants_readindex) && Internal.equals(this.get_recent_message_body, responseBody.get_recent_message_body) && Internal.equals(this.get_cmd_message_body, responseBody.get_cmd_message_body) && Internal.equals(this.get_message_info_by_index_v2_range_body, responseBody.get_message_info_by_index_v2_range_body) && Internal.equals(this.batch_get_conversation_audit_unread_body, responseBody.batch_get_conversation_audit_unread_body) && Internal.equals(this.message_by_init, responseBody.message_by_init) && Internal.equals(this.previewer_messages_in_conversation_body, responseBody.previewer_messages_in_conversation_body) && Internal.equals(this.previewer_get_conversation_info_list_body, responseBody.previewer_get_conversation_info_list_body) && Internal.equals(this.send_friend_apply_body, responseBody.send_friend_apply_body) && Internal.equals(this.get_friend_apply_list_body, responseBody.get_friend_apply_list_body) && Internal.equals(this.get_friend_receive_apply_list_body, responseBody.get_friend_receive_apply_list_body) && Internal.equals(this.reply_friend_apply_body, responseBody.reply_friend_apply_body) && Internal.equals(this.get_friend_list_body, responseBody.get_friend_list_body) && Internal.equals(this.delete_friend_body, responseBody.delete_friend_body) && Internal.equals(this.profile_batch_get_info_body, responseBody.profile_batch_get_info_body) && Internal.equals(this.profile_search_info_body, responseBody.profile_search_info_body) && Internal.equals(this.mark_msg_unread_count_report, responseBody.mark_msg_unread_count_report) && Internal.equals(this.mark_msg_get_unread_count, responseBody.mark_msg_get_unread_count) && Internal.equals(this.batch_unmark_message, responseBody.batch_unmark_message) && Internal.equals(this.client_batch_ack_body, responseBody.client_batch_ack_body) && Internal.equals(this.join_voip_body, responseBody.join_voip_body) && Internal.equals(this.audio_recognition_body, responseBody.audio_recognition_body) && Internal.equals(this.global_message_search_body, responseBody.global_message_search_body) && Internal.equals(this.conversation_core_search_body, responseBody.conversation_core_search_body) && Internal.equals(this.conversation_message_search_body, responseBody.conversation_message_search_body) && Internal.equals(this.conversation_message_pre_view_body, responseBody.conversation_message_pre_view_body) && Internal.equals(this.is_convs_member_body, responseBody.is_convs_member_body) && Internal.equals(this.multi_ack_conversation_apply_body, responseBody.multi_ack_conversation_apply_body) && Internal.equals(this.get_tag_meta_info_body, responseBody.get_tag_meta_info_body) && Internal.equals(this.set_conversation_tag_body, responseBody.set_conversation_tag_body) && Internal.equals(this.manage_tag_meta_info_body, responseBody.manage_tag_meta_info_body) && Internal.equals(this.get_conversations_by_tag_body, responseBody.get_conversations_by_tag_body) && Internal.equals(this.thread_message_by_init, responseBody.thread_message_by_init) && Internal.equals(this.update_thread_subscribe_status, responseBody.update_thread_subscribe_status) && Internal.equals(this.get_cmd_message_range_body, responseBody.get_cmd_message_range_body) && Internal.equals(this.get_group_manager_info, responseBody.get_group_manager_info) && Internal.equals(this.update_group_info, responseBody.update_group_info) && Internal.equals(this.get_conversations_checkinfo_v2, responseBody.get_conversations_checkinfo_v2) && Internal.equals(this.get_recent_stranger_message, responseBody.get_recent_stranger_message) && Internal.equals(this.get_user_message, responseBody.get_user_message) && Internal.equals(this.batch_get_user_convlist_readindex, responseBody.batch_get_user_convlist_readindex) && Internal.equals(this.conversation_specified_message_list_body, responseBody.conversation_specified_message_list_body) && Internal.equals(this.get_conversation_core_info_ext_body, responseBody.get_conversation_core_info_ext_body) && Internal.equals(this.get_conversation_setting_info_ext_body, responseBody.get_conversation_setting_info_ext_body) && Internal.equals(this.report_conversation_core_info_ext_body, responseBody.report_conversation_core_info_ext_body) && Internal.equals(this.report_conversation_setting_info_ext_body, responseBody.report_conversation_setting_info_ext_body) && Internal.equals(this.get_conversation_member_list_body, responseBody.get_conversation_member_list_body) && Internal.equals(this.batch_get_conversation_member_list_body, responseBody.batch_get_conversation_member_list_body) && Internal.equals(this.get_recent_cmd_conv, responseBody.get_recent_cmd_conv) && Internal.equals(this.get_total_unread_count_body, responseBody.get_total_unread_count_body) && Internal.equals(this.conversation_ping, responseBody.conversation_ping) && Internal.equals(this.conversation_get_block_member_list, responseBody.conversation_get_block_member_list) && Internal.equals(this.conversation_online_participants, responseBody.conversation_online_participants) && Internal.equals(this.get_block_conversation_white_member_list_response_body, responseBody.get_block_conversation_white_member_list_response_body) && Internal.equals(this.batch_update_block_conversation_white_member_list_response_body, responseBody.batch_update_block_conversation_white_member_list_response_body) && Internal.equals(this.get_open_convs_body, responseBody.get_open_convs_body) && Internal.equals(this.get_messages_by_user_with_open_convs_body, responseBody.get_messages_by_user_with_open_convs_body) && Internal.equals(this.get_user_message_with_open_convs_body, responseBody.get_user_message_with_open_convs_body) && Internal.equals(this.get_user_conversations_by_tag_body, responseBody.get_user_conversations_by_tag_body) && Internal.equals(this.set_user_all_conversations_settings_body, responseBody.set_user_all_conversations_settings_body) && Internal.equals(this.conversation_online_count_response_body, responseBody.conversation_online_count_response_body) && Internal.equals(this.member_info_response_body, responseBody.member_info_response_body) && Internal.equals(this.batch_account_response_body, responseBody.batch_account_response_body) && Internal.equals(this.cancel_account_response_body, responseBody.cancel_account_response_body) && Internal.equals(this.check_token_response_body, responseBody.check_token_response_body) && Internal.equals(this.mark_friend_apply_read_response_body, responseBody.mark_friend_apply_read_response_body) && Internal.equals(this.friend_init_response_body, responseBody.friend_init_response_body) && Internal.equals(this.list_command_message_response_body, responseBody.list_command_message_response_body) && Internal.equals(this.update_friend_apply_response_body, responseBody.update_friend_apply_response_body) && Internal.equals(this.update_friend_response_body, responseBody.update_friend_response_body) && Internal.equals(this.mass_message_without_command_response_body, responseBody.mass_message_without_command_response_body) && Internal.equals(this.add_user_to_black_response_body, responseBody.add_user_to_black_response_body) && Internal.equals(this.remove_user_from_black_response_body, responseBody.remove_user_from_black_response_body) && Internal.equals(this.user_is_in_my_black_response_body, responseBody.user_is_in_my_black_response_body) && Internal.equals(this.update_black_user_state_response_body, responseBody.update_black_user_state_response_body) && Internal.equals(this.get_black_list_response_body, responseBody.get_black_list_response_body) && Internal.equals(this.set_user_profile_response_body, responseBody.set_user_profile_response_body) && Internal.equals(this.mark_conversation_response_body, responseBody.mark_conversation_response_body) && Internal.equals(this.get_conversation_mark_type_response_body, responseBody.get_conversation_mark_type_response_body) && Internal.equals(this.mark_message_read_response_body, responseBody.mark_message_read_response_body) && Internal.equals(this.get_message_read_response_body, responseBody.get_message_read_response_body) && Internal.equals(this.mark_conversation_message_read, responseBody.mark_conversation_message_read) && Internal.equals(this.clear_conversation_message_response_body, responseBody.clear_conversation_message_response_body) && Internal.equals(this.get_all_robots_response_body, responseBody.get_all_robots_response_body) && Internal.equals(this.mark_new_chat_response_body, responseBody.mark_new_chat_response_body) && Internal.equals(this.get_csb_user_message_body, responseBody.get_csb_user_message_body) && Internal.equals(this.get_csb_user_message_by_init, responseBody.get_csb_user_message_by_init) && Internal.equals(this.get_csb_conv_info_body, responseBody.get_csb_conv_info_body)) {
            return true;
        }
        return false;
    }
}
