package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import X.InterfaceC405170Fns;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.mannor_data.model.AdActivityInfo;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.commercialize.model.AdSearchOutflowStyleInfo;
import com.ss.android.ugc.aweme.commercialize.model.AdxCoinTask;
import com.ss.android.ugc.aweme.commercialize.model.Brand3dModel;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.model.DouPlusLinkData;
import com.ss.android.ugc.aweme.commercialize.model.NativeAnchorInfo;
import com.ss.android.ugc.aweme.commercialize.model.NativeCardInfo;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdVideoLabel;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchEnterLiveInfo;
import com.ss.android.ugc.aweme.commercialize.model.SearchOutflowAppInfoStyle;
import com.ss.android.ugc.aweme.commercialize.model.SearchShopInfo;
import com.ss.android.ugc.aweme.commercialize.model.TopSearchParam;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.appinfo.NativeSiteConfigH5;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.model.feedback.DoubleColumnFeedbackPanelModel;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideoInfo;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLandPageConfig;
import com.ss.android.ugc.aweme.feed.model.playable.SignalLaunchMatchInfo;
import com.ss.android.ugc.aweme.feed.model.reward.DrawData;
import com.ss.android.ugc.aweme.feed.model.reward.DualPendantInspireInfo;
import com.ss.android.ugc.aweme.feed.model.reward.DualWidgetInfo;
import com.ss.android.ugc.aweme.feed.model.reward.FeedAdRewardComponentData;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfoFactory;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.IntAsBooleanAdapter;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AwemeRawAd implements InterfaceC405170Fns<AwemeRawAd>, Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeRawAd> CREATOR = new C445510HSg(AwemeRawAd.class);
    public static final Companion Companion = new Companion();

    @SerializedName("app_category")
    public String _appCategory;

    @SerializedName("app_like")
    public String _appLike;

    @SerializedName("effective_play_time")
    public Float _effectivePlayTime;

    @SerializedName("enable_title_click")
    public int _enableDescClick;

    @SerializedName("is_no_close_ecom_wechat")
    public int _isNoCloseEcomWechat;

    @SerializedName("preload_extra_web")
    public final int _isPreloadExtraWeb;
    public transient boolean a;

    @SerializedName("action_extra")
    public String actionExtra;

    @SerializedName("ad_activity_info")
    public AdActivityInfo adActivityInfo;

    @SerializedName("show_special_avatar_style")
    public int adAvatarLinkTagStyle;

    @SerializedName("ad_classify")
    public int adClassify;

    @SerializedName("ad_convert_comment_data")
    public AdConvertCommentModel adConvertCommentModel;
    public long adConvertCompomentShowTimestamp;

    @SerializedName("ad_data")
    public AwemeAdData adData;

    @SerializedName("dislike")
    public AdDislikeModel adDislikeModel;

    @SerializedName("ad_ecom_live_params")
    public String adEcomLiveParams;

    @SerializedName("ad_event_data")
    public AdEventData adEventData;

    @SerializedName("feed_lynx_card")
    public AdFeedLynxCard adFeedLynxCard;

    @SerializedName("filter_words_category_details")
    public List<AdFeedbackCategoryTag> adFeedbackCategoryTags;

    @SerializedName("long_press_type")
    public int adFeedbackPanelStyle;

    @SerializedName("filter_words")
    public List<? extends AdFeedbackTag> adFeedbackTags;

    @SerializedName("hint_data")
    public AdHintData adHintData;

    @SerializedName("ad_id")
    public Long adId;

    @SerializedName("image_info")
    public AdImageInfo adImageInfo;

    @SerializedName("new_ad_label_style")
    public int adLabelStyle;
    public long adLogShowTimestamp;

    @SerializedName("lynx_components")
    public List<AdLynxContainerModel> adLynxContainerModel;

    @SerializedName("ad_more_textual")
    public String adMoreTextual;

    @SerializedName("new_filter_words")
    public List<AdFeedbackCategoryTag> adNewFeedbackTags;

    @SerializedName("live_room_button_info")
    public PreviewExtendArea adPreviewExtendAreaInfo;

    @SerializedName("ad_qpons")
    public List<AdQpons> adQpons;

    @SerializedName("ad_scene")
    public String adScene;
    public transient String adSceneMark;

    @SerializedName("outflow_style_info")
    public AdSearchOutflowStyleInfo adSearchOutflowStyleInfo;

    @SerializedName("ad_source_type")
    public int adSourceType;

    @SerializedName("ad_style_type")
    public int adStyleType;

    @SerializedName("ad_switch_status")
    public int adSwitchStatus;

    @SerializedName("ad_tag_position")
    public int adTagPosition;

    @SerializedName("ad_type")
    public int adType;

    @SerializedName("ads4ads")
    public Ads4AdsData ads4adsData;

    @SerializedName("ads_watch_live_string")
    public String adsWatchLiveString;

    @SerializedName("ad_coin_cool_sec")
    public int adxCoinCoolSec;

    @SerializedName("ad_coin_task")
    public AdxCoinTask adxCoinTask;

    @SerializedName("agg_params")
    @JsonAdapter(JsonToStringAdapter.class)
    public String aggParams;

    @SerializedName("aigc_label")
    public String aigcLabel;

    @SerializedName("aigc_tag")
    public String aigcTag;

    @SerializedName("allow_title_click")
    public int allowTitleClick;

    @SerializedName("anchor_click_event_type")
    public int anchor_click_event_type;

    @SerializedName("animation_type")
    public int animationType;

    @SerializedName("app_data")
    public String appData;

    @SerializedName("app_icon")
    public String appIcon;

    @SerializedName("app_install")
    public String appInstall;

    @SerializedName("app_name")
    public String appName;

    @SerializedName("app_pkg_info")
    public AppPkgInfo appPkgInfo;

    @SerializedName("app_raw_data")
    public AppRawData appRawData;

    @SerializedName("applet_open_type")
    public final int appletOpenType;

    @SerializedName("applet_type")
    public final int appletType;

    @SerializedName("appointment_count")
    public Long appointmentCount;

    @SerializedName("appointment_count_text")
    public String appointmentCountText;

    @SerializedName("appointment_fail_toast")
    public String appointmentFailToast;

    @SerializedName("appointment_status")
    public boolean appointmentStatus;

    @SerializedName("appointment_toast")
    public String appointmentToast;

    @SerializedName("async_similar_ad_count")
    public int asyncSimilarAdCount;

    @SerializedName("aurora_portal_resources")
    public AuroraPortalResource auroraPortalResources;

    @SerializedName("author_url")
    public final String authorUrl;

    @SerializedName("avatar_icon")
    public UrlModel avatarIcon;

    @SerializedName("avatar_pendant")
    public AvatarPendant avatarPendant;

    @SerializedName("avatar_user")
    public UrlModel avatarUser;

    @SerializedName("aweme_lite_splash_coin_sense")
    public final boolean awemeLiteSplashCoinSense;
    public transient JSONObject b;

    @SerializedName("background_board_info")
    public BackgroundBoardInfo backgroundBoardInfo;

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("brand_3d")
    public final Brand3dModel brand3dModel;

    @SerializedName("brand_compliance_word_color")
    public String brandComplianceWordColor;

    @SerializedName("brand_coupon_info")
    public Object brandCoupon;

    @SerializedName("brand_icon_color")
    public String brandIconColor;

    @SerializedName("brand_nonstd_project_id")
    public Long brandNonStdProjectId;

    @SerializedName("brand_word_color")
    public String brandWordColor;

    @SerializedName("button_icon")
    public String buttonIcon;

    @SerializedName("button_style")
    public long buttonStyle;

    @SerializedName("button_tags")
    public List<NativeButtonTags> buttonTags;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("button_tips")
    public final String buttonTips;
    public boolean canInspire;

    @SerializedName("cancel_toast")
    public String cancelToast;

    @SerializedName("card_infos")
    public Map<String, CardStruct> cardInfos;

    @SerializedName("channel_name")
    public String channelName;

    @SerializedName("chatting_message_page_uid")
    public String chattingMessagePageUid;

    @SerializedName("click_track_url_list")
    public UrlModel clickTrackUrlList;

    @SerializedName("clicked_button_text")
    public String clickedBtnText;

    @SerializedName("clicked_button_color")
    public String clickedButtonColor;

    @SerializedName("client_ads_strategy")
    public ClientAdsStrategy clientAdsStrategy;

    @SerializedName("cloud_game_direction")
    public final int cloudGameDirection;

    @SerializedName("cloud_game_id")
    public final String cloudGameId;

    @SerializedName("cloud_game_jump_type")
    public final int cloudGameJumpType;

    @SerializedName("cloud_game_open_url")
    public String cloudGameOpenUrl;

    @SerializedName("cloud_game_scene")
    public int cloudGameScene;

    @SerializedName("comment_area")
    public CommentStruct commentArea;

    @SerializedName("comment_extra")
    public String commentExtra;

    @SerializedName("comment_link_label")
    public final AwemeTextLabelModel commentLinkLabel;

    @SerializedName("comment_list")
    public List<String> commentList;

    @SerializedName("commodity_ad_label")
    public AwemeTextLabelModel commodityAdLabel;

    @SerializedName("consult_url")
    public String consultUrl;

    @SerializedName("context_track_url_list")
    public UrlModel contextTrack;

    @SerializedName("convert_content_type")
    public int convertContentType;

    @SerializedName("convert_pop_texts")
    public List<String> convertPopTexts;

    @SerializedName("convert_popup_info")
    public ConvertPopupInfo convertPopupInfo;

    @SerializedName("convert_willingness_type")
    public int convertWillingnessType;

    @SerializedName("coupon_token")
    public String couponToken;

    @SerializedName("creative_id")
    public Long creativeId;

    @SerializedName("customer_id")
    public Long customerId;

    @SerializedName("debug_info")
    public String debugInfo;

    @SerializedName("description_max_line")
    public int descMaxLine;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("direct_playable_type")
    public int directPlayableType;

    @SerializedName("disable_auto_track_click")
    public boolean disableAutoTrackClick;

    @SerializedName("disable_download_dialog")
    public int disableDownloadDialog;

    @SerializedName("disable_follow_to_click")
    public int disableFollowToClick;

    @SerializedName("disable_reveal_button")
    public Boolean disableRevealButton;

    @SerializedName("disable_show_link_label")
    @JsonAdapter(IntAsBooleanAdapter.class)
    public boolean disableShowLinkLabel;

    @SerializedName("dislike_extra")
    public String dislikeExtra;

    @SerializedName("lp_dislike_pop_up_seconds")
    public int displayDislikeSeconds;

    @SerializedName("display_type")
    public Long displayType;

    @SerializedName("link_data")
    public final DouPlusLinkData douPlusLinkData;

    @SerializedName("douplus_type")
    public int douPlusType;

    @SerializedName("double_column_feedback_panel")
    public DoubleColumnFeedbackPanelModel doubleColumnFeedbackPanelModel;

    @SerializedName("download_mode")
    public int downloadMode;

    @SerializedName("download_toast")
    public final String downloadToast;

    @SerializedName("download_url")
    public String downloadUrl;

    @SerializedName("draw_convert_area_use_def")
    public boolean drawConvertAreaUseDef;

    @SerializedName("effective_time")
    public DrawData drawData;

    @SerializedName("draw_reward_live_pendant_url")
    public String drawRewardLivePendantUrl;

    @SerializedName("dynamic_flash")
    public boolean dynamicEnable;

    @SerializedName("ecom_sku_schema")
    public String ecomSkuSchema;

    @SerializedName("ecp_red_pack")
    public String ecpRedPack;

    @SerializedName("ecpm")
    public String ecpmStr;

    @SerializedName("effective_play_track_url_list")
    public UrlModel effectivePlayTrackUrlList;

    @SerializedName("enable_similar_ad")
    public boolean enableSimilarAd;
    public String enterFromAdType;

    @SerializedName("enter_from_merge")
    public String enterFromMerge;

    @SerializedName("external_action")
    public int externalAction;

    @SerializedName("extra_ad_type")
    public Integer extraAdType;

    @SerializedName("extra_effective_play_action")
    public int extraEffectivePlayAction;

    @SerializedName("featured_label")
    public final List<AwemeTextLabelModel> featuredLabel;

    @SerializedName("feed_ad_preload_data")
    public FeedAdPreloadData feedAdPreloadData;
    public int feedListType;

    @SerializedName("feed_playable")
    public FeedPlayableModel feedPlayable;

    @SerializedName("feed_qcpx_showtoast")
    public boolean feedQCPXShowToast;

    @SerializedName("feed_video_vr_entry_hidden")
    public final boolean feedVideoVREntryHidden;

    @SerializedName("feedback_url")
    public String feedbackUrl;

    @SerializedName("follow_libra_id")
    public int followLibraId;

    @SerializedName("follow_notice")
    public String followNotice;

    @SerializedName("font_scale_type")
    public int fontScaleType;

    @SerializedName("form_url")
    public String formUrl;

    @SerializedName("gd_send_type")
    public final int gdSendType;

    @SerializedName("get_ad_status")
    public int getAdStatus;

    @SerializedName("get_ad_time")
    public int getAdTime;

    @SerializedName("group_id")
    public Long groupId;

    @SerializedName("group_type")
    public int groupType;
    public boolean hasConfirmOrderCenterTips;
    public boolean hasShownOrderCenterDialog;

    @SerializedName("hide_if_exists")
    public int hideIfExists;

    @SerializedName("high_light_color")
    public String highLightColor;

    @SerializedName("high_light_position")
    public List<? extends Position> highLightPosition;

    @SerializedName("homepage_bottom_textual")
    public String homepageBottomTextual;

    @SerializedName("icon_image_list")
    public List<? extends UrlModel> iconImageList;

    @SerializedName("image_ad_data")
    public ImageAdData imageAdData;

    @SerializedName("image_list")
    public List<? extends UrlModel> imageList;

    @SerializedName("image_url")
    public final UrlModel imageUrl;

    @SerializedName("indicator_data")
    public IndicatorData indicatorData;
    public InspireInfo inspireInfo;

    @SerializedName("inspire_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String inspireInfoStr;

    @SerializedName("instance_phone_id")
    public long instancePhoneId;

    @SerializedName("interaction_seconds")
    public int interactionSeconds;

    @SerializedName("interactive_video_info")
    public InteractiveVideoInfo interactiveVideoInfo;

    @SerializedName("is_ack_action")
    public int isAckAction;

    @SerializedName("ad_broadcasting_control")
    public boolean isAdBroadcastingControl;

    @SerializedName("ad_poi_control")
    public boolean isAdPoiControl;

    @SerializedName("is_ad_coin")
    public boolean isAdxCoinLiveAd;

    @SerializedName("is_aigc")
    public int isAigc;

    @SerializedName("allow_dsp_autojump")
    public boolean isAllowDspAutoJump;

    @SerializedName("aweme_lite_splash_low_transfer")
    public boolean isAwemeLiteSplashLowTransfer;

    @Expose(deserialize = false, serialize = false)
    public boolean isCardOnceClick;

    @SerializedName("close_room_icon")
    public boolean isCloseRoomIcon;

    @SerializedName("comment_area_switch")
    public boolean isCommentAreaSwitch;

    @SerializedName("disable_show_ad_link")
    public boolean isDisableAdLink;

    @SerializedName("disable_authorpage_button")
    public boolean isDisableUserprofileAdLabel;

    @SerializedName("lp_dislike")
    public boolean isDisplayDislike;

    @SerializedName("is_double_stock")
    public final boolean isDoubleStock;

    @SerializedName("is_dsp")
    public boolean isDsp;

    @SerializedName("is_ecp_live")
    public boolean isEcpLive;

    @SerializedName("enable_filter_same_video")
    public boolean isEnableFilterSameVideo;

    @SerializedName("enable_native_ad_comment_sort")
    public boolean isEnableNativeAdCommentSort;

    @SerializedName("enable_web_report")
    public final boolean isEnableWebReport;

    @SerializedName("enter_room")
    public boolean isEnterRoom;

    @SerializedName("is_feed_playable")
    public boolean isFeedPlayable;
    public boolean isFirstShow;

    @SerializedName("is_force_openurl")
    public boolean isForceOpenUrl;

    @SerializedName("is_half_screen_lp")
    public boolean isHalfScreenLp;

    @SerializedName("has_convert_history")
    public final boolean isHasConvertHistory;

    @SerializedName("head_enter_room")
    public boolean isHeadEnterRoom;

    @SerializedName("is_hide_time_stamp")
    public boolean isHideTimeStamp;

    @SerializedName("hide_web_button")
    public boolean isHideWebButton;

    @SerializedName("is_interactive_video")
    public boolean isInteractiveVideo;
    public boolean isLiveEnd;

    @SerializedName("is_new_dislike_interactive_mode")
    public boolean isNewDislikeInteractiveMode;

    @SerializedName("search_in_open_goods_detail")
    public boolean isOpenGoodsDetail;

    @SerializedName("open_landing_page_sheet")
    public boolean isOpenLandingPageSheet;

    @SerializedName("is_preview")
    public boolean isPreview;

    @SerializedName("quick_slide_in_black_list")
    public boolean isQuickSlideInBlackList;

    @SerializedName("is_real_author")
    public boolean isRealAuthor;

    @SerializedName("report_enable")
    public boolean isReportEnable;

    @SerializedName("local_live_ad_precise_user_search")
    public final boolean isSearchFirstLocalLiveAd;

    @SerializedName("search_in_open_landing_detail")
    public boolean isSearchInOpenLandingDetail;

    @SerializedName("show_ad_after_interaction")
    public boolean isShowAdAfterInteraction;

    @SerializedName("show_related_search_area")
    public boolean isShowRelatedSearchArea;

    @SerializedName("show_search_ad_spot")
    public boolean isShowSearchAdSpot;

    @SerializedName("soft_ad_add_click_event")
    public boolean isSoftAdAddClickEvent;

    @SerializedName("use_default_color")
    public boolean isUseDefaultColor;

    @SerializedName("use_goods_detail")
    public boolean isUseGoodsDetail;

    @SerializedName("use_open_url")
    public boolean isUseOpenUrl;

    @SerializedName("use_visible_time")
    public boolean isUseVisibleTime;

    @SerializedName("is_live_ad_whilte_filter")
    public final boolean isWhiteAd;

    @SerializedName("item_id_list")
    public final List<Long> itemIdList;

    @SerializedName("joyful_egg_url")
    public UrlModel joyfulEggUrl;

    @SerializedName("label")
    public AwemeTextLabelModel label;

    @SerializedName("landing_page_open_url")
    public String landingPageOpenUrl;

    @SerializedName("landing_page_preload_config")
    public String landingPagePreloadConfig;

    @SerializedName("landing_type")
    public final int landingType;

    @SerializedName("learn_more_bg_color")
    public String learnMoreBgColor;

    @SerializedName("left_slide_click_time")
    public final int leftSlideClickDuration;

    @SerializedName("left_slide_click_type")
    public final int leftSlideClickType;
    public boolean lidarMockPreview;

    @SerializedName("light_web_url")
    public String lightWebUrl;

    @SerializedName("link_label")
    public final AwemeLinkLabel linkLabel;

    @SerializedName("auto_open")
    public int linkMode;

    @SerializedName("live2image_anchor_id")
    public String live2ImageAnchorId;

    @SerializedName("live2image_is_goods_details")
    public boolean live2ImageIsGoodsDetails;

    @SerializedName("live2image_room_id")
    public String live2ImageRoomId;

    @SerializedName("live_action_extra")
    public String liveActionExtra;

    @SerializedName("live_activity_extra")
    public String liveActivityExtra;

    @SerializedName("live_ad_type")
    public int liveAdType;

    @SerializedName("live_card_style")
    public int liveCardStyle;

    @SerializedName("live_card_type")
    public int liveCardType;

    @SerializedName("live_group_id")
    public String liveGroupId;

    @SerializedName("live_product_id")
    public String liveProductId;

    @SerializedName("live_room")
    public int liveRoom;

    @SerializedName("live_show_type")
    public int liveShowType;

    @SerializedName("local_asset_type")
    public int localAssetType;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("loki_components")
    public List<String> lokiComponents;

    @SerializedName("template_url")
    public String lynxButtonUrl;

    @SerializedName("lynx_raw_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String lynxRawData;

    @SerializedName("lynx_resource_preload")
    public LynxResourcePreload lynxResourcePreload;

    @SerializedName("lynx_web_bottom_button")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String lynxWebBottomButton;

    @SerializedName("similar_ad_info")
    public SimilarAdInfo mSimilarAdInfo;

    @SerializedName("support_multiple")
    public int mSupportMultiple;

    @SerializedName("main_title")
    public String mainTitle;

    @SerializedName("mask_auto_show_web_type")
    public int maskAutoShowWebType;

    @SerializedName("mask_button_extra_type")
    public int maskButtonExtraType;

    @SerializedName("mask_countdown")
    public final int maskCountdown;

    @SerializedName("mask_form_style")
    public int maskFormStyle;

    @SerializedName("topads_inspire_mask_guide_text")
    public final String maskGuideText;

    @SerializedName("match_info")
    public SignalLaunchMatchInfo matchInfo;

    @SerializedName("mp_id")
    public final String microAppId;

    @SerializedName("mp_url")
    public String microAppUrl;
    public int mobShowCount;
    public int modelPredictSecond;

    @SerializedName("music")
    public Music music;

    @SerializedName("national_task")
    public NationalTask nationalTask;

    @SerializedName("native_anchor_info")
    public NativeAnchorInfo nativeAnchorInfo;

    @SerializedName("native_card_info")
    public final NativeCardInfo nativeCardInfo;

    @SerializedName("native_card_type")
    public int nativeCardType;

    @SerializedName("native_site_ad_info")
    public String nativeSiteAdInfo;

    @SerializedName("native_site_config")
    public NativeSiteConfig nativeSiteConfig;

    @SerializedName("native_site_ad_info_h5")
    public NativeSiteConfigH5 nativeSiteConfigH5;

    @SerializedName("native_type")
    public final int nativeType;

    @SerializedName("need_preinit")
    public boolean needPreinit;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("open_urls")
    public List<OpenUrlModel> openUrls;

    @SerializedName("enable_native_button_long_click")
    public final boolean optNativeButtonClickWithBroadcastControl;

    @SerializedName("origin_price")
    public String originPrice;

    @SerializedName("original_system_origin")
    public int originalSystemOrigin;

    @SerializedName("outflow_button_style")
    public int outFlowButtonStyle;

    @SerializedName("outflow_button_info")
    public OutflowBtnInfo outflowBtnInfo;

    @SerializedName("package")
    public String packageName;
    public String pageFrom;

    @SerializedName("topads_inspire_pendant_main_text")
    public final String pendantMainText;

    @SerializedName("topads_inspire_pendant_sub_text")
    public final String pendantSubText;

    @SerializedName("phone_key")
    public String phoneKey;

    @SerializedName("phone_number")
    public String phoneNumber;

    @SerializedName("pic_url")
    public UrlModel picUrl;

    @SerializedName("pkg_infos")
    public PkgInfos pkgInfos;

    @SerializedName("plant_grass_type")
    public int plantGrassType;

    @SerializedName("guarantee_landing_page_info")
    public PlatformTrustPageInfo platformTrustPageInfo;

    @SerializedName("interesting_play")
    public AwemePlayFunModel playFunModel;

    @SerializedName("playover_track_url_list")
    public UrlModel playOverTrackUrlList;

    @SerializedName("play_track_url_list")
    public UrlModel playTrackUrlList;

    @SerializedName("playable_landpage_config")
    public PlayableLandPageConfig playableLandPageConfig;

    @SerializedName("playable_text")
    public String playableText;

    @SerializedName("prefetch_html")
    public final int prefetchHtml;

    @SerializedName("has_prefilled_card")
    public Boolean prefillCard;

    @SerializedName("preload_data")
    public PreloadData preloadData;

    @SerializedName("preload_web")
    public int preloadWeb;

    @SerializedName("price")
    public String price;

    @SerializedName("pricing_type")
    public int pricingType;

    @SerializedName("private_letter_url")
    public String privateLetterUrl;

    @SerializedName("product_detail_url")
    public String productDetailUrl;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("product_type")
    public int productType;

    @SerializedName("profile_replace_label")
    public int profileReplaceLabel;

    @SerializedName("profile_with_im")
    public int profileWithIM;

    @SerializedName("profile_with_inapp_popup")
    public boolean profileWithInAppPopup;

    @SerializedName("profile_with_webview")
    public int profileWithWebview;

    @SerializedName("qpon_landing_label_url_v2")
    public String qponLandLabelUrlV2;

    @SerializedName("qpon_landing_extra")
    public Map<String, ? extends Object> qponLandingExtra;

    @SerializedName("qpon_landing_label_url")
    public final String qponLandingLabelUrl;

    @SerializedName("qpon_landing_light_url")
    public final String qponLandingLightUrl;

    @SerializedName("qpon_landing_head_height")
    public final float qponLightHeadHeight;

    @SerializedName("qpon_light_raw_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String qponLightRawData;

    @SerializedName("qpon_light_url")
    public final String qponLightUrl;

    @SerializedName("qpon_popup_ratio")
    public final int qponPopupRatio;

    @SerializedName("quick_app_url")
    public String quickAppUrl;

    @SerializedName("real_user_profile_ad_type")
    public int realUserProfileAdType;

    @SerializedName("recommend_extra")
    public String recommendExtra;

    @SerializedName("recommend_title")
    public String recommendTitle;

    @SerializedName("red_mp_url")
    public String redMpUrl;

    @SerializedName("red_open_url")
    public final String redOpenUrl;

    @SerializedName("red_source_type")
    public int redSourceType;

    @SerializedName("red_source_url")
    public String redSourceUrl;

    @SerializedName("red_url")
    public String redUrl;

    @SerializedName("report_ad_type")
    public int reportAdType;

    @SerializedName("report_show_type")
    public int reportShowType;

    @SerializedName("risk_infos")
    public AwemeRiskModel riskInfos;
    public int rit;

    @SerializedName("schema_name")
    public String schemaName;

    @SerializedName("search_data")
    public SearchData searchAdData;

    @SerializedName("ad_egg")
    public final SearchAdEggData searchAdEggData;

    @SerializedName("search_after_pushing_anim")
    public int searchAfterPushingAnim;

    @SerializedName("search_after_pushing_enable")
    public int searchAfterPushingEnable;

    @SerializedName("search_after_pushing_scene")
    public int searchAfterPushingScene;

    @SerializedName("search_album_params")
    public SearchAlbumParams searchAlbumParams;

    @SerializedName("search_bar_param")
    public TopSearchParam searchBarParam;

    @SerializedName("search_card_allow_dsp_autojump")
    public boolean searchCardAllowDspAutoJump;

    @SerializedName("double_column_template_url")
    public String searchDoubleColumnTemplateUrl;

    @SerializedName("search_enter_live_title_info")
    public SearchEnterLiveInfo searchEnterLiveTitleInfo;

    @SerializedName("search_key_word")
    public String searchKeyWord;

    @SerializedName("outflow_app_info_style")
    public final SearchOutflowAppInfoStyle searchOutflowAppInfoStyle;

    @SerializedName("search_word_type")
    public int searchWordType;

    @SerializedName("search_words_sug_seconds")
    public int searchWordsSugSeconds;

    @SerializedName("sec_dou_plus_buyer_id")
    public String secDouPlusBuyerId;

    @SerializedName("sec_renqibao_buyer_id")
    public String secRenQiBaoBuyerId;

    @SerializedName("shop_ad_data")
    public String shopAdData;

    @SerializedName("shop_info")
    public SearchShopInfo shopInfo;

    @SerializedName("should_migrate_native")
    public Boolean shouldMigrateNative;

    @SerializedName("mask_guide")
    public boolean showAdFeedbackMaskGuide;

    @SerializedName("show_ad_label")
    public Boolean showAdLabel;

    @SerializedName("show_attach_material")
    public int showAttachMaterial;

    @SerializedName("show_button_color_seconds")
    public int showButtonColorSeconds;

    @SerializedName("show_button_seconds")
    public int showButtonSeconds;

    @SerializedName("show_label_rows")
    public final int showLabelRows;

    @SerializedName("show_label_seconds")
    public final int showLabelSeconds;

    @SerializedName("show_lynx_card")
    public final int showLynxCard;

    @SerializedName("show_mask_recycle")
    public boolean showMaskRecycle;

    @SerializedName("show_mask_times")
    public int showMaskTimes;

    @SerializedName("show_outflow_mask_times")
    public int showOutflowMaskTimes;

    @SerializedName("show_poi_deil_seconds")
    public int showPoiDeilSeconds;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("similar_extra")
    public String similarExtra;

    @SerializedName("simple_promotion")
    public SimplePromotion simplePromotion;

    @SerializedName("slide_action")
    public int slideAction;

    @SerializedName("source")
    public String source;

    @SerializedName("splash_info")
    public AwemeSplashInfo splashInfo;

    @SerializedName("stock_type")
    public int stock_type;

    @SerializedName("style_template")
    public StyleTemplate styleTemplate;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("summer_calling")
    public SummerCharge summerCharge;

    @SerializedName("system_origin")
    public int systemOrigin;

    @SerializedName("ticket_label")
    public AwemeTextLabelModel ticketLabel;

    @SerializedName("tips_type")
    public int tipsType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("topads_inspire_type")
    public int topAdsInspireType;

    @SerializedName("top_title")
    public String topTitle;

    @SerializedName("topads_inspire_duration")
    public float topadsInspireDuration;

    @SerializedName("topads_inspire_interval")
    public int topadsInspireInterval;

    @SerializedName("topads_inspire_num")
    public final int topadsInspireNum;
    public long traceMask;

    @SerializedName("track_url_list")
    public UrlModel trackUrlList;

    @SerializedName("transition_egg_info")
    public TransitionEggInfo transitionEggInfo;

    @SerializedName("twist_info")
    public TwistInfo twistInfo;

    @SerializedName("type")
    public String type;

    @SerializedName("use_aurora_portal")
    public int useAuroraPortal;

    @SerializedName("use_ordinary_web")
    public boolean useOrdinaryWeb;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("video_info")
    public Video videoInfo;

    @SerializedName("video_labels")
    public List<SearchAdVideoLabel> videoLabels;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final List<Video> videoList;

    @SerializedName("video_player_type")
    public final int videoPlayerType;

    @SerializedName("video_product_id")
    public final String videoProductId;

    @SerializedName("video_transpose")
    public Long videoTranspose;

    @SerializedName("waterfall_label")
    public AwemeTextLabelModel waterfallLabel;

    @SerializedName("wc_miniapp_info")
    public WeChatMiniAppInfo weChatMiniAppInfo;

    @SerializedName("web_inspector")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String webInspector;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_type")
    public int webType;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("webview_pannel_style")
    public final int webviewPannelStyle;

    @SerializedName("webview_progress_bar")
    public int webviewProgressBar;

    @SerializedName("webview_type")
    public int webviewType;

    @SerializedName("white_high_light_color")
    public String whiteHighLightColor;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: update, reason: avoid collision after fix types in other method */
    public AwemeRawAd update2(AwemeRawAd awemeRawAd) {
        return awemeRawAd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.adId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.adId.longValue());
        }
        if (this.groupId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.groupId.longValue());
        }
        if (this.creativeId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.creativeId.longValue());
        }
        parcel.writeString(this.type);
        parcel.writeInt(this.adType);
        parcel.writeString(this.source);
        parcel.writeString(this.logExtra);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.landingPageOpenUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.webTitle);
        parcel.writeString(this.topTitle);
        parcel.writeInt(this._enableDescClick);
        parcel.writeString(this.appName);
        parcel.writeString(this.buttonText);
        parcel.writeParcelable(this.clickTrackUrlList, i);
        parcel.writeParcelable(this.trackUrlList, i);
        parcel.writeString(this.downloadUrl);
        if (this.displayType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.displayType.longValue());
        }
        parcel.writeTypedList(this.imageList);
        parcel.writeParcelable(this.imageAdData, i);
        parcel.writeStringList(this.lokiComponents);
        parcel.writeByte(this.isPreview ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isShowSearchAdSpot ? (byte) 1 : (byte) 0);
        parcel.writeString(this.appIcon);
        parcel.writeByte(this.isForceOpenUrl ? (byte) 1 : (byte) 0);
        parcel.writeString(this.openUrl);
        parcel.writeTypedList(this.openUrls);
        parcel.writeString(this.quickAppUrl);
        parcel.writeString(this._appLike);
        parcel.writeString(this.appInstall);
        parcel.writeByte(this.isAdPoiControl ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showPoiDeilSeconds);
        parcel.writeInt(this.webType);
        parcel.writeString(this.adScene);
        parcel.writeString(this.debugInfo);
        parcel.writeInt(this.outFlowButtonStyle);
        parcel.writeInt(this.profileReplaceLabel);
        parcel.writeParcelable(this.twistInfo, i);
        parcel.writeString(this._appCategory);
        parcel.writeByte(this.isUseDefaultColor ? (byte) 1 : (byte) 0);
        parcel.writeString(this.packageName);
        parcel.writeString(this.description);
        parcel.writeInt(this.showButtonSeconds);
        parcel.writeInt(this.showButtonColorSeconds);
        parcel.writeInt(this.adTagPosition);
        parcel.writeString(this.learnMoreBgColor);
        parcel.writeString(this.feedbackUrl);
        parcel.writeByte(this.isHideTimeStamp ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.hideIfExists);
        parcel.writeInt(this.linkMode);
        parcel.writeInt(this.downloadMode);
        parcel.writeInt(this.mSupportMultiple);
        parcel.writeInt(this.disableDownloadDialog);
        parcel.writeParcelable(this.effectivePlayTrackUrlList, i);
        parcel.writeParcelable(this.playOverTrackUrlList, i);
        parcel.writeParcelable(this.playTrackUrlList, i);
        if (this._effectivePlayTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this._effectivePlayTime.floatValue());
        }
        if (this.videoTranspose == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.videoTranspose.longValue());
        }
        parcel.writeInt(this.nativeCardType);
        parcel.writeInt(this.liveCardType);
        parcel.writeByte(this.showMaskRecycle ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showMaskTimes);
        parcel.writeInt(this.showOutflowMaskTimes);
        parcel.writeParcelable(this.adImageInfo, i);
        parcel.writeString(this.searchKeyWord);
        parcel.writeInt(this.animationType);
        parcel.writeInt(this.slideAction);
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.phoneKey);
        parcel.writeLong(this.instancePhoneId);
        parcel.writeString(this.formUrl);
        parcel.writeByte(this.isDsp ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.maskFormStyle);
        parcel.writeParcelable(this.commentArea, i);
        parcel.writeByte(this.isCommentAreaSwitch ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.systemOrigin);
        parcel.writeInt(this.douPlusType);
        parcel.writeInt(this.stock_type);
        parcel.writeInt(this.anchor_click_event_type);
        parcel.writeByte(this.isDoubleStock ? (byte) 1 : (byte) 0);
        parcel.writeString(this.secRenQiBaoBuyerId);
        parcel.writeString(this.secDouPlusBuyerId);
        parcel.writeInt(this.redSourceType);
        parcel.writeString(this.redSourceUrl);
        parcel.writeString(this.redUrl);
        parcel.writeString(this.redMpUrl);
        parcel.writeTypedList(this.iconImageList);
        parcel.writeString(this.redOpenUrl);
        parcel.writeString(this.adMoreTextual);
        parcel.writeString(this.homepageBottomTextual);
        parcel.writeParcelable(this.label, i);
        parcel.writeParcelable(this.commentLinkLabel, i);
        parcel.writeParcelable(this.waterfallLabel, i);
        parcel.writeString(this.adsWatchLiveString);
        parcel.writeParcelable(this.commodityAdLabel, i);
        parcel.writeParcelable(this.linkLabel, i);
        parcel.writeByte(this.isDisableAdLink ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDisableUserprofileAdLabel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isShowAdAfterInteraction ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.interactionSeconds);
        parcel.writeByte(this.isAllowDspAutoJump ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.searchCardAllowDspAutoJump ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.buttonStyle);
        parcel.writeString(this.playableText);
        parcel.writeParcelable(this.playableLandPageConfig, i);
        parcel.writeByte(this.isReportEnable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDisplayDislike ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.displayDislikeSeconds);
        parcel.writeString(this.dislikeExtra);
        parcel.writeInt(this.pricingType);
        parcel.writeInt(this.convertContentType);
        parcel.writeMap(this.cardInfos);
        parcel.writeByte(this.isEnableFilterSameVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.liveProductId);
        parcel.writeString(this.videoProductId);
        parcel.writeString(this.consultUrl);
        parcel.writeString(this.privateLetterUrl);
        parcel.writeString(this.schemaName);
        parcel.writeInt(this.tipsType);
        parcel.writeByte(this.disableAutoTrackClick ? (byte) 1 : (byte) 0);
        parcel.writeString(this.pageFrom);
        parcel.writeParcelable(this.avatarUser, i);
        parcel.writeParcelable(this.avatarIcon, i);
        parcel.writeString(this.price);
        parcel.writeString(this.originPrice);
        parcel.writeInt(this.showType);
        parcel.writeParcelable(this.music, i);
        parcel.writeByte(this.useOrdinaryWeb ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.splashInfo, i);
        parcel.writeInt(this.topAdsInspireType);
        parcel.writeFloat(this.topadsInspireDuration);
        parcel.writeInt(this.topadsInspireInterval);
        parcel.writeByte(this.awemeLiteSplashCoinSense ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAwemeLiteSplashLowTransfer ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.topadsInspireNum);
        parcel.writeString(this.maskGuideText);
        parcel.writeString(this.pendantMainText);
        parcel.writeString(this.pendantSubText);
        parcel.writeByte(this.canInspire ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.extraEffectivePlayAction);
        parcel.writeParcelable(this.douPlusLinkData, i);
        parcel.writeParcelable(this.nativeCardInfo, i);
        parcel.writeInt(this.liveAdType);
        parcel.writeString(this.enterFromMerge);
        parcel.writeString(this.enterFromAdType);
        parcel.writeString(this.channelName);
        parcel.writeString(this.microAppUrl);
        parcel.writeString(this.microAppId);
        parcel.writeInt(this.preloadWeb);
        parcel.writeParcelable(this.preloadData, i);
        parcel.writeParcelable(this.adHintData, i);
        parcel.writeInt(this.prefetchHtml);
        parcel.writeInt(this.adSourceType);
        parcel.writeParcelable(this.imageUrl, i);
        parcel.writeByte(this.isEnableWebReport ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.playFunModel, i);
        parcel.writeString(this.cloudGameId);
        parcel.writeInt(this.cloudGameJumpType);
        parcel.writeInt(this.cloudGameDirection);
        parcel.writeParcelable(this.appPkgInfo, i);
        parcel.writeInt(this.showLynxCard);
        parcel.writeString(this.lynxRawData);
        if (this.shouldMigrateNative == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.shouldMigrateNative.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.searchDoubleColumnTemplateUrl);
        parcel.writeString(this.lynxWebBottomButton);
        parcel.writeString(this.lynxButtonUrl);
        parcel.writeTypedList(this.adLynxContainerModel);
        parcel.writeParcelable(this.adSearchOutflowStyleInfo, i);
        parcel.writeTypedList(this.videoLabels);
        parcel.writeInt(this.appletType);
        parcel.writeInt(this.appletOpenType);
        parcel.writeStringList(this.commentList);
        parcel.writeTypedList(this.adFeedbackTags);
        parcel.writeTypedList(this.adNewFeedbackTags);
        parcel.writeByte(this.isNewDislikeInteractiveMode ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.adFeedbackCategoryTags);
        parcel.writeInt(this.adLabelStyle);
        parcel.writeByte(this.showAdFeedbackMaskGuide ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adFeedbackPanelStyle);
        parcel.writeString(this.webInspector);
        parcel.writeInt(this.getAdTime);
        parcel.writeParcelable(this.appRawData, i);
        parcel.writeString(this.couponToken);
        parcel.writeString(this.productId);
        parcel.writeInt(this.followLibraId);
        parcel.writeString(this.followNotice);
        parcel.writeInt(this.realUserProfileAdType);
        parcel.writeByte(this.isUseGoodsDetail ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.profileWithInAppPopup ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSearchInOpenLandingDetail ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOpenGoodsDetail ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.contextTrack, i);
        parcel.writeInt(this.disableFollowToClick);
        parcel.writeInt(this._isPreloadExtraWeb);
        parcel.writeInt(this.webviewType);
        parcel.writeString(this.lightWebUrl);
        parcel.writeInt(this.profileWithWebview);
        parcel.writeInt(this.profileWithIM);
        parcel.writeInt(this.liveRoom);
        parcel.writeByte(this.isHeadEnterRoom ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.webviewProgressBar);
        parcel.writeString(this.authorUrl);
        parcel.writeString(this.actionExtra);
        parcel.writeString(this.liveActionExtra);
        parcel.writeString(this.backgroundColor);
        parcel.writeInt(this.showLabelRows);
        parcel.writeString(this.commentExtra);
        parcel.writeByte(this.isHideWebButton ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.reportAdType);
        parcel.writeInt(this.reportShowType);
        parcel.writeInt(this.leftSlideClickDuration);
        parcel.writeInt(this.leftSlideClickType);
        parcel.writeInt(this.adAvatarLinkTagStyle);
        parcel.writeInt(this.isAckAction);
        parcel.writeInt(this.getAdStatus);
        parcel.writeString(this.recommendExtra);
        parcel.writeString(this.highLightColor);
        parcel.writeString(this.whiteHighLightColor);
        parcel.writeTypedList(this.highLightPosition);
        parcel.writeByte(this.disableShowLinkLabel ? (byte) 1 : (byte) 0);
        parcel.writeString(this.shopAdData);
        parcel.writeParcelable(this.indicatorData, i);
        parcel.writeParcelable(this.nativeSiteConfig, i);
        parcel.writeString(this.nativeSiteAdInfo);
        parcel.writeString(this.appData);
        parcel.writeInt(this.webviewPannelStyle);
        parcel.writeTypedList(this.featuredLabel);
        parcel.writeInt(this.showLabelSeconds);
        parcel.writeTypedList(this.videoList);
        parcel.writeParcelable(this.adDislikeModel, i);
        parcel.writeString(this.buttonTips);
        parcel.writeParcelable(this.simplePromotion, i);
        if (this.appointmentCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.appointmentCount.longValue());
        }
        parcel.writeByte(this.appointmentStatus ? (byte) 1 : (byte) 0);
        parcel.writeString(this.appointmentToast);
        parcel.writeString(this.cancelToast);
        parcel.writeParcelable(this.picUrl, i);
        parcel.writeParcelable(this.outflowBtnInfo, i);
        parcel.writeString(this.appointmentFailToast);
        parcel.writeString(this.liveGroupId);
        parcel.writeInt(this.showAttachMaterial);
        parcel.writeString(this.recommendTitle);
        if (this.extraAdType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.extraAdType.intValue());
        }
        parcel.writeString(this.clickedBtnText);
        parcel.writeString(this.clickedButtonColor);
        parcel.writeInt(this.liveShowType);
        parcel.writeInt(this.adStyleType);
        parcel.writeParcelable(this.pkgInfos, i);
        parcel.writeInt(this.videoPlayerType);
        parcel.writeInt(this.nativeType);
        parcel.writeList(this.itemIdList);
        parcel.writeTypedList(this.adQpons);
        parcel.writeParcelable(this.clientAdsStrategy, i);
        parcel.writeParcelable(this.searchAdEggData, i);
        parcel.writeParcelable(this.brand3dModel, i);
        parcel.writeParcelable(this.searchOutflowAppInfoStyle, i);
        parcel.writeByte(this.isCloseRoomIcon ? (byte) 1 : (byte) 0);
        parcel.writeString(this.downloadToast);
        parcel.writeByte(this.isWhiteAd ? (byte) 1 : (byte) 0);
        parcel.writeString(this.qponLandingLightUrl);
        parcel.writeString(this.qponLandingLabelUrl);
        parcel.writeString(this.qponLightUrl);
        parcel.writeString(this.qponLightRawData);
        parcel.writeFloat(this.qponLightHeadHeight);
        parcel.writeInt(this.qponPopupRatio);
        parcel.writeByte(this.isEnterRoom ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.maskCountdown);
        parcel.writeParcelable(this.matchInfo, i);
        parcel.writeString(this.ecpRedPack);
        parcel.writeByte(this.isQuickSlideInBlackList ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.joyfulEggUrl, i);
        parcel.writeParcelable(this.nativeSiteConfigH5, i);
        parcel.writeString(this.brandWordColor);
        parcel.writeString(this.brandComplianceWordColor);
        parcel.writeString(this.brandIconColor);
        if (this.customerId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.customerId.longValue());
        }
        parcel.writeString(this.videoId);
        parcel.writeInt(this.searchAfterPushingEnable);
        parcel.writeInt(this.searchAfterPushingScene);
        parcel.writeInt(this.searchAfterPushingAnim);
        parcel.writeByte(this.isEnableNativeAdCommentSort ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.shopInfo, i);
        parcel.writeString(this.mainTitle);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.liveActivityExtra);
        parcel.writeString(this.adEcomLiveParams);
        parcel.writeParcelable(this.ticketLabel, i);
        parcel.writeString(this.appointmentCountText);
        parcel.writeParcelable(this.searchEnterLiveTitleInfo, i);
        parcel.writeParcelable(this.weChatMiniAppInfo, i);
        parcel.writeByte(this.isUseOpenUrl ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.summerCharge, i);
        parcel.writeParcelable(this.lynxResourcePreload, i);
        parcel.writeParcelable(this.transitionEggInfo, i);
        parcel.writeByte(this.isInteractiveVideo ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.interactiveVideoInfo, i);
        parcel.writeByte(this.isFeedPlayable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.directPlayableType);
        parcel.writeParcelable(this.feedPlayable, i);
        parcel.writeParcelable(this.adFeedLynxCard, i);
        parcel.writeInt(this.adSwitchStatus);
        parcel.writeByte(this.isCardOnceClick ? (byte) 1 : (byte) 0);
        parcel.writeString(this.inspireInfoStr);
        parcel.writeParcelable(this.inspireInfo, i);
        parcel.writeParcelable(this.drawData, i);
        parcel.writeParcelable(this.searchAlbumParams, i);
        parcel.writeInt(this.originalSystemOrigin);
        parcel.writeInt(this.liveCardStyle);
        parcel.writeByte(this.isShowRelatedSearchArea ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.live2ImageIsGoodsDetails ? (byte) 1 : (byte) 0);
        parcel.writeString(this.live2ImageRoomId);
        parcel.writeString(this.live2ImageAnchorId);
        parcel.writeByte(this.isRealAuthor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEcpLive ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.externalAction);
        parcel.writeInt(this.landingType);
        parcel.writeParcelable(this.videoInfo, i);
        parcel.writeByte(this.isSearchFirstLocalLiveAd ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.ads4adsData, i);
        parcel.writeByte(this.isHasConvertHistory ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableSimilarAd ? (byte) 1 : (byte) 0);
        parcel.writeString(this.similarExtra);
        parcel.writeInt(this.gdSendType);
        parcel.writeInt(this.asyncSimilarAdCount);
        parcel.writeParcelable(this.nativeAnchorInfo, i);
        parcel.writeParcelable(this.mSimilarAdInfo, i);
        parcel.writeParcelable(this.convertPopupInfo, i);
        parcel.writeParcelable(this.adConvertCommentModel, i);
        parcel.writeParcelable(this.feedAdPreloadData, i);
        parcel.writeParcelable(this.searchAdData, i);
        parcel.writeParcelable(this.avatarPendant, i);
        parcel.writeParcelable(this.adPreviewExtendAreaInfo, i);
        parcel.writeInt(this.maskAutoShowWebType);
        parcel.writeInt(this.isAigc);
        parcel.writeString(this.aigcTag);
        parcel.writeString(this.aigcLabel);
        parcel.writeString(this.drawRewardLivePendantUrl);
        parcel.writeByte(this.feedVideoVREntryHidden ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.searchBarParam, i);
        parcel.writeInt(this.searchWordType);
        parcel.writeInt(this.plantGrassType);
        parcel.writeInt(this.fontScaleType);
        parcel.writeByte(this.dynamicEnable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.descMaxLine);
        parcel.writeLong(this.traceMask);
        parcel.writeInt(this.feedListType);
        parcel.writeByte(this.isFirstShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLiveEnd ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mobShowCount);
        if (this.disableRevealButton == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.disableRevealButton.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.adData, i);
        parcel.writeParcelable(this.styleTemplate, i);
        parcel.writeParcelable(this.adActivityInfo, i);
        parcel.writeString(this.aggParams);
        parcel.writeByte(this.drawConvertAreaUseDef ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.nationalTask, i);
        parcel.writeLong(this.adLogShowTimestamp);
        parcel.writeLong(this.adConvertCompomentShowTimestamp);
        parcel.writeInt(this.searchWordsSugSeconds);
        parcel.writeByte(this.isAdxCoinLiveAd ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adxCoinCoolSec);
        parcel.writeParcelable(this.adxCoinTask, i);
        parcel.writeParcelable(this.adEventData, i);
        if (this.showAdLabel == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.showAdLabel.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeByte(this.hasShownOrderCenterDialog ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasConfirmOrderCenterTips ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.rit);
        parcel.writeInt(this.groupType);
        parcel.writeInt(this.modelPredictSecond);
        parcel.writeString(this.ecpmStr);
        AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
        Object obj = this.brandCoupon;
        autoParcelManager.getClass();
        AutoParcelManager.LIZJ(obj, i, parcel);
        if (this.prefillCard == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.prefillCard.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.qponLandLabelUrlV2);
        parcel.writeMap(this.qponLandingExtra);
        parcel.writeParcelable(this.riskInfos, i);
        parcel.writeInt(this.maskButtonExtraType);
        parcel.writeInt(this.allowTitleClick);
        parcel.writeParcelable(this.doubleColumnFeedbackPanelModel, i);
        parcel.writeByte(this.isUseVisibleTime ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAdBroadcastingControl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.optNativeButtonClickWithBroadcastControl ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.localAssetType);
        parcel.writeByte(this.isHalfScreenLp ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ecomSkuSchema);
        parcel.writeByte(this.feedQCPXShowToast ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.convertWillingnessType);
        parcel.writeStringList(this.convertPopTexts);
        parcel.writeString(this.landingPagePreloadConfig);
        parcel.writeInt(this.productType);
        parcel.writeByte(this.isSoftAdAddClickEvent ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOpenLandingPageSheet ? (byte) 1 : (byte) 0);
        parcel.writeString(this.chattingMessagePageUid);
        parcel.writeString(this.productDetailUrl);
        parcel.writeByte(this.needPreinit ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.platformTrustPageInfo, i);
        parcel.writeString(this.cloudGameOpenUrl);
        parcel.writeInt(this.cloudGameScene);
        parcel.writeInt(this.adClassify);
        parcel.writeParcelable(this.backgroundBoardInfo, i);
        parcel.writeInt(this._isNoCloseEcomWechat);
        parcel.writeTypedList(this.buttonTags);
        parcel.writeString(this.buttonIcon);
        parcel.writeInt(this.useAuroraPortal);
        if (this.brandNonStdProjectId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.brandNonStdProjectId.longValue());
        }
        parcel.writeParcelable(this.auroraPortalResources, i);
        parcel.writeByte(this.lidarMockPreview ? (byte) 1 : (byte) 0);
    }

    public final String getActionExtra() {
        return this.actionExtra;
    }

    public final int getAdAvatarLinkTagStyle() {
        return this.adAvatarLinkTagStyle;
    }

    public final int getAdClassify() {
        return this.adClassify;
    }

    public final AdConvertCommentModel getAdConvertCommentModel() {
        return this.adConvertCommentModel;
    }

    public final long getAdConvertCompomentShowTimestamp() {
        return this.adConvertCompomentShowTimestamp;
    }

    public final AdDislikeModel getAdDislikeModel() {
        return this.adDislikeModel;
    }

    public final String getAdEcomLiveParams() {
        return this.adEcomLiveParams;
    }

    public final AdEventData getAdEventData() {
        return this.adEventData;
    }

    public final AdFeedLynxCard getAdFeedLynxCard() {
        return this.adFeedLynxCard;
    }

    public final List<AdFeedbackCategoryTag> getAdFeedbackCategoryTags() {
        return this.adFeedbackCategoryTags;
    }

    public final int getAdFeedbackPanelStyle() {
        return this.adFeedbackPanelStyle;
    }

    public final List<AdFeedbackTag> getAdFeedbackTags() {
        return this.adFeedbackTags;
    }

    public final AdHintData getAdHintData() {
        return this.adHintData;
    }

    public final Long getAdId() {
        return this.adId;
    }

    public final AdImageInfo getAdImageInfo() {
        return this.adImageInfo;
    }

    public final int getAdLabelStyle() {
        return this.adLabelStyle;
    }

    public final long getAdLogShowTimestamp() {
        return this.adLogShowTimestamp;
    }

    public final List<AdLynxContainerModel> getAdLynxContainerModel() {
        return this.adLynxContainerModel;
    }

    public final String getAdMoreTextual() {
        return this.adMoreTextual;
    }

    public final List<AdFeedbackCategoryTag> getAdNewFeedbackTags() {
        return this.adNewFeedbackTags;
    }

    public final PreviewExtendArea getAdPreviewExtendAreaInfo() {
        return this.adPreviewExtendAreaInfo;
    }

    public final List<AdQpons> getAdQpons() {
        return this.adQpons;
    }

    public final String getAdScene() {
        return this.adScene;
    }

    public final AdSearchOutflowStyleInfo getAdSearchOutflowStyleInfo() {
        return this.adSearchOutflowStyleInfo;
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

    public final int getAdTagPosition() {
        return this.adTagPosition;
    }

    public final int getAdType() {
        return this.adType;
    }

    public final Ads4AdsData getAds4adsData() {
        return this.ads4adsData;
    }

    public final String getAdsWatchLiveString() {
        return this.adsWatchLiveString;
    }

    public final int getAdxCoinCoolSec() {
        return this.adxCoinCoolSec;
    }

    public final AdxCoinTask getAdxCoinTask() {
        return this.adxCoinTask;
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

    public final int getAllowTitleClick() {
        return this.allowTitleClick;
    }

    public final int getAnchor_click_event_type() {
        return this.anchor_click_event_type;
    }

    public final int getAnimationType() {
        return this.animationType;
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

    public final String getAppName() {
        return this.appName;
    }

    public final AppPkgInfo getAppPkgInfo() {
        return this.appPkgInfo;
    }

    public final AppRawData getAppRawData() {
        return this.appRawData;
    }

    public final int getAppletOpenType() {
        return this.appletOpenType;
    }

    public final int getAppletType() {
        return this.appletType;
    }

    public final Long getAppointmentCount() {
        return this.appointmentCount;
    }

    public final String getAppointmentCountText() {
        return this.appointmentCountText;
    }

    public final String getAppointmentFailToast() {
        return this.appointmentFailToast;
    }

    public final boolean getAppointmentStatus() {
        return this.appointmentStatus;
    }

    public final String getAppointmentToast() {
        return this.appointmentToast;
    }

    public final int getAsyncSimilarAdCount() {
        return this.asyncSimilarAdCount;
    }

    public final AuroraPortalResource getAuroraPortalResources() {
        return this.auroraPortalResources;
    }

    public final String getAuthorUrl() {
        return this.authorUrl;
    }

    public final UrlModel getAvatarIcon() {
        return this.avatarIcon;
    }

    public final AvatarPendant getAvatarPendant() {
        return this.avatarPendant;
    }

    public final UrlModel getAvatarUser() {
        return this.avatarUser;
    }

    public final boolean getAwemeLiteSplashCoinSense() {
        return this.awemeLiteSplashCoinSense;
    }

    public final BackgroundBoardInfo getBackgroundBoardInfo() {
        return this.backgroundBoardInfo;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Brand3dModel getBrand3dModel() {
        return this.brand3dModel;
    }

    public final String getBrandComplianceWordColor() {
        return this.brandComplianceWordColor;
    }

    public final Object getBrandCoupon() {
        return this.brandCoupon;
    }

    public final String getBrandIconColor() {
        return this.brandIconColor;
    }

    public final Long getBrandNonStdProjectId() {
        return this.brandNonStdProjectId;
    }

    public final String getBrandWordColor() {
        return this.brandWordColor;
    }

    public final String getButtonIcon() {
        return this.buttonIcon;
    }

    public final long getButtonStyle() {
        return this.buttonStyle;
    }

    public final List<NativeButtonTags> getButtonTags() {
        return this.buttonTags;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getButtonTips() {
        return this.buttonTips;
    }

    public final String getCancelToast() {
        return this.cancelToast;
    }

    public final Map<String, CardStruct> getCardInfos() {
        return this.cardInfos;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getChattingMessagePageUid() {
        return this.chattingMessagePageUid;
    }

    public final UrlModel getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final String getClickedBtnText() {
        return this.clickedBtnText;
    }

    public final String getClickedButtonColor() {
        return this.clickedButtonColor;
    }

    public final String getCloudGameId() {
        return this.cloudGameId;
    }

    public final int getCloudGameJumpType() {
        return this.cloudGameJumpType;
    }

    public final String getCloudGameOpenUrl() {
        return this.cloudGameOpenUrl;
    }

    public final int getCloudGameScene() {
        return this.cloudGameScene;
    }

    public final CommentStruct getCommentArea() {
        return this.commentArea;
    }

    public final String getCommentExtra() {
        return this.commentExtra;
    }

    public final AwemeTextLabelModel getCommentLinkLabel() {
        return this.commentLinkLabel;
    }

    public final List<String> getCommentList() {
        return this.commentList;
    }

    public final AwemeTextLabelModel getCommodityAdLabel() {
        return this.commodityAdLabel;
    }

    public final String getConsultUrl() {
        return this.consultUrl;
    }

    public final UrlModel getContextTrack() {
        return this.contextTrack;
    }

    public final List<String> getConvertPopTexts() {
        return this.convertPopTexts;
    }

    public final ConvertPopupInfo getConvertPopupInfo() {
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

    public final String getDebugInfo() {
        return this.debugInfo;
    }

    public final int getDescMaxLine() {
        return this.descMaxLine;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDirectPlayableType() {
        return this.directPlayableType;
    }

    public final boolean getDisableAutoTrackClick() {
        return this.disableAutoTrackClick;
    }

    public final int getDisableDownloadDialog() {
        return this.disableDownloadDialog;
    }

    public final int getDisableFollowToClick() {
        return this.disableFollowToClick;
    }

    public final Boolean getDisableRevealButton() {
        return this.disableRevealButton;
    }

    public final boolean getDisableShowLinkLabel() {
        return this.disableShowLinkLabel;
    }

    public final String getDislikeExtra() {
        return this.dislikeExtra;
    }

    public final int getDisplayDislikeSeconds() {
        return this.displayDislikeSeconds;
    }

    public final Long getDisplayType() {
        return this.displayType;
    }

    public final DouPlusLinkData getDouPlusLinkData() {
        return this.douPlusLinkData;
    }

    public final int getDouPlusType() {
        return this.douPlusType;
    }

    public final DoubleColumnFeedbackPanelModel getDoubleColumnFeedbackPanelModel() {
        return this.doubleColumnFeedbackPanelModel;
    }

    public final int getDownloadMode() {
        return this.downloadMode;
    }

    public final String getDownloadToast() {
        return this.downloadToast;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final boolean getDrawConvertAreaUseDef() {
        return this.drawConvertAreaUseDef;
    }

    public final DrawData getDrawData() {
        return this.drawData;
    }

    public final String getDrawRewardLivePendantUrl() {
        return this.drawRewardLivePendantUrl;
    }

    public final boolean getDynamicEnable() {
        return this.dynamicEnable;
    }

    public final String getEcomSkuSchema() {
        return this.ecomSkuSchema;
    }

    public final String getEcpRedPack() {
        return this.ecpRedPack;
    }

    public final UrlModel getEffectivePlayTrackUrlList() {
        return this.effectivePlayTrackUrlList;
    }

    public final boolean getEnableSimilarAd() {
        return this.enableSimilarAd;
    }

    public final String getEnterFromAdType() {
        return this.enterFromAdType;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final int getExternalAction() {
        return this.externalAction;
    }

    public final Integer getExtraAdType() {
        return this.extraAdType;
    }

    public final int getExtraEffectivePlayAction() {
        return this.extraEffectivePlayAction;
    }

    public final List<AwemeTextLabelModel> getFeaturedLabel() {
        return this.featuredLabel;
    }

    public final FeedAdPreloadData getFeedAdPreloadData() {
        return this.feedAdPreloadData;
    }

    public final FeedPlayableModel getFeedPlayable() {
        return this.feedPlayable;
    }

    public final boolean getFeedQCPXShowToast() {
        return this.feedQCPXShowToast;
    }

    public final boolean getFeedVideoVREntryHidden() {
        return this.feedVideoVREntryHidden;
    }

    public final String getFeedbackUrl() {
        return this.feedbackUrl;
    }

    public final int getFollowLibraId() {
        return this.followLibraId;
    }

    public final String getFollowNotice() {
        return this.followNotice;
    }

    public final int getFontScaleType() {
        return this.fontScaleType;
    }

    public final String getFormUrl() {
        return this.formUrl;
    }

    public final int getGdSendType() {
        return this.gdSendType;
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

    public final boolean getHasConfirmOrderCenterTips() {
        return this.hasConfirmOrderCenterTips;
    }

    public final boolean getHasShownOrderCenterDialog() {
        return this.hasShownOrderCenterDialog;
    }

    public final int getHideIfExists() {
        return this.hideIfExists;
    }

    public final String getHighLightColor() {
        return this.highLightColor;
    }

    public final List<Position> getHighLightPosition() {
        return this.highLightPosition;
    }

    public final String getHomepageBottomTextual() {
        return this.homepageBottomTextual;
    }

    public final List<UrlModel> getIconImageList() {
        return this.iconImageList;
    }

    public final ImageAdData getImageAdData() {
        return this.imageAdData;
    }

    public final List<UrlModel> getImageList() {
        return this.imageList;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final IndicatorData getIndicatorData() {
        return this.indicatorData;
    }

    public final String getInspireInfoStr() {
        return this.inspireInfoStr;
    }

    public final long getInstancePhoneId() {
        return this.instancePhoneId;
    }

    public final int getInteractionSeconds() {
        return this.interactionSeconds;
    }

    public final InteractiveVideoInfo getInteractiveVideoInfo() {
        return this.interactiveVideoInfo;
    }

    public final List<Long> getItemIdList() {
        return this.itemIdList;
    }

    public final UrlModel getJoyfulEggUrl() {
        return this.joyfulEggUrl;
    }

    public final AwemeTextLabelModel getLabel() {
        return this.label;
    }

    public final String getLandingPageOpenUrl() {
        return this.landingPageOpenUrl;
    }

    public final String getLandingPagePreloadConfig() {
        return this.landingPagePreloadConfig;
    }

    public final int getLandingType() {
        return this.landingType;
    }

    public final int getLeftSlideClickDuration() {
        return this.leftSlideClickDuration;
    }

    public final int getLeftSlideClickType() {
        return this.leftSlideClickType;
    }

    public final boolean getLidarMockPreview() {
        return this.lidarMockPreview;
    }

    public final String getLightWebUrl() {
        return this.lightWebUrl;
    }

    public final AwemeLinkLabel getLinkLabel() {
        return this.linkLabel;
    }

    public final int getLinkMode() {
        return this.linkMode;
    }

    public final String getLive2ImageAnchorId() {
        return this.live2ImageAnchorId;
    }

    public final boolean getLive2ImageIsGoodsDetails() {
        return this.live2ImageIsGoodsDetails;
    }

    public final String getLive2ImageRoomId() {
        return this.live2ImageRoomId;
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

    public final int getLiveCardStyle() {
        return this.liveCardStyle;
    }

    public final int getLiveCardType() {
        return this.liveCardType;
    }

    public final String getLiveGroupId() {
        return this.liveGroupId;
    }

    public final String getLiveProductId() {
        return this.liveProductId;
    }

    public final int getLiveShowType() {
        return this.liveShowType;
    }

    public final int getLocalAssetType() {
        return this.localAssetType;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final List<String> getLokiComponents() {
        return this.lokiComponents;
    }

    public final String getLynxButtonUrl() {
        return this.lynxButtonUrl;
    }

    public final String getLynxRawData() {
        return this.lynxRawData;
    }

    public final LynxResourcePreload getLynxResourcePreload() {
        return this.lynxResourcePreload;
    }

    public final String getLynxWebBottomButton() {
        return this.lynxWebBottomButton;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final int getMaskAutoShowWebType() {
        return this.maskAutoShowWebType;
    }

    public final int getMaskButtonExtraType() {
        return this.maskButtonExtraType;
    }

    public final int getMaskCountdown() {
        return this.maskCountdown;
    }

    public final int getMaskFormStyle() {
        return this.maskFormStyle;
    }

    public final String getMaskGuideText() {
        return this.maskGuideText;
    }

    public final SignalLaunchMatchInfo getMatchInfo() {
        return this.matchInfo;
    }

    public final String getMicroAppId() {
        return this.microAppId;
    }

    public final String getMicroAppUrl() {
        return this.microAppUrl;
    }

    @Deprecated(message = "")
    public final int getMobShowCount() {
        return this.mobShowCount;
    }

    public final int getModelPredictSecond() {
        return this.modelPredictSecond;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final NationalTask getNationalTask() {
        return this.nationalTask;
    }

    public final NativeAnchorInfo getNativeAnchorInfo() {
        return this.nativeAnchorInfo;
    }

    public final NativeCardInfo getNativeCardInfo() {
        return this.nativeCardInfo;
    }

    public final int getNativeCardType() {
        return this.nativeCardType;
    }

    public final String getNativeSiteAdInfo() {
        return this.nativeSiteAdInfo;
    }

    public final NativeSiteConfig getNativeSiteConfig() {
        return this.nativeSiteConfig;
    }

    public final NativeSiteConfigH5 getNativeSiteConfigH5() {
        return this.nativeSiteConfigH5;
    }

    public final int getNativeType() {
        return this.nativeType;
    }

    public final boolean getNeedPreinit() {
        return this.needPreinit;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final List<OpenUrlModel> getOpenUrls() {
        return this.openUrls;
    }

    public final boolean getOptNativeButtonClickWithBroadcastControl() {
        return this.optNativeButtonClickWithBroadcastControl;
    }

    public final String getOriginPrice() {
        return this.originPrice;
    }

    public final int getOriginalSystemOrigin() {
        return this.originalSystemOrigin;
    }

    public final int getOutFlowButtonStyle() {
        return this.outFlowButtonStyle;
    }

    public final OutflowBtnInfo getOutflowBtnInfo() {
        return this.outflowBtnInfo;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPageFrom() {
        return this.pageFrom;
    }

    public final String getPendantMainText() {
        return this.pendantMainText;
    }

    public final String getPendantSubText() {
        return this.pendantSubText;
    }

    public final String getPhoneKey() {
        return this.phoneKey;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final UrlModel getPicUrl() {
        return this.picUrl;
    }

    public final PkgInfos getPkgInfos() {
        return this.pkgInfos;
    }

    public final int getPlantGrassType() {
        return this.plantGrassType;
    }

    public final PlatformTrustPageInfo getPlatformTrustPageInfo() {
        return this.platformTrustPageInfo;
    }

    public final AwemePlayFunModel getPlayFunModel() {
        return this.playFunModel;
    }

    public final UrlModel getPlayOverTrackUrlList() {
        return this.playOverTrackUrlList;
    }

    public final UrlModel getPlayTrackUrlList() {
        return this.playTrackUrlList;
    }

    public final PlayableLandPageConfig getPlayableLandPageConfig() {
        return this.playableLandPageConfig;
    }

    public final String getPlayableText() {
        return this.playableText;
    }

    public final Boolean getPrefillCard() {
        return this.prefillCard;
    }

    public final PreloadData getPreloadData() {
        return this.preloadData;
    }

    public final int getPreloadWeb() {
        return this.preloadWeb;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPrivateLetterUrl() {
        return this.privateLetterUrl;
    }

    public final String getProductDetailUrl() {
        return this.productDetailUrl;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getProductType() {
        return this.productType;
    }

    public final int getProfileReplaceLabel() {
        return this.profileReplaceLabel;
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

    public final String getQponLandLabelUrlV2() {
        return this.qponLandLabelUrlV2;
    }

    public final Map<String, Object> getQponLandingExtra() {
        return this.qponLandingExtra;
    }

    public final String getQponLandingLabelUrl() {
        return this.qponLandingLabelUrl;
    }

    public final String getQponLandingLightUrl() {
        return this.qponLandingLightUrl;
    }

    public final float getQponLightHeadHeight() {
        return this.qponLightHeadHeight;
    }

    public final String getQponLightRawData() {
        return this.qponLightRawData;
    }

    public final String getQponLightUrl() {
        return this.qponLightUrl;
    }

    public final int getQponPopupRatio() {
        return this.qponPopupRatio;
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

    public final String getRecommendTitle() {
        return this.recommendTitle;
    }

    public final String getRedMpUrl() {
        return this.redMpUrl;
    }

    public final String getRedOpenUrl() {
        return this.redOpenUrl;
    }

    public final int getRedSourceType() {
        return this.redSourceType;
    }

    public final String getRedSourceUrl() {
        return this.redSourceUrl;
    }

    public final String getRedUrl() {
        return this.redUrl;
    }

    public final int getReportAdType() {
        return this.reportAdType;
    }

    public final int getReportShowType() {
        return this.reportShowType;
    }

    public final AwemeRiskModel getRiskInfos() {
        return this.riskInfos;
    }

    public final String getSchemaName() {
        return this.schemaName;
    }

    public final SearchData getSearchAdData() {
        return this.searchAdData;
    }

    public final SearchAdEggData getSearchAdEggData() {
        return this.searchAdEggData;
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

    public final TopSearchParam getSearchBarParam() {
        return this.searchBarParam;
    }

    public final boolean getSearchCardAllowDspAutoJump() {
        return this.searchCardAllowDspAutoJump;
    }

    public final String getSearchDoubleColumnTemplateUrl() {
        return this.searchDoubleColumnTemplateUrl;
    }

    public final SearchEnterLiveInfo getSearchEnterLiveTitleInfo() {
        return this.searchEnterLiveTitleInfo;
    }

    public final String getSearchKeyWord() {
        return this.searchKeyWord;
    }

    public final SearchOutflowAppInfoStyle getSearchOutflowAppInfoStyle() {
        return this.searchOutflowAppInfoStyle;
    }

    public final int getSearchWordType() {
        return this.searchWordType;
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

    public final String getShopAdData() {
        return this.shopAdData;
    }

    public final SearchShopInfo getShopInfo() {
        return this.shopInfo;
    }

    public final Boolean getShouldMigrateNative() {
        return this.shouldMigrateNative;
    }

    public final boolean getShowAdFeedbackMaskGuide() {
        return this.showAdFeedbackMaskGuide;
    }

    public final Boolean getShowAdLabel() {
        return this.showAdLabel;
    }

    public final int getShowAttachMaterial() {
        return this.showAttachMaterial;
    }

    public final int getShowButtonColorSeconds() {
        return this.showButtonColorSeconds;
    }

    public final int getShowButtonSeconds() {
        return this.showButtonSeconds;
    }

    public final int getShowLabelRows() {
        return this.showLabelRows;
    }

    public final int getShowLabelSeconds() {
        return this.showLabelSeconds;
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

    public final int getShowPoiDeilSeconds() {
        return this.showPoiDeilSeconds;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getSimilarExtra() {
        return this.similarExtra;
    }

    public final SimplePromotion getSimplePromotion() {
        return this.simplePromotion;
    }

    public final int getSlideAction() {
        return this.slideAction;
    }

    public final String getSource() {
        return this.source;
    }

    public final AwemeSplashInfo getSplashInfo() {
        return this.splashInfo;
    }

    public final int getStock_type() {
        return this.stock_type;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final SummerCharge getSummerCharge() {
        return this.summerCharge;
    }

    public final int getSystemOrigin() {
        return this.systemOrigin;
    }

    public final AwemeTextLabelModel getTicketLabel() {
        return this.ticketLabel;
    }

    public final int getTipsType() {
        return this.tipsType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTopAdsInspireType() {
        return this.topAdsInspireType;
    }

    public final String getTopTitle() {
        return this.topTitle;
    }

    public final float getTopadsInspireDuration() {
        return this.topadsInspireDuration;
    }

    public final int getTopadsInspireInterval() {
        return this.topadsInspireInterval;
    }

    public final int getTopadsInspireNum() {
        return this.topadsInspireNum;
    }

    public final UrlModel getTrackUrlList() {
        return this.trackUrlList;
    }

    public final TransitionEggInfo getTransitionEggInfo() {
        return this.transitionEggInfo;
    }

    public final TwistInfo getTwistInfo() {
        return this.twistInfo;
    }

    public final String getType() {
        return this.type;
    }

    public final int getUseAuroraPortal() {
        return this.useAuroraPortal;
    }

    public final boolean getUseOrdinaryWeb() {
        return this.useOrdinaryWeb;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Video getVideoInfo() {
        return this.videoInfo;
    }

    public final List<SearchAdVideoLabel> getVideoLabels() {
        return this.videoLabels;
    }

    public final List<Video> getVideoList() {
        return this.videoList;
    }

    public final String getVideoProductId() {
        return this.videoProductId;
    }

    public final Long getVideoTranspose() {
        return this.videoTranspose;
    }

    public final AwemeTextLabelModel getWaterfallLabel() {
        return this.waterfallLabel;
    }

    public final WeChatMiniAppInfo getWeChatMiniAppInfo() {
        return this.weChatMiniAppInfo;
    }

    public final String getWebInspector() {
        return this.webInspector;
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

    public final int getWebviewPannelStyle() {
        return this.webviewPannelStyle;
    }

    public final int getWebviewProgressBar() {
        return this.webviewProgressBar;
    }

    public final int getWebviewType() {
        return this.webviewType;
    }

    public final String getWhiteHighLightColor() {
        return this.whiteHighLightColor;
    }

    public final String get_appCategory() {
        return this._appCategory;
    }

    public final String get_appLike() {
        return this._appLike;
    }

    public final Float get_effectivePlayTime() {
        return this._effectivePlayTime;
    }

    public final int get_enableDescClick() {
        return this._enableDescClick;
    }

    public final int isAckAction() {
        return this.isAckAction;
    }

    public final boolean isAdBroadcastingControl() {
        return this.isAdBroadcastingControl;
    }

    public final boolean isAdPoiControl() {
        return this.isAdPoiControl;
    }

    public final boolean isAdxCoinLiveAd() {
        return this.isAdxCoinLiveAd;
    }

    public final int isAigc() {
        return this.isAigc;
    }

    public final boolean isAllowDspAutoJump() {
        return this.isAllowDspAutoJump;
    }

    public final boolean isAwemeLiteSplashLowTransfer() {
        return this.isAwemeLiteSplashLowTransfer;
    }

    public final boolean isCardOnceClick() {
        return this.isCardOnceClick;
    }

    public final boolean isCloseRoomIcon() {
        return this.isCloseRoomIcon;
    }

    public final boolean isCommentAreaSwitch() {
        return this.isCommentAreaSwitch;
    }

    public final boolean isContextTrackSent() {
        return this.a;
    }

    public final boolean isDisableAdLink() {
        return this.isDisableAdLink;
    }

    public final boolean isDisableUserprofileAdLabel() {
        return this.isDisableUserprofileAdLabel;
    }

    public final boolean isDisplayDislike() {
        return this.isDisplayDislike;
    }

    public final boolean isDoubleStock() {
        return this.isDoubleStock;
    }

    public final boolean isDsp() {
        return this.isDsp;
    }

    public final boolean isEcpLive() {
        return this.isEcpLive;
    }

    public final boolean isEnableFilterSameVideo() {
        return this.isEnableFilterSameVideo;
    }

    public final boolean isEnableNativeAdCommentSort() {
        return this.isEnableNativeAdCommentSort;
    }

    public final boolean isEnableWebReport() {
        return this.isEnableWebReport;
    }

    public final boolean isEnterRoom() {
        return this.isEnterRoom;
    }

    public final boolean isFeedPlayable() {
        return this.isFeedPlayable;
    }

    public final boolean isForceOpenUrl() {
        return this.isForceOpenUrl;
    }

    public final boolean isHasConvertHistory() {
        return this.isHasConvertHistory;
    }

    public final boolean isHeadEnterRoom() {
        return this.isHeadEnterRoom;
    }

    public final boolean isHideTimeStamp() {
        return this.isHideTimeStamp;
    }

    public final boolean isHideWebButton() {
        return this.isHideWebButton;
    }

    public final boolean isInteractiveVideo() {
        return this.isInteractiveVideo;
    }

    public final boolean isLiveEnd() {
        return this.isLiveEnd;
    }

    public final boolean isNewDislikeInteractiveMode() {
        return this.isNewDislikeInteractiveMode;
    }

    public final boolean isOpenGoodsDetail() {
        return this.isOpenGoodsDetail;
    }

    public final boolean isOpenLandingPageSheet() {
        return this.isOpenLandingPageSheet;
    }

    public final boolean isPreview() {
        return this.isPreview;
    }

    public final boolean isQuickSlideInBlackList() {
        return this.isQuickSlideInBlackList;
    }

    public final boolean isRealAuthor() {
        return this.isRealAuthor;
    }

    public final boolean isReportEnable() {
        return this.isReportEnable;
    }

    public final boolean isSearchFirstLocalLiveAd() {
        return this.isSearchFirstLocalLiveAd;
    }

    public final boolean isSearchInOpenLandingDetail() {
        return this.isSearchInOpenLandingDetail;
    }

    public final boolean isShowAdAfterInteraction() {
        return this.isShowAdAfterInteraction;
    }

    public final boolean isShowRelatedSearchArea() {
        return this.isShowRelatedSearchArea;
    }

    public final boolean isShowSearchAdSpot() {
        return this.isShowSearchAdSpot;
    }

    public final boolean isSoftAdAddClickEvent() {
        return this.isSoftAdAddClickEvent;
    }

    public final boolean isUseDefaultColor() {
        return this.isUseDefaultColor;
    }

    public final boolean isUseGoodsDetail() {
        return this.isUseGoodsDetail;
    }

    public final boolean isUseOpenUrl() {
        return this.isUseOpenUrl;
    }

    public final boolean isUseVisibleTime() {
        return this.isUseVisibleTime;
    }

    public final boolean isWhiteAd() {
        return this.isWhiteAd;
    }

    public final boolean showAdFeedbackMaskGuideEnable() {
        return this.showAdFeedbackMaskGuide;
    }

    public AwemeRawAd(Parcel parcel) {
        this.appName = "";
        this.appInstall = "";
        this.disableDownloadDialog = 1;
        this.searchCardAllowDspAutoJump = true;
        this.isEnableFilterSameVideo = true;
        this.pageFrom = "";
        this.topAdsInspireType = -1;
        this.feedListType = -1;
        this.isFirstShow = true;
        this.adSceneMark = "DEFAULT";
        this.disableRevealButton = Boolean.FALSE;
        this.searchWordsSugSeconds = -999;
        this.hasConfirmOrderCenterTips = true;
        this.rit = -1;
        this.groupType = -1;
        this.modelPredictSecond = -1;
        this.buttonIcon = "";
        this.useAuroraPortal = -1;
        if (parcel.readByte() == 0) {
            this.adId = null;
        } else {
            this.adId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.groupId = null;
        } else {
            this.groupId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.creativeId = null;
        } else {
            this.creativeId = Long.valueOf(parcel.readLong());
        }
        this.type = parcel.readString();
        this.adType = parcel.readInt();
        this.source = parcel.readString();
        this.logExtra = parcel.readString();
        this.webUrl = parcel.readString();
        this.landingPageOpenUrl = parcel.readString();
        this.title = parcel.readString();
        this.webTitle = parcel.readString();
        this.topTitle = parcel.readString();
        this._enableDescClick = parcel.readInt();
        this.appName = parcel.readString();
        this.buttonText = parcel.readString();
        this.clickTrackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.trackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.downloadUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.displayType = null;
        } else {
            this.displayType = Long.valueOf(parcel.readLong());
        }
        Parcelable.Creator<UrlModel> creator = UrlModel.CREATOR;
        this.imageList = parcel.createTypedArrayList(creator);
        this.imageAdData = (ImageAdData) parcel.readParcelable(ImageAdData.class.getClassLoader());
        this.lokiComponents = parcel.createStringArrayList();
        this.isPreview = parcel.readByte() != 0;
        this.isShowSearchAdSpot = parcel.readByte() != 0;
        this.appIcon = parcel.readString();
        this.isForceOpenUrl = parcel.readByte() != 0;
        this.openUrl = parcel.readString();
        this.openUrls = parcel.createTypedArrayList(OpenUrlModel.CREATOR);
        this.quickAppUrl = parcel.readString();
        this._appLike = parcel.readString();
        this.appInstall = parcel.readString();
        this.isAdPoiControl = parcel.readByte() != 0;
        this.showPoiDeilSeconds = parcel.readInt();
        this.webType = parcel.readInt();
        this.adScene = parcel.readString();
        this.debugInfo = parcel.readString();
        this.outFlowButtonStyle = parcel.readInt();
        this.profileReplaceLabel = parcel.readInt();
        this.twistInfo = (TwistInfo) parcel.readParcelable(TwistInfo.class.getClassLoader());
        this._appCategory = parcel.readString();
        this.isUseDefaultColor = parcel.readByte() != 0;
        this.packageName = parcel.readString();
        this.description = parcel.readString();
        this.showButtonSeconds = parcel.readInt();
        this.showButtonColorSeconds = parcel.readInt();
        this.adTagPosition = parcel.readInt();
        this.learnMoreBgColor = parcel.readString();
        this.feedbackUrl = parcel.readString();
        this.isHideTimeStamp = parcel.readByte() != 0;
        this.hideIfExists = parcel.readInt();
        this.linkMode = parcel.readInt();
        this.downloadMode = parcel.readInt();
        this.mSupportMultiple = parcel.readInt();
        this.disableDownloadDialog = parcel.readInt();
        this.effectivePlayTrackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.playOverTrackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.playTrackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this._effectivePlayTime = null;
        } else {
            this._effectivePlayTime = Float.valueOf(parcel.readFloat());
        }
        if (parcel.readByte() == 0) {
            this.videoTranspose = null;
        } else {
            this.videoTranspose = Long.valueOf(parcel.readLong());
        }
        this.nativeCardType = parcel.readInt();
        this.liveCardType = parcel.readInt();
        this.showMaskRecycle = parcel.readByte() != 0;
        this.showMaskTimes = parcel.readInt();
        this.showOutflowMaskTimes = parcel.readInt();
        this.adImageInfo = (AdImageInfo) parcel.readParcelable(AdImageInfo.class.getClassLoader());
        this.searchKeyWord = parcel.readString();
        this.animationType = parcel.readInt();
        this.slideAction = parcel.readInt();
        this.phoneNumber = parcel.readString();
        this.phoneKey = parcel.readString();
        this.instancePhoneId = parcel.readLong();
        this.formUrl = parcel.readString();
        this.isDsp = parcel.readByte() != 0;
        this.maskFormStyle = parcel.readInt();
        this.commentArea = (CommentStruct) parcel.readParcelable(CommentStruct.class.getClassLoader());
        this.isCommentAreaSwitch = parcel.readByte() != 0;
        this.systemOrigin = parcel.readInt();
        this.douPlusType = parcel.readInt();
        this.stock_type = parcel.readInt();
        this.anchor_click_event_type = parcel.readInt();
        this.isDoubleStock = parcel.readByte() != 0;
        this.secRenQiBaoBuyerId = parcel.readString();
        this.secDouPlusBuyerId = parcel.readString();
        this.redSourceType = parcel.readInt();
        this.redSourceUrl = parcel.readString();
        this.redUrl = parcel.readString();
        this.redMpUrl = parcel.readString();
        this.iconImageList = parcel.createTypedArrayList(creator);
        this.redOpenUrl = parcel.readString();
        this.adMoreTextual = parcel.readString();
        this.homepageBottomTextual = parcel.readString();
        this.label = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.commentLinkLabel = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.waterfallLabel = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.adsWatchLiveString = parcel.readString();
        this.commodityAdLabel = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.linkLabel = (AwemeLinkLabel) parcel.readParcelable(AwemeLinkLabel.class.getClassLoader());
        this.isDisableAdLink = parcel.readByte() != 0;
        this.isDisableUserprofileAdLabel = parcel.readByte() != 0;
        this.isShowAdAfterInteraction = parcel.readByte() != 0;
        this.interactionSeconds = parcel.readInt();
        this.isAllowDspAutoJump = parcel.readByte() != 0;
        this.searchCardAllowDspAutoJump = parcel.readByte() != 0;
        this.buttonStyle = parcel.readLong();
        this.playableText = parcel.readString();
        this.playableLandPageConfig = (PlayableLandPageConfig) parcel.readParcelable(PlayableLandPageConfig.class.getClassLoader());
        this.isReportEnable = parcel.readByte() != 0;
        this.isDisplayDislike = parcel.readByte() != 0;
        this.displayDislikeSeconds = parcel.readInt();
        this.dislikeExtra = parcel.readString();
        this.pricingType = parcel.readInt();
        this.convertContentType = parcel.readInt();
        this.cardInfos = parcel.readHashMap(AwemeRawAd.class.getClassLoader());
        this.isEnableFilterSameVideo = parcel.readByte() != 0;
        this.liveProductId = parcel.readString();
        this.videoProductId = parcel.readString();
        this.consultUrl = parcel.readString();
        this.privateLetterUrl = parcel.readString();
        this.schemaName = parcel.readString();
        this.tipsType = parcel.readInt();
        this.disableAutoTrackClick = parcel.readByte() != 0;
        this.pageFrom = parcel.readString();
        this.avatarUser = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.price = parcel.readString();
        this.originPrice = parcel.readString();
        this.showType = parcel.readInt();
        this.music = (Music) parcel.readParcelable(Music.class.getClassLoader());
        this.useOrdinaryWeb = parcel.readByte() != 0;
        this.splashInfo = (AwemeSplashInfo) parcel.readParcelable(AwemeSplashInfo.class.getClassLoader());
        this.topAdsInspireType = parcel.readInt();
        this.topadsInspireDuration = parcel.readFloat();
        this.topadsInspireInterval = parcel.readInt();
        this.awemeLiteSplashCoinSense = parcel.readByte() != 0;
        this.isAwemeLiteSplashLowTransfer = parcel.readByte() != 0;
        this.topadsInspireNum = parcel.readInt();
        this.maskGuideText = parcel.readString();
        this.pendantMainText = parcel.readString();
        this.pendantSubText = parcel.readString();
        this.canInspire = parcel.readByte() != 0;
        this.extraEffectivePlayAction = parcel.readInt();
        this.douPlusLinkData = (DouPlusLinkData) parcel.readParcelable(DouPlusLinkData.class.getClassLoader());
        this.nativeCardInfo = (NativeCardInfo) parcel.readParcelable(NativeCardInfo.class.getClassLoader());
        this.liveAdType = parcel.readInt();
        this.enterFromMerge = parcel.readString();
        this.enterFromAdType = parcel.readString();
        this.channelName = parcel.readString();
        this.microAppUrl = parcel.readString();
        this.microAppId = parcel.readString();
        this.preloadWeb = parcel.readInt();
        this.preloadData = (PreloadData) parcel.readParcelable(PreloadData.class.getClassLoader());
        this.adHintData = (AdHintData) parcel.readParcelable(AdHintData.class.getClassLoader());
        this.prefetchHtml = parcel.readInt();
        this.adSourceType = parcel.readInt();
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.isEnableWebReport = parcel.readByte() != 0;
        this.playFunModel = (AwemePlayFunModel) parcel.readParcelable(AwemePlayFunModel.class.getClassLoader());
        this.cloudGameId = parcel.readString();
        this.cloudGameJumpType = parcel.readInt();
        this.cloudGameDirection = parcel.readInt();
        this.appPkgInfo = (AppPkgInfo) parcel.readParcelable(AppPkgInfo.class.getClassLoader());
        this.showLynxCard = parcel.readInt();
        this.lynxRawData = parcel.readString();
        if (parcel.readByte() == 0) {
            this.shouldMigrateNative = null;
        } else {
            this.shouldMigrateNative = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.searchDoubleColumnTemplateUrl = parcel.readString();
        this.lynxWebBottomButton = parcel.readString();
        this.lynxButtonUrl = parcel.readString();
        this.adLynxContainerModel = parcel.createTypedArrayList(AdLynxContainerModel.CREATOR);
        this.adSearchOutflowStyleInfo = (AdSearchOutflowStyleInfo) parcel.readParcelable(AdSearchOutflowStyleInfo.class.getClassLoader());
        this.videoLabels = parcel.createTypedArrayList(SearchAdVideoLabel.CREATOR);
        this.appletType = parcel.readInt();
        this.appletOpenType = parcel.readInt();
        this.commentList = parcel.createStringArrayList();
        this.adFeedbackTags = parcel.createTypedArrayList(AdFeedbackTag.CREATOR);
        Parcelable.Creator<AdFeedbackCategoryTag> creator2 = AdFeedbackCategoryTag.CREATOR;
        this.adNewFeedbackTags = parcel.createTypedArrayList(creator2);
        this.isNewDislikeInteractiveMode = parcel.readByte() != 0;
        this.adFeedbackCategoryTags = parcel.createTypedArrayList(creator2);
        this.adLabelStyle = parcel.readInt();
        this.showAdFeedbackMaskGuide = parcel.readByte() != 0;
        this.adFeedbackPanelStyle = parcel.readInt();
        this.webInspector = parcel.readString();
        this.getAdTime = parcel.readInt();
        this.appRawData = (AppRawData) parcel.readParcelable(AppRawData.class.getClassLoader());
        this.couponToken = parcel.readString();
        this.productId = parcel.readString();
        this.followLibraId = parcel.readInt();
        this.followNotice = parcel.readString();
        this.realUserProfileAdType = parcel.readInt();
        this.isUseGoodsDetail = parcel.readByte() != 0;
        this.profileWithInAppPopup = parcel.readByte() != 0;
        this.isSearchInOpenLandingDetail = parcel.readByte() != 0;
        this.isOpenGoodsDetail = parcel.readByte() != 0;
        this.contextTrack = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.disableFollowToClick = parcel.readInt();
        this._isPreloadExtraWeb = parcel.readInt();
        this.webviewType = parcel.readInt();
        this.lightWebUrl = parcel.readString();
        this.profileWithWebview = parcel.readInt();
        this.profileWithIM = parcel.readInt();
        this.liveRoom = parcel.readInt();
        this.isHeadEnterRoom = parcel.readByte() != 0;
        this.webviewProgressBar = parcel.readInt();
        this.authorUrl = parcel.readString();
        this.actionExtra = parcel.readString();
        this.liveActionExtra = parcel.readString();
        this.backgroundColor = parcel.readString();
        this.showLabelRows = parcel.readInt();
        this.commentExtra = parcel.readString();
        this.isHideWebButton = parcel.readByte() != 0;
        this.reportAdType = parcel.readInt();
        this.reportShowType = parcel.readInt();
        this.leftSlideClickDuration = parcel.readInt();
        this.leftSlideClickType = parcel.readInt();
        this.adAvatarLinkTagStyle = parcel.readInt();
        this.isAckAction = parcel.readInt();
        this.getAdStatus = parcel.readInt();
        this.recommendExtra = parcel.readString();
        this.highLightColor = parcel.readString();
        this.whiteHighLightColor = parcel.readString();
        this.highLightPosition = parcel.createTypedArrayList(Position.CREATOR);
        this.disableShowLinkLabel = parcel.readByte() != 0;
        this.shopAdData = parcel.readString();
        this.indicatorData = (IndicatorData) parcel.readParcelable(IndicatorData.class.getClassLoader());
        this.nativeSiteConfig = (NativeSiteConfig) parcel.readParcelable(NativeSiteConfig.class.getClassLoader());
        this.nativeSiteAdInfo = parcel.readString();
        this.appData = parcel.readString();
        this.webviewPannelStyle = parcel.readInt();
        this.featuredLabel = parcel.createTypedArrayList(AwemeTextLabelModel.CREATOR);
        this.showLabelSeconds = parcel.readInt();
        this.videoList = parcel.createTypedArrayList(Video.CREATOR);
        this.adDislikeModel = (AdDislikeModel) parcel.readParcelable(AdDislikeModel.class.getClassLoader());
        this.buttonTips = parcel.readString();
        this.simplePromotion = (SimplePromotion) parcel.readParcelable(SimplePromotion.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.appointmentCount = null;
        } else {
            this.appointmentCount = Long.valueOf(parcel.readLong());
        }
        this.appointmentStatus = parcel.readByte() != 0;
        this.appointmentToast = parcel.readString();
        this.cancelToast = parcel.readString();
        this.picUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.outflowBtnInfo = (OutflowBtnInfo) parcel.readParcelable(OutflowBtnInfo.class.getClassLoader());
        this.appointmentFailToast = parcel.readString();
        this.liveGroupId = parcel.readString();
        this.showAttachMaterial = parcel.readInt();
        this.recommendTitle = parcel.readString();
        if (parcel.readByte() == 0) {
            this.extraAdType = null;
        } else {
            this.extraAdType = Integer.valueOf(parcel.readInt());
        }
        this.clickedBtnText = parcel.readString();
        this.clickedButtonColor = parcel.readString();
        this.liveShowType = parcel.readInt();
        this.adStyleType = parcel.readInt();
        this.pkgInfos = (PkgInfos) parcel.readParcelable(PkgInfos.class.getClassLoader());
        this.videoPlayerType = parcel.readInt();
        this.nativeType = parcel.readInt();
        this.itemIdList = parcel.readArrayList(AwemeRawAd.class.getClassLoader());
        this.adQpons = parcel.createTypedArrayList(AdQpons.CREATOR);
        this.clientAdsStrategy = (ClientAdsStrategy) parcel.readParcelable(ClientAdsStrategy.class.getClassLoader());
        this.searchAdEggData = (SearchAdEggData) parcel.readParcelable(SearchAdEggData.class.getClassLoader());
        this.brand3dModel = (Brand3dModel) parcel.readParcelable(Brand3dModel.class.getClassLoader());
        this.searchOutflowAppInfoStyle = (SearchOutflowAppInfoStyle) parcel.readParcelable(SearchOutflowAppInfoStyle.class.getClassLoader());
        this.isCloseRoomIcon = parcel.readByte() != 0;
        this.downloadToast = parcel.readString();
        this.isWhiteAd = parcel.readByte() != 0;
        this.qponLandingLightUrl = parcel.readString();
        this.qponLandingLabelUrl = parcel.readString();
        this.qponLightUrl = parcel.readString();
        this.qponLightRawData = parcel.readString();
        this.qponLightHeadHeight = parcel.readFloat();
        this.qponPopupRatio = parcel.readInt();
        this.isEnterRoom = parcel.readByte() != 0;
        this.maskCountdown = parcel.readInt();
        this.matchInfo = (SignalLaunchMatchInfo) parcel.readParcelable(SignalLaunchMatchInfo.class.getClassLoader());
        this.ecpRedPack = parcel.readString();
        this.isQuickSlideInBlackList = parcel.readByte() != 0;
        this.joyfulEggUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.nativeSiteConfigH5 = (NativeSiteConfigH5) parcel.readParcelable(NativeSiteConfigH5.class.getClassLoader());
        this.brandWordColor = parcel.readString();
        this.brandComplianceWordColor = parcel.readString();
        this.brandIconColor = parcel.readString();
        if (parcel.readByte() == 0) {
            this.customerId = null;
        } else {
            this.customerId = Long.valueOf(parcel.readLong());
        }
        this.videoId = parcel.readString();
        this.searchAfterPushingEnable = parcel.readInt();
        this.searchAfterPushingScene = parcel.readInt();
        this.searchAfterPushingAnim = parcel.readInt();
        this.isEnableNativeAdCommentSort = parcel.readByte() != 0;
        this.shopInfo = (SearchShopInfo) parcel.readParcelable(SearchShopInfo.class.getClassLoader());
        this.mainTitle = parcel.readString();
        this.subTitle = parcel.readString();
        this.liveActivityExtra = parcel.readString();
        this.adEcomLiveParams = parcel.readString();
        this.ticketLabel = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.appointmentCountText = parcel.readString();
        this.searchEnterLiveTitleInfo = (SearchEnterLiveInfo) parcel.readParcelable(SearchEnterLiveInfo.class.getClassLoader());
        this.weChatMiniAppInfo = (WeChatMiniAppInfo) parcel.readParcelable(WeChatMiniAppInfo.class.getClassLoader());
        this.isUseOpenUrl = parcel.readByte() != 0;
        this.summerCharge = (SummerCharge) parcel.readParcelable(SummerCharge.class.getClassLoader());
        this.lynxResourcePreload = (LynxResourcePreload) parcel.readParcelable(LynxResourcePreload.class.getClassLoader());
        this.transitionEggInfo = (TransitionEggInfo) parcel.readParcelable(TransitionEggInfo.class.getClassLoader());
        this.isInteractiveVideo = parcel.readByte() != 0;
        this.interactiveVideoInfo = (InteractiveVideoInfo) parcel.readParcelable(InteractiveVideoInfo.class.getClassLoader());
        this.isFeedPlayable = parcel.readByte() != 0;
        this.directPlayableType = parcel.readInt();
        this.feedPlayable = (FeedPlayableModel) parcel.readParcelable(FeedPlayableModel.class.getClassLoader());
        this.adFeedLynxCard = (AdFeedLynxCard) parcel.readParcelable(AdFeedLynxCard.class.getClassLoader());
        this.adSwitchStatus = parcel.readInt();
        this.isCardOnceClick = parcel.readByte() != 0;
        this.inspireInfoStr = parcel.readString();
        this.inspireInfo = (InspireInfo) parcel.readParcelable(InspireInfo.class.getClassLoader());
        this.drawData = (DrawData) parcel.readParcelable(DrawData.class.getClassLoader());
        this.searchAlbumParams = (SearchAlbumParams) parcel.readParcelable(SearchAlbumParams.class.getClassLoader());
        this.originalSystemOrigin = parcel.readInt();
        this.liveCardStyle = parcel.readInt();
        this.isShowRelatedSearchArea = parcel.readByte() != 0;
        this.live2ImageIsGoodsDetails = parcel.readByte() != 0;
        this.live2ImageRoomId = parcel.readString();
        this.live2ImageAnchorId = parcel.readString();
        this.isRealAuthor = parcel.readByte() != 0;
        this.isEcpLive = parcel.readByte() != 0;
        this.externalAction = parcel.readInt();
        this.landingType = parcel.readInt();
        this.videoInfo = (Video) parcel.readParcelable(Video.class.getClassLoader());
        this.isSearchFirstLocalLiveAd = parcel.readByte() != 0;
        this.ads4adsData = (Ads4AdsData) parcel.readParcelable(Ads4AdsData.class.getClassLoader());
        this.isHasConvertHistory = parcel.readByte() != 0;
        this.enableSimilarAd = parcel.readByte() != 0;
        this.similarExtra = parcel.readString();
        this.gdSendType = parcel.readInt();
        this.asyncSimilarAdCount = parcel.readInt();
        this.nativeAnchorInfo = (NativeAnchorInfo) parcel.readParcelable(NativeAnchorInfo.class.getClassLoader());
        this.mSimilarAdInfo = (SimilarAdInfo) parcel.readParcelable(SimilarAdInfo.class.getClassLoader());
        this.convertPopupInfo = (ConvertPopupInfo) parcel.readParcelable(ConvertPopupInfo.class.getClassLoader());
        this.adConvertCommentModel = (AdConvertCommentModel) parcel.readParcelable(AdConvertCommentModel.class.getClassLoader());
        this.feedAdPreloadData = (FeedAdPreloadData) parcel.readParcelable(FeedAdPreloadData.class.getClassLoader());
        this.searchAdData = (SearchData) parcel.readParcelable(SearchData.class.getClassLoader());
        this.avatarPendant = (AvatarPendant) parcel.readParcelable(AvatarPendant.class.getClassLoader());
        this.adPreviewExtendAreaInfo = (PreviewExtendArea) parcel.readParcelable(PreviewExtendArea.class.getClassLoader());
        this.maskAutoShowWebType = parcel.readInt();
        this.isAigc = parcel.readInt();
        this.aigcTag = parcel.readString();
        this.aigcLabel = parcel.readString();
        this.drawRewardLivePendantUrl = parcel.readString();
        this.feedVideoVREntryHidden = parcel.readByte() != 0;
        this.searchBarParam = (TopSearchParam) parcel.readParcelable(TopSearchParam.class.getClassLoader());
        this.searchWordType = parcel.readInt();
        this.plantGrassType = parcel.readInt();
        this.fontScaleType = parcel.readInt();
        this.dynamicEnable = parcel.readByte() != 0;
        this.descMaxLine = parcel.readInt();
        this.traceMask = parcel.readLong();
        this.feedListType = parcel.readInt();
        this.isFirstShow = parcel.readByte() != 0;
        this.isLiveEnd = parcel.readByte() != 0;
        this.mobShowCount = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.disableRevealButton = null;
        } else {
            this.disableRevealButton = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.adData = (AwemeAdData) parcel.readParcelable(AwemeAdData.class.getClassLoader());
        this.styleTemplate = (StyleTemplate) parcel.readParcelable(StyleTemplate.class.getClassLoader());
        this.adActivityInfo = (AdActivityInfo) parcel.readParcelable(AdActivityInfo.class.getClassLoader());
        this.aggParams = parcel.readString();
        this.drawConvertAreaUseDef = parcel.readByte() != 0;
        this.nationalTask = (NationalTask) parcel.readParcelable(NationalTask.class.getClassLoader());
        this.adLogShowTimestamp = parcel.readLong();
        this.adConvertCompomentShowTimestamp = parcel.readLong();
        this.searchWordsSugSeconds = parcel.readInt();
        this.isAdxCoinLiveAd = parcel.readByte() != 0;
        this.adxCoinCoolSec = parcel.readInt();
        this.adxCoinTask = (AdxCoinTask) parcel.readParcelable(AdxCoinTask.class.getClassLoader());
        this.adEventData = (AdEventData) parcel.readParcelable(AdEventData.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.showAdLabel = null;
        } else {
            this.showAdLabel = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.hasShownOrderCenterDialog = parcel.readByte() != 0;
        this.hasConfirmOrderCenterTips = parcel.readByte() != 0;
        this.rit = parcel.readInt();
        this.groupType = parcel.readInt();
        this.modelPredictSecond = parcel.readInt();
        this.ecpmStr = parcel.readString();
        this.brandCoupon = AutoParcelManager.getInstance().LIZIZ(parcel);
        if (parcel.readByte() == 0) {
            this.prefillCard = null;
        } else {
            this.prefillCard = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.qponLandLabelUrlV2 = parcel.readString();
        this.qponLandingExtra = parcel.readHashMap(AwemeRawAd.class.getClassLoader());
        this.riskInfos = (AwemeRiskModel) parcel.readParcelable(AwemeRiskModel.class.getClassLoader());
        this.maskButtonExtraType = parcel.readInt();
        this.allowTitleClick = parcel.readInt();
        this.doubleColumnFeedbackPanelModel = (DoubleColumnFeedbackPanelModel) parcel.readParcelable(DoubleColumnFeedbackPanelModel.class.getClassLoader());
        this.isUseVisibleTime = parcel.readByte() != 0;
        this.isAdBroadcastingControl = parcel.readByte() != 0;
        this.optNativeButtonClickWithBroadcastControl = parcel.readByte() != 0;
        this.localAssetType = parcel.readInt();
        this.isHalfScreenLp = parcel.readByte() != 0;
        this.ecomSkuSchema = parcel.readString();
        this.feedQCPXShowToast = parcel.readByte() != 0;
        this.convertWillingnessType = parcel.readInt();
        this.convertPopTexts = parcel.createStringArrayList();
        this.landingPagePreloadConfig = parcel.readString();
        this.productType = parcel.readInt();
        this.isSoftAdAddClickEvent = parcel.readByte() != 0;
        this.isOpenLandingPageSheet = parcel.readByte() != 0;
        this.chattingMessagePageUid = parcel.readString();
        this.productDetailUrl = parcel.readString();
        this.needPreinit = parcel.readByte() != 0;
        this.platformTrustPageInfo = (PlatformTrustPageInfo) parcel.readParcelable(PlatformTrustPageInfo.class.getClassLoader());
        this.cloudGameOpenUrl = parcel.readString();
        this.cloudGameScene = parcel.readInt();
        this.adClassify = parcel.readInt();
        this.backgroundBoardInfo = (BackgroundBoardInfo) parcel.readParcelable(BackgroundBoardInfo.class.getClassLoader());
        this._isNoCloseEcomWechat = parcel.readInt();
        this.buttonTags = parcel.createTypedArrayList(NativeButtonTags.CREATOR);
        this.buttonIcon = parcel.readString();
        this.useAuroraPortal = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.brandNonStdProjectId = null;
        } else {
            this.brandNonStdProjectId = Long.valueOf(parcel.readLong());
        }
        this.auroraPortalResources = (AuroraPortalResource) parcel.readParcelable(AuroraPortalResource.class.getClassLoader());
        this.lidarMockPreview = parcel.readByte() != 0;
    }

    public final boolean allowJumpToPlayStore() {
        if (this.slideAction == 1) {
            return true;
        }
        return false;
    }

    public final boolean canCloudGameEnterProfile() {
        if (this.cloudGameJumpType == 1) {
            return true;
        }
        return false;
    }

    public final boolean canShowLynxBtn2CardAnim() {
        if (this.showLynxCard == 1) {
            return true;
        }
        return false;
    }

    public final AwemeRawAd convertAwemeRawAd() {
        return AwemeRawAdMigrationUtils.LIZ(this);
    }

    public final boolean enablePrefetchHtml() {
        if (this.prefetchHtml == 1) {
            return true;
        }
        return false;
    }

    public final boolean getEnableDescClick() {
        if (this._enableDescClick != 0) {
            return true;
        }
        return false;
    }

    public final int getShowPoiMillisecond() {
        return this.showPoiDeilSeconds * 1000;
    }

    public final boolean isDisableDownloadDialog() {
        if (this.disableDownloadDialog == 1) {
            return true;
        }
        return false;
    }

    public final boolean isHardAd() {
        if (this.adSourceType == 1) {
            return true;
        }
        return false;
    }

    public final boolean isHorizontalCloudGame() {
        if (this.cloudGameDirection == 1) {
            return true;
        }
        return false;
    }

    public final boolean isLandpagePlayVideo() {
        if (this.videoPlayerType == 1) {
            return true;
        }
        return false;
    }

    public final boolean isNewStyleAd() {
        if (this.showType == 1) {
            return true;
        }
        return false;
    }

    public final boolean isPreloadExtraWeb() {
        if (this._isPreloadExtraWeb == 1) {
            return true;
        }
        return false;
    }

    public final boolean isSupportMultiple() {
        if (this.mSupportMultiple > 0) {
            return true;
        }
        return false;
    }

    public final boolean useEffectivePlayAction() {
        if (this.extraEffectivePlayAction == 1) {
            return true;
        }
        return false;
    }

    public final boolean canUseTetrisThirdSiteAutofill() {
        AwemeAdData awemeAdData = this.adData;
        if (awemeAdData == null || awemeAdData.getTetrisThirdSiteAutofill() != 1) {
            return false;
        }
        return true;
    }

    public final String getAppPkgInfoDeveloperName() {
        PkgInfos pkgInfos = this.pkgInfos;
        if (pkgInfos != null) {
            return pkgInfos.getDeveloperName();
        }
        return null;
    }

    public final String getAppPkgInfoPermissionUrl() {
        PkgInfos pkgInfos = this.pkgInfos;
        if (pkgInfos != null) {
            return pkgInfos.getPermissionUrl();
        }
        return null;
    }

    public final String getAppPkgInfoPolicyUrl() {
        PkgInfos pkgInfos = this.pkgInfos;
        if (pkgInfos != null) {
            return pkgInfos.getPolicyUrl();
        }
        return null;
    }

    public final String getAppPkgInfoVersionName() {
        PkgInfos pkgInfos = this.pkgInfos;
        if (pkgInfos != null) {
            return pkgInfos.getVersionName();
        }
        return null;
    }

    public final String getCreativeIdStr() {
        String string;
        Long l = this.creativeId;
        if (l == null || (string = l.toString()) == null) {
            return "";
        }
        return string;
    }

    public final CardStruct getDefaultCardInfo() {
        Map<String, CardStruct> map = this.cardInfos;
        if (map != null) {
            return map.get("3");
        }
        return null;
    }

    public final CardStruct getLiveStrongStyleCardInfo() {
        Map<String, CardStruct> map = this.cardInfos;
        if (map != null) {
            return map.get("10");
        }
        return null;
    }

    public final UrlModel getRedImageUrl() {
        List<? extends UrlModel> list = this.iconImageList;
        if (list != null) {
            return (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public final SimilarAdInfo getSimilarAdInfo() {
        if (this.mSimilarAdInfo == null) {
            this.mSimilarAdInfo = new SimilarAdInfo(SimilarAdGapType.GAP_0);
        }
        return this.mSimilarAdInfo;
    }

    public final boolean isPlaylet() {
        return TextUtils.equals(this.adScene, "playlet");
    }

    public final float getAppLike() {
        String str;
        if (TextUtils.isEmpty(this._appLike) || (str = this._appLike) == null) {
            return 0.0f;
        }
        return Float.parseFloat(str);
    }

    public final float getEffectivePlayTime() {
        Float f = this._effectivePlayTime;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (fFloatValue > 0.001f) {
                return fFloatValue;
            }
        }
        return 3.0f;
    }

    public final int getGroupType() {
        int i = this.groupType;
        int iOptInt = -1;
        if (i != -1) {
            return i;
        }
        if (!TextUtils.isEmpty(this.logExtra)) {
            JSONObject logExtraJSONObject = getLogExtraJSONObject();
            if (logExtraJSONObject != null) {
                iOptInt = logExtraJSONObject.optInt("group_type", -1);
            }
            this.groupType = iOptInt;
        }
        return iOptInt;
    }

    public final int getRit() {
        int i = this.rit;
        int iOptInt = -1;
        if (i != -1) {
            return i;
        }
        if (!TextUtils.isEmpty(this.logExtra)) {
            JSONObject logExtraJSONObject = getLogExtraJSONObject();
            iOptInt = 0;
            if (logExtraJSONObject != null) {
                iOptInt = logExtraJSONObject.optInt("rit", 0);
            }
            this.rit = iOptInt;
        }
        return iOptInt;
    }

    public final boolean isAppAd() {
        AwemeAdData awemeAdData;
        String type = this.type;
        if (type == null && (awemeAdData = this.adData) != null && awemeAdData.getType() != null) {
            AwemeAdData awemeAdData2 = this.adData;
            type = awemeAdData2 != null ? awemeAdData2.getType() : null;
        }
        return TextUtils.equals(type, "app");
    }

    public final boolean isNoCloseEcomWechat() {
        AwemeAdData awemeAdData = this.adData;
        if ((awemeAdData == null || awemeAdData.isNoCloseEcomWechat() != 1) && this._isNoCloseEcomWechat != 1) {
            return false;
        }
        return true;
    }

    public final boolean isRightStyle() {
        AwemeTextLabelModel awemeTextLabelModel;
        if (this.adTagPosition == 2 && (awemeTextLabelModel = this.label) != null && !TextUtils.isEmpty(awemeTextLabelModel.getLabelName())) {
            return true;
        }
        return false;
    }

    public AwemeRawAd() {
        this.appName = "";
        this.appInstall = "";
        this.disableDownloadDialog = 1;
        this.searchCardAllowDspAutoJump = true;
        this.isEnableFilterSameVideo = true;
        this.pageFrom = "";
        this.topAdsInspireType = -1;
        this.feedListType = -1;
        this.isFirstShow = true;
        this.adSceneMark = "DEFAULT";
        this.disableRevealButton = Boolean.FALSE;
        this.searchWordsSugSeconds = -999;
        this.hasConfirmOrderCenterTips = true;
        this.rit = -1;
        this.groupType = -1;
        this.modelPredictSecond = -1;
        this.buttonIcon = "";
        this.useAuroraPortal = -1;
    }

    public final String[] getAppCategory() {
        List listSplit$default;
        String[] strArr;
        String str = this._appCategory;
        if (str != null && str.length() != 0) {
            String str2 = this._appCategory;
            if (str2 == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 0, 6, (Object) null)) == null || (strArr = (String[]) listSplit$default.toArray(new String[0])) == null) {
                return new String[0];
            }
            return strArr;
        }
        return new String[0];
    }

    public final String getEcpm() {
        String strOptString;
        String str = this.ecpmStr;
        if (str != null) {
            return str;
        }
        String str2 = "";
        if (!TextUtils.isEmpty(this.logExtra)) {
            JSONObject logExtraJSONObject = getLogExtraJSONObject();
            if (logExtraJSONObject != null && (strOptString = logExtraJSONObject.optString("ecpm", "")) != null) {
                str2 = strOptString;
            }
            this.ecpmStr = str2;
        }
        return str2;
    }

    public final String getLearnMoreBgColor() {
        String backgroundColor;
        AwemeSplashInfo.ClickArea clickArea;
        AwemeSplashInfo.ClickArea clickArea2;
        AwemeSplashInfo awemeSplashInfo = this.splashInfo;
        if (awemeSplashInfo != null && awemeSplashInfo.themeStyle > 0) {
            if (awemeSplashInfo != null && (clickArea2 = awemeSplashInfo.getClickArea()) != null) {
                backgroundColor = clickArea2.getBackgroundColor();
            } else {
                backgroundColor = null;
            }
            if (!TextUtils.isEmpty(backgroundColor)) {
                AwemeSplashInfo awemeSplashInfo2 = this.splashInfo;
                if (awemeSplashInfo2 == null || (clickArea = awemeSplashInfo2.getClickArea()) == null) {
                    return null;
                }
                return clickArea.getBackgroundColor();
            }
        }
        return this.learnMoreBgColor;
    }

    public final JSONObject getLogExtraJSONObject() {
        if (this.b == null) {
            try {
                if (!TextUtils.isEmpty(this.logExtra)) {
                    this.b = new JSONObject(this.logExtra);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe70", "glexjsonob", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            if (this.b == null) {
                this.b = new JSONObject();
            }
        }
        return this.b;
    }

    public final boolean isSimilarAdShowing() {
        SimilarAdGapType similarAdGapType;
        SimilarAdGapType similarAdGapType2;
        SimilarAdInfo similarAdInfo = getSimilarAdInfo();
        SimilarAdStatus asyncSimilarStatus = null;
        if (similarAdInfo != null) {
            similarAdGapType = similarAdInfo.getSimilarAdGapType();
        } else {
            similarAdGapType = null;
        }
        if (similarAdGapType == SimilarAdGapType.GAP_N) {
            return true;
        }
        if (this.enableSimilarAd) {
            SimilarAdInfo similarAdInfo2 = getSimilarAdInfo();
            if (similarAdInfo2 != null) {
                similarAdGapType2 = similarAdInfo2.getSimilarAdGapType();
            } else {
                similarAdGapType2 = null;
            }
            if (similarAdGapType2 == SimilarAdGapType.GAP_0) {
                SimilarAdInfo similarAdInfo3 = getSimilarAdInfo();
                if (similarAdInfo3 != null) {
                    asyncSimilarStatus = similarAdInfo3.getAsyncSimilarStatus();
                }
                if (asyncSimilarStatus == SimilarAdStatus.GAP_0_SUCCESS) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final InspireInfo getInspireInfo() {
        InspireInfo inspireInfo;
        DualWidgetInfo dualWidgetInfo;
        if (this.inspireInfo == null) {
            InspireInfoFactory inspireInfoFactory = InspireInfoFactory.INSTANCE;
            String str = this.inspireInfoStr;
            Gson gson = new Gson();
            inspireInfoFactory.getClass();
            if (str != null && str.length() != 0) {
                DualPendantInspireInfo dualPendantInspireInfo = (DualPendantInspireInfo) GsonProtectorUtils.fromJson(gson, str, DualPendantInspireInfo.class);
                String widgetTemplateUrl = dualPendantInspireInfo.getWidgetTemplateUrl();
                if (widgetTemplateUrl != null && widgetTemplateUrl.length() > 0 && (dualWidgetInfo = dualPendantInspireInfo.getDualWidgetInfo()) != null && dualWidgetInfo.isValid()) {
                    dualPendantInspireInfo.setRawDataStr(str);
                    dualPendantInspireInfo.setTemplateUrl(dualPendantInspireInfo.getWidgetTemplateUrl());
                    FeedAdRewardComponentData feedAdRewardComponentData = (FeedAdRewardComponentData) GsonProtectorUtils.fromJson(gson, str, FeedAdRewardComponentData.class);
                    feedAdRewardComponentData.setRawDataStr(str);
                    dualPendantInspireInfo.setComponentData(feedAdRewardComponentData);
                    FeedAdRewardComponentData componentData = dualPendantInspireInfo.getComponentData();
                    inspireInfo = dualPendantInspireInfo;
                    if (componentData != null) {
                        DualWidgetInfo dualWidgetInfo2 = componentData.getDualWidgetInfo();
                        inspireInfo = dualPendantInspireInfo;
                        if (dualWidgetInfo2 != null) {
                            dualPendantInspireInfo.setStyleType(dualWidgetInfo2.getStyleType());
                            dualPendantInspireInfo.setLogId(dualWidgetInfo2.getLogId());
                            dualPendantInspireInfo.setInspireNum(dualWidgetInfo2.getBenefitValue());
                            dualPendantInspireInfo.setInspireTime(dualWidgetInfo2.getBenefitTime());
                            dualPendantInspireInfo.setEnableMaskGuide(dualWidgetInfo2.getEnableMaskGuide());
                            dualPendantInspireInfo.setMaskGuideText(dualWidgetInfo2.getMaskGuideMainText());
                            dualPendantInspireInfo.setMaskGuideSubText(dualWidgetInfo2.getMaskGuideSubText());
                            inspireInfo = dualPendantInspireInfo;
                        }
                    }
                } else {
                    inspireInfo = (InspireInfo) GsonProtectorUtils.fromJson(gson, str, InspireInfo.class);
                }
            } else {
                inspireInfo = null;
            }
            this.inspireInfo = inspireInfo;
        }
        return this.inspireInfo;
    }

    public final void setAcitonExtra(String str) {
        this.actionExtra = str;
    }

    public final void setAckAction(int i) {
        this.isAckAction = i;
    }

    public final void setActionExtra(String str) {
        this.actionExtra = str;
    }

    public final void setAdAvatarLinkTagStyle(int i) {
        this.adAvatarLinkTagStyle = i;
    }

    public final void setAdBroadcastingControl(boolean z) {
        this.isAdBroadcastingControl = z;
    }

    public final void setAdClassify(int i) {
        this.adClassify = i;
    }

    public final void setAdConvertCommentModel(AdConvertCommentModel adConvertCommentModel) {
        this.adConvertCommentModel = adConvertCommentModel;
    }

    public final void setAdConvertCompomentShowTimestamp(long j) {
        this.adConvertCompomentShowTimestamp = j;
    }

    public final void setAdDislikeModel(AdDislikeModel adDislikeModel) {
        this.adDislikeModel = adDislikeModel;
    }

    public final void setAdEcomLiveParams(String str) {
        this.adEcomLiveParams = str;
    }

    public final void setAdEventData(AdEventData adEventData) {
        this.adEventData = adEventData;
    }

    public final void setAdFeedLynxCard(AdFeedLynxCard adFeedLynxCard) {
        this.adFeedLynxCard = adFeedLynxCard;
    }

    public final void setAdFeedbackCategoryTags(List<AdFeedbackCategoryTag> list) {
        this.adFeedbackCategoryTags = list;
    }

    public final void setAdFeedbackPanelStyle(int i) {
        this.adFeedbackPanelStyle = i;
    }

    public final void setAdFeedbackTags(List<? extends AdFeedbackTag> list) {
        this.adFeedbackTags = list;
    }

    public final void setAdHintData(AdHintData adHintData) {
        this.adHintData = adHintData;
    }

    public final void setAdId(Long l) {
        this.adId = l;
    }

    public final void setAdImageInfo(AdImageInfo adImageInfo) {
        this.adImageInfo = adImageInfo;
    }

    public final void setAdLabelStyle(int i) {
        this.adLabelStyle = i;
    }

    public final void setAdLogShowTimestamp(long j) {
        this.adLogShowTimestamp = j;
    }

    public final void setAdLynxContainerModel(List<AdLynxContainerModel> list) {
        this.adLynxContainerModel = list;
    }

    public final void setAdMoreTextual(String str) {
        this.adMoreTextual = str;
    }

    public final void setAdNewFeedbackTags(List<AdFeedbackCategoryTag> list) {
        this.adNewFeedbackTags = list;
    }

    public final void setAdPoiControl(boolean z) {
        this.isAdPoiControl = z;
    }

    public final void setAdPreviewExtendAreaInfo(PreviewExtendArea previewExtendArea) {
        this.adPreviewExtendAreaInfo = previewExtendArea;
    }

    public final void setAdQpons(List<AdQpons> list) {
        this.adQpons = list;
    }

    public final void setAdScene(String str) {
        this.adScene = str;
    }

    public final void setAdSearchOutflowStyleInfo(AdSearchOutflowStyleInfo adSearchOutflowStyleInfo) {
        this.adSearchOutflowStyleInfo = adSearchOutflowStyleInfo;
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

    public final void setAdTagPosition(int i) {
        this.adTagPosition = i;
    }

    public final void setAdType(int i) {
        this.adType = i;
    }

    public final void setAds4adsData(Ads4AdsData ads4AdsData) {
        this.ads4adsData = ads4AdsData;
    }

    public final void setAdsWatchLiveString(String str) {
        this.adsWatchLiveString = str;
    }

    public final void setAdxCoinCoolSec(int i) {
        this.adxCoinCoolSec = i;
    }

    public final void setAdxCoinLiveAd(boolean z) {
        this.isAdxCoinLiveAd = z;
    }

    public final void setAdxCoinTask(AdxCoinTask adxCoinTask) {
        this.adxCoinTask = adxCoinTask;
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
        this.isAllowDspAutoJump = z;
    }

    public final void setAllowTitleClick(int i) {
        this.allowTitleClick = i;
    }

    public final void setAnchor_click_event_type(int i) {
        this.anchor_click_event_type = i;
    }

    public final void setAnimationType(int i) {
        this.animationType = i;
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

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppPkgInfo(AppPkgInfo appPkgInfo) {
        this.appPkgInfo = appPkgInfo;
    }

    public final void setAppRawData(AppRawData appRawData) {
        this.appRawData = appRawData;
    }

    public final void setAppointmentCount(Long l) {
        this.appointmentCount = l;
    }

    public final void setAppointmentCountText(String str) {
        this.appointmentCountText = str;
    }

    public final void setAppointmentFailToast(String str) {
        this.appointmentFailToast = str;
    }

    public final void setAppointmentStatus(boolean z) {
        this.appointmentStatus = z;
    }

    public final void setAppointmentToast(String str) {
        this.appointmentToast = str;
    }

    public final void setAsyncSimilarAdCount(int i) {
        this.asyncSimilarAdCount = i;
    }

    public final void setAuroraPortalResources(AuroraPortalResource auroraPortalResource) {
        this.auroraPortalResources = auroraPortalResource;
    }

    public final void setAvatarIcon(UrlModel urlModel) {
        this.avatarIcon = urlModel;
    }

    public final void setAvatarPendant(AvatarPendant avatarPendant) {
        this.avatarPendant = avatarPendant;
    }

    public final void setAvatarUser(UrlModel urlModel) {
        this.avatarUser = urlModel;
    }

    public final void setAwemeLiteSplashLowTransfer(boolean z) {
        this.isAwemeLiteSplashLowTransfer = z;
    }

    public final void setBackgroundBoardInfo(BackgroundBoardInfo backgroundBoardInfo) {
        this.backgroundBoardInfo = backgroundBoardInfo;
    }

    public final void setBrandComplianceWordColor(String str) {
        this.brandComplianceWordColor = str;
    }

    public final void setBrandCoupon(Object obj) {
        this.brandCoupon = obj;
    }

    public final void setBrandIconColor(String str) {
        this.brandIconColor = str;
    }

    public final void setBrandNonStdProjectId(Long l) {
        this.brandNonStdProjectId = l;
    }

    public final void setBrandWordColor(String str) {
        this.brandWordColor = str;
    }

    public final void setButtonIcon(String str) {
        this.buttonIcon = str;
    }

    public final void setButtonStyle(long j) {
        this.buttonStyle = j;
    }

    public final void setButtonTags(List<NativeButtonTags> list) {
        this.buttonTags = list;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setCancelToast(String str) {
        this.cancelToast = str;
    }

    public final void setCardInfos(Map<String, CardStruct> map) {
        this.cardInfos = map;
    }

    public final void setCardOnceClick(boolean z) {
        this.isCardOnceClick = z;
    }

    public final void setChannelName(String str) {
        this.channelName = str;
    }

    public final void setChattingMessagePageUid(String str) {
        this.chattingMessagePageUid = str;
    }

    public final void setClickTrackUrlList(UrlModel urlModel) {
        this.clickTrackUrlList = urlModel;
    }

    public final void setClickedBtnText(String str) {
        this.clickedBtnText = str;
    }

    public final void setClickedButtonColor(String str) {
        this.clickedButtonColor = str;
    }

    public final void setCloseRoomIcon(boolean z) {
        this.isCloseRoomIcon = z;
    }

    public final void setCloudGameOpenUrl(String str) {
        this.cloudGameOpenUrl = str;
    }

    public final void setCloudGameScene(int i) {
        this.cloudGameScene = i;
    }

    public final void setCommentArea(CommentStruct commentStruct) {
        this.commentArea = commentStruct;
    }

    public final void setCommentAreaSwitch(boolean z) {
        this.isCommentAreaSwitch = z;
    }

    public final void setCommentExtra(String str) {
        this.commentExtra = str;
    }

    public final void setCommentList(List<String> list) {
        this.commentList = list;
    }

    public final void setCommodityAdLabel(AwemeTextLabelModel awemeTextLabelModel) {
        this.commodityAdLabel = awemeTextLabelModel;
    }

    public final void setConsultUrl(String str) {
        this.consultUrl = str;
    }

    public final void setContextTrack(UrlModel urlModel) {
        this.contextTrack = urlModel;
    }

    public final void setContextTrackSent(boolean z) {
        this.a = z;
    }

    public final void setConvertPopTexts(List<String> list) {
        this.convertPopTexts = list;
    }

    public final void setConvertPopupInfo(ConvertPopupInfo convertPopupInfo) {
        this.convertPopupInfo = convertPopupInfo;
    }

    public final void setConvertWillingnessType(int i) {
        this.convertWillingnessType = i;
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

    public final void setDebugInfo(String str) {
        this.debugInfo = str;
    }

    public final void setDescMaxLine(int i) {
        this.descMaxLine = i;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDirectPlayableType(int i) {
        this.directPlayableType = i;
    }

    public final void setDisableAdLink(boolean z) {
        this.isDisableAdLink = z;
    }

    public final void setDisableAutoTrackClick(boolean z) {
        this.disableAutoTrackClick = z;
    }

    public final void setDisableDownloadDialog(int i) {
        this.disableDownloadDialog = i;
    }

    public final void setDisableFollowToClick(int i) {
        this.disableFollowToClick = i;
    }

    public final void setDisableRevealButton(Boolean bool) {
        this.disableRevealButton = bool;
    }

    public final void setDisableShowLinkLabel(boolean z) {
        this.disableShowLinkLabel = z;
    }

    public final void setDisableUserprofileAdLabel(boolean z) {
        this.isDisableUserprofileAdLabel = z;
    }

    public final void setDislikeExtra(String str) {
        this.dislikeExtra = str;
    }

    public final void setDisplayDislike(boolean z) {
        this.isDisplayDislike = z;
    }

    public final void setDisplayDislikeSeconds(int i) {
        this.displayDislikeSeconds = i;
    }

    public final void setDisplayType(Long l) {
        this.displayType = l;
    }

    public final void setDouPlusType(int i) {
        this.douPlusType = i;
    }

    public final void setDoubleColumnFeedbackPanelModel(DoubleColumnFeedbackPanelModel doubleColumnFeedbackPanelModel) {
        this.doubleColumnFeedbackPanelModel = doubleColumnFeedbackPanelModel;
    }

    public final void setDownloadMode(int i) {
        this.downloadMode = i;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setDrawConvertAreaUseDef(boolean z) {
        this.drawConvertAreaUseDef = z;
    }

    public final void setDrawData(DrawData drawData) {
        this.drawData = drawData;
    }

    public final void setDrawRewardLivePendantUrl(String str) {
        this.drawRewardLivePendantUrl = str;
    }

    public final void setDsp(boolean z) {
        this.isDsp = z;
    }

    public final void setDynamicEnable(boolean z) {
        this.dynamicEnable = z;
    }

    public final void setEcomSkuSchema(String str) {
        this.ecomSkuSchema = str;
    }

    public final void setEcpLive(boolean z) {
        this.isEcpLive = z;
    }

    public final void setEcpRedPack(String str) {
        this.ecpRedPack = str;
    }

    public final void setEffectivePlayTrackUrlList(UrlModel urlModel) {
        this.effectivePlayTrackUrlList = urlModel;
    }

    public final void setEnableFilterSameVideo(boolean z) {
        this.isEnableFilterSameVideo = z;
    }

    public final void setEnableNativeAdCommentSort(boolean z) {
        this.isEnableNativeAdCommentSort = z;
    }

    public final void setEnableSimilarAd(boolean z) {
        this.enableSimilarAd = z;
    }

    public final void setEnterFromAdType(String str) {
        this.enterFromAdType = str;
    }

    public final void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public final void setEnterRoom(boolean z) {
        this.isEnterRoom = z;
    }

    public final void setExternalAction(int i) {
        this.externalAction = i;
    }

    public final void setExtraAdType(Integer num) {
        this.extraAdType = num;
    }

    public final void setExtraEffectivePlayAction(int i) {
        this.extraEffectivePlayAction = i;
    }

    public final void setFeedAdPreloadData(FeedAdPreloadData feedAdPreloadData) {
        this.feedAdPreloadData = feedAdPreloadData;
    }

    public final void setFeedPlayable(boolean z) {
        this.isFeedPlayable = z;
    }

    public final void setFeedQCPXShowToast(boolean z) {
        this.feedQCPXShowToast = z;
    }

    public final void setFeedbackUrl(String str) {
        this.feedbackUrl = str;
    }

    public final void setFollowLibraId(int i) {
        this.followLibraId = i;
    }

    public final void setFollowNotice(String str) {
        this.followNotice = str;
    }

    public final void setFontScaleType(int i) {
        this.fontScaleType = i;
    }

    public final void setForceOpenUrl(boolean z) {
        this.isForceOpenUrl = z;
    }

    public final void setFormUrl(String str) {
        this.formUrl = str;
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

    public final void setHasConfirmOrderCenterTips(boolean z) {
        this.hasConfirmOrderCenterTips = z;
    }

    public final void setHasShownOrderCenterDialog(boolean z) {
        this.hasShownOrderCenterDialog = z;
    }

    public final void setHeadEnterRoom(boolean z) {
        this.isHeadEnterRoom = z;
    }

    public final void setHideIfExists(int i) {
        this.hideIfExists = i;
    }

    public final void setHideTimeStamp(boolean z) {
        this.isHideTimeStamp = z;
    }

    public final void setHideWebButton(boolean z) {
        this.isHideWebButton = z;
    }

    public final void setHighLightColor(String str) {
        this.highLightColor = str;
    }

    public final void setHighLightPosition(List<? extends Position> list) {
        this.highLightPosition = list;
    }

    public final void setHomepageBottomTextual(String str) {
        this.homepageBottomTextual = str;
    }

    public final void setIconImageList(List<? extends UrlModel> list) {
        this.iconImageList = list;
    }

    public final void setImageAdData(ImageAdData imageAdData) {
        this.imageAdData = imageAdData;
    }

    public final void setImageList(List<? extends UrlModel> list) {
        this.imageList = list;
    }

    public final void setIndicatorData(IndicatorData indicatorData) {
        this.indicatorData = indicatorData;
    }

    public final void setInspireInfo(InspireInfo inspireInfo) {
        this.inspireInfo = inspireInfo;
    }

    public final void setInspireInfoStr(String str) {
        this.inspireInfoStr = str;
    }

    public final void setInstancePhoneId(long j) {
        this.instancePhoneId = j;
    }

    public final void setInteractionSeconds(int i) {
        this.interactionSeconds = i;
    }

    public final void setInteractiveVideo(boolean z) {
        this.isInteractiveVideo = z;
    }

    public final void setInteractiveVideoInfo(InteractiveVideoInfo interactiveVideoInfo) {
        this.interactiveVideoInfo = interactiveVideoInfo;
    }

    public final void setJoyfulEggUrl(UrlModel urlModel) {
        this.joyfulEggUrl = urlModel;
    }

    public final void setLabel(AwemeTextLabelModel awemeTextLabelModel) {
        this.label = awemeTextLabelModel;
    }

    public final void setLandingPageOpenUrl(String str) {
        this.landingPageOpenUrl = str;
    }

    public final void setLandingPagePreloadConfig(String str) {
        this.landingPagePreloadConfig = str;
    }

    public final void setLearnMoreBgColor(String str) {
        this.learnMoreBgColor = str;
    }

    public final void setLidarMockPreview(boolean z) {
        this.lidarMockPreview = z;
    }

    public final void setLightWebUrl(String str) {
        this.lightWebUrl = str;
    }

    public final void setLinkMode(int i) {
        this.linkMode = i;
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

    public final void setLiveCardStyle(int i) {
        this.liveCardStyle = i;
    }

    public final void setLiveCardType(int i) {
        this.liveCardType = i;
    }

    public final void setLiveEnd(boolean z) {
        this.isLiveEnd = z;
    }

    public final void setLiveGroupId(String str) {
        this.liveGroupId = str;
    }

    public final void setLiveProductId(String str) {
        this.liveProductId = str;
    }

    public final void setLiveShowType(int i) {
        this.liveShowType = i;
    }

    public final void setLocalAssetType(int i) {
        this.localAssetType = i;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setLokiComponents(List<String> list) {
        this.lokiComponents = list;
    }

    public final void setLynxButtonUrl(String str) {
        this.lynxButtonUrl = str;
    }

    public final void setLynxRawData(String str) {
        this.lynxRawData = str;
    }

    public final void setLynxResourcePreload(LynxResourcePreload lynxResourcePreload) {
        this.lynxResourcePreload = lynxResourcePreload;
    }

    public final void setMainTitle(String str) {
        this.mainTitle = str;
    }

    public final void setMaskAutoShowWebType(int i) {
        this.maskAutoShowWebType = i;
    }

    public final void setMaskButtonExtraType(int i) {
        this.maskButtonExtraType = i;
    }

    public final void setMaskFormStyle(int i) {
        this.maskFormStyle = i;
    }

    public final void setMatchInfo(SignalLaunchMatchInfo signalLaunchMatchInfo) {
        this.matchInfo = signalLaunchMatchInfo;
    }

    public final void setMicroAppUrl(String str) {
        this.microAppUrl = str;
    }

    public final void setMobShowCount(int i) {
        this.mobShowCount = i;
    }

    public final void setModelPredictSecond(int i) {
        this.modelPredictSecond = i;
    }

    public final void setMusic(Music music) {
        this.music = music;
    }

    public final void setNationalTask(NationalTask nationalTask) {
        this.nationalTask = nationalTask;
    }

    public final void setNativeAnchorInfo(NativeAnchorInfo nativeAnchorInfo) {
        this.nativeAnchorInfo = nativeAnchorInfo;
    }

    public final void setNativeCardType(int i) {
        this.nativeCardType = i;
    }

    public final void setNativeSiteAdInfo(String str) {
        this.nativeSiteAdInfo = str;
    }

    public final void setNativeSiteConfig(NativeSiteConfig nativeSiteConfig) {
        this.nativeSiteConfig = nativeSiteConfig;
    }

    public final void setNativeSiteConfigH5(NativeSiteConfigH5 nativeSiteConfigH5) {
        this.nativeSiteConfigH5 = nativeSiteConfigH5;
    }

    public final void setNeedPreinit(boolean z) {
        this.needPreinit = z;
    }

    public final void setNewDislikeInteractiveMode(boolean z) {
        this.isNewDislikeInteractiveMode = z;
    }

    public final void setOpenGoodsDetail(boolean z) {
        this.isOpenGoodsDetail = z;
    }

    public final void setOpenLandingPageSheet(boolean z) {
        this.isOpenLandingPageSheet = z;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setOpenUrls(List<OpenUrlModel> list) {
        this.openUrls = list;
    }

    public final void setOriginPrice(String str) {
        this.originPrice = str;
    }

    public final void setOriginalSystemOrigin(int i) {
        this.originalSystemOrigin = i;
    }

    public final void setOutFlowButtonStyle(int i) {
        this.outFlowButtonStyle = i;
    }

    public final void setOutflowBtnInfo(OutflowBtnInfo outflowBtnInfo) {
        this.outflowBtnInfo = outflowBtnInfo;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPhoneKey(String str) {
        this.phoneKey = str;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final void setPicUrl(UrlModel urlModel) {
        this.picUrl = urlModel;
    }

    public final void setPkgInfos(PkgInfos pkgInfos) {
        this.pkgInfos = pkgInfos;
    }

    public final void setPlantGrassType(int i) {
        this.plantGrassType = i;
    }

    public final void setPlatformTrustPageInfo(PlatformTrustPageInfo platformTrustPageInfo) {
        this.platformTrustPageInfo = platformTrustPageInfo;
    }

    public final void setPlayFunModel(AwemePlayFunModel awemePlayFunModel) {
        this.playFunModel = awemePlayFunModel;
    }

    public final void setPlayOverTrackUrlList(UrlModel urlModel) {
        this.playOverTrackUrlList = urlModel;
    }

    public final void setPlayTrackUrlList(UrlModel urlModel) {
        this.playTrackUrlList = urlModel;
    }

    public final void setPlayableLandPageConfig(PlayableLandPageConfig playableLandPageConfig) {
        this.playableLandPageConfig = playableLandPageConfig;
    }

    public final void setPlayableText(String str) {
        this.playableText = str;
    }

    public final void setPrefillCard(Boolean bool) {
        this.prefillCard = bool;
    }

    public final void setPreloadData(PreloadData preloadData) {
        this.preloadData = preloadData;
    }

    public final void setPreloadWeb(int i) {
        this.preloadWeb = i;
    }

    public final void setPreview(boolean z) {
        this.isPreview = z;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setPrivateLetterUrl(String str) {
        this.privateLetterUrl = str;
    }

    public final void setProductDetailUrl(String str) {
        this.productDetailUrl = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setProductType(int i) {
        this.productType = i;
    }

    public final void setProfileReplaceLabel(int i) {
        this.profileReplaceLabel = i;
    }

    public final void setProfileWithIM(int i) {
        this.profileWithIM = i;
    }

    public final void setProfileWithInAppPopup(boolean z) {
        this.profileWithInAppPopup = z;
    }

    public final void setProfileWithWebview(int i) {
        this.profileWithWebview = i;
    }

    public final void setQponLandLabelUrlV2(String str) {
        this.qponLandLabelUrlV2 = str;
    }

    public final void setQponLandingExtra(Map<String, ? extends Object> map) {
        this.qponLandingExtra = map;
    }

    public final void setQuickAppUrl(String str) {
        this.quickAppUrl = str;
    }

    public final void setQuickSlideInBlackList(boolean z) {
        this.isQuickSlideInBlackList = z;
    }

    public final void setRealAuthor(boolean z) {
        this.isRealAuthor = z;
    }

    public final void setRealUserProfileAdType(int i) {
        this.realUserProfileAdType = i;
    }

    public final void setRecommendExtra(String str) {
        this.recommendExtra = str;
    }

    public final void setRecommendTitle(String str) {
        this.recommendTitle = str;
    }

    public final void setRedMpUrl(String str) {
        this.redMpUrl = str;
    }

    public final void setRedSourceType(int i) {
        this.redSourceType = i;
    }

    public final void setRedSourceUrl(String str) {
        this.redSourceUrl = str;
    }

    public final void setRedUrl(String str) {
        this.redUrl = str;
    }

    public final void setReportAdType(int i) {
        this.reportAdType = i;
    }

    public final void setReportEnable(boolean z) {
        this.isReportEnable = z;
    }

    public final void setReportShowType(int i) {
        this.reportShowType = i;
    }

    public final void setRiskInfos(AwemeRiskModel awemeRiskModel) {
        this.riskInfos = awemeRiskModel;
    }

    public final void setSchemaName(String str) {
        this.schemaName = str;
    }

    public final void setSearchAdData(SearchData searchData) {
        this.searchAdData = searchData;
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

    public final void setSearchBarParam(TopSearchParam topSearchParam) {
        this.searchBarParam = topSearchParam;
    }

    public final void setSearchCardAllowDspAutoJump(boolean z) {
        this.searchCardAllowDspAutoJump = z;
    }

    public final void setSearchDoubleColumnTemplateUrl(String str) {
        this.searchDoubleColumnTemplateUrl = str;
    }

    public final void setSearchEnterLiveTitleInfo(SearchEnterLiveInfo searchEnterLiveInfo) {
        this.searchEnterLiveTitleInfo = searchEnterLiveInfo;
    }

    public final void setSearchInOpenLandingDetail(boolean z) {
        this.isSearchInOpenLandingDetail = z;
    }

    public final void setSearchKeyWord(String str) {
        this.searchKeyWord = str;
    }

    public final void setSearchWordType(int i) {
        this.searchWordType = i;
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

    public final void setShopAdData(String str) {
        this.shopAdData = str;
    }

    public final void setShopInfo(SearchShopInfo searchShopInfo) {
        this.shopInfo = searchShopInfo;
    }

    public final void setShouldMigrateNative(Boolean bool) {
        this.shouldMigrateNative = bool;
    }

    public final void setShowAdAfterInteraction(boolean z) {
        this.isShowAdAfterInteraction = z;
    }

    public final void setShowAdFeedbackMaskGuide(boolean z) {
        this.showAdFeedbackMaskGuide = z;
    }

    public final void setShowAdLabel(Boolean bool) {
        this.showAdLabel = bool;
    }

    public final void setShowAttachMaterial(int i) {
        this.showAttachMaterial = i;
    }

    public final void setShowButtonColorSeconds(int i) {
        this.showButtonColorSeconds = i;
    }

    public final void setShowButtonSeconds(int i) {
        this.showButtonSeconds = i;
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

    public final void setShowPoiDeilSeconds(int i) {
        this.showPoiDeilSeconds = i;
    }

    public final void setShowRelatedSearchArea(boolean z) {
        this.isShowRelatedSearchArea = z;
    }

    public final void setShowSearchAdSpot(boolean z) {
        this.isShowSearchAdSpot = z;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final void setSimilarAdInfo(SimilarAdInfo similarAdInfo) {
        this.mSimilarAdInfo = similarAdInfo;
    }

    public final void setSimilarExtra(String str) {
        this.similarExtra = str;
    }

    public final void setSimplePromotion(SimplePromotion simplePromotion) {
        this.simplePromotion = simplePromotion;
    }

    public final void setSlideAction(int i) {
        this.slideAction = i;
    }

    public final void setSoftAdAddClickEvent(boolean z) {
        this.isSoftAdAddClickEvent = z;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setSplashInfo(AwemeSplashInfo awemeSplashInfo) {
        this.splashInfo = awemeSplashInfo;
    }

    public final void setStock_type(int i) {
        this.stock_type = i;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setSummerCharge(SummerCharge summerCharge) {
        this.summerCharge = summerCharge;
    }

    public final void setSystemOrigin(int i) {
        this.systemOrigin = i;
    }

    public final void setTicketLabel(AwemeTextLabelModel awemeTextLabelModel) {
        this.ticketLabel = awemeTextLabelModel;
    }

    public final void setTipsType(int i) {
        this.tipsType = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTopAdsInspireType(int i) {
        this.topAdsInspireType = i;
    }

    public final void setTopTitle(String str) {
        this.topTitle = str;
    }

    public final void setTopadsInspireDuration(float f) {
        this.topadsInspireDuration = f;
    }

    public final void setTopadsInspireInterval(int i) {
        this.topadsInspireInterval = i;
    }

    public final void setTrackUrlList(UrlModel urlModel) {
        this.trackUrlList = urlModel;
    }

    public final void setTransitionEggInfo(TransitionEggInfo transitionEggInfo) {
        this.transitionEggInfo = transitionEggInfo;
    }

    public final void setTwistInfo(TwistInfo twistInfo) {
        this.twistInfo = twistInfo;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUseAuroraPortal(int i) {
        this.useAuroraPortal = i;
    }

    public final void setUseDefaultColor(boolean z) {
        this.isUseDefaultColor = z;
    }

    public final void setUseGoodsDetail(boolean z) {
        this.isUseGoodsDetail = z;
    }

    public final void setUseOpenUrl(boolean z) {
        this.isUseOpenUrl = z;
    }

    public final void setUseOrdinaryWeb(boolean z) {
        this.useOrdinaryWeb = z;
    }

    public final void setUseVisibleTime(boolean z) {
        this.isUseVisibleTime = z;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoInfo(Video video) {
        this.videoInfo = video;
    }

    public final void setVideoLabels(List<SearchAdVideoLabel> list) {
        this.videoLabels = list;
    }

    public final void setVideoTranspose(Long l) {
        this.videoTranspose = l;
    }

    public final void setWaterfallLabel(AwemeTextLabelModel awemeTextLabelModel) {
        this.waterfallLabel = awemeTextLabelModel;
    }

    public final void setWeChatMiniAppInfo(WeChatMiniAppInfo weChatMiniAppInfo) {
        this.weChatMiniAppInfo = weChatMiniAppInfo;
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

    public final void setWebviewProgressBar(int i) {
        this.webviewProgressBar = i;
    }

    public final void setWebviewType(int i) {
        this.webviewType = i;
    }

    public final void setWhiteHighLightColor(String str) {
        this.whiteHighLightColor = str;
    }

    public final void set_appCategory(String str) {
        this._appCategory = str;
    }

    public final void set_appLike(String str) {
        this._appLike = str;
    }

    public final void set_effectivePlayTime(Float f) {
        this._effectivePlayTime = f;
    }

    public final void set_enableDescClick(int i) {
        this._enableDescClick = i;
    }

    public final void setFeedPlayable(FeedPlayableModel feedPlayableModel) {
        this.feedPlayable = feedPlayableModel;
    }

    public final void setPageFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageFrom = str;
    }

    @Override // X.InterfaceC405170Fns
    public /* bridge */ /* synthetic */ AwemeRawAd update(AwemeRawAd awemeRawAd) {
        AwemeRawAd awemeRawAd2 = awemeRawAd;
        update2(awemeRawAd2);
        return awemeRawAd2;
    }
}
