package com.ss.android.ugc.aweme.main;

/* loaded from: classes44.dex */
public interface MainTabPreferences {
    String getActivityLinkFirstLaunchTime(String str);

    long getCleanEffectsLastTime(long j);

    long getCleanPresetLastTime(long j);

    String getConsumedFeedsForLocationPopup(String str);

    boolean getShouldShowPrivacyPolicyDialog(boolean z);

    String getUnloginContentLanguage(String str);

    boolean hasAccessLocationRequested();

    String hasClickActivityDot(String str);

    String hasClickActivityLink(String str);

    boolean hasClickSearch(boolean z);

    boolean hasClosedActivityLink(boolean z);

    boolean hasLocationPopupShown(boolean z);

    boolean hasReadPhoneStateRequested();

    boolean hasShowUnloginContentLanguageDialog(boolean z);

    boolean hasShowedSwipeUpGuideAfterHomeTabRefresh(boolean z);

    boolean hasShowedSwipeUpGuideAfterPullDownRefresh(boolean z);

    boolean isCheckContentLanguageDialogWhenFirstLaunch(boolean z);

    boolean isSecondTabLastLandFollowTab();

    void setAccessLocationRequested(boolean z);

    void setActivityLinkFirstLaunchTime(String str);

    void setCheckContentLanugageDialogWhenFirstLaunch(boolean z);

    void setCleanEffectsLastTime(long j);

    void setCleanPresetLastTime(long j);

    void setClickSearch(boolean z);

    void setConsumedFeedsForLocationPopup(String str);

    void setHasClickActivityDot(String str);

    void setHasClickActivityLink(String str);

    void setHasClosedActivityLink(boolean z);

    void setHasLocationPopupShown(boolean z);

    void setHasShowUnloginContentLanguageDialog(boolean z);

    void setHasShowedSwipeUpGuideAfterHomeTabRefresh(boolean z);

    void setHasShowedSwipeUpGuideAfterPullDownRefresh(boolean z);

    void setLiveSquareGuideShown(boolean z);

    void setReadPhoneStateRequested(boolean z);

    void setSecondTabLastLandFollowTab(boolean z);

    void setShouldCleanEffectsAtFirstLaunch(boolean z);

    void setShouldShowNewDislikeGuide(boolean z);

    void setShouldShowNewFollowLocationGuide(boolean z);

    void setShouldShowNewLikeGuide(boolean z);

    void setShouldShowPrivacyPolicyDialog(boolean z);

    void setShouldShowSearchGuide(boolean z);

    void setShowFavoritesTips(boolean z);

    void setUnloginContentLanguage(String str);

    boolean shouldCleanEffectsAtFirstLaunch(boolean z);

    boolean shouldCloseLiveSquareGuide(boolean z);

    boolean shouldShowFavoritesTips(boolean z);

    boolean shouldShowNewDislikeGuide(boolean z);

    boolean shouldShowNewFollowLocationGuide(boolean z);

    boolean shouldShowNewLikeGuide(boolean z);

    boolean shouldShowSearchGuide(boolean z);
}
