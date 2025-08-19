package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes50.dex */
public interface IRoomAuthStatus extends FlexModel<IRoomAuthStatus> {

    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes51.dex */
    public interface IOffReason extends FlexModel<IOffReason> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getGift();
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes34.dex */
    public interface IRoomAuthSpecialStyle extends FlexModel<IRoomAuthSpecialStyle> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IRoomAuthStatusStyle getCastScreenAuth();

        IRoomAuthStatusStyle getChatStyle();

        IRoomAuthStatusStyle getShareStyle();

        void setCastScreenAuth(IRoomAuthStatusStyle iRoomAuthStatusStyle);

        void setChatStyle(IRoomAuthStatusStyle iRoomAuthStatusStyle);

        void setShareStyle(IRoomAuthStatusStyle iRoomAuthStatusStyle);
    }

    int adminPinCommentAction();

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int enableAdminPinComment();

    void enableBanner(int i);

    boolean enableBanner();

    boolean enableBulletStyle();

    boolean enableCastScreen();

    boolean enableChatMentionV2();

    boolean enableFansClub();

    boolean enableHourRank();

    boolean enableInteractionGift();

    boolean enableLandscapeQuickRecord();

    boolean enableLandscapeQuickShot();

    boolean enableLandscapeScreenShare();

    boolean enableOperateTopic();

    boolean enableTempShortTouch();

    boolean enableVSFansClub();

    boolean enableVerticalRank();

    boolean enableVerticalScreenShare();

    void enableVideoShare(int i);

    boolean enableVsWelcomeDanmu();

    int getCastScreen();

    int getCastScreenExplicit();

    int getCollect();

    long getCommerceCard();

    int getCommonCard();

    int getDanmakuDefault();

    int getDenounce();

    int getDislike();

    int getDownloadVideo();

    int getEcomFansClubAuth();

    int getEnableVideoShare();

    int getFansClubAuth();

    int getGamePointsPlaying();

    int getHighlightAreaContainer();

    int getMoreAnchorValue();

    int getMultiplierPlayback();

    IOffReason getOffReason();

    int getPadExplicit();

    int getPcExplicit();

    int getPlayerRankAuthCode();

    int getPoster();

    int getProjectionBtn();

    int getQuizGamePointsPlaying();

    long getRecordScreenLong();

    IRoomAuthSpecialStyle getRoomAuthSpecialStyle();

    int getShowShare();

    int getStreamAdaptation();

    int getTimedShutdown();

    int getUgcVSReplayDelete();

    int getUgcVsReplayVisibility();

    int getVideoAmplificationType();

    boolean isAnchorColdMessageTiled();

    boolean isChatGuideEmojiEnable();

    boolean isChatGuideImageEnable();

    boolean isDisableSelectionAlbum();

    boolean isDisableShare();

    boolean isEnableAIClone();

    boolean isEnableAnchorChannel();

    boolean isEnableAnchorChatDynamicSlideSpeed();

    boolean isEnableAudienceOpPanel();

    boolean isEnableChat();

    boolean isEnableChatDynamicSlideSpeed();

    boolean isEnableChatOperate();

    boolean isEnableDanmaku();

    boolean isEnableDigg();

    boolean isEnableDouPlus();

    boolean isEnableFirstFetchHistory();

    boolean isEnableFusionEmoji();

    boolean isEnableGift();

    boolean isEnableInteractivtyShare();

    boolean isEnableLandscapeChat();

    boolean isEnableLoadMoreHistory();

    boolean isEnableMarkUser();

    boolean isEnablePinHighlight();

    boolean isEnablePoi();

    boolean isEnablePreviewDanmaku();

    boolean isEnableRecordScreen();

    boolean isEnableRoomContributor();

    boolean isEnableSecretChat();

    boolean isEnableShowLikeCount();

    boolean isEnableStableTopic();

    boolean isEnableSwitchLandscape();

    boolean isEnableUpRightStatsFloatingLayer();

    boolean isEnableUserCard();

    boolean isFrequentChatEnable();

    boolean isLandscapeDynamicSpeedStrategyEnable();

    boolean isMessageBreak();

    boolean isOrderSongOpened();

    boolean isPSSelectedMessageEnable();

    boolean isPanelECServiceEnable();

    boolean isPublicScreenMessageHeatStrategyEnable();

    boolean isShopFansClubMode();

    boolean isVSRoomEnableSeek();

    void setCastScreen(int i);

    void setCastScreenExplicit(int i);

    void setDownloadVideo(int i);

    void setEnableChat(boolean z);

    void setEnableDanmaku(boolean z);

    void setEnableDigg(boolean z);

    void setEnableGift(boolean z);

    void setMultiplierPlayback(int i);

    void setRoomAuthSpecialStyle(IRoomAuthSpecialStyle iRoomAuthSpecialStyle);
}
