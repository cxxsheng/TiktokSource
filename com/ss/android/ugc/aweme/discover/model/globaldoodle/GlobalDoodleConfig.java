package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.AdPopConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.model.GradientBgData;
import com.ss.android.ugc.aweme.discover.mixfeed.model.RiskWarning;
import com.ss.android.ugc.aweme.discover.model.Feedback;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.PoiPopupCouponConfig;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchNilText;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import com.ss.ugc.aweme.FeedbackEntranceIntentInfo;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public class GlobalDoodleConfig implements Serializable {

    @SerializedName("ack")
    public Integer ack;

    @SerializedName("ad_info")
    public SearchAdInfo adInfo;

    @SerializedName("ad_pop_config")
    public AdPopConfig adPopConfig;

    @SerializedName("background_image")
    public BackgroundImage backgroundImage;

    @SerializedName("backtrace")
    public String backtrace;

    @SerializedName("cart_container")
    public CartContainer cartContainer;

    @SerializedName("cursor")
    public Integer cursor;

    @SerializedName("disable_drop_down_refresh")
    public int disableDropDownRefresh;

    @SerializedName("display_music_anchor")
    public int displayMusicAnchor;

    @SerializedName("double_column_button_style")
    public int doubleColumnButtonStyle;

    @SerializedName("easter_egg_animate")
    public SearchEasterEggAnimateConfig easterEggAnimateConfig;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("extra_server_client_params")
    public String extraServerClientParams;

    @SerializedName("feedback")
    public Feedback feedback;

    @SerializedName("feedback_config")
    public SearchClickLinkConfig feedbackConfig;

    @SerializedName("feedback_entrance_icon")
    public FeedbackEntranceIconStruct feedbackEntranceIcon;

    @SerializedName("feedback_entrance_show_tips_start_delay_ms")
    public long feedbackEntranceShowTipsStartDelay;

    @SerializedName("feedback_entrance_show_tips_type")
    public int feedbackEntranceShowTipsType;

    @SerializedName("feedback_entrance_subtitle")
    public String feedbackEntranceSubtitle;

    @SerializedName("feedback_entrance_title")
    public String feedbackEntranceTitle;

    @SerializedName("feedback_entrance_params")
    public Map<String, String> feedbackParams;

    @SerializedName("feelgood_msg")
    public FeelGoodInfo feelgoodInfo;

    @SerializedName("filter_delete_list")
    public List<String> filterDels;

    @SerializedName("filter_show_dot")
    public long filterEntranceShowDot;

    @SerializedName("filter_search_text")
    public List<PoiClassFilterOptionStruct> filterSearchText;

    @SerializedName("filter_settings")
    public List<PoiClassFilterOptionStruct> filterSettings;

    @SerializedName("floating_bg_color")
    public FloatingBgColor floatingBgColor;

    @SerializedName("full_screen_bg_image")
    public BackgroundImage fullScreenBgImage;

    @SerializedName("full_screen_bg_image_douyin_vs_v2")
    public BackgroundImage fullScreenBgImageDouyinVsV2;

    @SerializedName("gradient_bg")
    public GradientBgData gradientBgData;

    @SerializedName("guide_search_words")
    public List<GuideSearchWord> guideSearchWordList;

    @SerializedName("guide_search_info")
    public GuideSearchDataBindConfig guildSearchConfig;

    @SerializedName("has_sidebar")
    public boolean hasSideBar;

    @SerializedName("hidden_filter")
    public boolean hiddenFilterAndGs;

    @SerializedName("hidden_tab_line")
    public boolean hiddenTabLine;

    @SerializedName("hide_load_more")
    public int hideNoMoreTips;

    @SerializedName("home_text")
    public String homeText;

    @SerializedName("is_double_column_left")
    public int isDoubleColumnLeft;

    @SerializedName("isNeedFloating")
    public Boolean isneedfloating;

    @SerializedName("jump_general")
    public int jumpGeneral;

    @SerializedName("live_inner_search_change_channel")
    public String liveInnerSearchChangeChannel;

    @SerializedName("live_inner_search_change_enter_from")
    public String liveInnerSearchChangeEnterFrom;

    @SerializedName("loadmore_preload_threshold")
    public int loadMorePreloadThreshold;

    @SerializedName("insert_coupon_config")
    public SurpriseInsertCouponConfig mCouponInsertConfig;

    @SerializedName("music_config")
    public MusicConfig mMusicConfig;

    @SerializedName("nearby_tab_bubble")
    public NearbyBubbleStruct nearbyBubbleStruct;

    @SerializedName("guide_scene_info")
    public GuideSceneInfo nearbyGuidSceneInfo;

    @SerializedName("login_need_refresh")
    public boolean needRefreshWhenLoginStateChanged;

    @SerializedName("next_page")
    public Map<String, String> nextPageBundle;

    @SerializedName("no_result_config")
    public SearchClickLinkConfig noResultConfig;

    @SerializedName("now")
    public Long now;

    @SerializedName("pendant_toast")
    public String pendantToast;

    @SerializedName("pitaya_data")
    public Map<String, String> pitayaData;

    @SerializedName("pop_up_coupon")
    public PoiPopupCouponConfig poiPopupCouponConfig;

    @SerializedName("polling_time")
    public Integer pollingTime;

    @SerializedName("preloadmore_line")
    public int preLoadmoreLine;

    @SerializedName("push_time_feed_out_lynx_items")
    public List<PushTimeLynxFeedOutData> pushTimeLynxFeedOutData;

    @SerializedName("query_correct_info")
    public QueryCorrectInfo queryCorrectInfo;

    @SerializedName("refresh_has_new_content")
    public Boolean refreshHasNewContent;

    @SerializedName("keyword")
    public String requestKeyword;

    @SerializedName("result_from")
    public int resultFrom;

    @SerializedName("result_status")
    public Integer resultStatus;

    @SerializedName("result_type")
    public Integer resultType;

    @SerializedName("risk_warning")
    public RiskWarning riskWarning;

    @SerializedName("search_nil_info")
    public SearchNilInfo searchNilInfo;

    @SerializedName("search_nil_text")
    public SearchNilText searchNilText;

    @SerializedName("search_page_config")
    public SearchPageConfig searchPageConfig;

    @SerializedName("search_pop_info")
    public List<SearchPopInfo> searchPopInfoList;

    @SerializedName("shopping_cart")
    public ShoppingCart shoppingCart;

    @SerializedName("show_feedback_entrance_type")
    public int showFeedBackEntranceType;

    @SerializedName("show_feedback_entrance")
    public boolean showFeedbackEntrance;

    @SerializedName("format")
    public String showFormat;

    @SerializedName("jump_recommendation")
    public int showRecommendation;

    @SerializedName("shown_count")
    public int shownCount;

    @SerializedName("toast_info")
    public ToastInfo toastInfo;

    @SerializedName("ugc_challenge_scene")
    public int ugcChallengeScene;

    @SerializedName("user_guide")
    public SearchUserGuide userGuide;

    @SerializedName("user_personality")
    public String userPersonality;
    public FeedbackEntranceIntentInfo v2FeedbackActionJson;

    @SerializedName("query_correct_type")
    public int queryCorrectType = 1;

    @SerializedName("feedback_entrance_show_tips_duration_ms")
    public long feedbackEntranceShowTipsDuration = 5000;

    @SerializedName("geo_request_popup")
    public String geoRequestPopup = "0";

    @SerializedName("history_word_need_store")
    public Boolean historyWordNeedStore = Boolean.FALSE;

    @SerializedName("ecom_intent")
    public String ecomIntent = null;

    @SerializedName("srp_algo_for_wind_vane")
    public String srpAlgoForWindVane = null;

    @SerializedName("ecom_intent_map")
    public Map<String, Object> ecomIntentMap = null;

    @SerializedName("bottom_double_column_bubble_cover")
    public UrlModel bottomDoubleColumnBubbleCover = null;

    @SerializedName("double_column_layout_type")
    public int doubleColumnLayoutType = -1;

    @SerializedName("hotspot_additional_info")
    public String hotspotAdditionalInfo = null;
    public List<String> patchItems = new ArrayList();

    public UrlModel getBottomDoubleColumnBubbleCover() {
        return this.bottomDoubleColumnBubbleCover;
    }

    public int getDoubleColumnButtonStyle() {
        return this.doubleColumnButtonStyle;
    }

    public int getDoubleColumnLayoutType() {
        return this.doubleColumnLayoutType;
    }

    public String getEcomIntent() {
        return this.ecomIntent;
    }

    public Map<String, Object> getEcomIntentMap() {
        return this.ecomIntentMap;
    }

    public String getFeedbackEntranceSubtitle() {
        return this.feedbackEntranceSubtitle;
    }

    public String getFeedbackEntranceTitle() {
        return this.feedbackEntranceTitle;
    }

    public Map<String, String> getFeedbackParams() {
        return this.feedbackParams;
    }

    public boolean getHiddenFilterAndGs() {
        return this.hiddenFilterAndGs;
    }

    public int getHideNoMoreTips() {
        return this.hideNoMoreTips;
    }

    public Boolean getHistoryWordNeedStore() {
        return this.historyWordNeedStore;
    }

    public String getHotspotAdditionalInfo() {
        return this.hotspotAdditionalInfo;
    }

    public int getIsDoubleColumnLeft() {
        return this.isDoubleColumnLeft;
    }

    public MusicConfig getMusicConfig() {
        return this.mMusicConfig;
    }

    public NearbyBubbleStruct getNearbyBubbleStruct() {
        return this.nearbyBubbleStruct;
    }

    public GuideSceneInfo getNearbyGuidSceneInfo() {
        return this.nearbyGuidSceneInfo;
    }

    public List<String> getPatchItems() {
        return this.patchItems;
    }

    public RiskWarning getRiskWarning() {
        return this.riskWarning;
    }

    public boolean getShowFeedbackEntrance() {
        return this.showFeedbackEntrance;
    }

    public String getSrpAlgoForWindVane() {
        return this.srpAlgoForWindVane;
    }

    public Boolean getHasSideBar() {
        return Boolean.valueOf(this.hasSideBar);
    }

    public void setDoubleColumnButtonStyle(int i) {
        this.doubleColumnButtonStyle = i;
    }

    public void setEcomIntent(String str) {
        this.ecomIntent = str;
    }

    public void setEcomIntentMap(Map<String, Object> map) {
        this.ecomIntentMap = map;
    }

    public void setFeedbackParams(Map<String, String> map) {
        this.feedbackParams = map;
    }

    public void setGradientBgData(GradientBgData gradientBgData) {
        this.gradientBgData = gradientBgData;
    }

    public void setHistoryWordNeedStore(Boolean bool) {
        this.historyWordNeedStore = bool;
    }

    public void setIsDoubleColumnLeft(int i) {
        this.isDoubleColumnLeft = i;
    }

    public void setMusicConfig(MusicConfig musicConfig) {
        this.mMusicConfig = musicConfig;
    }

    public void setNearbyBubbleStruct(NearbyBubbleStruct nearbyBubbleStruct) {
        this.nearbyBubbleStruct = nearbyBubbleStruct;
    }

    public void setNearbyGuidSceneInfo(GuideSceneInfo guideSceneInfo) {
        this.nearbyGuidSceneInfo = guideSceneInfo;
    }

    public void setSrpAlgoForWindVane(String str) {
        this.srpAlgoForWindVane = str;
    }

    public void addPatchItem(List<String> list) {
        this.patchItems.addAll(list);
    }

    public void setHasSideBar(Boolean bool) {
        this.hasSideBar = bool.booleanValue();
    }
}
