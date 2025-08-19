package com.bytedance.android.livesdk.message.model;

import X.C2591009yr;
import X.C2591109ys;
import X.C2595809zd;
import X.C259920A0l;
import X.C259940A0n;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicExplainCardInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.PaidLinkmicExplainCardInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicGuideMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicGuideMessageBridge>, ILinkMicGuideMessageBridge {

    @SerializedName("anchor_info")
    public AnchorGuideInfo anchorGuideInfo;

    @SerializedName("cue_threshold")
    public int audienceLimit;

    @SerializedName("call_to_linkmic_content")
    public C2591009yr callToLinkMicContent;

    @SerializedName("create_group_chat_guide_content")
    public CreateGroupChatGuideContent createGroupChatGuideContent;

    @SerializedName("cross_link_guide_audio_bubble_animation_content")
    public C259920A0l crossLinkGuideAudioBubbleAnimationContent;

    @SerializedName("cross_link_guide_bubble_content")
    public C259940A0n crossLinkGuideBubbleContent;
    public final transient FlexModelDelegate<ILinkMicGuideMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicGuideMessageBridge.class, this);

    @SerializedName("guest_battle_bubble_guide_content")
    public GuestBattleBubbleGuideContent guestBattleBubbleGuideContent;

    @SerializedName("guideline_type")
    public long guidelineType;

    @SerializedName("join_group_chat_guide_content")
    public JoinGroupChatGuideContent joinGroupChatGuideContent;

    @SerializedName("ktv_add_song_guide_content")
    public C2591109ys ktvAddSongGuideContent;

    @SerializedName("linkmic_follow_effect_content")
    public C2595809zd linkmicFollowEffectContent;

    @SerializedName("normal_paid_linkmic_explain_card_content")
    public NormalPaidLinkmicExplainCardContent normalPaidLinkmicExplainCardContent;

    @SerializedName("normal_paid_linkmic_migrate_to_play_content")
    public NormalPaidLinkmicMigrateToPlayContent normalPaidLinkmicMigrateToPlayContent;

    @SerializedName("pk_link_bubble_content")
    public PKLinkBubbleContent pkLinkBubbleContent;

    @SerializedName("play_mode_guide_bubble_content")
    public PlayModeGuideBubbleContent playModeGuideBubbleContent;

    @SerializedName("create_teamfight_guide_content")
    public TeamFightBubbleGuideContent teamFightBubbleGuideContent;

    public static class PKLinkBubbleContent {

        @SerializedName("toast")
        public String toast;
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class AnchorGuideInfo extends FlexModelBase<IAnchorGuideInfo> implements IAnchorGuideInfo {

        @SerializedName("infoList")
        public List<AnchorGuideInfoItem> infoItems;

        @Override // com.bytedance.android.livesdk.message.model.IAnchorGuideInfo
        public List<IAnchorGuideInfoItem> getInfoItems() {
            return this.infoItems;
        }

        public AnchorGuideInfo() {
            super(IAnchorGuideInfo.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class AnchorGuideInfoItem extends FlexModelBase<IAnchorGuideInfoItem> implements IAnchorGuideInfoItem {

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String content;

        @SerializedName("icon")
        public IImageModel iconModel;

        @Override // com.bytedance.android.livesdk.message.model.IAnchorGuideInfoItem
        public String getContent() {
            return this.content;
        }

        @Override // com.bytedance.android.livesdk.message.model.IAnchorGuideInfoItem
        public IImageModel getIconModel() {
            return this.iconModel;
        }

        public AnchorGuideInfoItem() {
            super(IAnchorGuideInfoItem.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class CreateGroupChatGuideContent extends FlexModelBase<ICreateGroupChatGuideContent> implements ICreateGroupChatGuideContent {

        @SerializedName("anchor_id")
        public long anchorID;

        @SerializedName("body_text")
        public String bodyText;

        @SerializedName("header_text")
        public String headerText;

        @Override // com.bytedance.android.livesdk.message.model.ICreateGroupChatGuideContent
        public long getAnchorID() {
            return this.anchorID;
        }

        @Override // com.bytedance.android.livesdk.message.model.ICreateGroupChatGuideContent
        public String getBodyText() {
            return this.bodyText;
        }

        @Override // com.bytedance.android.livesdk.message.model.ICreateGroupChatGuideContent
        public String getHeaderText() {
            return this.headerText;
        }

        public CreateGroupChatGuideContent() {
            super(ICreateGroupChatGuideContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GuestBattleBubbleGuideContent extends FlexModelBase<IGuestBattleBubbleGuideContent> implements IGuestBattleBubbleGuideContent {

        @SerializedName("text")
        public Text text;

        @Override // com.bytedance.android.livesdk.message.model.IGuestBattleBubbleGuideContent
        public IText getText() {
            return this.text;
        }

        public GuestBattleBubbleGuideContent() {
            super(IGuestBattleBubbleGuideContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class JoinGroupChatGuideContent extends FlexModelBase<IJoinGroupChatGuideContent> implements IJoinGroupChatGuideContent {

        @SerializedName("body_text")
        public String bodyText;

        @SerializedName("conversation_id")
        public String conversationID;

        @SerializedName("group_id")
        public Long conversationShortID;

        @IgnoreProtoFieldCheck
        @SerializedName("group_type")
        public int group_type;

        @IgnoreProtoFieldCheck
        @SerializedName("guide_source")
        public int guide_source;

        @SerializedName("header_text")
        public String headerText;

        @SerializedName("icons")
        public List<ImageModel> iconsList;

        @Override // com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent
        public String getBodyText() {
            return this.bodyText;
        }

        @Override // com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent
        public String getConversationID() {
            return this.conversationID;
        }

        @Override // com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent
        public Long getConversationShortID() {
            return this.conversationShortID;
        }

        @Override // com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent
        public int getGroup_type() {
            return this.group_type;
        }

        @Override // com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent
        public int getGuide_source() {
            return this.guide_source;
        }

        @Override // com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent
        public String getHeaderText() {
            return this.headerText;
        }

        @Override // com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent
        public List<IImageModel> getIconsList() {
            return this.iconsList;
        }

        public JoinGroupChatGuideContent() {
            super(IJoinGroupChatGuideContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class NormalPaidLinkmicExplainCardContent extends FlexModelBase<INormalPaidLinkmicExplainCardContent> implements INormalPaidLinkmicExplainCardContent {

        @SerializedName("explain_card_info")
        public PaidLinkmicExplainCardInfo paidLinkmicExplainCardInfo;

        @Override // com.bytedance.android.livesdk.message.model.INormalPaidLinkmicExplainCardContent
        public IPaidLinkmicExplainCardInfo getPaidLinkmicExplainCardInfo() {
            return this.paidLinkmicExplainCardInfo;
        }

        public NormalPaidLinkmicExplainCardContent() {
            super(INormalPaidLinkmicExplainCardContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class NormalPaidLinkmicMigrateToPlayContent extends FlexModelBase<INormalPaidLinkmicMigrateToPlayContent> implements INormalPaidLinkmicMigrateToPlayContent {

        @SerializedName("toast")
        public String toast;

        @Override // com.bytedance.android.livesdk.message.model.INormalPaidLinkmicMigrateToPlayContent
        public String getToast() {
            return this.toast;
        }

        public NormalPaidLinkmicMigrateToPlayContent() {
            super(INormalPaidLinkmicMigrateToPlayContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class PlayModeGuideBubbleContent extends FlexModelBase<IPlayModeGuideBubbleContent> implements IPlayModeGuideBubbleContent {

        @SerializedName("anchor_show_position")
        public int anchorShowPosition;

        @SerializedName("play_mode_enhance_type")
        public int enhanceType;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public Map<String, String> extra;

        @SerializedName("play_mode")
        public int playMode;

        @SerializedName("text")
        public Text richText;

        @SerializedName("schema")
        public String schema;

        @SerializedName("toast")
        public String toast;

        @Override // com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent
        public int getAnchorShowPosition() {
            return this.anchorShowPosition;
        }

        @Override // com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent
        public int getEnhanceType() {
            return this.enhanceType;
        }

        @Override // com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent
        public Map<String, String> getExtra() {
            return this.extra;
        }

        @Override // com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent
        public int getPlayMode() {
            return this.playMode;
        }

        @Override // com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent
        public IText getRichText() {
            return this.richText;
        }

        @Override // com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent
        public String getSchema() {
            return this.schema;
        }

        @Override // com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent
        public String getToast() {
            return this.toast;
        }

        public PlayModeGuideBubbleContent() {
            super(IPlayModeGuideBubbleContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class TeamFightBubbleGuideContent extends FlexModelBase<ITeamFightBubbleGuideContent> implements ITeamFightBubbleGuideContent {

        @SerializedName("toast_text")
        public Text text;

        @Override // com.bytedance.android.livesdk.message.model.ITeamFightBubbleGuideContent
        public IText getText() {
            return this.text;
        }

        public TeamFightBubbleGuideContent() {
            super(ITeamFightBubbleGuideContent.class);
        }
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public IAnchorGuideInfo getAnchorGuideInfo() {
        return this.anchorGuideInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public int getAudienceLimit() {
        return this.audienceLimit;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public ICreateGroupChatGuideContent getCreateGroupChatGuideContent() {
        return this.createGroupChatGuideContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicGuideMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public IGuestBattleBubbleGuideContent getGuestBattleBubbleGuideContent() {
        return this.guestBattleBubbleGuideContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public long getGuidelineType() {
        return this.guidelineType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public IJoinGroupChatGuideContent getJoinGroupChatGuideContent() {
        return this.joinGroupChatGuideContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public INormalPaidLinkmicExplainCardContent getNormalPaidLinkmicExplainCardContent() {
        return this.normalPaidLinkmicExplainCardContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public INormalPaidLinkmicMigrateToPlayContent getNormalPaidLinkmicMigrateToPlayContent() {
        return this.normalPaidLinkmicMigrateToPlayContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public IPlayModeGuideBubbleContent getPlayModeGuideBubbleContent() {
        return this.playModeGuideBubbleContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge
    public ITeamFightBubbleGuideContent getTeamFightBubbleGuideContent() {
        return this.teamFightBubbleGuideContent;
    }

    public LinkMicGuideMessage() {
        this.type = MessageType.LINK_MIC_GUIDE_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicGuideMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicGuideMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    public enum GroupType {
        DefaultGroupType(0),
        LinkmicGroup(1),
        KtvGroup(2);

        public final int value;

        GroupType(int i) {
            this.value = i;
        }
    }

    public enum GuideSource {
        UnknownGuideSource(0),
        Invitation(1),
        SingingRank(2);

        public final int value;

        GuideSource(int i) {
            this.value = i;
        }
    }
}
