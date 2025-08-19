package com.bytedance.android.livesdk.livecommerce.utils;

import X.C0OTK;
import X.C0OTS;
import X.C1358710lLu;
import X.C14I6;
import X.C2347211Gnc;
import X.C2347371Gns;
import X.C471090ISq;
import X.C958410awG;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.promotion.ECFindSimilarConfig;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "请使用 ECLiveABUtils 替代")
/* loaded from: classes7.dex */
public class EComABUtils {
    public static final String AB_KEY_EC_LIVE_USE_MESSAGE_V2 = "ec_live_use_message_v2";
    public static String LIVE_HUAWEI_FOLDABLE_DEVICE = "live_huawei_foldable_device";
    public static final String SETTING_HOT_SALE_USE_NEW_MESSAGE = "iesec_hot_sale_use_new_message";

    public static boolean enableLiveListNewWindowStyle() {
        return true;
    }

    public static String cardPopupStrategyConfig() {
        return (String) getLiveSettingValue("ec_live_card_pop_up_strategy", "");
    }

    public static boolean disableLegacyLoadCouponRenderLogic() {
        return ((Boolean) getLiveSettingValue("ecom_live_disable_legacy_load_coupon_render_logic", Boolean.TRUE)).booleanValue();
    }

    public static boolean drawerEntranceShowEcom() {
        return ((Boolean) getLiveSettingValue("drawer_entrance_show_ecom", Boolean.FALSE)).booleanValue();
    }

    public static List<String> ecLiveListAccessChannels() {
        return (List) getLiveSettingValue("ec_live_list_access_channels", new ArrayList());
    }

    public static C0OTS ecomBottomEnterMallParams() {
        return (C0OTS) getLiveSettingValue("ecom_bottom_enter_mall_params", new C0OTS());
    }

    public static boolean enableCheckRespAppendPromotion() {
        return ((Boolean) getLiveSettingValue("ecom_live_check_resp_append_promotion", Boolean.TRUE)).booleanValue();
    }

    public static String enableCommonNetworkReportPaths() {
        return (String) getLiveSettingValue("ec_live_enable_network_report_paths", "");
    }

    public static boolean enableControllerOpt() {
        return ((Boolean) getLiveSettingValue("ec_live_controller_opt", Boolean.FALSE)).booleanValue();
    }

    public static boolean enableConverterOpt() {
        return ((Boolean) getLiveSettingValue("ec_live_converter_opt", Boolean.FALSE)).booleanValue();
    }

    public static boolean enableEcLiveControllerMonitor() {
        return ((Boolean) getLiveSettingValue("ec_live_controller_monitor_enable", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableExplainCardMonitor() {
        return ((Boolean) getLiveSettingValue("ec_live_card_report_monitor_switch", Boolean.TRUE)).booleanValue();
    }

    public static Boolean enableFixCommodityNoFilter() {
        return (Boolean) getLiveSettingValue("ec_live_fix_commodity_no_filter", Boolean.TRUE);
    }

    public static boolean enableFixLiveListScrollBottom() {
        return ((Boolean) getLiveSettingValue("ecom_live_fix_list_scroll_bottom", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableListCompleteDataFix() {
        return ((Boolean) getLiveSettingValue("ec_live_list_complete_data_fix", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableListFlickerIconFix() {
        return ((Boolean) getLiveSettingValue("ec_live_list_fix_flicker_icon", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableListSearchHintOpt() {
        return ((Boolean) getLiveSettingValue("ec_live_list_search_hint_opt", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableLiveAnimControllerNotChangeThread() {
        return ((Boolean) getLiveSettingValue("ec_live_anim_controller_not_change_thread", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableLiveExpansionCoupon() {
        return ((Boolean) getLiveSettingValue("ec_live_expansion_coupon", Boolean.FALSE)).booleanValue();
    }

    public static boolean enableLiveFixBottomSelect() {
        return ((Boolean) getLiveSettingValue("ec_live_fix_bottom_select", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableLiveFixFunctionHandlerAttached() {
        return ((Boolean) getLiveSettingValue("ec_live_fix_function_handler_attached", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableLiveListStreamMonitor() {
        return ((Boolean) getLiveSettingValue("ec_live_list_stream_monitor_enable", Boolean.TRUE)).booleanValue();
    }

    public static Boolean enableLiveUrlRedirect() {
        return (Boolean) getLiveSettingValue("ec_live_enable_live_url_redirect", Boolean.TRUE);
    }

    public static boolean enableM3TrafficDistinguishMark() {
        return ((Boolean) getLiveSettingValue("ec_live_m3_traffic_distinguish_mark_switch", Boolean.TRUE)).booleanValue();
    }

    public static boolean enableOptCouponLoad() {
        return ((Boolean) getLiveSettingValue("ecom_live_opt_coupon_load", Boolean.FALSE)).booleanValue();
    }

    public static boolean enableReplayInteraction() {
        return ((Boolean) getLiveSettingValue("ecom_enable_replay_interaction", Boolean.FALSE)).booleanValue();
    }

    public static boolean enableSaasDeviceDegrade() {
        return ((Boolean) getLiveSettingValue("saas_device_degrade_main_switch", Boolean.FALSE)).booleanValue();
    }

    public static boolean enableSaasPromotionCardOpt() {
        return ((Boolean) getLiveSettingValue("saas_promotion_card_opt_main_switch", Boolean.FALSE)).booleanValue();
    }

    public static boolean enalbeLiveEnterRoomRelatedMatch() {
        return ((Boolean) getLiveSettingValue("ec_live_enter_room_related_match", Boolean.TRUE)).booleanValue();
    }

    public static boolean fixControllerState() {
        return ((Boolean) getLiveSettingValue("ec_live_controller_state_fix", Boolean.TRUE)).booleanValue();
    }

    public static boolean forcePreloadLiveListData() {
        return ((Boolean) getLiveSettingValue("force_preload_live_list_data", Boolean.FALSE)).booleanValue();
    }

    public static boolean getAdaptProductBlockSwitch() {
        return ((Boolean) getLiveSettingValue("ec_live_list_adapt_product_block", Boolean.TRUE)).booleanValue();
    }

    public static ECResultDialogContentVO getAlertAddressDialogConfig() {
        return (ECResultDialogContentVO) getLiveSettingValue("ec_live_address_alert_config", new ECResultDialogContentVO());
    }

    public static boolean getApiDataCatchException() {
        return ((Boolean) getLiveSettingValue("ec_live_get_api_data_catch_exception", Boolean.FALSE)).booleanValue();
    }

    public static List<String> getArsEventMapList() {
        return (List) getLiveSettingValue("ars_event_map_list", new ArrayList());
    }

    public static Map<String, String> getArsTrackerSampling() {
        return (Map) getLiveSettingValue("ars_tracker_sampling", new HashMap());
    }

    public static String getCouponListUrl() {
        return (String) getLiveSettingValue("live_coupon_list_url", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lrnuhduloj/iesec/webcast_coupon/coupon/online_resource/template.js");
    }

    public static List<String> getECNetworkAPICheckList() {
        return (List) getLiveSettingValue("ec_live_network_api_check_list", new ArrayList());
    }

    public static String getECOMLiveParamsInfo() {
        return (String) getLiveSettingValue("ecom_live_params_info", "");
    }

    public static C14I6 getEcLiveChannelPrefetchOpt() {
        return (C14I6) getLiveSettingValue("ecom_live_channel_prefetch_opt", new C14I6());
    }

    public static boolean getEcLiveChannelPrefetchOptDebug() {
        return ((Boolean) getLiveSettingValue("ecom_live_channel_prefetch_opt_debug", Boolean.FALSE)).booleanValue();
    }

    public static boolean getEcomLiveCartCardLinkedAnimV2() {
        return ((Boolean) getLiveSettingValue("ecom_live_cart_card_linked_anim_v2", Boolean.FALSE)).booleanValue();
    }

    public static C1358710lLu getEcomLivePromotionListHintBarOptConfig() {
        return (C1358710lLu) getLiveSettingValue("ecom_live_promotion_list_hint_bar_opt_config", new C1358710lLu());
    }

    public static boolean getEcomLiveSpecificWidgetLoadFix() {
        return ((Boolean) getLiveSettingValue("ecom_live_specific_widget_load_fix", Boolean.FALSE)).booleanValue();
    }

    public static boolean getEcomUsePromotionV2() {
        return ((Boolean) getLiveSettingValue("ecom_live_promotion_card_v2", Boolean.FALSE)).booleanValue();
    }

    public static boolean getEnterRoomMethodOpt() {
        return ((Boolean) getLiveSettingValue("ec_live_enter_room_method_opt", Boolean.TRUE)).booleanValue();
    }

    public static boolean getEnterRoomParamsHook() {
        if (getECEnterRoomParamsHook() == 1) {
            return true;
        }
        return false;
    }

    public static String getFlashCategoryUrl() {
        return (String) getLiveSettingValue("flash_purchase_categories_select_url", "sslocal://webcast_webview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_webcast_legacy_aweme%2Fhtml%2Fpages%2Fflash_purchase_categories_select%2Findex.html%3Fis_half_screen%3D1%26is_commerce_url%3D1%26height%3D480%26type%3Dpopup%26gravity%3Dbottom%26web_bg_color%3D%2523ffffff%26show_from%3Dright%26categories%3Dcategories_placeholder%26categoriesName%3Dcategories_name_placeholder%26anchor_id%3Danchor_id_placeholder&type=popup&gravity=bottom&height_percent=73&add_safe_area_height=0&web_bg_color=%2523ffffff&engine_type=new&host=aweme&use_real_screen_height=1");
    }

    public static String getFlashUrl() {
        return (String) getLiveSettingValue("live_flash_buy_url", "sslocal://webcast_webview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_webcast_legacy_aweme%2Fhtml%2Fpages%2Fflash_purchase_setting%2Fcontainers%2Fsetting_index%2Findex.html%3Fis_half_screen%3D1%26is_commerce_url%3D1%26type%3Dpopup%26gravity%3Dbottom%26web_bg_color%3D%2523ffffff%26show_from%3Dright%26room_id%3Droom_id_placeholder &web_bg_color=%2523ffffff&height_percent=73&type=popup&gravity=bottom&add_safe_area_height=0&host=aweme&engine_type=new&use_real_screen_height=1");
    }

    public static String getInstantRoomFuncMap() {
        return (String) getLiveSettingValue("ec_live_instant_room_func_map", "");
    }

    public static String getInstantRoomPreloadConfig() {
        return (String) getLiveSettingValue("ec_live_instant_room_preload_config", "");
    }

    public static String getListExplainMsgOptConfig() {
        return (String) getLiveSettingValue("ec_list_explain_msg_opt_config", "");
    }

    public static String getListTabEnhanceConfig() {
        return (String) getLiveSettingValue("ec_live_list_tab_enhance_style", "");
    }

    public static ECLiveFpsOptConfig getLiveListFpsOptConfig() {
        return (ECLiveFpsOptConfig) getLiveSettingValue("ec_live_list_fps_opt", new ECLiveFpsOptConfig());
    }

    public static String getLiveListRecommendedABTag() {
        return (String) getLiveSettingValue("live_list_recommended_ab_tag", "");
    }

    public static String getLiveListStreamOptConfig() {
        return (String) getLiveSettingValue("ec_live_list_stream_opt_conf", "");
    }

    public static boolean getLiveLongPressFindSimilarity() {
        return ((Boolean) getLiveSettingValue("ec_live_long_press_find_similarity_v3", Boolean.FALSE)).booleanValue();
    }

    public static String getLiveLongPressFindSimilarityGuide() {
        return (String) getLiveSettingValue("ec_live_long_press_find_similarity_guide_v2", "");
    }

    public static String getLiveParamsDeprecateShouldNotShowTip() {
        return (String) getLiveSettingValue("ecom_live_params_deprecate_should_not_show_tip", "新版本进房唤起列表能力should_not_show_panel字段已废弃，请使用should_show_panel（0:不唤起，1:唤起列表），具体请咨询chenpan.julian.0224");
    }

    public static List<String> getLiveRequestAddressBizCodes() {
        return (List) getLiveSettingValue("ec_live_request_addr_bizcodes", new ArrayList());
    }

    public static C0OTK getLynxUrlConfig() {
        return (C0OTK) getLiveSettingValue("live_commerce_lynx_url_config", new C0OTK());
    }

    public static List<String> getNetworkAPIEnableRedirectList() {
        return (List) getLiveSettingValue("ec_live_network_api_enable_redirect_list", new ArrayList());
    }

    public static List<String> getNetworkAPINeedAppendAddressInfo() {
        return (List) getLiveSettingValue("ec_live_network_api_need_append_addr", new ArrayList());
    }

    public static List<String> getPassThroughLogDataDenyList() {
        return (List) getLiveSettingValue("pass_through_log_data_denylist", new ArrayList());
    }

    public static C2347211Gnc getRoomCartSetting() {
        return (C2347211Gnc) getLiveSettingValue("ec_live_room_cart_config", C2347211Gnc.LJ);
    }

    public static C958410awG getScatterTimeSetting() {
        return (C958410awG) getLiveSettingValue("ec_live_request_peak_reduce", C958410awG.LJ);
    }

    public static String getSettingLotteryResultUrl() {
        return (String) getLiveSettingValue("live_commerce_lottery_url", "sslocal://webcast_lynxview?type=popup&gravity=center&open_animate=0&width_percent=100&height_percent=100&show_dim=1&mask_alpha=0.5&horizontal_width_percent=100&horizontal_height_percent=100&enable_full_screen=1&load_taro=0&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_ecommerce_lottery%2Fresult_panel%2Ftemplate.js");
    }

    public static String getSettingScarceLotteryResultUrl() {
        return (String) getLiveSettingValue("live_commerce_scarce_lottery_url", "sslocal://webcast_lynxview?type=popup&gravity=center&open_animate=0&width_percent=100&height_percent=100&show_dim=1&mask_alpha=0.5&horizontal_width_percent=100&horizontal_height_percent=100&enable_full_screen=1&load_taro=0&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_ecommerce_lottery%2Fscarce_goods_result_panel%2Ftemplate.js");
    }

    public static C2347371Gns getShortTouchCouponLynxConfig() {
        return (C2347371Gns) getLiveSettingValue("live_shortouch_coupon_lynx_url_config", C2347371Gns.LIZLLL);
    }

    public static C471090ISq getSplicingParamsConfig() {
        return (C471090ISq) getLiveSettingValue("ecom_live_splicing_params_config", new C471090ISq());
    }

    public static boolean isArsEnable() {
        return ((Boolean) getLiveSettingValue("ars_enable", Boolean.TRUE)).booleanValue();
    }

    public static boolean isCloseSearchFragmentEnable() {
        return ((Boolean) getLiveSettingValue("ec_live_close_search_fragment_enable", Boolean.TRUE)).booleanValue();
    }

    public static boolean isEnableLiveOptSlot() {
        return ((Boolean) getLiveSettingValue("live_new_common_slot", Boolean.TRUE)).booleanValue();
    }

    public static boolean isOptTargetFlashJump() {
        return ((Boolean) getLiveSettingValue("ec_live_target_flash_jump_opt", Boolean.TRUE)).booleanValue();
    }

    public static boolean isOuterEntranceInfoReport() {
        return ((Boolean) getLiveSettingValue("ec_live_outer_entrance_info_report", Boolean.TRUE)).booleanValue();
    }

    public static boolean isRitTagBuryingOptEnable() {
        return ((Boolean) getLiveSettingValue("ec_live_rit_tag_burying_opt_enable", Boolean.TRUE)).booleanValue();
    }

    public static boolean isSaaSLynxCouponDurationEventNAReport() {
        return ((Boolean) getLiveSettingValue("ec_live_saas_lynx_coupon_duration_event", Boolean.TRUE)).booleanValue();
    }

    public static boolean isToolbarIconOpt() {
        return ((Boolean) getLiveSettingValue("live_toolbar_icon_opt", Boolean.FALSE)).booleanValue();
    }

    public static boolean isUseNewCartIconStyle() {
        return ((Boolean) getLiveSettingValue("live_use_new_toolbar_icon", Boolean.FALSE)).booleanValue();
    }

    public static boolean isUseOriginEcomSceneId() {
        return ((Boolean) getLiveSettingValue("ec_replay_use_origin_ecom_scene_id", Boolean.TRUE)).booleanValue();
    }

    public static Map<String, String> jumpXtabMallLiveEntranceEcomParams() {
        return (Map) getLiveSettingValue("ec_live_jump_xtab_mall_live_entrance_ecom_params", new HashMap());
    }

    public static Map<String, String> jumpXtabMallLiveEntranceParams() {
        return (Map) getLiveSettingValue("ec_live_jump_xtab_mall_live_entrance_params", new HashMap());
    }

    public static List<String> liveCardAdaptionWhiteList() {
        return (List) getLiveSettingValue("ec_live_card_stream_adaptation_white_list", new ArrayList());
    }

    public static Map<String, List<String>> liveExtraRequestParmasPageList() {
        return (Map) getLiveSettingValue("ec_live_extra_request_params_page_list", new HashMap());
    }

    public static List<String> liveFixExtraBusinessParamsSourceList() {
        return (List) getLiveSettingValue("ec_live_fix_extra_business_params_source_list", new ArrayList());
    }

    public static String liveListHeaderLayoutConfig() {
        return (String) getLiveSettingValue("ec_live_list_header_layout_config", "");
    }

    public static List<String> liveRemoveSesitiveParamsDisableSourcePageList() {
        return (List) getLiveSettingValue("ec_live_remove_sesitive_params_disable_source_page_list", new ArrayList());
    }

    public static List<String> liveRemoveSesitiveParamsList() {
        return (List) getLiveSettingValue("ec_live_remove_sesitive_params_list", new ArrayList());
    }

    public static boolean useNewProductRefreshMessageAtmosphere() {
        return ((Boolean) getLiveSettingValue("ec_use_product_refresh_message_atmosphere", Boolean.FALSE)).booleanValue();
    }

    public static boolean usePromotionListHistoryPaddingTop() {
        return ((Boolean) getLiveSettingValue("ec_promotion_list_use_history_padding_top", Boolean.FALSE)).booleanValue();
    }

    public static boolean webpAnimOpt() {
        return ((Boolean) getLiveSettingValue("ec_webp_anim_opt", Boolean.FALSE)).booleanValue();
    }

    public static long cardHotAtmosphereExtendTime() {
        return ((Long) getLiveSettingValue("ec_live_card_hot_atmosphere_extend_time", 0L)).longValue();
    }

    public static int cardLoadOptV2Bind() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_3_bind", 0)).intValue();
    }

    public static int cardLoadOptV2CardDoFrame() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_3_doframe", 0)).intValue();
    }

    public static int cardLoadOptV2Coupon() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_3_coupon", 0)).intValue();
    }

    public static int cardLoadOptV2PicDoFrame() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_3_pic_doframe", 0)).intValue();
    }

    public static int cardLoadOptV2PicPreLoad() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_3_pic_preload", 0)).intValue();
    }

    public static int cardLoadOptV2Request() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_3_request", 0)).intValue();
    }

    public static int cardLoadOptV2Show() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_3_show", 0)).intValue();
    }

    public static int cardLoadOptV3Api() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_4_api", 0)).intValue();
    }

    public static int cardLoadOptV3Event() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_4_event", 0)).intValue();
    }

    public static int cardLoadOptV3Image() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_4_image", 0)).intValue();
    }

    public static int cardLoadOptV3Layout() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_card_load_4_layout", 0)).intValue();
    }

    public static long cardObscuredExtendTime() {
        return ((Long) getLiveSettingValue("ec_live_card_obscured_extend_time", 0L)).longValue();
    }

    public static int disableAnchorV4ReduceFrame() {
        return ((Integer) getLiveSettingValue("disable_anchor_v4_reduce_frame", 0)).intValue();
    }

    public static boolean ecLiveExplainAnimFromMsg() {
        if (((Integer) getLiveSettingValue("ec_live_explain_anim_from_msg", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean ecLiveListAccessEnable() {
        if (((Integer) getLiveSettingValue("ec_live_list_access_enable", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean ecLiveReplayPromotionBgFix() {
        if (((Integer) getLiveSettingValue("ec_live_replay_promotion_bg_fix", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int ecomBottomSearchUpdateClick() {
        return ((Integer) getLiveSettingValue("livesdk_ecom_bottom_search_update_click_num", 3)).intValue();
    }

    public static boolean enableCommonNetworkReport() {
        if (((Integer) getLiveSettingValue("ec_live_enable_common_network_report", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int enableEcomLiveSmallWindowCustomized() {
        return ((Integer) getLiveSettingValue("is_ecom_live_small_window_customized", 0)).intValue();
    }

    public static boolean enableEnterRoomInitAdjust() {
        if (((Integer) getLiveSettingValue("ecom_live_enter_room_init_adjust", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean enableInstantRoomRelatedCardQuery() {
        if (((Integer) getLiveSettingValue("ec_live_enable_instant_related_card_query", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean enableLargeModeAdapt() {
        if (((Integer) getLiveSettingValue("ec_live_enable_big_font", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean enableListAbOpt() {
        if (((Integer) getLiveSettingValue("enable_list_ab_opt", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int enableLiveCardAdaption() {
        return ((Integer) getLiveSettingValue("ec_live_card_notify_stream_adaptation", 0)).intValue();
    }

    public static int enableLiveCardPopRecvRefreshMsg() {
        return ((Integer) getLiveSettingValue("ec_live_card_update_when_recv_refresh", 0)).intValue();
    }

    public static boolean enableLiveDynamicDegrade() {
        if (((Integer) getLiveSettingValue("ec_live_enable_dynamic_degrade", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int enableLivePopCardOpenList() {
        return ((Integer) getLiveSettingValue("ec_live_pop_card_open_list_v2", 0)).intValue();
    }

    public static int enableLivePopCardOpenListDelayTime() {
        return ((Integer) getLiveSettingValue("ec_live_pop_card_open_list_delay_time", 1000)).intValue();
    }

    public static int enableLivePopCardOpenListFrequency() {
        return ((Integer) getLiveSettingValue("ec_live_pop_card_open_list_v2_frequency", -1)).intValue();
    }

    public static boolean enableMonitorNetworkReport() {
        if (((Integer) getLiveSettingValue("ec_live_enable_network_report", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean enablePopCardRequestTimeOpt() {
        if (((Integer) getLiveSettingValue("ecom_live_pop_opt_routine", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean enablePromotionListUseSchemaRoomId() {
        if (((Integer) getLiveSettingValue("ec_live_enable_promotion_list_use_schema_room_id", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean enableRequestInteraction() {
        if (((Integer) getLiveSettingValue("ecom_enable_request_interaction", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int enableServerRoutineOpt() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_routine", 0)).intValue();
    }

    public static boolean enableShowShoppingCartAnim() {
        if (((Integer) getLiveSettingValue("ec_live_show_shopping_cart_anim", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean enableUnRegisterOpenCouponPanelInAnchorFramgent() {
        if (((Integer) getLiveSettingValue("enable_unregister_open_coupon_panel_in_anchor_framgent", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int getABListHeaderOpt() {
        return ((Integer) getLiveSettingValue("live_list_header_opt", 1)).intValue();
    }

    public static List<String> getArsConsumerWhitList() {
        return (List) getLiveSettingValue("ars_consumer_white_list", new ArrayList(Arrays.asList("tracker", "slardar", "logger")));
    }

    public static long getCheckCartStateDelay() {
        return ((Integer) getLiveSettingValue("ec_live_check_cart_state_delay", Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX))).intValue();
    }

    public static int getControllerCacheCount() {
        return ((Integer) getLiveSettingValue("ec_live_controller_cache_count", 3)).intValue();
    }

    public static int getECEnterRoomParamsHook() {
        return ((Integer) getLiveSettingValue("ec_live_enter_room_params_hook", 1)).intValue();
    }

    public static int getEcomLiveCartCardLinkedAnimV2Tuning() {
        return ((Integer) getLiveSettingValue("ecom_live_cart_card_linked_anim_v2_tuning", 0)).intValue();
    }

    public static int getExplainCardShowOptType() {
        return ((Integer) getLiveSettingValue("ec_live_card_control_type", 0)).intValue();
    }

    public static int getHuaweiFoldableDevice() {
        return ((Integer) getLiveSettingValue(LIVE_HUAWEI_FOLDABLE_DEVICE, 0)).intValue();
    }

    public static int getListLeftMarginInInstantFusion() {
        return ((Integer) getLiveSettingValue("ec_live_list_instant_fusion_margin_left", 76)).intValue();
    }

    public static int getLiveListCardContentMargin() {
        return ((Integer) getLiveSettingValue("ec_live_list_card_content_margin", 0)).intValue();
    }

    public static int getLiveListCardImageHeight() {
        return ((Integer) getLiveSettingValue("ec_live_list_card_image_height", 0)).intValue();
    }

    public static int getLiveListCardTitleStyle() {
        return ((Integer) getLiveSettingValue("ec_live_list_card_title_style", 0)).intValue();
    }

    public static String getLiveListSkinConfig() {
        try {
            return (String) getLiveSettingValue("ecom_live_list_skin", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.eco7", "glivliskicon", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return "";
        }
    }

    public static String getLiveListTabSkinConfig() {
        try {
            return (String) getLiveSettingValue("ecom_live_list_tab_skin", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.eco7", "glivlitabskicon", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return "";
        }
    }

    public static int getLiveParamsDeprecateShouldNotShow() {
        return ((Integer) getLiveSettingValue("ecom_live_params_deprecate_should_not_show", 0)).intValue();
    }

    public static int getLiveRelatedInfoMaxLength() {
        return ((Integer) getLiveSettingValue("ec_live_related_info_max_length", -1)).intValue();
    }

    public static int getLiveRoomApiOpt2() {
        return ((Integer) getLiveSettingValue("ec_live_room_api_opt_2", 1)).intValue();
    }

    public static int getLiveSkinLruCacheSize() {
        return ((Integer) getLiveSettingValue("ec_live_skin_lru_cache_size", 3)).intValue();
    }

    public static int getPreloadListHeadImage() {
        return ((Integer) getLiveSettingValue("ecom_live_preload_list_images", 0)).intValue();
    }

    public static int getPromotionSchemaOpt() {
        return ((Integer) getLiveSettingValue("enable_schema_opt", 0)).intValue();
    }

    public static List<String> getRelatedInfoCommonKey() {
        return (List) getLiveSettingValue("ec_live_related_info_common_key", new ArrayList(Collections.singleton("related_config")));
    }

    public static int getRoomNoFilterNoticeShowCount() {
        return ((Integer) getLiveSettingValue("ec_live_no_filter_notice_show_times", 0)).intValue();
    }

    public static long getSaaSLynxCardDelay() {
        return ((Long) getLiveSettingValue("ec_live_saas_lynx_coupon_delay_time", 2000L)).longValue();
    }

    public static boolean getShowStoreEntry() {
        if (((Integer) getLiveSettingValue("show_store_entry", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean isDisableCardLinkedAnimOnEnter() {
        if (((Integer) getLiveSettingValue("ecom_disable_cart_to_card_webp_on_enter", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean isEnableCartAnimControl() {
        if (((Integer) getLiveSettingValue("live_toolbar_animation_control_style", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean isEnableEnterRequest() {
        if (((Integer) getLiveSettingValue("ec_live_enable_enter_request", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean isLiveListMemoryLeakSwitch() {
        int iIntValue = ((Integer) getLiveSettingValue("ec_live_list_memory_leak_switch", 1)).intValue();
        if (iIntValue == 1 || iIntValue == 2) {
            return true;
        }
        return false;
    }

    public static boolean isLiveListMemoryLeakSwitchForDisposable() {
        int iIntValue = ((Integer) getLiveSettingValue("ec_live_list_memory_leak_switch", 1)).intValue();
        if (iIntValue == 2 || iIntValue == 3) {
            return true;
        }
        return false;
    }

    public static boolean isLiveStartMemoryLeakSwitch() {
        if (((Integer) getLiveSettingValue("ec_live_start_memory_leak_switch", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean listRequestTimeOpt() {
        if (((Integer) getLiveSettingValue("ec_live_list_request_time_opt", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int liveExtraRequestParmasPageMaxSize() {
        return ((Integer) getLiveSettingValue("ec_live_extra_request_params_page_max_size", 1024)).intValue();
    }

    public static int liveListCacheExpireTime() {
        return ((Integer) getLiveSettingValue("ec_live_list_cache_expire_time", 300000)).intValue();
    }

    public static int liveListCacheTabDataCount() {
        return ((Integer) getLiveSettingValue("ec_live_list_cache_tab_data_count", 10)).intValue();
    }

    public static int liveListLoadPagePrefetchDistance() {
        return ((Integer) getLiveSettingValue("ec_live_list_preload_page_count", 10)).intValue();
    }

    public static int liveListLoadPageSize() {
        return ((Integer) getLiveSettingValue("ec_live_list_page_count", 20)).intValue();
    }

    public static int liveListPageAdaptTranslucent() {
        return ((Integer) getLiveSettingValue("live_list_page_adapt_translucent", 1)).intValue();
    }

    public static int liveListPanelHeight() {
        return ((Integer) getLiveSettingValue("ec_live_panel_height_percent", 73)).intValue();
    }

    public static int liveListPanelHeightInstant() {
        return ((Integer) getLiveSettingValue("ec_live_panel_height_percent_instant", 73)).intValue();
    }

    public static boolean replayPreloadEnable() {
        if (((Integer) getLiveSettingValue("ec_replay_preload_enable", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static long replayPreloadTimeout() {
        return ((Long) getLiveSettingValue("ec_replay_preload_timeout", 10L)).longValue() * 1000;
    }

    public static boolean replayPreloadVideoCover() {
        if (((Integer) getLiveSettingValue("ec_replay_preload_video_cover", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int saasCouponToastMaxShowCountDaily() {
        return ((Integer) getLiveSettingValue("ec_saas_coupon_toast_max_show_count_daily", 3)).intValue();
    }

    public static int serverRoutineReverseStep() {
        return ((Integer) getLiveSettingValue("ecom_live_opt_routine_reverse_step", 0)).intValue();
    }

    public static boolean shouldHideSaasAnchorEntrance() {
        if (((Integer) getLiveSettingValue("saas_anchor_ecom_entry_should_hide", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean shouldShowFindSimilar() {
        if (((Integer) getLiveSettingValue("live_show_find_similar", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean skinTypeFix() {
        if (((Integer) getLiveSettingValue("ec_live_skin_type_fix", 1)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int useClearScreenAbilityFromCard() {
        return ((Integer) getLiveSettingValue("ecom_live_card_jump_sku_clear_screen", 0)).intValue();
    }

    public static boolean useLiveListHoverMode() {
        if (((Integer) getLiveSettingValue("ecom_live_list_hover_mode", 0)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static int useNewLiveListAutoApplyCouponOpt() {
        return ((Integer) getLiveSettingValue("ec_live_list_new_auto_apply_coupon_opt", 0)).intValue();
    }

    public static int useNewProductRefreshMessage() {
        return ((Integer) getLiveSettingValue("ec_use_new_product_refresh_message", 0)).intValue();
    }

    public static String getSettingBroadcastLiveStoreGuideUrl() {
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
            return (String) getLiveSettingValue("live_commerce_broadcast_live_store_guide_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_ecommerce_live_pages%2Flive_store_notice_dialog%2Ftemplate.js\n&type=popup&gravity=center&open_animate=0&width_percent=100&height_percent=100&show_dim=1&mask_alpha=0.15&horizontal_width_percent=100&horizontal_height_percent=100&enable_full_screen=1&load_taro=0");
        }
        return (String) getLiveSettingValue("live_commerce_broadcast_live_store_guide_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fecom%2Flynx%2Ffe_lynx_ecommerce_live_pages%2Flive_store_notice_dialog%2Ftemplate.js\n&type=popup&gravity=center&open_animate=0&width_percent=100&height_percent=100&show_dim=1&mask_alpha=0.15&horizontal_width_percent=100&horizontal_height_percent=100&enable_full_screen=1&load_taro=0");
    }

    public static ECFindSimilarConfig getSimilarConfig() {
        try {
            return (ECFindSimilarConfig) getLiveSettingValue("ec_find_similar_config", new ECFindSimilarConfig());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.eco7", "gsim2con", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return new ECFindSimilarConfig();
        }
    }

    public static int useNewLiveListAutoApplyCoupon(int i) {
        return ((Integer) getLiveSettingValue("ec_live_list_new_auto_apply_coupon", Integer.valueOf(i))).intValue();
    }

    public static <T> T getAbLibraValue(String str, T t2) {
        T t3;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (t3 = (T) iAdapterService.getLiveSettingsValue(str, t2)) != null) {
            return t3;
        }
        return t2;
    }

    public static <T> T getLiveSettingValue(String str, T t2) {
        T t3;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (t3 = (T) iAdapterService.getLiveSettingsValue(str, t2)) != null) {
            return t3;
        }
        return t2;
    }
}
