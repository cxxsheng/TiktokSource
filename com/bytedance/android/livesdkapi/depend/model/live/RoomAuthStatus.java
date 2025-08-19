package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RoomAuthStatus")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes50.dex */
public class RoomAuthStatus extends FlexModelBase<IRoomAuthStatus> implements IRoomAuthStatus {

    @SerializedName("AIClone")
    public long aiClone;

    @SerializedName("AnchorAudioChat")
    public int anchorAsr;

    @SerializedName("AnchorColdMessageTiled")
    public int anchorColdMessageTiled;

    @SerializedName("AnchorMission")
    public int anchorMission;

    @SerializedName("BulletStyle")
    public int bulletStyle;

    @SerializedName("CanSellTicket")
    public long canSellPaidLiveTicket;

    @SerializedName("CastScreen")
    public int castScreen;

    @SerializedName("CastScreenExplicit")
    public int castScreenExplicit;

    @SerializedName("ChatDispatch")
    public int chatDispatch;

    @SerializedName("ChatDynamicSlideSpeed")
    public int chatDynamicSlideSpeed;

    @SerializedName("ChatDynamicSlideSpeedAnchor")
    public int chatDynamicSlideSpeedAnchor;

    @SerializedName("ChatGuideEmoji")
    public int chatGuideEmoji;

    @SerializedName("ChatGuideImage")
    public int chatGuideImage;

    @SerializedName("ChatOperate")
    public int chatOperate;

    @SerializedName("ClearEntranceOption")
    public int clearEntranceOption;

    @SerializedName("Collect")
    public int collect;

    @SerializedName("CommerceCard")
    public long commerceCard;

    @SerializedName("CommerceComponent")
    public int commerceComponent;

    @SerializedName("CommonCard")
    public int commonCard;

    @SerializedName("CountType")
    public int countType;

    @SerializedName("DanmakuDefault")
    public int danmakuDefault;

    @SerializedName("Denounce")
    public int denounce;

    @SerializedName("Dislike")
    public int dislike;

    @SerializedName("DouPlus")
    public int douPlus;

    @SerializedName("DouPlusPopularityGem")
    public int douPlusPopularityGem;

    @SerializedName("DownloadVideo")
    public int downloadVideo;

    @SerializedName("EcomFansClub")
    public int ecomFansClubAuth;

    @SerializedName("AdminCommentWall")
    public int enableAdminPinComment;

    @SerializedName("RoomAnchorFansChannel")
    public long enableAnchorFans;

    @SerializedName("Banner")
    public int enableBanner;

    @SerializedName("Chat")
    public boolean enableChat;

    @SerializedName("ChatMentionV2")
    public int enableChatMentionV2;

    @SerializedName("Danmaku")
    public boolean enableDanmaku;

    @SerializedName("Digg")
    public boolean enableDigg;

    @SerializedName("FrequentlyChat")
    public int enableFrequentChat;

    @SerializedName("Gift")
    public boolean enableGift;

    @SerializedName("InteractionGift")
    public int enableInteractionGift;

    @SerializedName("LuckMoney")
    public boolean enableLuckMoney;

    @SerializedName("RoomChatOperatePanel")
    public int enableOpPanel;

    @SerializedName("FeaturedPublicScreen")
    public int enablePSSelectedMessage;

    @SerializedName("CommentWall")
    public int enablePinComment;

    @SerializedName("RoomPinHighlight")
    public long enablePinHighlight;

    @SerializedName("POI")
    public boolean enablePoi;

    @SerializedName("RoomContributor")
    public boolean enableRoomContributor;

    @SerializedName("RoomSecretChat")
    public long enableRoomSecretChat;

    @SerializedName("RoomChatLikeDisplay")
    public int enableShowLikeCount;

    @SerializedName("UserCard")
    public boolean enableUserCard;

    @SerializedName("VideoShare")
    public int enableVideoShare;

    @SerializedName("EnhancedTouch")
    public int enhancedTouch;

    @SerializedName("ExpandScreen")
    public int expandScreen;

    @SerializedName("FansClub")
    public int fansClubAuth;

    @SerializedName("FansGroup")
    public int fansGroup;

    @SerializedName("FusionEmoji")
    public int fusionEmoji;

    @SerializedName("GamePointsPlaying")
    public int gamePointsPlaying;

    @SerializedName("HighlightAreaContainer")
    public int highlightAreaContainer;

    @SerializedName("Highlights")
    public int highlights;

    @SerializedName("HostTeam")
    public long hostTeam;

    @SerializedName("HourRank")
    public long hourRank;

    @SerializedName("InteractiveComponent")
    public int interactiveComponent;

    @SerializedName("ItemShare")
    public long itemShare;

    @SerializedName("KtvOrderSong")
    public int ktvOrderSong;

    @SerializedName("Landscape")
    public long landscape;

    @SerializedName("LandscapeChat")
    public long landscapeChat;

    @SerializedName("LandscapeChatDynamicSlideSpeed")
    public int landscapeDynamic;

    @SerializedName("LandscapeGift")
    public int landscapeGift;

    @SerializedName("LandscapeScreenCapture")
    public int landscapeScreenCapture;

    @SerializedName("LandscapeScreenRecording")
    public int landscapeScreenRecording;

    @SerializedName("LandscapeScreenShare")
    public int landscapeScreenShare;

    @SerializedName("Like")
    public int like;

    @SerializedName("IndustryService")
    public int liveIMIndustryService;

    @SerializedName("FirstFeedHistChat")
    public int loadFirstHistoryChat;

    @SerializedName("MoreHistChat")
    public int loadMoreHistoryChat;

    @SerializedName("LongPressOption")
    public int longPressOption;

    @SerializedName("LongTouch")
    public int longTouch;

    @SerializedName("MarkUser")
    public int markUser;

    @SerializedName("MediaLinkmic")
    public int mediaRoomLinkmic;

    @SerializedName("TypingCommentState")
    public int mediaRoomTypingCommentState;

    @SerializedName("MessageDispatch")
    public int messageDispatch;

    @SerializedName("MissionCenter")
    public int missionCenter;

    @SerializedName("MoreAnchor")
    public int moreAnchor;

    @SerializedName("MultiplierPlayback")
    public int multiplierPlayback;

    @SerializedName("OffReason")
    public OffReason offReason;

    @SerializedName("OnlyTa")
    public int onlyTa;

    @SerializedName("PadPlay")
    public int padPlay;

    @SerializedName("PanelECService")
    public int panelECService;

    @SerializedName("PCPlay")
    public int pcPlay;

    @SerializedName("PlayerRankList")
    public int playerRankList;

    @SerializedName("Poster")
    public int poster;

    @SerializedName("PreviewChatExpose")
    public int previewChatExpose;

    @SerializedName("PreviewDanMaKu")
    public int previewDanmaku;

    @SerializedName("PosterCache")
    public int previewPosterCache;

    @SerializedName("ScreenProjectionBarrage")
    public int projectScreenBarrage;

    @SerializedName("ProjectionBtn")
    public int projectionBtn;

    @SerializedName("ImHeatValue")
    public int publicScreenMessageHeatStrategy;

    @SerializedName("QuizGamePointsPlaying")
    public int quizGamePointsPlaying;

    @SerializedName("RecordScreen")
    public long recordScreen;

    @SerializedName("SpecialStyle")
    public RoomAuthSpecialStyle roomAuthSpecialStyle;

    @SerializedName("RoomChannel")
    public int roomChannel;

    @SerializedName("RoomWidget")
    public int roomWidget;

    @SerializedName("Seek")
    public long seek;

    @SerializedName("SelectionAlbum")
    public int selectionAlbum;

    @SerializedName("Selection")
    public int selectionEntrance;

    @SerializedName("ShortTouch")
    public int shortTouch;

    @SerializedName("ShortTouchTempState")
    public int shortTouchTempState;

    @SerializedName("ShowGamePlugin")
    public int showGamePlugin;

    @SerializedName("ShowQualification")
    public int showQualification;

    @SerializedName("Share")
    public int showShare;

    @SerializedName("StreamAdaptation")
    public int streamAdaptation;

    @SerializedName("StrokeUpDownGuide")
    public int strokeUpDownGuide;

    @SerializedName("HostTeamChannel")
    public int teamChannel;

    @SerializedName("Teleprompter")
    public int teleprompter;

    @SerializedName("TimedShutdown")
    public int timedShutdown;

    @SerializedName("ToolbarBubble")
    public int toolbarBubble;

    @SerializedName("Topic")
    public int topic;

    @SerializedName("UgcVSReplayDelete")
    public int ugcVSReplayDelete;

    @SerializedName("UgcVsReplayVisibility")
    public int ugcVsReplayVisibility;

    @SerializedName("UpRightStatsFloatingLayer")
    public int upRightStatsFloatingLayer;

    @SerializedName("UseHostInfo")
    public int useHostInfo;

    @SerializedName("VerticalRank")
    public long verticalRank;

    @SerializedName("VerticalScreenShare")
    public int verticalScreenShare;

    @SerializedName("VideoAmplificationType")
    public int videoAmplificationType;

    @SerializedName("VsCommentBar")
    public int vsCommentBar;

    @SerializedName("VsDouPlus")
    public int vsDouPlus;

    @SerializedName("VsFansClub")
    public int vsFansClub;

    @SerializedName("VSTopic")
    public int vsTopic;

    @SerializedName("VsWelcomeDanmaku")
    public int vsWelcomeDanmaku;

    @ProtoMessage("webcast.data.RoomAuthStatus.RoomAuthOffReasons")
    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes51.dex */
    public static class OffReason extends FlexModelBase<IRoomAuthStatus.IOffReason> implements IRoomAuthStatus.IOffReason {

        @SerializedName("gift")
        public String gift;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus.IOffReason
        public String getGift() {
            return this.gift;
        }

        public OffReason() {
            super(IRoomAuthStatus.IOffReason.class);
        }
    }

    @ProtoMessage("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle")
    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes49.dex */
    public static class RoomAuthSpecialStyle extends FlexModelBase<IRoomAuthStatus.IRoomAuthSpecialStyle> implements IRoomAuthStatus.IRoomAuthSpecialStyle {

        @SerializedName("CastScreenAuth")
        public Style castScreenAuth;

        @SerializedName("Chat")
        public Style chatStyle;

        @SerializedName("Landscape")
        public Style landscapeStyle;

        @SerializedName("Like")
        public Style likeStyle;

        @SerializedName("RoomChannel")
        public Style roomChannel;

        @SerializedName("Share")
        public Style shareStyle;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus.IRoomAuthSpecialStyle
        public IRoomAuthStatusStyle getCastScreenAuth() {
            return this.castScreenAuth;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus.IRoomAuthSpecialStyle
        public IRoomAuthStatusStyle getChatStyle() {
            return this.chatStyle;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus.IRoomAuthSpecialStyle
        public IRoomAuthStatusStyle getShareStyle() {
            return this.shareStyle;
        }

        public RoomAuthSpecialStyle() {
            super(IRoomAuthStatus.IRoomAuthSpecialStyle.class);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus.IRoomAuthSpecialStyle
        public void setCastScreenAuth(IRoomAuthStatusStyle iRoomAuthStatusStyle) {
            this.castScreenAuth = (Style) iRoomAuthStatusStyle;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus.IRoomAuthSpecialStyle
        public void setChatStyle(IRoomAuthStatusStyle iRoomAuthStatusStyle) {
            this.chatStyle = (Style) iRoomAuthStatusStyle;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus.IRoomAuthSpecialStyle
        public void setShareStyle(IRoomAuthStatusStyle iRoomAuthStatusStyle) {
            this.shareStyle = (Style) iRoomAuthStatusStyle;
        }
    }

    @ProtoMessage("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style")
    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes49.dex */
    public static class Style extends FlexModelBase<IRoomAuthStatusStyle> implements IRoomAuthStatusStyle {

        @SerializedName("AnchorSwitch")
        public int anchorSwitch;

        @SerializedName("AnchorSwitchForPaidLive")
        public int anchorSwitchForPaidLive;

        @SerializedName("Content")
        public String content;

        @SerializedName("ContentForPaidLive")
        public String contentForPaidLive;

        @SerializedName("SwitchStatusAnchorTipMsg")
        public String switchStatusAnchorTipMsg;

        @SerializedName("SwitchStatusTipMsg")
        public String switchStatusTipMsg;

        @SerializedName("UnableStyle")
        public int unableStyle;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public int getAnchorSwitch() {
            return this.anchorSwitch;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public int getAnchorSwitchForPaidLive() {
            return this.anchorSwitchForPaidLive;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public String getContent() {
            return this.content;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public String getContentForPaidLive() {
            return this.contentForPaidLive;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public String getSwitchStatusAnchorTipMsg() {
            return this.switchStatusAnchorTipMsg;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public String getSwitchStatusTipMsg() {
            return this.switchStatusTipMsg;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public int getUnableStyle() {
            return this.unableStyle;
        }

        public Style() {
            super(IRoomAuthStatusStyle.class);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public void setAnchorSwitch(int i) {
            this.anchorSwitch = i;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public void setAnchorSwitchForPaidLive(int i) {
            this.anchorSwitchForPaidLive = i;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public void setContent(String str) {
            this.content = str;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public void setContentForPaidLive(String str) {
            this.contentForPaidLive = str;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public void setSwitchStatusAnchorTipMsg(String str) {
            this.switchStatusAnchorTipMsg = str;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public void setSwitchStatusTipMsg(String str) {
            this.switchStatusTipMsg = str;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle
        public void setUnableStyle(int i) {
            this.unableStyle = i;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int adminPinCommentAction() {
        return this.enableAdminPinComment;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int enableAdminPinComment() {
        return this.enableAdminPinComment;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getCastScreen() {
        return this.castScreen;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getCastScreenExplicit() {
        return this.castScreenExplicit;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getCollect() {
        return this.collect;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public long getCommerceCard() {
        return this.commerceCard;
    }

    public int getCommerceComponent() {
        return this.commerceComponent;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getCommonCard() {
        return this.commonCard;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getDanmakuDefault() {
        return this.danmakuDefault;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getDenounce() {
        return this.denounce;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getDislike() {
        return this.dislike;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getDownloadVideo() {
        return this.downloadVideo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getEcomFansClubAuth() {
        return this.ecomFansClubAuth;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getEnableVideoShare() {
        return this.enableVideoShare;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getFansClubAuth() {
        return this.fansClubAuth;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getGamePointsPlaying() {
        return this.gamePointsPlaying;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getHighlightAreaContainer() {
        return this.highlightAreaContainer;
    }

    public long getLandscapeChat() {
        return this.landscapeChat;
    }

    public int getLiveIMIndustryService() {
        return this.liveIMIndustryService;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getMoreAnchorValue() {
        return this.moreAnchor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getMultiplierPlayback() {
        return this.multiplierPlayback;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public IRoomAuthStatus.IOffReason getOffReason() {
        return this.offReason;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getPadExplicit() {
        return this.padPlay;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getPcExplicit() {
        return this.pcPlay;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getPlayerRankAuthCode() {
        return this.playerRankList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getPoster() {
        return this.poster;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getProjectionBtn() {
        return this.projectionBtn;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getQuizGamePointsPlaying() {
        return this.quizGamePointsPlaying;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public long getRecordScreenLong() {
        return this.recordScreen;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public RoomAuthSpecialStyle getRoomAuthSpecialStyle() {
        return this.roomAuthSpecialStyle;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getShowShare() {
        return this.showShare;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getStreamAdaptation() {
        return this.streamAdaptation;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getTimedShutdown() {
        return this.timedShutdown;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getUgcVSReplayDelete() {
        return this.ugcVSReplayDelete;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getUgcVsReplayVisibility() {
        return this.ugcVsReplayVisibility;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public int getVideoAmplificationType() {
        return this.videoAmplificationType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableChat() {
        return this.enableChat;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableDanmaku() {
        return this.enableDanmaku;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableDigg() {
        return this.enableDigg;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableGift() {
        return this.enableGift;
    }

    public boolean isEnableLuckMoney() {
        return this.enableLuckMoney;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnablePoi() {
        return this.enablePoi;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableRoomContributor() {
        return this.enableRoomContributor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableUserCard() {
        return this.enableUserCard;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableBanner() {
        if (this.enableBanner == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableBulletStyle() {
        if (this.bulletStyle == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableCastScreen() {
        if (this.castScreen == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableInteractionGift() {
        if (this.enableInteractionGift == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableLandscapeQuickRecord() {
        if (this.landscapeScreenRecording == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableLandscapeQuickShot() {
        if (this.landscapeScreenCapture == 1) {
            return true;
        }
        return false;
    }

    public boolean enableLongTouch() {
        if (this.longTouch == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableOperateTopic() {
        if (this.vsTopic == 1) {
            return true;
        }
        return false;
    }

    public boolean enablePadPlay() {
        if (this.padPlay == 1) {
            return true;
        }
        return false;
    }

    public boolean enablePcPlay() {
        if (this.pcPlay == 1) {
            return true;
        }
        return false;
    }

    public boolean enablePreviewPosterCache() {
        if (this.previewPosterCache == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableTempShortTouch() {
        if (this.shortTouchTempState == 1) {
            return true;
        }
        return false;
    }

    public boolean enableVSDouPlus() {
        if (this.vsDouPlus == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableVSFansClub() {
        if (this.vsFansClub == 1) {
            return true;
        }
        return false;
    }

    public boolean enableVsLike() {
        if (this.like == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableVsWelcomeDanmu() {
        if (this.vsWelcomeDanmaku == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isDisableSelectionAlbum() {
        if (this.selectionAlbum != 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableRoomWidget() {
        if (this.roomWidget == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableShowLikeCount() {
        if (this.enableShowLikeCount == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableStableTopic() {
        if (this.vsCommentBar == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isOrderSongOpened() {
        if (this.ktvOrderSong == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isShopFansClubMode() {
        if (this.ecomFansClubAuth == 1) {
            return true;
        }
        return false;
    }

    public RoomAuthStatus() {
        super(IRoomAuthStatus.class);
        this.strokeUpDownGuide = 2;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableChatMentionV2() {
        int i = this.enableChatMentionV2;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean enableEnhancedTouch() {
        if (this.enhancedTouch != 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableFansClub() {
        int i = this.fansClubAuth;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableLandscapeScreenShare() {
        int i = this.landscapeScreenShare;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean enableShortTouch() {
        if (this.shortTouch != 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableVerticalScreenShare() {
        int i = this.verticalScreenShare;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isAnchorColdMessageTiled() {
        int i = this.anchorColdMessageTiled;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public Boolean isChatDispatch() {
        int i = this.chatDispatch;
        boolean z = true;
        if (i != 0 && i != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isChatGuideEmojiEnable() {
        int i = this.chatGuideEmoji;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isChatGuideImageEnable() {
        int i = this.chatGuideImage;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isDisableShare() {
        if (this.showShare == 2) {
            return true;
        }
        return false;
    }

    public boolean isEnableAnchorAsr() {
        int i = this.anchorAsr;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableAnchorChannel() {
        if (this.enableAnchorFans != 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableAnchorChatDynamicSlideSpeed() {
        int i = this.chatDynamicSlideSpeedAnchor;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableAudienceOpPanel() {
        if (this.enableOpPanel != 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableChatDynamicSlideSpeed() {
        int i = this.chatDynamicSlideSpeed;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableChatOperate() {
        int i = this.chatOperate;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableClearEntranceOption() {
        int i = this.clearEntranceOption;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableCollect() {
        int i = this.collect;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableDouPlus() {
        int i = this.douPlus;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableFirstFetchHistory() {
        int i = this.loadFirstHistoryChat;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableFusionEmoji() {
        int i = this.fusionEmoji;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableLandscapeGift() {
        int i = this.landscapeGift;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableLoadMoreHistory() {
        int i = this.loadMoreHistoryChat;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableLongPressOption() {
        int i = this.longPressOption;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableMarkUser() {
        int i = this.markUser;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnablePinHighlight() {
        if (this.enablePinHighlight != 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnablePreviewDanmaku() {
        int i = this.previewDanmaku;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableRecordScreen() {
        if (this.recordScreen == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableRoomChannel() {
        int i = this.roomChannel;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableSecretChat() {
        if (this.enableRoomSecretChat != 2) {
            return true;
        }
        return false;
    }

    public boolean isEnableStrokeUpDownGuide() {
        int i = this.strokeUpDownGuide;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableTimedShutdown() {
        int i = this.timedShutdown;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableUpRightStatsFloatingLayer() {
        int i = this.upRightStatsFloatingLayer;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isFrequentChatEnable() {
        int i = this.enableFrequentChat;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isLandscapeDynamicSpeedStrategyEnable() {
        int i = this.landscapeDynamic;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isMessageBreak() {
        int i = this.messageDispatch;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isPSSelectedMessageEnable() {
        int i = this.enablePSSelectedMessage;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isPanelECServiceEnable() {
        int i = this.panelECService;
        if (i == 1 || i == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isPublicScreenMessageHeatStrategyEnable() {
        if (this.publicScreenMessageHeatStrategy == 0 || this.anchorColdMessageTiled == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isVSRoomEnableSeek() {
        if (this.seek == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableHourRank() {
        long j = this.hourRank;
        if (j != 1 && j != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean enableVerticalRank() {
        long j = this.verticalRank;
        if (j != 1 && j != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableAIClone() {
        long j = this.aiClone;
        if (j != 1 && j != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableInteractivtyShare() {
        long j = this.itemShare;
        if (j != 0 && j != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableLandscapeChat() {
        long j = this.landscapeChat;
        if (j != 0 && j != 1) {
            return false;
        }
        return true;
    }

    public boolean isEnableRoomChannelByAnchor() {
        Style style;
        RoomAuthSpecialStyle roomAuthSpecialStyle = this.roomAuthSpecialStyle;
        if (roomAuthSpecialStyle != null && (style = roomAuthSpecialStyle.roomChannel) != null && style.anchorSwitch == 2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public boolean isEnableSwitchLandscape() {
        long j = this.landscape;
        if (j != 0 && j != 1) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"enableChat\":");
        sb.append(this.enableChat);
        sb.append(",\"enableDanmaku\":");
        sb.append(this.enableDanmaku);
        sb.append(",\"enableGift\":");
        sb.append(this.enableGift);
        sb.append(",\"enableDigg\":");
        sb.append(this.enableDigg);
        sb.append(",\"enableLuckMoney\":");
        sb.append(this.enableLuckMoney);
        sb.append(",\"enableRoomContributor\":");
        sb.append(this.enableRoomContributor);
        sb.append(",\"enableUserCard\":");
        sb.append(this.enableUserCard);
        sb.append(",\"moreAnchor\":");
        sb.append(this.moreAnchor);
        sb.append(",\"enableBanner\":");
        sb.append(this.enableBanner);
        sb.append(",\"showShare\":");
        sb.append(this.showShare);
        sb.append(",\"enablePoi\":");
        sb.append(this.enablePoi);
        sb.append(",\"landscape\":");
        sb.append(this.landscape);
        sb.append(",\"landscapeChat\":");
        sb.append(this.landscapeChat);
        sb.append(",\"recordScreen\":");
        sb.append(this.recordScreen);
        sb.append(",\"hourRank\":");
        sb.append(this.hourRank);
        sb.append(",\"commerceCard\":");
        sb.append(this.commerceCard);
        sb.append(",\"offReason\":");
        sb.append(this.offReason);
        sb.append(",\"danmakuDefault\":");
        sb.append(this.danmakuDefault);
        sb.append(",\"ktvOrderSong\":");
        sb.append(this.ktvOrderSong);
        sb.append(",\"selectionAlbum\":");
        sb.append(this.selectionAlbum);
        sb.append(",\"like\":");
        sb.append(this.like);
        sb.append(",\"multiplierPlayback\":");
        sb.append(this.multiplierPlayback);
        sb.append(",\"downloadVideo\":");
        sb.append(this.downloadVideo);
        sb.append(",\"collect\":");
        sb.append(this.collect);
        sb.append(",\"timedShutdown\":");
        sb.append(this.timedShutdown);
        sb.append(",\"seek\":");
        sb.append(this.seek);
        sb.append(",\"denounce\":");
        sb.append(this.denounce);
        sb.append(",\"dislike\":");
        sb.append(this.dislike);
        sb.append(",\"onlyTa\":");
        sb.append(this.onlyTa);
        sb.append(",\"castScreen\":");
        sb.append(this.castScreen);
        sb.append(",\"castScreenExplicit\":");
        sb.append(this.castScreenExplicit);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void enableBanner(int i) {
        this.enableBanner = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void enableVideoShare(int i) {
        this.enableVideoShare = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setCastScreen(int i) {
        this.castScreen = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setCastScreenExplicit(int i) {
        this.castScreenExplicit = i;
    }

    public void setCommerceComponent(int i) {
        this.commerceComponent = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setDownloadVideo(int i) {
        this.downloadVideo = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setEnableChat(boolean z) {
        this.enableChat = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setEnableDanmaku(boolean z) {
        this.enableDanmaku = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setEnableDigg(boolean z) {
        this.enableDigg = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setEnableGift(boolean z) {
        this.enableGift = z;
    }

    public void setEnableLuckMoney(boolean z) {
        this.enableLuckMoney = z;
    }

    public void setEnablePoi(boolean z) {
        this.enablePoi = z;
    }

    public void setEnableRoomContributor(boolean z) {
        this.enableRoomContributor = z;
    }

    public void setEnableUserCard(boolean z) {
        this.enableUserCard = z;
    }

    public void setLandscape(long j) {
        this.landscape = j;
    }

    public void setLandscapeChat(long j) {
        this.landscapeChat = j;
    }

    public void setLandscapeDynamic(int i) {
        this.landscapeDynamic = i;
    }

    public void setLiveIMIndustryService(int i) {
        this.liveIMIndustryService = i;
    }

    public void setMessageDispatch(int i) {
        this.messageDispatch = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setMultiplierPlayback(int i) {
        this.multiplierPlayback = i;
    }

    public void setPanelECService(int i) {
        this.panelECService = i;
    }

    public void setRecordScreen(long j) {
        this.recordScreen = j;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public void setRoomAuthSpecialStyle(IRoomAuthStatus.IRoomAuthSpecialStyle iRoomAuthSpecialStyle) {
        this.roomAuthSpecialStyle = (RoomAuthSpecialStyle) ModelUtilsKt.LIZ(RoomAuthSpecialStyle.class, iRoomAuthSpecialStyle);
    }

    public boolean isEnableGamePointsPlaying(boolean z) {
        if (z) {
            int i = this.quizGamePointsPlaying;
            if (i != 0 && i != 1) {
                return false;
            }
            return true;
        }
        if (this.quizGamePointsPlaying != 1) {
            return false;
        }
        return true;
    }
}
