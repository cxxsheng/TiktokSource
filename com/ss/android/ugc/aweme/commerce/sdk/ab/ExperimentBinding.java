package com.ss.android.ugc.aweme.commerce.sdk.ab;

import X.AnonymousClass0148;
import X.C089200Fb;
import X.C1026570ciC;
import X.C189600hP;
import X.C189700hQ;
import X.C189800hR;
import X.C198400ip;
import X.C199500j0;
import X.C199600j1;
import X.C2081507ys;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ExperimentBinding {
    public static int getEcomHomepageActiveGeckoValue() {
        return C198400ip.LIZ;
    }

    public static int collectGoodPageConfig() {
        return ABManager.getInstance().getIntValue(true, "ec_collect_goods_page_config", 31744, 0);
    }

    public static int collectGoodPagePreloadConfig() {
        return ABManager.getInstance().getIntValue(true, "ec_collect_goods_preload_gul_count", 31744, 3);
    }

    public static int getAbOrderSchemaOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "ab_order_schema_optimize", 31744, 0);
    }

    public static int getAbSkuPrerenderV2Value() {
        return ABManager.getInstance().getIntValue(true, "ab_sku_prerender_v2", 31744, 0);
    }

    public static int getAddShopCartStyleValue() {
        return ABManager.getInstance().getIntValue(true, "add_shop_cart_style", 31744, 1);
    }

    public static int getAlwaysEcLivePromotionListPreloadPdpClientAiValue() {
        return ABManager.getInstance().getIntValue(true, "always_ec_live_promotion_list_preload_pdp_client_ai", 31744, 0);
    }

    public static int getAnchorSkuSelectedAllRefreshValue() {
        return ABManager.getInstance().getIntValue(true, "anchor_sku_selected_all_refresh", 31744, 0);
    }

    public static int getAndroidAnchorv4DetailFirstframeOptimizeAbValue() {
        return ABManager.getInstance().getIntValue(true, "android_anchorv4_detail_firstframe_optimize_ab", 31744, 0);
    }

    public static int getAndroidAnchorv4DetailViewCacheAbValue() {
        return ABManager.getInstance().getIntValue(true, "android_anchorv4_detail_view_cache_ab", 31744, 0);
    }

    public static boolean getAwemeLiteMallUseVideoH265Value() {
        return ABManager.getInstance().getBooleanValue(true, "aweme_lite_mall_use_video_h265", 31744, false);
    }

    public static int getBrandMall2AbValue() {
        return ABManager.getInstance().getIntValue(true, "brand_mall_2_ab", 31744, 0);
    }

    public static int getCombinationOptimizationValue() {
        return ABManager.getInstance().getIntValue(true, "combination_optimization", 31744, 0);
    }

    public static int getCommerceHybridUseBulletValue() {
        return ABManager.getInstance().getIntValue(true, "commerce_hybrid_use_bullet", 31744, 0);
    }

    public static int getCommerceOpenFullAbilityNativeValue() {
        return ABManager.getInstance().getIntValue(true, "commerce_open_full_ability_native", 31744, 1);
    }

    public static int getCommerceVideoProductInnerFeedSearchTypeValue() {
        return ABManager.getInstance().getIntValue(true, "commerce_video_product_inner_feed_search_type", 31744, 0);
    }

    public static int getCroppedWindowFrameOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "cropped_window_frame_optimize", 31744, 0);
    }

    public static boolean getDetailFavoriteBffValue() {
        return ABManager.getInstance().getBooleanValue(true, "detail_favorite_bff", 31744, false);
    }

    public static boolean getDetailFavoriteCardOptValue() {
        return ABManager.getInstance().getBooleanValue(true, "detail_favorite_card_opt", 31744, false);
    }

    public static int getDetailPageOptimizedEnableAbValue() {
        return ABManager.getInstance().getIntValue(true, "detail_page_optimized_enable_ab", 31744, 0);
    }

    public static int getDetailTransitionVideoTimeValue() {
        return ABManager.getInstance().getIntValue(true, "detail_transition_video_time", 31744, 40);
    }

    public static int getEcAlbumShouldShowGoodsPickerValue() {
        return ABManager.getInstance().getIntValue(true, "ec_album_should_show_goods_picker", 31744, 0);
    }

    public static int getEcAnimDelayValue() {
        return ABManager.getInstance().getIntValue(true, "ec_anim_delay", 31744, 0);
    }

    public static int getEcBuynowStorageInjectValue() {
        return ABManager.getInstance().getIntValue(true, "ec_buynow_storage_inject", 31744, 0);
    }

    public static int getEcCommerceCommentSimilarProductValue() {
        return ABManager.getInstance().getIntValue(true, "ec_commerce_comment_similar_product", 31744, 0);
    }

    public static int getEcCommunityCommentFpsOptimizeV2Value() {
        return ABManager.getInstance().getIntValue(true, "ec_community_comment_fps_optimize_v2", 31744, 0);
    }

    public static int getEcCommunityCommentFpsOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "ec_community_comment_fps_optimize", 31744, 0);
    }

    public static int getEcCommunityCommentPicPreFetchValue() {
        return ABManager.getInstance().getIntValue(true, "ec_community_comment_pic_pre_fetch", 31744, 0);
    }

    public static int getEcCommunityShareReflowOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "ec_community_share_reflow_optimize", 31744, 0);
    }

    public static int getEcCommunityShareSharePanelDurationOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "ec_community_share_share_panel_duration_optimize", 31744, 0);
    }

    public static int getEcDisclaimerOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "ec_disclaimer_optimize", 31744, 0);
    }

    public static int getEcFollowFeedShowEcommerceCardValue() {
        return ABManager.getInstance().getIntValue(true, "ec_follow_feed_show_ecommerce_card", 31744, 0);
    }

    public static int getEcGsonAdapterOptValue() {
        return ABManager.getInstance().getIntValue(true, "ec_gson_adapter_opt", 31744, 0);
    }

    public static int getEcHalfDetailQueryEntryShowValue() {
        return ABManager.getInstance().getIntValue(true, "ec_half_detail_query_entry_show", 31744, 0);
    }

    public static int getEcImageClassAsyncCreateValue() {
        return ABManager.getInstance().getIntValue(true, "ec_image_class_async_create", 31744, 0);
    }

    public static int getEcImageUrlTransformEnableValue() {
        return ABManager.getInstance().getIntValue(true, "ec_image_url_transform_enable", 31744, 0);
    }

    public static int getEcInflowAddCartFlyAnimateValue() {
        return ABManager.getInstance().getIntValue(true, "ec_inflow_add_cart_fly_animate", 31744, 0);
    }

    public static int getEcInflowFeedLoadingOptValue() {
        return ABManager.getInstance().getIntValue(true, "ec_inflow_feed_loading_opt", 31744, 0);
    }

    public static int getEcInflowHalfScreenCartValue() {
        return ABManager.getInstance().getIntValue(true, "ec_inflow_half_screen_cart", 31744, 0);
    }

    public static int getEcInflowMoreInfoFromAnchorValue() {
        return ABManager.getInstance().getIntValue(true, "ec_inflow_more_info_from_anchor", 31744, 0);
    }

    public static int getEcInternalFeedLightningValue() {
        return ABManager.getInstance().getIntValue(true, "ec_internal_feed_lightning", 31744, 0);
    }

    public static int getEcLiveExplainCardPreloadPdpClientAiValue() {
        return ABManager.getInstance().getIntValue(true, "ec_live_explain_card_preload_pdp_client_ai", 31744, 0);
    }

    public static int getEcLivePromotionItemAsyncEventValue() {
        return ABManager.getInstance().getIntValue(true, "ec_live_promotion_item_async_event", 31744, 0);
    }

    public static int getEcLivePromotionListPreloadPdpClientAiDelayValue() {
        return ABManager.getInstance().getIntValue(true, "ec_live_promotion_list_preload_pdp_client_ai_delay", 31744, 1000);
    }

    public static int getEcLivePromotionListPreloadPdpClientAiValue() {
        return ABManager.getInstance().getIntValue(true, "ec_live_promotion_list_preload_pdp_client_ai", 31744, 0);
    }

    public static int getEcMallImagePrefetchOptValue() {
        return ABManager.getInstance().getIntValue(true, "ec_mall_image_prefetch_opt", 31744, 0);
    }

    public static int getEcMallLiveCardOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "ec_mall_live_card_optimize", 31744, 1);
    }

    public static int getEcMallVideoCardImplValue() {
        return ABManager.getInstance().getIntValue(true, "ec_mall_video_card_impl", 31744, 0);
    }

    public static int getEcMegaObjectInjectValue() {
        return ABManager.getInstance().getIntValue(true, "ec_mega_object_inject", 31744, 0);
    }

    public static String getEcOrderPrefetchConfigValue() {
        return ABManager.getInstance().getStringValue(true, "ec_order_prefetch_config", 31744, "");
    }

    public static int getEcOrderVideoShowAnchorStyleValue() {
        return ABManager.getInstance().getIntValue(true, "ec_order_video_show_anchor_style", 31744, 0);
    }

    public static int getEcProductDetailChoosePanelAbValue() {
        return ABManager.getInstance().getIntValue(true, "ec_product_detail_choose_panel_ab", 31744, 0);
    }

    public static boolean getEcProductDetailCommentEnableMultipicModeValue() {
        return ABManager.getInstance().getBooleanValue(true, "ec_product_detail_comment_enable_multipic_mode", 31744, false);
    }

    public static int getEcProductDetailPageOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "ec_product_detail_page_optimize", 31744, 0);
    }

    public static int getEcProductDetailShopRecommendProductsValue() {
        return ABManager.getInstance().getIntValue(true, "ec_product_detail_shop_recommend_products", 31744, 0);
    }

    public static int getEcProductInflowFeedSlideAngleValue() {
        return ABManager.getInstance().getIntValue(true, "ec_product_inflow_feed_slide_angle", 31744, 0);
    }

    public static int getEcShopInfoAreaHeightOptValue() {
        return ABManager.getInstance().getIntValue(true, "ec_shop_info_area_height_opt", 31744, 0);
    }

    public static int getEcShopLaunchOptStatusCacheValue() {
        return ABManager.getInstance().getIntValue(true, "ec_shop_launch_opt_status_cache", 31744, 0);
    }

    public static int getEcShopOthersStayDurationValue() {
        return ABManager.getInstance().getIntValue(true, "ec_shop_others_stay_duration", 31744, 0);
    }

    public static int getEcShopPreloadChannelsValue() {
        return ABManager.getInstance().getIntValue(true, "ec_shop_preload_channels", 31744, 0);
    }

    public static int getEcShopTabkitEnabledValue() {
        return ABManager.getInstance().getIntValue(true, "ec_shop_tabkit_enabled_2", 31744, 1);
    }

    public static int getEcStoreAsyncLaunchEnableValue() {
        return ABManager.getInstance().getIntValue(true, "ec_store_async_launch_enable", 31744, 0);
    }

    public static int getEcStoreLogicShrinkValue() {
        return ABManager.getInstance().getIntValue(true, "ec_store_logic_shrink", 31744, 0);
    }

    public static int getEcStoreProductTabInnerflowEnableValue() {
        return ABManager.getInstance().getIntValue(true, "ec_store_product_tab_innerflow_enable", 31744, 0);
    }

    public static int getEcStoreVideoZoomValue() {
        return ABManager.getInstance().getIntValue(true, "ec_store_video_zoom", 31744, 0);
    }

    public static int getEcVideoLoopTimeValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_loop_time", 31744, -1);
    }

    public static int getEcVideoPerformanceOpt2Value() {
        return ABManager.getInstance().getIntValue(true, "ec_video_performance_opt_2", 31744, 0);
    }

    public static int getEcVideoPerformanceOptValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_performance_opt", 31744, 0);
    }

    public static int getEcVideoPlayLogicValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_play_logic", 31744, 0);
    }

    public static int getEcVideoProductFeedFpsOptValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_product_feed_fps_opt", 31744, 0);
    }

    public static int getEcVideoPromotionInflowMallCardFrequencyMethodValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_promotion_inflow_mall_card_frequency_method", 31744, 0);
    }

    public static int getEcVideoPromotionInflowMallCardShowInternalHoursValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_promotion_inflow_mall_card_show_internal_hours", 31744, 0);
    }

    public static int getEcVideoShowProductCommentTabValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_show_product_comment_tab", 31744, 2);
    }

    public static int getEcVideoShowProductCommentValue() {
        return ABManager.getInstance().getIntValue(true, "ec_video_show_product_comment", 31744, 0);
    }

    public static int getEcomHomepageMallShowFeedTabsValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_homepage_mall_show_feed_tabs", 31744, 0);
    }

    public static int getEcomHomepageVideoProductDurationValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_homepage_video_product_duration", 31744, 5);
    }

    public static int getEcomHomepageVideoProductThemeValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_homepage_video_product_theme", 31744, 1);
    }

    public static int getEcomImageAnchorShowDoubleLineCountValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_image_anchor_show_double_line_count", 31744, 0);
    }

    public static int getEcomImageAnchorShowDoubleLineDelayValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_image_anchor_show_double_line_delay", 31744, 0);
    }

    public static int getEcomImageAnchorShowDoubleLineTypeValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_image_anchor_show_double_line_type", 31744, 0);
    }

    public static int getEcomMallAnrOptValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_mall_anr_opt", 31744, 0);
    }

    public static int getEcomMallHomepageFpsOptValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_FPS_opt", 31744, 0);
    }

    public static int getEcomMallHomepageLeaveTimeoutFreshValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_leave_timeout_fresh", 31744, 0);
    }

    public static int getEcomMallHomepageOptShowEventValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_opt_show_event", 31744, 0);
    }

    public static int getEcomMallHomepageReportLastActionValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_report_last_action", 31744, 0);
    }

    public static boolean getEcomMallInflowUiSyncValue() {
        return ABManager.getInstance().getBooleanValue(true, "ecom_mall_inflow_ui_sync", 31744, false);
    }

    public static int getEcomMallNeedCheckLoginStateValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_mall_need_check_login_state", 31744, 0);
    }

    public static boolean getEcomShopLivePullOptValue() {
        return ABManager.getInstance().getBooleanValue(true, "ecom_shop_live_pull_opt", 31744, false);
    }

    public static int getEcomShopSearchEntranceOptValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_shop_search_entrance_opt", 31744, 0);
    }

    public static int getEcomWindowApiUpgradeValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_window_api_upgrade", 31744, 0);
    }

    public static int getEcomWindowGoodsColumnValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_window_goods_column", 31744, 0);
    }

    public static int getEcomWindowGoodsLayoutSwitchRecordValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_window_goods_layout_switch_record", 31744, 0);
    }

    public static int getEcomWindowShowStoreLogoValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_window_show_store_logo", 31744, 0);
    }

    public static int getEcomWindowShowVerticalImageValue() {
        return ABManager.getInstance().getIntValue(true, "ecom_window_show_vertical_image", 31744, 0);
    }

    public static boolean getEnableNewShoppingHostJsbRegisterValue() {
        return ABManager.getInstance().getBooleanValue(true, "enable_new_shopping_host_jsb_register", 31744, false);
    }

    public static int getEnablePreFetchDecodeBeforeMallValue() {
        return ABManager.getInstance().getIntValue(true, "enable_pre_fetch_decode_before_mall", 31744, 0);
    }

    public static int getEnableSyncFetchDecodeInMallValue() {
        return ABManager.getInstance().getIntValue(true, "enable_sync_fetch_decode_in_mall", 31744, 0);
    }

    public static int getFixAndroidAnchorv4PdpResumeFlickeringAbValue() {
        return ABManager.getInstance().getIntValue(true, "fix_android_anchorv4_pdp_resume_flickering_ab", 31744, 0);
    }

    public static int getGoodsWindowRepositionValue() {
        return ABManager.getInstance().getIntValue(true, "goods_window_reposition", 31744, 0);
    }

    public static int getGylSubsidenceValue() {
        return ABManager.getInstance().getIntValue(true, "gyl_subsidence", 31744, 0);
    }

    public static int getHeaderCardUseLynxAirStrictModeValue() {
        return ABManager.getInstance().getIntValue(true, "header_card_use_lynx_air_strict_mode", 31744, 0);
    }

    public static int getIesPdpOptimizeQ3Batch1Value() {
        return ABManager.getInstance().getIntValue(true, "ies_pdp_optimize_q3_batch_1", 31744, 0);
    }

    public static int getIesPdpOptimizeQ3Batch2Value() {
        return ABManager.getInstance().getIntValue(true, "ies_pdp_optimize_q3_batch_2", 31744, 0);
    }

    public static int getIesecAdPopupValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_ad_popup", 31744, 0);
    }

    public static int getIesecAddressSdkAbValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_address_sdk_ab", 31744, 0);
    }

    public static int getIesecAptOnValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_apt_on", 31744, 0);
    }

    public static int getIesecCommentPicOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_comment_pic_opt", 31744, 0);
    }

    public static int getIesecDetailHeadSearchPlanValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_detail_head_search_plan", 31744, 2);
    }

    public static int getIesecDetailHeaderSizeAbValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_detail_header_size_ab", 31744, 0);
    }

    public static int getIesecDetailSchemaTransValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_detail_schema_trans", 31744, 0);
    }

    public static int getIesecDisableDynamicValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_disable_dynamic", 31744, 0);
    }

    public static int getIesecEcomPdpVideoOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_ecom_pdp_video_opt", 31744, 0);
    }

    public static int getIesecGoodsDetailImageTabOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_goods_detail_image_tab_optimize", 31744, 0);
    }

    public static int getIesecGoodsDetailOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_goods_detail_optimize", 31744, 7);
    }

    public static int getIesecHeadComponentOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_head_component_opt", 31744, 0);
    }

    public static int getIesecKolVideoEvaluationDetailValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_kol_video_evaluation_detail", 31744, 0);
    }

    public static int getIesecNewGoodsDetailEditionValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_new_goods_detail_edition", 31744, 0);
    }

    public static int getIesecPdpAsyncCacheLayoutValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_async_cache_layout", 31744, 0);
    }

    public static int getIesecPdpBffOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_bff_optimize", 31744, 0);
    }

    public static int getIesecPdpFframeDurationOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_fframe_duration_opt", 31744, 0);
    }

    public static int getIesecPdpFindSameOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_find_same_opt", 31744, 0);
    }

    public static int getIesecPdpScreenshotShareOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_screenshot_share_opt", 31744, 0);
    }

    public static int getIesecPdpSkuDefalutChooseOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_sku_defalut_choose_opt", 31744, 0);
    }

    public static int getIesecPdpSliceGeckoValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_slice_gecko", 31744, 0);
    }

    public static int getIesecPdpTwoStageRenderValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_two_stage_render", 31744, 0);
    }

    public static int getIesecPdpVideoPreloadOptValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_video_preload_opt", 31744, 0);
    }

    public static int getIesecPdpVideoPreloadSizeValue() {
        return ABManager.getInstance().getIntValue(true, "iesec_pdp_video_preload_size", 31744, 64);
    }

    public static int getInflowFeedFrameworkOptValue() {
        return ABManager.getInstance().getIntValue(true, "inflow_feed_framework_opt", 31744, 0);
    }

    public static int getLoadRecommendcardLogicValue() {
        return ABManager.getInstance().getIntValue(true, "load_recommendcard_logic", 31744, 0);
    }

    public static int getLynxShopValue() {
        return ABManager.getInstance().getIntValue(true, "lynx_shop", 31744, 0);
    }

    public static int getMallEnableFirstScreenStraightOutValue() {
        return ABManager.getInstance().getIntValue(true, "mall_enable_first_screen_straight_out", 31744, 0);
    }

    public static int getMallExposureEventAsyncReportValue() {
        return ABManager.getInstance().getIntValue(true, "mall_exposure_event_async_report", 31744, 0);
    }

    public static int getMallInitTaskOptValue() {
        return ABManager.getInstance().getIntValue(true, "mall_init_task_opt", 31744, 0);
    }

    public static int getMallPreventPendingEventValue() {
        return ABManager.getInstance().getIntValue(true, "mall_prevent_pending_event", 31744, 1);
    }

    public static int getMallRemoveVerifyClassValue() {
        return ABManager.getInstance().getIntValue(true, "mall_remove_verify_class", 31744, 0);
    }

    public static int getMallRenderStrategyValue() {
        return ABManager.getInstance().getIntValue(true, "mall_render_strategy", 31744, 0);
    }

    public static int getMallRvFlingVelocityLimitValue() {
        return ABManager.getInstance().getIntValue(true, "mall_rv_fling_velocity_limit", 31744, 0);
    }

    public static int getMallSearchStraightOutSyncValue() {
        return ABManager.getInstance().getIntValue(true, "mall_search_straight_out_sync", 31744, 1);
    }

    public static int getMallSnapboostValue() {
        return ABManager.getInstance().getIntValue(true, "mall_snapboost", 31744, 0);
    }

    public static int getMallStatusViewLazyLoadValue() {
        return ABManager.getInstance().getIntValue(true, "mall_status_view_lazy_load", 31744, 0);
    }

    public static int getMallStraightOutSyncPreloadValue() {
        return ABManager.getInstance().getIntValue(true, "mall_straight_out_sync_preload", 31744, 0);
    }

    public static int getMallStraightOutSyncValue() {
        return ABManager.getInstance().getIntValue(true, "mall_straight_out_sync", 31744, 0);
    }

    public static int getMixedMallPreloadConfigValue() {
        return ABManager.getInstance().getIntValue(true, "mixed_mall_preload_config", 31744, 0);
    }

    public static int getMixedMallTopBarPreloadValue() {
        return ABManager.getInstance().getIntValue(true, "mixed_mall_top_bar_preload", 31744, 0);
    }

    public static int getNaMallPagecardDelayInitValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_pagecard_delay_init", 31744, 0);
    }

    public static int getNaMallPreloadStrategyValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_preload_strategy", 31744, 0);
    }

    public static int getNaMallStraightDispatchOptValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_straight_dispatch_opt", 31744, 0);
    }

    public static int getNaMallStraightDowngradeCategoryValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_straight_downgrade_category", 31744, 0);
    }

    public static int getNaMallStraightDowngradeLastNativecardValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_straight_downgrade_last_nativecard", 31744, 0);
    }

    public static int getNaMallStraightDowngradeNativecardValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_straight_downgrade_nativecard", 31744, 0);
    }

    public static int getNaMallStraightDowngradeValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_straight_downgrade", 31744, 0);
    }

    public static int getNaMallStraightNoLoadingValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_straight_no_loading", 31744, 1);
    }

    public static int getPigeonPushOptValue() {
        return ABManager.getInstance().getIntValue(true, "pigeon_push_opt", 31744, 0);
    }

    public static int getPreloadShoppingClassValue() {
        return ABManager.getInstance().getIntValue(true, "preload_shopping_class", 31744, 0);
    }

    public static int getProductCardByLynxAirStrictModeValue() {
        return ABManager.getInstance().getIntValue(true, "product_card_by_lynx_air_strict_mode", 31744, 0);
    }

    public static int getProductCardSimilarityAbValue() {
        return ABManager.getInstance().getIntValue(true, "product_card_similarity_ab", 31744, 0);
    }

    public static int getProductDetailFoldOptValue() {
        return ABManager.getInstance().getIntValue(true, "product_detail_fold_opt", 31744, 0);
    }

    public static int getShopAnchorPreloadFrequencyLimitValue() {
        return ABManager.getInstance().getIntValue(true, "shop_anchor_preload_frequency_limit", 31744, -1);
    }

    public static int getShopConfigurationAbValue() {
        return ABManager.getInstance().getIntValue(true, "shop_configuration_ab", 31744, 0);
    }

    public static int getShopInfoviewReplaceValue() {
        return ABManager.getInstance().getIntValue(true, "shop_infoview_replace", 31744, 0);
    }

    public static int getShoppingAbilitiesAddCartDirectlyValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_add_cart_directly", 31744, 0);
    }

    public static int getShoppingAbilitiesEnterCartValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_enter_cart", 31744, 0);
    }

    public static int getShoppingAbilitiesOpenImValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_open_im", 31744, 0);
    }

    public static int getShoppingAbilitiesOpenProductDetailValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_open_product_detail", 31744, 0);
    }

    public static int getShoppingAbilitiesOpenSkuValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_open_sku", 31744, 0);
    }

    public static int getShoppingAbilitiesPdpCollectValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_pdp_collect", 31744, 0);
    }

    public static int getShoppingAbilitiesPdpShareValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_pdp_share", 31744, 0);
    }

    public static int getShoppingAbilitiesPreloadProductDetailValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_preload_product_detail", 31744, 0);
    }

    public static int getShoppingAbilitiesSubmitOrderDirectlyValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_submit_order_directly", 31744, 0);
    }

    public static int getShoppingAbilitiesWatchPdpActionValue() {
        return ABManager.getInstance().getIntValue(true, "shopping_abilities_watch_pdp_action", 31744, 0);
    }

    public static int getStoreHotSearchNativeValue() {
        return ABManager.getInstance().getIntValue(true, "store_hot_search_native", 31744, 0);
    }

    public static int getStoreListStyleValue() {
        return ABManager.getInstance().getIntValue(true, "store_list_style", 31744, 3);
    }

    public static int getStoreLiveOptimizeGroupValue() {
        return ABManager.getInstance().getIntValue(true, "store_live_optimize_group", 31744, 0);
    }

    public static int getStoreLiveOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "store_live_optimize", 31744, 0);
    }

    public static int getStoreProductCardColumnValue() {
        return ABManager.getInstance().getIntValue(true, "store_product_card_column", 31744, 0);
    }

    public static int getStoreRecommendInfoPositionValue() {
        return ABManager.getInstance().getIntValue(true, "store_recommend_info_position", 31744, 0);
    }

    public static int getStoreShowAddToCartButtonValue() {
        return ABManager.getInstance().getIntValue(true, "store_show_add_to_cart_button", 31744, 0);
    }

    public static int getStoreStatusOptimizeValue() {
        return ABManager.getInstance().getIntValue(true, "store_status_optimize", 31744, 0);
    }

    public static int getTabkitEnableDelayTablayoutValue() {
        return ABManager.getInstance().getIntValue(true, "tabkit_enable_delay_tablayout", 31744, 0);
    }

    public static int getTabkitEnablePrefetchApiValue() {
        return ABManager.getInstance().getIntValue(true, "tabkit_enable_prefetch_api", 31744, 0);
    }

    public static int getTabkitEnableTimeConsumingOptimiizeValue() {
        return ABManager.getInstance().getIntValue(true, "tabkit_enable_time_consuming_optimiize", 31744, 0);
    }

    public static int getWindowApiPrefetchValue() {
        return ABManager.getInstance().getIntValue(true, "window_api_prefetch", 31744, 0);
    }

    public static int getWindowLynxCardPrefetchValue() {
        return ABManager.getInstance().getIntValue(true, "window_lynx_card_prefetch", 31744, 0);
    }

    public static int getWindowOptCategoryValue() {
        return ABManager.getInstance().getIntValue(true, "window_opt_category", 31744, 0);
    }

    public static int getWindowOptTaskValue() {
        return ABManager.getInstance().getIntValue(true, "window_opt_task", 31744, 0);
    }

    public static int getWindowTransformerClassPreloadValue() {
        return ABManager.getInstance().getIntValue(true, "window_transformer_class_preload", 31744, 0);
    }

    public static int getWindowUseGoodsInnerflowValue() {
        return ABManager.getInstance().getIntValue(true, "window_use_goods_innerflow", 31744, 0);
    }

    public static int getWindowUseVideoInnerflowValue() {
        return ABManager.getInstance().getIntValue(true, "window_use_video_innerflow", 31744, 0);
    }

    public static int getWindowUseVideolistInnerflowValue() {
        return ABManager.getInstance().getIntValue(true, "window_use_videolist_innerflow", 31744, 0);
    }

    public static int getWindowViewPrefetchValue() {
        return ABManager.getInstance().getIntValue(true, "window_view_prefetch", 31744, 0);
    }

    public static Object getEcCanToMallFeedValue() {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = C189600hP.LIZ;
        return aBManager.getValueSafely(true, "ec_can_to_mall_feed", 31744, List.class, null);
    }

    public static Object getEcCommentHostListValue() {
        return ABManager.getInstance().getValueSafely(true, "ec_comment_host_list", 31744, List.class, C199500j0.LIZ);
    }

    public static Object getEcGoodsFeedHostListValue() {
        return ABManager.getInstance().getValueSafely(true, "ec_goods_feed_host_list", 31744, List.class, C199600j1.LIZ);
    }

    public static Object getEcHostPreConnectEcEcomValue() {
        return ABManager.getInstance().getValueSafely(true, "ec_opt_host_keep_alive", 31744, C2081507ys.class, EcomPreConnectExperiment.LIZ);
    }

    public static Object getEcImageUrlTransformAbtestMapValue() {
        return ABManager.getInstance().getValueSafely(true, "ec_image_url_transform_abtest_map", 31744, HashMap.class, null);
    }

    public static Object getEcLivePlayerDefaultResolutionValue() {
        return ABManager.getInstance().getValueSafely(true, "ec_live_player_default_resolution", 31744, HashMap.class, C089200Fb.LIZ);
    }

    public static Object getEcLiveToMallConfigValue() {
        ABManager aBManager = ABManager.getInstance();
        C1026570ciC c1026570ciC = C189800hR.LIZ;
        return aBManager.getValueSafely(true, "ec_live_to_mall_config", 31744, C1026570ciC.class, null);
    }

    public static Object getEcRequestDynamicThreadPriorityValue() {
        return ABManager.getInstance().getValueSafely(true, "ec_request_dynamic_thread_priority", 31744, ThreadPriorityConfig.class, ECThreadPriorityExperiment.LIZIZ);
    }

    public static Object getEcVideoToMallNMinGrassTypeValue() {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = C189700hQ.LIZ;
        return aBManager.getValueSafely(true, "ec_video_to_mall_n_min_grass_type", 31744, List.class, null);
    }

    public static String getEcomHomepageTopMallTitleValue() {
        return ABManager.getInstance().getStringValue(true, "ecom_homepage_top_mall_title", 31744, "商城");
    }

    public static Object getEcomPitayaMatchEventValue() {
        return ABManager.getInstance().getValueSafely(true, "ecom_pitaya_match_event", 31744, Map.class, AnonymousClass0148.LIZ);
    }

    public static int getNaMallStraightDispatchOptLeastDurationValue() {
        return ABManager.getInstance().getIntValue(true, "na_mall_straight_dispatch_opt_least_duration", 31744, 1000);
    }

    public static int getShopAnchorPreloadPlaytimeLimitValue() {
        return ABManager.getInstance().getIntValue(true, "shop_anchor_preload_playtime_limit", 31744, UserPublishActiveness.INVALID_VALUE);
    }
}
