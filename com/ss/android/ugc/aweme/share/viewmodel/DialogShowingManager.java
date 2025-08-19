package com.ss.android.ugc.aweme.share.viewmodel;

import O.O;
import Y.AObjectS163S0100000_25;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* loaded from: classes47.dex */
public final class DialogShowingManager {
    public static final Companion Companion = new Companion();
    public static final SingletonPanelStateViewModelFactory FACTORY = new SingletonPanelStateViewModelFactory();
    public static ViewModel viewModel;
    public final FeedPanelStateViewModel activityViewModel;
    public final Context context;
    public final FeedPanelStateViewModel viewModel$1;

    /* loaded from: classes19.dex */
    public interface OnGuideShowingListener {
        void onGuideHide();

        void onGuideShow();
    }

    @JvmStatic
    public static final DialogShowingManager getInstance(Context context) {
        return Companion.getInstance(context);
    }

    /* loaded from: classes22.dex */
    public static final class Companion {
        public final SingletonPanelStateViewModelFactory getFACTORY() {
            return DialogShowingManager.FACTORY;
        }

        public final ViewModel getViewModel() {
            return DialogShowingManager.viewModel;
        }

        public final void setViewModel(ViewModel viewModel) {
            DialogShowingManager.viewModel = viewModel;
        }

        @JvmStatic
        public final DialogShowingManager getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            FeedPanelStateViewModel feedPanelStateViewModel = null;
            if (context instanceof FragmentActivity) {
                feedPanelStateViewModel = (FeedPanelStateViewModel) ViewModelProviders.of((FragmentActivity) context, getFACTORY()).get(FeedPanelStateViewModel.class);
            }
            return new DialogShowingManager(feedPanelStateViewModel, context);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final FeedPanelStateViewModel getViewModel() {
        return this.viewModel$1;
    }

    public final String getCurrentShowingDialog() {
        return getCurrentShowingDialog(true);
    }

    public final boolean isAnyDanmakuPanelShowing() {
        return isAnyDanmakuPanelShowing(true);
    }

    public final boolean isAnyDialogShowing() {
        return isAnyDialogShowing(true);
    }

    public final boolean getMovieAnchorDialogShowing() {
        return getMovieAnchorDialogShowing(true);
    }

    public final boolean getQuestionAnchorDialogShowing() {
        return getQuestionAnchorDialogShowing(true);
    }

    public final boolean isBottom2TabReplacePanelShowing() {
        return isBottom2TabReplacePanelShowing(true);
    }

    public final boolean isChapterPanelShowing() {
        return isChapterPanelShowing(true);
    }

    public final boolean isCoCreatorPanelShowing() {
        return isCoCreatorPanelShowing(true);
    }

    public final boolean isCommentKeyBoardShowing() {
        return isCommentKeyBoardShowing(true);
    }

    public final boolean isCommentPanelShowing() {
        return isCommentPanelShowing(true);
    }

    public final boolean isDanmaInputPanelShowing() {
        return isDanmaInputPanelShowing(true);
    }

    public final boolean isDanmakuListPanelShowing() {
        return isDanmakuListPanelShowing(true);
    }

    public final boolean isDanmakuReportPanelShowing() {
        return isDanmakuReportPanelShowing(true);
    }

    public final boolean isDanmakuSettingPanelShowing() {
        return isDanmakuSettingPanelShowing(true);
    }

    public final boolean isDanmakuShieldPanelShowing() {
        return isDanmakuShieldPanelShowing(true);
    }

    public final boolean isDownloadDialogShowing() {
        return isDownloadDialogShowing(true);
    }

    public final boolean isDownloadedVideoShareDialogShowing() {
        return isDownloadedVideoShareDialogShowing(true);
    }

    public final boolean isGameCPGameDetailDialogShowing() {
        return isGameCPGameDetailDialogShowing(true);
    }

    public final boolean isGifDownloadDialogShowing() {
        return isGifDownloadDialogShowing(true);
    }

    public final boolean isGifShareDialogShowing() {
        return isGifShareDialogShowing(true);
    }

    public final boolean isHomePageControllerGuidePanelShowing() {
        return isHomePageControllerGuidePanelShowing(true);
    }

    public final boolean isHomePageControllerPanelShowing() {
        return isHomePageControllerPanelShowing(true);
    }

    public final boolean isHotSpotDialogShowing() {
        return isHotSpotDialogShowing(true);
    }

    public final boolean isLoginPanelShowing() {
        return isLoginPanelShowing(true);
    }

    public final boolean isLongPressLayerShowing() {
        return isLongPressLayerShowing(true);
    }

    public final boolean isMixDialogShowing() {
        return isMixDialogShowing(true);
    }

    public final boolean isMusicPanelShowing() {
        return isMusicPanelShowing(true);
    }

    public final boolean isOlderGuideShowing() {
        return isOlderGuideShowing(true);
    }

    public final boolean isPadControlPlaySpeedShowing() {
        return isPadControlPlaySpeedShowing(true);
    }

    public final boolean isPadSplitScreenDialogShowing() {
        return isPadSplitScreenDialogShowing(true);
    }

    public final boolean isPinTopConfirmPanelShowing() {
        return isPinTopConfirmPanelShowing(true);
    }

    public final boolean isPlayletDialogShowing() {
        return isPlayletDialogShowing(true);
    }

    public final boolean isPoiPopupFragmentShowing() {
        return isPoiPopupFragmentShowing(true);
    }

    public final boolean isPrivacyDialogShowing() {
        return isPrivacyDialogShowing(true);
    }

    public final boolean isPublicWelfareAnchorPanelShowing() {
        return isPublicWelfareAnchorPanelShowing(true);
    }

    public final boolean isQuickShareDialogShowing() {
        return isQuickShareDialogShowing(true);
    }

    public final boolean isRVAdmirePanelShowing() {
        return isRVAdmirePanelShowing(true);
    }

    public final boolean isRecommendLlmAssistantPanelShowing() {
        return isRecommendLlmAssistantPanelShowing(true);
    }

    public final boolean isSeriesRecDialogShowing() {
        return isSeriesRecDialogShowing(true);
    }

    public final boolean isSharePanelShowing() {
        return isSharePanelShowing(true);
    }

    public final boolean isShareToDailyGuideShowing() {
        return isShareToDailyGuideShowing(true);
    }

    public final boolean isShootGuideShowing() {
        return isShootGuideShowing(true);
    }

    public final boolean isSwipeUpGuideShowing() {
        return isSwipeUpGuideShowing(true);
    }

    public final boolean isTopRightLuckyBagGuideShowing() {
        return isTopRightLuckyBagGuideShowing(true);
    }

    public final boolean isTopTabEditPanelShowing() {
        return isTopTabEditPanelShowing(true);
    }

    public final boolean isUploadProgressFragmentShowing() {
        return isUploadProgressFragmentShowing(true);
    }

    public final boolean isVideoAnalPanelShowing() {
        return isVideoAnalPanelShowing(true);
    }

    public final boolean isWatchLaterDialogShowing() {
        return isWatchLaterDialogShowing(true);
    }

    public final boolean isWeeklyRecommendPanelShowing() {
        return isWeeklyRecommendPanelShowing(true);
    }

    public final boolean getMovieAnchorDialogShowing(boolean z) {
        return getValueInternal("movie_anchor_dialog", z);
    }

    public final boolean getQuestionAnchorDialogShowing(boolean z) {
        return getValueInternal("question_anchor_dialog", z);
    }

    public final boolean isAnchorDetailPageShowing(boolean z) {
        return getValueInternal("anchor_detail_page", z);
    }

    public final boolean isAnyPanelShowing(boolean z) {
        return getValueInternal("any_panel", z);
    }

    public final boolean isBottom2TabReplacePanelShowing(boolean z) {
        return getValueInternal("bottom_2_tab_replace_panel", z);
    }

    public final boolean isChapterPanelShowing(boolean z) {
        return getValueInternal("chapter_panel", z);
    }

    public final boolean isCoCreatorPanelShowing(boolean z) {
        return getValueInternal("cocreator_panel", z);
    }

    public final boolean isCommentKeyBoardShowing(boolean z) {
        return getValueInternal("comment_key_board_show", z);
    }

    public final boolean isCommentPanelShowing(boolean z) {
        return getValueInternal("comment_panel", z);
    }

    public final boolean isDanmaInputPanelShowing(boolean z) {
        return getValueInternal("danma_input_panel", z);
    }

    public final boolean isDanmakuListPanelShowing(boolean z) {
        return getValueInternal("danmaku_list_panel", z);
    }

    public final boolean isDanmakuReportPanelShowing(boolean z) {
        return getValueInternal("danmaku_report_panel", z);
    }

    public final boolean isDanmakuSettingPanelShowing(boolean z) {
        return getValueInternal("danmaku_setting_panel", z);
    }

    public final boolean isDanmakuShieldPanelShowing(boolean z) {
        return getValueInternal("danmaku_shield_list_panel", z);
    }

    public final boolean isDeepReelPanelShowing(boolean z) {
        return getValueInternal("deep_reel_panel", z);
    }

    public final boolean isDownloadDialogShowing(boolean z) {
        return getValueInternal("download_dialog", z);
    }

    public final boolean isDownloadedVideoShareDialogShowing(boolean z) {
        return getValueInternal("downloaded_video_share_dialog", z);
    }

    public final boolean isECAnchorShowing(boolean z) {
        return getValueInternal("ec_anchor_panel", z);
    }

    public final boolean isGameCPGameDetailDialogShowing(boolean z) {
        return getValueInternal("gamecp_game_detail_panel", z);
    }

    public final boolean isGifDownloadDialogShowing(boolean z) {
        return getValueInternal("gif_download_dialog", z);
    }

    public final boolean isGifShareDialogShowing(boolean z) {
        return getValueInternal("gif_share_dialog", z);
    }

    public final boolean isHamletAnchorPanelShowing(boolean z) {
        return getValueInternal("hamlet_anchor_panel", z);
    }

    public final boolean isHomePageControllerGuidePanelShowing(boolean z) {
        return getValueInternal("homepage_controller_guide_panel", z);
    }

    public final boolean isHomePageControllerPanelShowing(boolean z) {
        return getValueInternal("home_page_controller_panel", z);
    }

    public final boolean isHotSpotDialogShowing(boolean z) {
        return getValueInternal("hot_spot_dialog", z);
    }

    public final boolean isLoginPanelShowing(boolean z) {
        return getValueInternal("login_panel", z);
    }

    public final boolean isLongPressLayerShowing(boolean z) {
        return getValueInternal("long_press_layer", z);
    }

    public final boolean isLongPressPlayModalShowing(boolean z) {
        return getValueInternal("long_press_play_modal", z);
    }

    public final boolean isMixDialogShowing(boolean z) {
        return getValueInternal("mix_dialog", z);
    }

    public final boolean isMusicPanelShowing(boolean z) {
        return getValueInternal("music_panel", z);
    }

    public final boolean isOlderGuideShowing(boolean z) {
        return getValueInternal("older_guide", z);
    }

    public final boolean isPadControlPlaySpeedShowing(boolean z) {
        return getValueInternal("pad_control_play_speed", z);
    }

    public final boolean isPadSplitScreenDialogShowing(boolean z) {
        return getValueInternal("pad_split_screen_dialog", z);
    }

    public final boolean isPaymentPayDialogShowing(boolean z) {
        return getValueInternal("payment_pay_dialog", z);
    }

    public final boolean isPinTopConfirmPanelShowing(boolean z) {
        return getValueInternal("pin_top_confirm_panel", z);
    }

    public final boolean isPinTopUiPanelShowing(boolean z) {
        return getValueInternal("pin_top_ui_panel", z);
    }

    public final boolean isPlayletDialogShowing(boolean z) {
        return getValueInternal("playlet_dialog", z);
    }

    public final boolean isPoiPopupFragmentShowing(boolean z) {
        return getValueInternal("poi_anchor_panel", z);
    }

    public final boolean isPrivacyDialogShowing(boolean z) {
        return getValueInternal("privacy_policy_dialog", z);
    }

    public final boolean isPublicWelfareAnchorPanelShowing(boolean z) {
        return getValueInternal("public_welfare_anchor_panel", z);
    }

    public final boolean isQuickShareDialogShowing(boolean z) {
        return getValueInternal("quick_share_panel", z);
    }

    public final boolean isRVAdmirePanelShowing(boolean z) {
        return getValueInternal("related_video_admire_panel", z);
    }

    public final boolean isRecommendLlmAssistantPanelShowing(boolean z) {
        return getValueInternal("recommend_llm_assistant_panel", z);
    }

    public final boolean isSeriesRecDialogShowing(boolean z) {
        return getValueInternal("series_rec_dialog", z);
    }

    public final boolean isSharePanelShowing(boolean z) {
        return getValueInternal("share_panel", z);
    }

    public final boolean isShareToDailyGuideShowing(boolean z) {
        return getValueInternal("share_to_daily_guide", z);
    }

    public final boolean isShootGuideShowing(boolean z) {
        return getValueInternal("shoot_guide_popup", z);
    }

    public final boolean isSwipeUpGuideShowing(boolean z) {
        return getValueInternal("swipe_up_guide", z);
    }

    public final boolean isTopRightLuckyBagGuideShowing(boolean z) {
        return getValueInternal("top_right_lucky_bag", z);
    }

    public final boolean isTopTabEditPanelShowing(boolean z) {
        return getValueInternal("top_tab_edit_panel", z);
    }

    public final boolean isUploadProgressFragmentShowing(boolean z) {
        return getValueInternal("upload_progress_fragment", z);
    }

    public final boolean isVideoAnalPanelShowing(boolean z) {
        return getValueInternal("video_anal_panel", z);
    }

    public final boolean isWatchLaterDialogShowing(boolean z) {
        return getValueInternal("watch_later_panel", z);
    }

    public final boolean isWeeklyRecommendPanelShowing(boolean z) {
        return getValueInternal("weekly_recommend_panel", z);
    }

    public final void setAnchorDetailPageShowing(boolean z) {
        setValueInternal("anchor_detail_page", z);
    }

    public final void setBottom2TabReplacePanelShowing(boolean z) {
        setValueInternal("bottom_2_tab_replace_panel", z);
    }

    public final void setChapterPanelShowing(boolean z) {
        setValueInternal("chapter_panel", z);
    }

    public final void setCoCreatorPanelShowing(boolean z) {
        setValueInternal("cocreator_panel", z);
    }

    public final void setCommentKeyBoardShowing(boolean z) {
        setValueInternal("comment_key_board_show", z);
    }

    public final void setCommentPanelShowing(boolean z) {
        setValueInternal("comment_panel", z);
    }

    public final void setDanmaInputPanelShowing(boolean z) {
        setValueInternal("danma_input_panel", z);
    }

    public final void setDanmakuListPanelShowing(boolean z) {
        setValueInternal("danmaku_list_panel", z);
    }

    public final void setDanmakuReportPanelShowing(boolean z) {
        setValueInternal("danmaku_report_panel", z);
    }

    public final void setDanmakuSettingPanelShowing(boolean z) {
        setValueInternal("danmaku_setting_panel", z);
    }

    public final void setDanmakuShieldPanelShowing(boolean z) {
        setValueInternal("danmaku_shield_list_panel", z);
    }

    public final void setDeepReelPanelShowing(boolean z) {
        setValueInternal("deep_reel_panel", z);
    }

    public final void setDownloadDialogShowing(boolean z) {
        setValueInternal("download_dialog", z);
    }

    public final void setECAnchorPanelShowing(boolean z) {
        setValueInternal("ec_anchor_panel", z);
    }

    public final void setGameCPGameDetailDialogShowing(boolean z) {
        setValueInternal("gamecp_game_detail_panel", z);
    }

    public final void setHamletAnchorPanelShowing(boolean z) {
        setValueInternal("hamlet_anchor_panel", z);
    }

    public final void setHomePageControllerGuidePanelShowing(boolean z) {
        setValueInternal("homepage_controller_guide_panel", z);
    }

    public final void setHomePageControllerPanelShowing(boolean z) {
        setValueInternal("home_page_controller_panel", z);
    }

    public final void setHotSpotDialogShowing(boolean z) {
        setValueInternal("hot_spot_dialog", z);
    }

    public final void setLoginPanelShowing(boolean z) {
        setValueInternal("login_panel", z);
    }

    public final void setLongPressLayerShowing(boolean z) {
        setValueInternal("long_press_layer", z);
    }

    public final void setLongPressPlayModalShowing(boolean z) {
        setValueInternal("long_press_play_modal", z);
    }

    public final void setMixDialogShowing(boolean z) {
        setValueInternal("mix_dialog", z);
    }

    public final void setMovieAnchorDialogShowing(boolean z) {
        setValueInternal("movie_anchor_dialog", z);
    }

    public final void setMusicPanelShowing(boolean z) {
        setValueInternal("music_panel", z);
    }

    public final void setOlderGuideShowing(boolean z) {
        setValueInternal("older_guide", z);
    }

    public final void setPadControlPlaySpeedShowing(boolean z) {
        setValueInternal("pad_control_play_speed", z);
    }

    public final void setPadSplitScreenDialogShowing(boolean z) {
        setValueInternal("pad_split_screen_dialog", z);
    }

    public final void setPaymentPayDialogShowing(boolean z) {
        setValueInternal("payment_pay_dialog", z);
    }

    public final void setPinTopConfirmPanelShowing(boolean z) {
        setValueInternal("pin_top_confirm_panel", z);
    }

    public final void setPinTopUiPanelShowing(boolean z) {
        setValueInternal("pin_top_ui_panel", z);
    }

    public final void setPlayletDialogShowing(boolean z) {
        setValueInternal("playlet_dialog", z);
    }

    public final void setPoiPopupFragmentShowing(boolean z) {
        setValueInternal("poi_anchor_panel", z);
    }

    public final void setPublicWelfareAnchorPanelShowing(boolean z) {
        setValueInternal("public_welfare_anchor_panel", z);
    }

    public final void setQuestionAnchorDialogShowing(boolean z) {
        setValueInternal("question_anchor_dialog", z);
    }

    public final void setQuickShareDialogShowing(boolean z) {
        setValueInternal("quick_share_panel", z);
    }

    public final void setRVAdmirePanelShowing(boolean z) {
        setValueInternal("related_video_admire_panel", z);
    }

    public final void setRecommendLlmAsistantPanelState(boolean z) {
        setValueInternal("recommend_llm_assistant_panel", z);
    }

    public final void setRecommondContactActivityShowingState(boolean z) {
        setValueInternal("douyin_recommend_contact", z);
    }

    public final void setSeriesRecDialogShowing(boolean z) {
        setValueInternal("series_rec_dialog", z);
    }

    public final void setSharePanelShowing(boolean z) {
        setValueInternal("share_panel", z);
    }

    public final void setShareToDailyGuideShowing(boolean z) {
        setValueInternal("share_to_daily_guide", z);
    }

    public final void setShootGuideShowing(boolean z) {
        setValueInternal("shoot_guide_popup", z);
    }

    public final void setSwipeUpGuideShowing(boolean z) {
        setValueInternal("swipe_up_guide", z);
    }

    public final void setTopRightLuckyBagGuideShowing(boolean z) {
        setValueInternal("top_right_lucky_bag", z);
    }

    public final void setTopTabEditPanelShowing(boolean z) {
        setValueInternal("top_tab_edit_panel", z);
    }

    public final void setUploadProgressFragmentShowing(boolean z) {
        setValueInternal("upload_progress_fragment", z);
    }

    public final void setVideoAnalPanelShowing(boolean z) {
        setValueInternal("video_anal_panel", z);
    }

    public final void setWatchLaterDialogShowing(boolean z) {
        setValueInternal("watch_later_panel", z);
    }

    public final void setWeeklyRecommendPanelShowing(boolean z) {
        setValueInternal("weekly_recommend_panel", z);
    }

    public final void addCommentDialogShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("comment_panel", listener, true);
    }

    public final void addHomePageControllerGuidePanelShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("homepage_controller_guide_panel", listener, true);
    }

    public final void addHomepageBottom2TabReplacePanelShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("bottom_2_tab_replace_panel", listener, true);
    }

    public final void addHomepageEditPanelShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("top_tab_edit_panel", listener, true);
    }

    public final void addHomepagePinTopUiPanelShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("pin_top_ui_panel", listener, true);
    }

    public final void addOnCommentPanelShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("comment_panel", listener, true);
    }

    public final void addOnLoginPanelShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("login_panel", listener, true);
    }

    public final void addOnLongPressLayerShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("long_press_layer", listener, true);
    }

    public final void addOnOlderGuideShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("older_guide", listener, true);
    }

    public final void addOnRecommondContactActivityShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("douyin_recommend_contact", listener, true);
    }

    public final void addOnSharePanelShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("share_panel", listener, true);
    }

    public final void addOnSwipeUpGuideShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("swipe_up_guide", listener, true);
    }

    public final void addOnUploadProgressFragmentShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("upload_progress_fragment", listener, true);
    }

    public final void addShareDialogShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("share_panel", listener, true);
    }

    public final boolean isAnyDanmakuPanelShowing(boolean z) {
        if (getCurrentShowingDanmaPanel(z) != null) {
            return true;
        }
        return false;
    }

    public final boolean isAnyDialogShowing(boolean z) {
        if (getCurrentShowingDialog(z) != null) {
            return true;
        }
        return false;
    }

    public final void setHotSpotDialogShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("hot_spot_dialog", listener, true);
    }

    public final void setMixDialogShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("mix_dialog", listener, true);
    }

    public final void setOnPrivacyDialogStateChangeListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("privacy_policy_dialog", listener, true);
    }

    public final void setPaymentDialogShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("payment_pay_dialog", listener, true);
    }

    public final void setPlayetDialogShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("playlet_dialog", listener, true);
    }

    public final void setSeriesRecDialogShowingListener(OnGuideShowingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("series_rec_dialog", listener, true);
    }

    private final String getCurrentShowingDanmaPanel(boolean z) {
        if (isDanmaInputPanelShowing(z)) {
            return "danma_input_panel";
        }
        if (isDanmakuSettingPanelShowing(z)) {
            return "danmaku_setting_panel";
        }
        if (isDanmakuListPanelShowing(z)) {
            return "danmaku_list_panel";
        }
        if (isDanmakuReportPanelShowing(z)) {
            return "danmaku_report_panel";
        }
        if (isDanmakuShieldPanelShowing(z)) {
            return "danmaku_shield_list_panel";
        }
        return null;
    }

    public final String getCurrentShowingDialog(boolean z) {
        if (isAnyDanmakuPanelShowing(z)) {
            return getCurrentShowingDanmaPanel(z);
        }
        if (isCoCreatorPanelShowing(z)) {
            return "cocreator_panel";
        }
        if (isCommentKeyBoardShowing(z)) {
            return "comment_key_board_show";
        }
        if (isCommentPanelShowing(z)) {
            return "comment_panel";
        }
        if (isDownloadDialogShowing(z)) {
            return "download_dialog";
        }
        if (isDownloadedVideoShareDialogShowing(z)) {
            return "downloaded_video_share_dialog";
        }
        if (isGifDownloadDialogShowing(z)) {
            return "gif_download_dialog";
        }
        if (isGifShareDialogShowing(z)) {
            return "gif_share_dialog";
        }
        if (isHotSpotDialogShowing(z)) {
            return "hot_spot_dialog";
        }
        if (isLoginPanelShowing(z)) {
            return "login_panel";
        }
        if (isLongPressLayerShowing(z)) {
            return "long_press_layer";
        }
        if (isMixDialogShowing(z)) {
            return "mix_dialog";
        }
        if (isOlderGuideShowing(z)) {
            return "older_guide";
        }
        if (isPlayletDialogShowing(z)) {
            return "playlet_dialog";
        }
        if (isPadControlPlaySpeedShowing(z)) {
            return "pad_control_play_speed";
        }
        if (isPrivacyDialogShowing(z)) {
            return "privacy_policy_dialog";
        }
        if (isPoiPopupFragmentShowing(z)) {
            return "poi_anchor_panel";
        }
        if (isShareToDailyGuideShowing(z)) {
            return "share_to_daily_guide";
        }
        if (isSeriesRecDialogShowing(z)) {
            return "series_rec_dialog";
        }
        if (isSharePanelShowing(z)) {
            return "share_panel";
        }
        if (isSwipeUpGuideShowing(z)) {
            return "swipe_up_guide";
        }
        if (isShootGuideShowing(z)) {
            return "shoot_guide_popup";
        }
        if (isTopRightLuckyBagGuideShowing(z)) {
            return "top_right_lucky_bag";
        }
        if (isUploadProgressFragmentShowing(z)) {
            return "upload_progress_fragment";
        }
        if (isPublicWelfareAnchorPanelShowing(z)) {
            return "public_welfare_anchor_panel";
        }
        if (isPinTopConfirmPanelShowing(z)) {
            return "pin_top_confirm_panel";
        }
        if (isTopTabEditPanelShowing(z)) {
            return "top_tab_edit_panel";
        }
        if (isRVAdmirePanelShowing(z)) {
            return "related_video_admire_panel";
        }
        if (isHomePageControllerPanelShowing(z)) {
            return "home_page_controller_panel";
        }
        if (isVideoAnalPanelShowing(z)) {
            return "video_anal_panel";
        }
        if (isRecommendLlmAssistantPanelShowing(z)) {
            return "recommend_llm_assistant_panel";
        }
        if (isPaymentPayDialogShowing(z)) {
            return "payment_pay_dialog";
        }
        if (isBottom2TabReplacePanelShowing(z)) {
            return "bottom_2_tab_replace_panel";
        }
        if (isHomePageControllerGuidePanelShowing(z)) {
            return "homepage_controller_guide_panel";
        }
        if (isGameCPGameDetailDialogShowing(z)) {
            return "gamecp_game_detail_panel";
        }
        if (isWatchLaterDialogShowing(z)) {
            return "watch_later_panel";
        }
        if (isChapterPanelShowing(z)) {
            return "chapter_panel";
        }
        if (isMusicPanelShowing(z)) {
            return "music_panel";
        }
        if (isQuickShareDialogShowing(z)) {
            return "quick_share_panel";
        }
        if (isWeeklyRecommendPanelShowing(z)) {
            return "weekly_recommend_panel";
        }
        if (isAnchorDetailPageShowing(z)) {
            return "anchor_detail_page";
        }
        if (isLongPressPlayModalShowing(z)) {
            return "long_press_play_modal";
        }
        if (isHamletAnchorPanelShowing(z)) {
            return "hamlet_anchor_panel";
        }
        if (isDeepReelPanelShowing(z)) {
            return "deep_reel_panel";
        }
        if (isECAnchorShowing(z)) {
            return "ec_anchor_panel";
        }
        return null;
    }

    public final void addOnAnyPanelShowingListener(OnGuideShowingListener listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setStateChangeListenerInternal("any_panel", listener, z);
    }

    public final void removeObserver(String key, Observer<Boolean> observer) {
        MutableLiveData<Boolean> mutableLiveDataObtainLiveData;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        FeedPanelStateViewModel feedPanelStateViewModel = this.viewModel$1;
        if (feedPanelStateViewModel != null && (mutableLiveDataObtainLiveData = obtainLiveData(feedPanelStateViewModel, key)) != null) {
            mutableLiveDataObtainLiveData.removeObserver(observer);
        }
    }

    public DialogShowingManager(FeedPanelStateViewModel feedPanelStateViewModel, Context context) {
        FragmentActivity fragmentActivity;
        this.viewModel$1 = feedPanelStateViewModel;
        this.context = context;
        FeedPanelStateViewModel feedPanelStateViewModel2 = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            try {
                feedPanelStateViewModel2 = (FeedPanelStateViewModel) ViewModelProviders.of(fragmentActivity).get(O.C("DialogShowingManager", FeedPanelStateViewModel.class.getCanonicalName()), FeedPanelStateViewModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.vie1.dia42", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.activityViewModel = feedPanelStateViewModel2;
    }

    private final boolean getValueInternal(String str, boolean z) {
        MutableLiveData<Boolean> mutableLiveDataObtainLiveData;
        Boolean value;
        MutableLiveData<Boolean> mutableLiveDataObtainLiveData2;
        Boolean value2;
        if (z) {
            FeedPanelStateViewModel feedPanelStateViewModel = this.viewModel$1;
            if (feedPanelStateViewModel == null || (mutableLiveDataObtainLiveData2 = obtainLiveData(feedPanelStateViewModel, str)) == null || (value2 = mutableLiveDataObtainLiveData2.getValue()) == null) {
                return false;
            }
            return value2.booleanValue();
        }
        FeedPanelStateViewModel feedPanelStateViewModel2 = this.activityViewModel;
        if (feedPanelStateViewModel2 == null || (mutableLiveDataObtainLiveData = obtainLiveData(feedPanelStateViewModel2, str)) == null || (value = mutableLiveDataObtainLiveData.getValue()) == null) {
            return false;
        }
        return value.booleanValue();
    }

    private final void setValueInternal(String str, boolean z) {
        MutableLiveData<Boolean> mutableLiveDataObtainLiveData;
        for (FeedPanelStateViewModel feedPanelStateViewModel : CollectionsKt__CollectionsKt.listOf((Object[]) new FeedPanelStateViewModel[]{this.viewModel$1, this.activityViewModel})) {
            if (feedPanelStateViewModel != null && (mutableLiveDataObtainLiveData = obtainLiveData(feedPanelStateViewModel, str)) != null && !Intrinsics.areEqual(mutableLiveDataObtainLiveData.getValue(), Boolean.valueOf(z))) {
                mutableLiveDataObtainLiveData.setValue(Boolean.valueOf(z));
                if (z) {
                    feedPanelStateViewModel.setShowingPanelCounts(feedPanelStateViewModel.getShowingPanelCounts() + 1);
                } else {
                    feedPanelStateViewModel.setShowingPanelCounts(feedPanelStateViewModel.getShowingPanelCounts() - 1);
                }
            }
        }
    }

    private final MutableLiveData<Boolean> obtainLiveData(FeedPanelStateViewModel feedPanelStateViewModel, String str) {
        switch (str.hashCode()) {
            case -2144360174:
                if (!str.equals("long_press_layer")) {
                    return null;
                }
                return feedPanelStateViewModel.getLongPressLayerShowing();
            case -2104022812:
                if (!str.equals("top_right_lucky_bag")) {
                    return null;
                }
                return feedPanelStateViewModel.getTopRightLuckyBagGuideShowing();
            case -2032444765:
                if (!str.equals("top_tab_edit_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getTopTabEditPanel();
            case -1984529631:
                if (!str.equals("watch_later_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getWatchLaterBarPanel();
            case -1977015726:
                if (!str.equals("quick_share_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getQuickSharePanelShowing();
            case -1494166577:
                if (!str.equals("poi_anchor_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getPoiAnchorDialogShowing();
            case -1423182471:
                if (!str.equals("question_anchor_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getQuestionAnchorDialogShowing();
            case -1396380128:
                if (!str.equals("playlet_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getPlayletDialogShowing();
            case -1310321015:
                if (!str.equals("danmaku_shield_list_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getDanmakuShieldPanelShowing();
            case -1153676271:
                if (!str.equals("older_guide")) {
                    return null;
                }
                return feedPanelStateViewModel.getOlderGuideShowing();
            case -1119175597:
                if (!str.equals("danmaku_list_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getDanmakuListPanelShowing();
            case -1109403612:
                if (!str.equals("comment_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getCommentPanelShowing();
            case -1101285809:
                if (!str.equals("homepage_controller_guide_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getHomePageControllerGuidePanel();
            case -818601421:
                if (!str.equals("hot_spot_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getHotspotDialogShowing();
            case -689064821:
                if (!str.equals("mix_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getMixDialogShowing();
            case -524874067:
                if (!str.equals("pin_top_ui_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getPinTopUiPanel();
            case -208635325:
                if (!str.equals("gif_share_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getGifShareDialogShowing();
            case -67089052:
                if (!str.equals("upload_progress_fragment")) {
                    return null;
                }
                return feedPanelStateViewModel.getUploadProgressFragmentShowing();
            case -65677838:
                if (!str.equals("share_to_daily_guide")) {
                    return null;
                }
                return feedPanelStateViewModel.getShareToDailyGuideShowing();
            case -18520843:
                if (!str.equals("danma_input_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getDanmakuInputPanelShowing();
            case -18099452:
                if (!str.equals("downloaded_video_share_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getDownloadedVideoShareDialogShowing();
            case 37833418:
                if (!str.equals("pad_control_play_speed")) {
                    return null;
                }
                return feedPanelStateViewModel.getPadControlPlaySpeedShowing();
            case 106825951:
                if (!str.equals("download_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getDownloadDialogShowing();
            case 149739114:
                if (!str.equals("pad_split_screen_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getPadSplitScreenDialogShowing();
            case 158579602:
                if (!str.equals("chapter_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getChapterPanelShowing();
            case 393846597:
                if (!str.equals("cocreator_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getCocreatorPanelShowing();
            case 403708324:
                if (!str.equals("share_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getSharePanelShowing();
            case 587820867:
                if (!str.equals("movie_anchor_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getMovieAnchorDialogShowing();
            case 684302462:
                if (!str.equals("privacy_policy_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getPrivacyPolicyDialogShowing();
            case 691394222:
                if (!str.equals("bottom_2_tab_replace_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getBottom2TabReplacePanel();
            case 693821947:
                if (!str.equals("ec_anchor_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getEcAnchorPageShowing();
            case 731814098:
                if (!str.equals("deep_reel_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getDeepReelPanel();
            case 739609993:
                if (!str.equals("shoot_guide_popup")) {
                    return null;
                }
                return feedPanelStateViewModel.getShootGuidePopupShowing();
            case 742110467:
                if (!str.equals("weekly_recommend_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getWeeklyRecommendPanelShowing();
            case 799141873:
                if (!str.equals("home_page_controller_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getHomePageControllerPanel();
            case 833605106:
                if (!str.equals("douyin_recommend_contact")) {
                    return null;
                }
                return feedPanelStateViewModel.getDRecommendContactShowing();
            case 871468137:
                if (!str.equals("danmaku_report_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getDanmakuReportPanelShowing();
            case 924001317:
                if (!str.equals("danmaku_setting_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getDanmakuSettingPanelShowing();
            case 1049683556:
                if (!str.equals("gif_download_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getGifDownloadDialogShowing();
            case 1077969048:
                if (!str.equals("payment_pay_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getPaymentPayDialogShowing();
            case 1082093686:
                if (!str.equals("comment_key_board_show")) {
                    return null;
                }
                return feedPanelStateViewModel.getCommentKeyBoardShowing();
            case 1101532865:
                if (!str.equals("long_press_play_modal")) {
                    return null;
                }
                return feedPanelStateViewModel.getLongPressPlayModal();
            case 1122455395:
                if (!str.equals("gamecp_game_detail_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getGamecpGameDetailPanel();
            case 1316323261:
                if (!str.equals("swipe_up_guide")) {
                    return null;
                }
                return feedPanelStateViewModel.getSwipeUpGuideShowing();
            case 1494381465:
                if (!str.equals("story_page")) {
                    return null;
                }
                return feedPanelStateViewModel.getStoryPageShowing();
            case 1519858273:
                if (!str.equals("video_anal_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getVideoAnalPanel();
            case 1585933162:
                if (!str.equals("music_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getMusicPanelShowing();
            case 1654221230:
                if (!str.equals("login_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getLoginPanelShowing();
            case 1728857907:
                if (!str.equals("anchor_detail_page")) {
                    return null;
                }
                return feedPanelStateViewModel.getAnchorDetailPageShowing();
            case 1966513713:
                if (!str.equals("pin_top_confirm_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getPinTopConfirmPanel();
            case 2008544927:
                if (!str.equals("series_rec_dialog")) {
                    return null;
                }
                return feedPanelStateViewModel.getSeriesRecDialogShowing();
            case 2046150129:
                if (!str.equals("any_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getAnyPanelShowing();
            case 2089429006:
                if (!str.equals("recommend_llm_assistant_panel")) {
                    return null;
                }
                return feedPanelStateViewModel.getRecommendLlmAssistantPanel();
            default:
                return null;
        }
    }

    public final void observeLiveData(String key, LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
        MutableLiveData<Boolean> mutableLiveDataObtainLiveData;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        FeedPanelStateViewModel feedPanelStateViewModel = this.viewModel$1;
        if (feedPanelStateViewModel != null && (mutableLiveDataObtainLiveData = obtainLiveData(feedPanelStateViewModel, key)) != null) {
            mutableLiveDataObtainLiveData.observe(lifecycleOwner, observer);
        }
    }

    private final void setStateChangeListenerInternal(String str, OnGuideShowingListener onGuideShowingListener, boolean z) {
        FeedPanelStateViewModel feedPanelStateViewModel;
        if (z) {
            feedPanelStateViewModel = this.viewModel$1;
        } else {
            feedPanelStateViewModel = this.activityViewModel;
        }
        if (feedPanelStateViewModel != null && (this.context instanceof LifecycleOwner)) {
            Lazy lazy = DialogManagerLeak.LIZ;
            if (((Boolean) DialogManagerLeak.LIZ.getValue()).booleanValue()) {
                WeakReference weakReference = new WeakReference(onGuideShowingListener);
                MutableLiveData<Boolean> mutableLiveDataObtainLiveData = obtainLiveData(feedPanelStateViewModel, str);
                if (mutableLiveDataObtainLiveData != null) {
                    mutableLiveDataObtainLiveData.observe((LifecycleOwner) this.context, new AObjectS163S0100000_25(weakReference, 16));
                    return;
                }
                return;
            }
            MutableLiveData<Boolean> mutableLiveDataObtainLiveData2 = obtainLiveData(feedPanelStateViewModel, str);
            if (mutableLiveDataObtainLiveData2 == null) {
                return;
            }
            mutableLiveDataObtainLiveData2.observe((LifecycleOwner) this.context, new AObjectS163S0100000_25(onGuideShowingListener, 17));
        }
    }
}
