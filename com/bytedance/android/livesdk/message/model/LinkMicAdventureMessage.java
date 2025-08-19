package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCallCancelContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCallInviteContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCardContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureInviteContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventurePairFinishContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventurePairInfoChangeContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventurePlayModeInfoChangeContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureReplyContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureStartContent;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureCardInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventureCardInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePairInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.LinkMicAdventureMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicAdventureMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicAdventureMessage>, ILinkMicAdventureMessage {

    @SerializedName("call_cancel_content")
    public LinkMicAdventureCallCancelContent callCancelContent;

    @SerializedName("call_invite_content")
    public LinkMicAdventureCallInviteContent callInviteContent;

    @SerializedName("call_reply_content")
    public LinkMicAdventureCallReplyContent callReplyContent;

    @SerializedName("card_content")
    public LinkMicAdventureCardContent cardContent;

    @SerializedName("finish_content")
    public LinkMicAdventureFinishContent finishContent;

    @SerializedName("invite_content")
    public LinkMicAdventureInviteContent inviteContent;
    public transient FlexModelDelegate<ILinkMicAdventureMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicAdventureMessage.class, this);

    @SerializedName("msg_type")
    public int msgType;

    @SerializedName("pair_finish_content")
    public LinkMicAdventurePairFinishContent pairFinishContent;

    @SerializedName("pair_info_change")
    public LinkMicAdventurePairInfoChangeContent pairInfoChange;

    @SerializedName("play_mode_info_change")
    public LinkMicAdventurePlayModeInfoChangeContent playModeInfoChange;

    @SerializedName("reply_content")
    public LinkMicAdventureReplyContent replyContent;

    @SerializedName("start_content")
    public LinkMicAdventureStartContent startContent;

    @ProtoMessage("webcast.im.LinkMicAdventureCallCancelContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureCallCancelContent extends FlexModelBase<ILinkMicAdventureCallCancelContent> implements ILinkMicAdventureCallCancelContent {

        @SerializedName("invitee_open_id")
        public String inviteeOpenId;

        @SerializedName("invitee_user_id")
        public long inviteeUserId;

        @SerializedName("pair_id")
        public long pairId;

        @SerializedName("pair_id_str")
        public String pairIdStr;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallCancelContent
        public long getPairId() {
            return this.pairId;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallCancelContent
        public String getPairIdStr() {
            return this.pairIdStr;
        }

        public LinkMicAdventureCallCancelContent() {
            super(ILinkMicAdventureCallCancelContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallCancelContent
        public String getInviteeUserIdString() {
            return UserIdCompat.CC.userId(Long.valueOf(this.inviteeUserId), this.inviteeOpenId);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventureCallInviteContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureCallInviteContent extends FlexModelBase<ILinkMicAdventureCallInviteContent> implements ILinkMicAdventureCallInviteContent {

        @SerializedName("invite_timeout_duration_s")
        public long inviteTimeoutDurationInSecond;

        @SerializedName("inviter_id")
        public long inviterId;

        @SerializedName("inviter_open_id")
        public String inviterOpenId;

        @SerializedName("to_open_id")
        public String toOpenId;

        @SerializedName("to_user_id")
        public long toUserId;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallInviteContent
        public long getInviteTimeoutDurationInSecond() {
            return this.inviteTimeoutDurationInSecond;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallInviteContent
        public long getInviterId() {
            return this.inviterId;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallInviteContent
        public long getToUserId() {
            return this.toUserId;
        }

        public LinkMicAdventureCallInviteContent() {
            super(ILinkMicAdventureCallInviteContent.class);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventureCallReplyContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureCallReplyContent extends FlexModelBase<ILinkMicAdventureCallReplyContent> implements ILinkMicAdventureCallReplyContent {

        @SerializedName("status")
        public int callReplayStatus;

        @SerializedName("inviter_live_core_info")
        public String inviterLiveCoreInfo;

        @SerializedName("inviter_rtc_ext_info")
        public String inviterRtcExtInfo;

        @SerializedName("next_call_time")
        public long nextCallTime;

        @SerializedName("pair_info")
        public AdventurePairInfo pairInfo;

        @SerializedName("to_open_id")
        public String toOpenId;

        @SerializedName("to_user_id")
        public long toUserId;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent
        public int getCallReplayStatus() {
            return this.callReplayStatus;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent
        public String getInviterLiveCoreInfo() {
            return this.inviterLiveCoreInfo;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent
        public String getInviterRtcExtInfo() {
            return this.inviterRtcExtInfo;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent
        public long getNextCallTime() {
            return this.nextCallTime;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent
        public IAdventurePairInfo getPairInfo() {
            return this.pairInfo;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent
        public long getToUserId() {
            return this.toUserId;
        }

        public LinkMicAdventureCallReplyContent() {
            super(ILinkMicAdventureCallReplyContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent
        public String getToUserIdStr() {
            return UserIdCompat.CC.userId(Long.valueOf(this.toUserId), this.toOpenId);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventureCardContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureCardContent extends FlexModelBase<ILinkMicAdventureCardContent> implements ILinkMicAdventureCardContent {

        @SerializedName("card_list")
        public List<AdventureCardInfo> cardList;

        @SerializedName("from_user")
        public AdventureUserInfo fromUser;

        @SerializedName("to_user")
        public AdventureUserInfo toUser;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCardContent
        public List<IAdventureCardInfo> getCardList() {
            return this.cardList;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCardContent
        public IAdventureUserInfo getFromUser() {
            return this.fromUser;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureCardContent
        public IAdventureUserInfo getToUser() {
            return this.toUser;
        }

        public LinkMicAdventureCardContent() {
            super(ILinkMicAdventureCardContent.class);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventureFinishContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureFinishContent extends FlexModelBase<ILinkMicAdventureFinishContent> implements ILinkMicAdventureFinishContent {

        @SerializedName("play_mode_info")
        public AdventurePlayModeInfo adventurePlayModeInfo;

        @SerializedName("audience_join")
        public long audienceJoinCount;

        @SerializedName("duration")
        public long duration;

        @SerializedName("operator_id")
        public long operatorId;

        @SerializedName("operator_open_id")
        public String operatorOpenId;

        @SerializedName("pair_count")
        public long pairCount;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent
        public IAdventurePlayModeInfo getAdventurePlayModeInfo() {
            return this.adventurePlayModeInfo;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent
        public long getAudienceJoinCount() {
            return this.audienceJoinCount;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent
        public long getDuration() {
            return this.duration;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent
        public long getOperatorId() {
            return this.operatorId;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent
        public long getPairCount() {
            return this.pairCount;
        }

        public LinkMicAdventureFinishContent() {
            super(ILinkMicAdventureFinishContent.class);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventureInviteContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureInviteContent extends FlexModelBase<ILinkMicAdventureInviteContent> implements ILinkMicAdventureInviteContent {

        @SerializedName("to_open_id")
        public String toOpenId;

        @SerializedName("to_user_id")
        public long toUserId;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureInviteContent
        public long getToUserId() {
            return this.toUserId;
        }

        public LinkMicAdventureInviteContent() {
            super(ILinkMicAdventureInviteContent.class);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventurePairFinishContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventurePairFinishContent extends FlexModelBase<ILinkMicAdventurePairFinishContent> implements ILinkMicAdventurePairFinishContent {

        @SerializedName("finish_reason")
        public int finishReason;

        @SerializedName("pair_info")
        public AdventurePairInfo pairInfo;

        @SerializedName("toast")
        public String toast;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventurePairFinishContent
        public int getFinishReason() {
            return this.finishReason;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventurePairFinishContent
        public IAdventurePairInfo getPairInfo() {
            return this.pairInfo;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventurePairFinishContent
        public String getToast() {
            return this.toast;
        }

        public LinkMicAdventurePairFinishContent() {
            super(ILinkMicAdventurePairFinishContent.class);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventurePairInfoChangeContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventurePairInfoChangeContent extends FlexModelBase<ILinkMicAdventurePairInfoChangeContent> implements ILinkMicAdventurePairInfoChangeContent {

        @SerializedName("pair_info")
        public AdventurePairInfo pairInfo;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventurePairInfoChangeContent
        public IAdventurePairInfo getPairInfo() {
            return this.pairInfo;
        }

        public LinkMicAdventurePairInfoChangeContent() {
            super(ILinkMicAdventurePairInfoChangeContent.class);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventurePlayModeInfoChangeContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventurePlayModeInfoChangeContent extends FlexModelBase<ILinkMicAdventurePlayModeInfoChangeContent> implements ILinkMicAdventurePlayModeInfoChangeContent {

        @SerializedName("play_mode_info")
        public AdventurePlayModeInfo adventurePlayModeInfo;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventurePlayModeInfoChangeContent
        public IAdventurePlayModeInfo getAdventurePlayModeInfo() {
            return this.adventurePlayModeInfo;
        }

        public LinkMicAdventurePlayModeInfoChangeContent() {
            super(ILinkMicAdventurePlayModeInfoChangeContent.class);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventureReplyContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureReplyContent extends FlexModelBase<ILinkMicAdventureReplyContent> implements ILinkMicAdventureReplyContent {

        @SerializedName("invite_source")
        public String inviteSource;

        @SerializedName("pair_info")
        public AdventurePairInfo pairInfo;

        @SerializedName("status")
        public int replayStatus;

        @SerializedName("to_open_id")
        public String toOpenId;

        @SerializedName("to_user_id")
        public long toUserId;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureReplyContent
        public String getInviteSource() {
            return this.inviteSource;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureReplyContent
        public AdventurePairInfo getPairInfo() {
            return this.pairInfo;
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureReplyContent
        public int getReplayStatus() {
            return this.replayStatus;
        }

        public long getToUserId() {
            return this.toUserId;
        }

        public LinkMicAdventureReplyContent() {
            super(ILinkMicAdventureReplyContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureReplyContent
        public String getFromUserIdString() {
            return UserIdCompat.CC.userId(Long.valueOf(this.toUserId), this.toOpenId);
        }
    }

    @ProtoMessage("webcast.im.LinkMicAdventureStartContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkMicAdventureStartContent extends FlexModelBase<ILinkMicAdventureStartContent> implements ILinkMicAdventureStartContent {

        @SerializedName("play_mode_info")
        public AdventurePlayModeInfo adventurePlayModeInfo;

        @Override // com.bytedance.android.live.base.model.message.ILinkMicAdventureStartContent
        public IAdventurePlayModeInfo getAdventurePlayModeInfo() {
            return this.adventurePlayModeInfo;
        }

        public LinkMicAdventureStartContent() {
            super(ILinkMicAdventureStartContent.class);
        }
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureCallCancelContent getCallCancelContent() {
        return this.callCancelContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureCallInviteContent getCallInviteContent() {
        return this.callInviteContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureCallReplyContent getCallReplyContent() {
        return this.callReplyContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureCardContent getCardContent() {
        return this.cardContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicAdventureMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureFinishContent getFinishContent() {
        return this.finishContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureInviteContent getInviteContent() {
        return this.inviteContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public int getMsgType() {
        return this.msgType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventurePairFinishContent getPairFinishContent() {
        return this.pairFinishContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventurePairInfoChangeContent getPairInfoChange() {
        return this.pairInfoChange;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventurePlayModeInfoChangeContent getPlayModeInfoChange() {
        return this.playModeInfoChange;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureReplyContent getReplyContent() {
        return this.replyContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAdventureMessage
    public ILinkMicAdventureStartContent getStartContent() {
        return this.startContent;
    }

    public LinkMicAdventureMessage() {
        this.type = MessageType.LINK_ADVENTURE_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicAdventureMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicAdventureMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
