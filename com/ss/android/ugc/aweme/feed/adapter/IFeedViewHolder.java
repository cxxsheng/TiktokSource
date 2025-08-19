package com.ss.android.ugc.aweme.feed.adapter;

import X.C1653130t0m;
import X.C1653430t1G;
import X.C1655810t56;
import X.C1672530tW4;
import X.C1690660tzJ;
import X.C2081007yn;
import X.InterfaceC1067450dm8;
import X.InterfaceC1653220t0v;
import X.InterfaceC1668730tPw;
import X.InterfaceC1970007gt;
import X.InterfaceC2195308c8;
import X.InterfaceC2209508eQ;
import X.InterfaceC2236208ij;
import X.InterfaceC8241033s;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatisticsBackup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import java.util.Map;

/* loaded from: classes28.dex */
public interface IFeedViewHolder extends InterfaceC8241033s, InterfaceC2236208ij {
    void bind(Aweme aweme);

    void bind(Aweme aweme, int i);

    void bindStoryList(Aweme aweme, int i);

    boolean blockCommonCleanModeEvent(boolean z);

    boolean canShowShareIcon(Aweme aweme);

    boolean enableVideoPlay();

    void enterDislikeMode(boolean z);

    void enterDislikeMode(boolean z, int i);

    Aweme getAweme();

    int getAwemeType();

    boolean getCleanMode();

    String getCollectionType();

    InterfaceC1668730tPw getCommerceDelegate();

    Context getContext();

    IFeedViewHolder getCurrentViewHolder();

    <T extends InterfaceC1970007gt> T getDelegateP(Class<T> cls);

    C1655810t56 getFeedFamiliarVM();

    IFeedPlayerView getFeedPlayerView();

    IFeedSlidesPhotosVM getFeedSlidesPhotosVM();

    InterfaceC2195308c8 getFeedUGView();

    FeedItemFragmentVM getFeedVM();

    Aweme getFromAweme();

    String getOriginRequestId();

    Aweme getOriginalAweme();

    C1653130t0m getPreparePlayConfig();

    View getRecommendLiveRootView();

    InterfaceC1067450dm8 getTrackNode();

    VideoItemParams getVideoItemParams();

    InterfaceC1653220t0v getVideoPlayerView();

    IFeedViewHolder getViewHolderByAwemeId(String str);

    int getViewHolderType();

    Aweme getWrappedOriginalAweme();

    void handleDoubleClick(Aweme aweme);

    void handlePageResume();

    void handlePauseP(C1690660tzJ c1690660tzJ);

    void handleResumeP(C1690660tzJ c1690660tzJ);

    String hashOfVideoView();

    boolean isIMScene();

    boolean isInDislikeMode();

    void onDestroyView();

    void onExitGuestMode();

    void onHolderPause(int i);

    void onHolderResume(int i);

    void onImTopShareClick();

    void onInstantiateItem();

    void onPageScrolled();

    void onPageSelected();

    void onPanelHandlePageResume();

    void onPause();

    void onPreScrolled();

    void onProgressBarStateChanged(boolean z);

    void onRecycle();

    void onResume();

    void onResumePlayInContinue(String str);

    void onStart();

    void onStop();

    void onStoryAwemeExchangeEvent(C2081007yn c2081007yn);

    void onUserLeaveHint();

    void onViewHolderDataChanged();

    void onViewHolderSelected(int i);

    void onViewHolderStartToSettle(int i);

    void onViewHolderUnSelected();

    void openCleanMode(boolean z);

    void postEvent(Object obj);

    void privateFeedSuccess(C1672530tW4 c1672530tW4);

    void releasePlayer();

    void scrollStateForNextViewHolder(int i);

    void scrollStateForPreviousViewHolder(int i);

    void setCurrentFrontierState(Long l);

    void setEnterMethodValue(String str);

    void setIsPageChangeDown(boolean z);

    void setLastConnectionTime(Long l);

    void setLastDisconnectionTime(Long l);

    void shareComplete(ShareCompleteEvent shareCompleteEvent);

    boolean stopSamplePlayProgressWhenPlayCompleted();

    void tryStartAnimationWhenScrolledIdle(int i);

    void tryStopAnimationWhenScrollStart();

    void unBind();

    void updateStatisticInfo(Map<String, AwemeStatisticsBackup> map, int i);

    /* renamed from: com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder$-CC, reason: invalid class name */
    /* loaded from: classes16.dex */
    public final /* synthetic */ class CC {
        public static void $default$bindStoryList(IFeedViewHolder iFeedViewHolder, Aweme aweme, int i) {
        }

        public static boolean $default$blockCommonCleanModeEvent(IFeedViewHolder iFeedViewHolder, boolean z) {
            return false;
        }

        public static boolean $default$canShowShareIcon(IFeedViewHolder iFeedViewHolder, Aweme aweme) {
            return false;
        }

        public static boolean $default$enableVideoPlay(IFeedViewHolder iFeedViewHolder) {
            return true;
        }

        public static String $default$getCollectionType(IFeedViewHolder iFeedViewHolder) {
            return "";
        }

        public static IFeedViewHolder $default$getCurrentViewHolder(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static InterfaceC1970007gt $default$getDelegateP(IFeedViewHolder iFeedViewHolder, Class cls) {
            return null;
        }

        public static C1655810t56 $default$getFeedFamiliarVM(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static IFeedPlayerView $default$getFeedPlayerViewTemp(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static IFeedSlidesPhotosVM $default$getFeedSlidesPhotosVM(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static FeedItemFragmentVM $default$getFeedVM(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static Aweme $default$getFromAweme(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static InterfaceC2209508eQ $default$getOnCommentTransYStartListener(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static OnShowHeightChangeListener $default$getOnShowHeightChangeListener(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static String $default$getOriginRequestId(IFeedViewHolder iFeedViewHolder) {
            return "";
        }

        public static C1653130t0m $default$getPreparePlayConfig(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static View $default$getRecommendLiveRootView(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static InterfaceC1067450dm8 $default$getTrackNode(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static VideoItemParams $default$getVideoItemParams(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static C1653430t1G $default$getVideoUiConfig(IFeedViewHolder iFeedViewHolder) {
            return null;
        }

        public static IFeedViewHolder $default$getViewHolderByAwemeId(IFeedViewHolder iFeedViewHolder, String str) {
            return null;
        }

        public static void $default$handlePageResume(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$handlePauseP(IFeedViewHolder iFeedViewHolder, C1690660tzJ c1690660tzJ) {
        }

        public static void $default$handleResumeP(IFeedViewHolder iFeedViewHolder, C1690660tzJ c1690660tzJ) {
        }

        public static String $default$hashOfVideoView(IFeedViewHolder iFeedViewHolder) {
            return "";
        }

        public static boolean $default$isCoverEnabled(IFeedViewHolder iFeedViewHolder) {
            return true;
        }

        public static boolean $default$isCoverLoad(IFeedViewHolder iFeedViewHolder) {
            return false;
        }

        public static boolean $default$isIMScene(IFeedViewHolder iFeedViewHolder) {
            return false;
        }

        public static boolean $default$isInDislikeMode(IFeedViewHolder iFeedViewHolder) {
            return false;
        }

        public static void $default$onExitGuestMode(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onImTopShareClick(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onLoadMoreErrer(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onPanelHandlePageResume(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onPlayFinish2Times(IFeedViewHolder iFeedViewHolder, String str) {
        }

        public static void $default$onPreScrolled(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onRecycle(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onResumePlayInContinue(IFeedViewHolder iFeedViewHolder, String str) {
        }

        public static void $default$onScrollIn(IFeedViewHolder iFeedViewHolder, float f) {
        }

        public static void $default$onScrollOut(IFeedViewHolder iFeedViewHolder, float f) {
        }

        public static void $default$onStart(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onStop(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onStoryAwemeExchangeEvent(IFeedViewHolder iFeedViewHolder, C2081007yn c2081007yn) {
        }

        public static void $default$onUserLeaveHint(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onViewHolderDataChanged(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$onViewHolderStartToSettle(int i, IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$postEvent(IFeedViewHolder iFeedViewHolder, Object obj) {
        }

        public static void $default$releasePlayer(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$scrollStateForNextViewHolder(int i, IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$scrollStateForPreviousViewHolder(int i, IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$setCurrentFrontierState(IFeedViewHolder iFeedViewHolder, Long l) {
        }

        public static void $default$setIsPageChangeDown(IFeedViewHolder iFeedViewHolder, boolean z) {
        }

        public static void $default$setLastConnectionTime(IFeedViewHolder iFeedViewHolder, Long l) {
        }

        public static void $default$setLastDisconnectionTime(IFeedViewHolder iFeedViewHolder, Long l) {
        }

        public static boolean $default$skipVerticalScrollCheck(IFeedViewHolder iFeedViewHolder) {
            return false;
        }

        public static boolean $default$stopSamplePlayProgressWhenPlayCompleted(IFeedViewHolder iFeedViewHolder) {
            return true;
        }

        public static boolean $default$toggleNewCleanMode(int i, IFeedViewHolder iFeedViewHolder) {
            return false;
        }

        public static void $default$tryOptimizeOverdraw(IFeedViewHolder iFeedViewHolder, boolean z) {
        }

        public static void $default$tryStartAnimationWhenScrolledIdle(int i, IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$tryStopAnimationWhenScrollStart(IFeedViewHolder iFeedViewHolder) {
        }

        public static void $default$updateStatisticInfo(IFeedViewHolder iFeedViewHolder, Map map, int i) {
        }
    }
}
