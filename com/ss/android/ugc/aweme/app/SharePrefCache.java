package com.ss.android.ugc.aweme.app;

import X.C1G9O;
import X.C1IMR;
import X.C438890H2u;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes49.dex */
public class SharePrefCache {
    public SharePrefCacheItem<String> adIntroUrl;
    public SharePrefCacheItem<String> adLandingPageConfig;
    public SharePrefCacheItem<String> adSouthNorthFirstSupportTeam;
    public SharePrefCacheItem<Long> adSouthNorthFirstSupportTime;
    public SharePrefCacheItem<Integer> arStickerFliterTimes;
    public SharePrefCacheItem<Integer> atFriendsShowType;
    public SharePrefCacheItem<Boolean> autoSaveVideo;
    public SharePrefCacheItem<Integer> beautyModel;
    public SharePrefCacheItem<String> billboardFansScheme;
    public SharePrefCacheItem<String> billboardStarScheme;
    public SharePrefCacheItem<String> brandScheme;
    public SharePrefCacheItem<Boolean> bulletResName;
    public List<SharePrefCacheItem> cacheItems;
    public SharePrefCacheItem<Boolean> canCreateInsights;
    public SharePrefCacheItem<Integer> canIm;
    public boolean collectAllItems;
    public SharePrefCacheItem<Boolean> commerceLiveCompatibleOld;
    public SharePrefCacheItem<Integer> completeProfilePolicyInterval;
    public SharePrefCacheItem<Integer> completeProfilePolicyTimes;
    public SharePrefCacheItem<Boolean> confirmUploadContacts;
    public SharePrefCacheItem<Long> contactsUploadedLastTime;
    public SharePrefCacheItem<Boolean> debugWebBar;
    public SharePrefCacheItem<Set<String>> defaultAvatarUrl;
    public SharePrefCacheItem<Integer> disableTaobao;
    public SharePrefCacheItem<String> downloadForbiddenToast;
    public SharePrefCacheItem<Integer> downloadMicroApp;
    public SharePrefCacheItem<String> downloadSdkConfig;
    public SharePrefCacheItem<Boolean> downloadStatusWhenPublish;
    public SharePrefCacheItem<Boolean> enableAntiAliasing;
    public SharePrefCacheItem<Boolean> enableCacheUserInsert;
    public SharePrefCacheItem<Boolean> enableCacheUserList;
    public SharePrefCacheItem<Boolean> enableFace2Face;
    public SharePrefCacheItem<Boolean> enableMessagePb2Json;
    public SharePrefCacheItem<Boolean> enableProfileActivityLink;
    public SharePrefCacheItem<Boolean> enableShoppingUser;
    public SharePrefCacheItem<Boolean> enableUltraResolution;
    public SharePrefCacheItem<Boolean> enableUploadPC;
    public SharePrefCacheItem<Long> festivalShareDonationTime;
    public SharePrefCacheItem<Long> fetchUserCacheIntervals;
    public SharePrefCacheItem<Integer> flashStatus;
    public SharePrefCacheItem<Integer> followFeedAsDefault;
    public SharePrefCacheItem<Long> followNoticeCloseTime;
    public SharePrefCacheItem<Integer> friendTabAvatarDuation;
    public SharePrefCacheItem<String> gameConfig;
    public SharePrefCacheItem<Boolean> geckoLocalTestUseOnline;
    public SharePrefCacheItem<String> guardianChild;
    public SharePrefCacheItem<String> guardianParent;
    public SharePrefCacheItem<Boolean> hasEnterBindPhone;
    public SharePrefCacheItem<Boolean> hasLongPressDislike;
    public SharePrefCacheItem<Boolean> hasShowHighQualityVideoTips;
    public SharePrefCacheItem<Boolean> hasShowRemarkNamePopup;
    public C1G9O helper;
    public SharePrefCacheItem<String> hitRankActivityProfileBackgroud;
    public SharePrefCacheItem<String> hitRankActivityStarBackground;
    public SharePrefCacheItem<Integer> hitRankActivityStatus;
    public SharePrefCacheItem<Integer> hotSearchWordsShowInterval;
    public SharePrefCacheItem<Boolean> iesOffline;
    public SharePrefCacheItem<Boolean> imCommentForwardEnabled;
    public SharePrefCacheItem<String> imCurrentLocaleLanguage;
    public SharePrefCacheItem<String> imUrlTemplate;
    public SharePrefCacheItem<Boolean> inUltraResBlackList;
    public SharePrefCacheItem<Long> invitedAllTimeStamp;
    public SharePrefCacheItem<String> invitedContacts;
    public SharePrefCacheItem<Boolean> isAwemePrivate;
    public SharePrefCacheItem<Boolean> isContactDialogShown;
    public SharePrefCacheItem<Boolean> isContactsUploaded;
    public SharePrefCacheItem<Boolean> isEnableUpdateUserDialog;
    public SharePrefCacheItem<Boolean> isFirstLaunch;
    public SharePrefCacheItem<Boolean> isFirstPublishAweme;
    public SharePrefCacheItem<Boolean> isFirstPublishComment;
    public SharePrefCacheItem<Boolean> isFirstReportVideo;
    public SharePrefCacheItem<Boolean> isGrantedLocationPermission;
    public SharePrefCacheItem<Boolean> isHotSearchAwemeBillboardEnable;
    public SharePrefCacheItem<Boolean> isHotSearchBillboardEnable;
    public SharePrefCacheItem<Boolean> isHotSearchMusicalBillboardEnable;
    public SharePrefCacheItem<Boolean> isHotSearchPositiveEnergyBillboardEnable;
    public SharePrefCacheItem<Boolean> isLike2DynamicBubbleHasShowed;
    public SharePrefCacheItem<Boolean> isOb;
    public SharePrefCacheItem<Boolean> isOldUser;
    public SharePrefCacheItem<Boolean> isPrivateAvailable;
    public SharePrefCacheItem<Boolean> isProfileBubbleShown;
    public SharePrefCacheItem<Boolean> isPublishSyncToHuoshan;
    public SharePrefCacheItem<Boolean> isPublishSyncToToutiao;
    public SharePrefCacheItem<Integer> isPublishSyncToToutiaoNew;
    public SharePrefCacheItem<Boolean> isShowAllowDownloadTipSetting;
    public SharePrefCacheItem<Boolean> isShowFavouriteIcon;
    public SharePrefCacheItem<Boolean> isShowFavouritePopup;
    public SharePrefCacheItem<Boolean> isShowHotSearchVideoTip;
    public SharePrefCacheItem<Boolean> isShowRankingIndicator;
    public SharePrefCacheItem<Boolean> isShowSyncToToutiaoDialog;
    public SharePrefCacheItem<Boolean> isShowUserFeedBackPoint;
    public SharePrefCacheItem<Boolean> isSyncToHuoshan;
    public SharePrefCacheItem<Boolean> isUseTTnet;
    public SharePrefCacheItem<String> jsActlogUrl;
    public SharePrefCacheItem<String> judgementClauseScheme;
    public SharePrefCacheItem<Long> lastCloseFeedUpdateUserDialog;
    public SharePrefCacheItem<Long> lastCloseUpdateUserDialog;
    public SharePrefCacheItem<Long> lastFeedCount;
    public SharePrefCacheItem<Long> lastFeedTime;
    public SharePrefCacheItem<Long> lastGetRelieveAwemeTime;
    public SharePrefCacheItem<Long> lastLockedTime;
    public SharePrefCacheItem<Boolean> lastPublishFailed;
    public SharePrefCacheItem<Long> lastShowBindHintTime;
    public SharePrefCacheItem<Long> lastShowProfileBindHintTime;
    public SharePrefCacheItem<String> lastUploadPassCode;
    public SharePrefCacheItem<Integer> lastUsableNetworkSpeed;
    public SharePrefCacheItem<Boolean> liveAgreement;
    public SharePrefCacheItem<Boolean> liveAnswer;
    public SharePrefCacheItem<Boolean> liveContactsVerify;
    public SharePrefCacheItem<String> lynxgameDebug;
    public SharePrefCacheItem<Set<String>> mGeckoChannels;
    public SharePrefCacheItem<Set<String>> mGeckoInitialHighPriorityChannels;
    public SharePrefCacheItem<Integer> mRnContextCreateTimeout;
    public SharePrefCacheItem<Boolean> mRnPreloadContextOn;
    public SharePrefCacheItem<Boolean> mRnSnapshotOn;
    public SharedPreferences mSharedPreferences;
    public final Object mUseHttpsLock;
    public SharePrefCacheItem<Boolean> mUseNewPackageNow;
    public SharePrefCacheItem<String> merchPickerUrl;
    public SharePrefCacheItem<String> miniAppLabTitle;
    public SharePrefCacheItem<Boolean> mockLiveMoney;
    public SharePrefCacheItem<Boolean> mockLiveResolution;
    public SharePrefCacheItem<Boolean> mockLiveSend;
    public SharePrefCacheItem<String> mpTab;
    public SharePrefCacheItem<Integer> multiSelectLimit;
    public SharePrefCacheItem<String> musicBillboardRuleUrl;
    public SharePrefCacheItem<String> musicRingtoneScheme;
    public SharePrefCacheItem<Integer> networkLibType;
    public SharePrefCacheItem<Boolean> newAnchorShowBubble;
    public SharePrefCacheItem<String> newbieHelpShopUrl;
    public SharePrefCacheItem<Long> normalGuideDisplayTimeIntervals;
    public SharePrefCacheItem<Integer> normalGuideDisplayTimes;
    public SharePrefCacheItem<Integer> noticeCountLatency;
    public SharePrefCacheItem<String> openAppBackLogParams;
    public SharePrefCacheItem<Integer> openImLink;
    public SharePrefCacheItem<Long> operationGuideDisplayTimeIntervals;
    public SharePrefCacheItem<Integer> operationGuideDisplayTimes;
    public SharePrefCacheItem<String> orderShareIntroUrl;
    public SharePrefCacheItem<String> poiErrorReport;
    public SharePrefCacheItem<String> previewGoodReport;
    public SharePrefCacheItem<Integer> privacyAccountFollowCount;
    public SharePrefCacheItem<String> privacyReminderH5Url;
    public SharePrefCacheItem<Float> profileCompletionThreshold;
    public SharePrefCacheItem<Float> profilePerfectionAvatar;
    public SharePrefCacheItem<Float> profilePerfectionBirthday;
    public SharePrefCacheItem<Float> profilePerfectionGender;
    public SharePrefCacheItem<Float> profilePerfectionHometown;
    public SharePrefCacheItem<Float> profilePerfectionLocation;
    public SharePrefCacheItem<Float> profilePerfectionNickname;
    public SharePrefCacheItem<Float> profilePerfectionSchool;
    public SharePrefCacheItem<Float> profilePerfectionShortId;
    public SharePrefCacheItem<Float> profilePerfectionSignature;
    public SharePrefCacheItem<Integer> promoteDialogPopupClickType;
    public SharePrefCacheItem<String> promoteDialogPopupPopupContent;
    public SharePrefCacheItem<Integer> promoteDialogPopupPopupInterval;
    public SharePrefCacheItem<String> promoteDialogPopupPopupLinkText;
    public SharePrefCacheItem<String> promoteDialogPopupPopupMsg;
    public SharePrefCacheItem<String> promoteDialogPopupPopupTitle;
    public SharePrefCacheItem<String> promoteDialogPopupPopupUrl;
    public SharePrefCacheItem<Integer> promoteDialogPopupTimesLimit;
    public SharePrefCacheItem<Boolean> promoteDialogShouldShow;
    public SharePrefCacheItem<String> reactAddShopUrl;
    public SharePrefCacheItem<String> reactEShopToolboxUrl;
    public List<String> recentList;
    public SharePrefCacheItem<Integer> refreshZhima;
    public SharePrefCacheItem<Boolean> removeFollowerSwitch;
    public SharePrefCacheItem<String> requestNotificationText;
    public SharePrefCacheItem<String> requestNotificationTitle;
    public SharePrefCacheItem<Boolean> rnFallback;
    public SharePrefCacheItem<String> sameCityActiveId;
    public SharePrefCacheItem<Integer> scrollToProfileGuideState;
    public SharePrefCacheItem<String> searchTrendBannerUrl;
    public SharePrefCacheItem<String> shopWishListUrl;
    public SharePrefCacheItem<Boolean> shouldShowFavouriteTip;
    public SharePrefCacheItem<Boolean> shouldShowPrivateAccountTipInProfile;
    public SharePrefCacheItem<Boolean> showAdIntroFlag;
    public SharePrefCacheItem<Boolean> showAddBusinessGoodsDot;
    public SharePrefCacheItem<Integer> showBindHintCount;
    public SharePrefCacheItem<Boolean> showFansCard;
    public SharePrefCacheItem<Integer> showHashTagBg;
    public SharePrefCacheItem<Boolean> showInteractionStickers;
    public SharePrefCacheItem<Boolean> showInvitedContactsFriends;
    public SharePrefCacheItem<Boolean> showMiniAppFreshGuideBubble;
    public SharePrefCacheItem<Boolean> showMiniAppFreshGuideDialog;
    public SharePrefCacheItem<Boolean> showMiniAppFreshGuideNotify;
    public SharePrefCacheItem<Boolean> showPlayerInfoUI;
    public SharePrefCacheItem<Integer> showProfileBindHintCount;
    public SharePrefCacheItem<Integer> showPromoteLicense;
    public SharePrefCacheItem<Boolean> showVideoBitrateInfo;
    public SharePrefCacheItem<String> starAtlasOrderWebUrl;
    public SharePrefCacheItem<String> starBillboardRuleUrl;
    public SharePrefCacheItem<Boolean> stickerArtEntry;
    public SharePrefCacheItem<String> stickerArtlistUrl;
    public SharePrefCacheItem<Integer> storyInfoStickerMaxCount;
    public SharePrefCacheItem<Boolean> storyPublishFriendsDuoshanBanner;
    public SharePrefCacheItem<Boolean> storyPublishSaveLocal;
    public SharePrefCacheItem<Boolean> storyRecordGuideShow;
    public SharePrefCacheItem<String> storyRegisterPublishSyncHintContent;
    public SharePrefCacheItem<String> storyRegisterPublishSyncHintH5Str;
    public SharePrefCacheItem<String> storyRegisterPublishSyncHintH5Url;
    public SharePrefCacheItem<String> storyRegisterPublishSyncHintTitle;
    public SharePrefCacheItem<Boolean> storySettingDoudouPhoto;
    public SharePrefCacheItem<Boolean> storySettingManualOpenDoudou;
    public SharePrefCacheItem<Integer> storySettingReplyPermission;
    public SharePrefCacheItem<Boolean> storySettingSyncDuoshan;
    public SharePrefCacheItem<Integer> storySettingSyncToast;
    public SharePrefCacheItem<Integer> storySettingViewPermission;
    public SharePrefCacheItem<Integer> storyTextStickerMaxCount;
    public SharePrefCacheItem<String> storyUnRegisterPublishSyncHintContent;
    public SharePrefCacheItem<String> storyUnRegisterPublishSyncHintH5Str;
    public SharePrefCacheItem<String> storyUnRegisterPublishSyncHintH5Url;
    public SharePrefCacheItem<String> storyUnRegisterPublishSyncHintTitle;
    public SharePrefCacheItem<Integer> swipeDataCount;
    public SharePrefCacheItem<Integer> syncTT;
    public SharePrefCacheItem<String> syncToTTUrl;
    public SharePrefCacheItem<Integer> tapDataCount;
    public SharePrefCacheItem<String> teenagerProtectionScheme;
    public SharePrefCacheItem<Long> todayVideoPlayTime;
    public SharePrefCacheItem<Boolean> ttRegion;
    public SharePrefCacheItem<Boolean> ttRoute;
    public SharePrefCacheItem<Integer> ultraResolutionLevel;
    public SharePrefCacheItem<Integer> updateUserFrequency;
    public SharePrefCacheItem<Integer> updateUserPosition;
    public SharePrefCacheItem<String> updateUserTimeInfo;
    public SharePrefCacheItem<String> updateUserTipContent;
    public SharePrefCacheItem<Long> uploadContactsNoticeLastShowTime;
    public SharePrefCacheItem<Integer> uploadContactsNoticeShowCount;
    public SharePrefCacheItem<String> uploadContactsPolicyCaption;
    public SharePrefCacheItem<Integer> uploadContactsPolicyInterval;
    public SharePrefCacheItem<String> uploadContactsPolicyPic;
    public SharePrefCacheItem<String> uploadContactsPolicyText;
    public SharePrefCacheItem<Integer> uploadContactsPolicyTimes;
    public SharePrefCacheItem<Boolean> useCronet;
    public volatile SharePrefCacheItem<Boolean> useHttps;
    public SharePrefCacheItem<Integer> useLiveWallpaper;
    public SharePrefCacheItem<String> useMergeMicroGame;
    public SharePrefCacheItem<Integer> useNewDouyinSaftyCenter;
    public SharePrefCacheItem<Boolean> useQOSBOEEnv;
    public SharePrefCacheItem<String> userAddLanguages;
    public SharePrefCacheItem<Integer> verifyExceed;
    public SharePrefCacheItem<Boolean> videoPreload;
    public SharePrefCacheItem<Boolean> videoSyncOpenSync;
    public SharePrefCacheItem<Integer> weakNetPreLoadSwitch;

    public static SharePrefCache inst() {
        return C1IMR.LIZ;
    }

    public SharedPreferences getSharePref() {
        return this.mSharedPreferences;
    }

    public boolean getImCommentForwardEnabled() {
        return getImCommentForwardEnabledItem().getCache().booleanValue();
    }

    public String getImUrlTemplate() {
        return getImUrlTemplateItem().getCache();
    }

    public boolean getIsFirstPublishAweme() {
        return getFirstPublishAwemeItem().getCache().booleanValue();
    }

    public boolean getIsFirstPublishComment() {
        return getFirstPublishCommentItem().getCache().booleanValue();
    }

    public int getMultiSelectLimit() {
        return getMultiSelectLimitItem().getCache().intValue();
    }

    public int getOpenImLink() {
        return getOpenImLinkItem().getCache().intValue();
    }

    private SharePrefCacheItem<Integer> getArStickerFliterTimesItem() {
        if (this.arStickerFliterTimes == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("ar_sticker_filter_guide_times", 0);
            this.arStickerFliterTimes = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.arStickerFliterTimes;
    }

    private SharePrefCacheItem<Boolean> getFirstPublishAwemeItem() {
        if (this.isFirstPublishAweme == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("first_publish_aweme", Boolean.TRUE);
            this.isFirstPublishAweme = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isFirstPublishAweme;
    }

    private SharePrefCacheItem<Boolean> getFirstPublishCommentItem() {
        if (this.isFirstPublishComment == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("first_publish_comment", Boolean.TRUE);
            this.isFirstPublishComment = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isFirstPublishComment;
    }

    public void clearCache() {
        collectAllItemsIfNeed();
        for (SharePrefCacheItem sharePrefCacheItem : this.cacheItems) {
            sharePrefCacheItem.LIZIZ(sharePrefCacheItem.LIZ, false);
        }
    }

    public SharePrefCacheItem<String> getAdIntroUrlItem() {
        if (this.adIntroUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("ad_intro_url", "");
            this.adIntroUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.adIntroUrl;
    }

    public SharePrefCacheItem<String> getAdLandingPageConfig() {
        if (this.adLandingPageConfig == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("ad_landing_page_config", "");
            this.adLandingPageConfig = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.adLandingPageConfig;
    }

    public SharePrefCacheItem<String> getAdSouthNorthFirstSupportTeam() {
        if (this.adSouthNorthFirstSupportTeam == null) {
            this.adSouthNorthFirstSupportTeam = new SharePrefCacheItem<>("ad_south_north_support_team", "");
        }
        return this.adSouthNorthFirstSupportTeam;
    }

    public SharePrefCacheItem<Long> getAdSouthNorthFirstSupportTime() {
        if (this.adSouthNorthFirstSupportTime == null) {
            this.adSouthNorthFirstSupportTime = new SharePrefCacheItem<>("ad_south_north_support_time", 0L);
        }
        return this.adSouthNorthFirstSupportTime;
    }

    public SharePrefCacheItem<String> getAppEnterForegroundTime() {
        if (this.updateUserTimeInfo == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("update_user_time_info", "");
            this.updateUserTimeInfo = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.updateUserTimeInfo;
    }

    public SharePrefCacheItem<Integer> getAtFriendsShowType() {
        if (this.atFriendsShowType == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("at_friends_show_type", 0);
            this.atFriendsShowType = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.atFriendsShowType;
    }

    public SharePrefCacheItem<Boolean> getAutoSaveVideo() {
        if (this.autoSaveVideo == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("auto_save_video", Boolean.TRUE);
            this.autoSaveVideo = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.autoSaveVideo;
    }

    public SharePrefCacheItem<Integer> getBeautyModelItem() {
        if (this.beautyModel == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("beauty_model", 0);
            this.beautyModel = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.beautyModel;
    }

    public SharePrefCacheItem<String> getBillboardFansScheme() {
        if (this.billboardFansScheme == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("billboard_fans_scheme", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fbillboard_fans%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_billboard_fans%26hide_nav_bar%3D1%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823");
            this.billboardFansScheme = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.billboardFansScheme;
    }

    public SharePrefCacheItem<String> getBillboardStarScheme() {
        if (this.billboardStarScheme == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("billboard_star_scheme", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fbillboard_star%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_billboard_star%26hide_nav_bar%3D1");
            this.billboardStarScheme = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.billboardStarScheme;
    }

    public SharePrefCacheItem<String> getBrandScheme() {
        if (this.brandScheme == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("brand_scheme", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fbrand_rank%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Furl%3Dhttps%253A%252F%252Faweme.snssdk.com%252Ffalcon%252Frn%252Fbrand_rank%26channel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_brand_rank%26hide_nav_bar%3D1");
            this.brandScheme = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.brandScheme;
    }

    public SharePrefCacheItem<Boolean> getBulletResName() {
        if (this.bulletResName == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("bullet_res_name", Boolean.TRUE);
            this.bulletResName = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.bulletResName;
    }

    public SharePrefCacheItem<Boolean> getCanCreateInsights() {
        if (this.canCreateInsights == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("can_create_insights", Boolean.FALSE);
            this.canCreateInsights = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.canCreateInsights;
    }

    public SharePrefCacheItem<Integer> getCanIm() {
        if (this.canIm == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("im_can_im", 1);
            this.canIm = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.canIm;
    }

    public SharePrefCacheItem<Boolean> getCommerceLiveCompatibleOld() {
        if (this.commerceLiveCompatibleOld == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("capatible_with_old_version", Boolean.FALSE);
            this.commerceLiveCompatibleOld = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.commerceLiveCompatibleOld;
    }

    public SharePrefCacheItem<Integer> getCompleteProfilePolicyInterval() {
        if (this.completeProfilePolicyInterval == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("completeprofilepolicy_interval", 0);
            this.completeProfilePolicyInterval = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.completeProfilePolicyInterval;
    }

    public SharePrefCacheItem<Integer> getCompleteProfilePolicyTimes() {
        if (this.completeProfilePolicyTimes == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("completeprofilepolicy_times", 0);
            this.completeProfilePolicyTimes = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.completeProfilePolicyTimes;
    }

    public SharePrefCacheItem<Boolean> getConfirmUploadContacts() {
        if (this.confirmUploadContacts == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("confirm_upload_contacts", Boolean.FALSE);
            this.confirmUploadContacts = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.confirmUploadContacts;
    }

    public SharePrefCacheItem<Long> getContactsUploadedLastTime() {
        if (this.contactsUploadedLastTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("contacts_uploaded_last_time", 0L);
            this.contactsUploadedLastTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.contactsUploadedLastTime;
    }

    public SharePrefCacheItem<String> getCurrentLocaleLanguage() {
        if (this.imCurrentLocaleLanguage == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("im_current_locale", Locale.CHINESE.getLanguage());
            this.imCurrentLocaleLanguage = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.imCurrentLocaleLanguage;
    }

    public SharePrefCacheItem<Boolean> getDebugWebBar() {
        if (this.debugWebBar == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("debug_web_bar", Boolean.TRUE);
            this.debugWebBar = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.debugWebBar;
    }

    public SharePrefCacheItem<Set<String>> getDefaultAvatarUrl() {
        if (this.defaultAvatarUrl == null) {
            SharePrefCacheItem<Set<String>> sharePrefCacheItem = new SharePrefCacheItem<>("default_avatarurl", new HashSet());
            this.defaultAvatarUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.defaultAvatarUrl;
    }

    public SharePrefCacheItem<Integer> getDisableTaobao() {
        if (this.disableTaobao == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("disable_taobao", 0);
            this.disableTaobao = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.disableTaobao;
    }

    public SharePrefCacheItem<String> getDownloadForbiddenToast() {
        if (this.downloadForbiddenToast == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("download_forbidden_toast", "");
            this.downloadForbiddenToast = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.downloadForbiddenToast;
    }

    public SharePrefCacheItem<Integer> getDownloadMicroApp() {
        if (this.downloadMicroApp == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("download_micro_app", 1);
            this.downloadMicroApp = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.downloadMicroApp;
    }

    public SharePrefCacheItem<String> getDownloadSdkConfig() {
        if (this.downloadSdkConfig == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("download_sdk_config", "");
            this.downloadSdkConfig = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.downloadSdkConfig;
    }

    public SharePrefCacheItem<Boolean> getDownloadStatusWhenPublish() {
        if (this.downloadStatusWhenPublish == null) {
            this.downloadStatusWhenPublish = new SharePrefCacheItem<>("download_status_when_publish", Boolean.TRUE);
        }
        return this.downloadStatusWhenPublish;
    }

    public SharePrefCacheItem<Boolean> getEableUltraResolution() {
        if (this.enableUltraResolution == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enable_ultra_resolution", Boolean.FALSE);
            this.enableUltraResolution = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableUltraResolution;
    }

    public SharePrefCacheItem<Boolean> getEnableAntiAliasing() {
        if (this.enableAntiAliasing == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enable_anti_aliasing", Boolean.FALSE);
            this.enableAntiAliasing = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableAntiAliasing;
    }

    public SharePrefCacheItem<Boolean> getEnableFace2Face() {
        if (this.enableFace2Face == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enable_face_to_face", Boolean.TRUE);
            this.enableFace2Face = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableFace2Face;
    }

    public SharePrefCacheItem<Boolean> getEnableProfileActivityLink() {
        if (this.enableProfileActivityLink == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enable_profile_link", Boolean.FALSE);
            this.enableProfileActivityLink = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableProfileActivityLink;
    }

    public synchronized SharePrefCacheItem<Boolean> getEnableShoppingUser() {
        if (this.enableShoppingUser == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enable_shopping_user", Boolean.FALSE);
            this.enableShoppingUser = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableShoppingUser;
    }

    public SharePrefCacheItem<Boolean> getEnableUploadPC() {
        if (this.enableUploadPC == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enableuploadpc", Boolean.TRUE);
            this.enableUploadPC = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableUploadPC;
    }

    public SharePrefCacheItem<Long> getFestivalShareDonationTime() {
        if (this.festivalShareDonationTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("festival_share_donation_time", 0L);
            this.festivalShareDonationTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.festivalShareDonationTime;
    }

    public SharePrefCacheItem<Long> getFetchUserCacheIntervals() {
        if (this.fetchUserCacheIntervals == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("fetch_user_cache_intervals", 0L);
            this.fetchUserCacheIntervals = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.fetchUserCacheIntervals;
    }

    public SharePrefCacheItem<Integer> getFlashStatus() {
        if (this.flashStatus == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("flash_status", 0);
            this.flashStatus = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.flashStatus;
    }

    public SharePrefCacheItem<Integer> getFollowFeedAsDefault() {
        if (this.followFeedAsDefault == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("follow_feed_as_default", 0);
            this.followFeedAsDefault = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.followFeedAsDefault;
    }

    public SharePrefCacheItem<Long> getFollowNoticeCloseTime() {
        if (this.followNoticeCloseTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("follow_notice_close_time", 0L);
            this.followNoticeCloseTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.followNoticeCloseTime;
    }

    public SharePrefCacheItem<Integer> getFriendTabAvatarDuation() {
        if (this.friendTabAvatarDuation == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("friend_tab_avatar_duration", 0);
            this.friendTabAvatarDuation = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.friendTabAvatarDuation;
    }

    public SharePrefCacheItem<String> getGameConfig() {
        if (this.gameConfig == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("aweme_game_config", "");
            this.gameConfig = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.gameConfig;
    }

    public SharePrefCacheItem<Set<String>> getGeckoChannels() {
        if (this.mGeckoChannels == null) {
            SharePrefCacheItem<Set<String>> sharePrefCacheItem = new SharePrefCacheItem<>("gecko_init_channels", new HashSet());
            this.mGeckoChannels = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mGeckoChannels;
    }

    public SharePrefCacheItem<Set<String>> getGeckoInitialHighPriorityChannels() {
        if (this.mGeckoInitialHighPriorityChannels == null) {
            SharePrefCacheItem<Set<String>> sharePrefCacheItem = new SharePrefCacheItem<>("initial_high_priority_channel", new HashSet());
            this.mGeckoInitialHighPriorityChannels = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mGeckoInitialHighPriorityChannels;
    }

    public SharePrefCacheItem<Boolean> getGeckoLocalTestUseOnline() {
        if (this.geckoLocalTestUseOnline == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("gecko_local_test_use_online", Boolean.FALSE);
            this.geckoLocalTestUseOnline = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.geckoLocalTestUseOnline;
    }

    public SharePrefCacheItem<String> getGuardianChildScheme() {
        if (this.guardianChild == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("guardian_child", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fguardian_child_d%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_guardian_child_d%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1");
            this.guardianChild = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.guardianChild;
    }

    public SharePrefCacheItem<String> getGuardianParentScheme() {
        if (this.guardianParent == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("guardian_parent", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fguardian_parent_d%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_guardian_parent_d%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1");
            this.guardianParent = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.guardianParent;
    }

    public SharePrefCacheItem<Boolean> getHasEnterBindPhone() {
        if (this.hasEnterBindPhone == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("has_enter_bind_phone", Boolean.FALSE);
            this.hasEnterBindPhone = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hasEnterBindPhone;
    }

    public SharePrefCacheItem<Boolean> getHasLongPressDislike() {
        if (this.hasLongPressDislike == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("has_long_pressed_dislike", Boolean.FALSE);
            this.hasLongPressDislike = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hasLongPressDislike;
    }

    public SharePrefCacheItem<Boolean> getHasShowRemarkNamePopup() {
        if (this.hasShowRemarkNamePopup == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_show_remarkname_popup", Boolean.FALSE);
            this.hasShowRemarkNamePopup = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hasShowRemarkNamePopup;
    }

    public SharePrefCacheItem<String> getHitRankActivityProfileBackground() {
        if (this.hitRankActivityProfileBackgroud == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("HIT_RANK_ACTIVITY_PROFILE_BACKGROUND", "");
            this.hitRankActivityProfileBackgroud = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hitRankActivityProfileBackgroud;
    }

    public SharePrefCacheItem<String> getHitRankActivityStarBackground() {
        if (this.hitRankActivityStarBackground == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("hit_rank_activity_star_background", "");
            this.hitRankActivityStarBackground = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hitRankActivityStarBackground;
    }

    public SharePrefCacheItem<Integer> getHitRankActivityStatus() {
        if (this.hitRankActivityStatus == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("hit_rank_activity_status", 0);
            this.hitRankActivityStatus = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hitRankActivityStatus;
    }

    public SharePrefCacheItem<Integer> getHotSearchWordsShowInterval() {
        if (this.hotSearchWordsShowInterval == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("hot_search_words_show_interval", 2);
            this.hotSearchWordsShowInterval = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hotSearchWordsShowInterval;
    }

    public SharePrefCacheItem<Boolean> getIesOffline() {
        if (this.iesOffline == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("iesoffline", Boolean.TRUE);
            this.iesOffline = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.iesOffline;
    }

    public SharePrefCacheItem<Boolean> getImCommentForwardEnabledItem() {
        if (this.imCommentForwardEnabled == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("im_comment_forward_enabled", Boolean.TRUE);
            this.imCommentForwardEnabled = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.imCommentForwardEnabled;
    }

    public SharePrefCacheItem<String> getImUrlTemplateItem() {
        if (this.imUrlTemplate == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("im_url_template", "");
            this.imUrlTemplate = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.imUrlTemplate;
    }

    public SharePrefCacheItem<String> getInvitedContacts() {
        if (this.invitedContacts == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("invite_friends", "");
            this.invitedContacts = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.invitedContacts;
    }

    public SharePrefCacheItem<Boolean> getIsAwemePrivate() {
        if (this.isAwemePrivate == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_aweme_private", Boolean.FALSE);
            this.isAwemePrivate = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isAwemePrivate;
    }

    public SharePrefCacheItem<Boolean> getIsContactsUploaded() {
        if (this.isContactsUploaded == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("contacts_uploaded", Boolean.FALSE);
            this.isContactsUploaded = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isContactsUploaded;
    }

    public SharePrefCacheItem<Boolean> getIsEnableCacheUserInsert() {
        if (this.enableCacheUserInsert == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enable_cache_user_insert", Boolean.FALSE);
            this.enableCacheUserInsert = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableCacheUserInsert;
    }

    public SharePrefCacheItem<Boolean> getIsEnableCacheUserList() {
        if (this.enableCacheUserList == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("enable_cache_user_list", Boolean.FALSE);
            this.enableCacheUserList = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableCacheUserList;
    }

    public SharePrefCacheItem<Boolean> getIsEnableUpdateUserDialog() {
        if (this.isEnableUpdateUserDialog == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_enable_update_user", Boolean.FALSE);
            this.isEnableUpdateUserDialog = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isEnableUpdateUserDialog;
    }

    public SharePrefCacheItem<Boolean> getIsFirstLaunch() {
        if (this.isFirstLaunch == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_first_lauch", Boolean.TRUE);
            this.isFirstLaunch = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isFirstLaunch;
    }

    public SharePrefCacheItem<Boolean> getIsFirstReportVideo() {
        if (this.isFirstReportVideo == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_first_report_video", Boolean.TRUE);
            this.isFirstReportVideo = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isFirstReportVideo;
    }

    public SharePrefCacheItem<Boolean> getIsGrantedLocationPermission() {
        if (this.isGrantedLocationPermission == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("location_granted", Boolean.FALSE);
            this.isGrantedLocationPermission = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isGrantedLocationPermission;
    }

    public SharePrefCacheItem<Boolean> getIsHotSearchAwemeBillboardEnable() {
        if (this.isHotSearchAwemeBillboardEnable == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_hot_search_aweme_billboard_enable", Boolean.FALSE);
            this.isHotSearchAwemeBillboardEnable = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isHotSearchAwemeBillboardEnable;
    }

    public SharePrefCacheItem<Boolean> getIsHotSearchBillboardEnable() {
        if (this.isHotSearchBillboardEnable == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_hot_search_billboard_enable", Boolean.FALSE);
            this.isHotSearchBillboardEnable = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isHotSearchBillboardEnable;
    }

    public SharePrefCacheItem<Boolean> getIsHotSearchMusicalBillboardEnable() {
        if (this.isHotSearchMusicalBillboardEnable == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_hot_search_music_billboard_enable", Boolean.FALSE);
            this.isHotSearchMusicalBillboardEnable = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isHotSearchMusicalBillboardEnable;
    }

    public SharePrefCacheItem<Boolean> getIsHotSearchPositiveEnergyBillboardEnable() {
        if (this.isHotSearchPositiveEnergyBillboardEnable == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_hot_search_positive_energy_billboard_enable", Boolean.FALSE);
            this.isHotSearchPositiveEnergyBillboardEnable = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isHotSearchPositiveEnergyBillboardEnable;
    }

    public SharePrefCacheItem<Boolean> getIsLike2DynamicBubbleHasShowed() {
        if (this.isLike2DynamicBubbleHasShowed == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("profile_like2dynamic_bubble_has_showed", Boolean.FALSE);
            this.isLike2DynamicBubbleHasShowed = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isLike2DynamicBubbleHasShowed;
    }

    public SharePrefCacheItem<Boolean> getIsOldUser() {
        if (this.isOldUser == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("old_user", Boolean.FALSE);
            this.isOldUser = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isOldUser;
    }

    public SharePrefCacheItem<Boolean> getIsPrivateAvailable() {
        if (this.isPrivateAvailable == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("private_aweme_available", Boolean.TRUE);
            this.isPrivateAvailable = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isPrivateAvailable;
    }

    public SharePrefCacheItem<Boolean> getIsProfileBubbleShown() {
        if (this.isProfileBubbleShown == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("profile_bubble_shown", Boolean.TRUE);
            this.isProfileBubbleShown = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isProfileBubbleShown;
    }

    public SharePrefCacheItem<Boolean> getIsShowAllowDownloadTipSetting() {
        if (this.isShowAllowDownloadTipSetting == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("isShowAllowDownloadTip", Boolean.FALSE);
            this.isShowAllowDownloadTipSetting = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isShowAllowDownloadTipSetting;
    }

    public SharePrefCacheItem<Boolean> getIsShowFavouriteIcon() {
        if (this.isShowFavouriteIcon == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_favourite_icon", Boolean.FALSE);
            this.isShowFavouriteIcon = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isShowFavouriteIcon;
    }

    public SharePrefCacheItem<Boolean> getIsShowFavouritePopup() {
        if (this.isShowFavouritePopup == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_show_favourite_popup", Boolean.TRUE);
            this.isShowFavouritePopup = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isShowFavouritePopup;
    }

    public SharePrefCacheItem<Boolean> getIsShowHotSearchVideoTip() {
        if (this.isShowHotSearchVideoTip == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_show_hot_search_video_tip", Boolean.TRUE);
            this.isShowHotSearchVideoTip = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isShowHotSearchVideoTip;
    }

    public SharePrefCacheItem<Boolean> getIsShowRankingIndicator() {
        if (this.isShowRankingIndicator == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_show_ranking_indicator", Boolean.TRUE);
            this.isShowRankingIndicator = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isShowRankingIndicator;
    }

    public SharePrefCacheItem<Boolean> getIsUseTTnet() {
        if (this.isUseTTnet == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_use_ttnet", Boolean.FALSE);
            this.isUseTTnet = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isUseTTnet;
    }

    public SharePrefCacheItem<String> getJsActlogUrl() {
        if (this.jsActlogUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("js_actlog_url", "");
            this.jsActlogUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.jsActlogUrl;
    }

    public SharePrefCacheItem<String> getJudgementClauseScheme() {
        if (this.judgementClauseScheme == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("judgement_clause_scheme", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fjudgment_clause%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_judgment_clause%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1");
            this.judgementClauseScheme = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.judgementClauseScheme;
    }

    public SharePrefCacheItem<Long> getLastCloseFeedUpdateDialogTime() {
        if (this.lastCloseFeedUpdateUserDialog == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("last_close_feed_update_user_dialog", 0L);
            this.lastCloseFeedUpdateUserDialog = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastCloseFeedUpdateUserDialog;
    }

    public SharePrefCacheItem<Long> getLastCloseUpdateDialogTime() {
        if (this.lastCloseUpdateUserDialog == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("last_close_update_user_dialog", 0L);
            this.lastCloseUpdateUserDialog = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastCloseUpdateUserDialog;
    }

    public SharePrefCacheItem<Long> getLastFeedCount() {
        if (this.lastFeedCount == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("last_feed_count", 0L);
            this.lastFeedCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastFeedCount;
    }

    public SharePrefCacheItem<Long> getLastFeedTime() {
        if (this.lastFeedTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("last_feed_time", 0L);
            this.lastFeedTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastFeedTime;
    }

    public SharePrefCacheItem<Long> getLastGetRelieveAwemeTime() {
        if (this.lastGetRelieveAwemeTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("has_relieve_aweme", 0L);
            this.lastGetRelieveAwemeTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastGetRelieveAwemeTime;
    }

    public SharePrefCacheItem<Long> getLastInviteAllTimeStampItem() {
        if (this.invitedAllTimeStamp == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("contact_invite_all_time_stamp", 0L);
            this.invitedAllTimeStamp = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.invitedAllTimeStamp;
    }

    public SharePrefCacheItem<Long> getLastLockedTime() {
        if (this.lastLockedTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("last_append_video_time", 0L);
            this.lastLockedTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastLockedTime;
    }

    public SharePrefCacheItem<Boolean> getLastPublishFailed() {
        if (this.lastPublishFailed == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("last_publish_failed", Boolean.FALSE);
            this.lastPublishFailed = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastPublishFailed;
    }

    public SharePrefCacheItem<Long> getLastShowBindHintTime() {
        if (this.lastShowBindHintTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("lastShowBindHintTime", 0L);
            this.lastShowBindHintTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastShowBindHintTime;
    }

    public SharePrefCacheItem<Long> getLastShowProfileBindHintTime() {
        if (this.lastShowProfileBindHintTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("lastShowProfileBindHintTime", 0L);
            this.lastShowProfileBindHintTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastShowProfileBindHintTime;
    }

    public SharePrefCacheItem<String> getLastUploadPassCode() {
        if (this.lastUploadPassCode == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("hasuploadpasscode", "");
            this.lastUploadPassCode = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lastUploadPassCode;
    }

    public SharePrefCacheItem<Integer> getLastUsableNetworkSpeed() {
        if (this.lastUsableNetworkSpeed == null) {
            this.lastUsableNetworkSpeed = new SharePrefCacheItem<>("last_usable_network_speed", -1);
        }
        return this.lastUsableNetworkSpeed;
    }

    public SharePrefCacheItem<String> getLynxGameDebug() {
        if (this.lynxgameDebug == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("interactive_sdk_debug_for_lynx", "");
            this.lynxgameDebug = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.lynxgameDebug;
    }

    public SharePrefCacheItem<String> getMerchPickerUrl() {
        if (this.merchPickerUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("merch_share_url", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Flive_merch%3Fhide_status_bar%3D1%26hide_nav_bar%3D1%26loading_bgcolor%3DFFFFFF%26bg_theme%3DFFFFFF%26disable_pop_gesture%3D1%26disablePopGesture%3D1%26popup_mode%3D1&hide_status_bar=1&hide_nav_bar=1&loading_bgcolor=FFFFFF&bg_theme=FFFFFF&disable_pop_gesture=1&disablePopGesture=1&popup_mode=1");
            this.merchPickerUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.merchPickerUrl;
    }

    public SharePrefCacheItem<String> getMiniAppLabelTitle() {
        if (this.miniAppLabTitle == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("lab_title", "");
            this.miniAppLabTitle = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.miniAppLabTitle;
    }

    public SharePrefCacheItem<String> getMpTab() {
        if (this.mpTab == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("mp_tab", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fmp_tab%3Fhide_nav_bar%3D1%26enter_from%3DrnToWeb");
            this.mpTab = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mpTab;
    }

    public SharePrefCacheItem<Integer> getMultiSelectLimitItem() {
        if (this.multiSelectLimit == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("multi_select_limit", 10);
            this.multiSelectLimit = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.multiSelectLimit;
    }

    public SharePrefCacheItem<String> getMusicBillboardRuleUrl() {
        if (this.musicBillboardRuleUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("music_billboard_rule_url", "");
            this.musicBillboardRuleUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.musicBillboardRuleUrl;
    }

    public SharePrefCacheItem<String> getMusicRingtoneScheme() {
        if (this.musicRingtoneScheme == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("music_ringtone_scheme", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fringtone%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_ringtone%26bg_theme%3D%2523161823%26hide_nav_bar%3D1");
            this.musicRingtoneScheme = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.musicRingtoneScheme;
    }

    public SharePrefCacheItem<Integer> getNetworkLibTypeItem() {
        if (this.networkLibType == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("network_lib_type", 1);
            this.networkLibType = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.networkLibType;
    }

    public SharePrefCacheItem<Boolean> getNewAnchorShowBubble() {
        if (this.newAnchorShowBubble == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("new_anchor_show_bubble", Boolean.FALSE);
            this.newAnchorShowBubble = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.newAnchorShowBubble;
    }

    public synchronized SharePrefCacheItem<String> getNewbieHelpShopUrl() {
        if (this.newbieHelpShopUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("newbie_help_shop_url", "");
            this.newbieHelpShopUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.newbieHelpShopUrl;
    }

    public SharePrefCacheItem<Long> getNormalGuideDisplayTimeIntervals() {
        if (this.normalGuideDisplayTimeIntervals == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("normal_guide_display_time_intervals", 0L);
            this.normalGuideDisplayTimeIntervals = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.normalGuideDisplayTimeIntervals;
    }

    public SharePrefCacheItem<Integer> getNormalGuideDisplayTimes() {
        if (this.normalGuideDisplayTimes == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("normal_guide_display_times", 0);
            this.normalGuideDisplayTimes = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.normalGuideDisplayTimes;
    }

    public SharePrefCacheItem<Integer> getNoticeCountLatency() {
        if (this.noticeCountLatency == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("notice_count_latency", 0);
            this.noticeCountLatency = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.noticeCountLatency;
    }

    public SharePrefCacheItem<String> getOpenAppBackLogParams() {
        if (this.openAppBackLogParams == null) {
            this.openAppBackLogParams = new SharePrefCacheItem<>("open_app_back_log_params", "");
        }
        return this.openAppBackLogParams;
    }

    public SharePrefCacheItem<Integer> getOpenImLinkItem() {
        if (this.openImLink == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("open_im_link", 1);
            this.openImLink = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.openImLink;
    }

    public SharePrefCacheItem<Long> getOperationGuideDisplayTimeIntervals() {
        if (this.operationGuideDisplayTimeIntervals == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("operation_guide_display_time_intervals", 0L);
            this.operationGuideDisplayTimeIntervals = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.operationGuideDisplayTimeIntervals;
    }

    public SharePrefCacheItem<Integer> getOperationGuideDisplayTimes() {
        if (this.operationGuideDisplayTimes == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("operation_guide_display_times", 0);
            this.operationGuideDisplayTimes = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.operationGuideDisplayTimes;
    }

    public SharePrefCacheItem<String> getOrderShareIntroUrl() {
        if (this.orderShareIntroUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("order_share_intro_url", "");
            this.orderShareIntroUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.orderShareIntroUrl;
    }

    public SharePrefCacheItem<String> getPoiErrorReport() {
        if (this.poiErrorReport == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("poi_error_report", "aweme://webview/?hide_nav_bar=1&url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fpoi_mwa%2Fquestion_feedback%3Fhide_nav_bar%3D1%26status_bar_style_type%3D0%26status_bar_color%3DFFFFFF%26loading_bgcolor%3DFFFFFF%26status_font_dark%3D1%26force_theme%3Dlight");
            this.poiErrorReport = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.poiErrorReport;
    }

    public SharePrefCacheItem<String> getPreviewGoodReport() {
        if (this.previewGoodReport == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("preview_good_report", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fgoods_report%3Fhide_status_bar%3D0%26hide_nav_bar%3D1%26loading_bgcolor%3D%2523161823&hide_status_bar=0&hide_nav_bar=1&loading_bgcolor=%23161823");
            this.previewGoodReport = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.previewGoodReport;
    }

    public SharePrefCacheItem<Integer> getPrivacyAccountFollowCount() {
        if (this.privacyAccountFollowCount == null) {
            this.privacyAccountFollowCount = new SharePrefCacheItem<>("privacy_account_follow_count", 0);
        }
        return this.privacyAccountFollowCount;
    }

    public SharePrefCacheItem<String> getPrivacyReminderH5Url() {
        if (this.privacyReminderH5Url == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("privacy_reminder", "");
            this.privacyReminderH5Url = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.privacyReminderH5Url;
    }

    public SharePrefCacheItem<Float> getProfileCompletionThreshold() {
        if (this.profileCompletionThreshold == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profilecompletion_threshold", Float.valueOf(0.0f));
            this.profileCompletionThreshold = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profileCompletionThreshold;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionAvatar() {
        if (this.profilePerfectionAvatar == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_avatar", Float.valueOf(0.0f));
            this.profilePerfectionAvatar = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionAvatar;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionBirthday() {
        if (this.profilePerfectionBirthday == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_birthday", Float.valueOf(0.0f));
            this.profilePerfectionBirthday = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionBirthday;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionGender() {
        if (this.profilePerfectionGender == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_gender", Float.valueOf(0.0f));
            this.profilePerfectionGender = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionGender;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionHometown() {
        if (this.profilePerfectionHometown == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_hometown", Float.valueOf(0.0f));
            this.profilePerfectionHometown = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionHometown;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionLocation() {
        if (this.profilePerfectionLocation == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_location", Float.valueOf(0.0f));
            this.profilePerfectionLocation = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionLocation;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionNickname() {
        if (this.profilePerfectionNickname == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_nickname", Float.valueOf(0.0f));
            this.profilePerfectionNickname = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionNickname;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionSchool() {
        if (this.profilePerfectionSchool == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_school", Float.valueOf(0.0f));
            this.profilePerfectionSchool = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionSchool;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionShortId() {
        if (this.profilePerfectionShortId == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_shortid", Float.valueOf(0.0f));
            this.profilePerfectionShortId = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionShortId;
    }

    public SharePrefCacheItem<Float> getProfilePerfectionSignature() {
        if (this.profilePerfectionSignature == null) {
            SharePrefCacheItem<Float> sharePrefCacheItem = new SharePrefCacheItem<>("profileperfection_signature", Float.valueOf(0.0f));
            this.profilePerfectionSignature = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.profilePerfectionSignature;
    }

    public SharePrefCacheItem<Integer> getPromoteDialogPopupClickType() {
        if (this.promoteDialogPopupClickType == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_click_type", 0);
            this.promoteDialogPopupClickType = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupClickType;
    }

    public SharePrefCacheItem<String> getPromoteDialogPopupPopupContent() {
        if (this.promoteDialogPopupPopupContent == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_content", "");
            this.promoteDialogPopupPopupContent = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupPopupContent;
    }

    public SharePrefCacheItem<Integer> getPromoteDialogPopupPopupInterval() {
        if (this.promoteDialogPopupPopupInterval == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_interval", 7);
            this.promoteDialogPopupPopupInterval = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupPopupInterval;
    }

    public SharePrefCacheItem<String> getPromoteDialogPopupPopupLinkText() {
        if (this.promoteDialogPopupPopupLinkText == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_linkText", "");
            this.promoteDialogPopupPopupLinkText = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupPopupLinkText;
    }

    public SharePrefCacheItem<String> getPromoteDialogPopupPopupMsg() {
        if (this.promoteDialogPopupPopupMsg == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_msg", "");
            this.promoteDialogPopupPopupMsg = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupPopupMsg;
    }

    public SharePrefCacheItem<String> getPromoteDialogPopupPopupTitle() {
        if (this.promoteDialogPopupPopupTitle == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_title", "");
            this.promoteDialogPopupPopupTitle = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupPopupTitle;
    }

    public SharePrefCacheItem<String> getPromoteDialogPopupPopupUrl() {
        if (this.promoteDialogPopupPopupUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_url", "");
            this.promoteDialogPopupPopupUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupPopupUrl;
    }

    public SharePrefCacheItem<Integer> getPromoteDialogPopupTimesLimit() {
        if (this.promoteDialogPopupTimesLimit == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_popup_times_limit", 3);
            this.promoteDialogPopupTimesLimit = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogPopupTimesLimit;
    }

    public SharePrefCacheItem<Boolean> getPromoteDialogShouldShow() {
        if (this.promoteDialogShouldShow == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("promote_dialog_show", Boolean.FALSE);
            this.promoteDialogShouldShow = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.promoteDialogShouldShow;
    }

    public SharePrefCacheItem<String> getReactAddShopUrl() {
        if (this.reactAddShopUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("react_edit_draft_url", "https://aweme.snssdk.com/falcon/rn/business?hide_status_bar=0&hide_nav_bar=1&status_bar_color=ffffff&status_font_dark=1&loading_bgcolor=ffffff&initPage=home&hide_status_bar=0&hide_nav_bar=1&status_bar_color=ffffff&status_font_dark=1&loading_bgcolor=ffffff&initPage=home");
            this.reactAddShopUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.reactAddShopUrl;
    }

    public SharePrefCacheItem<String> getReactEShopToolboxUrl() {
        if (this.reactEShopToolboxUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("react_e_shop_tool_box_url", "https://aweme.snssdk.com/falcon/rn/eshop_toolbox?hide_status_bar=0&hide_nav_bar=1&status_bar_color=ffffff&status_font_dark=1&loading_bgcolor=ffffff&hide_status_bar=0&hide_nav_bar=1&status_bar_color=ffffff");
            this.reactEShopToolboxUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.reactEShopToolboxUrl;
    }

    public SharePrefCacheItem<Integer> getRefreshZhima() {
        if (this.refreshZhima == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("refresh_zhima", 0);
            this.refreshZhima = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.refreshZhima;
    }

    public SharePrefCacheItem<Boolean> getRemoveFollowerSwitch() {
        if (this.removeFollowerSwitch == null) {
            this.removeFollowerSwitch = new SharePrefCacheItem<>("remove_follower_switch", Boolean.FALSE);
        }
        return this.removeFollowerSwitch;
    }

    public SharePrefCacheItem<String> getRequestNotificationText() {
        if (this.requestNotificationText == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("request_notification_text", "");
            this.requestNotificationText = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.requestNotificationText;
    }

    public SharePrefCacheItem<String> getRequestNotificationTitle() {
        if (this.requestNotificationTitle == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("request_notification_title", "");
            this.requestNotificationTitle = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.requestNotificationTitle;
    }

    public SharePrefCacheItem<Integer> getRnContextCreateTimeout() {
        if (this.mRnContextCreateTimeout == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("rn_context_create_timeout", 3000);
            this.mRnContextCreateTimeout = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mRnContextCreateTimeout;
    }

    public SharePrefCacheItem<Boolean> getRnFallback() {
        if (this.rnFallback == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("rn_fallback", Boolean.FALSE);
            this.rnFallback = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.rnFallback;
    }

    public SharePrefCacheItem<Boolean> getRnPreloadContextOn() {
        if (this.mRnPreloadContextOn == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("rn_preload_context_on", Boolean.TRUE);
            this.mRnPreloadContextOn = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mRnPreloadContextOn;
    }

    public SharePrefCacheItem<Boolean> getRnSnapshotOn() {
        if (this.mRnSnapshotOn == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("rn_snap_shot_on", Boolean.TRUE);
            this.mRnSnapshotOn = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mRnSnapshotOn;
    }

    public SharePrefCacheItem<String> getSameCityActiveId() {
        if (this.sameCityActiveId == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("same_city_active_id", "");
            this.sameCityActiveId = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.sameCityActiveId;
    }

    public SharePrefCacheItem<Integer> getScrollToProfileGuideState() {
        if (this.scrollToProfileGuideState == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("scroll_to_profile_guide_state", 0);
            this.scrollToProfileGuideState = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.scrollToProfileGuideState;
    }

    public SharePrefCacheItem<String> getSearchTrendBannerUrl() {
        if (this.searchTrendBannerUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("search_trend_banner_url", "");
            this.searchTrendBannerUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.searchTrendBannerUrl;
    }

    public SharePrefCacheItem<String> getShopWishListUrl() {
        if (this.shopWishListUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("shop_wish_list_url", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fshop_wish_list%3Fhide_nav_bar%3D1%26loading_bgcolor%3D%2523FFFFFF%26bg_theme%3D%2523FFFFFF%26disable_pop_gesture%3D1&hide_nav_bar=1&loading_bgcolor=%23FFFFFF&bg_theme=%23FFFFFF&disable_pop_gesture=1");
            this.shopWishListUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.shopWishListUrl;
    }

    public SharePrefCacheItem<Boolean> getShouldShowFavouriteTip() {
        if (this.shouldShowFavouriteTip == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("should_show_favourite_tip", Boolean.TRUE);
            this.shouldShowFavouriteTip = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.shouldShowFavouriteTip;
    }

    public SharePrefCacheItem<Boolean> getShouldShowPrivateAccountTipInProfile() {
        if (this.shouldShowPrivateAccountTipInProfile == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_private_account_tip_in_profile", Boolean.FALSE);
            this.shouldShowPrivateAccountTipInProfile = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.shouldShowPrivateAccountTipInProfile;
    }

    public SharePrefCacheItem<Boolean> getShowAdIntroItem() {
        if (this.showAdIntroFlag == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_show_ad_intro", Boolean.FALSE);
            this.showAdIntroFlag = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showAdIntroFlag;
    }

    public SharePrefCacheItem<Boolean> getShowAddBusinessGoodsDot() {
        if (this.showAddBusinessGoodsDot == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_add_business_dot", Boolean.TRUE);
            this.showAddBusinessGoodsDot = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showAddBusinessGoodsDot;
    }

    public SharePrefCacheItem<Integer> getShowBindHintCount() {
        if (this.showBindHintCount == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("showBindHintCount", 0);
            this.showBindHintCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showBindHintCount;
    }

    public SharePrefCacheItem<Boolean> getShowFansCard() {
        if (this.showFansCard == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_fans_card", Boolean.TRUE);
            this.showFansCard = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showFansCard;
    }

    public SharePrefCacheItem<Integer> getShowHashTagBg() {
        if (this.showHashTagBg == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("enable_hashtag_background", 0);
            this.showHashTagBg = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showHashTagBg;
    }

    public SharePrefCacheItem<Boolean> getShowInteractionStickers() {
        if (this.showInteractionStickers == null) {
            this.showInteractionStickers = new SharePrefCacheItem<>("show_interaction_stickers", Boolean.FALSE);
        }
        return this.showInteractionStickers;
    }

    public SharePrefCacheItem<Boolean> getShowMiniAppFreshGuideBubble() {
        if (this.showMiniAppFreshGuideBubble == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_mini_app_fresh_guide_bubble", Boolean.FALSE);
            this.showMiniAppFreshGuideBubble = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showMiniAppFreshGuideBubble;
    }

    public SharePrefCacheItem<Boolean> getShowMiniAppFreshGuideDialog() {
        if (this.showMiniAppFreshGuideDialog == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_mini_app_fresh_guide_dialog", Boolean.FALSE);
            this.showMiniAppFreshGuideDialog = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showMiniAppFreshGuideDialog;
    }

    public SharePrefCacheItem<Boolean> getShowMiniAppFreshGuideNotify() {
        if (this.showMiniAppFreshGuideNotify == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_mini_app_fresh_guide_notify", Boolean.FALSE);
            this.showMiniAppFreshGuideNotify = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showMiniAppFreshGuideNotify;
    }

    public SharePrefCacheItem<Boolean> getShowPlayerInfoUI() {
        if (this.showPlayerInfoUI == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("show_player_info_ui", Boolean.FALSE);
            this.showPlayerInfoUI = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showPlayerInfoUI;
    }

    public SharePrefCacheItem<Integer> getShowProfileBindHintCount() {
        if (this.showProfileBindHintCount == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("showProfileBindHintCount", 0);
            this.showProfileBindHintCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showProfileBindHintCount;
    }

    public SharePrefCacheItem<Integer> getShowPromoteLicense() {
        if (this.showPromoteLicense == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("show_creator_license_210", 0);
            this.showPromoteLicense = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showPromoteLicense;
    }

    public SharePrefCacheItem<Boolean> getShowVideoBitrateInfo() {
        if (this.showVideoBitrateInfo == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("showVideoBitrateInfo", Boolean.FALSE);
            this.showVideoBitrateInfo = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showVideoBitrateInfo;
    }

    public SharePrefCacheItem<String> getStarAtlasOrderWebUrl() {
        if (this.starAtlasOrderWebUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("star_atlas_order", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fstar_order%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel%3Dfe_douyin_ad_star_order%26bundle%3Dindex.js%26module_name%3Dpage_star_order%26hide_nav_bar%3D1%26");
            this.starAtlasOrderWebUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.starAtlasOrderWebUrl;
    }

    public SharePrefCacheItem<String> getStarBillboardRuleUrl() {
        if (this.starBillboardRuleUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("star_billboard_rule_url", "");
            this.starBillboardRuleUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.starBillboardRuleUrl;
    }

    public SharePrefCacheItem<Boolean> getStickerArtEntry() {
        if (this.stickerArtEntry == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("sticker_artist_entry", Boolean.FALSE);
            this.stickerArtEntry = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.stickerArtEntry;
    }

    public SharePrefCacheItem<String> getStickerArtlistUrl() {
        if (this.stickerArtlistUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("sticker_artlist_url", "");
            this.stickerArtlistUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.stickerArtlistUrl;
    }

    public SharePrefCacheItem<Integer> getStoryInfoStickerMaxCount() {
        if (this.storyInfoStickerMaxCount == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("story_info_sticker_max_count", 30);
            this.storyInfoStickerMaxCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyInfoStickerMaxCount;
    }

    public SharePrefCacheItem<Boolean> getStoryPublishFriendsBanner() {
        if (this.storyPublishFriendsDuoshanBanner == null) {
            this.storyPublishFriendsDuoshanBanner = new SharePrefCacheItem<>("story_publish_friend_banner", Boolean.FALSE);
        }
        return this.storyPublishFriendsDuoshanBanner;
    }

    public SharePrefCacheItem<Boolean> getStoryPublishSaveLocal() {
        if (this.storyPublishSaveLocal == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_save_local", Boolean.TRUE);
            this.storyPublishSaveLocal = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyPublishSaveLocal;
    }

    public SharePrefCacheItem<Boolean> getStoryRecordGuideShow() {
        if (this.storyRecordGuideShow == null) {
            this.storyRecordGuideShow = new SharePrefCacheItem<>("story_record_guide_show", Boolean.FALSE);
        }
        return this.storyRecordGuideShow;
    }

    public SharePrefCacheItem<String> getStoryRegisterPublishSyncHintContent() {
        if (this.storyRegisterPublishSyncHintContent == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_register_sync_hint_content", "");
            this.storyRegisterPublishSyncHintContent = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyRegisterPublishSyncHintContent;
    }

    public SharePrefCacheItem<String> getStoryRegisterPublishSyncHintH5Str() {
        if (this.storyRegisterPublishSyncHintH5Str == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_register_sync_hint_h5", "");
            this.storyRegisterPublishSyncHintH5Str = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyRegisterPublishSyncHintH5Str;
    }

    public SharePrefCacheItem<String> getStoryRegisterPublishSyncHintH5Url() {
        if (this.storyRegisterPublishSyncHintH5Url == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_register_sync_hint_h5_url", "");
            this.storyRegisterPublishSyncHintH5Url = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyRegisterPublishSyncHintH5Url;
    }

    public SharePrefCacheItem<String> getStoryRegisterPublishSyncHintTitle() {
        if (this.storyRegisterPublishSyncHintTitle == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_register_sync_hint_title", "");
            this.storyRegisterPublishSyncHintTitle = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyRegisterPublishSyncHintTitle;
    }

    public SharePrefCacheItem<Boolean> getStorySettingDoudouPhoto() {
        if (this.storySettingDoudouPhoto == null) {
            this.storySettingDoudouPhoto = new SharePrefCacheItem<>("story_setting_duodou_photo", Boolean.TRUE);
        }
        return this.storySettingDoudouPhoto;
    }

    public SharePrefCacheItem<Boolean> getStorySettingManualOpenDoudou() {
        if (this.storySettingManualOpenDoudou == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("story_setting_manual_open_doudou", Boolean.FALSE);
            this.storySettingManualOpenDoudou = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storySettingManualOpenDoudou;
    }

    public SharePrefCacheItem<Integer> getStorySettingReplyPermission() {
        if (this.storySettingReplyPermission == null) {
            this.storySettingReplyPermission = new SharePrefCacheItem<>("story_setting_reply_permission", 0);
        }
        return this.storySettingReplyPermission;
    }

    public SharePrefCacheItem<Boolean> getStorySettingSyncDuoshan() {
        if (this.storySettingSyncDuoshan == null) {
            this.storySettingSyncDuoshan = new SharePrefCacheItem<>("story_setting_sync_duoshan", Boolean.FALSE);
        }
        return this.storySettingSyncDuoshan;
    }

    public SharePrefCacheItem<Integer> getStorySettingSyncToast() {
        if (this.storySettingSyncToast == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("story_setting_sync_toast", 0);
            this.storySettingSyncToast = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storySettingSyncToast;
    }

    public SharePrefCacheItem<Integer> getStorySettingViewPermission() {
        if (this.storySettingViewPermission == null) {
            this.storySettingViewPermission = new SharePrefCacheItem<>("story_setting_view_permission", 0);
        }
        return this.storySettingViewPermission;
    }

    public SharePrefCacheItem<Integer> getStoryTextStickerMaxCount() {
        if (this.storyTextStickerMaxCount == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("story_text_sticker_max_count", 30);
            this.storyTextStickerMaxCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyTextStickerMaxCount;
    }

    public SharePrefCacheItem<String> getStoryUnRegisterPublishSyncHintContent() {
        if (this.storyUnRegisterPublishSyncHintContent == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_unregister_sync_hint_content", "");
            this.storyUnRegisterPublishSyncHintContent = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyUnRegisterPublishSyncHintContent;
    }

    public SharePrefCacheItem<String> getStoryUnRegisterPublishSyncHintH5Str() {
        if (this.storyUnRegisterPublishSyncHintH5Str == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_unregister_sync_hint_h5", "");
            this.storyUnRegisterPublishSyncHintH5Str = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyUnRegisterPublishSyncHintH5Str;
    }

    public SharePrefCacheItem<String> getStoryUnRegisterPublishSyncHintH5Url() {
        if (this.storyUnRegisterPublishSyncHintH5Url == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_unregister_sync_hint_h5_url", "");
            this.storyUnRegisterPublishSyncHintH5Url = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyUnRegisterPublishSyncHintH5Url;
    }

    public SharePrefCacheItem<String> getStoryUnRegisterPublishSyncHintTitle() {
        if (this.storyUnRegisterPublishSyncHintTitle == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("story_publish_unregister_sync_hint_title", "");
            this.storyUnRegisterPublishSyncHintTitle = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.storyUnRegisterPublishSyncHintTitle;
    }

    public SharePrefCacheItem<Integer> getSwipeDataCount() {
        if (this.swipeDataCount == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("swipe_data_count", 0);
            this.swipeDataCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.swipeDataCount;
    }

    public SharePrefCacheItem<Integer> getSyncTT() {
        if (this.syncTT == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("sync_to_toutiao", 1);
            this.syncTT = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.syncTT;
    }

    public SharePrefCacheItem<String> getSyncToTTUrl() {
        if (this.syncToTTUrl == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("sync_to_toutiao_url", "");
            this.syncToTTUrl = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.syncToTTUrl;
    }

    public SharePrefCacheItem<Boolean> getTTRegion() {
        if (this.ttRegion == null) {
            C438890H2u.LIZIZ();
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("ttregion", Boolean.FALSE);
            this.ttRegion = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.ttRegion;
    }

    public SharePrefCacheItem<Boolean> getTTRoute() {
        if (this.ttRoute == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("ttroute", Boolean.FALSE);
            this.ttRoute = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.ttRoute;
    }

    public SharePrefCacheItem<Integer> getTapDataCount() {
        if (this.tapDataCount == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("tap_data_count", 0);
            this.tapDataCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.tapDataCount;
    }

    public SharePrefCacheItem<String> getTeenagerProtectionScheme() {
        if (this.teenagerProtectionScheme == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("TEENAGER_PROTECTION_SCHEME", "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Ffalcon%2Frn%2Fteen_protection_appeal%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_teen_protection_appeal%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1");
            this.teenagerProtectionScheme = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.teenagerProtectionScheme;
    }

    public SharePrefCacheItem<Long> getTodayVideoPlayTime() {
        if (this.todayVideoPlayTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("today_video_play_time", 0L);
            this.todayVideoPlayTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.todayVideoPlayTime;
    }

    public SharePrefCacheItem<Integer> getUltraResolutionLevel() {
        if (this.ultraResolutionLevel == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("ultra_resolution_level", 0);
            this.ultraResolutionLevel = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.ultraResolutionLevel;
    }

    public SharePrefCacheItem<Integer> getUpdateUserFrequency() {
        if (this.updateUserFrequency == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("update_user_frequency", 0);
            this.updateUserFrequency = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.updateUserFrequency;
    }

    public SharePrefCacheItem<Integer> getUpdateUserPosition() {
        if (this.updateUserPosition == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("update_user_position", -1);
            this.updateUserPosition = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.updateUserPosition;
    }

    public SharePrefCacheItem<String> getUpdateUserTipContent() {
        if (this.updateUserTipContent == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("update_user_tip_content", "");
            this.updateUserTipContent = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.updateUserTipContent;
    }

    public SharePrefCacheItem<Long> getUploadContactsNoticeLastShowTime() {
        if (this.uploadContactsNoticeLastShowTime == null) {
            SharePrefCacheItem<Long> sharePrefCacheItem = new SharePrefCacheItem<>("upload_contacts_notice_last_show_time", 0L);
            this.uploadContactsNoticeLastShowTime = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.uploadContactsNoticeLastShowTime;
    }

    public SharePrefCacheItem<Integer> getUploadContactsNoticeShowCount() {
        if (this.uploadContactsNoticeShowCount == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("upload_contacts_notice_show_count", 0);
            this.uploadContactsNoticeShowCount = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.uploadContactsNoticeShowCount;
    }

    public SharePrefCacheItem<String> getUploadContactsPolicyCaption() {
        if (this.uploadContactsPolicyCaption == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("upload_contacts_policy_caption", "");
            this.uploadContactsPolicyCaption = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.uploadContactsPolicyCaption;
    }

    public SharePrefCacheItem<Integer> getUploadContactsPolicyInterval() {
        if (this.uploadContactsPolicyInterval == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("upload_contacts_policy_interval", 1);
            this.uploadContactsPolicyInterval = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.uploadContactsPolicyInterval;
    }

    public SharePrefCacheItem<String> getUploadContactsPolicyPic() {
        if (this.uploadContactsPolicyPic == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("upload_contacts_policy_pic", "");
            this.uploadContactsPolicyPic = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.uploadContactsPolicyPic;
    }

    public SharePrefCacheItem<String> getUploadContactsPolicyText() {
        if (this.uploadContactsPolicyText == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("upload_contacts_policy_text", "");
            this.uploadContactsPolicyText = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.uploadContactsPolicyText;
    }

    public SharePrefCacheItem<Integer> getUploadContactsPolicyTimes() {
        if (this.uploadContactsPolicyTimes == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("upload_contacts_policy_times", 0);
            this.uploadContactsPolicyTimes = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.uploadContactsPolicyTimes;
    }

    public SharePrefCacheItem<Boolean> getUseCronet() {
        if (this.useCronet == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("use_cronet", Boolean.TRUE);
            this.useCronet = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.useCronet;
    }

    public SharePrefCacheItem<Integer> getUseLiveWallpaper() {
        if (this.useLiveWallpaper == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("use_live_wallpaper", 0);
            this.useLiveWallpaper = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.useLiveWallpaper;
    }

    public SharePrefCacheItem<String> getUseMergeMicroGame() {
        if (this.useMergeMicroGame == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("use_merge_arch_micro_game", "");
            this.useMergeMicroGame = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.useMergeMicroGame;
    }

    public SharePrefCacheItem<Integer> getUseNewDouyinSaftyCenter() {
        if (this.useNewDouyinSaftyCenter == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("use_new_douyin_safety_center", 0);
            this.useNewDouyinSaftyCenter = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.useNewDouyinSaftyCenter;
    }

    public SharePrefCacheItem<Boolean> getUseNewPackageNow() {
        if (this.mUseNewPackageNow == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("use_new_package_now", Boolean.FALSE);
            this.mUseNewPackageNow = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mUseNewPackageNow;
    }

    public SharePrefCacheItem<Boolean> getUseQOSBOEEnv() {
        if (this.useQOSBOEEnv == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_use_qos_boe_env", Boolean.FALSE);
            this.useQOSBOEEnv = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.useQOSBOEEnv;
    }

    public SharePrefCacheItem<String> getUserAddLanguages() {
        if (this.userAddLanguages == null) {
            SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("user_add_languages", "");
            this.userAddLanguages = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.userAddLanguages;
    }

    public SharePrefCacheItem<Integer> getVerifyExceed() {
        if (this.verifyExceed == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("verify_exceed", 5);
            this.verifyExceed = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.verifyExceed;
    }

    public SharePrefCacheItem<Boolean> getVideoPreload() {
        if (this.videoPreload == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("video_preload", Boolean.TRUE);
            this.videoPreload = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.videoPreload;
    }

    public SharePrefCacheItem<Integer> getWeakNetPreLoadSwitch() {
        if (this.weakNetPreLoadSwitch == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("weak_net_pre_load_switch", 1);
            this.weakNetPreLoadSwitch = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.weakNetPreLoadSwitch;
    }

    public SharePrefCacheItem<Boolean> hasShowHighQualityVideoTips() {
        if (this.hasShowHighQualityVideoTips == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("has_show_high_quality_video_tips", Boolean.FALSE);
            this.hasShowHighQualityVideoTips = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.hasShowHighQualityVideoTips;
    }

    public SharePrefCacheItem<Boolean> isEnableMessagePb2Json() {
        if (this.enableMessagePb2Json == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("live_enanble_message_pb2json", Boolean.FALSE);
            this.enableMessagePb2Json = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.enableMessagePb2Json;
    }

    public boolean isFollowFeedAsDefault() {
        if (getFollowFeedAsDefault() != null && getFollowFeedAsDefault().getCache().intValue() == 1) {
            return true;
        }
        return false;
    }

    public SharePrefCacheItem<Boolean> isInUltraResBlackList() {
        if (this.inUltraResBlackList == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("in_ultra_resolution_black_list", Boolean.FALSE);
            this.inUltraResBlackList = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.inUltraResBlackList;
    }

    public SharePrefCacheItem<Boolean> isOb() {
        if (this.isOb == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_ob", Boolean.FALSE);
            this.isOb = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isOb;
    }

    public SharePrefCacheItem<Boolean> isPublishSyncToHuoshan() {
        if (this.isPublishSyncToHuoshan == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_publish_sync_huoshan", Boolean.TRUE);
            this.isPublishSyncToHuoshan = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isPublishSyncToHuoshan;
    }

    public SharePrefCacheItem<Boolean> isPublishSyncToToutiao() {
        if (this.isPublishSyncToToutiao == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_publish_sync_toutiao_new", Boolean.TRUE);
            this.isPublishSyncToToutiao = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isPublishSyncToToutiao;
    }

    public SharePrefCacheItem<Integer> isPublishSyncToToutiaoNew() {
        if (this.isPublishSyncToToutiaoNew == null) {
            SharePrefCacheItem<Integer> sharePrefCacheItem = new SharePrefCacheItem<>("is_publish_sync_toutiao_new_new", 0);
            this.isPublishSyncToToutiaoNew = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isPublishSyncToToutiaoNew;
    }

    public SharePrefCacheItem<Boolean> isShowInviteContactsFriends() {
        if (this.showInvitedContactsFriends == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("invite_friends_settings", Boolean.FALSE);
            this.showInvitedContactsFriends = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.showInvitedContactsFriends;
    }

    public SharePrefCacheItem<Boolean> isShowSyncToToutiaoDialog() {
        if (this.isShowSyncToToutiaoDialog == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_show_sync_toutiao_dialog", Boolean.FALSE);
            this.isShowSyncToToutiaoDialog = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isShowSyncToToutiaoDialog;
    }

    public SharePrefCacheItem<Boolean> isSyncToHuoshan() {
        if (this.isSyncToHuoshan == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("is_sync_to_huoshan", Boolean.FALSE);
            this.isSyncToHuoshan = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isSyncToHuoshan;
    }

    public SharePrefCacheItem<Boolean> liveAgreement() {
        if (this.liveAgreement == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("live_agreement", Boolean.FALSE);
            this.liveAgreement = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.liveAgreement;
    }

    public SharePrefCacheItem<Boolean> liveAnswer() {
        if (this.liveAnswer == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("live_answer", Boolean.FALSE);
            this.liveAnswer = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.liveAnswer;
    }

    public SharePrefCacheItem<Boolean> liveContactsVerify() {
        if (this.liveContactsVerify == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("live_contacts_verify", Boolean.FALSE);
            this.liveContactsVerify = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.liveContactsVerify;
    }

    public SharePrefCacheItem<Boolean> mockLiveMoney() {
        if (this.mockLiveMoney == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("mock_live_money", Boolean.FALSE);
            this.mockLiveMoney = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mockLiveMoney;
    }

    public SharePrefCacheItem<Boolean> mockLiveResolution() {
        if (this.mockLiveResolution == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("mock_live_resolution", Boolean.FALSE);
            this.mockLiveResolution = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mockLiveResolution;
    }

    public SharePrefCacheItem<Boolean> mockLiveSend() {
        if (this.mockLiveSend == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("mock_live_send", Boolean.FALSE);
            this.mockLiveSend = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.mockLiveSend;
    }

    public SharePrefCacheItem<Boolean> setVideoSyncOpenSync() {
        if (this.videoSyncOpenSync == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("video_sync_open_sync", Boolean.TRUE);
            this.videoSyncOpenSync = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.videoSyncOpenSync;
    }

    public SharePrefCache() {
        this.recentList = Arrays.asList("IN", "NP", "PK", "LK");
        List<SharePrefCacheItem> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.cacheItems = listSynchronizedList;
        this.helper = new C1G9O(listSynchronizedList);
        this.mUseHttpsLock = new Object();
        this.mSharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme-app", 0);
    }

    private void collectAllItemsIfNeed() throws SecurityException {
        if (this.collectAllItems) {
            return;
        }
        this.collectAllItems = true;
        for (Method method : SharePrefCache.class.getDeclaredMethods()) {
            if (method.getReturnType() == SharePrefCacheItem.class) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[0]);
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sha62", "col1aliteifnee", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                } catch (InvocationTargetException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.sha62", "col1aliteifnee", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
    }

    public SharePrefCacheItem<Boolean> getIsContactDialogShown() {
        if (this.isContactDialogShown == null) {
            SharePrefCacheItem<Boolean> sharePrefCacheItem = new SharePrefCacheItem<>("contact_dialog_shown", Boolean.valueOf(getSharePref().getBoolean("contact_dialog_shown", false)));
            this.isContactDialogShown = sharePrefCacheItem;
            this.cacheItems.add(sharePrefCacheItem);
        }
        return this.isContactDialogShown;
    }

    public SharePrefCacheItem<Boolean> getUseHttps() {
        if (this.useHttps == null) {
            synchronized (this.mUseHttpsLock) {
                if (this.useHttps == null) {
                    this.useHttps = new SharePrefCacheItem<>("use_https", Boolean.TRUE);
                    this.cacheItems.add(this.useHttps);
                }
            }
        }
        return this.useHttps;
    }

    public void setCurrentLocaleLanguage(String str) {
        getCurrentLocaleLanguage().LIZLLL(str, false);
    }

    public void setInvitedContacts(String str) {
        getInvitedContacts().LIZLLL(str, false);
    }

    public void setIsFirstPublishAweme(boolean z) {
        getFirstPublishAwemeItem().LIZLLL(Boolean.valueOf(z), false);
    }

    public void setIsFirstPublishComment(boolean z) {
        getFirstPublishCommentItem().LIZLLL(Boolean.valueOf(z), false);
    }

    public void setShowAddBusinessGoodsDot(boolean z) {
        getShowAddBusinessGoodsDot().LIZLLL(Boolean.valueOf(z), false);
    }
}
