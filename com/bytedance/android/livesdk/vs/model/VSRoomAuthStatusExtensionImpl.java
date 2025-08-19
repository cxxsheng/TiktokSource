package com.bytedance.android.livesdk.vs.model;

import X.C07WH;
import X.C0AC3;
import X.C21248617yr;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes50.dex */
public class VSRoomAuthStatusExtensionImpl extends ModelExtensionBase<IRoomAuthStatus, VSRoomAuthStatus> implements VSRoomAuthStatus, C07WH {
    public long interactiveComponent;
    public long seek;
    public long selectionEntrance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSRoomAuthStatusExtensionImpl(IRoomAuthStatus flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int adminPinCommentAction() {
        return getFlexInstance().adminPinCommentAction();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int enableAdminPinComment() {
        return getFlexInstance().enableAdminPinComment();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void enableBanner(int i) {
        getFlexInstance().enableBanner(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableBanner() {
        return getFlexInstance().enableBanner();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableBulletStyle() {
        return getFlexInstance().enableBulletStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableCastScreen() {
        return getFlexInstance().enableCastScreen();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableChatMentionV2() {
        return getFlexInstance().enableChatMentionV2();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableFansClub() {
        return getFlexInstance().enableFansClub();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableHourRank() {
        return getFlexInstance().enableHourRank();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableInteractionGift() {
        return getFlexInstance().enableInteractionGift();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableLandscapeQuickRecord() {
        return getFlexInstance().enableLandscapeQuickRecord();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableLandscapeQuickShot() {
        return getFlexInstance().enableLandscapeQuickShot();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableLandscapeScreenShare() {
        return getFlexInstance().enableLandscapeScreenShare();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableOperateTopic() {
        return getFlexInstance().enableOperateTopic();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableTempShortTouch() {
        return getFlexInstance().enableTempShortTouch();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableVSFansClub() {
        return getFlexInstance().enableVSFansClub();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableVerticalRank() {
        return getFlexInstance().enableVerticalRank();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableVerticalScreenShare() {
        return getFlexInstance().enableVerticalScreenShare();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void enableVideoShare(int i) {
        getFlexInstance().enableVideoShare(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean enableVsWelcomeDanmu() {
        return getFlexInstance().enableVsWelcomeDanmu();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getCastScreen() {
        return getFlexInstance().getCastScreen();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getCastScreenExplicit() {
        return getFlexInstance().getCastScreenExplicit();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getCollect() {
        return getFlexInstance().getCollect();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final long getCommerceCard() {
        return getFlexInstance().getCommerceCard();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getCommonCard() {
        return getFlexInstance().getCommonCard();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getDanmakuDefault() {
        return getFlexInstance().getDanmakuDefault();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getDenounce() {
        return getFlexInstance().getDenounce();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getDislike() {
        return getFlexInstance().getDislike();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getDownloadVideo() {
        return getFlexInstance().getDownloadVideo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getEcomFansClubAuth() {
        return getFlexInstance().getEcomFansClubAuth();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getEnableVideoShare() {
        return getFlexInstance().getEnableVideoShare();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getFansClubAuth() {
        return getFlexInstance().getFansClubAuth();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getGamePointsPlaying() {
        return getFlexInstance().getGamePointsPlaying();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getHighlightAreaContainer() {
        return getFlexInstance().getHighlightAreaContainer();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getMoreAnchorValue() {
        return getFlexInstance().getMoreAnchorValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getMultiplierPlayback() {
        return getFlexInstance().getMultiplierPlayback();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final IRoomAuthStatus.IOffReason getOffReason() {
        return getFlexInstance().getOffReason();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getPadExplicit() {
        return getFlexInstance().getPadExplicit();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getPcExplicit() {
        return getFlexInstance().getPcExplicit();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getPlayerRankAuthCode() {
        return getFlexInstance().getPlayerRankAuthCode();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getPoster() {
        return getFlexInstance().getPoster();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getProjectionBtn() {
        return getFlexInstance().getProjectionBtn();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getQuizGamePointsPlaying() {
        return getFlexInstance().getQuizGamePointsPlaying();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final long getRecordScreenLong() {
        return getFlexInstance().getRecordScreenLong();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final IRoomAuthStatus.IRoomAuthSpecialStyle getRoomAuthSpecialStyle() {
        return getFlexInstance().getRoomAuthSpecialStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getShowShare() {
        return getFlexInstance().getShowShare();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getStreamAdaptation() {
        return getFlexInstance().getStreamAdaptation();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getTimedShutdown() {
        return getFlexInstance().getTimedShutdown();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getUgcVSReplayDelete() {
        return getFlexInstance().getUgcVSReplayDelete();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getUgcVsReplayVisibility() {
        return getFlexInstance().getUgcVsReplayVisibility();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final int getVideoAmplificationType() {
        return getFlexInstance().getVideoAmplificationType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isAnchorColdMessageTiled() {
        return getFlexInstance().isAnchorColdMessageTiled();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isChatGuideEmojiEnable() {
        return getFlexInstance().isChatGuideEmojiEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isChatGuideImageEnable() {
        return getFlexInstance().isChatGuideImageEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isDisableSelectionAlbum() {
        return getFlexInstance().isDisableSelectionAlbum();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isDisableShare() {
        return getFlexInstance().isDisableShare();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableAIClone() {
        return getFlexInstance().isEnableAIClone();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableAnchorChannel() {
        return getFlexInstance().isEnableAnchorChannel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableAnchorChatDynamicSlideSpeed() {
        return getFlexInstance().isEnableAnchorChatDynamicSlideSpeed();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableAudienceOpPanel() {
        return getFlexInstance().isEnableAudienceOpPanel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableChat() {
        return getFlexInstance().isEnableChat();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableChatDynamicSlideSpeed() {
        return getFlexInstance().isEnableChatDynamicSlideSpeed();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableChatOperate() {
        return getFlexInstance().isEnableChatOperate();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableDanmaku() {
        return getFlexInstance().isEnableDanmaku();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableDigg() {
        return getFlexInstance().isEnableDigg();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableDouPlus() {
        return getFlexInstance().isEnableDouPlus();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableFirstFetchHistory() {
        return getFlexInstance().isEnableFirstFetchHistory();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableFusionEmoji() {
        return getFlexInstance().isEnableFusionEmoji();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableGift() {
        return getFlexInstance().isEnableGift();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableInteractivtyShare() {
        return getFlexInstance().isEnableInteractivtyShare();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableLandscapeChat() {
        return getFlexInstance().isEnableLandscapeChat();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableLoadMoreHistory() {
        return getFlexInstance().isEnableLoadMoreHistory();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableMarkUser() {
        return getFlexInstance().isEnableMarkUser();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnablePinHighlight() {
        return getFlexInstance().isEnablePinHighlight();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnablePoi() {
        return getFlexInstance().isEnablePoi();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnablePreviewDanmaku() {
        return getFlexInstance().isEnablePreviewDanmaku();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableRecordScreen() {
        return getFlexInstance().isEnableRecordScreen();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableRoomContributor() {
        return getFlexInstance().isEnableRoomContributor();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableSecretChat() {
        return getFlexInstance().isEnableSecretChat();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableShowLikeCount() {
        return getFlexInstance().isEnableShowLikeCount();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableStableTopic() {
        return getFlexInstance().isEnableStableTopic();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableSwitchLandscape() {
        return getFlexInstance().isEnableSwitchLandscape();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableUpRightStatsFloatingLayer() {
        return getFlexInstance().isEnableUpRightStatsFloatingLayer();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isEnableUserCard() {
        return getFlexInstance().isEnableUserCard();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isFrequentChatEnable() {
        return getFlexInstance().isFrequentChatEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isLandscapeDynamicSpeedStrategyEnable() {
        return getFlexInstance().isLandscapeDynamicSpeedStrategyEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isMessageBreak() {
        return getFlexInstance().isMessageBreak();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isOrderSongOpened() {
        return getFlexInstance().isOrderSongOpened();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isPSSelectedMessageEnable() {
        return getFlexInstance().isPSSelectedMessageEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isPanelECServiceEnable() {
        return getFlexInstance().isPanelECServiceEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isPublicScreenMessageHeatStrategyEnable() {
        return getFlexInstance().isPublicScreenMessageHeatStrategyEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isShopFansClubMode() {
        return getFlexInstance().isShopFansClubMode();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final boolean isVSRoomEnableSeek() {
        return getFlexInstance().isVSRoomEnableSeek();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setCastScreen(int i) {
        getFlexInstance().setCastScreen(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setCastScreenExplicit(int i) {
        getFlexInstance().setCastScreenExplicit(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setDownloadVideo(int i) {
        getFlexInstance().setDownloadVideo(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setEnableChat(boolean z) {
        getFlexInstance().setEnableChat(z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setEnableDanmaku(boolean z) {
        getFlexInstance().setEnableDanmaku(z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setEnableDigg(boolean z) {
        getFlexInstance().setEnableDigg(z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setEnableGift(boolean z) {
        getFlexInstance().setEnableGift(z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setMultiplierPlayback(int i) {
        getFlexInstance().setMultiplierPlayback(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus
    public final void setRoomAuthSpecialStyle(IRoomAuthStatus.IRoomAuthSpecialStyle iRoomAuthSpecialStyle) {
        getFlexInstance().setRoomAuthSpecialStyle(iRoomAuthSpecialStyle);
    }

    public VSRoomAuthStatusExtensionImpl() {
        this((IRoomAuthStatus) ((FlexModel) C21248617yr.LIZLLL(IRoomAuthStatus.class)));
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus
    public long getInteractiveComponent() {
        FlexDataNode dataNode = getDataNode();
        VSRoomAuthStatus.Companion.getClass();
        return ((Long) dataNode.get(C0AC3.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus
    public long getSeek() {
        FlexDataNode dataNode = getDataNode();
        VSRoomAuthStatus.Companion.getClass();
        return ((Long) dataNode.get(C0AC3.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus
    public long getSelectionEntrance() {
        FlexDataNode dataNode = getDataNode();
        VSRoomAuthStatus.Companion.getClass();
        return ((Long) dataNode.get(C0AC3.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus
    public boolean isEnableEpisodeInteractive() {
        if (getInteractiveComponent() != 1 && getInteractiveComponent() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus
    public void setInteractiveComponent(long j) {
        FlexDataNode dataNode = getDataNode();
        VSRoomAuthStatus.Companion.getClass();
        dataNode.set(C0AC3.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus
    public void setSeek(long j) {
        FlexDataNode dataNode = getDataNode();
        VSRoomAuthStatus.Companion.getClass();
        dataNode.set(C0AC3.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus
    public void setSelectionEntrance(long j) {
        FlexDataNode dataNode = getDataNode();
        VSRoomAuthStatus.Companion.getClass();
        dataNode.set(C0AC3.LIZLLL, Long.valueOf(j));
    }
}
