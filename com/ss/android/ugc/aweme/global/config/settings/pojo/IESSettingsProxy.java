package com.ss.android.ugc.aweme.global.config.settings.pojo;

import X.C385001Uv;
import X.InterfaceC610702Jq;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class IESSettingsProxy {
    public static final Float DEFAULT_FLOAT = Float.valueOf(0.74347335f);
    public static final Integer DEFAULT_INTEGER = 2690237;
    public static final Long DEFAULT_LONG = 992354881878L;
    public static final Boolean DEFAULT_BOOLEAN = Boolean.FALSE;

    public String getAdTrackerConfig() {
        String stringValue = SettingsManager.getInstance().getStringValue("ad_tracker_config", "");
        if (stringValue == null) {
            return "";
        }
        return stringValue;
    }

    public Boolean getAiMusicBackupStrategy() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ai_music_backup_strategy", false));
    }

    public Integer getAntiAddictionDayTime() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("anti_addiction_day_time", 0));
    }

    public Integer getAntiAddictionNightTime() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("anti_addiction_night_time", 0));
    }

    public Integer getAntiAddictionSeparation() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("anti_addiction_separation", 0));
    }

    public Integer getAntiAddictionToastTime() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("anti_addiction_toast_time", 0));
    }

    public Boolean getAwesomeSplashForceUseH264() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("awesome_splash_force_use_h264", false));
    }

    public Integer getBackgroundPausePlayerSetting() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("background_pause_player_setting", 0));
    }

    public Integer getCloseLoginAgreement() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("close_login_agreement", 0));
    }

    public Integer getCloseSyncToHeloEntry() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("close_sync_to_helo_entry", 1));
    }

    public Boolean getDisableOnlineSmallEmoji() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_online_small_emoji", false));
    }

    public Boolean getDisableQiVideoShare() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_qi_video_share", true));
    }

    public Boolean getDisableVastBitrate() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_vast_bitrate", false));
    }

    public Boolean getDisallowVastHasAuthor() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disallow_vast_has_author", false));
    }

    public String getDoulabUseInformationUrl() {
        return SettingsManager.getInstance().getStringValue("doulab_use_information_url", "");
    }

    public Integer getDouplusBulletEntry() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("douplus_bullet_entry", 0));
    }

    public Integer getDouplusEntryFeed() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("douplus_entry_feed", 0));
    }

    public Integer getEditEffectAutoDownloadSize() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("edit_effect_auto_download_size", 5));
    }

    public Boolean getEnableAdRouter() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_ad_router", false));
    }

    public Boolean getEnableAnchorCache() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_anchor_cache", false));
    }

    public Boolean getEnableAutoLiveState() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_auto_live_state", false));
    }

    public Boolean getEnableAvStorageMonitor() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_av_storage_monitor", true));
    }

    public Boolean getEnableCommentCreateSticker() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_comment_create_sticker", false));
    }

    public Boolean getEnableCommentOffensiveFilterSwitch() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_comment_offensive_filter_switch", false));
    }

    public Boolean getEnableDisplayFavoriteMiniapp() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_display_favorite_miniapp", true));
    }

    public Boolean getEnableDisplayFavoriteMinigame() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_display_favorite_minigame", true));
    }

    public Integer getEnableEmailVerification() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enable_email_verification", 1));
    }

    public Boolean getEnableEnterLiveRoomStreamOpt() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_enter_live_room_stream_opt", true));
    }

    public Boolean getEnableEnterLiveRoomStreamOptFromFollowSky() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_enter_live_room_stream_opt_from_follow_sky", false));
    }

    public Boolean getEnableGroupMemberByFollowers() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_group_member_by_followers", false));
    }

    public Boolean getEnableHighRiskRebindAlert() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_high_risk_rebind_alert", true));
    }

    public Boolean getEnableLiveDrawerDialog() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_live_drawer_dialog", true));
    }

    public Boolean getEnableLiveSplash() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_live_splash", true));
    }

    public Boolean getEnableNewUserInfoSync() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_new_user_info_sync", false));
    }

    public Boolean getEnableParamsOverrideDeeplinkhandleractivity() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_params_override_deeplinkhandleractivity", false));
    }

    public boolean getEnablePlatformShareLark() {
        return SettingsManager.getInstance().getBooleanValue("enable_platform_share_lark", false);
    }

    public Boolean getEnablePushAllianceSdk() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_push_alliance_sdk", false));
    }

    public Boolean getEnableSplashLaunchFix() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_splash_launch_fix", true));
    }

    public Boolean getEnableTImChatEveryone() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_t_im_chat_everyone", false));
    }

    public Integer getEnableYoutubeAppAuth() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enable_youtube_app_auth", 0));
    }

    public Integer getEnabledImAsupporterFuncs() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enabled_im_asupporter_funcs", 3));
    }

    public Integer getEnabledImAsupporterMsgTypes() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enabled_im_asupporter_msg_types", 5));
    }

    public Integer getF2NoticeType() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("f2_notice_type", 0));
    }

    public Boolean getFeedHandleGenericMotion() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_handle_generic_motion", true));
    }

    public Boolean getFeedbackRecordEnable() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feedback_record_enable", true));
    }

    public Integer getFirstInstallTime() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("first_install_time", -1));
    }

    public Boolean getFollowingFollowerPermissionSwitch() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("following_follower_permission_switch", false));
    }

    public Boolean getForbidVoiceChangeOnEditPage() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("forbid_voice_change_on_edit_page", true));
    }

    public Boolean getGroupNewMemberCanPullOldMsg() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("group_new_member_can_pull_old_msg", false));
    }

    public String getHeartbeatDefaultUrl() {
        return SettingsManager.getInstance().getStringValue("heartbeat_default_url", "");
    }

    public Integer getHotspotGuideTime() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("hotspot_guide_time", 3));
    }

    public Integer getInappUpdateSwitchStrategy() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("inapp_update_switch_strategy", 0));
    }

    public Integer getIsAdapterVideoPlaySize() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("is_adapter_video_play_size", 0));
    }

    public Integer getIsAdapterVideoPlaySizeAd() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("is_adapter_video_play_size_ad", 0));
    }

    public Boolean getIsHotUser() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("is_hot_user", false));
    }

    public Boolean getIsNearbyOldUser() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("is_nearby_old_user", false));
    }

    public Boolean getKeepCookies() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("keep_cookies", false));
    }

    public Integer getKevaSwitch() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("keva_switch", 1));
    }

    public Integer getLiveSquareGuideShowCount() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("live_square_guide_show_count", 0));
    }

    public Boolean getMainTabFollowUseLazyViewpager() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("main_tab_follow_use_lazy_viewpager", false));
    }

    public Integer getMaxMessageCountForRecommend() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("max_message_count_for_recommend", 5));
    }

    public Boolean getMiniappPreloadEmptyProcessEnbale() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("miniapp_preload_empty_process_enbale", false));
    }

    public boolean getMiniappPreloadLynxEnbale() {
        return SettingsManager.getInstance().getBooleanValue("miniapp_preload_lynx_enbale", false);
    }

    public Boolean getMiniappWonderlandEnable() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("miniapp_wonderland_enable", false));
    }

    public String getShopLinkAnchorDisclaimer() {
        return SettingsManager.getInstance().getStringValue("shop_link_anchor_disclaimer", "");
    }

    public String getTcmNameCtry() {
        return SettingsManager.getInstance().getStringValue("tcm_name_ctry", "TCM");
    }

    public String getUgSecLinkUrl() {
        return SettingsManager.getInstance().getStringValue("ug_sec_link_url", "");
    }

    public String getWikipediaAnchorUrlPlaceholder() {
        return SettingsManager.getInstance().getStringValue("wikipedia_anchor_url_placeholder", "https://%1$s.m.wikipedia.org/wiki/%2$s");
    }

    public AdFeSettings getAdFeSettings() throws NullValueException {
        AdFeSettings adFeSettings = (AdFeSettings) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(AdFeSettings.class, "ad_fe_settings");
        if (adFeSettings != null) {
            return adFeSettings;
        }
        throw new NullValueException();
    }

    public AdLandingPageConfig getAdLandingPageConfig() throws NullValueException {
        AdLandingPageConfig adLandingPageConfig = (AdLandingPageConfig) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(AdLandingPageConfig.class, "ad_landing_page_config");
        if (adLandingPageConfig != null) {
            return adLandingPageConfig;
        }
        throw new NullValueException();
    }

    public UserAntiAddiction getAddictionSettings() throws NullValueException {
        UserAntiAddiction userAntiAddiction = (UserAntiAddiction) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(UserAntiAddiction.class, "addiction_settings");
        if (userAntiAddiction != null) {
            return userAntiAddiction;
        }
        throw new NullValueException();
    }

    public AgeGateSettings getAgeGateSettings() throws NullValueException {
        AgeGateSettings ageGateSettings = (AgeGateSettings) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(AgeGateSettings.class, "age_gate_settings");
        if (ageGateSettings != null) {
            return ageGateSettings;
        }
        throw new NullValueException();
    }

    public List<String> getApiAlogWhiteList() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("api_alog_white_list");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public AppStoreMessage getAppStoreScore() throws NullValueException {
        AppStoreMessage appStoreMessage = (AppStoreMessage) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(AppStoreMessage.class, "app_store_score");
        if (appStoreMessage != null) {
            return appStoreMessage;
        }
        throw new NullValueException();
    }

    public Long getAutoLiveStateIntervalMills() {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("auto_live_state_interval_mills", 60000L));
    }

    public AwemeFEConfigs getAwemeFeConf() throws NullValueException {
        AwemeFEConfigs awemeFEConfigs = (AwemeFEConfigs) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(AwemeFEConfigs.class, "aweme_fe_conf");
        if (awemeFEConfigs != null) {
            return awemeFEConfigs;
        }
        throw new NullValueException();
    }

    public AwemeFeEliteItem getAwemeFeElite() throws NullValueException {
        AwemeFeEliteItem awemeFeEliteItem = (AwemeFeEliteItem) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(AwemeFeEliteItem.class, "aweme_fe_elite");
        if (awemeFeEliteItem != null) {
            return awemeFeEliteItem;
        }
        throw new NullValueException();
    }

    public List<String> getAwemeHighRiskAreaCode() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("aweme_high_risk_area_code");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public BioSettings getBioSettings() throws NullValueException {
        BioSettings bioSettings = (BioSettings) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(BioSettings.class, "bio_settings");
        if (bioSettings != null) {
            return bioSettings;
        }
        throw new NullValueException();
    }

    public List<String> getCacheCleanDefaultWhiteList() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("cache_clean_default_white_list");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public CommentListAdMigration getCommentListAdMigration() throws NullValueException {
        CommentListAdMigration commentListAdMigration = (CommentListAdMigration) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(CommentListAdMigration.class, "comment_list_ad_migration");
        if (commentListAdMigration != null) {
            return commentListAdMigration;
        }
        throw new NullValueException();
    }

    public CommerceEggConfig getCommerceEggConfig() throws NullValueException {
        CommerceEggConfig commerceEggConfig = (CommerceEggConfig) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(CommerceEggConfig.class, "commerce_egg_config");
        if (commerceEggConfig != null) {
            return commerceEggConfig;
        }
        throw new NullValueException();
    }

    public ContactUploadUiLimits getContactUploadUiLimits() throws NullValueException {
        ContactUploadUiLimits contactUploadUiLimits = (ContactUploadUiLimits) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(ContactUploadUiLimits.class, "contact_upload_ui_limits");
        if (contactUploadUiLimits != null) {
            return contactUploadUiLimits;
        }
        throw new NullValueException();
    }

    public List<String> getDmtSourceUrlWhitelist() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("dmt_source_url_whitelist");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public DouyinFeBusiness getDouyinFeBusiness() throws NullValueException {
        DouyinFeBusiness douyinFeBusiness = (DouyinFeBusiness) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(DouyinFeBusiness.class, "douyin_fe_business");
        if (douyinFeBusiness != null) {
            return douyinFeBusiness;
        }
        throw new NullValueException();
    }

    public DouyinOrderSetting getDouyinOrder() throws NullValueException {
        DouyinOrderSetting douyinOrderSetting = (DouyinOrderSetting) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(DouyinOrderSetting.class, "douyin_order");
        if (douyinOrderSetting != null) {
            return douyinOrderSetting;
        }
        throw new NullValueException();
    }

    public EPlatformSettings getEPlatformSettings() throws NullValueException {
        EPlatformSettings ePlatformSettings = (EPlatformSettings) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(EPlatformSettings.class, "e_platform_settings");
        if (ePlatformSettings != null) {
            return ePlatformSettings;
        }
        throw new NullValueException();
    }

    public EmailLoginSettings getEmailLoginSettings() throws NullValueException {
        EmailLoginSettings emailLoginSettings = (EmailLoginSettings) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(EmailLoginSettings.class, "email_login_settings");
        if (emailLoginSettings != null) {
            return emailLoginSettings;
        }
        throw new NullValueException();
    }

    public FeAnchorAdConf getFeAnchorAdConf() throws NullValueException {
        FeAnchorAdConf feAnchorAdConf = (FeAnchorAdConf) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(FeAnchorAdConf.class, "fe_anchor_ad_conf");
        if (feAnchorAdConf != null) {
            return feAnchorAdConf;
        }
        throw new NullValueException();
    }

    public FeConfigCollection getFeConfigCollection() throws NullValueException {
        FeConfigCollection feConfigCollection = (FeConfigCollection) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(FeConfigCollection.class, "fe_config_collection");
        if (feConfigCollection != null) {
            return feConfigCollection;
        }
        throw new NullValueException();
    }

    public List<String> getFilterColors() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("filter_colors");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public FlexibleUpdateStrategy getFlexibleUpdateStrategy() throws NullValueException {
        FlexibleUpdateStrategy flexibleUpdateStrategy = (FlexibleUpdateStrategy) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(FlexibleUpdateStrategy.class, "flexible_update_strategy");
        if (flexibleUpdateStrategy != null) {
            return flexibleUpdateStrategy;
        }
        throw new NullValueException();
    }

    public HybridMonitorConfig getHybridMonitorConfig() throws NullValueException {
        HybridMonitorConfig hybridMonitorConfig = (HybridMonitorConfig) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(HybridMonitorConfig.class, "hybrid_monitor_config");
        if (hybridMonitorConfig != null) {
            return hybridMonitorConfig;
        }
        throw new NullValueException();
    }

    public ImCreateChatBubble getImCreateChatBubble() throws NullValueException {
        ImCreateChatBubble imCreateChatBubble = (ImCreateChatBubble) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(ImCreateChatBubble.class, "im_create_chat_bubble");
        if (imCreateChatBubble != null) {
            return imCreateChatBubble;
        }
        throw new NullValueException();
    }

    public String getImGroupPasswordRegex() {
        return SettingsManager.getInstance().getSettingsValueProvider().LJI("im_group_password_regex", "[\\U0001F300-\\U0001F64F|\\U0001F680-\\U0001F6FF|\\u2600-\\u2B55]{6}\n?[\\U0001F300-\\U0001F64F|\\U0001F680-\\U0001F6FF|\\u2600-\\u2B55]{6}");
    }

    public List<String> getImImageDomains() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("im_image_domains");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public IMXPlanSetting getImXDisplayStyleConfig() {
        IMXPlanSetting iMXPlanSetting = (IMXPlanSetting) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(IMXPlanSetting.class, "im_x_display_style_config");
        if (iMXPlanSetting != null) {
            return iMXPlanSetting;
        }
        throw new NullValueException();
    }

    public List<String> getKevaBlacklist() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("keva_blacklist");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public List<String> getLabFeatureIds() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("lab_feature_ids");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getLightEnhanceThreshold() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("light_enhance_threshold", 50));
    }

    public LikePraiseDialogInfo getLikePraiseDialogInfo() throws NullValueException {
        LikePraiseDialogInfo likePraiseDialogInfo = (LikePraiseDialogInfo) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(LikePraiseDialogInfo.class, "like_praise_dialog_info");
        if (likePraiseDialogInfo != null) {
            return likePraiseDialogInfo;
        }
        throw new NullValueException();
    }

    public LiveCnySetting getLiveCnySettings() throws NullValueException {
        LiveCnySetting liveCnySetting = (LiveCnySetting) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(LiveCnySetting.class, "live_cny_settings");
        if (liveCnySetting != null) {
            return liveCnySetting;
        }
        throw new NullValueException();
    }

    public LiveInnerPushConfig getLiveInnerPushConfig() throws NullValueException {
        LiveInnerPushConfig liveInnerPushConfig = (LiveInnerPushConfig) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(LiveInnerPushConfig.class, "live_inner_push_config");
        if (liveInnerPushConfig != null) {
            return liveInnerPushConfig;
        }
        throw new NullValueException();
    }

    public Integer getMinFollowNumForLandingFollowTab() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("min_follow_num_for_landing_follow_tab", 100));
    }

    public Boolean getMtForbidInsertPlaceholderWord() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mt_forbid_insert_placeholder_word", false));
    }

    public Integer getMtLocalAnalysisHprof() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mt_local_analysis_hprof", 0));
    }

    public Integer getMtSearchHistoryFoldCount() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mt_search_history_fold_count", 3));
    }

    public MtcertSettings getMtcertSettings() throws NullValueException {
        MtcertSettings mtcertSettings = (MtcertSettings) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(MtcertSettings.class, "mtcert_settings");
        if (mtcertSettings != null) {
            return mtcertSettings;
        }
        throw new NullValueException();
    }

    public NewAnchorShowBubbleSettings getNewAnchorShowBubbleSettings() throws NullValueException {
        NewAnchorShowBubbleSettings newAnchorShowBubbleSettings = (NewAnchorShowBubbleSettings) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(NewAnchorShowBubbleSettings.class, "new_anchor_show_bubble_settings");
        if (newAnchorShowBubbleSettings != null) {
            return newAnchorShowBubbleSettings;
        }
        throw new NullValueException();
    }

    public PopupBlackList getPopupBlackList() throws NullValueException {
        PopupBlackList popupBlackList = (PopupBlackList) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(PopupBlackList.class, "popup_black_list");
        if (popupBlackList != null) {
            return popupBlackList;
        }
        throw new NullValueException();
    }

    public Integer getPosterSrType() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("poster_sr_type", 0));
    }

    public List<String> getPreloadMicroAppList() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("preload_micro_app_list");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public ProAccountEnableDetailInfo getProAccountEnableDetailInfo() throws NullValueException {
        ProAccountEnableDetailInfo proAccountEnableDetailInfo = (ProAccountEnableDetailInfo) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(ProAccountEnableDetailInfo.class, "pro_account_enable_detail_info");
        if (proAccountEnableDetailInfo != null) {
            return proAccountEnableDetailInfo;
        }
        throw new NullValueException();
    }

    public pushGuideInfo getPushGuideInfo() throws NullValueException {
        pushGuideInfo pushguideinfo = (pushGuideInfo) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(pushGuideInfo.class, "push_guide_info");
        if (pushguideinfo != null) {
            return pushguideinfo;
        }
        throw new NullValueException();
    }

    public Integer getPushdelayinitSwitch() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pushdelayinit_switch", 0));
    }

    public QuickShopLoadingPage getQuickShopLoadingPage() throws NullValueException {
        QuickShopLoadingPage quickShopLoadingPage = (QuickShopLoadingPage) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(QuickShopLoadingPage.class, "quick_shop_loading_page");
        if (quickShopLoadingPage != null) {
            return quickShopLoadingPage;
        }
        throw new NullValueException();
    }

    public Integer getReadVideoLastGap() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("read_video_last_gap", CameraPositionSearchWaitTime.DEFAULT));
    }

    public Boolean getRealTimeReportEnable() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("real_time_report_enable", true));
    }

    public Long getReusePhoneCheckInterval() {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("reuse_phone_check_interval", 0L));
    }

    public Integer getSearchHistoryCollapseNum() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_history_collapse_num", 4));
    }

    public Integer getSearchMiddleRecommendWordsCount() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_middle_recommend_words_count", 12));
    }

    public SearchPullFeedbackStruct getSearchPullFeedback() throws NullValueException {
        SearchPullFeedbackStruct searchPullFeedbackStruct = (SearchPullFeedbackStruct) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(SearchPullFeedbackStruct.class, "search_pull_feedback");
        if (searchPullFeedbackStruct != null) {
            return searchPullFeedbackStruct;
        }
        throw new NullValueException();
    }

    public Integer getSecIdSwitch() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("sec_id_switch", 1));
    }

    public List<String> getShareH5UrlWhitelist() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("share_h5_url_whitelist");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getShowDeviceManagerEntry() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("show_device_manager_entry", 1));
    }

    public Boolean getShowDoulabEntrance() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("show_doulab_entrance", true));
    }

    public Integer getShowFromDuoshanLabel() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("show_from_duoshan_label", 0));
    }

    public Boolean getShowQqdownloaderPrivacyDialog() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("show_qqdownloader_privacy_dialog", false));
    }

    public Boolean getSmartisanDataSharingSwitch() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("smartisan_data_sharing_switch", true));
    }

    public Boolean getStickerUpdateApp() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("sticker_update_app", false));
    }

    public SuperEntranceConfig getSuperEntranceConfig() throws NullValueException {
        SuperEntranceConfig superEntranceConfig = (SuperEntranceConfig) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(SuperEntranceConfig.class, "super_entrance_config");
        if (superEntranceConfig != null) {
            return superEntranceConfig;
        }
        throw new NullValueException();
    }

    public Boolean getSupportFilterErrorFile() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("support_filter_error_file", false));
    }

    public Integer getTcmCtrySettings() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tcm_ctry_settings", 0));
    }

    public List<String> getTtnetInterceptWebviewBlackList() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("ttnet_intercept_webview_black_list");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public List<String> getTtnetInterceptWebviewWhiteList() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("ttnet_intercept_webview_white_list");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getUgShareWebviewSecLevel() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ug_share_webview_sec_level", 0));
    }

    public Boolean getUseBridgeEngineV2() {
        return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("use_bridge_engine_v2", "com/ss/android/ugc/aweme/settings2/UseBridgeEngineV2Settings", "ExpGroup1", true));
    }

    public VCDV1ConfigStruct getVcdV1ConfigInfo() throws NullValueException {
        VCDV1ConfigStruct vCDV1ConfigStruct = (VCDV1ConfigStruct) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(VCDV1ConfigStruct.class, "vcd_v1_config_info");
        if (vCDV1ConfigStruct != null) {
            return vCDV1ConfigStruct;
        }
        throw new NullValueException();
    }

    public Integer getVideoPlayProgressCount() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("video_play_progress_count", 0));
    }

    public VisionSearchStruct getVisionSearch() throws NullValueException {
        VisionSearchStruct visionSearchStruct = (VisionSearchStruct) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(VisionSearchStruct.class, "vision_search");
        if (visionSearchStruct != null) {
            return visionSearchStruct;
        }
        throw new NullValueException();
    }

    public List<String> getWebviewCachePoolSwitch() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("webview_cache_pool_switch");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public List<String> getWebviewCacheUrls() {
        String[] strArrLIZJ = SettingsManager.getInstance().getSettingsValueProvider().LIZJ("webview_cache_urls");
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArrLIZJ);
            return arrayList;
        }
        return new ArrayList();
    }

    public Boolean getWithDouplusEntry() {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("with_douplus_entry", false));
    }

    public Boolean getAntiAddictionToastEnable24hourTime() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("anti_addiction_toast_enable_24hour_time", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("anti_addiction_toast_enable_24hour_time")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getAwemeEnableChinaMobileService() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("aweme_enable_china_mobile_service", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("aweme_enable_china_mobile_service")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getAwemeEnableChinaTelecomService() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("aweme_enable_china_telecom_service", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("aweme_enable_china_telecom_service")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getAwemeEnableChinaUnionService() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("aweme_enable_china_union_service", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("aweme_enable_china_union_service")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public List<OriginChannelTab> getChannelTabs() {
        Object[] objArr = (Object[]) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(OriginChannelTab[].class, "channel_tabs");
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, objArr);
            return arrayList;
        }
        return new ArrayList();
    }

    public Boolean getCleanShareFiles() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("clean_share_files", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("clean_share_files")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public String getCommentFilterTipsSupported() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        String strLJI = settingsValueProvider.LJI("comment_filter_tips_supported", "_");
        if ("_".equals(strLJI) && !settingsValueProvider.contains("comment_filter_tips_supported")) {
            throw new NullValueException();
        }
        return strLJI;
    }

    public List<ContentLanguageGuideSetting> getContentLanguageGuideCodes() {
        Object[] objArr = (Object[]) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(ContentLanguageGuideSetting[].class, "content_language_guide_codes");
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, objArr);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getDataSaverSetting() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "data_saver_setting"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("data_saver_setting")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Boolean getDisableDelayAbSdkRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_ab_sdk_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_ab_sdk_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDelayAppAlertRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_app_alert_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_app_alert_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDelayFetchSamecityActiveRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_fetch_samecity_active_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_fetch_samecity_active_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDelayFetchShareSettingRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_fetch_share_setting_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_fetch_share_setting_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDelayFetchUserRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_fetch_user_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_fetch_user_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDelaySecReport() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_sec_report", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_sec_report")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDelayTokenBeatRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_token_beat_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_token_beat_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDelayWsRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_delay_ws_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_delay_ws_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableDvmLinearAllocOpt() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_dvm_linear_alloc_opt", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_dvm_linear_alloc_opt")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableImMessageFullFeedSlide() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_im_message_full_feed_slide", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_im_message_full_feed_slide")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDisableOmSdk() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("disable_om_sdk", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("disable_om_sdk")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getDiscardRefreshTopDsp() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("discard_refresh_top_dsp", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("discard_refresh_top_dsp")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public String getDiscoveryLocationBackgroundUrl() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        String strLJI = settingsValueProvider.LJI("discovery_location_background_url", "_");
        if ("_".equals(strLJI) && !settingsValueProvider.contains("discovery_location_background_url")) {
            throw new NullValueException();
        }
        return strLJI;
    }

    public List<DouplusTextStruct> getDouplusEntryTitle() {
        Object[] objArr = (Object[]) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(DouplusTextStruct[].class, "douplus_entry_title");
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, objArr);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getDownloadSettingEnable() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "download_setting_enable"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("download_setting_enable")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Integer getEnable4kImport() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "enable_4k_import"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("enable_4k_import")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Boolean getEnableCommerceOrder() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_commerce_order", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_commerce_order")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getEnableDelayRequest() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_delay_request", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_delay_request")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getEnableDownloadTtData() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_download_tt_data", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_download_tt_data")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getEnableHdH264HwDecoder() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_hd_h264_hw_decoder", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_hd_h264_hw_decoder")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getEnableLocalMusicEntrance() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_local_music_entrance", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_local_music_entrance")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getEnableOnPageSelectPauseCheck() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_on_page_select_pause_check", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_on_page_select_pause_check")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getEnableReuseEditorForFastimport() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_reuse_editor_for_fastimport", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_reuse_editor_for_fastimport")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getEnableSymphonySdk() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("enable_symphony_sdk", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("enable_symphony_sdk")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Integer getFollowTabLiveType() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "follow_tab_live_type"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("follow_tab_live_type")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public String getFreeFlowCardUrlSticker() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        String strLJI = settingsValueProvider.LJI("free_flow_card_url_sticker", "_");
        if ("_".equals(strLJI) && !settingsValueProvider.contains("free_flow_card_url_sticker")) {
            throw new NullValueException();
        }
        return strLJI;
    }

    public Integer getHdHwDecoderMinSideSize() {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "hd_hw_decoder_min_side_size"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("hd_hw_decoder_min_side_size")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public AssociativeEmoticonAll getImAssociativeEmoticonAll() {
        AssociativeEmoticonAll associativeEmoticonAll = (AssociativeEmoticonAll) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(AssociativeEmoticonAll.class, "im_associative_emoticon_all");
        if (associativeEmoticonAll != null) {
            return associativeEmoticonAll;
        }
        return new AssociativeEmoticonAll(0, "");
    }

    public Integer getImContactsMultiSelectLimit() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "im_contacts_multi_select_limit"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("im_contacts_multi_select_limit")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public String getImUrlTemplate() {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        String strLJI = settingsValueProvider.LJI("im_url_template", "_");
        if ("_".equals(strLJI) && !settingsValueProvider.contains("im_url_template")) {
            throw new NullValueException();
        }
        return strLJI;
    }

    public Integer getImXUnreadCountStrategy() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "im_x_unread_count_strategy"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("im_x_unread_count_strategy")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Integer getImXUseEncryptedImage() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "im_x_use_encrypted_image"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("im_x_use_encrypted_image")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public String getImpressionPageSchema() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        String strLJI = settingsValueProvider.LJI("impression_page_schema", "_");
        if ("_".equals(strLJI) && !settingsValueProvider.contains("impression_page_schema")) {
            throw new NullValueException();
        }
        return strLJI;
    }

    public Integer getLocalVideoCacheMaxAge() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "local_video_cache_max_age"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("local_video_cache_max_age")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Integer getLocalVideoCacheMaxLength() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "local_video_cache_max_length"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("local_video_cache_max_length")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Integer getMiniappPreloadEnbale() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "miniapp_preload_enbale"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("miniapp_preload_enbale")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public String getMovieDetail() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        String strLJI = settingsValueProvider.LJI("movie_detail", "_");
        if ("_".equals(strLJI) && !settingsValueProvider.contains("movie_detail")) {
            throw new NullValueException();
        }
        return strLJI;
    }

    public Integer getMusicianShowType() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "musician_show_type"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("musician_show_type")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public List<Integer> getOneBindNetSetting() {
        Object[] objArr = (Object[]) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(Integer[].class, "one_bind_net_setting");
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, objArr);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getOpenImLink() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "open_im_link"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("open_im_link")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Boolean getOriginalMusicianEntry() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("original_musician_entry", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("original_musician_entry")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getProfilePageSkipRemove() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("profile_page_skip_remove", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("profile_page_skip_remove")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getShieldMusicSdk() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("shield_music_sdk", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("shield_music_sdk")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getShowMusicFeedbackEntrance() {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("show_music_feedback_entrance", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("show_music_feedback_entrance")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Boolean getShowRocketShareIfInstall() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("show_rocket_share_if_install", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("show_rocket_share_if_install")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public List<WhatsAppCodeItem> getShowWhatsappByCallingCode() {
        Object[] objArr = (Object[]) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(WhatsAppCodeItem[].class, "show_whatsapp_by_calling_code");
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, objArr);
            return arrayList;
        }
        return new ArrayList();
    }

    public Boolean getSilentShareConfigurable() {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("silent_share_configurable", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("silent_share_configurable")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public List<ShareChannelSettings> getSilentShareList() {
        Object[] objArr = (Object[]) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(ShareChannelSettings[].class, "silent_share_list");
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, objArr);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getStatisticsBackupPct() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "statistics_backup_pct"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("statistics_backup_pct")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Integer getThirdPartyDataRefresh() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "third_party_data_refresh"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("third_party_data_refresh")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public List<Integer> getThirdpartyLoginBindSkip() {
        Object[] objArr = (Object[]) SettingsManager.getInstance().getSettingsValueProvider().LJIIL(Integer[].class, "thirdparty_login_bind_skip");
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, objArr);
            return arrayList;
        }
        return new ArrayList();
    }

    public Integer getUploadContactsNoticeInterval() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "upload_contacts_notice_interval"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("upload_contacts_notice_interval")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Integer getUploadContactsNoticeTimes() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "upload_contacts_notice_times"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("upload_contacts_notice_times")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public Boolean getUseRightSwipeBack() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Boolean bool = DEFAULT_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(settingsValueProvider.LJFF("use_right_swipe_back", bool.booleanValue()));
        if (bool.equals(boolValueOf) && !settingsValueProvider.contains("use_right_swipe_back")) {
            throw new NullValueException();
        }
        return boolValueOf;
    }

    public Integer getWsUseNewSdk() throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        Integer num = DEFAULT_INTEGER;
        Integer numValueOf = Integer.valueOf(settingsValueProvider.LJIIJ(num.intValue(), "ws_use_new_sdk"));
        if (num.equals(numValueOf) && !settingsValueProvider.contains("ws_use_new_sdk")) {
            throw new NullValueException();
        }
        return numValueOf;
    }

    public String getOrginalMusicianUrl(String str) throws NullValueException {
        InterfaceC610702Jq settingsValueProvider = SettingsManager.getInstance().getSettingsValueProvider();
        String strLJI = settingsValueProvider.LJI(str, "_");
        if ("_".equals(strLJI) && !settingsValueProvider.contains(str)) {
            throw new NullValueException();
        }
        return strLJI;
    }
}
