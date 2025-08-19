package com.ss.android.ugc.aweme.lancet;

import X.C02JI;
import X.C1IIL;
import X.C2319031FjG;
import android.os.Build;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lancet.IntegrateConfigs;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public class IntegrateConfigs {
    public static final HashMap<String, Object> EMPTY = new HashMap<>();
    public static volatile HashMap<String, Object> config;

    public static void setDisableConfig() {
        config = EMPTY;
    }

    public static Map<String, Object> getConfig() {
        HashMap<String, Object> map = config;
        if (map != null) {
            return map;
        }
        HashMap<String, Object> map2 = (HashMap) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0004
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntegrateConfigs.lambda$getConfig$7((CallScope) obj);
            }
        });
        config = map2;
        return map2;
    }

    public static HashMap<String, Object> buildDyliteConfig() {
        HashMap<String, Object> map = new HashMap<>();
        if (C1IIL.LJI()) {
            map.put("patch_proxy_new_opt", 3);
            map.put("lego_preload_switch", 2147483640);
            Boolean bool = Boolean.TRUE;
            map.put("frankie_init_opt_ab", bool);
            map.put("open_get_LaunchInfo_opt", bool);
            map.put("init_cukaie_opt", bool);
            map.put("enable_mobile_flow_boot_finish", bool);
            map.put("init_applog_opt", 1);
            map.put("init_push_ensure_opt", 1);
            map.put("reparo_use_host_abi_helper", bool);
            map.put("degrade_view_inflate_ab", bool);
            map.put("main_add_tab_opt_enable", bool);
            map.put("sp_preload_opt", 1);
            map.put("enable_safemode_config_lazy", bool);
            map.put("enable_load_rewarded_ad_plugin_delay", bool);
            map.put("preload_feed_params_opt_ab", bool);
            map.put("preload_feed_download_params_opt_ab", 1);
            map.put("thin_memory_opt", 855);
            map.put("event_bus_business_logic_opt", 1);
            map.put("animation_delay_start_ab", 1);
            map.put("double_color_ball_invalidate_delay_ab", 1);
            map.put("fresco_fade_duration_disable_ab", 1);
            map.put("app_compat_init_opt", 1);
            map.put("font_callback_opt", 1);
            map.put("disable_audio_manager_helper", bool);
            map.put("enable_audio_focus_when_play", bool);
            map.put("down_volume_on_audio_focus_loss", bool);
            map.put("down_volume_percent_on_audio_focus_loss", Double.valueOf(0.2d));
            map.put("exclude_los_ab", bool);
            map.put("large_object_threshold_ab", 1);
            map.put("disable_redundant_monitor", bool);
            map.put("mali_mem_optimizer", 1);
            map.put("anti_addiction_bg_opt_enable", bool);
            map.put("short_cut_bg_opt_enable", bool);
            map.put("familiar_shake_bg_opt_enable", bool);
            map.put("recommend_api_bg_opt_enable", bool);
            map.put("ug_undertake_bg_opt_enable", bool);
            map.put("first_feed_im_opt_enable", 2);
            map.put("enable_meta_on_demand", bool);
            map.put("enable_meta_and_extra_cache", bool);
            map.put("enable_dash_bitrate_format", bool);
            map.put("enable_playerkit_dash_bitrate_format", bool);
            map.put("JatoBootDisableClassVerify", bool);
            map.put("main_title_mo_opt", 1);
            map.put("home_tab_layout", 1);
        }
        if (C2319031FjG.LJFF()) {
            map.put("app_compat_skip_inset_opt", 3);
            map.put("skip_inset_listener", 6);
        }
        return map;
    }

    public static HashMap<String, Object> buildLegouConfig() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("feed_cache_eliminate_duplicate", 12);
        map.put("feed_cache_qps_opt_ab", 3);
        map.put("feed_cache_preload_image_ab", 3);
        map.put("is_feed_load_cache_v3_time", 72);
        Boolean bool = Boolean.TRUE;
        map.put("video_preload_bugfix_enable", bool);
        map.put("feed_load_cache_update_live_status", 2);
        map.put("feed_cache_load_timeout", 3000);
        map.put("front_fetch_feed_cache", 0);
        map.put("legou_feed_cache_opt_enable", bool);
        if (C1IIL.LJIIJJI()) {
            map.put("patch_proxy_new_opt", 3);
            map.put("player_setting_preloader_async_v2", bool);
            map.put("player_setting_preloader_proxy_wait_time", 1000);
            map.put("player_option_read_opt", 1);
            Boolean bool2 = Boolean.FALSE;
            map.put("is_ttplayer_plugin_enabled", bool2);
            map.put("player_cookie_lazy_get_exp", bool);
            map.put("disable_add_media_process_url", bool);
            map.put("player_init_task_opt", 1);
            map.put("disable_audio_manager_helper", bool);
            map.put("enable_audio_focus_when_play", bool);
            map.put("down_volume_on_audio_focus_loss", bool);
            map.put("down_volume_percent_on_audio_focus_loss", Double.valueOf(0.2d));
            map.put("avatar_image_async_opt", 1);
            map.put("gc_suppress_opt", 15);
            map.put("misc_log_opt_opt", bool);
            map.put("measure_once_opt", 2);
            map.put("apm_net_monitor_opt_ab", bool);
            map.put("feed_cover_enable_when_playing", bool2);
            map.put("mali_mem_optimizer", 1);
            map.put("first_feed_jank_opt_enable", bool);
            map.put("not_repeat_start_message_log", bool);
            map.put("is_async_report_coldlog_new", bool);
            map.put("emoji_on_demand_lazy_init_opt", bool);
            map.put("image_load_complete_delay_ab", bool);
            map.put("live_strategy_opt_enable", bool);
            map.put("ab_exp_config_opt_enable", bool);
            map.put("apm_cpu_alloc_opt", 1);
            map.put("player_option_gskey_cpu_native_refresh", 1);
            map.put("loading_animation_delay_time", 600);
            map.put("music_animation_resume_fix", bool);
            map.put("first_frame_animation_delay_time", 600);
            map.put("enable_meta_on_demand", bool);
            map.put("enable_meta_and_extra_cache", bool);
            map.put("enable_dash_bitrate_format", bool);
            map.put("enable_playerkit_dash_bitrate_format", bool);
            map.put("JatoBootDisableClassVerify", bool);
            map.put("alog_install_enable_time_by_day", 7);
            map.put("reduce_invalidate_opt", 1);
            map.put("l_refresh_opt", 1);
            map.put("NpthAnrOptlAB", bool);
        }
        return map;
    }

    public static HashMap<String, Object> buildDouyinConfig() {
        HashMap<String, Object> map = new HashMap<>();
        if (C1IIL.LJII()) {
            map.put("patch_proxy_new_opt", 3);
            Boolean bool = Boolean.TRUE;
            map.put("player_setting_preloader_async_v2", bool);
            map.put("player_setting_preloader_proxy_wait_time", 1000);
            map.put("player_option_read_opt", 1);
            Boolean bool2 = Boolean.FALSE;
            map.put("is_ttplayer_plugin_enabled", bool2);
            map.put("player_cookie_lazy_get_exp", bool);
            map.put("disable_add_media_process_url", bool);
            map.put("player_init_task_opt", 1);
            map.put("disable_audio_manager_helper", bool);
            map.put("enable_audio_focus_when_play", bool);
            map.put("down_volume_on_audio_focus_loss", bool);
            map.put("down_volume_percent_on_audio_focus_loss", Double.valueOf(0.2d));
            map.put("avatar_image_async_opt", 1);
            map.put("gc_suppress_opt", 15);
            map.put("misc_log_opt_opt", bool);
            map.put("measure_once_opt", 2);
            map.put("apm_net_monitor_opt_ab", bool);
            map.put("feed_cover_enable_when_playing", bool2);
            map.put("animation_delay_start_ab", 2);
            map.put("double_color_ball_invalidate_delay_ab", 2);
            map.put("fresco_fade_duration_disable_ab", 2);
            map.put("opt_download_cache_ab", 1000);
            map.put("delay_init_download_cache_ab", 30000);
            map.put("download_monit_report_ab", bool);
            map.put("mali_mem_optimizer", 1);
            map.put("first_feed_jank_opt_enable", bool);
            map.put("not_repeat_start_message_log", bool);
            map.put("is_async_report_coldlog_new", bool);
            map.put("emoji_on_demand_lazy_init_opt", bool);
            map.put("image_load_complete_delay_ab", bool);
            map.put("live_strategy_opt_enable", bool);
            map.put("ab_exp_config_opt_enable", bool);
            map.put("task_after_boot_finish_priority_degrade_experiment", bool);
            map.put("task_after_boot_finish_priority", 2);
            map.put("lucky_sdk_init_ab", 255);
            map.put("keva_obtain_opt_ab", 4);
            map.put("degrade_view_inflate_ab", bool);
            map.put("opt_apm_traffic_opt_ab", 4002);
            map.put("permission_settings_request_ab", 1);
            map.put("cold_launch_request_opt_experiment", bool);
            map.put("red_point_opt_experiment", bool);
            map.put("player_delay_setting_response", 5005000);
            map.put("apm_cpu_alloc_opt", 1);
            map.put("player_option_gskey_cpu_native_refresh", 1);
            map.put("loading_animation_delay_time", 600);
            map.put("music_animation_resume_fix", bool);
            map.put("first_frame_animation_delay_time", 600);
            map.put("enable_meta_on_demand", bool);
            map.put("enable_meta_and_extra_cache", bool);
            map.put("enable_dash_bitrate_format", bool);
            map.put("enable_playerkit_dash_bitrate_format", bool);
            map.put("hybrid_monitor_bid_regex_optimize", bool);
            map.put("JatoBootDisableClassVerify", bool);
            map.put("push_process_background_delay_time", 0);
            map.put("alog_install_enable_time_by_day", 7);
            map.put("reduce_invalidate_opt", 1);
            map.put("l_refresh_opt", 1);
            map.put("NpthAnrOptlAB", bool);
        }
        if (C2319031FjG.LJ()) {
            map.put("measure_once_opt", 3);
            map.put("fl_opt", 1);
        }
        Integer num = C02JI.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (IPadCommonServiceDelegate.INSTANCE.LJIIL() && C02JI.LIZIZ() >= 1) {
            HashMap map2 = new HashMap();
            map2.put("douyin_task_slide_schedule_ab", "{\"enable\":true,\"task_on_slide_para\":\"HeapTaskDaemon,-1,10;Jit thread pool,-1,10;LegoHandler,-1,10;NitaThreadForLi,-1,10;AsyncInflateHan,-1,10\",\"task_not_slide_para\":\"HeapTaskDaemon,-1,-10;Jit thread pool,-1,-10;LegoHandler,-1,-10;NitaThreadForLi,-1,10;AsyncInflateHan,-1,-10\",\"should_update_data_background\":false}");
            map2.put("degrade_common_item_feed_only", 1);
            map2.put("nita_pre_create_degrade_main_root_frag", 1);
            map2.put("feed_long_desc_text_future_thread", 1);
            Boolean bool3 = Boolean.TRUE;
            map2.put("video_detail_nita_check_opt", bool3);
            map2.put("video_detail_lazy_thread_opt", 1);
            map2.put("comment_item_pre_create_task_opt", 1);
            map2.put("im_preload_degrade", Boolean.FALSE);
            if (C02JI.LIZJ()) {
                map2.put("nunki_strategy_opt", bool3);
                map2.put("nunki_group_degrade", "{\"strategies\":[\"enable_clean_mode_degrade\",\"enable_share_widget_anim_degrade\",\"enable_bootfinish_opt_low_device_degrade\",\"enable_bootfinish_opt_remove_degrade\",\"enable_poi_card_degrade\",\"enable_spot_mask_degrade\",\"enable_vision_search_degrade\",\"enable_music_creation_guide_degrade\",\"enable_xground_degrade\",\"enable_ug_launcher_toast_degrade\",\"enable_push_params_manager_degrade\",\"enable_report_exam_pass_degrade\",\"enable_mainpage_corner_view_degrade\",\"enable_nita_preload_degrade\",\"aweme_im_init_delay\",\"tool_preload\",\"hot_spot_use_lynx_bar\",\"familiar_unfollow_actionbtn_anim\"],\"condsid\":2340002,\"conds\":[{\"cond\":[{\"fac\":\"nunki_default_feature\",\"op\":\"=\",\"val\":\"0\",\"typ\":\"STRING\"}],\"res\":{\"sched\":\"DEGRADE\",\"val\":\"0\"}}]}");
                map2.put("nunki_group_delay_5000", "{\"strategies\":[\"enable_teen_dialog_degrade\",\"enable_push_params_manager_degrade\",\"enable_plugin_fetch_degrade\",\"nunki_abevent_delay\"],\"condsid\":2340001,\"conds\":[{\"cond\":[{\"fac\":\"nunki_default_feature\",\"op\":\"=\",\"val\":\"0\",\"typ\":\"STRING\"}],\"res\":{\"sched\":\"DELAY\",\"val\":\"5000\"}}]}");
            }
            map.putAll(map2);
        }
        return map;
    }

    public static HashMap<String, Object> buildHotsoonConfig() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("enable_multi_progressbar_expand_touch", 1);
        map.put("collect_expose_ui_size_type", 0);
        map.put("statistic_lib_opt", 7);
        map.put("enable_performance_ad_info", 1);
        Boolean bool = Boolean.TRUE;
        map.put("dynamic_digg_style", bool);
        map.put("init_push_ensure_opt", 1);
        map.put("feed_comment_icon_focus_experiment", 1);
        map.put("event_bus_business_opt", bool);
        map.put("awe_privacy_unauthorized_item_filter", bool);
        map.put("follow_bell_push_function_guide_opt", 1);
        map.put("aweme_im_timecost_optimize", 1);
        map.put("notice_interactive_group_update_optimise_enable", bool);
        map.put("sms_check_phone_available", 1);
        map.put("enable_dash_bitrate_fix", bool);
        map.put("slides_unified_ux_with_single_photo", bool);
        map.put("comment_list_performance_opt_pre_vh", 0);
        map.put("item_position_to_present_just_watched_bubble", 12);
        map.put("apm_opt_power_new", 2);
        map.put("preload_mini_app_plugin_exp", 1);
        map.put("enable_shareIcon_animation", 2);
        map.put("feed_place_holder_strategy", 2);
        Boolean bool2 = Boolean.FALSE;
        map.put("collect_expose_share_use_dot", bool2);
        map.put("open_get_LaunchInfo_opt", bool);
        map.put("live_pre_pull_stream_boot", 3);
        map.put("async_call_mini_app", 2);
        map.put("im_social_aggr_without_anti_addiction", 1);
        map.put("phone_pre_request_strategy", 1);
        map.put("collect_expose_show_collect_count", bool2);
        map.put("alog_control_opt", bool);
        map.put("main_pager_slide_opt", 1);
        map.put("endorsement_component_enable", bool2);
        map.put("notice_unread_count_optimise_enable", bool);
        map.put("nearby_net_retry_plan", 3);
        map.put("lego_inflate_lock_opt", 1);
        map.put("abmock_keva_opt_type", 2);
        map.put("feed_interaction_adjust_btn_and_bar_priority_strategy", 3);
        map.put("system_large_font_scale_classify", 1);
        map.put("enable_log_aweme_show_info", bool);
        map.put("im_close_friends_status_lcpush", 1);
        map.put("login_protocol_bubble_auto_show_type", 1);
        map.put("enable_api_user_init_task_lazy", bool);
        map.put("im_skylight_interaction_reverse", 0);
        map.put("follow_list_recent_update_optimize_experience", 1);
        map.put("comment_linear_label", 1);
        map.put("enable_applog_event_sampling", bool);
        map.put("preload_class", bool2);
        map.put("follow_the_end_of_the_text", bool);
        map.put("opt_slow_get_process_name", bool);
        map.put("publish_video_strategy_type", 2);
        map.put("origin_url_cache_opt", 0);
        map.put("enable_ad_feedback_long_press_guide_preload", 1);
        map.put("ad_h5_opt_no_preload", bool);
        map.put("frankie_init_opt_ab", bool);
        map.put("enable_app_info_mini_app_cache", bool);
        map.put("keva_bak_sp", bool2);
        map.put("follow_feed_preload_video_view_holder", 1);
        map.put("im_group_list_opt", 1);
        map.put("comment_list_performance_opt_data", 1);
        map.put("push_guide_style", 1);
        map.put("enable_mobile_flow_boot_finish", bool);
        map.put("ec_inflow_feed_content_consume_video_opt", 3);
        map.put("show_enterprise_verify_tag", bool2);
        map.put("recommend_feed_live_class_settings_preload", 2);
        map.put("desc_collapse_max_line", 2);
        map.put("lock_opt_screen_info", bool);
        map.put("nearby_feed_fmp_preload_view_holder", 4);
        map.put("player_surfacetexture_keep", 0);
        map.put("im_action_bar_config_fallback", bool2);
        map.put("live_feed_refresh_interval", 30);
        map.put("init_cukaie_opt", bool);
        map.put("profile_scroll_opt", 1);
        map.put("reverse_imservice_ab", bool2);
        map.put("applog_user_id_fix", bool);
        map.put("profile_quick_to_top_arrow_enable", 1);
        map.put("comment_feed_button_area_experiment", 2);
        map.put("enable_user_center", bool);
        map.put("scroll_bg_task_opt", 1);
        map.put("fix_feed_black_background_enable", bool2);
        map.put("feed_animation_observe_optimize", bool);
        map.put("im_video_uploading_cache_clean", 1);
        map.put("im_lock_opt_ab", 3);
        map.put("optimize_user_service_option", 101);
        map.put("system_font_scale_classify", bool);
        map.put("enable_quota_lazy", bool);
        map.put("im_strange_garbage_list", 1);
        map.put("patch_proxy_new_opt", 1);
        map.put("im_feed_avatar_quick_reply", 3);
        map.put("enable_slides_progressbar_drag", 1);
        map.put("recommend_card_test_type", 1);
        map.put("collect_expose_collect_btn_index", -1);
        map.put("badge_color_unify", bool);
        map.put("recommend_feed_duplicate_consumption", 2);
        map.put("nearby_use_common_location_interface", bool);
        map.put("fix_player_quick_post_bug", 1);
        map.put("im_demote_unread_count_interval_y_days", 7);
        map.put("familiar_cold_start_query_db_video_record", bool);
        map.put("panda_opt_logic_experiment", bool);
        map.put("show_fully_format_desc_when_expand", bool);
        map.put("popview_blacklist", bool);
        map.put("enable_account_lazy", 3);
        map.put("familiar_profile_visitor_allow_enterprise", bool);
        map.put("remove_rec_support_revert", bool);
        map.put("enable_video_quality_migrate_bytebench", bool);
        map.put("init_applog_opt", 1);
        map.put("add_lock_to_pre_task_method", bool);
        map.put("comment_list_adapter_reuse_opt", 1);
        map.put("feed_ad_async_log", bool);
        map.put("comment_send_icon_style", 3);
        map.put("im_fresco_cache_with_md5", 1);
        map.put("splash_param_optimize_enabled", bool2);
        map.put("im_demote_unread_count_after_x_days", 7);
        map.put("panda_opt_high_frequency_function_experiment", bool);
        map.put("loudness_dialog_clean_local_times", 1);
        map.put("others_comment_link_50_display", bool);
        map.put("enable_story_progressbar_drag", 1);
        map.put("pop_view_manager_opt", 3);
        map.put("layout_inflate_lock2", bool);
        map.put("enable_fcoin_manager_settle", bool);
        map.put("get_server_did_opt", bool);
        map.put("comment_list_performance_opt_nita", 0);
        map.put("opt_dixintong_sdk", bool);
        map.put("im_notice_tab_yellow_dot_reverse", 2);
        map.put("remove_music_cover_anim", 2);
        map.put("pinch_pip_support_slides_story", bool);
        map.put("push_guide_exit_strategy", 1);
        map.put("opt_popview_coroutine", bool);
        map.put("im_fansgroup_mute", 2);
        map.put("im_skylight_enhance_light_interaction", 0);
        map.put("auto_retry_publish_plan", 2);
        map.put("duplicate_anchor_light_web_page_opt", 1);
        map.put("im_sdk_use_conversation_check_util", 1);
        map.put("enable_video_abstract", 3);
        map.put("preload_aweme_manager", bool);
        map.put("main_page_touch_opt_ab", bool);
        map.put("enable_app_log_get_uid_from_event", bool);
        map.put("preload_media_codec", bool2);
        map.put("passport_profile_combine_enable", 1);
        map.put("applog_pack_misc_cpu_exception", 2);
        map.put("comment_pull_up_duration", 150);
        map.put("feed_desc_lines_count", 4);
        map.put("im_create_index_on_msg_table", bool);
        map.put("im_msg_db_reconstruct", bool);
        map.put("comment_list_performance_opt_mob", 1);
        map.put("bg_task_opt_ab", 15);
        map.put("im_skylight_support_config_v1", bool);
        map.put("im_skylight_support_config_v2", bool);
        map.put("preload_feed_parse_adapter", 48);
        map.put("init_router_opt", 2);
        map.put("profile_follow_guide_optimize_dismiss", 0);
        map.put("ab_appinfo_bridge_opt", bool);
        map.put("comment_icon_title_string", 2);
        map.put("bottom_bar_music_bar_hidden", bool);
        return map;
    }

    public static HashMap<String, Object> buildJingxuanConfig() {
        HashMap<String, Object> map = new HashMap<>();
        if (C1IIL.LJIIJ()) {
            map.put("patch_proxy_new_opt", 3);
            Boolean bool = Boolean.TRUE;
            map.put("player_setting_preloader_async_v2", bool);
            map.put("player_setting_preloader_proxy_wait_time", 1000);
            map.put("player_option_read_opt", 1);
            Boolean bool2 = Boolean.FALSE;
            map.put("is_ttplayer_plugin_enabled", bool2);
            map.put("player_cookie_lazy_get_exp", bool);
            map.put("disable_add_media_process_url", bool);
            map.put("player_init_task_opt", 1);
            map.put("disable_audio_manager_helper", bool);
            map.put("enable_audio_focus_when_play", bool);
            map.put("down_volume_on_audio_focus_loss", bool);
            map.put("down_volume_percent_on_audio_focus_loss", Double.valueOf(0.2d));
            map.put("avatar_image_async_opt", 1);
            map.put("gc_suppress_opt", 15);
            map.put("misc_log_opt_opt", bool);
            map.put("measure_once_opt", 2);
            map.put("apm_net_monitor_opt_ab", bool);
            map.put("feed_cover_enable_when_playing", bool2);
            map.put("animation_delay_start_ab", 2);
            map.put("double_color_ball_invalidate_delay_ab", 2);
            map.put("fresco_fade_duration_disable_ab", 2);
            map.put("opt_download_cache_ab", 1000);
            map.put("delay_init_download_cache_ab", 30000);
            map.put("download_monit_report_ab", bool);
            map.put("mali_mem_optimizer", 1);
            map.put("first_feed_jank_opt_enable", bool);
            map.put("not_repeat_start_message_log", bool);
            map.put("is_async_report_coldlog_new", bool);
            map.put("emoji_on_demand_lazy_init_opt", bool);
            map.put("image_load_complete_delay_ab", bool);
            map.put("live_strategy_opt_enable", bool);
            map.put("ab_exp_config_opt_enable", bool);
            map.put("task_after_boot_finish_priority_degrade_experiment", bool);
            map.put("task_after_boot_finish_priority", 2);
            map.put("lucky_sdk_init_ab", 255);
            map.put("keva_obtain_opt_ab", 4);
            map.put("degrade_view_inflate_ab", bool);
            map.put("opt_apm_traffic_opt_ab", 4002);
            map.put("permission_settings_request_ab", 1);
            map.put("cold_launch_request_opt_experiment", bool);
            map.put("red_point_opt_experiment", bool);
            map.put("player_delay_setting_response", 5005000);
            map.put("apm_cpu_alloc_opt", 1);
            map.put("player_option_gskey_cpu_native_refresh", 1);
            map.put("loading_animation_delay_time", 600);
            map.put("music_animation_resume_fix", bool);
            map.put("first_frame_animation_delay_time", 600);
            map.put("enable_meta_on_demand", bool);
            map.put("enable_meta_and_extra_cache", bool);
            map.put("enable_dash_bitrate_format", bool);
            map.put("enable_playerkit_dash_bitrate_format", bool);
            map.put("hybrid_monitor_bid_regex_optimize", bool);
            map.put("JatoBootDisableClassVerify", bool);
            map.put("push_process_background_delay_time", 0);
            map.put("alog_install_enable_time_by_day", 7);
            map.put("reduce_invalidate_opt", 1);
            map.put("l_refresh_opt", 1);
            map.put("NpthAnrOptlAB", bool);
        }
        Boolean bool3 = Boolean.TRUE;
        map.put("shopping_plugin_load_opt_ab", bool3);
        map.put("ws_connect_op", 2);
        map.put("ws_connect_op_not_start_push_service", bool3);
        map.put("disable_main_process_monitor_exp", bool3);
        map.put("jingxuan_push_disable_new_process", bool3);
        map.put("not_repeat_start_message_log", bool3);
        map.put("sec_sdk_opt_ab", 3);
        map.put("json_cache_opt", 1);
        map.put("json_aggregation_opt", bool3);
        map.put("danmaku_ultra_enable", bool3);
        map.put("danmaku_dynamic_frame_rate_blank_threshold", 1000);
        map.put("danmaku_new_structure_seamless_ab", 1);
        map.put("ec_font_preload_opt_ab", bool3);
        map.put("init_widget_task_opt_ab", bool3);
        map.put("ruler_init_opt_ab", 1);
        map.put("feed_cache_delay_network_ab", Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        map.put("delete_engine_default_catch_file", bool3);
        map.put("averrorinfo_func_lancet", bool3);
        map.put("open_string_builder_optimize", bool3);
        Boolean bool4 = Boolean.FALSE;
        map.put("enable_network_quality_detect", bool4);
        map.put("video_detail_nita_preload_v4", 1);
        map.put("video_detail_seek_bar_preload", 1);
        Boolean boolLJIIIZ = C1IIL.LJIIIZ();
        if (boolLJIIIZ != null) {
            if (!boolLJIIIZ.booleanValue()) {
                map.put("watch_later_jx_sidebar_fix", 0);
                map.put("detail_drag_exit_ml_video", "{\"use_holder_card\":false,\"enable_system_back_anim\":true,\"async_opt\":false,\"enable\":false,\"swipe_background_opt\":false,\"enable_drag_down\":false}");
                map.put("detail_drag_clear_opt", bool4);
                map.put("comment_full_page_fold_opt", bool4);
                map.put("watch_later_remove_fix", bool4);
                map.put("feed_jx_elder_adapt", bool4);
                map.put("watch_later_progress_exp", bool4);
                map.put("seekbar_pop_over_exp", bool4);
                map.put("landscape_continue_play_fix", bool4);
                map.put("landscape_fold_rotate_fix", bool4);
                map.put("continue_play_time_mob", bool4);
                map.put("jx_listen_icon_style", 0);
                map.put("progress_thumb_sr_exp", 0);
                map.put("jx_player_moveup_calc_opt", 0);
                map.put("listen_aweme_mid_recommend", 0);
                map.put("jx_fanta_feed_save_pack_timing_ab", bool4);
                map.put("jx_landscape_move_up_percent_android", Float.valueOf(3.28f));
            } else if (boolLJIIIZ.booleanValue()) {
                map.put("watch_later_jx_sidebar_fix", 1);
                map.put("detail_drag_exit_ml_video", "{\"use_holder_card\":false,\"enable_system_back_anim\":false,\"async_opt\":true,\"enable\":true,\"swipe_background_opt\":true,\"enable_drag_down\":false}");
                map.put("detail_drag_clear_opt", bool3);
                map.put("comment_full_page_fold_opt", bool3);
                map.put("watch_later_remove_fix", bool3);
                map.put("feed_jx_elder_adapt", bool3);
                map.put("watch_later_progress_exp", bool3);
                map.put("seekbar_pop_over_exp", bool3);
                map.put("landscape_continue_play_fix", bool3);
                map.put("landscape_fold_rotate_fix", bool3);
                map.put("continue_play_time_mob", bool3);
                map.put("jx_listen_icon_style", 1);
                map.put("progress_thumb_sr_exp", 1);
                map.put("jx_player_moveup_calc_opt", 1);
                map.put("listen_aweme_mid_recommend", 1);
                map.put("jx_fanta_feed_save_pack_timing_ab", bool3);
                map.put("jx_landscape_move_up_percent_android", Float.valueOf(7.06f));
            }
        }
        Keva keva = JXNewUserFirstLaunchOptAB.LIZ;
        if (JXNewUserFirstLaunchOptAB.LIZIZ()) {
            String str = Build.HARDWARE;
            String str2 = Build.BRAND;
            if (!StringsKt__StringsJVMKt.equals(str2, "honor", true) && !StringsKt__StringsJVMKt.equals(str2, "huawei", true)) {
                Intrinsics.checkNotNull(str);
                if (StringsKt__StringsJVMKt.startsWith$default(str, "mt", false, 2, null)) {
                    map.put("douyin_framework_perflock_control_ab", "{\"enable\": true,\"type\": 8,\"perflock_param_string\": null,\"timeout\": 20000}");
                } else if (StringsKt__StringsJVMKt.startsWith$default(str, "qcom", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "msm", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "qsc", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "sdm", false, 2, null)) {
                    if (StringsKt__StringsJVMKt.equals(str2, "vivo", true)) {
                        map.put("douyin_framework_perflock_control_ab", "{\"enable\": true,\"type\": 7,\"perflock_param_string\": null,\"timeout\": 20000}");
                        return map;
                    }
                    map.put("douyin_framework_perflock_control_ab", "{\"enable\": true,\"type\": 1,\"perflock_param_string\": null,\"timeout\": 20000}");
                    map.put("douyin_qualcomm_untrusted_issue_fix_enable", bool3);
                    return map;
                }
            } else {
                map.put("douyin_framework_perflock_control_ab", "{\"enable\": true,\"type\": 4,\"perflock_param_string\": null,\"timeout\": 20000}");
                return map;
            }
        }
        return map;
    }

    public static HashMap<String, Object> buildHubbleConfig() {
        HashMap<String, Object> map = new HashMap<>();
        if (C1IIL.LJIIIIZZ()) {
            map.put("patch_proxy_new_opt", 3);
            Boolean bool = Boolean.TRUE;
            map.put("player_setting_preloader_async_v2", bool);
            map.put("player_setting_preloader_proxy_wait_time", 1000);
            map.put("player_option_read_opt", 1);
            Boolean bool2 = Boolean.FALSE;
            map.put("is_ttplayer_plugin_enabled", bool2);
            map.put("player_cookie_lazy_get_exp", bool);
            map.put("disable_add_media_process_url", bool);
            map.put("player_init_task_opt", 1);
            map.put("disable_audio_manager_helper", bool);
            map.put("enable_audio_focus_when_play", bool);
            map.put("down_volume_on_audio_focus_loss", bool);
            map.put("down_volume_percent_on_audio_focus_loss", Double.valueOf(0.2d));
            map.put("avatar_image_async_opt", 1);
            map.put("gc_suppress_opt", 15);
            map.put("misc_log_opt_opt", bool);
            map.put("measure_once_opt", 2);
            map.put("apm_net_monitor_opt_ab", bool);
            map.put("feed_cover_enable_when_playing", bool2);
            map.put("animation_delay_start_ab", 2);
            map.put("double_color_ball_invalidate_delay_ab", 2);
            map.put("fresco_fade_duration_disable_ab", 2);
            map.put("opt_download_cache_ab", 1000);
            map.put("delay_init_download_cache_ab", 30000);
            map.put("download_monit_report_ab", bool);
            map.put("mali_mem_optimizer", 1);
            map.put("first_feed_jank_opt_enable", bool);
            map.put("not_repeat_start_message_log", bool);
            map.put("is_async_report_coldlog_new", bool);
            map.put("emoji_on_demand_lazy_init_opt", bool);
            map.put("image_load_complete_delay_ab", bool);
            map.put("live_strategy_opt_enable", bool);
            map.put("ab_exp_config_opt_enable", bool);
            map.put("task_after_boot_finish_priority_degrade_experiment", bool);
            map.put("task_after_boot_finish_priority", 2);
            map.put("lucky_sdk_init_ab", 255);
            map.put("keva_obtain_opt_ab", 4);
            map.put("degrade_view_inflate_ab", bool);
            map.put("opt_apm_traffic_opt_ab", 4002);
            map.put("permission_settings_request_ab", 1);
            map.put("cold_launch_request_opt_experiment", bool);
            map.put("red_point_opt_experiment", bool);
            map.put("player_delay_setting_response", 5005000);
            map.put("apm_cpu_alloc_opt", 1);
            map.put("player_option_gskey_cpu_native_refresh", 1);
            map.put("loading_animation_delay_time", 600);
            map.put("music_animation_resume_fix", bool);
            map.put("first_frame_animation_delay_time", 600);
            map.put("enable_meta_on_demand", bool);
            map.put("enable_meta_and_extra_cache", bool);
            map.put("enable_dash_bitrate_format", bool);
            map.put("enable_playerkit_dash_bitrate_format", bool);
            map.put("hybrid_monitor_bid_regex_optimize", bool);
            map.put("JatoBootDisableClassVerify", bool);
            map.put("push_process_background_delay_time", 0);
            map.put("alog_install_enable_time_by_day", 7);
            map.put("reduce_invalidate_opt", 1);
            map.put("l_refresh_opt", 1);
            map.put("NpthAnrOptlAB", bool);
            map.put("init_c2_feed_opt_by_scene", "homepage_search_home");
            map.put("gson_reflect_opt", 7);
            map.put("feed_double_column_cover_evaluation", 1);
            map.put("thread_convergence_ab", 82);
            map.put("thread_convergence_count_ab", 65584);
            map.put("thread_dredge_interval_ab", 10);
            map.put("thread_filter_keva_ab", bool);
            map.put("adjust_app_thread_pool_boot", 96064);
            map.put("thread_serious_block_ab", 3000);
            map.put("douyin_native_thread_shrink_immediate", bool);
            map.put("out_of_memory_error_heap_gc", 120);
            map.put("gson_av_upload_misc_opt", bool);
            map.put("account_login_ui_opt", 1);
            map.put("preload_mini_app_plugin_exp", 1);
            map.put("upload_mini_app_invoke", bool2);
            map.put("async_call_mini_app", 2);
            map.put("im_lock_opt_ab", 3);
            map.put("reverse_imservice_ab", bool2);
            map.put("preload_aweme_manager", bool);
            map.put("preload_feed_parse_adapter", 48);
            map.put("feed_cache_eliminate_duplicate", 12);
            map.put("feed_cache_filter_hot_list", bool);
            map.put("abmock_v1_uninstall", 3);
            map.put("sp_preload_opt", 1);
            map.put("tt_web_view_process_opt", bool);
            map.put("feed_cache_fix_refresh_clear", bool);
            map.put("aot_in_background", bool);
            map.put("push_process_background", bool);
            map.put("enable_safemode_config_lazy", bool);
            map.put("opt_bullet_preload_config", 3);
            map.put("timon_init_opt", 1);
            map.put("reparo_use_host_abi_helper", bool);
            map.put("keva_thread_count_ab", 11);
            map.put("user_cache_opt", 2);
            map.put("main_add_tab_opt_enable", bool);
            map.put("timon_ab_enable", 15);
            map.put("player_disable_pre_block", bool);
            map.put("player_enable_audio_manager_lancet", bool);
            map.put("player_setting_texture_render_log_level", 3);
            map.put("player_disable_pre_buffer_update", bool);
            map.put("player_setting_update_audio_addr_when_player_reset", bool);
            map.put("enable_ad_feedback_xbridge_v3", 3);
            map.put("enable_ad_bottom_label_xbridge_v3", 3);
            map.put("enable_ad_card_xbridge_v3", 3);
            map.put("enable_ad_popup_web_page_xbridge_v3", 3);
            map.put("enable_ad_anchor_xbridge_v3", 3);
            map.put("enable_ad_button_xbridge_v3", 3);
            map.put("enable_ad_light_web_page_xbridge_v3", 3);
            map.put("enable_ad_mask_xbridge_v3", 3);
            map.put("helios_method_invoke_opt", bool);
            map.put("applog_delay_load_filter_opt", bool);
            map.put("layout_inflate_lock2", bool);
            map.put("lock_opt_user", bool);
            map.put("lock_opt_screen_info", bool);
            map.put("touch_event_business_opt", 9);
            map.put("vp_slide_can_scroll_opt", 2);
            map.put("remove_music_cover_anim_fix", bool);
            map.put("kvp_slide_up_opt", bool);
            map.put(IMOptSubThreadExperiment.KEY_AB_KEVA, 15);
            map.put("setting_callback_opt_ab", bool);
            map.put("main_page_touch_opt_ab", bool);
            map.put("splash_preload_delay", 10000);
            map.put("key_enable_hot_launch_request_delay", 0);
            map.put("im_delay_rebuild_options_ms", 30000);
            map.put("applog_pack_misc_cpu_exception", 2);
            map.put("c2_feed_disk_cache_opt", 3);
            map.put("account_phone_one_key_time_opt", 1);
            map.put("login_panel_animation_opt", 1);
            map.put("shared_login_sdk_auth_timeout", -1);
            map.put("simplayer_enable_common_handler_thread", bool);
            map.put("simplayer_disable_java_load_controll_opt", bool);
            map.put("simplayer_enable_create_player_opt", bool);
            map.put("simplayer_disable_cold_boot_effect", bool);
            map.put("player_setting_enable_odd_opt2", bool);
            map.put("enable_precise_async_init", bool);
            map.put("ddpf_search_scenario_ab", bool);
            map.put("nita_view_tag_interceptor", bool);
            map.put("search_block_other_page_nita_view_tag_ab", bool);
            map.put("feed_reduce_render_node", 1);
            map.put("feed_reduce_render_node_layout_type_config", 1);
            map.put("hp_tab_perf_opt_v1", 1);
            map.put("sec_sdk_opt_ab", 3);
            map.put("json_cache_opt", 1);
            map.put("player_option_smart_flow_key_50", 3);
            map.put("ec_font_preload_opt_ab", bool);
            map.put("init_widget_task_opt_ab", bool);
            map.put("ruler_init_opt_ab", 1);
            map.put("feed_cache_delay_network_ab", Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            map.put("delete_engine_default_catch_file", bool);
            map.put("averrorinfo_func_lancet", bool);
            map.put("open_string_builder_optimize", bool);
            map.put("enable_network_quality_detect", bool2);
            map.put("thread_convergence_opt_config", 1);
            map.put("video_detail_nita_preload_v4", 1);
            map.put("video_detail_seek_bar_preload", 1);
            map.put("player_option_disable_split_voice_write_v2", 1);
            map.put("live_strategy_service_anr_opt", bool);
            map.put("live_preview_setting_fetch_opt", bool);
            map.put("player_enable_thread_priorit", 0);
            map.put("player_enable_session_thread_priorit", 0);
            map.put("player_option_enable_vc2_thread_priority", 0);
            map.put("player_mc_enable_output_check", 1);
        }
        return map;
    }

    public static Object getValue(String str) {
        Map<String, Object> config2 = getConfig();
        if (config2 != EMPTY) {
            return config2.get(str);
        }
        return null;
    }

    public static /* synthetic */ CallResult lambda$getConfig$7(CallScope callScope) {
        callScope.on(1, new Function0() { // from class: X.0006
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntegrateConfigs.buildDouyinConfig();
            }
        });
        callScope.on(2, new Function0() { // from class: X.0007
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntegrateConfigs.buildDyliteConfig();
            }
        });
        callScope.on(3, new Function0() { // from class: X.0008
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntegrateConfigs.buildHotsoonConfig();
            }
        });
        callScope.on(4, new Function0() { // from class: X.0009
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntegrateConfigs.buildJingxuanConfig();
            }
        });
        callScope.on(5, new Function0() { // from class: X.000A
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntegrateConfigs.buildLegouConfig();
            }
        });
        callScope.on(6, new Function0() { // from class: X.000B
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntegrateConfigs.buildHubbleConfig();
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.000C
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntegrateConfigs.EMPTY;
            }
        });
    }
}
