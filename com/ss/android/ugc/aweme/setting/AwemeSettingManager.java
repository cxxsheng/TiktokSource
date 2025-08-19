package com.ss.android.ugc.aweme.setting;

import X.C01Z8;
import X.C0IJF;
import X.C0VMS;
import X.C1276130jCi;
import X.C1G9O;
import X.C1IMO;
import X.C1IMV;
import X.C818910Vxe;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.global.config.settings.pojo.AdLandingPageConfig;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.aweme.setting.model.FollowTabGuideStruct;
import com.ss.android.ugc.aweme.setting.model.FriendTabStruct;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class AwemeSettingManager extends SettingManager {
    @Override // com.ss.android.ugc.aweme.setting.ISettingManager
    public void setDiffServerSetting(SharedPreferences.Editor editor, AwemeSettings awemeSettings) {
        AwemeSettings.AwemeFEConfigs awemeFEConfigs;
        AdLandingPageConfig adLandingPageConfig;
        Object value;
        Object value2;
        UrlModel urlModel;
        AwemeSettings.DeviceInfo[] deviceInfoArr;
        String string;
        String[] strArr;
        awemeSettings.getClass();
        C0VMS.LIZ().edit().putString("hotsoon_download_url", SettingsManager.getInstance().getStringValue("hotsoon_download_url", "")).apply();
        SharePrefCache.inst().getRefreshZhima().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("refresh_zhima", 0)));
        SharePrefCache.inst().getUseLiveWallpaper().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("use_live_wallpaper", 0)));
        AwemeSettings.ShoppingConfig shoppingConfigLIZJ = AwemeSettings.LIZJ();
        if (shoppingConfigLIZJ != null) {
            C818910Vxe.LIZ.LJ().LJ(editor, Boolean.valueOf(shoppingConfigLIZJ.enable));
            SharePrefCache.inst().getEnableShoppingUser().LJ(editor, Boolean.valueOf(shoppingConfigLIZJ.enableUser));
            SharePrefCache.inst().getOrderShareIntroUrl().LJ(editor, shoppingConfigLIZJ.orderShareIntroUrl);
            if (shoppingConfigLIZJ.liveConfig != null) {
                SharePrefCache.inst().getCommerceLiveCompatibleOld().LJ(editor, Boolean.valueOf(shoppingConfigLIZJ.liveConfig.commerceLiveCompatibleOld));
                SharePrefCache.inst().getDisableTaobao().LJ(editor, Integer.valueOf(shoppingConfigLIZJ.liveConfig.disableTaobao));
            }
            if (shoppingConfigLIZJ.newbieHelp != null) {
                SharePrefCache.inst().getNewbieHelpShopUrl().LJ(editor, shoppingConfigLIZJ.newbieHelp.shopUrl);
            }
        }
        try {
            awemeFEConfigs = (AwemeSettings.AwemeFEConfigs) SettingsManager.getInstance().getValue("aweme_fe_conf", AwemeSettings.AwemeFEConfigs.class);
            if (awemeFEConfigs != null) {
                AwemeSettings.BusinessEC businessEC = awemeFEConfigs.businessEC;
                if (businessEC != null) {
                    if (businessEC.pageHome != null) {
                        SharePrefCache.inst().getReactAddShopUrl().LJ(editor, awemeFEConfigs.businessEC.pageHome);
                    }
                    if (awemeFEConfigs.businessEC.pageEShopToolbox != null) {
                        SharePrefCache.inst().getReactEShopToolboxUrl().LJ(editor, awemeFEConfigs.businessEC.pageEShopToolbox);
                    }
                }
                AwemeSettings.StarAtlasOrder starAtlasOrder = awemeFEConfigs.starAtlasOrder;
                if (starAtlasOrder != null && starAtlasOrder.publish != null) {
                    SharePrefCache.inst().getStarAtlasOrderWebUrl().LJ(editor, awemeFEConfigs.starAtlasOrder.publish);
                }
                AwemeSettings.MpTab mpTab = awemeFEConfigs.mpTab;
                if (mpTab != null && mpTab.publish != null) {
                    SharePrefCache.inst().getMpTab().LJ(editor, awemeFEConfigs.mpTab.publish);
                }
                if (awemeFEConfigs.live != null) {
                    SharePrefCache.inst().getMerchPickerUrl().LJ(editor, awemeFEConfigs.live.merchPickerUrl);
                }
                if (awemeFEConfigs.seeding != null) {
                    SharePrefCache.inst().getShopWishListUrl().LJ(editor, awemeFEConfigs.seeding.shopWishListUrl);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "gfecon21", "java/lang/Throwable", ProfileManager.VERSION);
            awemeFEConfigs = null;
        }
        try {
            strArr = (String[]) SettingsManager.getInstance().getValue("old_style_challenge_ids", String[].class);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.mo.awe2", "golstycha4ids", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (strArr == null) {
            C1IMO c1imo = C818910Vxe.LIZ;
            if (c1imo.LJIJ == null) {
                c1imo.LJIJ = new SharePrefCacheItem<>("old_style_challenge_ids", new HashSet());
            }
            c1imo.LJIJ.LJ(editor, new HashSet());
        } else {
            HashSet hashSet = new HashSet(Arrays.asList(strArr));
            C1IMO c1imo2 = C818910Vxe.LIZ;
            if (c1imo2.LJIJ == null) {
                c1imo2.LJIJ = new SharePrefCacheItem<>("old_style_challenge_ids", new HashSet());
            }
            c1imo2.LJIJ.LJ(editor, hashSet);
        }
        C1IMO c1imo3 = C818910Vxe.LIZ;
        if (c1imo3.LJI == null) {
            c1imo3.LJI = new SharePrefCacheItem<>("forbid_download_local", 0);
        }
        c1imo3.LJI.LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("forbid_download_local", 0)));
        c1imo3.LJIIIIZZ().LJ(editor, SettingsManager.getInstance().getStringValue("negative_share_entry", ""));
        if (c1imo3.LJIIJJI == null) {
            c1imo3.LJIIJJI = new SharePrefCacheItem<>("feed_display_inner_msg_platform", 0);
        }
        c1imo3.LJIIJJI.LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("feed_display_inner_msg_platform", 0)));
        SharePrefCache.inst().getNetworkLibTypeItem().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("network_lib_type", 0)));
        Gson gson = new Gson();
        SharePrefCacheItem<String> adLandingPageConfig2 = SharePrefCache.inst().getAdLandingPageConfig();
        try {
            adLandingPageConfig = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig();
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.set.mo.awe2", "gadlanpagcon", "java/lang/Throwable", ProfileManager.VERSION);
            adLandingPageConfig = null;
        }
        adLandingPageConfig2.LJ(editor, GsonProtectorUtils.toJson(gson, adLandingPageConfig));
        SharePrefCacheItem<String> downloadSdkConfig = SharePrefCache.inst().getDownloadSdkConfig();
        try {
            value = SettingsManager.getInstance().getValue("download_sdk_config", Object.class);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.set.mo.awe2", "gdowsdcon", "java/lang/Throwable", ProfileManager.VERSION);
            value = null;
        }
        downloadSdkConfig.LJ(editor, GsonProtectorUtils.toJson(gson, value));
        SharePrefCacheItem<String> gameConfig = SharePrefCache.inst().getGameConfig();
        try {
            value2 = SettingsManager.getInstance().getValue("aweme_game_config", Object.class);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.set.mo.awe2", "ggacon", "java/lang/Throwable", ProfileManager.VERSION);
            value2 = null;
        }
        gameConfig.LJ(editor, GsonProtectorUtils.toJson(gson, value2));
        SharePrefCache.inst().getUploadContactsPolicyCaption().LJ(editor, SettingsManager.getInstance().getStringValue("upload_contacts_policy_caption", ""));
        SharePrefCache.inst().getUploadContactsPolicyText().LJ(editor, SettingsManager.getInstance().getStringValue("upload_contacts_policy_text", ""));
        SharePrefCache.inst().getUploadContactsPolicyPic().LJ(editor, SettingsManager.getInstance().getStringValue("upload_contacts_policy_pic", ""));
        SharePrefCache.inst().getUploadContactsPolicyTimes().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("upload_contacts_policy_times", 0)));
        SharePrefCache.inst().getUploadContactsPolicyInterval().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("upload_contacts_policy_interval", 0)));
        SharePrefCache.inst().getFollowFeedAsDefault().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("follow_feed_as_default", 0)));
        try {
            AwemeSettings.UpdateUserConfig updateUserConfig = (AwemeSettings.UpdateUserConfig) SettingsManager.getInstance().getValue("wx_toast_config", AwemeSettings.UpdateUserConfig.class);
            if (updateUserConfig != null) {
                SharePrefCache.inst().getUpdateUserPosition().LJ(editor, Integer.valueOf(updateUserConfig.updateUserPosition));
                SharePrefCache.inst().getUpdateUserTipContent().LJ(editor, updateUserConfig.updateUserPolicyContent);
                SharePrefCache.inst().getIsEnableUpdateUserDialog().LJ(editor, Boolean.valueOf(updateUserConfig.enableUpdateUserDialog));
                SharePrefCache.inst().getUpdateUserFrequency().LJ(editor, Integer.valueOf(updateUserConfig.updateUserFrequency));
            }
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.set.mo.awe2", "guuscon", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            String[] strArr2 = (String[]) SettingsManager.getInstance().getValue("default_avatar_uris", String[].class);
            if (strArr2 != null) {
                List listAsList = Arrays.asList(strArr2);
                if (listAsList != null && !listAsList.isEmpty()) {
                    SharePrefCache.inst().getDefaultAvatarUrl().LJ(editor, new HashSet(listAsList));
                }
            }
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.set.mo.awe2", "gdefavurl", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            AwemeSettings.CompleteProfilePolicy completeProfilePolicy = (AwemeSettings.CompleteProfilePolicy) SettingsManager.getInstance().getValue("complete_profile_policy", AwemeSettings.CompleteProfilePolicy.class);
            if (completeProfilePolicy != null) {
                SharePrefCache.inst().getCompleteProfilePolicyTimes().LJ(editor, Integer.valueOf(completeProfilePolicy.getTimes()));
                SharePrefCache.inst().getCompleteProfilePolicyInterval().LJ(editor, Integer.valueOf(completeProfilePolicy.getInterval()));
            }
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.set.mo.awe2", "gcom10propol", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            AwemeSettings.ProfilePerfection profilePerfection = (AwemeSettings.ProfilePerfection) SettingsManager.getInstance().getValue("profile_completion", AwemeSettings.ProfilePerfection.class);
            if (profilePerfection != null) {
                SharePrefCache.inst().getProfilePerfectionAvatar().LJ(editor, Float.valueOf(profilePerfection.LIZ()));
                SharePrefCache.inst().getProfilePerfectionNickname().LJ(editor, Float.valueOf(profilePerfection.LJFF()));
                SharePrefCache.inst().getProfilePerfectionShortId().LJ(editor, Float.valueOf(profilePerfection.LJII()));
                SharePrefCache.inst().getProfilePerfectionGender().LJ(editor, Float.valueOf(profilePerfection.LIZJ()));
                SharePrefCache.inst().getProfilePerfectionBirthday().LJ(editor, Float.valueOf(profilePerfection.LIZIZ()));
                SharePrefCache.inst().getProfilePerfectionSchool().LJ(editor, Float.valueOf(profilePerfection.LJI()));
                SharePrefCache.inst().getProfilePerfectionSignature().LJ(editor, Float.valueOf(profilePerfection.LJIIIIZZ()));
                SharePrefCache.inst().getProfilePerfectionLocation().LJ(editor, Float.valueOf(profilePerfection.LJ()));
                SharePrefCache.inst().getProfilePerfectionHometown().LJ(editor, Float.valueOf(profilePerfection.LIZLLL()));
            }
        } catch (Throwable th9) {
            CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.set.mo.awe2", "gproper21", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            AwemeSettings.HotSearchWitch hotSearchWitch = (AwemeSettings.HotSearchWitch) SettingsManager.getInstance().getValue("hotsearch_switchs", AwemeSettings.HotSearchWitch.class);
            if (hotSearchWitch != null) {
                SharePrefCache.inst().getIsHotSearchBillboardEnable().LJ(editor, Boolean.valueOf(hotSearchWitch.isHotSearchBillboardEnable));
                SharePrefCache.inst().getIsHotSearchMusicalBillboardEnable().LJ(editor, Boolean.valueOf(hotSearchWitch.isHotSearchMusicBillboardEnable));
                SharePrefCache.inst().getIsHotSearchAwemeBillboardEnable().LJ(editor, Boolean.valueOf(hotSearchWitch.isHotSearchAwemeBillboardEnable));
                SharePrefCache.inst().getIsHotSearchPositiveEnergyBillboardEnable().LJ(editor, Boolean.valueOf(hotSearchWitch.isHotSearchPositiveEnergyBillboardEnable));
                C1IMO c1imo4 = C818910Vxe.LIZ;
                if (c1imo4.LJIJI == null) {
                    c1imo4.LJIJI = new SharePrefCacheItem<>("is_hot_search_star_billboard_enable", Boolean.FALSE);
                }
                c1imo4.LJIJI.LJ(editor, Boolean.valueOf(hotSearchWitch.isHotSearchStarBillboardEnable));
            }
        } catch (Throwable th10) {
            CatcherTrace.reportThrowable(th10, "c.s.a.u.aw.set.mo.awe2", "ghotseawit3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        SharePrefCache.inst().getHotSearchWordsShowInterval().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("search_carousel_intervals", 0)));
        SharePrefCache.inst().getProfileCompletionThreshold().LJ(editor, Float.valueOf(SettingsManager.getInstance().getFloatValue("profile_completion_threshold", 0.0f)));
        SharePrefCache.inst().getIsPrivateAvailable().LJ(editor, Boolean.TRUE);
        boolean z = true;
        SharePrefCache.inst().getEnableUploadPC().LIZLLL(Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_upload_mobile_pcid", true)), false);
        try {
            urlModel = (UrlModel) SettingsManager.getInstance().getValue("search_trend_banner_url", UrlModel.class);
        } catch (Throwable th11) {
            CatcherTrace.reportThrowable(th11, "c.s.a.u.aw.set.mo.awe2", "gseatre3banur", "java/lang/Throwable", ProfileManager.VERSION);
            urlModel = null;
        }
        SharePrefCache.inst().getSearchTrendBannerUrl().LJ(editor, urlModel == null ? "" : toJsonString(urlModel));
        SharePrefCache.inst().getMusicBillboardRuleUrl().LJ(editor, SettingsManager.getInstance().getStringValue("music_billboard_rule_url", "") == null ? "" : SettingsManager.getInstance().getStringValue("music_billboard_rule_url", ""));
        SharePrefCache.inst().getStarBillboardRuleUrl().LJ(editor, SettingsManager.getInstance().getStringValue("star_billboard_rule_url", "") == null ? "" : SettingsManager.getInstance().getStringValue("star_billboard_rule_url", ""));
        SharePrefCache.inst().getShowAdIntroItem().LJ(editor, Boolean.valueOf(SettingsManager.getInstance().getIntValue("ad_intro_for_adversitser_flag", 0) == 1));
        SharePrefCache.inst().getAdIntroUrlItem().LJ(editor, SettingsManager.getInstance().getStringValue("ad_intro_landingpage_url", ""));
        C1276130jCi c1276130jCiLIZ = C1276130jCi.LIZ();
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("default_second_tab", false);
        c1276130jCiLIZ.getClass();
        C0IJF.LJIIL().LJII(AppContextManager.INSTANCE.getApplicationContext(), "default_second_tab", booleanValue);
        try {
            FriendTabStruct friendTabStruct = (FriendTabStruct) SettingsManager.getInstance().getValue("friend_tab_settings", FriendTabStruct.class);
            if (friendTabStruct != null) {
                C1276130jCi c1276130jCiLIZ2 = C1276130jCi.LIZ();
                boolean zIsDefaultFollowTab = friendTabStruct.isDefaultFollowTab();
                c1276130jCiLIZ2.getClass();
                C0IJF c0ijfLJIIL = C0IJF.LJIIL();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                c0ijfLJIIL.LJII(appContextManager.getApplicationContext(), "default_follow_tab", zIsDefaultFollowTab);
                C1276130jCi c1276130jCiLIZ3 = C1276130jCi.LIZ();
                String friendTabDesc = friendTabStruct.getFriendTabDesc();
                c1276130jCiLIZ3.getClass();
                C0IJF.LJIIL().LJIIJJI(appContextManager.getApplicationContext(), "friend_tab_desc", friendTabDesc);
            }
        } catch (Throwable th12) {
            CatcherTrace.reportThrowable(th12, "c.s.a.u.aw.set.mo.awe2", "gfri1tabset1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            AwemeSettings.FeConfigCollection feConfigCollection = (AwemeSettings.FeConfigCollection) SettingsManager.getInstance().getValue("fe_config_collection", AwemeSettings.FeConfigCollection.class);
            if (feConfigCollection != null) {
                if (feConfigCollection.ringtone != null) {
                    SharePrefCache.inst().getMusicRingtoneScheme().LJ(editor, feConfigCollection.ringtone.schema);
                }
                if (feConfigCollection.teenageProtection != null) {
                    SharePrefCache.inst().getTeenagerProtectionScheme().LIZLLL(feConfigCollection.teenageProtection.schema, false);
                }
                if (feConfigCollection.douyincard != null) {
                    C1G9O c1g9oLIZ = C1G9O.LIZ();
                    if (c1g9oLIZ.LIZIZ == null) {
                        SharePrefCacheItem<String> sharePrefCacheItem = new SharePrefCacheItem<>("douyin_card_scheme", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fdouyin_card%3Fhide_nav_bar%3D1%26media_source%3Ddouyin&hide_nav_bar=1&media_source=douyin&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_douyin_card%26hide_nav_bar%3D1%26media_source%3Ddouyin");
                        c1g9oLIZ.LIZIZ = sharePrefCacheItem;
                        c1g9oLIZ.LIZ.add(sharePrefCacheItem);
                    }
                    c1g9oLIZ.LIZIZ.LJ(editor, feConfigCollection.douyincard.schema);
                }
                if (feConfigCollection.billboardStar != null) {
                    SharePrefCache.inst().getBillboardStarScheme().LJ(editor, feConfigCollection.billboardStar.schema);
                }
                if (feConfigCollection.billboardFans != null) {
                    SharePrefCache.inst().getBillboardFansScheme().LJ(editor, feConfigCollection.billboardFans.schema);
                }
                if (feConfigCollection.brandRank != null) {
                    SharePrefCache.inst().getBrandScheme().LJ(editor, feConfigCollection.brandRank.schema);
                }
                if (feConfigCollection.guardianParent != null) {
                    SharePrefCache.inst().getGuardianParentScheme().LIZLLL(feConfigCollection.guardianParent.schema, false);
                }
                if (feConfigCollection.guardianChild != null) {
                    SharePrefCache.inst().getGuardianChildScheme().LIZLLL(feConfigCollection.guardianChild.schema, false);
                }
                if (feConfigCollection.judgementClause != null) {
                    SharePrefCache.inst().getJudgementClauseScheme().LIZLLL(feConfigCollection.judgementClause.schema, false);
                }
            }
        } catch (Throwable th13) {
            CatcherTrace.reportThrowable(th13, "c.s.a.u.aw.set.mo.awe2", "gfeconcol5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (awemeFEConfigs != null) {
            AwemeSettings.PoiConfig poiConfig = awemeFEConfigs.poiConfig;
            if (poiConfig != null && !TextUtils.isEmpty(poiConfig.poiDetail)) {
                SharePrefCache.inst().getPoiErrorReport().LJ(editor, awemeFEConfigs.poiConfig.poiDetail);
            }
            AwemeSettings.GoodsReport goodsReport = awemeFEConfigs.goodsReport;
            if (goodsReport != null && !TextUtils.isEmpty(goodsReport.publish)) {
                SharePrefCache.inst().getPreviewGoodReport().LJ(editor, awemeFEConfigs.goodsReport.publish);
            }
        }
        try {
            FollowTabGuideStruct followTabGuideStruct = (FollowTabGuideStruct) SettingsManager.getInstance().getValue("follow_feed_guide_settings", FollowTabGuideStruct.class);
            if (followTabGuideStruct != null) {
                if (!TextUtils.isEmpty(followTabGuideStruct.getFollowTabGuideWord())) {
                    string = followTabGuideStruct.getFollowTabGuideWord();
                } else {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f113158);
                }
                C0IJF c0ijfLJIIL2 = C0IJF.LJIIL();
                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                c0ijfLJIIL2.LJIIJJI(appContextManager2.getApplicationContext(), "follow_tab_bubble_guide_word", string);
                C0IJF.LJIIL().LJIIIIZZ(appContextManager2.getApplicationContext(), "follow_tab_bubble_guide_time", followTabGuideStruct.getFollowTabGuideTime());
            }
        } catch (Throwable th14) {
            CatcherTrace.reportThrowable(th14, "c.s.a.u.aw.set.mo.awe2", "gfoltabgustr5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        SharePrefCache.inst().getHitRankActivityStatus().LJ(editor, Integer.valueOf(SettingsManager.getInstance().getIntValue("wvalantine_activity_status", 0)));
        SharePrefCache.inst().getHitRankActivityStarBackground().LJ(editor, SettingsManager.getInstance().getStringValue("wvalantine_activity_bg_url", ""));
        SharePrefCache.inst().getHitRankActivityProfileBackground().LJ(editor, SettingsManager.getInstance().getStringValue("wvalantine_activity_bg_profile_url", ""));
        C0IJF.LJIIL().LJIIJJI(AppContextManager.INSTANCE.getApplicationContext(), "last_setting_version", SettingsManager.getInstance().getStringValue("settings_version", ""));
        updateIfSupportDou(awemeSettings);
        if (C1IMV.LIZIZ == null) {
            synchronized (C1IMV.class) {
                if (C1IMV.LIZIZ == null) {
                    C1IMV.LIZIZ = new C1IMV();
                }
            }
        }
        C1IMV c1imv = C1IMV.LIZIZ;
        try {
            deviceInfoArr = (AwemeSettings.DeviceInfo[]) SettingsManager.getInstance().getValue("force_use_textureview", AwemeSettings.DeviceInfo[].class);
        } catch (Throwable th15) {
            CatcherTrace.reportThrowable(th15, "c.s.a.u.aw.set.mo.awe2", "gfor2usetex5dev4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        List<AwemeSettings.DeviceInfo> listAsList2 = deviceInfoArr != null ? Arrays.asList(deviceInfoArr) : null;
        c1imv.LIZ = listAsList2;
        if (listAsList2 != null) {
            C0IJF.LJIIL().LJIIJ(AppContextManager.INSTANCE.getApplicationContext(), listAsList2, "force_use_textureview");
        }
        C0IJF c0ijfLJIIL3 = C0IJF.LJIIL();
        AppContextManager appContextManager3 = AppContextManager.INSTANCE;
        c0ijfLJIIL3.LJII(appContextManager3.getApplicationContext(), "request_user_info", SettingsManager.getInstance().getBooleanValue("request_user_info_for_start", false));
        C0IJF.LJIIL().LJII(appContextManager3.getApplicationContext(), "force_orange_activity_info_use_api", SettingsManager.getInstance().getBooleanValue("orange_activity_info_use_api", false));
        C0IJF.LJIIL().LJIIIIZZ(appContextManager3.getApplicationContext(), "aweme_switch_1", SettingsManager.getInstance().getIntValue("aweme_switch_1", 0));
        C0IJF.LJIIL().LJIIIIZZ(appContextManager3.getApplicationContext(), "aweme_switch_2", SettingsManager.getInstance().getIntValue("aweme_switch_2", 0));
        C0IJF.LJIIL().LJII(appContextManager3.getApplicationContext(), "is_hot_start_gps", SettingsManager.getInstance().getBooleanValue("enable_hot_start_gps", false));
        C0IJF c0ijfLJIIL4 = C0IJF.LJIIL();
        Context applicationContext = appContextManager3.getApplicationContext();
        AwemeSettings.StarAtlasSetting starAtlasSettingLIZLLL = AwemeSettings.LIZLLL();
        if (starAtlasSettingLIZLLL != null && !starAtlasSettingLIZLLL.starAtlasEnable) {
            z = false;
        }
        c0ijfLJIIL4.LJII(applicationContext, "star_atlas_notice_enable", z);
        C0IJF c0ijfLJIIL5 = C0IJF.LJIIL();
        Context applicationContext2 = appContextManager3.getApplicationContext();
        AwemeSettings.StarAtlasSetting starAtlasSettingLIZLLL2 = AwemeSettings.LIZLLL();
        c0ijfLJIIL5.LJIIJJI(applicationContext2, "star_atlas_url_default", starAtlasSettingLIZLLL2 == null ? null : starAtlasSettingLIZLLL2.starAtlasUrl);
        C0IJF c0ijfLJIIL6 = C0IJF.LJIIL();
        Context applicationContext3 = appContextManager3.getApplicationContext();
        AwemeSettings.StarAtlasSetting starAtlasSettingLIZLLL3 = AwemeSettings.LIZLLL();
        c0ijfLJIIL6.LJIIJJI(applicationContext3, "star_atlas_url_redirect", starAtlasSettingLIZLLL3 != null ? starAtlasSettingLIZLLL3.starAtlasRedirectUrl : null);
        C0IJF c0ijfLJIIL7 = C0IJF.LJIIL();
        Context applicationContext4 = appContextManager3.getApplicationContext();
        AwemeSettings.LiveLabelDisplaySettings liveLabelDisplaySettingsLIZIZ = AwemeSettings.LIZIZ();
        c0ijfLJIIL7.LJIIIIZZ(applicationContext4, "most_display_times", liveLabelDisplaySettingsLIZIZ != null ? liveLabelDisplaySettingsLIZIZ.mostDisplayTimes : 0);
        C0IJF c0ijfLJIIL8 = C0IJF.LJIIL();
        Context applicationContext5 = appContextManager3.getApplicationContext();
        AwemeSettings.LiveLabelDisplaySettings liveLabelDisplaySettingsLIZIZ2 = AwemeSettings.LIZIZ();
        c0ijfLJIIL8.LJIIIZ(applicationContext5, "one_display_intervals", liveLabelDisplaySettingsLIZIZ2 == null ? 0L : liveLabelDisplaySettingsLIZIZ2.displayIntervals);
        C0IJF c0ijfLJIIL9 = C0IJF.LJIIL();
        Context applicationContext6 = appContextManager3.getApplicationContext();
        AwemeSettings.LiveLabelDisplaySettings liveLabelDisplaySettingsLIZIZ3 = AwemeSettings.LIZIZ();
        c0ijfLJIIL9.LJIIIZ(applicationContext6, "display_duration", liveLabelDisplaySettingsLIZIZ3 != null ? liveLabelDisplaySettingsLIZIZ3.displayDuration : 0L);
        editor.apply();
    }

    private String toJsonString(UrlModel urlModel) {
        if (urlModel == null) {
            return "";
        }
        return JsonParseUtils.LIZLLL(urlModel);
    }

    private void updateIfSupportDou(AwemeSettings awemeSettings) {
        List listAsList;
        boolean z;
        AwemeSettings.DeviceInfo[] deviceInfoArr;
        awemeSettings.getClass();
        try {
            deviceInfoArr = (AwemeSettings.DeviceInfo[]) SettingsManager.getInstance().getValue("not_support_dou_devices", AwemeSettings.DeviceInfo[].class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "gnot1supdoudev4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (deviceInfoArr != null) {
            listAsList = Arrays.asList(deviceInfoArr);
        } else {
            listAsList = null;
        }
        if (!CollectionUtils.isEmpty(listAsList)) {
            Iterator it = listAsList.iterator();
            while (true) {
                if (it.hasNext()) {
                    AwemeSettings.DeviceInfo deviceInfo = (AwemeSettings.DeviceInfo) it.next();
                    if (Build.BRAND.equalsIgnoreCase(deviceInfo.brand) && Build.DEVICE.equalsIgnoreCase(deviceInfo.device)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (appContextManager.getApplicationContext() != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(appContextManager.getApplicationContext(), "DeviceSettingSp", 0).storeBoolean("support_douyidou", z);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.awe120", "uifsupdou", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
