package com.ss.android.ugc.aweme.share.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FeedPanelStateViewModel extends ViewModel {
    public boolean hadTriggerHomeDialog;
    public int showingPanelCounts;
    public final MutableLiveData<Boolean> swipeUpGuideShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> topRightLuckyBagGuideShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> olderGuideShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> loginPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> commentPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> sharePanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> storyPageShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> privacyPolicyDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> downloadDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> gifDownloadDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> gifShareDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> downloadedVideoShareDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> shootGuidePopupShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> dRecommendContactShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> longPressLayerShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> uploadProgressFragmentShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> commentKeyBoardShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> shareToDailyGuideShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> playletDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> seriesRecDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> paymentPayDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> movieAnchorDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> hotspotDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> mixDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> danmakuInputPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> danmakuSettingPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> danmakuListPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> danmakuShieldPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> danmakuReportPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> cocreatorPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> padControlPlaySpeedShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> padSplitScreenDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> poiAnchorDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> questionAnchorDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> pinTopConfirmPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> friendRecommendLabelEduDialogShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> topTabEditPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> pinTopUiPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> bottom2TabReplacePanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> homePageControllerPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> homePageControllerGuidePanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> videoAnalPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> recommendLlmAssistantPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> gamecpGameDetailPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> watchLaterBarPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> quickSharePanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> chapterPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> musicPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> weeklyRecommendPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> anchorDetailPageShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> longPressPlayModal = new MutableLiveData<>();
    public final MutableLiveData<Boolean> anyPanelShowing = new MutableLiveData<>();
    public final MutableLiveData<Boolean> deepReelPanel = new MutableLiveData<>();
    public final MutableLiveData<Boolean> ecAnchorPageShowing = new MutableLiveData<>();

    public final MutableLiveData<Boolean> getAnchorDetailPageShowing() {
        return this.anchorDetailPageShowing;
    }

    public final MutableLiveData<Boolean> getAnyPanelShowing() {
        return this.anyPanelShowing;
    }

    public final MutableLiveData<Boolean> getBottom2TabReplacePanel() {
        return this.bottom2TabReplacePanel;
    }

    public final MutableLiveData<Boolean> getChapterPanelShowing() {
        return this.chapterPanelShowing;
    }

    public final MutableLiveData<Boolean> getCocreatorPanelShowing() {
        return this.cocreatorPanelShowing;
    }

    public final MutableLiveData<Boolean> getCommentKeyBoardShowing() {
        return this.commentKeyBoardShowing;
    }

    public final MutableLiveData<Boolean> getCommentPanelShowing() {
        return this.commentPanelShowing;
    }

    public final MutableLiveData<Boolean> getDRecommendContactShowing() {
        return this.dRecommendContactShowing;
    }

    public final MutableLiveData<Boolean> getDanmakuInputPanelShowing() {
        return this.danmakuInputPanelShowing;
    }

    public final MutableLiveData<Boolean> getDanmakuListPanelShowing() {
        return this.danmakuListPanelShowing;
    }

    public final MutableLiveData<Boolean> getDanmakuReportPanelShowing() {
        return this.danmakuReportPanelShowing;
    }

    public final MutableLiveData<Boolean> getDanmakuSettingPanelShowing() {
        return this.danmakuSettingPanelShowing;
    }

    public final MutableLiveData<Boolean> getDanmakuShieldPanelShowing() {
        return this.danmakuShieldPanelShowing;
    }

    public final MutableLiveData<Boolean> getDeepReelPanel() {
        return this.deepReelPanel;
    }

    public final MutableLiveData<Boolean> getDownloadDialogShowing() {
        return this.downloadDialogShowing;
    }

    public final MutableLiveData<Boolean> getDownloadedVideoShareDialogShowing() {
        return this.downloadedVideoShareDialogShowing;
    }

    public final MutableLiveData<Boolean> getEcAnchorPageShowing() {
        return this.ecAnchorPageShowing;
    }

    public final MutableLiveData<Boolean> getFriendRecommendLabelEduDialogShowing() {
        return this.friendRecommendLabelEduDialogShowing;
    }

    public final MutableLiveData<Boolean> getGamecpGameDetailPanel() {
        return this.gamecpGameDetailPanel;
    }

    public final MutableLiveData<Boolean> getGifDownloadDialogShowing() {
        return this.gifDownloadDialogShowing;
    }

    public final MutableLiveData<Boolean> getGifShareDialogShowing() {
        return this.gifShareDialogShowing;
    }

    public final boolean getHadTriggerHomeDialog() {
        return this.hadTriggerHomeDialog;
    }

    public final MutableLiveData<Boolean> getHomePageControllerGuidePanel() {
        return this.homePageControllerGuidePanel;
    }

    public final MutableLiveData<Boolean> getHomePageControllerPanel() {
        return this.homePageControllerPanel;
    }

    public final MutableLiveData<Boolean> getHotspotDialogShowing() {
        return this.hotspotDialogShowing;
    }

    public final MutableLiveData<Boolean> getLoginPanelShowing() {
        return this.loginPanelShowing;
    }

    public final MutableLiveData<Boolean> getLongPressLayerShowing() {
        return this.longPressLayerShowing;
    }

    public final MutableLiveData<Boolean> getLongPressPlayModal() {
        return this.longPressPlayModal;
    }

    public final MutableLiveData<Boolean> getMixDialogShowing() {
        return this.mixDialogShowing;
    }

    public final MutableLiveData<Boolean> getMovieAnchorDialogShowing() {
        return this.movieAnchorDialogShowing;
    }

    public final MutableLiveData<Boolean> getMusicPanelShowing() {
        return this.musicPanelShowing;
    }

    public final MutableLiveData<Boolean> getOlderGuideShowing() {
        return this.olderGuideShowing;
    }

    public final MutableLiveData<Boolean> getPadControlPlaySpeedShowing() {
        return this.padControlPlaySpeedShowing;
    }

    public final MutableLiveData<Boolean> getPadSplitScreenDialogShowing() {
        return this.padSplitScreenDialogShowing;
    }

    public final MutableLiveData<Boolean> getPaymentPayDialogShowing() {
        return this.paymentPayDialogShowing;
    }

    public final MutableLiveData<Boolean> getPinTopConfirmPanel() {
        return this.pinTopConfirmPanel;
    }

    public final MutableLiveData<Boolean> getPinTopUiPanel() {
        return this.pinTopUiPanel;
    }

    public final MutableLiveData<Boolean> getPlayletDialogShowing() {
        return this.playletDialogShowing;
    }

    public final MutableLiveData<Boolean> getPoiAnchorDialogShowing() {
        return this.poiAnchorDialogShowing;
    }

    public final MutableLiveData<Boolean> getPrivacyPolicyDialogShowing() {
        return this.privacyPolicyDialogShowing;
    }

    public final MutableLiveData<Boolean> getQuestionAnchorDialogShowing() {
        return this.questionAnchorDialogShowing;
    }

    public final MutableLiveData<Boolean> getQuickSharePanelShowing() {
        return this.quickSharePanelShowing;
    }

    public final MutableLiveData<Boolean> getRecommendLlmAssistantPanel() {
        return this.recommendLlmAssistantPanel;
    }

    public final MutableLiveData<Boolean> getSeriesRecDialogShowing() {
        return this.seriesRecDialogShowing;
    }

    public final MutableLiveData<Boolean> getSharePanelShowing() {
        return this.sharePanelShowing;
    }

    public final MutableLiveData<Boolean> getShareToDailyGuideShowing() {
        return this.shareToDailyGuideShowing;
    }

    public final MutableLiveData<Boolean> getShootGuidePopupShowing() {
        return this.shootGuidePopupShowing;
    }

    public final int getShowingPanelCounts() {
        return this.showingPanelCounts;
    }

    public final MutableLiveData<Boolean> getStoryPageShowing() {
        return this.storyPageShowing;
    }

    public final MutableLiveData<Boolean> getSwipeUpGuideShowing() {
        return this.swipeUpGuideShowing;
    }

    public final MutableLiveData<Boolean> getTopRightLuckyBagGuideShowing() {
        return this.topRightLuckyBagGuideShowing;
    }

    public final MutableLiveData<Boolean> getTopTabEditPanel() {
        return this.topTabEditPanel;
    }

    public final MutableLiveData<Boolean> getUploadProgressFragmentShowing() {
        return this.uploadProgressFragmentShowing;
    }

    public final MutableLiveData<Boolean> getVideoAnalPanel() {
        return this.videoAnalPanel;
    }

    public final MutableLiveData<Boolean> getWatchLaterBarPanel() {
        return this.watchLaterBarPanel;
    }

    public final MutableLiveData<Boolean> getWeeklyRecommendPanelShowing() {
        return this.weeklyRecommendPanelShowing;
    }

    public final void setHadTriggerHomeDialog(boolean z) {
        this.hadTriggerHomeDialog = z;
    }

    public final void setShowingPanelCounts(int i) {
        boolean z;
        boolean z2 = false;
        this.showingPanelCounts = Math.max(i, 0);
        Boolean value = this.anyPanelShowing.getValue();
        if (this.showingPanelCounts != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(value, Boolean.valueOf(z))) {
            MutableLiveData<Boolean> mutableLiveData = this.anyPanelShowing;
            if (this.showingPanelCounts != 0) {
                z2 = true;
            }
            mutableLiveData.setValue(Boolean.valueOf(z2));
        }
    }
}
