package com.bytedance.android.livesdk.message.model;

import X.C0A1S;
import X.C0A6M;
import X.C0AMG;
import X.C0ANH;
import X.C0ANN;
import X.C21248617yr;
import X.C2447009bd;
import X.C2496209jZ;
import X.C262090A8u;
import X.C265500ALx;
import X.InterfaceC21248217yn;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.base.model.data.ILinkRoomFightCancelInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.data.LinkerGuestInviteContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent;
import com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.linker.ILinkerChangePlayModeContent;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent;
import com.bytedance.android.livesdk.message.linker.LinkerChangePlayModeContent;
import com.bytedance.android.livesdk.message.linker.LinkerCloseContent;
import com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestApplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestReplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightCancelInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightUpdateContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAudienceWaitingListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAvatarAuditContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInvitePrepareContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLinkedListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerRemoveWaitingUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUILayoutChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;

@ProtoMessage("webcast.im.LinkMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkerMessageBridge>, ILinkerMessageBridge {

    @SerializedName("anchor_update_layout_content")
    public AnchorUpdateLayoutContent anchorUpdateLayoutContent;
    public C265500ALx audienceEnterMessageExtra;

    @SerializedName("avatar_audit_content")
    public LinkerAvatarAuditContent avatarAuditContent;
    public C0ANN battleLinkerInviteMessageExtra;

    @SerializedName("cross_room_rtc_info_content")
    public CrossRoomRTCInfoContent crossRoomRTCInfoContent;
    public final transient FlexModelDelegate<ILinkerMessageBridge> delegate = new FlexModelDelegate<>(ILinkerMessageBridge.class, this);

    @SerializedName("linker_enlarge_update_content")
    public C2496209jZ enlargeUpdateContent;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extraStr;

    @SerializedName("cross_room_link_cancel_invite_content")
    public LinkRoomFightCancelInviteContent linkRoomFightCancelInviteContent;

    @SerializedName("cross_room_link_invite_content")
    public LinkRoomFightInviteContent linkRoomFightInviteContent;

    @SerializedName("cross_room_link_reply_content")
    public LinkRoomFightReplyContent linkRoomFightReplyContent;

    @SerializedName("apply_rank_change_content")
    public C2447009bd linkerApplyRankChangeContent;

    @SerializedName("audience_waiting_list_change")
    public LinkerAudienceWaitingListChangeContent linkerAudienceWaitingListChangeContent;

    @SerializedName("linker_base_info")
    public LinkerBaseInfo linkerBaseInfo;

    @SerializedName("linker_battle_connect_content")
    public LinkerBattleConnectContent linkerBattleConnectContent;

    @SerializedName("change_media_content")
    public LinkerChangeMediaInfoContent linkerChangeMediaInfoContent;

    @SerializedName("linker_client_ui_info_change_content")
    public ILinkerClientUIInfoChangeContent linkerClientUIInfoChangeContent;

    @SerializedName("linker_confirm_unsilence_content")
    public LinkerConfirmUnsilenceContent linkerConfirmUnsilenceContent;

    @SerializedName("cross_room_update_content")
    public LinkRoomFightUpdateContent linkerCrossRoomUpdateContent;

    @SerializedName("degrade_alert_content")
    public LinkerDegradeAlertContent linkerDegradeAlertContent;

    @SerializedName("enlarge_guest_apply_content")
    public LinkerEnlargeGuestApplyContent linkerEnlargeGuestApplyContent;

    @SerializedName("enlarge_guest_invite_content")
    public LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent;

    @SerializedName("enlarge_guest_reply_content")
    public LinkerEnlargeGuestReplyContent linkerEnlargeGuestReplyContent;

    @SerializedName("init_chat_room_content")
    public C0A1S linkerInitChatRoomContent;

    @SerializedName("prepare_apply_content")
    public LinkerInvitePrepareContent linkerInvitePrepareContent;

    @SerializedName("linker_prepare_invite_content")
    public LinkerPrepareInviteContent linkerPrepareInviteContent;

    @SerializedName("linker_prepare_reply_content")
    public LinkerPrepareReplyContent linkerPrepareReplyContent;

    @SerializedName("linker_remove_waiting_user_content")
    public LinkerRemoveWaitingUserContent linkerRemoveWaitingUserContent;

    @SerializedName("linker_resume_apply_content")
    public LinkerResumeApplyContent linkerResumeApplyContent;

    @SerializedName("linker_resume_audience_content")
    public LinkerResumeAudienceContent linkerResumeAudienceContent;

    @SerializedName("linker_ui_layout_change_content")
    public LinkerUILayoutChangeContent linkerUILayoutChangeContent;

    @SerializedName("anchor_stream_switch_content")
    public LinkerAnchorStreamSwitchContent mAnchorStreamSwitchContent;

    @SerializedName("apply_strong_reminder_content")
    public LinkerApplyStrongReminderContent mApplyStrongReminderContent;

    @SerializedName("change_play_mode_content")
    public LinkerChangePlayModeContent mChangePlayModeContent;

    @SerializedName("click_screen_content")
    public C0ANH mClickScreen;

    @SerializedName("close_content")
    public LinkerCloseContent mClose;

    @SerializedName("create_content")
    public C0AMG mCreate;

    @SerializedName("enter_content")
    public LinkerEnterContent mEnter;

    @SerializedName("follow_strong_guide_content")
    public LinkerFollowStrongGuideContent mFollowStrongGuideContent;

    @SerializedName("exit_cast_screen_content")
    public C0A6M mGuestExitCastScreenContent;

    @SerializedName("guest_invite_content")
    public LinkerGuestInviteContent mGuestInviteContent;

    @SerializedName("invite_content")
    public LinkerInviteContent mInvite;

    @SerializedName("kick_out_content")
    public LinkerKickOutContent mKickOut;

    @SerializedName("leave_content")
    public LinkerLeaveContent mLeave;

    @SerializedName("linked_list_change_content")
    public LinkerLinkedListChangeContent mLinkedListChange;

    @SerializedName("linker_id")
    public long mLinkerId;

    @SerializedName("sys_kick_out_content")
    public LinkerSysKickOutContent mLinkerSysKickOutContent;

    @SerializedName("violation_reminder_content")
    public C262090A8u mLinkerViolationReminderContent;

    @SerializedName("lock_position_content")
    public LinkerLockPositionContent mLockPositionContent;

    @SerializedName("low_balance_for_paid_linkmic_content")
    public LinkerLowBalanceForPaidLinkmicContent mLowBalanceForPaidLinkContent;

    @SerializedName("reply_content")
    public LinkerReplyContent mReply;

    @SerializedName(Scene.SCENE_SERVICE)
    public int mScene;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int mType;

    @SerializedName("update_link_type_apply_content")
    public LinkerUpdateLinkTypeApplyContent mUpdateLinkTypeApplyContent;

    @SerializedName("update_link_type_reply_content")
    public LinkerUpdateLinkTypeReplyContent mUpdateLinkTypeReplyContent;

    @SerializedName("update_user_content")
    public LinkerUpdateUserContent mUpdateUser;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("rtc_action_content")
    public ILinkerRTCActionContent rtcActionContent;

    @SerializedName("update_link_type_force_open_camera_content")
    public ILinkerUpdateLinkTypeForceOpenCameraContent updateLinkTypeForceOpenCameraContent;

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public long getScene() {
        return this.mScene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public long getType() {
        return this.mType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerAnchorStreamSwitchContent getAnchorStreamSwitchContent() {
        return this.mAnchorStreamSwitchContent;
    }

    public AnchorUpdateLayoutContent getAnchorUpdateLayoutContent() {
        return this.anchorUpdateLayoutContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerApplyStrongReminderContent getApplyStrongReminderContent() {
        return this.mApplyStrongReminderContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerAudienceWaitingListChangeContent getAudienceWaitingListChangeContent() {
        return this.linkerAudienceWaitingListChangeContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerAvatarAuditContent getAvatarAuditContent() {
        return this.avatarAuditContent;
    }

    public CrossRoomRTCInfoContent getCrossRoomRTCInfoContent() {
        return this.crossRoomRTCInfoContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkerMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerEnterContentBridge getEnter() {
        return this.mEnter;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public String getExtraStr() {
        return this.extraStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public int getFromChannelFlex() {
        return this.fromChannel;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerGuestInviteContent getGuestInviteContent() {
        return this.mGuestInviteContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerLeaveContentBridge getLeave() {
        return this.mLeave;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkRoomFightCancelInviteContent getLinkRoomFightCancelInviteContent() {
        return this.linkRoomFightCancelInviteContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkRoomFightInviteContent getLinkRoomFightInviteContent() {
        return this.linkRoomFightInviteContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkRoomFightReplyContent getLinkRoomFightReplyContent() {
        return this.linkRoomFightReplyContent;
    }

    public C2447009bd getLinkerApplyRankChangeContent() {
        return this.linkerApplyRankChangeContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerBaseInfo getLinkerBaseInfo() {
        return this.linkerBaseInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerBattleConnectContent getLinkerBattleConnectContent() {
        return this.linkerBattleConnectContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerChangeMediaInfoContent getLinkerChangeMediaInfoContent() {
        return this.linkerChangeMediaInfoContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerClientUIInfoChangeContent getLinkerClientUIInfoChangeContent() {
        return this.linkerClientUIInfoChangeContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerConfirmUnsilenceContent getLinkerConfirmUnsilenceContent() {
        return this.linkerConfirmUnsilenceContent;
    }

    public ILinkRoomFightUpdateContent getLinkerCrossRoomUpdateContent() {
        return this.linkerCrossRoomUpdateContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkRoomFightUpdateContent getLinkerCrossRoomUpdateContentExt() {
        return this.linkerCrossRoomUpdateContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerDegradeAlertContent getLinkerDegradeAlertContent() {
        return this.linkerDegradeAlertContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerEnlargeGuestApplyContent getLinkerEnlargeGuestApplyContent() {
        return this.linkerEnlargeGuestApplyContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerEnlargeGuestInviteContent getLinkerEnlargeGuestInviteContent() {
        return this.linkerEnlargeGuestInviteContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerEnlargeGuestReplyContent getLinkerEnlargeGuestReplyContent() {
        return this.linkerEnlargeGuestReplyContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public C2496209jZ getLinkerEnlargeUpdateContent() {
        return this.enlargeUpdateContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public long getLinkerId() {
        return this.mLinkerId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public C0A1S getLinkerInitChatRoomContent() {
        return this.linkerInitChatRoomContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerInvitePrepareContent getLinkerInvitePrepareContent() {
        return this.linkerInvitePrepareContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerPrepareInviteContent getLinkerPrepareInviteContent() {
        return this.linkerPrepareInviteContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerPrepareReplyContent getLinkerPrepareReplyContent() {
        return this.linkerPrepareReplyContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerRemoveWaitingUserContent getLinkerRemoveWaitingUserContent() {
        return this.linkerRemoveWaitingUserContent;
    }

    public LinkerResumeApplyContent getLinkerResumeApplyContent() {
        return this.linkerResumeApplyContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerResumeAudienceContent getLinkerResumeAudienceContent() {
        return this.linkerResumeAudienceContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerUILayoutChangeContent getLinkerUILayoutChangeContent() {
        return this.linkerUILayoutChangeContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerLockPositionContent getLockPositionContent() {
        return this.mLockPositionContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerChangePlayModeContent getMChangePlayModeContent() {
        return this.mChangePlayModeContent;
    }

    public C0ANH getMClickScreen() {
        return this.mClickScreen;
    }

    public LinkerCloseContent getMClose() {
        return this.mClose;
    }

    public C0AMG getMCreate() {
        return this.mCreate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerFollowStrongGuideContent getMFollowStrongGuideContent() {
        return this.mFollowStrongGuideContent;
    }

    public C0A6M getMGuestExitCastScreenContent() {
        return this.mGuestExitCastScreenContent;
    }

    public ILinkerInviteContentBridge getMInvite() {
        return this.mInvite;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerKickOutContent getMKickOut() {
        return this.mKickOut;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerLinkedListChangeContent getMLinkedListChange() {
        return this.mLinkedListChange;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerSysKickOutContent getMLinkerSysKickOutContent() {
        return this.mLinkerSysKickOutContent;
    }

    public C262090A8u getMLinkerViolationReminderContent() {
        return this.mLinkerViolationReminderContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerLowBalanceForPaidLinkmicContent getMLowBalanceForPaidLinkContent() {
        return this.mLowBalanceForPaidLinkContent;
    }

    public LinkerReplyContent getMReply() {
        return this.mReply;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public int getMType() {
        return this.mType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerUpdateUserContent getMUpdateUser() {
        return this.mUpdateUser;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public IPublicAreaCommon getPublicAreaCommon() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerRTCActionContent getRtcActionContent() {
        return this.rtcActionContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public long getTimestampFlex() {
        return this.timestamp;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerUpdateLinkTypeApplyContent getUpdateLinkTypeApplyContent() {
        return this.mUpdateLinkTypeApplyContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public ILinkerUpdateLinkTypeForceOpenCameraContent getUpdateLinkTypeForceOpenCameraContent() {
        return this.updateLinkTypeForceOpenCameraContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerUpdateLinkTypeReplyContent getUpdateLinkTypeReplyContent() {
        return this.mUpdateLinkTypeReplyContent;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (this.mGuestInviteContent != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public LinkerMessage() {
        this.type = MessageType.LINKER;
    }

    public C265500ALx getAudienceEnterMessageExtra() {
        C265500ALx c265500ALx = this.audienceEnterMessageExtra;
        if (c265500ALx != null) {
            return c265500ALx;
        }
        if (TextUtils.isEmpty(this.extraStr)) {
            return null;
        }
        try {
            C265500ALx c265500ALx2 = (C265500ALx) C21248617yr.LIZJ(Base64.decode(this.extraStr, 0), C265500ALx.class);
            this.audienceEnterMessageExtra = c265500ALx2;
            return c265500ALx2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mes.mo.lin23", "gaudenmeex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C0ANN getBattleLinkerInviteMessageExtra() {
        C0ANN c0ann = this.battleLinkerInviteMessageExtra;
        if (c0ann != null) {
            return c0ann;
        }
        String str = this.extraStr;
        if (str == null) {
            return null;
        }
        try {
            C0ANN c0ann2 = (C0ANN) C21248617yr.LIZJ(Base64.decode(str, 0), C0ANN.class);
            this.battleLinkerInviteMessageExtra = c0ann2;
            return c0ann2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mes.mo.lin23", "gbat1lin6inv3meex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkerMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkerMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public long getReceiveNtpTimeFlex(long j) {
        return getReceiveNtpTime(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public void setLinkRoomFightCancelInviteContent(ILinkRoomFightCancelInviteContent iLinkRoomFightCancelInviteContent) {
        this.linkRoomFightCancelInviteContent = (LinkRoomFightCancelInviteContent) ModelXCastToKt.getFlexOriginInstance(iLinkRoomFightCancelInviteContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public void setLinkRoomFightInviteContent(ILinkRoomFightInviteContent iLinkRoomFightInviteContent) {
        this.linkRoomFightInviteContent = (LinkRoomFightInviteContent) ModelXCastToKt.getFlexOriginInstance(iLinkRoomFightInviteContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public void setLinkRoomFightReplyContent(ILinkRoomFightReplyContent iLinkRoomFightReplyContent) {
        this.linkRoomFightReplyContent = (LinkRoomFightReplyContent) ModelXCastToKt.getFlexOriginInstance(iLinkRoomFightReplyContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public void setLinkerCrossRoomUpdateContentExt(ILinkRoomFightUpdateContent iLinkRoomFightUpdateContent) {
        this.linkerCrossRoomUpdateContent = (LinkRoomFightUpdateContent) ModelXCastToKt.getFlexOriginInstance(iLinkRoomFightUpdateContent);
    }
}
