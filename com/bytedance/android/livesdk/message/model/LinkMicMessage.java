package com.bytedance.android.livesdk.message.model;

import X.C2435009Zh;
import X.C2566809ux;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.AudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ITeamFightJoinTeamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.JoinChannelData;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkmicMediaInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.MessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.AnchorLinkmicInfo;
import com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerGame;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BanUser;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.LinkMicMethod")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicMessageBridge>, ILinkMicMessageBridge {

    @SerializedName("invite_open_id")
    public String InviteOpenId;

    @SerializedName("access_key")
    public String accessKey;

    @SerializedName("ack_message")
    public String ackMessage;

    @SerializedName("action_source")
    public AudienceActionSource actionSource;

    @SerializedName("anchor_linkmic_id")
    public int anchorLinkMicId;

    @SerializedName("anchor_linkmic_id_str")
    public String anchorLinkMicIdStr;

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("app_sign")
    public String appSign;

    @SerializedName("backup_anchor_linkmic_info")
    public AnchorLinkmicInfo backupInfo;

    @SerializedName("ban_anchor_info")
    public BanUser banAnchorInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("chorus_accompaniment_info")
    public C2435009Zh chorusAccompanimentInfo;

    @SerializedName("chorus_cdn_info")
    public C2566809ux chorusCDNInfo;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("confluence_type")
    public int confluenceType;

    @SerializedName("control_type")
    public int controlType;
    public final transient FlexModelDelegate<ILinkMicMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicMessageBridge.class, this);

    @SerializedName("dimension")
    public int dimension;

    @SerializedName("duration")
    public int duration;

    @SerializedName("end_reason")
    public int endReason;

    @SerializedName("fan_ticket")
    public long fanTicket;

    @SerializedName("from_open_id")
    public String fromOpenId;

    @SerializedName("from_room_id")
    public long fromRoomId;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("function_type")
    public String functionType2;

    @SerializedName("game_barrage_linker_finish_reason")
    public String gameBarrageLinkerFinishReason;

    @SerializedName("link_game_info")
    public LinkerGame gameInfo;

    @SerializedName("game_invite_info")
    public GameInviteInfo gameInviteInfo;

    @SerializedName("rival_anchor_id")
    public long guestId;

    @SerializedName("guest_linkmic_info")
    public LinkmicMediaInfo guestLinkMicInfo;

    @SerializedName("rival_anchor_open_id")
    public String guestOpenId;

    @SerializedName("source")
    public int initSource;

    @SerializedName("invite_image")
    public IImageModel inviteImage;

    @SerializedName("invite_message")
    public Text inviteMsg;

    @SerializedName("invite_prompt")
    public String invitePrompt;

    @SerializedName("invite_subtitle")
    public String inviteSubtitle;

    @SerializedName("invite_type")
    public int inviteType;

    @SerializedName("invite_uid")
    public long inviteUid;

    @SerializedName("inviter_rival_extra")
    public RivalExtraInfo inviterRivalExtra;

    @SerializedName("invitor_info")
    public InvitorInfo invitorInfo;

    @SerializedName("support_update_link_type")
    public boolean isSupportCamera;

    @SerializedName("join_channel_data")
    public JoinChannelData joinChannelData;

    @SerializedName("join_teamfight_info")
    public ITeamFightJoinTeamInfo joinTeamFightInfo;

    @SerializedName("kick_out_source")
    public int kickOutSource;

    @SerializedName("layout")
    public int layout;

    @SerializedName("link_duration")
    public long linkDuration;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("linked_list_users")
    public List<AnchorLinkUser> linkedListUsers;

    @SerializedName("linker_base_info")
    public LinkerBaseInfo linkerBaseInfo;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> linkerContentMap;

    @SerializedName("linker_session_id")
    public String linkerSessionId;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("locked_positions")
    public List<LinkmicPositionItem> lockedPositions;

    @SerializedName("channel_id")
    public long mChannelId;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int mType;

    @SerializedName("mcu_content")
    public MCUContent mcuContent;

    @SerializedName("msg_board_item")
    public MessageBoardInfo messageBoardInfo;

    @SerializedName("multi_channel_info")
    public MultiChannelInfo multiChannelInfo;

    @SerializedName("multi_live_core_info")
    public MultiLiveCoreInfo multiLiveCoreInfo;

    @SerializedName("multi_rtc_info")
    public MultiRtcInfo multiRtcInfo;

    @SerializedName("open_id")
    public String openId;

    @SerializedName("init_source")
    public String openSource;

    @SerializedName("paid_count")
    public long paidCount;

    @SerializedName("play_modes")
    public List<Integer> playModes;

    @SerializedName("prompts")
    public String prompts;

    @SerializedName("push_rtc_type")
    public int pushRtcType;

    @SerializedName("remote_linker_session_id")
    public String remoteLinkerSessionId;

    @SerializedName("answer")
    public int reply;

    @SerializedName("reply_prompts")
    public String replyPrompts;

    @SerializedName("reply_type")
    public int replyType;

    @SerializedName("rival_linkmic_id")
    public long rivalLinkmicId;

    @SerializedName("rival_linkmic_id_str")
    public String rivalLinkmicIdStr;

    @SerializedName("rtc_app_id")
    public String rtcAppId;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("sec_from_user_id")
    public String secFromUserId;

    @SerializedName("sec_to_user_id")
    public String secToUserId;

    @SerializedName("start_time_ms")
    public long startTimeMs;

    @SerializedName("sub_scene")
    public int subScene;

    @SerializedName("sub_type")
    public long subType;

    @IgnoreProtoFieldCheck
    @SerializedName("switch_to_silence")
    public boolean switchToSilence;

    @SerializedName("theme")
    public String theme;

    @SerializedName("to_open_id")
    public String toOpenId;

    @SerializedName("to_user_id")
    public long toUserId;

    @SerializedName("total_linkmic_fan_ticket")
    public long totalFanTicket;

    @SerializedName("ui_layout")
    public int uiLayout;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("vendor")
    public int vendor;

    @SerializedName("version")
    public long version;

    @SerializedName("win")
    public boolean win;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public long getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge, X.C0C9G
    public long getType() {
        return this.mType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getAckMessage() {
        return this.ackMessage;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IAudienceActionSource getActionSource() {
        return this.actionSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IAnchorLinkmicInfo getBackupInfo() {
        return this.backupInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IBanUser getBanAnchorInfo() {
        return this.banAnchorInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public long getChannelId() {
        return this.mChannelId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public C2435009Zh getChorusAccompanimentInfo() {
        return this.chorusAccompanimentInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public C2566809ux getChorusCDNInfo() {
        return this.chorusCDNInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public ClientUIInfo getClientUIInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getControlType() {
        return this.controlType;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getFunctionType2() {
        return this.functionType2;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getGameBarrageLinkerFinishReason() {
        return this.gameBarrageLinkerFinishReason;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public GameInviteInfo getGameInviteInfo() {
        return this.gameInviteInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public ILinkmicMediaInfoBridge getGuestLinkMicInfo() {
        return this.guestLinkMicInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getInitSource() {
        return this.initSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IImageModel getInviteImage() {
        return this.inviteImage;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IText getInviteMsg() {
        return this.inviteMsg;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getInvitePrompt() {
        return this.invitePrompt;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getInviteSubtitle() {
        return this.inviteSubtitle;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IInvitorInfo getInvitorInfo() {
        return this.invitorInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public JoinChannelData getJoinChannelData() {
        return this.joinChannelData;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public ITeamFightJoinTeamInfo getJoinTeamFightInfo() {
        return this.joinTeamFightInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getKickOutSource() {
        return this.kickOutSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getLayout() {
        return this.layout;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public long getLinkDuration() {
        return this.linkDuration;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public ILinkerGame getLinkGameInfo() {
        return this.gameInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getLinkType() {
        return this.linkType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public ILinkerBaseInfo getLinkerBaseInfo() {
        return this.linkerBaseInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getLinkerSessionId() {
        return this.linkerSessionId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public List<LinkmicPositionItem> getLockedPositions() {
        return this.lockedPositions;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IMCUContent getMcuContent() {
        return this.mcuContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IMessageBoardInfo getMessageBoardInfo() {
        return this.messageBoardInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IMultiLiveCoreInfoBridge getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getOpenSource() {
        return this.openSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public long getPaidCount() {
        return this.paidCount;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public List<Integer> getPlayModes() {
        return this.playModes;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getPrompts() {
        return this.prompts;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getPushRtcType() {
        return this.pushRtcType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getRemoteLinkerSessionId() {
        return this.remoteLinkerSessionId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getReplyPrompts() {
        return this.replyPrompts;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getReplyType() {
        return this.replyType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getRivalLinkmicIdStr() {
        return this.rivalLinkmicIdStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getSecFromUserId() {
        return this.secFromUserId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public boolean getSwitchToSilence() {
        return this.switchToSilence;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getUiLayout() {
        return this.uiLayout;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public long getVersion() {
        return this.version;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public boolean isSupportCamera() {
        return this.isSupportCamera;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public List<IAnchorLinkUserBridge> getLinkedListUsers() {
        return new ArrayList(this.linkedListUsers);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return KotlinTypeUtilsKt.LIZIZ(this.linkerContentMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getSceneLayoutInfo() {
        return sceneLayoutInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public int getValidScene() {
        int i = this.scene;
        if (i != 0) {
            return i;
        }
        return this.subScene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getFromUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.fromUserId), this.fromOpenId);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getGetFromUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.fromUserId), this.fromOpenId);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getToUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.toUserId), this.toOpenId);
    }

    public String getToUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.toUserId), this.toOpenId);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String get_fromUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.fromUserId), this.fromOpenId);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String get_guestId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.guestId), this.guestOpenId);
    }

    public LinkMicMessage() {
        this.type = MessageType.LINK_MIC;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public String getAnchorLinkMicIdStr() {
        String str = this.anchorLinkMicIdStr;
        if (str != null && str.length() != 0) {
            return this.anchorLinkMicIdStr;
        }
        return String.valueOf(this.anchorLinkMicId);
    }

    public String sceneLayoutInfo() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMicMsg{scene=");
        sb.append(this.scene);
        sb.append(", uiLayout=");
        sb.append(this.uiLayout);
        sb.append(", playModes=");
        sb.append(this.playModes);
        sb.append(", supportCamera=");
        sb.append(this.isSupportCamera);
        sb.append(", type=");
        sb.append(getType());
        sb.append(", messageId=");
        sb.append(getMessageId());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setChorusAccompanimentInfo(C2435009Zh c2435009Zh) {
        this.chorusAccompanimentInfo = c2435009Zh;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setChorusCDNInfo(C2566809ux c2566809ux) {
        this.chorusCDNInfo = c2566809ux;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setClientUIInfo(ClientUIInfo clientUIInfo) {
        this.clientUIInfo = clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setInviteImage(IImageModel iImageModel) {
        this.inviteImage = iImageModel;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setInvitePrompt(String str) {
        this.invitePrompt = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setInviteSubtitle(String str) {
        this.inviteSubtitle = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setJoinChannelData(JoinChannelData joinChannelData) {
        this.joinChannelData = joinChannelData;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setLinkerSessionId(String str) {
        this.linkerSessionId = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setPushRtcType(int i) {
        this.pushRtcType = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setRemoteLinkerSessionId(String str) {
        this.remoteLinkerSessionId = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setRivalLinkmicIdStr(String str) {
        this.rivalLinkmicIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setScene(long j) {
        this.scene = (int) j;
    }

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public void setType(int i) {
        this.mType = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public void setUiLayout(int i) {
        this.uiLayout = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public boolean isFromUser(String str) {
        return get_fromUserId().equals(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge
    public boolean isToUser(String str) {
        return getToUserId().equals(str);
    }
}
