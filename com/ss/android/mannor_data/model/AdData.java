package com.ss.android.mannor_data.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.mannor_data.utils.JsonToStringAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class AdData implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdData> CREATOR = new C445510HSg(AdData.class);

    @SerializedName("action_extra")
    public String actionExtra;

    @SerializedName("ad_activity_info")
    public AdActivityInfo adActivityInfo;

    @SerializedName("ad_coin_task")
    @JsonAdapter(JsonToStringAdapter.class)
    public String adCoinTask;

    @SerializedName("dislike")
    @JsonAdapter(JsonToStringAdapter.class)
    public String adDislikeModel;

    @SerializedName("ad_ecom_live_params")
    public String adEcomLiveParams;

    @SerializedName("filter_words_category_details")
    @JsonAdapter(JsonToStringAdapter.class)
    public String adFeedbackCategoryTags;

    @SerializedName("long_press_type")
    public int adFeedbackPanelStyle;

    @SerializedName("filter_words")
    @JsonAdapter(JsonToStringAdapter.class)
    public String adFeedbackTags;

    @SerializedName("hint_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String adHintData;

    @SerializedName("ad_id")
    public Long adId;

    @SerializedName("ad_source_type")
    public int adSourceType;

    @SerializedName("ad_style_type")
    public int adStyleType;

    @SerializedName("ad_switch_status")
    public int adSwitchStatus;

    @SerializedName("ad_tag")
    public final String adTag;

    @SerializedName("ads4ads")
    @JsonAdapter(JsonToStringAdapter.class)
    public String ads4Ads;

    @SerializedName("ad_coin_cool_sec")
    public int adxCoinCoolSec;

    @SerializedName("agg_params")
    @JsonAdapter(JsonToStringAdapter.class)
    public String aggParams;

    @SerializedName("aigc_label")
    public String aigcLabel;

    @SerializedName("aigc_tag")
    public String aigcTag;

    @SerializedName("allow_dsp_autojump")
    public boolean allowDspAutoJump;

    @SerializedName("anchor_click_event_type")
    public int anchorClickEventType;

    @SerializedName("app_category")
    public String appCategory;

    @SerializedName("app_data")
    public String appData;

    @SerializedName("app_icon")
    public String appIcon;

    @SerializedName("app_install")
    public String appInstall;

    @SerializedName("app_like")
    public String appLike;

    @SerializedName("app_name")
    public String appName;

    @SerializedName("app_pkg_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String appPkgInfo;

    @SerializedName("app_raw_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String appRawData;

    @SerializedName("async_similar_ad_count")
    public int asyncSimilarAdCount;

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("avatar_user")
    @JsonAdapter(JsonToStringAdapter.class)
    public String avatarUser;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("click_track_url_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String clickTrackUrlList;

    @SerializedName("cloud_game_open_url")
    public final String cloudGameOpenUrl;

    @SerializedName("cloud_game_scene")
    public final int cloudGameScene;

    @SerializedName("comment_extra")
    public String commentExtra;

    @SerializedName("comment_list")
    public List<String> commentList;

    @SerializedName("consult_url")
    public String consultUrl;

    @SerializedName("convert_pop_texts")
    public List<String> convertPopTexts;

    @SerializedName("convert_popup_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String convertPopupInfo;

    @SerializedName("convert_willingness_type")
    public final int convertWillingnessType;

    @SerializedName("coupon_token")
    public String couponToken;

    @SerializedName("creative_id")
    public Long creativeId;

    @SerializedName("customer_id")
    public Long customerId;

    @SerializedName("disable_show_ad_link")
    public boolean disableAdLink;

    @SerializedName("disable_auto_track_click")
    public boolean disableAutoTrackClick;

    @SerializedName("disable_follow_to_click")
    public int disableFollowToClick;

    @SerializedName("disable_mapping")
    public final boolean disableMapping;

    @SerializedName("disable_authorpage_button")
    public boolean disableUserprofileAdLabel;

    @SerializedName("display_type")
    public Long displayType;

    @SerializedName("douplus_type")
    public int douPlusType;

    @SerializedName("download_url")
    public String downloadUrl;

    @SerializedName("ecp_red_pack")
    public String ecpRedPack;

    @SerializedName("effective_play_time")
    public Float effectivePlayTime;

    @SerializedName("effective_play_track_url_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String effectivePlayTrackUrlList;

    @SerializedName("enable_title_click")
    public int enableDescClick;

    @SerializedName("enable_filter_same_video")
    public boolean enableFilterSameVideo;

    @SerializedName("enable_native_ad_comment_sort")
    public boolean enableNativeAdCommentSort;

    @SerializedName("enable_similar_ad")
    public boolean enableSimilarAd;

    @SerializedName("enter_from_merge")
    public String enterFromMerge;

    @SerializedName("event_tracking_info")
    public final String eventTrackingInfo;

    @SerializedName("external_action")
    public int externalAction;

    @SerializedName("extra_effective_play_action")
    public int extraEffectivePlayAction;

    @SerializedName("get_ad_status")
    public int getAdStatus;

    @SerializedName("get_ad_time")
    public int getAdTime;

    @SerializedName("group_id")
    public Long groupId;

    @SerializedName("group_type")
    public int groupType;

    @SerializedName("head_enter_room")
    public boolean headEnterRoom;

    @SerializedName("hide_if_exists")
    public int hideIfExists;

    @SerializedName("hide_web_button")
    public boolean hideWebButton;

    @SerializedName("image_ad_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String imageAdData;

    @SerializedName("image_mode")
    public int imageMode;

    @SerializedName("inspire_drainage_ad")
    @JsonAdapter(JsonToStringAdapter.class)
    public String inspireDrainageAd;

    @SerializedName("inspire_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String inspireInfo;

    @SerializedName("instance_phone_id")
    public long instancePhoneId;

    @SerializedName("interaction_seconds")
    public int interactionSeconds;

    @SerializedName("intercept_flag")
    public int interceptFlag;

    @SerializedName("interesting_play")
    @JsonAdapter(JsonToStringAdapter.class)
    public String interestingPlay;

    @SerializedName("is_ad_coin")
    public boolean isAdxCoinLiveAd;

    @SerializedName("is_aigc")
    public int isAigc;

    @SerializedName("is_dsp")
    public boolean isDsp;

    @SerializedName("is_no_close_ecom_wechat")
    public final int isNoCloseEcomWechat;

    @SerializedName("is_preview")
    public boolean isPreview;

    @SerializedName("label")
    public String label;

    @SerializedName("landing_page_open_url")
    public String landingPageOpenUrl;

    @SerializedName("learn_more_bg_color")
    public String learnMoreBgColor;

    @SerializedName("live_action_extra")
    public String liveActionExtra;

    @SerializedName("live_activity_extra")
    public String liveActivityExtra;

    @SerializedName("live_ad_type")
    public int liveAdType;

    @SerializedName("live_room")
    public int liveRoom;

    @SerializedName("lynx_components")
    @JsonAdapter(JsonToStringAdapter.class)
    public String mAdLynxContainerModel;

    @SerializedName("ad_qpons")
    @JsonAdapter(JsonToStringAdapter.class)
    public String mAdQpons;

    @SerializedName("download_mode")
    public int mDownloadMode;

    @SerializedName("auto_open")
    public int mLinkMode;

    @SerializedName("match_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String matchInfo;

    @SerializedName("mp_url")
    public String microAppUrl;

    @SerializedName("native_site_ad_info")
    public String nativeSiteAdInfo;

    @SerializedName("native_site_config")
    @JsonAdapter(JsonToStringAdapter.class)
    public String nativeSiteConfig;

    @SerializedName("new_filter_words")
    @JsonAdapter(JsonToStringAdapter.class)
    public String newFilterWords;

    @SerializedName("open_id")
    public final String openId;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("open_urls")
    @JsonAdapter(JsonToStringAdapter.class)
    public String openUrls;

    @SerializedName("original_system_origin")
    public int originalSystemOrigin;

    @SerializedName("package")
    public String packageName;

    @SerializedName("phone_key")
    public String phoneKey;

    @SerializedName("pkg_infos")
    @JsonAdapter(JsonToStringAdapter.class)
    public String pkgInfos;

    @SerializedName("playover_track_url_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String playOverTrackUrlList;

    @SerializedName("play_track_url_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String playTrackUrlList;

    @SerializedName("playable_landpage_config")
    @JsonAdapter(JsonToStringAdapter.class)
    public String playableLandPageConfig;

    @SerializedName("preload_web")
    public int preloadWeb;

    @SerializedName("pricing_type")
    public int pricingType;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("profile_with_im")
    public int profileWithIM;

    @SerializedName("profile_with_inapp_popup")
    public final boolean profileWithInAppPopup;

    @SerializedName("profile_with_webview")
    public int profileWithWebview;

    @SerializedName("quick_app_url")
    public String quickAppUrl;

    @SerializedName("real_user_profile_ad_type")
    public int realUserProfileAdType;

    @SerializedName("recommend_extra")
    public String recommendExtra;

    @SerializedName("report_enable")
    public boolean reportEnable;

    @SerializedName("risk_infos")
    @JsonAdapter(JsonToStringAdapter.class)
    public String riskInfos;

    @SerializedName("schema_name")
    public String schemaName;

    @SerializedName("sdk_abtest_params")
    @JsonAdapter(JsonToStringAdapter.class)
    public String sdkAbtestParams;

    @SerializedName("search_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String searchAdData;

    @SerializedName("search_after_pushing_anim")
    public int searchAfterPushingAnim;

    @SerializedName("search_after_pushing_enable")
    public int searchAfterPushingEnable;

    @SerializedName("search_after_pushing_scene")
    public int searchAfterPushingScene;

    @SerializedName("search_words_sug_seconds")
    public int searchWordsSugSeconds;

    @SerializedName("sec_dou_plus_buyer_id")
    public String secDouPlusBuyerId;

    @SerializedName("sec_renqibao_buyer_id")
    public String secRenQiBaoBuyerId;

    @SerializedName("shake_style_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String shakeStyleInfo;

    @SerializedName("show_ad_after_interaction")
    public boolean showAdAfterInteraction;

    @SerializedName("show_mask_recycle")
    public boolean showMaskRecycle;

    @SerializedName("show_mask_times")
    public int showMaskTimes;

    @SerializedName("show_outflow_mask_times")
    public int showOutflowMaskTimes;

    @SerializedName("similar_extra")
    public String similarExtra;

    @SerializedName("site_id")
    public String siteId;

    @SerializedName("source")
    public String source;

    @SerializedName("splash_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String splashInfo;

    @SerializedName("stock_type")
    public int stock_type;

    @SerializedName("system_origin")
    public int systemOrigin;

    @SerializedName("tab_ad_type")
    public int tabAdType;

    @SerializedName("tips_type")
    public int tipsType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("track_url_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String trackUrlList;

    @SerializedName("twist_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String twistInfo;

    @SerializedName("type")
    public String type;

    @SerializedName("use_goods_detail")
    public boolean useGoodsDetail;

    @SerializedName("use_new_style_guide")
    public final boolean useNewStyleGuide;

    @SerializedName("use_open_url")
    public boolean useOpenUrl;

    @SerializedName("use_ordinary_web")
    public boolean useOrdinaryWeb;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("video_transpose")
    public Long videoTranspose;

    @SerializedName("wc_miniapp_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String wcMiniAppInfo;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_type")
    public int webType;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("webview_type")
    public int webviewType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.avatarUser);
        parcel.writeString(this.aggParams);
        parcel.writeInt(this.asyncSimilarAdCount);
        parcel.writeInt(this.adFeedbackPanelStyle);
        parcel.writeString(this.adFeedbackTags);
        parcel.writeString(this.adFeedbackCategoryTags);
        parcel.writeString(this.newFilterWords);
        parcel.writeString(this.similarExtra);
        parcel.writeString(this.aigcLabel);
        parcel.writeString(this.aigcTag);
        parcel.writeInt(this.isAigc);
        parcel.writeString(this.convertPopupInfo);
        parcel.writeInt(this.liveAdType);
        parcel.writeInt(this.imageMode);
        parcel.writeInt(this.stock_type);
        parcel.writeInt(this.anchorClickEventType);
        parcel.writeString(this.imageAdData);
        parcel.writeInt(this.pricingType);
        parcel.writeInt(this.tabAdType);
        parcel.writeInt(this.disableFollowToClick);
        parcel.writeString(this.secDouPlusBuyerId);
        parcel.writeInt(this.profileWithWebview);
        parcel.writeInt(this.realUserProfileAdType);
        parcel.writeByte(this.enableNativeAdCommentSort ? (byte) 1 : (byte) 0);
        parcel.writeString(this.interestingPlay);
        parcel.writeStringList(this.commentList);
        parcel.writeString(this.shakeStyleInfo);
        parcel.writeByte(this.useOpenUrl ? (byte) 1 : (byte) 0);
        parcel.writeString(this.twistInfo);
        parcel.writeByte(this.isAdxCoinLiveAd ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adxCoinCoolSec);
        parcel.writeInt(this.searchWordsSugSeconds);
        parcel.writeString(this.mAdQpons);
        parcel.writeString(this.riskInfos);
        parcel.writeString(this.liveActivityExtra);
        parcel.writeString(this.adEcomLiveParams);
        parcel.writeInt(this.webviewType);
        parcel.writeInt(this.adSwitchStatus);
        parcel.writeString(this.inspireInfo);
        parcel.writeInt(this.externalAction);
        parcel.writeString(this.appIcon);
        parcel.writeString(this.packageName);
        parcel.writeString(this.appName);
        parcel.writeString(this.downloadUrl);
        parcel.writeInt(this.hideIfExists);
        parcel.writeString(this.appPkgInfo);
        parcel.writeString(this.appLike);
        parcel.writeString(this.appInstall);
        parcel.writeString(this.appCategory);
        parcel.writeInt(this.showOutflowMaskTimes);
        parcel.writeInt(this.showMaskTimes);
        parcel.writeByte(this.showMaskRecycle ? (byte) 1 : (byte) 0);
        parcel.writeString(this.type);
        if (this.displayType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.displayType.longValue());
        }
        parcel.writeString(this.openUrl);
        parcel.writeString(this.openUrls);
        parcel.writeByte(this.enableSimilarAd ? (byte) 1 : (byte) 0);
        parcel.writeString(this.landingPageOpenUrl);
        parcel.writeString(this.microAppUrl);
        parcel.writeString(this.playTrackUrlList);
        parcel.writeString(this.playOverTrackUrlList);
        if (this.effectivePlayTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.effectivePlayTime.floatValue());
        }
        parcel.writeString(this.effectivePlayTrackUrlList);
        if (this.videoTranspose == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.videoTranspose.longValue());
        }
        parcel.writeByte(this.isDsp ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.systemOrigin);
        parcel.writeInt(this.douPlusType);
        if (this.groupId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.groupId.longValue());
        }
        parcel.writeInt(this.groupType);
        parcel.writeByte(this.allowDspAutoJump ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableUserprofileAdLabel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showAdAfterInteraction ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.interactionSeconds);
        parcel.writeString(this.schemaName);
        parcel.writeInt(this.tipsType);
        parcel.writeInt(this.preloadWeb);
        parcel.writeByte(this.disableAutoTrackClick ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableAdLink ? (byte) 1 : (byte) 0);
        parcel.writeString(this.phoneKey);
        parcel.writeLong(this.instancePhoneId);
        parcel.writeString(this.nativeSiteConfig);
        parcel.writeString(this.nativeSiteAdInfo);
        parcel.writeString(this.siteId);
        parcel.writeString(this.consultUrl);
        parcel.writeString(this.splashInfo);
        parcel.writeByte(this.useOrdinaryWeb ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mLinkMode);
        parcel.writeInt(this.extraEffectivePlayAction);
        parcel.writeString(this.quickAppUrl);
        parcel.writeByte(this.enableFilterSameVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commentExtra);
        parcel.writeInt(this.mDownloadMode);
        parcel.writeInt(this.webType);
        parcel.writeString(this.adDislikeModel);
        parcel.writeString(this.playableLandPageConfig);
        parcel.writeString(this.ads4Ads);
        parcel.writeByte(this.headEnterRoom ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.getAdTime);
        parcel.writeInt(this.getAdStatus);
        parcel.writeString(this.recommendExtra);
        parcel.writeString(this.pkgInfos);
        parcel.writeString(this.appRawData);
        parcel.writeInt(this.liveRoom);
        parcel.writeString(this.enterFromMerge);
        parcel.writeByte(this.hideWebButton ? (byte) 1 : (byte) 0);
        parcel.writeString(this.appData);
        parcel.writeString(this.liveActionExtra);
        parcel.writeString(this.actionExtra);
        parcel.writeString(this.inspireDrainageAd);
        parcel.writeString(this.secRenQiBaoBuyerId);
        parcel.writeString(this.ecpRedPack);
        parcel.writeString(this.matchInfo);
        if (this.adId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.adId.longValue());
        }
        if (this.creativeId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.creativeId.longValue());
        }
        parcel.writeString(this.source);
        parcel.writeString(this.title);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.webTitle);
        parcel.writeString(this.trackUrlList);
        parcel.writeString(this.clickTrackUrlList);
        parcel.writeByte(this.isPreview ? (byte) 1 : (byte) 0);
        parcel.writeString(this.videoId);
        parcel.writeByte(this.reportEnable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adSourceType);
        parcel.writeString(this.couponToken);
        if (this.customerId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.customerId.longValue());
        }
        parcel.writeInt(this.searchAfterPushingEnable);
        parcel.writeInt(this.searchAfterPushingScene);
        parcel.writeInt(this.searchAfterPushingAnim);
        parcel.writeString(this.avatarUrl);
        parcel.writeString(this.wcMiniAppInfo);
        parcel.writeString(this.buttonText);
        parcel.writeInt(this.originalSystemOrigin);
        parcel.writeString(this.learnMoreBgColor);
        parcel.writeInt(this.profileWithIM);
        parcel.writeByte(this.useGoodsDetail ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mAdLynxContainerModel);
        parcel.writeInt(this.enableDescClick);
        parcel.writeInt(this.adStyleType);
        parcel.writeString(this.sdkAbtestParams);
        parcel.writeString(this.label);
        parcel.writeInt(this.interceptFlag);
        parcel.writeString(this.adCoinTask);
        parcel.writeString(this.adHintData);
        parcel.writeParcelable(this.adActivityInfo, i);
        parcel.writeString(this.searchAdData);
        parcel.writeByte(this.profileWithInAppPopup ? (byte) 1 : (byte) 0);
        parcel.writeString(this.productId);
        parcel.writeInt(this.convertWillingnessType);
        parcel.writeStringList(this.convertPopTexts);
        parcel.writeByte(this.disableMapping ? (byte) 1 : (byte) 0);
        parcel.writeString(this.openId);
        parcel.writeString(this.cloudGameOpenUrl);
        parcel.writeInt(this.cloudGameScene);
        parcel.writeString(this.adTag);
        parcel.writeInt(this.isNoCloseEcomWechat);
        parcel.writeString(this.eventTrackingInfo);
        parcel.writeByte(this.useNewStyleGuide ? (byte) 1 : (byte) 0);
    }

    public final String getActionExtra() {
        return this.actionExtra;
    }

    public final AdActivityInfo getAdActivityInfo() {
        return this.adActivityInfo;
    }

    public final String getAdCoinTask() {
        return this.adCoinTask;
    }

    public final String getAdDislikeModel() {
        return this.adDislikeModel;
    }

    public final String getAdEcomLiveParams() {
        return this.adEcomLiveParams;
    }

    public final String getAdFeedbackCategoryTags() {
        return this.adFeedbackCategoryTags;
    }

    public final int getAdFeedbackPanelStyle() {
        return this.adFeedbackPanelStyle;
    }

    public final String getAdFeedbackTags() {
        return this.adFeedbackTags;
    }

    public final String getAdHintData() {
        return this.adHintData;
    }

    public final Long getAdId() {
        return this.adId;
    }

    public final int getAdSourceType() {
        return this.adSourceType;
    }

    public final int getAdStyleType() {
        return this.adStyleType;
    }

    public final int getAdSwitchStatus() {
        return this.adSwitchStatus;
    }

    public final String getAdTag() {
        return this.adTag;
    }

    public final String getAds4Ads() {
        return this.ads4Ads;
    }

    public final int getAdxCoinCoolSec() {
        return this.adxCoinCoolSec;
    }

    public final String getAggParams() {
        return this.aggParams;
    }

    public final String getAigcLabel() {
        return this.aigcLabel;
    }

    public final String getAigcTag() {
        return this.aigcTag;
    }

    public final boolean getAllowDspAutoJump() {
        return this.allowDspAutoJump;
    }

    public final int getAnchorClickEventType() {
        return this.anchorClickEventType;
    }

    public final String getAppCategory() {
        return this.appCategory;
    }

    public final String getAppData() {
        return this.appData;
    }

    public final String getAppIcon() {
        return this.appIcon;
    }

    public final String getAppInstall() {
        return this.appInstall;
    }

    public final String getAppLike() {
        return this.appLike;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppPkgInfo() {
        return this.appPkgInfo;
    }

    public final String getAppRawData() {
        return this.appRawData;
    }

    public final int getAsyncSimilarAdCount() {
        return this.asyncSimilarAdCount;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getAvatarUser() {
        return this.avatarUser;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final String getCloudGameOpenUrl() {
        return this.cloudGameOpenUrl;
    }

    public final int getCloudGameScene() {
        return this.cloudGameScene;
    }

    public final String getCommentExtra() {
        return this.commentExtra;
    }

    public final List<String> getCommentList() {
        return this.commentList;
    }

    public final String getConsultUrl() {
        return this.consultUrl;
    }

    public final List<String> getConvertPopTexts() {
        return this.convertPopTexts;
    }

    public final String getConvertPopupInfo() {
        return this.convertPopupInfo;
    }

    public final int getConvertWillingnessType() {
        return this.convertWillingnessType;
    }

    public final String getCouponToken() {
        return this.couponToken;
    }

    public final Long getCreativeId() {
        return this.creativeId;
    }

    public final Long getCustomerId() {
        return this.customerId;
    }

    public final boolean getDisableAdLink() {
        return this.disableAdLink;
    }

    public final boolean getDisableAutoTrackClick() {
        return this.disableAutoTrackClick;
    }

    public final int getDisableFollowToClick() {
        return this.disableFollowToClick;
    }

    public final boolean getDisableMapping() {
        return this.disableMapping;
    }

    public final boolean getDisableUserprofileAdLabel() {
        return this.disableUserprofileAdLabel;
    }

    public final Long getDisplayType() {
        return this.displayType;
    }

    public final int getDouPlusType() {
        return this.douPlusType;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getEcpRedPack() {
        return this.ecpRedPack;
    }

    public final Float getEffectivePlayTime() {
        return this.effectivePlayTime;
    }

    public final String getEffectivePlayTrackUrlList() {
        return this.effectivePlayTrackUrlList;
    }

    public final int getEnableDescClick() {
        return this.enableDescClick;
    }

    public final boolean getEnableFilterSameVideo() {
        return this.enableFilterSameVideo;
    }

    public final boolean getEnableNativeAdCommentSort() {
        return this.enableNativeAdCommentSort;
    }

    public final boolean getEnableSimilarAd() {
        return this.enableSimilarAd;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEventTrackingInfo() {
        return this.eventTrackingInfo;
    }

    public final int getExternalAction() {
        return this.externalAction;
    }

    public final int getExtraEffectivePlayAction() {
        return this.extraEffectivePlayAction;
    }

    public final int getGetAdStatus() {
        return this.getAdStatus;
    }

    public final int getGetAdTime() {
        return this.getAdTime;
    }

    public final Long getGroupId() {
        return this.groupId;
    }

    public final int getGroupType() {
        return this.groupType;
    }

    public final boolean getHeadEnterRoom() {
        return this.headEnterRoom;
    }

    public final int getHideIfExists() {
        return this.hideIfExists;
    }

    public final boolean getHideWebButton() {
        return this.hideWebButton;
    }

    public final String getImageAdData() {
        return this.imageAdData;
    }

    public final int getImageMode() {
        return this.imageMode;
    }

    public final String getInspireDrainageAd() {
        return this.inspireDrainageAd;
    }

    public final String getInspireInfo() {
        return this.inspireInfo;
    }

    public final long getInstancePhoneId() {
        return this.instancePhoneId;
    }

    public final int getInteractionSeconds() {
        return this.interactionSeconds;
    }

    public final int getInterceptFlag() {
        return this.interceptFlag;
    }

    public final String getInterestingPlay() {
        return this.interestingPlay;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLandingPageOpenUrl() {
        return this.landingPageOpenUrl;
    }

    public final String getLearnMoreBgColor() {
        return this.learnMoreBgColor;
    }

    public final String getLiveActionExtra() {
        return this.liveActionExtra;
    }

    public final String getLiveActivityExtra() {
        return this.liveActivityExtra;
    }

    public final int getLiveAdType() {
        return this.liveAdType;
    }

    public final int getLiveRoom() {
        return this.liveRoom;
    }

    public final String getMAdLynxContainerModel() {
        return this.mAdLynxContainerModel;
    }

    public final String getMAdQpons() {
        return this.mAdQpons;
    }

    public final int getMDownloadMode() {
        return this.mDownloadMode;
    }

    public final int getMLinkMode() {
        return this.mLinkMode;
    }

    public final String getMatchInfo() {
        return this.matchInfo;
    }

    public final String getMicroAppUrl() {
        return this.microAppUrl;
    }

    public final String getNativeSiteAdInfo() {
        return this.nativeSiteAdInfo;
    }

    public final String getNativeSiteConfig() {
        return this.nativeSiteConfig;
    }

    public final String getNewFilterWords() {
        return this.newFilterWords;
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getOpenUrls() {
        return this.openUrls;
    }

    public final int getOriginalSystemOrigin() {
        return this.originalSystemOrigin;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPhoneKey() {
        return this.phoneKey;
    }

    public final String getPkgInfos() {
        return this.pkgInfos;
    }

    public final String getPlayOverTrackUrlList() {
        return this.playOverTrackUrlList;
    }

    public final String getPlayTrackUrlList() {
        return this.playTrackUrlList;
    }

    public final String getPlayableLandPageConfig() {
        return this.playableLandPageConfig;
    }

    public final int getPreloadWeb() {
        return this.preloadWeb;
    }

    public final int getPricingType() {
        return this.pricingType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getProfileWithIM() {
        return this.profileWithIM;
    }

    public final boolean getProfileWithInAppPopup() {
        return this.profileWithInAppPopup;
    }

    public final int getProfileWithWebview() {
        return this.profileWithWebview;
    }

    public final String getQuickAppUrl() {
        return this.quickAppUrl;
    }

    public final int getRealUserProfileAdType() {
        return this.realUserProfileAdType;
    }

    public final String getRecommendExtra() {
        return this.recommendExtra;
    }

    public final boolean getReportEnable() {
        return this.reportEnable;
    }

    public final String getRiskInfos() {
        return this.riskInfos;
    }

    public final String getSchemaName() {
        return this.schemaName;
    }

    public final String getSdkAbtestParams() {
        return this.sdkAbtestParams;
    }

    public final String getSearchAdData() {
        return this.searchAdData;
    }

    public final int getSearchAfterPushingAnim() {
        return this.searchAfterPushingAnim;
    }

    public final int getSearchAfterPushingEnable() {
        return this.searchAfterPushingEnable;
    }

    public final int getSearchAfterPushingScene() {
        return this.searchAfterPushingScene;
    }

    public final int getSearchWordsSugSeconds() {
        return this.searchWordsSugSeconds;
    }

    public final String getSecDouPlusBuyerId() {
        return this.secDouPlusBuyerId;
    }

    public final String getSecRenQiBaoBuyerId() {
        return this.secRenQiBaoBuyerId;
    }

    public final String getShakeStyleInfo() {
        return this.shakeStyleInfo;
    }

    public final boolean getShowAdAfterInteraction() {
        return this.showAdAfterInteraction;
    }

    public final boolean getShowMaskRecycle() {
        return this.showMaskRecycle;
    }

    public final int getShowMaskTimes() {
        return this.showMaskTimes;
    }

    public final int getShowOutflowMaskTimes() {
        return this.showOutflowMaskTimes;
    }

    public final String getSimilarExtra() {
        return this.similarExtra;
    }

    public final String getSiteId() {
        return this.siteId;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSplashInfo() {
        return this.splashInfo;
    }

    public final int getStock_type() {
        return this.stock_type;
    }

    public final int getSystemOrigin() {
        return this.systemOrigin;
    }

    public final int getTabAdType() {
        return this.tabAdType;
    }

    public final int getTipsType() {
        return this.tipsType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackUrlList() {
        return this.trackUrlList;
    }

    public final String getTwistInfo() {
        return this.twistInfo;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean getUseGoodsDetail() {
        return this.useGoodsDetail;
    }

    public final boolean getUseNewStyleGuide() {
        return this.useNewStyleGuide;
    }

    public final boolean getUseOpenUrl() {
        return this.useOpenUrl;
    }

    public final boolean getUseOrdinaryWeb() {
        return this.useOrdinaryWeb;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Long getVideoTranspose() {
        return this.videoTranspose;
    }

    public final String getWcMiniAppInfo() {
        return this.wcMiniAppInfo;
    }

    public final String getWebTitle() {
        return this.webTitle;
    }

    public final int getWebType() {
        return this.webType;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final int getWebviewType() {
        return this.webviewType;
    }

    public final boolean isAdxCoinLiveAd() {
        return this.isAdxCoinLiveAd;
    }

    public final int isAigc() {
        return this.isAigc;
    }

    public final boolean isDsp() {
        return this.isDsp;
    }

    public final int isNoCloseEcomWechat() {
        return this.isNoCloseEcomWechat;
    }

    public final boolean isPreview() {
        return this.isPreview;
    }

    public AdData() {
        this.appName = "";
        this.appInstall = "";
        this.enableFilterSameVideo = true;
        this.originalSystemOrigin = -1;
    }

    public final void setActionExtra(String str) {
        this.actionExtra = str;
    }

    public final void setAdActivityInfo(AdActivityInfo adActivityInfo) {
        this.adActivityInfo = adActivityInfo;
    }

    public final void setAdCoinTask(String str) {
        this.adCoinTask = str;
    }

    public final void setAdDislikeModel(String str) {
        this.adDislikeModel = str;
    }

    public final void setAdEcomLiveParams(String str) {
        this.adEcomLiveParams = str;
    }

    public final void setAdFeedbackCategoryTags(String str) {
        this.adFeedbackCategoryTags = str;
    }

    public final void setAdFeedbackPanelStyle(int i) {
        this.adFeedbackPanelStyle = i;
    }

    public final void setAdFeedbackTags(String str) {
        this.adFeedbackTags = str;
    }

    public final void setAdHintData(String str) {
        this.adHintData = str;
    }

    public final void setAdId(Long l) {
        this.adId = l;
    }

    public final void setAdSourceType(int i) {
        this.adSourceType = i;
    }

    public final void setAdStyleType(int i) {
        this.adStyleType = i;
    }

    public final void setAdSwitchStatus(int i) {
        this.adSwitchStatus = i;
    }

    public final void setAds4Ads(String str) {
        this.ads4Ads = str;
    }

    public final void setAdxCoinCoolSec(int i) {
        this.adxCoinCoolSec = i;
    }

    public final void setAdxCoinLiveAd(boolean z) {
        this.isAdxCoinLiveAd = z;
    }

    public final void setAggParams(String str) {
        this.aggParams = str;
    }

    public final void setAigc(int i) {
        this.isAigc = i;
    }

    public final void setAigcLabel(String str) {
        this.aigcLabel = str;
    }

    public final void setAigcTag(String str) {
        this.aigcTag = str;
    }

    public final void setAllowDspAutoJump(boolean z) {
        this.allowDspAutoJump = z;
    }

    public final void setAnchorClickEventType(int i) {
        this.anchorClickEventType = i;
    }

    public final void setAppCategory(String str) {
        this.appCategory = str;
    }

    public final void setAppData(String str) {
        this.appData = str;
    }

    public final void setAppIcon(String str) {
        this.appIcon = str;
    }

    public final void setAppInstall(String str) {
        this.appInstall = str;
    }

    public final void setAppLike(String str) {
        this.appLike = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppPkgInfo(String str) {
        this.appPkgInfo = str;
    }

    public final void setAppRawData(String str) {
        this.appRawData = str;
    }

    public final void setAsyncSimilarAdCount(int i) {
        this.asyncSimilarAdCount = i;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setAvatarUser(String str) {
        this.avatarUser = str;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setClickTrackUrlList(String str) {
        this.clickTrackUrlList = str;
    }

    public final void setCommentExtra(String str) {
        this.commentExtra = str;
    }

    public final void setCommentList(List<String> list) {
        this.commentList = list;
    }

    public final void setConsultUrl(String str) {
        this.consultUrl = str;
    }

    public final void setConvertPopTexts(List<String> list) {
        this.convertPopTexts = list;
    }

    public final void setConvertPopupInfo(String str) {
        this.convertPopupInfo = str;
    }

    public final void setCouponToken(String str) {
        this.couponToken = str;
    }

    public final void setCreativeId(Long l) {
        this.creativeId = l;
    }

    public final void setCustomerId(Long l) {
        this.customerId = l;
    }

    public final void setDisableAdLink(boolean z) {
        this.disableAdLink = z;
    }

    public final void setDisableAutoTrackClick(boolean z) {
        this.disableAutoTrackClick = z;
    }

    public final void setDisableFollowToClick(int i) {
        this.disableFollowToClick = i;
    }

    public final void setDisableUserprofileAdLabel(boolean z) {
        this.disableUserprofileAdLabel = z;
    }

    public final void setDisplayType(Long l) {
        this.displayType = l;
    }

    public final void setDouPlusType(int i) {
        this.douPlusType = i;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setDsp(boolean z) {
        this.isDsp = z;
    }

    public final void setEcpRedPack(String str) {
        this.ecpRedPack = str;
    }

    public final void setEffectivePlayTime(Float f) {
        this.effectivePlayTime = f;
    }

    public final void setEffectivePlayTrackUrlList(String str) {
        this.effectivePlayTrackUrlList = str;
    }

    public final void setEnableDescClick(int i) {
        this.enableDescClick = i;
    }

    public final void setEnableFilterSameVideo(boolean z) {
        this.enableFilterSameVideo = z;
    }

    public final void setEnableNativeAdCommentSort(boolean z) {
        this.enableNativeAdCommentSort = z;
    }

    public final void setEnableSimilarAd(boolean z) {
        this.enableSimilarAd = z;
    }

    public final void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public final void setExternalAction(int i) {
        this.externalAction = i;
    }

    public final void setExtraEffectivePlayAction(int i) {
        this.extraEffectivePlayAction = i;
    }

    public final void setGetAdStatus(int i) {
        this.getAdStatus = i;
    }

    public final void setGetAdTime(int i) {
        this.getAdTime = i;
    }

    public final void setGroupId(Long l) {
        this.groupId = l;
    }

    public final void setGroupType(int i) {
        this.groupType = i;
    }

    public final void setHeadEnterRoom(boolean z) {
        this.headEnterRoom = z;
    }

    public final void setHideIfExists(int i) {
        this.hideIfExists = i;
    }

    public final void setHideWebButton(boolean z) {
        this.hideWebButton = z;
    }

    public final void setImageAdData(String str) {
        this.imageAdData = str;
    }

    public final void setImageMode(int i) {
        this.imageMode = i;
    }

    public final void setInspireDrainageAd(String str) {
        this.inspireDrainageAd = str;
    }

    public final void setInspireInfo(String str) {
        this.inspireInfo = str;
    }

    public final void setInstancePhoneId(long j) {
        this.instancePhoneId = j;
    }

    public final void setInteractionSeconds(int i) {
        this.interactionSeconds = i;
    }

    public final void setInterceptFlag(int i) {
        this.interceptFlag = i;
    }

    public final void setInterestingPlay(String str) {
        this.interestingPlay = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLandingPageOpenUrl(String str) {
        this.landingPageOpenUrl = str;
    }

    public final void setLearnMoreBgColor(String str) {
        this.learnMoreBgColor = str;
    }

    public final void setLiveActionExtra(String str) {
        this.liveActionExtra = str;
    }

    public final void setLiveActivityExtra(String str) {
        this.liveActivityExtra = str;
    }

    public final void setLiveAdType(int i) {
        this.liveAdType = i;
    }

    public final void setLiveRoom(int i) {
        this.liveRoom = i;
    }

    public final void setMAdLynxContainerModel(String str) {
        this.mAdLynxContainerModel = str;
    }

    public final void setMAdQpons(String str) {
        this.mAdQpons = str;
    }

    public final void setMDownloadMode(int i) {
        this.mDownloadMode = i;
    }

    public final void setMLinkMode(int i) {
        this.mLinkMode = i;
    }

    public final void setMatchInfo(String str) {
        this.matchInfo = str;
    }

    public final void setMicroAppUrl(String str) {
        this.microAppUrl = str;
    }

    public final void setNativeSiteAdInfo(String str) {
        this.nativeSiteAdInfo = str;
    }

    public final void setNativeSiteConfig(String str) {
        this.nativeSiteConfig = str;
    }

    public final void setNewFilterWords(String str) {
        this.newFilterWords = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setOpenUrls(String str) {
        this.openUrls = str;
    }

    public final void setOriginalSystemOrigin(int i) {
        this.originalSystemOrigin = i;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPhoneKey(String str) {
        this.phoneKey = str;
    }

    public final void setPkgInfos(String str) {
        this.pkgInfos = str;
    }

    public final void setPlayOverTrackUrlList(String str) {
        this.playOverTrackUrlList = str;
    }

    public final void setPlayTrackUrlList(String str) {
        this.playTrackUrlList = str;
    }

    public final void setPlayableLandPageConfig(String str) {
        this.playableLandPageConfig = str;
    }

    public final void setPreloadWeb(int i) {
        this.preloadWeb = i;
    }

    public final void setPreview(boolean z) {
        this.isPreview = z;
    }

    public final void setPricingType(int i) {
        this.pricingType = i;
    }

    public final void setProfileWithIM(int i) {
        this.profileWithIM = i;
    }

    public final void setProfileWithWebview(int i) {
        this.profileWithWebview = i;
    }

    public final void setQuickAppUrl(String str) {
        this.quickAppUrl = str;
    }

    public final void setRealUserProfileAdType(int i) {
        this.realUserProfileAdType = i;
    }

    public final void setRecommendExtra(String str) {
        this.recommendExtra = str;
    }

    public final void setReportEnable(boolean z) {
        this.reportEnable = z;
    }

    public final void setRiskInfos(String str) {
        this.riskInfos = str;
    }

    public final void setSchemaName(String str) {
        this.schemaName = str;
    }

    public final void setSdkAbtestParams(String str) {
        this.sdkAbtestParams = str;
    }

    public final void setSearchAfterPushingAnim(int i) {
        this.searchAfterPushingAnim = i;
    }

    public final void setSearchAfterPushingEnable(int i) {
        this.searchAfterPushingEnable = i;
    }

    public final void setSearchAfterPushingScene(int i) {
        this.searchAfterPushingScene = i;
    }

    public final void setSearchWordsSugSeconds(int i) {
        this.searchWordsSugSeconds = i;
    }

    public final void setSecDouPlusBuyerId(String str) {
        this.secDouPlusBuyerId = str;
    }

    public final void setSecRenQiBaoBuyerId(String str) {
        this.secRenQiBaoBuyerId = str;
    }

    public final void setShakeStyleInfo(String str) {
        this.shakeStyleInfo = str;
    }

    public final void setShowAdAfterInteraction(boolean z) {
        this.showAdAfterInteraction = z;
    }

    public final void setShowMaskRecycle(boolean z) {
        this.showMaskRecycle = z;
    }

    public final void setShowMaskTimes(int i) {
        this.showMaskTimes = i;
    }

    public final void setShowOutflowMaskTimes(int i) {
        this.showOutflowMaskTimes = i;
    }

    public final void setSimilarExtra(String str) {
        this.similarExtra = str;
    }

    public final void setSiteId(String str) {
        this.siteId = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setSplashInfo(String str) {
        this.splashInfo = str;
    }

    public final void setStock_type(int i) {
        this.stock_type = i;
    }

    public final void setSystemOrigin(int i) {
        this.systemOrigin = i;
    }

    public final void setTabAdType(int i) {
        this.tabAdType = i;
    }

    public final void setTipsType(int i) {
        this.tipsType = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTrackUrlList(String str) {
        this.trackUrlList = str;
    }

    public final void setTwistInfo(String str) {
        this.twistInfo = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUseGoodsDetail(boolean z) {
        this.useGoodsDetail = z;
    }

    public final void setUseOpenUrl(boolean z) {
        this.useOpenUrl = z;
    }

    public final void setUseOrdinaryWeb(boolean z) {
        this.useOrdinaryWeb = z;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoTranspose(Long l) {
        this.videoTranspose = l;
    }

    public final void setWebTitle(String str) {
        this.webTitle = str;
    }

    public final void setWebType(int i) {
        this.webType = i;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    public final void setWebviewType(int i) {
        this.webviewType = i;
    }

    public AdData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        this.appName = "";
        this.appInstall = "";
        this.enableFilterSameVideo = true;
        this.originalSystemOrigin = -1;
        this.avatarUser = parcel.readString();
        this.aggParams = parcel.readString();
        this.asyncSimilarAdCount = parcel.readInt();
        this.adFeedbackPanelStyle = parcel.readInt();
        this.adFeedbackTags = parcel.readString();
        this.adFeedbackCategoryTags = parcel.readString();
        this.newFilterWords = parcel.readString();
        this.similarExtra = parcel.readString();
        this.aigcLabel = parcel.readString();
        this.aigcTag = parcel.readString();
        this.isAigc = parcel.readInt();
        this.convertPopupInfo = parcel.readString();
        this.liveAdType = parcel.readInt();
        this.imageMode = parcel.readInt();
        this.stock_type = parcel.readInt();
        this.anchorClickEventType = parcel.readInt();
        this.imageAdData = parcel.readString();
        this.pricingType = parcel.readInt();
        this.tabAdType = parcel.readInt();
        this.disableFollowToClick = parcel.readInt();
        this.secDouPlusBuyerId = parcel.readString();
        this.profileWithWebview = parcel.readInt();
        this.realUserProfileAdType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableNativeAdCommentSort = z;
        this.interestingPlay = parcel.readString();
        this.commentList = parcel.createStringArrayList();
        this.shakeStyleInfo = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.useOpenUrl = z2;
        this.twistInfo = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isAdxCoinLiveAd = z3;
        this.adxCoinCoolSec = parcel.readInt();
        this.searchWordsSugSeconds = parcel.readInt();
        this.mAdQpons = parcel.readString();
        this.riskInfos = parcel.readString();
        this.liveActivityExtra = parcel.readString();
        this.adEcomLiveParams = parcel.readString();
        this.webviewType = parcel.readInt();
        this.adSwitchStatus = parcel.readInt();
        this.inspireInfo = parcel.readString();
        this.externalAction = parcel.readInt();
        this.appIcon = parcel.readString();
        this.packageName = parcel.readString();
        this.appName = parcel.readString();
        this.downloadUrl = parcel.readString();
        this.hideIfExists = parcel.readInt();
        this.appPkgInfo = parcel.readString();
        this.appLike = parcel.readString();
        this.appInstall = parcel.readString();
        this.appCategory = parcel.readString();
        this.showOutflowMaskTimes = parcel.readInt();
        this.showMaskTimes = parcel.readInt();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.showMaskRecycle = z4;
        this.type = parcel.readString();
        if (parcel.readByte() == 0) {
            this.displayType = null;
        } else {
            this.displayType = Long.valueOf(parcel.readLong());
        }
        this.openUrl = parcel.readString();
        this.openUrls = parcel.readString();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.enableSimilarAd = z5;
        this.landingPageOpenUrl = parcel.readString();
        this.microAppUrl = parcel.readString();
        this.playTrackUrlList = parcel.readString();
        this.playOverTrackUrlList = parcel.readString();
        if (parcel.readByte() == 0) {
            this.effectivePlayTime = null;
        } else {
            this.effectivePlayTime = Float.valueOf(parcel.readFloat());
        }
        this.effectivePlayTrackUrlList = parcel.readString();
        if (parcel.readByte() == 0) {
            this.videoTranspose = null;
        } else {
            this.videoTranspose = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isDsp = z6;
        this.systemOrigin = parcel.readInt();
        this.douPlusType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.groupId = null;
        } else {
            this.groupId = Long.valueOf(parcel.readLong());
        }
        this.groupType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.allowDspAutoJump = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.disableUserprofileAdLabel = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.showAdAfterInteraction = z9;
        this.interactionSeconds = parcel.readInt();
        this.schemaName = parcel.readString();
        this.tipsType = parcel.readInt();
        this.preloadWeb = parcel.readInt();
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.disableAutoTrackClick = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.disableAdLink = z11;
        this.phoneKey = parcel.readString();
        this.instancePhoneId = parcel.readLong();
        this.nativeSiteConfig = parcel.readString();
        this.nativeSiteAdInfo = parcel.readString();
        this.siteId = parcel.readString();
        this.consultUrl = parcel.readString();
        this.splashInfo = parcel.readString();
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.useOrdinaryWeb = z12;
        this.mLinkMode = parcel.readInt();
        this.extraEffectivePlayAction = parcel.readInt();
        this.quickAppUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.enableFilterSameVideo = z13;
        this.commentExtra = parcel.readString();
        this.mDownloadMode = parcel.readInt();
        this.webType = parcel.readInt();
        this.adDislikeModel = parcel.readString();
        this.playableLandPageConfig = parcel.readString();
        this.ads4Ads = parcel.readString();
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.headEnterRoom = z14;
        this.getAdTime = parcel.readInt();
        this.getAdStatus = parcel.readInt();
        this.recommendExtra = parcel.readString();
        this.pkgInfos = parcel.readString();
        this.appRawData = parcel.readString();
        this.liveRoom = parcel.readInt();
        this.enterFromMerge = parcel.readString();
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.hideWebButton = z15;
        this.appData = parcel.readString();
        this.liveActionExtra = parcel.readString();
        this.actionExtra = parcel.readString();
        this.inspireDrainageAd = parcel.readString();
        this.secRenQiBaoBuyerId = parcel.readString();
        this.ecpRedPack = parcel.readString();
        this.matchInfo = parcel.readString();
        if (parcel.readByte() == 0) {
            this.adId = null;
        } else {
            this.adId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.creativeId = null;
        } else {
            this.creativeId = Long.valueOf(parcel.readLong());
        }
        this.source = parcel.readString();
        this.title = parcel.readString();
        this.webUrl = parcel.readString();
        this.webTitle = parcel.readString();
        this.trackUrlList = parcel.readString();
        this.clickTrackUrlList = parcel.readString();
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.isPreview = z16;
        this.videoId = parcel.readString();
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.reportEnable = z17;
        this.adSourceType = parcel.readInt();
        this.couponToken = parcel.readString();
        if (parcel.readByte() == 0) {
            this.customerId = null;
        } else {
            this.customerId = Long.valueOf(parcel.readLong());
        }
        this.searchAfterPushingEnable = parcel.readInt();
        this.searchAfterPushingScene = parcel.readInt();
        this.searchAfterPushingAnim = parcel.readInt();
        this.avatarUrl = parcel.readString();
        this.wcMiniAppInfo = parcel.readString();
        this.buttonText = parcel.readString();
        this.originalSystemOrigin = parcel.readInt();
        this.learnMoreBgColor = parcel.readString();
        this.profileWithIM = parcel.readInt();
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.useGoodsDetail = z18;
        this.mAdLynxContainerModel = parcel.readString();
        this.enableDescClick = parcel.readInt();
        this.adStyleType = parcel.readInt();
        this.sdkAbtestParams = parcel.readString();
        this.label = parcel.readString();
        this.interceptFlag = parcel.readInt();
        this.adCoinTask = parcel.readString();
        this.adHintData = parcel.readString();
        this.adActivityInfo = (AdActivityInfo) parcel.readParcelable(AdActivityInfo.class.getClassLoader());
        this.searchAdData = parcel.readString();
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.profileWithInAppPopup = z19;
        this.productId = parcel.readString();
        this.convertWillingnessType = parcel.readInt();
        this.convertPopTexts = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        this.disableMapping = z20;
        this.openId = parcel.readString();
        this.cloudGameOpenUrl = parcel.readString();
        this.cloudGameScene = parcel.readInt();
        this.adTag = parcel.readString();
        this.isNoCloseEcomWechat = parcel.readInt();
        this.eventTrackingInfo = parcel.readString();
        this.useNewStyleGuide = parcel.readByte() != 0;
    }
}
