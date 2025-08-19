package com.bytedance.ies.abmock;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* loaded from: classes50.dex */
public class ClientExpManager {
    public static final ClientDataSource abtest_applog_timezone_exp_0;
    public static final ClientDataSource abtest_applog_timezone_exp_1;
    public static final ClientDataSource abtest_applog_try_wait_init_exp_0;
    public static final ClientDataSource abtest_applog_try_wait_init_exp_1;
    public static final ClientDataSource abtest_device_register_opt_exp_0;
    public static final ClientDataSource abtest_device_register_opt_exp_1;
    public static final ClientDataSource abtest_device_register_opt_lite_exp_0;
    public static final ClientDataSource abtest_device_register_opt_lite_exp_1;
    public static final ClientDataSource abtest_dtrait_exp_0;
    public static final ClientDataSource abtest_dtrait_exp_1;
    public static final ClientDataSource abtest_dtrait_lite_exp_0;
    public static final ClientDataSource abtest_dtrait_lite_exp_1;
    public static final ClientDataSource cache_clean_optimize_new;
    public static final ClientDataSource crash_reopen;
    public static final ClientDataSource dl_low_mem_down_opt_new_aabb;
    public static final ClientDataSource douyin_new_user_settings_fix_1;
    public static final ClientDataSource douyin_new_user_settings_fix_2;
    public static final ClientDataSource douyin_new_user_settings_fix_3;
    public static final ClientDataSource douyin_new_user_settings_fix_4;
    public static final ClientDataSource ds_im_cold_launch_push_guide_type;
    public static final ClientDataSource dy_hotsoon_no_did_feed_server_opt_1;
    public static final ClientDataSource dy_hotsoon_no_did_feed_server_opt_2;
    public static final ClientDataSource dy_hotsoon_no_did_feed_server_opt_3;
    public static final ClientDataSource dy_hotsoon_no_did_feed_server_opt_4;
    public static final ClientDataSource dy_hotsoon_no_did_feed_server_opt_5;
    public static final ClientDataSource dy_hotsoon_no_did_feed_server_opt_6;
    public static final ClientDataSource dy_lite_no_did_feed_server_opt_1;
    public static final ClientDataSource dy_lite_no_did_feed_server_opt_2;
    public static final ClientDataSource dy_lite_no_did_feed_server_opt_3;
    public static final ClientDataSource dy_lite_no_did_feed_server_opt_4;
    public static final ClientDataSource dy_lite_no_did_feed_server_opt_5;
    public static final ClientDataSource dy_lite_no_did_feed_server_opt_6;
    public static final ClientDataSource dy_low_mem_ttwebview_down_opt;
    public static final ClientDataSource dy_privacy_feed_desc_flash_1;
    public static final ClientDataSource dy_privacy_feed_desc_flash_2;
    public static final ClientDataSource dy_privacy_feed_desc_flash_3;
    public static final ClientDataSource dy_privacy_feed_desc_flash_4;
    public static final ClientDataSource dyframe_config_local_mi;
    public static final ClientDataSource dyframe_config_local_oppo;
    public static final ClientDataSource dyhotsoon_privacy_feed_desc_flash_1;
    public static final ClientDataSource dyhotsoon_privacy_feed_desc_flash_2;
    public static final ClientDataSource dyhotsoon_privacy_feed_desc_flash_3;
    public static final ClientDataSource dyhotsoon_privacy_feed_desc_flash_4;
    public static final ClientDataSource dylite_gecko_opt_newest;
    public static final ClientDataSource dylite_new_user_settings_fix_1;
    public static final ClientDataSource dylite_new_user_settings_fix_2;
    public static final ClientDataSource dylite_new_user_settings_fix_3;
    public static final ClientDataSource dylite_new_user_settings_fix_4;
    public static final ClientDataSource dylite_privacy_feed_desc_flash_1;
    public static final ClientDataSource dylite_privacy_feed_desc_flash_2;
    public static final ClientDataSource dylite_privacy_feed_desc_flash_3;
    public static final ClientDataSource dylite_privacy_feed_desc_flash_4;
    public static final ClientDataSource enable_privacy_dialog_new;
    public static final ClientDataSource enable_privacy_dialog_new_dylite;
    public static final ClientDataSource enable_privacy_dialog_new_huoshan;
    public static final ClientDataSource enable_privacy_dialog_new_jingxuan;
    public static final ClientDataSource enable_privacy_dialog_new_legou;
    public static final ClientDataSource enable_privacy_dialog_new_local_test;
    public static final ClientDataSource enable_privacy_dialog_three_button;
    public static final ClientDataSource enable_privacy_dialog_three_button_local_test;
    public static final ClientDataSource enable_privacy_policy_bypass_check;
    public static final ClientDataSource expose_key_opt_verify_one;
    public static final ClientDataSource expose_key_opt_verify_two;
    public static final ClientDataSource first_install_gecko_high_demand;
    public static final ClientDataSource first_install_opt_v4;
    public static final ClientDataSource flow_opt_key;
    public static final ClientDataSource gecko_ttwebview_message_opt;
    public static final ClientDataSource get_running_app_process_downgrade;
    public static final ClientDataSource hn_weak_net_opt_client;
    public static final ClientDataSource hs_low_mem_down_opt_new_aabb;
    public static final ClientDataSource hw_switch_notify_client;
    public static final ClientDataSource jingxuan_new_user_first_launch_opt_2_623;
    public static final ClientDataSource jingxuan_new_user_first_launch_opt_623;
    public static final ClientDataSource jingxuan_new_user_first_launch_raw_2_623;
    public static final ClientDataSource jingxuan_new_user_first_launch_raw_623;
    public static final ClientDataSource jingxuan_new_user_first_preload_launch_opt_1111;
    public static final ClientDataSource jingxuan_new_user_first_preload_launch_opt_2_1111;
    public static final ClientDataSource jingxuan_new_user_first_preload_launch_raw_1111;
    public static final ClientDataSource jingxuan_new_user_first_preload_launch_raw_2_1111;
    public static final ClientDataSource jingxuan_new_user_solidify_opt_2_708;
    public static final ClientDataSource jingxuan_new_user_solidify_opt_708;
    public static final ClientDataSource jingxuan_new_user_solidify_raw_2_708;
    public static final ClientDataSource jingxuan_new_user_solidify_raw_708;
    public static final ClientDataSource jx_exp_opt_25q2_1;
    public static final ClientDataSource jx_exp_opt_25q2_2;
    public static final ClientDataSource jx_exp_opt_25q2_3;
    public static final ClientDataSource jx_exp_opt_25q2_4;
    public static final ClientDataSource launch_opt_swipeup;
    public static final ClientDataSource legou_new_user_settings_fix_1;
    public static final ClientDataSource legou_new_user_settings_fix_2;
    public static final ClientDataSource legou_new_user_settings_fix_3;
    public static final ClientDataSource legou_new_user_settings_fix_4;
    public static final ClientDataSource lhft_to_ecom_android;
    public static final ClientDataSource lite_dyframe_config_local_mi;
    public static final ClientDataSource lite_dyframe_config_local_oppo;
    public static final ClientDataSource low_mem_font_opt_dylite;
    public static final ClientDataSource material_time_out_opt;
    public static final ClientDataSource negative_feed_back_log_lite_opt1;
    public static final ClientDataSource negative_feed_back_log_opt1;
    public static final ClientDataSource negative_feed_back_log_opt2;
    public static final ClientDataSource negative_feed_back_log_opt_lite_2;
    public static final ClientDataSource new_user_first_launch_opt_1_1;
    public static final ClientDataSource new_user_first_launch_opt_1_2;
    public static final ClientDataSource new_user_first_launch_opt_1_3;
    public static final ClientDataSource new_user_first_launch_opt_1_4;
    public static final ClientDataSource new_user_first_launch_opt_1_721;
    public static final ClientDataSource new_user_first_launch_opt_1_804;
    public static final ClientDataSource new_user_first_launch_opt_2_721;
    public static final ClientDataSource new_user_first_launch_opt_2_804;
    public static final ClientDataSource new_user_first_launch_opt_5_1;
    public static final ClientDataSource new_user_first_launch_opt_5_2;
    public static final ClientDataSource new_user_first_launch_opt_5_3;
    public static final ClientDataSource new_user_first_launch_opt_5_4;
    public static final ClientDataSource new_user_first_launch_raw_1_721;
    public static final ClientDataSource new_user_first_launch_raw_1_804;
    public static final ClientDataSource new_user_first_launch_raw_2_721;
    public static final ClientDataSource new_user_first_launch_raw_2_804;
    public static final ClientDataSource new_user_one_day_gecko_opt;
    public static final ClientDataSource new_user_use_split_db;
    public static final ClientDataSource no_did_feed_req_exp_0;
    public static final ClientDataSource no_did_feed_req_exp_1;
    public static final ClientDataSource no_did_feed_req_exp_2;
    public static final ClientDataSource no_did_feed_req_exp_3;
    public static final ClientDataSource no_did_feed_req_exp_4;
    public static final ClientDataSource no_did_feed_req_exp_5;
    public static final ClientDataSource no_did_feed_req_exp_6;
    public static final ClientDataSource no_did_feed_req_exp_7;
    public static final ClientDataSource no_did_feed_req_exp_8;
    public static final ClientDataSource no_did_feed_req_exp_9;
    public static final ClientDataSource oppo_weak_net_opt_client;
    public static final ClientDataSource pad_new_user_performance_optimize_0;
    public static final ClientDataSource pad_new_user_performance_optimize_1;
    public static final ClientDataSource pad_new_user_performance_optimize_2;
    public static final ClientDataSource player_power_thermal_client_exp;
    public static final ClientDataSource player_setting_max_length_fix_size_local_ab_3450;
    public static final ClientDataSource plugin_download_opt_dylite_v0;
    public static final ClientDataSource plugin_download_opt_dylite_v1;
    public static final ClientDataSource plugin_download_opt_dylite_v2;
    public static final ClientDataSource plugin_live_preload;
    public static final ClientDataSource plugin_prepare_auto_v3;
    public static final ClientDataSource plugin_so_load_opt_douyin_v0;
    public static final ClientDataSource plugin_so_load_opt_douyin_v1;
    public static final ClientDataSource plugin_so_load_opt_douyin_v2;
    public static final ClientDataSource plugin_so_load_opt_douyin_v3;
    public static final ClientDataSource plugin_so_load_opt_dylite_v0;
    public static final ClientDataSource plugin_so_load_opt_dylite_v1;
    public static final ClientDataSource plugin_so_load_opt_dylite_v2;
    public static final ClientDataSource plugin_so_load_opt_dylite_v3;
    public static final ClientDataSource privacy_button_style_lite;
    public static final ClientDataSource privacy_dialog_show_ahead_lite_v2;
    public static final ClientDataSource privacy_dialog_show_ahead_v3;
    public static final ClientDataSource read_phone_state_douyin_group1;
    public static final ClientDataSource read_phone_state_douyin_group2;
    public static final ClientDataSource show_resso_anchor_existing_new;
    public static final ClientDataSource show_resso_anchor_new;
    public static final ClientDataSource storage_clean_by_available_storage_client;
    public static final ClientDataSource swipe_up_guide_display_exp_202403_douyin;
    public static final ClientDataSource swipe_up_guide_display_exp_202403_dylite;
    public static final ClientDataSource swipe_up_guide_display_exp_202403_huoshan;
    public static final ClientDataSource switch_net_show_default_opt;
    public static final ClientDataSource task_page_forest_pre_load_opt;
    public static final ClientDataSource vid_strategy_test_client_experiment_for_local;
    public static final ClientDataSource vv_boost_net_opt_client_v2;
    public static final ClientDataSource vv_weak_net_opt_client_v3;
    public static final ClientDataSource vv_weak_net_opt_client_v4;
    public static final ClientDataSource weak_net_opt_client_v1;
    public static final ClientDataSource weak_net_ui_opt_v2;
    public static final ClientDataSource wifi_mobile_opt_key;
    public static final ClientDataSource xm_weak_net_opt_client;
    public static final ClientDataSource yz_applib_so_clean;

    static {
        String[] strArr = {"abtest_applog_timezone_exp_0", "abtest_applog_timezone_exp_1", "abtest_applog_try_wait_init_exp_0", "abtest_applog_try_wait_init_exp_1", "abtest_device_register_opt_exp_0", "abtest_device_register_opt_exp_1", "abtest_device_register_opt_lite_exp_0", "abtest_device_register_opt_lite_exp_1", "abtest_dtrait_exp_0", "abtest_dtrait_exp_1", "abtest_dtrait_lite_exp_0", "abtest_dtrait_lite_exp_1", "cache_clean_optimize_new", "crash_reopen", "dl_low_mem_down_opt_new_aabb", "douyin_new_user_settings_fix_1", "douyin_new_user_settings_fix_2", "douyin_new_user_settings_fix_3", "douyin_new_user_settings_fix_4", "ds_im_cold_launch_push_guide_type", "dy_hotsoon_no_did_feed_server_opt_1", "dy_hotsoon_no_did_feed_server_opt_2", "dy_hotsoon_no_did_feed_server_opt_3", "dy_hotsoon_no_did_feed_server_opt_4", "dy_hotsoon_no_did_feed_server_opt_5", "dy_hotsoon_no_did_feed_server_opt_6", "dy_lite_no_did_feed_server_opt_1", "dy_lite_no_did_feed_server_opt_2", "dy_lite_no_did_feed_server_opt_3", "dy_lite_no_did_feed_server_opt_4", "dy_lite_no_did_feed_server_opt_5", "dy_lite_no_did_feed_server_opt_6", "dy_low_mem_ttwebview_down_opt", "dy_privacy_feed_desc_flash_1", "dy_privacy_feed_desc_flash_2", "dy_privacy_feed_desc_flash_3", "dy_privacy_feed_desc_flash_4", "dyframe_config_local_mi", "dyframe_config_local_oppo", "dyhotsoon_privacy_feed_desc_flash_1", "dyhotsoon_privacy_feed_desc_flash_2", "dyhotsoon_privacy_feed_desc_flash_3", "dyhotsoon_privacy_feed_desc_flash_4", "dylite_gecko_opt_newest", "dylite_new_user_settings_fix_1", "dylite_new_user_settings_fix_2", "dylite_new_user_settings_fix_3", "dylite_new_user_settings_fix_4", "dylite_privacy_feed_desc_flash_1", "dylite_privacy_feed_desc_flash_2", "dylite_privacy_feed_desc_flash_3", "dylite_privacy_feed_desc_flash_4", "enable_privacy_dialog_new", "enable_privacy_dialog_new_dylite", "enable_privacy_dialog_new_huoshan", "enable_privacy_dialog_new_jingxuan", "enable_privacy_dialog_new_legou", "enable_privacy_dialog_new_local_test", "enable_privacy_dialog_three_button", "enable_privacy_dialog_three_button_local_test", "enable_privacy_policy_bypass_check", "expose_key_opt_verify_one", "expose_key_opt_verify_two", "first_install_gecko_high_demand", "first_install_opt_v4", "flow_opt_key", "gecko_ttwebview_message_opt", "get_running_app_process_downgrade", "hn_weak_net_opt_client", "hs_low_mem_down_opt_new_aabb", "hw_switch_notify_client", "jingxuan_new_user_first_launch_opt_2_623", "jingxuan_new_user_first_launch_opt_623", "jingxuan_new_user_first_launch_raw_2_623", "jingxuan_new_user_first_launch_raw_623", "jingxuan_new_user_first_preload_launch_opt_1111", "jingxuan_new_user_first_preload_launch_opt_2_1111", "jingxuan_new_user_first_preload_launch_raw_1111", "jingxuan_new_user_first_preload_launch_raw_2_1111", "jingxuan_new_user_solidify_opt_2_708", "jingxuan_new_user_solidify_opt_708", "jingxuan_new_user_solidify_raw_2_708", "jingxuan_new_user_solidify_raw_708", "jx_exp_opt_25q2_1", "jx_exp_opt_25q2_2", "jx_exp_opt_25q2_3", "jx_exp_opt_25q2_4", "launch_opt_swipeup", "legou_new_user_settings_fix_1", "legou_new_user_settings_fix_2", "legou_new_user_settings_fix_3", "legou_new_user_settings_fix_4", "lhft_to_ecom_android", "lite_dyframe_config_local_mi", "lite_dyframe_config_local_oppo", "low_mem_font_opt_dylite", "material_time_out_opt", "negative_feed_back_log_lite_opt1", "negative_feed_back_log_opt1", "negative_feed_back_log_opt2", "negative_feed_back_log_opt_lite_2", "new_user_first_launch_opt_1_1", "new_user_first_launch_opt_1_2", "new_user_first_launch_opt_1_3", "new_user_first_launch_opt_1_4", "new_user_first_launch_opt_1_721", "new_user_first_launch_opt_1_804", "new_user_first_launch_opt_2_721", "new_user_first_launch_opt_2_804", "new_user_first_launch_opt_5_1", "new_user_first_launch_opt_5_2", "new_user_first_launch_opt_5_3", "new_user_first_launch_opt_5_4", "new_user_first_launch_raw_1_721", "new_user_first_launch_raw_1_804", "new_user_first_launch_raw_2_721", "new_user_first_launch_raw_2_804", "new_user_one_day_gecko_opt", "new_user_use_split_db", "no_did_feed_req_exp_0", "no_did_feed_req_exp_1", "no_did_feed_req_exp_2", "no_did_feed_req_exp_3", "no_did_feed_req_exp_4", "no_did_feed_req_exp_5", "no_did_feed_req_exp_6", "no_did_feed_req_exp_7", "no_did_feed_req_exp_8", "no_did_feed_req_exp_9", "oppo_weak_net_opt_client", "pad_new_user_performance_optimize_0", "pad_new_user_performance_optimize_1", "pad_new_user_performance_optimize_2", "player_power_thermal_client_exp", "player_setting_max_length_fix_size_local_ab_3450", "plugin_download_opt_dylite_v0", "plugin_download_opt_dylite_v1", "plugin_download_opt_dylite_v2", "plugin_live_preload", "plugin_prepare_auto_v3", "plugin_so_load_opt_douyin_v0", "plugin_so_load_opt_douyin_v1", "plugin_so_load_opt_douyin_v2", "plugin_so_load_opt_douyin_v3", "plugin_so_load_opt_dylite_v0", "plugin_so_load_opt_dylite_v1", "plugin_so_load_opt_dylite_v2", "plugin_so_load_opt_dylite_v3", "privacy_button_style_lite", "privacy_dialog_show_ahead_lite_v2", "privacy_dialog_show_ahead_v3", "read_phone_state_douyin_group1", "read_phone_state_douyin_group2", "show_resso_anchor_existing_new", "show_resso_anchor_new", "storage_clean_by_available_storage_client", "swipe_up_guide_display_exp_202403_douyin", "swipe_up_guide_display_exp_202403_dylite", "swipe_up_guide_display_exp_202403_huoshan", "switch_net_show_default_opt", "task_page_forest_pre_load_opt", "vid_strategy_test_client_experiment_for_local", "vv_boost_net_opt_client_v2", "vv_weak_net_opt_client_v3", "vv_weak_net_opt_client_v4", "weak_net_opt_client_v1", "weak_net_ui_opt_v2", "wifi_mobile_opt_key", "xm_weak_net_opt_client", "yz_applib_so_clean"};
        abtest_applog_timezone_exp_0 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogTimezoneOptABConfig$NoOptExperiment", 0.0d, "app", strArr, new ClientGroup("13220725", 1.0d, 0));
        abtest_applog_timezone_exp_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogTimezoneOptABConfig$EnableExperiment", 0.0d, "app", strArr, new ClientGroup("13220726", 1.0d, 1));
        abtest_applog_try_wait_init_exp_0 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogTryWaitDidInitOptABConfig$NoDtraitExperiment", 0.0d, "app", strArr, new ClientGroup("11817301", 1.0d, 0));
        abtest_applog_try_wait_init_exp_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogTryWaitDidInitOptABConfig$EnableDtraitExperiment", 0.0d, "app", strArr, new ClientGroup("11817302", 1.0d, 1));
        abtest_device_register_opt_exp_0 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogDeviceRegisterOptABConfig$NoOptExperiment", 0.0d, "app", strArr, new ClientGroup("13494334", 1.0d, 0));
        abtest_device_register_opt_exp_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogDeviceRegisterOptABConfig$EnableExperiment", 0.0d, "app", strArr, new ClientGroup("13494335", 1.0d, 1));
        abtest_device_register_opt_lite_exp_0 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogDeviceRegisterLiteOptABConfig$NoOptExperiment", 0.0d, "app", strArr, new ClientGroup("13494361", 1.0d, 0));
        abtest_device_register_opt_lite_exp_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.AppLogDeviceRegisterLiteOptABConfig$EnableExperiment", 0.0d, "app", strArr, new ClientGroup("13494362", 1.0d, 1));
        abtest_dtrait_exp_0 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.DTraitABConfig$NoDtraitExperiment", 0.0d, "app", strArr, new ClientGroup("12205892", 1.0d, 0));
        abtest_dtrait_exp_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.DTraitABConfig$EnableDtraitExperiment", 0.0d, "app", strArr, new ClientGroup("12205893", 1.0d, 1));
        abtest_dtrait_lite_exp_0 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.DTraitDouyinLiteABConfig$NoDtraitExperiment", 0.0d, "app", strArr, new ClientGroup("12226331", 1.0d, 0));
        abtest_dtrait_lite_exp_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.DTraitDouyinLiteABConfig$EnableDtraitExperiment", 0.0d, "app", strArr, new ClientGroup("12226332", 1.0d, 1));
        cache_clean_optimize_new = new ClientDataSource("com.aweme.storage.experiments.CacheCleanOptimizeLocalAB$CacheCleanOptimizeExperiment", 0.0d, "app", strArr, new ClientGroup("3749872", 0.5d, 0), new ClientGroup("3749873", 0.5d, 1));
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        crash_reopen = new ClientDataSource("com.ss.android.ugc.aweme.legoImp.task.crash.CrashReOpenAB", 0.0d, "app", strArr, new ClientGroup("3945107", 0.5d, bool), new ClientGroup("3945106", 0.5d, bool2));
        dl_low_mem_down_opt_new_aabb = new ClientDataSource("com.ss.android.ugc.aweme.experiment.MemoryLowerDownloadOptDLUpper", 0.0d, "app", strArr, new ClientGroup("6379180", 0.25d, 0), new ClientGroup("6379181", 0.25d, 0), new ClientGroup("6379182", 0.25d, 1), new ClientGroup("6379183", 0.25d, 1));
        douyin_new_user_settings_fix_1 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DouyinNewUserRawExperiment", 0.0d, "app", strArr, new ClientGroup("10172020", 1.0d, 0));
        douyin_new_user_settings_fix_2 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DouyinNewUserRawTwoExperiment", 0.0d, "app", strArr, new ClientGroup("10172021", 1.0d, 1));
        douyin_new_user_settings_fix_3 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DouyinNewUserOptExperiment", 0.0d, "app", strArr, new ClientGroup("10172022", 1.0d, 2));
        douyin_new_user_settings_fix_4 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DouyinNewUserOptTwoExperiment", 0.0d, "app", strArr, new ClientGroup("10172023", 1.0d, 3));
        ds_im_cold_launch_push_guide_type = new ClientDataSource("com.ss.android.ugc.aweme.im.ab.IMMayaColdLaunchPushGuideExp", 0.0d, "app", strArr, new ClientGroup("11839574", 1.0d, 1));
        dy_hotsoon_no_did_feed_server_opt_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyHotsoonNoDidFeedServerLaunchOpt1", 0.0d, "app", strArr, new ClientGroup("10141892", 1.0d, 0));
        dy_hotsoon_no_did_feed_server_opt_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyHotsoonNoDidFeedServerLaunchOpt2", 0.0d, "app", strArr, new ClientGroup("10141893", 1.0d, 1));
        dy_hotsoon_no_did_feed_server_opt_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyHotsoonNoDidFeedServerLaunchOpt3", 0.0d, "app", strArr, new ClientGroup("10141894", 1.0d, 2));
        dy_hotsoon_no_did_feed_server_opt_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyHotsoonNoDidFeedServerLaunchOpt4", 0.0d, "app", strArr, new ClientGroup("10141895", 1.0d, 3));
        dy_hotsoon_no_did_feed_server_opt_5 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyHotsoonNoDidFeedServerLaunchOpt5", 0.0d, "app", strArr, new ClientGroup("10141896", 1.0d, 4));
        dy_hotsoon_no_did_feed_server_opt_6 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyHotsoonNoDidFeedServerLaunchOpt6", 0.0d, "app", strArr, new ClientGroup("10141897", 1.0d, 5));
        dy_lite_no_did_feed_server_opt_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyLiteNoDidFeedServerLaunchOpt1", 0.0d, "app", strArr, new ClientGroup("10141851", 1.0d, 0));
        dy_lite_no_did_feed_server_opt_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyLiteNoDidFeedServerLaunchOpt2", 0.0d, "app", strArr, new ClientGroup("10141852", 1.0d, 1));
        dy_lite_no_did_feed_server_opt_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyLiteNoDidFeedServerLaunchOpt3", 0.0d, "app", strArr, new ClientGroup("10141853", 1.0d, 2));
        dy_lite_no_did_feed_server_opt_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyLiteNoDidFeedServerLaunchOpt4", 0.0d, "app", strArr, new ClientGroup("10141854", 1.0d, 3));
        dy_lite_no_did_feed_server_opt_5 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyLiteNoDidFeedServerLaunchOpt5", 0.0d, "app", strArr, new ClientGroup("10141855", 1.0d, 4));
        dy_lite_no_did_feed_server_opt_6 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt$DyLiteNoDidFeedServerLaunchOpt6", 0.0d, "app", strArr, new ClientGroup("10141856", 1.0d, 5));
        dy_low_mem_ttwebview_down_opt = new ClientDataSource("com.ss.android.ugc.aweme.experiment.MemLowConfig$MemoryLowerTTWebviewOptRollUp", 0.0d, "app", strArr, new ClientGroup("6530023", 0.5d, 0), new ClientGroup("6530024", 0.5d, 1));
        dy_privacy_feed_desc_flash_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyFeedDescFlashOptAB1", 0.0d, "app", strArr, new ClientGroup("10093166", 1.0d, 0));
        dy_privacy_feed_desc_flash_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyFeedDescFlashOptAB2", 0.0d, "app", strArr, new ClientGroup("10093167", 1.0d, 1));
        dy_privacy_feed_desc_flash_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyFeedDescFlashOptAB3", 0.0d, "app", strArr, new ClientGroup("10093168", 1.0d, 2));
        dy_privacy_feed_desc_flash_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyFeedDescFlashOptAB4", 0.0d, "app", strArr, new ClientGroup("10093169", 1.0d, 3));
        dyframe_config_local_mi = new ClientDataSource("com.ss.android.ugc.aweme.power.ab.DyframeRateABNew$DyframeRateLocalExperimentForMi", 0.0d, "app", strArr, new ClientGroup("6362712", 0.5d, 0), new ClientGroup("6362713", 0.5d, 5));
        dyframe_config_local_oppo = new ClientDataSource("com.ss.android.ugc.aweme.power.ab.DyframeRateABNew$DyframeRateLocalExperimentForOppp", 0.0d, "app", strArr, new ClientGroup("6317581", 0.5d, 0), new ClientGroup("6317582", 0.5d, 1));
        dyhotsoon_privacy_feed_desc_flash_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyHotsoonFeedDescFlashOptAB1", 0.0d, "app", strArr, new ClientGroup("10096825", 1.0d, 0));
        dyhotsoon_privacy_feed_desc_flash_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyHotsoonFeedDescFlashOptAB2", 0.0d, "app", strArr, new ClientGroup("10096826", 1.0d, 1));
        dyhotsoon_privacy_feed_desc_flash_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyHotsoonFeedDescFlashOptAB3", 0.0d, "app", strArr, new ClientGroup("10096827", 1.0d, 2));
        dyhotsoon_privacy_feed_desc_flash_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyHotsoonFeedDescFlashOptAB4", 0.0d, "app", strArr, new ClientGroup("10096828", 1.0d, 3));
        dylite_gecko_opt_newest = new ClientDataSource("com.ss.android.ugc.aweme.experiment.ColdStartGeckoOptDliteExperiment", 0.0d, "app", strArr, new ClientGroup("4408486", 0.25d, 0), new ClientGroup("4408487", 0.25d, 1), new ClientGroup("4408488", 0.25d, 2), new ClientGroup("4408489", 0.25d, 3));
        dylite_new_user_settings_fix_1 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DyLiteNewUserRawExperiment", 0.0d, "app", strArr, new ClientGroup("10172133", 1.0d, 0));
        dylite_new_user_settings_fix_2 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DyLiteNewUserRawTwoExperiment", 0.0d, "app", strArr, new ClientGroup("10172134", 1.0d, 1));
        dylite_new_user_settings_fix_3 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DyliteNewUserOptExperiment", 0.0d, "app", strArr, new ClientGroup("10172135", 1.0d, 2));
        dylite_new_user_settings_fix_4 = new ClientDataSource("com.ss.android.ugc.aweme.newuser.NewUserOptV5$DyliteNewUserOptTwoExperiment", 0.0d, "app", strArr, new ClientGroup("10172136", 1.0d, 3));
        dylite_privacy_feed_desc_flash_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyLiteFeedDescFlashOptAB1", 0.0d, "app", strArr, new ClientGroup("10096788", 1.0d, 0));
        dylite_privacy_feed_desc_flash_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyLiteFeedDescFlashOptAB2", 0.0d, "app", strArr, new ClientGroup("10096789", 1.0d, 1));
        dylite_privacy_feed_desc_flash_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyLiteFeedDescFlashOptAB3", 0.0d, "app", strArr, new ClientGroup("10096790", 1.0d, 2));
        dylite_privacy_feed_desc_flash_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt$DyLiteFeedDescFlashOptAB4", 0.0d, "app", strArr, new ClientGroup("10096791", 1.0d, 3));
        enable_privacy_dialog_new = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogNewExperiment", 0.0d, "app", strArr, new ClientGroup("13318286", 0.5d, bool2), new ClientGroup("13318287", 0.5d, bool));
        enable_privacy_dialog_new_dylite = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogNewExperimentDylite", 0.0d, "app", strArr, new ClientGroup("12813218", 0.01d, bool2), new ClientGroup("12813219", 0.01d, bool));
        enable_privacy_dialog_new_huoshan = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogNewExperimentHuoShan", 0.0d, "app", strArr, new ClientGroup("12813220", 0.01d, bool2), new ClientGroup("12813221", 0.01d, bool));
        enable_privacy_dialog_new_jingxuan = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogNewExperimentJingXuan", 0.0d, "app", strArr, new ClientGroup("12813222", 0.01d, bool2), new ClientGroup("12813223", 0.01d, bool));
        enable_privacy_dialog_new_legou = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogNewExperimentLegou", 0.0d, "app", strArr, new ClientGroup("12813224", 0.01d, bool2), new ClientGroup("12813225", 0.01d, bool));
        enable_privacy_dialog_new_local_test = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogNewExperimentLocalTest", 0.0d, "app", strArr, new ClientGroup("12713836", 0.5d, bool2), new ClientGroup("12713837", 0.5d, bool));
        enable_privacy_dialog_three_button = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogThreeButtonExperiment", 0.0d, "app", strArr, new ClientGroup("13365090", 0.1d, bool2), new ClientGroup("13365091", 0.1d, bool));
        enable_privacy_dialog_three_button_local_test = new ClientDataSource("com.ss.android.ugc.aweme.compliance.business.privacydialog.experiment.PrivacyDialogThreeButtonExperimentLocalTest", 0.0d, "app", strArr, new ClientGroup("13367553", 0.5d, bool2), new ClientGroup("13367554", 0.5d, bool));
        enable_privacy_policy_bypass_check = new ClientDataSource("com.ss.android.ugc.aweme.experiment.PrivacyDialogBypassShowDialogExperiment", 0.0d, "app", strArr, new ClientGroup("5455946", 0.001d, 0), new ClientGroup("5455947", 0.001d, 1), new ClientGroup("5455948", 0.998d, 2));
        expose_key_opt_verify_one = new ClientDataSource("com.ss.android.ugc.aweme.experiment.ExposeKeyOptVerify$VerifyExperimentOne", 0.0d, "app", strArr, new ClientGroup("8616699", 1.0d, 1));
        expose_key_opt_verify_two = new ClientDataSource("com.ss.android.ugc.aweme.experiment.ExposeKeyOptVerify$VerifyExperimentTwo", 0.0d, "app", strArr, new ClientGroup("8616700", 1.0d, 2));
        first_install_gecko_high_demand = new ClientDataSource("com.ss.android.ugc.aweme.utils.gecko.GeckoHighGroupOnDemandExp", 0.0d, "app", strArr, new ClientGroup("13229536", 0.5d, bool2), new ClientGroup("13229537", 0.5d, bool));
        first_install_opt_v4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.FirstInstallHighFlowOpt", 0.0d, "app", strArr, new ClientGroup("8554569", 0.5d, bool2), new ClientGroup("8554570", 0.5d, bool));
        flow_opt_key = new ClientDataSource("com.ss.android.ugc.aweme.experiment.FlowOptAB", 0.0d, "app", strArr, new ClientGroup("1868781", 0.5d, 0), new ClientGroup("1868782", 0.5d, 1));
        gecko_ttwebview_message_opt = new ClientDataSource("com.ss.android.ugc.aweme.experiment.ColdStartFirstFlowOpt", 0.0d, "app", strArr, new ClientGroup("4626319", 0.25d, 0), new ClientGroup("4626320", 0.25d, 1), new ClientGroup("4626321", 0.25d, 2), new ClientGroup("4626322", 0.25d, 3));
        get_running_app_process_downgrade = new ClientDataSource("com.ss.android.ugc.aweme.experiment.GetRunningAppProcessDowngradeAB", 0.0d, "app", strArr, new ClientGroup("6719717", 0.5d, 0), new ClientGroup("6719718", 0.5d, 1));
        hn_weak_net_opt_client = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$HNWeakNetClientExp", 0.0d, "app", strArr, new ClientGroup("10615474", 0.5d, bool2), new ClientGroup("10615475", 0.5d, bool));
        hs_low_mem_down_opt_new_aabb = new ClientDataSource("com.ss.android.ugc.aweme.experiment.MemoryLowerDownloadOptHSUpper", 0.0d, "app", strArr, new ClientGroup("6414873", 0.5d, 0), new ClientGroup("6414874", 0.5d, 1));
        hw_switch_notify_client = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$HwSwitchNetClientExp", 0.0d, "app", strArr, new ClientGroup("8616889", 0.5d, bool2), new ClientGroup("8616890", 0.5d, bool));
        jingxuan_new_user_first_launch_opt_2_623 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstLaunchOptTwo623Experiment", 0.0d, "app", strArr, new ClientGroup("13122411", 1.0d, 3));
        jingxuan_new_user_first_launch_opt_623 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstLaunchOpt623Experiment", 0.0d, "app", strArr, new ClientGroup("13122410", 1.0d, 2));
        jingxuan_new_user_first_launch_raw_2_623 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstLaunchRawTwo623Experiment", 0.0d, "app", strArr, new ClientGroup("13122409", 1.0d, 1));
        jingxuan_new_user_first_launch_raw_623 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstLaunchRaw623Experiment", 0.0d, "app", strArr, new ClientGroup("13122408", 1.0d, 0));
        jingxuan_new_user_first_preload_launch_opt_1111 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstPreloadOpt1111Experiment", 0.0d, "app", strArr, new ClientGroup("10681541", 1.0d, 2));
        jingxuan_new_user_first_preload_launch_opt_2_1111 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstPreloadOptTwo1111Experiment", 0.0d, "app", strArr, new ClientGroup("10681542", 1.0d, 3));
        jingxuan_new_user_first_preload_launch_raw_1111 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstPreloadRaw1111Experiment", 0.0d, "app", strArr, new ClientGroup("10681539", 1.0d, 0));
        jingxuan_new_user_first_preload_launch_raw_2_1111 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JingxuanNewUserFirstPreloadRawTwo1111Experiment", 0.0d, "app", strArr, new ClientGroup("10681540", 1.0d, 1));
        jingxuan_new_user_solidify_opt_2_708 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptABV2$JingxuanNewUserSolidifyOptTwo708Experiment", 0.0d, "app", strArr, new ClientGroup("13317032", 1.0d, 3));
        jingxuan_new_user_solidify_opt_708 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptABV2$JingxuanNewUserSolidifyOpt708Experiment", 0.0d, "app", strArr, new ClientGroup("13317031", 1.0d, 2));
        jingxuan_new_user_solidify_raw_2_708 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptABV2$JingxuanNewUserSolidifyRawTwo708Experiment", 0.0d, "app", strArr, new ClientGroup("13317030", 1.0d, 1));
        jingxuan_new_user_solidify_raw_708 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptABV2$JingxuanNewUserSolidifyRaw708Experiment", 0.0d, "app", strArr, new ClientGroup("13317029", 1.0d, 0));
        jx_exp_opt_25q2_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JxExpOpt25Q2Control1", 0.0d, "app", strArr, new ClientGroup("13386664", 1.0d, 0));
        jx_exp_opt_25q2_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JxExpOpt25Q2Control2", 0.0d, "app", strArr, new ClientGroup("13386665", 1.0d, 1));
        jx_exp_opt_25q2_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JxExpOpt25Q2Exp3", 0.0d, "app", strArr, new ClientGroup("13386666", 1.0d, 2));
        jx_exp_opt_25q2_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$JxExpOpt25Q2Exp4", 0.0d, "app", strArr, new ClientGroup("13386667", 1.0d, 3));
        launch_opt_swipeup = new ClientDataSource("com.ss.android.ugc.aweme.buildconfigdiff.NewUserSwipeUpOptimizeExperiment", 0.0d, "app", strArr, new ClientGroup("1944257", 0.5d, 0), new ClientGroup("1944258", 0.5d, 1));
        legou_new_user_settings_fix_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$LegouNewUserRawExperiment", 0.0d, "app", strArr, new ClientGroup("10894128", 1.0d, 0));
        legou_new_user_settings_fix_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$LegouNewUserRawTwoExperiment", 0.0d, "app", strArr, new ClientGroup("10894129", 1.0d, 1));
        legou_new_user_settings_fix_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$LegouNewUserOptExperiment", 0.0d, "app", strArr, new ClientGroup("10894130", 1.0d, 2));
        legou_new_user_settings_fix_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserGatherOptAB$LegouNewUserOptTwoExperiment", 0.0d, "app", strArr, new ClientGroup("10894131", 1.0d, 3));
        lhft_to_ecom_android = new ClientDataSource("com.ss.android.ugc.aweme.deeplink.LHFTToEcomExperiment", 0.0d, "app", strArr, new ClientGroup("4070835", 0.25d, 0), new ClientGroup("4070836", 0.25d, 1), new ClientGroup("4070837", 0.25d, 2), new ClientGroup("4070838", 0.25d, 3));
        lite_dyframe_config_local_mi = new ClientDataSource("com.ss.android.ugc.aweme.power.ab.DyframeRateABNew$LiteDyframeRateLocalExperimentForMi", 0.0d, "app", strArr, new ClientGroup("6010863", 0.5d, 0), new ClientGroup("6010864", 0.5d, 5));
        lite_dyframe_config_local_oppo = new ClientDataSource("com.ss.android.ugc.aweme.power.ab.DyframeRateABNew$LiteDyframeRateLocalExperimentForOppp", 0.0d, "app", strArr, new ClientGroup("6362496", 0.5d, 0), new ClientGroup("6362497", 0.5d, 1));
        low_mem_font_opt_dylite = new ClientDataSource("com.ss.android.ugc.aweme.experiment.DyliteMemoryLowerFontOpt", 0.0d, "app", strArr, new ClientGroup("5431786", 1.0d, 1));
        material_time_out_opt = new ClientDataSource("com.bytedance.android.ug.legacy.material.MaterialTimeoutOptExperiment", 0.0d, "app", strArr, new ClientGroup("11055581", 0.3d, 3000), new ClientGroup("11055582", 0.3d, Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX)), new ClientGroup("11055583", 0.3d, 5000));
        negative_feed_back_log_lite_opt1 = new ClientDataSource("com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment.EnforceLogClient1LiteExperiment", 0.0d, "app", strArr, new ClientGroup("7573012", 0.5d, 0), new ClientGroup("7573013", 0.5d, 1));
        negative_feed_back_log_opt1 = new ClientDataSource("com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment.EnforceLogClient1Experiment", 0.0d, "app", strArr, new ClientGroup("7572890", 0.5d, 0), new ClientGroup("7572891", 0.5d, 1));
        negative_feed_back_log_opt2 = new ClientDataSource("com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment.EnforceLogClient2Experiment", 0.0d, "app", strArr, new ClientGroup("7572926", 0.5d, 0), new ClientGroup("7572927", 0.5d, 1));
        negative_feed_back_log_opt_lite_2 = new ClientDataSource("com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment.EnforceLogClient2LiteExperiment", 0.0d, "app", strArr, new ClientGroup("7573057", 0.5d, 0), new ClientGroup("7573058", 0.5d, 1));
        new_user_first_launch_opt_1_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOpt$NewUserFirstLaunchOpt1", 0.0d, "app", strArr, new ClientGroup("4215460", 1.0d, 0));
        new_user_first_launch_opt_1_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOpt$NewUserFirstLaunchOpt2", 0.0d, "app", strArr, new ClientGroup("4215461", 1.0d, 1));
        new_user_first_launch_opt_1_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOpt$NewUserFirstLaunchOpt3", 0.0d, "app", strArr, new ClientGroup("4215462", 1.0d, 2));
        new_user_first_launch_opt_1_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOpt$NewUserFirstLaunchOpt4", 0.0d, "app", strArr, new ClientGroup("4215463", 1.0d, 3));
        new_user_first_launch_opt_1_721 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchOptOne721", 0.0d, "app", strArr, new ClientGroup("13429543", 1.0d, 2));
        new_user_first_launch_opt_1_804 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchOptOne804", 0.0d, "app", strArr, new ClientGroup("13586151", 1.0d, 2));
        new_user_first_launch_opt_2_721 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchOptTwo721", 0.0d, "app", strArr, new ClientGroup("13429544", 1.0d, 2));
        new_user_first_launch_opt_2_804 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchOptTwo804", 0.0d, "app", strArr, new ClientGroup("13586152", 1.0d, 2));
        new_user_first_launch_opt_5_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB$NewUserFirstLaunchOptAB1", 0.0d, "app", strArr, new ClientGroup("9642278", 1.0d, 0));
        new_user_first_launch_opt_5_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB$NewUserFirstLaunchOptAB2", 0.0d, "app", strArr, new ClientGroup("9642279", 1.0d, 1));
        new_user_first_launch_opt_5_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB$NewUserFirstLaunchOptAB3", 0.0d, "app", strArr, new ClientGroup("9642280", 1.0d, 2));
        new_user_first_launch_opt_5_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB$NewUserFirstLaunchOptAB4", 0.0d, "app", strArr, new ClientGroup("9642281", 1.0d, 3));
        new_user_first_launch_raw_1_721 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchRawOne721", 0.0d, "app", strArr, new ClientGroup("13429541", 1.0d, 0));
        new_user_first_launch_raw_1_804 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchRawOne804", 0.0d, "app", strArr, new ClientGroup("13586149", 1.0d, 0));
        new_user_first_launch_raw_2_721 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchRawTwo721", 0.0d, "app", strArr, new ClientGroup("13429542", 1.0d, 1));
        new_user_first_launch_raw_2_804 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$NewUserFirstLaunchRawTwo804", 0.0d, "app", strArr, new ClientGroup("13586150", 1.0d, 1));
        new_user_one_day_gecko_opt = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NewUserOneDayGeckoOptExp", 0.0d, "app", strArr, new ClientGroup("6487261", 0.5d, bool2), new ClientGroup("6487262", 0.5d, bool));
        new_user_use_split_db = new ClientDataSource("com.bytedance.ies.im.core.exp.IMNewUserSplitDBExperiment", 0.0d, "app", strArr, new ClientGroup("11477068", 0.25d, 0), new ClientGroup("11477069", 0.25d, 1));
        no_did_feed_req_exp_0 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment0", 0.0d, "app", strArr, new ClientGroup("3574638", 1.0d, 0));
        no_did_feed_req_exp_1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment1", 0.0d, "app", strArr, new ClientGroup("3574639", 1.0d, 0));
        no_did_feed_req_exp_2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment2", 0.0d, "app", strArr, new ClientGroup("3574640", 1.0d, 0));
        no_did_feed_req_exp_3 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment3", 0.0d, "app", strArr, new ClientGroup("3574641", 1.0d, 0));
        no_did_feed_req_exp_4 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment4", 0.0d, "app", strArr, new ClientGroup("3574642", 1.0d, 0));
        no_did_feed_req_exp_5 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment5", 0.0d, "app", strArr, new ClientGroup("3574643", 1.0d, 0));
        no_did_feed_req_exp_6 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment6", 0.0d, "app", strArr, new ClientGroup("3574644", 1.0d, 0));
        no_did_feed_req_exp_7 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment7", 0.0d, "app", strArr, new ClientGroup("3574645", 1.0d, 0));
        no_did_feed_req_exp_8 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment8", 0.0d, "app", strArr, new ClientGroup("3574646", 1.0d, 0));
        no_did_feed_req_exp_9 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.NoDidFeedReqExperimentHelper$NoDidFeedReqExperiment9", 0.0d, "app", strArr, new ClientGroup("3574647", 1.0d, 0));
        oppo_weak_net_opt_client = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$OppoWeakNetClientExp", 0.0d, "app", strArr, new ClientGroup("10615718", 0.5d, bool2), new ClientGroup("10615719", 0.5d, bool));
        pad_new_user_performance_optimize_0 = new ClientDataSource("com.ss.android.ugc.aweme.pad_api.experiment.PadNewUserPerformanceOptimizeExperiment$PadNewUserPerformanceGroupA", 0.0d, "app", strArr, new ClientGroup("13086519", 1.0d, 0));
        pad_new_user_performance_optimize_1 = new ClientDataSource("com.ss.android.ugc.aweme.pad_api.experiment.PadNewUserPerformanceOptimizeExperiment$PadNewUserPerformanceGroupB", 0.0d, "app", strArr, new ClientGroup("13086520", 1.0d, 1));
        pad_new_user_performance_optimize_2 = new ClientDataSource("com.ss.android.ugc.aweme.pad_api.experiment.PadNewUserPerformanceOptimizeExperiment$PadNewUserPerformanceGroupC", 0.0d, "app", strArr, new ClientGroup("13086521", 1.0d, 2));
        player_power_thermal_client_exp = new ClientDataSource("com.ss.android.ugc.aweme.player.ab.abs.v3.PowerThermalClientExp", 0.0d, "app", strArr, new ClientGroup("4529269", 0.5d, 0), new ClientGroup("4529270", 0.5d, 1));
        player_setting_max_length_fix_size_local_ab_3450 = new ClientDataSource("com.ss.android.ugc.aweme.player.ab.PlayerSettingMaxLengthFixSizeLocalAB", 0.0d, "app", strArr, new ClientGroup("12688721", 0.25d, 0), new ClientGroup("12688722", 0.25d, 8388608), new ClientGroup("12688723", 0.25d, 10485760), new ClientGroup("12688724", 0.25d, 20971520));
        plugin_download_opt_dylite_v0 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginDownloadConfig$PluginExpDyliteV0", 0.0d, "app", strArr, new ClientGroup("13063660", 1.0d, bool2));
        plugin_download_opt_dylite_v1 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginDownloadConfig$PluginExpDyliteV1", 0.0d, "app", strArr, new ClientGroup("13063661", 1.0d, bool2));
        plugin_download_opt_dylite_v2 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginDownloadConfig$PluginExpDyliteV2", 0.0d, "app", strArr, new ClientGroup("13063662", 1.0d, bool));
        plugin_live_preload = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginDownloadConfig$PluginLivePreloadExperiment", 0.0d, "app", strArr, new ClientGroup("9637072", 0.33d, 0), new ClientGroup("9637073", 0.33d, 1), new ClientGroup("9637074", 0.33d, 2));
        plugin_prepare_auto_v3 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.experiment.PluginPrepareOpt", 0.0d, "app", strArr, new ClientGroup("9499283", 0.5d, bool2), new ClientGroup("9499284", 0.5d, bool));
        plugin_so_load_opt_douyin_v0 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDouyinV0", 0.0d, "app", strArr, new ClientGroup("13365555", 1.0d, bool2));
        plugin_so_load_opt_douyin_v1 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDouyinV1", 0.0d, "app", strArr, new ClientGroup("13365556", 1.0d, bool2));
        plugin_so_load_opt_douyin_v2 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDouyinV2", 0.0d, "app", strArr, new ClientGroup("13365557", 1.0d, bool));
        plugin_so_load_opt_douyin_v3 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDouyinV3", 0.0d, "app", strArr, new ClientGroup("13365558", 1.0d, bool));
        plugin_so_load_opt_dylite_v0 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDyliteV0", 0.0d, "app", strArr, new ClientGroup("13365540", 1.0d, bool2));
        plugin_so_load_opt_dylite_v1 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDyliteV1", 0.0d, "app", strArr, new ClientGroup("13365541", 1.0d, bool2));
        plugin_so_load_opt_dylite_v2 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDyliteV2", 0.0d, "app", strArr, new ClientGroup("13365542", 1.0d, bool));
        plugin_so_load_opt_dylite_v3 = new ClientDataSource("com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadConfig$PluginExpDyliteV3", 0.0d, "app", strArr, new ClientGroup("13365543", 1.0d, bool));
        privacy_button_style_lite = new ClientDataSource("com.ss.android.ugc.aweme.main.experiment.PrivacyDialogStyleExperimentLite", 0.0d, "app", strArr, new ClientGroup("5023974", 0.25d, 0), new ClientGroup("5023975", 0.25d, 1), new ClientGroup("5023976", 0.25d, 2), new ClientGroup("5023977", 0.25d, 3));
        privacy_dialog_show_ahead_lite_v2 = new ClientDataSource("com.ss.android.ugc.aweme.main.experiment.PrivacyDialogShowAheadExperiment$PrivacyDialogShowAheadLIteExperiment", 0.0d, "app", strArr, new ClientGroup("7581511", 0.25d, 0), new ClientGroup("7581512", 0.25d, 1), new ClientGroup("7581513", 0.25d, 2), new ClientGroup("7581514", 0.25d, 3));
        privacy_dialog_show_ahead_v3 = new ClientDataSource("com.ss.android.ugc.aweme.main.experiment.PrivacyDialogShowAheadExperiment$PrivacyDialogShowAheadAwemeExperiment", 0.0d, "app", strArr, new ClientGroup("8730261", 0.25d, 0), new ClientGroup("8730262", 0.25d, 1), new ClientGroup("8730263", 0.25d, 2), new ClientGroup("8730264", 0.25d, 3));
        read_phone_state_douyin_group1 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.ReadPhoneStateExperiment$DouyinExpGroup1", 0.0d, "app", strArr, new ClientGroup("6731191", 1.0d, 0));
        read_phone_state_douyin_group2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.ReadPhoneStateExperiment$DouyinExpGroup2", 0.0d, "app", strArr, new ClientGroup("6731192", 1.0d, 1));
        show_resso_anchor_existing_new = new ClientDataSource("com.ss.android.ugc.aweme.buildconfigdiff.RessoAnchorExistedUserExperiment", 0.0d, "app", strArr, new ClientGroup("1794363", 0.2d, 0), new ClientGroup("1794364", 0.2d, 1));
        show_resso_anchor_new = new ClientDataSource("com.ss.android.ugc.aweme.buildconfigdiff.RessoAnchorNewUserExperiment", 0.0d, "app", strArr, new ClientGroup("1596338", 0.1d, 0), new ClientGroup("1596339", 0.1d, 1));
        storage_clean_by_available_storage_client = new ClientDataSource("com.aweme.storage.experiments.CleanByAvailableStorageClientAB", 0.0d, "app", strArr, new ClientGroup("10996498", 0.5d, bool2), new ClientGroup("10996499", 0.5d, bool));
        swipe_up_guide_display_exp_202403_douyin = new ClientDataSource("com.ss.android.ugc.aweme.ug.guide.exp.SwipeUpGuideDisplayExp202403Douyin", 0.0d, "app", strArr, new ClientGroup("9930602", 0.5d, 0), new ClientGroup("9930603", 0.5d, 1));
        swipe_up_guide_display_exp_202403_dylite = new ClientDataSource("com.ss.android.ugc.aweme.ug.guide.exp.SwipeUpGuideDisplayExp202403Dylite", 0.0d, "app", strArr, new ClientGroup("9930580", 0.5d, 0), new ClientGroup("9930581", 0.5d, 1));
        swipe_up_guide_display_exp_202403_huoshan = new ClientDataSource("com.ss.android.ugc.aweme.ug.guide.exp.SwipeUpGuideDisplayExp202403Huoshan", 0.0d, "app", strArr, new ClientGroup("8548116", 0.5d, 0), new ClientGroup("8548117", 0.5d, 1));
        switch_net_show_default_opt = new ClientDataSource("com.ss.android.ugc.aweme.experiment.SwitchNetShowExperiment", 0.0d, "app", strArr, new ClientGroup("12263129", 0.5d, bool2), new ClientGroup("12263130", 0.5d, bool));
        task_page_forest_pre_load_opt = new ClientDataSource("com.ss.android.ugc.aweme.experiment.TaskPageForestPreLoadOptExperiment", 0.0d, "app", strArr, new ClientGroup("12194423", 0.5d, bool2), new ClientGroup("12194424", 0.5d, bool));
        vid_strategy_test_client_experiment_for_local = new ClientDataSource("com.ss.android.ugc.aweme.experiment.VidStrategyClientExperimentForTest", 0.0d, "app", strArr, new ClientGroup("7541984", 0.333d, 0), new ClientGroup("7541985", 0.333d, 1), new ClientGroup("7541986", 0.333d, 2));
        vv_boost_net_opt_client_v2 = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$VivoNetBoosterClientExp", 0.0d, "app", strArr, new ClientGroup("8617155", 0.5d, bool2), new ClientGroup("8617156", 0.5d, bool));
        vv_weak_net_opt_client_v3 = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$VivoWeakNetClientExp", 0.0d, "app", strArr, new ClientGroup("10615640", 0.5d, bool2), new ClientGroup("10615641", 0.5d, bool));
        vv_weak_net_opt_client_v4 = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$VivoWeakNetSDKClientExp", 0.0d, "app", strArr, new ClientGroup("10615604", 0.5d, bool2), new ClientGroup("10615605", 0.5d, bool));
        weak_net_opt_client_v1 = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$WeakNetClientExp", 0.0d, "app", strArr, new ClientGroup("10615373", 0.5d, bool2), new ClientGroup("10615377", 0.5d, bool));
        weak_net_ui_opt_v2 = new ClientDataSource("com.ss.android.ugc.aweme.experiment.WeakNetUIOptV2AB", 0.0d, "app", strArr, new ClientGroup("4100744", 0.997d, 0), new ClientGroup("4100745", 0.001d, 1), new ClientGroup("4100746", 0.001d, 2), new ClientGroup("4100747", 0.001d, 3));
        wifi_mobile_opt_key = new ClientDataSource("com.ss.android.ugc.aweme.ab.WiFiOptAB", 0.0d, "app", strArr, new ClientGroup("2891921", 0.5d, 0), new ClientGroup("2891922", 0.5d, 1));
        xm_weak_net_opt_client = new ClientDataSource("com.ss.android.ugc.aweme.networkopt.ABConfig$XMWeakNetClientExp", 0.0d, "app", strArr, new ClientGroup("10615509", 0.5d, bool2), new ClientGroup("10615510", 0.5d, bool));
        yz_applib_so_clean = new ClientDataSource("com.aweme.storage.autoclean.ApplibCleanClientAB", 0.0d, "app", strArr, new ClientGroup("12376395", 0.5d, bool2), new ClientGroup("12376396", 0.5d, bool));
    }

    public static int abtest_applog_timezone_exp_0() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_timezone_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, abtest_applog_timezone_exp_0)).intValue();
    }

    public static int abtest_applog_timezone_exp_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_timezone_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, abtest_applog_timezone_exp_0)).intValue();
    }

    public static int abtest_applog_timezone_exp_1() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_timezone_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, abtest_applog_timezone_exp_1)).intValue();
    }

    public static int abtest_applog_timezone_exp_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_timezone_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, abtest_applog_timezone_exp_1)).intValue();
    }

    public static int abtest_applog_try_wait_init_exp_0() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_try_wait_init_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, abtest_applog_try_wait_init_exp_0)).intValue();
    }

    public static int abtest_applog_try_wait_init_exp_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_try_wait_init_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, abtest_applog_try_wait_init_exp_0)).intValue();
    }

    public static int abtest_applog_try_wait_init_exp_1() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_try_wait_init_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, abtest_applog_try_wait_init_exp_1)).intValue();
    }

    public static int abtest_applog_try_wait_init_exp_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_applog_try_wait_init_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, abtest_applog_try_wait_init_exp_1)).intValue();
    }

    public static int abtest_device_register_opt_exp_0() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, abtest_device_register_opt_exp_0)).intValue();
    }

    public static int abtest_device_register_opt_exp_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, abtest_device_register_opt_exp_0)).intValue();
    }

    public static int abtest_device_register_opt_exp_1() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, abtest_device_register_opt_exp_1)).intValue();
    }

    public static int abtest_device_register_opt_exp_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, abtest_device_register_opt_exp_1)).intValue();
    }

    public static int abtest_device_register_opt_lite_exp_0() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_lite_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, abtest_device_register_opt_lite_exp_0)).intValue();
    }

    public static int abtest_device_register_opt_lite_exp_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_lite_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, abtest_device_register_opt_lite_exp_0)).intValue();
    }

    public static int abtest_device_register_opt_lite_exp_1() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_lite_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, abtest_device_register_opt_lite_exp_1)).intValue();
    }

    public static int abtest_device_register_opt_lite_exp_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_device_register_opt_lite_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, abtest_device_register_opt_lite_exp_1)).intValue();
    }

    public static int abtest_dtrait_exp_0() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, abtest_dtrait_exp_0)).intValue();
    }

    public static int abtest_dtrait_exp_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, abtest_dtrait_exp_0)).intValue();
    }

    public static int abtest_dtrait_exp_1() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, abtest_dtrait_exp_1)).intValue();
    }

    public static int abtest_dtrait_exp_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, abtest_dtrait_exp_1)).intValue();
    }

    public static int abtest_dtrait_lite_exp_0() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_lite_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, abtest_dtrait_lite_exp_0)).intValue();
    }

    public static int abtest_dtrait_lite_exp_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_lite_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, abtest_dtrait_lite_exp_0)).intValue();
    }

    public static int abtest_dtrait_lite_exp_1() {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_lite_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, abtest_dtrait_lite_exp_1)).intValue();
    }

    public static int abtest_dtrait_lite_exp_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("abtest_dtrait_lite_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, abtest_dtrait_lite_exp_1)).intValue();
    }

    public static int cache_clean_optimize_new() {
        return ((Integer) ExperimentManager.getExperimentValue("cache_clean_optimize_new", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, cache_clean_optimize_new)).intValue();
    }

    public static int cache_clean_optimize_new(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("cache_clean_optimize_new", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, cache_clean_optimize_new)).intValue();
    }

    public static boolean crash_reopen() {
        return ((Boolean) ExperimentManager.getExperimentValue("crash_reopen", Boolean.TYPE, Boolean.valueOf("false"), true, true, crash_reopen)).booleanValue();
    }

    public static boolean crash_reopen(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("crash_reopen", Boolean.TYPE, Boolean.valueOf("false"), true, z, crash_reopen)).booleanValue();
    }

    public static int dl_low_mem_down_opt_new_aabb() {
        return ((Integer) ExperimentManager.getExperimentValue("dl_low_mem_down_opt_new_aabb", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dl_low_mem_down_opt_new_aabb)).intValue();
    }

    public static int dl_low_mem_down_opt_new_aabb(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dl_low_mem_down_opt_new_aabb", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dl_low_mem_down_opt_new_aabb)).intValue();
    }

    public static int douyin_new_user_settings_fix_1() {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, douyin_new_user_settings_fix_1)).intValue();
    }

    public static int douyin_new_user_settings_fix_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, douyin_new_user_settings_fix_1)).intValue();
    }

    public static int douyin_new_user_settings_fix_2() {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, douyin_new_user_settings_fix_2)).intValue();
    }

    public static int douyin_new_user_settings_fix_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, douyin_new_user_settings_fix_2)).intValue();
    }

    public static int douyin_new_user_settings_fix_3() {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, douyin_new_user_settings_fix_3)).intValue();
    }

    public static int douyin_new_user_settings_fix_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, douyin_new_user_settings_fix_3)).intValue();
    }

    public static int douyin_new_user_settings_fix_4() {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, douyin_new_user_settings_fix_4)).intValue();
    }

    public static int douyin_new_user_settings_fix_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("douyin_new_user_settings_fix_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, douyin_new_user_settings_fix_4)).intValue();
    }

    public static int ds_im_cold_launch_push_guide_type() {
        return ((Integer) ExperimentManager.getExperimentValue("ds_im_cold_launch_push_guide_type", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, ds_im_cold_launch_push_guide_type)).intValue();
    }

    public static int ds_im_cold_launch_push_guide_type(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("ds_im_cold_launch_push_guide_type", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, ds_im_cold_launch_push_guide_type)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_1() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dy_hotsoon_no_did_feed_server_opt_1)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dy_hotsoon_no_did_feed_server_opt_1)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_2() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, dy_hotsoon_no_did_feed_server_opt_2)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, dy_hotsoon_no_did_feed_server_opt_2)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_3() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, dy_hotsoon_no_did_feed_server_opt_3)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, dy_hotsoon_no_did_feed_server_opt_3)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_4() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, dy_hotsoon_no_did_feed_server_opt_4)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, dy_hotsoon_no_did_feed_server_opt_4)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_5() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_5", Integer.TYPE, Integer.valueOf(Double.valueOf("4").intValue()), true, true, dy_hotsoon_no_did_feed_server_opt_5)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_5(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_5", Integer.TYPE, Integer.valueOf(Double.valueOf("4").intValue()), true, z, dy_hotsoon_no_did_feed_server_opt_5)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_6() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_6", Integer.TYPE, Integer.valueOf(Double.valueOf("5").intValue()), true, true, dy_hotsoon_no_did_feed_server_opt_6)).intValue();
    }

    public static int dy_hotsoon_no_did_feed_server_opt_6(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_hotsoon_no_did_feed_server_opt_6", Integer.TYPE, Integer.valueOf(Double.valueOf("5").intValue()), true, z, dy_hotsoon_no_did_feed_server_opt_6)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_1() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dy_lite_no_did_feed_server_opt_1)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dy_lite_no_did_feed_server_opt_1)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_2() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, dy_lite_no_did_feed_server_opt_2)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, dy_lite_no_did_feed_server_opt_2)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_3() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, dy_lite_no_did_feed_server_opt_3)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, dy_lite_no_did_feed_server_opt_3)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_4() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, dy_lite_no_did_feed_server_opt_4)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, dy_lite_no_did_feed_server_opt_4)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_5() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_5", Integer.TYPE, Integer.valueOf(Double.valueOf("4").intValue()), true, true, dy_lite_no_did_feed_server_opt_5)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_5(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_5", Integer.TYPE, Integer.valueOf(Double.valueOf("4").intValue()), true, z, dy_lite_no_did_feed_server_opt_5)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_6() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_6", Integer.TYPE, Integer.valueOf(Double.valueOf("5").intValue()), true, true, dy_lite_no_did_feed_server_opt_6)).intValue();
    }

    public static int dy_lite_no_did_feed_server_opt_6(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_lite_no_did_feed_server_opt_6", Integer.TYPE, Integer.valueOf(Double.valueOf("5").intValue()), true, z, dy_lite_no_did_feed_server_opt_6)).intValue();
    }

    public static int dy_low_mem_ttwebview_down_opt() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_low_mem_ttwebview_down_opt", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dy_low_mem_ttwebview_down_opt)).intValue();
    }

    public static int dy_low_mem_ttwebview_down_opt(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_low_mem_ttwebview_down_opt", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dy_low_mem_ttwebview_down_opt)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_1() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dy_privacy_feed_desc_flash_1)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dy_privacy_feed_desc_flash_1)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_2() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, dy_privacy_feed_desc_flash_2)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, dy_privacy_feed_desc_flash_2)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_3() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, dy_privacy_feed_desc_flash_3)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, dy_privacy_feed_desc_flash_3)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_4() {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, dy_privacy_feed_desc_flash_4)).intValue();
    }

    public static int dy_privacy_feed_desc_flash_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dy_privacy_feed_desc_flash_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, dy_privacy_feed_desc_flash_4)).intValue();
    }

    public static int dyframe_config_local_mi() {
        return ((Integer) ExperimentManager.getExperimentValue("dyframe_config_local_mi", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dyframe_config_local_mi)).intValue();
    }

    public static int dyframe_config_local_mi(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dyframe_config_local_mi", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dyframe_config_local_mi)).intValue();
    }

    public static int dyframe_config_local_oppo() {
        return ((Integer) ExperimentManager.getExperimentValue("dyframe_config_local_oppo", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dyframe_config_local_oppo)).intValue();
    }

    public static int dyframe_config_local_oppo(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dyframe_config_local_oppo", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dyframe_config_local_oppo)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_1() {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dyhotsoon_privacy_feed_desc_flash_1)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dyhotsoon_privacy_feed_desc_flash_1)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_2() {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, dyhotsoon_privacy_feed_desc_flash_2)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, dyhotsoon_privacy_feed_desc_flash_2)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_3() {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, dyhotsoon_privacy_feed_desc_flash_3)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, dyhotsoon_privacy_feed_desc_flash_3)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_4() {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, dyhotsoon_privacy_feed_desc_flash_4)).intValue();
    }

    public static int dyhotsoon_privacy_feed_desc_flash_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dyhotsoon_privacy_feed_desc_flash_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, dyhotsoon_privacy_feed_desc_flash_4)).intValue();
    }

    public static int dylite_gecko_opt_newest() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_gecko_opt_newest", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dylite_gecko_opt_newest)).intValue();
    }

    public static int dylite_gecko_opt_newest(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_gecko_opt_newest", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dylite_gecko_opt_newest)).intValue();
    }

    public static int dylite_new_user_settings_fix_1() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dylite_new_user_settings_fix_1)).intValue();
    }

    public static int dylite_new_user_settings_fix_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dylite_new_user_settings_fix_1)).intValue();
    }

    public static int dylite_new_user_settings_fix_2() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, dylite_new_user_settings_fix_2)).intValue();
    }

    public static int dylite_new_user_settings_fix_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, dylite_new_user_settings_fix_2)).intValue();
    }

    public static int dylite_new_user_settings_fix_3() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, dylite_new_user_settings_fix_3)).intValue();
    }

    public static int dylite_new_user_settings_fix_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, dylite_new_user_settings_fix_3)).intValue();
    }

    public static int dylite_new_user_settings_fix_4() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, dylite_new_user_settings_fix_4)).intValue();
    }

    public static int dylite_new_user_settings_fix_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_new_user_settings_fix_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, dylite_new_user_settings_fix_4)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_1() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, dylite_privacy_feed_desc_flash_1)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, dylite_privacy_feed_desc_flash_1)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_2() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, dylite_privacy_feed_desc_flash_2)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, dylite_privacy_feed_desc_flash_2)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_3() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, dylite_privacy_feed_desc_flash_3)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, dylite_privacy_feed_desc_flash_3)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_4() {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, dylite_privacy_feed_desc_flash_4)).intValue();
    }

    public static int dylite_privacy_feed_desc_flash_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("dylite_privacy_feed_desc_flash_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, dylite_privacy_feed_desc_flash_4)).intValue();
    }

    public static boolean enable_privacy_dialog_new() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_new)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_new)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_dylite() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_dylite", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_new_dylite)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_dylite(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_dylite", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_new_dylite)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_huoshan() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_huoshan", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_new_huoshan)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_huoshan(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_huoshan", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_new_huoshan)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_jingxuan() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_jingxuan", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_new_jingxuan)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_jingxuan(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_jingxuan", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_new_jingxuan)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_legou() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_legou", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_new_legou)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_legou(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_legou", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_new_legou)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_local_test() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_local_test", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_new_local_test)).booleanValue();
    }

    public static boolean enable_privacy_dialog_new_local_test(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_new_local_test", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_new_local_test)).booleanValue();
    }

    public static boolean enable_privacy_dialog_three_button() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_three_button", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_three_button)).booleanValue();
    }

    public static boolean enable_privacy_dialog_three_button(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_three_button", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_three_button)).booleanValue();
    }

    public static boolean enable_privacy_dialog_three_button_local_test() {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_three_button_local_test", Boolean.TYPE, Boolean.valueOf("false"), true, true, enable_privacy_dialog_three_button_local_test)).booleanValue();
    }

    public static boolean enable_privacy_dialog_three_button_local_test(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("enable_privacy_dialog_three_button_local_test", Boolean.TYPE, Boolean.valueOf("false"), true, z, enable_privacy_dialog_three_button_local_test)).booleanValue();
    }

    public static int enable_privacy_policy_bypass_check() {
        return ((Integer) ExperimentManager.getExperimentValue("enable_privacy_policy_bypass_check", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, enable_privacy_policy_bypass_check)).intValue();
    }

    public static int enable_privacy_policy_bypass_check(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("enable_privacy_policy_bypass_check", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, enable_privacy_policy_bypass_check)).intValue();
    }

    public static int expose_key_opt_verify_one() {
        return ((Integer) ExperimentManager.getExperimentValue("expose_key_opt_verify_one", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, expose_key_opt_verify_one)).intValue();
    }

    public static int expose_key_opt_verify_one(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("expose_key_opt_verify_one", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, expose_key_opt_verify_one)).intValue();
    }

    public static int expose_key_opt_verify_two() {
        return ((Integer) ExperimentManager.getExperimentValue("expose_key_opt_verify_two", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, expose_key_opt_verify_two)).intValue();
    }

    public static int expose_key_opt_verify_two(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("expose_key_opt_verify_two", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, expose_key_opt_verify_two)).intValue();
    }

    public static boolean first_install_gecko_high_demand() {
        return ((Boolean) ExperimentManager.getExperimentValue("first_install_gecko_high_demand", Boolean.TYPE, Boolean.valueOf("false"), true, true, first_install_gecko_high_demand)).booleanValue();
    }

    public static boolean first_install_gecko_high_demand(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("first_install_gecko_high_demand", Boolean.TYPE, Boolean.valueOf("false"), true, z, first_install_gecko_high_demand)).booleanValue();
    }

    public static boolean first_install_opt_v4() {
        return ((Boolean) ExperimentManager.getExperimentValue("first_install_opt_v4", Boolean.TYPE, Boolean.valueOf("false"), true, true, first_install_opt_v4)).booleanValue();
    }

    public static boolean first_install_opt_v4(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("first_install_opt_v4", Boolean.TYPE, Boolean.valueOf("false"), true, z, first_install_opt_v4)).booleanValue();
    }

    public static int flow_opt_key() {
        return ((Integer) ExperimentManager.getExperimentValue("flow_opt_key", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, flow_opt_key)).intValue();
    }

    public static int flow_opt_key(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("flow_opt_key", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, flow_opt_key)).intValue();
    }

    public static int gecko_ttwebview_message_opt() {
        return ((Integer) ExperimentManager.getExperimentValue("gecko_ttwebview_message_opt", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, gecko_ttwebview_message_opt)).intValue();
    }

    public static int gecko_ttwebview_message_opt(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("gecko_ttwebview_message_opt", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, gecko_ttwebview_message_opt)).intValue();
    }

    public static int get_running_app_process_downgrade() {
        return ((Integer) ExperimentManager.getExperimentValue("get_running_app_process_downgrade", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, get_running_app_process_downgrade)).intValue();
    }

    public static int get_running_app_process_downgrade(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("get_running_app_process_downgrade", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, get_running_app_process_downgrade)).intValue();
    }

    public static boolean hn_weak_net_opt_client() {
        return ((Boolean) ExperimentManager.getExperimentValue("hn_weak_net_opt_client", Boolean.TYPE, Boolean.valueOf("false"), true, true, hn_weak_net_opt_client)).booleanValue();
    }

    public static boolean hn_weak_net_opt_client(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("hn_weak_net_opt_client", Boolean.TYPE, Boolean.valueOf("false"), true, z, hn_weak_net_opt_client)).booleanValue();
    }

    public static int hs_low_mem_down_opt_new_aabb() {
        return ((Integer) ExperimentManager.getExperimentValue("hs_low_mem_down_opt_new_aabb", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, hs_low_mem_down_opt_new_aabb)).intValue();
    }

    public static int hs_low_mem_down_opt_new_aabb(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("hs_low_mem_down_opt_new_aabb", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, hs_low_mem_down_opt_new_aabb)).intValue();
    }

    public static boolean hw_switch_notify_client() {
        return ((Boolean) ExperimentManager.getExperimentValue("hw_switch_notify_client", Boolean.TYPE, Boolean.valueOf("false"), true, true, hw_switch_notify_client)).booleanValue();
    }

    public static boolean hw_switch_notify_client(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("hw_switch_notify_client", Boolean.TYPE, Boolean.valueOf("false"), true, z, hw_switch_notify_client)).booleanValue();
    }

    public static int jingxuan_new_user_first_launch_opt_2_623() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_opt_2_623", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, jingxuan_new_user_first_launch_opt_2_623)).intValue();
    }

    public static int jingxuan_new_user_first_launch_opt_2_623(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_opt_2_623", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, jingxuan_new_user_first_launch_opt_2_623)).intValue();
    }

    public static int jingxuan_new_user_first_launch_opt_623() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_opt_623", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, jingxuan_new_user_first_launch_opt_623)).intValue();
    }

    public static int jingxuan_new_user_first_launch_opt_623(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_opt_623", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, jingxuan_new_user_first_launch_opt_623)).intValue();
    }

    public static int jingxuan_new_user_first_launch_raw_2_623() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_raw_2_623", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, jingxuan_new_user_first_launch_raw_2_623)).intValue();
    }

    public static int jingxuan_new_user_first_launch_raw_2_623(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_raw_2_623", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, jingxuan_new_user_first_launch_raw_2_623)).intValue();
    }

    public static int jingxuan_new_user_first_launch_raw_623() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_raw_623", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, jingxuan_new_user_first_launch_raw_623)).intValue();
    }

    public static int jingxuan_new_user_first_launch_raw_623(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_launch_raw_623", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, jingxuan_new_user_first_launch_raw_623)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_opt_1111() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_opt_1111", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, jingxuan_new_user_first_preload_launch_opt_1111)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_opt_1111(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_opt_1111", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, jingxuan_new_user_first_preload_launch_opt_1111)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_opt_2_1111() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_opt_2_1111", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, jingxuan_new_user_first_preload_launch_opt_2_1111)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_opt_2_1111(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_opt_2_1111", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, jingxuan_new_user_first_preload_launch_opt_2_1111)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_raw_1111() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_raw_1111", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, jingxuan_new_user_first_preload_launch_raw_1111)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_raw_1111(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_raw_1111", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, jingxuan_new_user_first_preload_launch_raw_1111)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_raw_2_1111() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_raw_2_1111", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, jingxuan_new_user_first_preload_launch_raw_2_1111)).intValue();
    }

    public static int jingxuan_new_user_first_preload_launch_raw_2_1111(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_first_preload_launch_raw_2_1111", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, jingxuan_new_user_first_preload_launch_raw_2_1111)).intValue();
    }

    public static int jingxuan_new_user_solidify_opt_2_708() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_opt_2_708", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, jingxuan_new_user_solidify_opt_2_708)).intValue();
    }

    public static int jingxuan_new_user_solidify_opt_2_708(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_opt_2_708", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, jingxuan_new_user_solidify_opt_2_708)).intValue();
    }

    public static int jingxuan_new_user_solidify_opt_708() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_opt_708", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, jingxuan_new_user_solidify_opt_708)).intValue();
    }

    public static int jingxuan_new_user_solidify_opt_708(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_opt_708", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, jingxuan_new_user_solidify_opt_708)).intValue();
    }

    public static int jingxuan_new_user_solidify_raw_2_708() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_raw_2_708", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, jingxuan_new_user_solidify_raw_2_708)).intValue();
    }

    public static int jingxuan_new_user_solidify_raw_2_708(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_raw_2_708", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, jingxuan_new_user_solidify_raw_2_708)).intValue();
    }

    public static int jingxuan_new_user_solidify_raw_708() {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_raw_708", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, jingxuan_new_user_solidify_raw_708)).intValue();
    }

    public static int jingxuan_new_user_solidify_raw_708(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jingxuan_new_user_solidify_raw_708", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, jingxuan_new_user_solidify_raw_708)).intValue();
    }

    public static int jx_exp_opt_25q2_1() {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, jx_exp_opt_25q2_1)).intValue();
    }

    public static int jx_exp_opt_25q2_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, jx_exp_opt_25q2_1)).intValue();
    }

    public static int jx_exp_opt_25q2_2() {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, jx_exp_opt_25q2_2)).intValue();
    }

    public static int jx_exp_opt_25q2_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, jx_exp_opt_25q2_2)).intValue();
    }

    public static int jx_exp_opt_25q2_3() {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, jx_exp_opt_25q2_3)).intValue();
    }

    public static int jx_exp_opt_25q2_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, jx_exp_opt_25q2_3)).intValue();
    }

    public static int jx_exp_opt_25q2_4() {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, jx_exp_opt_25q2_4)).intValue();
    }

    public static int jx_exp_opt_25q2_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("jx_exp_opt_25q2_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, jx_exp_opt_25q2_4)).intValue();
    }

    public static int launch_opt_swipeup() {
        return ((Integer) ExperimentManager.getExperimentValue("launch_opt_swipeup", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, launch_opt_swipeup)).intValue();
    }

    public static int launch_opt_swipeup(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("launch_opt_swipeup", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, launch_opt_swipeup)).intValue();
    }

    public static int legou_new_user_settings_fix_1() {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, legou_new_user_settings_fix_1)).intValue();
    }

    public static int legou_new_user_settings_fix_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, legou_new_user_settings_fix_1)).intValue();
    }

    public static int legou_new_user_settings_fix_2() {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, legou_new_user_settings_fix_2)).intValue();
    }

    public static int legou_new_user_settings_fix_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, legou_new_user_settings_fix_2)).intValue();
    }

    public static int legou_new_user_settings_fix_3() {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, legou_new_user_settings_fix_3)).intValue();
    }

    public static int legou_new_user_settings_fix_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, legou_new_user_settings_fix_3)).intValue();
    }

    public static int legou_new_user_settings_fix_4() {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, legou_new_user_settings_fix_4)).intValue();
    }

    public static int legou_new_user_settings_fix_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("legou_new_user_settings_fix_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, legou_new_user_settings_fix_4)).intValue();
    }

    public static int lhft_to_ecom_android() {
        return ((Integer) ExperimentManager.getExperimentValue("lhft_to_ecom_android", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, lhft_to_ecom_android)).intValue();
    }

    public static int lhft_to_ecom_android(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("lhft_to_ecom_android", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, lhft_to_ecom_android)).intValue();
    }

    public static int lite_dyframe_config_local_mi() {
        return ((Integer) ExperimentManager.getExperimentValue("lite_dyframe_config_local_mi", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, lite_dyframe_config_local_mi)).intValue();
    }

    public static int lite_dyframe_config_local_mi(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("lite_dyframe_config_local_mi", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, lite_dyframe_config_local_mi)).intValue();
    }

    public static int lite_dyframe_config_local_oppo() {
        return ((Integer) ExperimentManager.getExperimentValue("lite_dyframe_config_local_oppo", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, lite_dyframe_config_local_oppo)).intValue();
    }

    public static int lite_dyframe_config_local_oppo(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("lite_dyframe_config_local_oppo", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, lite_dyframe_config_local_oppo)).intValue();
    }

    public static int low_mem_font_opt_dylite() {
        return ((Integer) ExperimentManager.getExperimentValue("low_mem_font_opt_dylite", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, low_mem_font_opt_dylite)).intValue();
    }

    public static int low_mem_font_opt_dylite(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("low_mem_font_opt_dylite", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, low_mem_font_opt_dylite)).intValue();
    }

    public static int material_time_out_opt() {
        return ((Integer) ExperimentManager.getExperimentValue("material_time_out_opt", Integer.TYPE, Integer.valueOf(Double.valueOf("3000").intValue()), true, true, material_time_out_opt)).intValue();
    }

    public static int material_time_out_opt(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("material_time_out_opt", Integer.TYPE, Integer.valueOf(Double.valueOf("3000").intValue()), true, z, material_time_out_opt)).intValue();
    }

    public static int negative_feed_back_log_lite_opt1() {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_lite_opt1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, negative_feed_back_log_lite_opt1)).intValue();
    }

    public static int negative_feed_back_log_lite_opt1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_lite_opt1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, negative_feed_back_log_lite_opt1)).intValue();
    }

    public static int negative_feed_back_log_opt1() {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_opt1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, negative_feed_back_log_opt1)).intValue();
    }

    public static int negative_feed_back_log_opt1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_opt1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, negative_feed_back_log_opt1)).intValue();
    }

    public static int negative_feed_back_log_opt2() {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_opt2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, negative_feed_back_log_opt2)).intValue();
    }

    public static int negative_feed_back_log_opt2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_opt2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, negative_feed_back_log_opt2)).intValue();
    }

    public static int negative_feed_back_log_opt_lite_2() {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_opt_lite_2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, negative_feed_back_log_opt_lite_2)).intValue();
    }

    public static int negative_feed_back_log_opt_lite_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("negative_feed_back_log_opt_lite_2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, negative_feed_back_log_opt_lite_2)).intValue();
    }

    public static int new_user_first_launch_opt_1_1() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, new_user_first_launch_opt_1_1)).intValue();
    }

    public static int new_user_first_launch_opt_1_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, new_user_first_launch_opt_1_1)).intValue();
    }

    public static int new_user_first_launch_opt_1_2() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, new_user_first_launch_opt_1_2)).intValue();
    }

    public static int new_user_first_launch_opt_1_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, new_user_first_launch_opt_1_2)).intValue();
    }

    public static int new_user_first_launch_opt_1_3() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, new_user_first_launch_opt_1_3)).intValue();
    }

    public static int new_user_first_launch_opt_1_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, new_user_first_launch_opt_1_3)).intValue();
    }

    public static int new_user_first_launch_opt_1_4() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, new_user_first_launch_opt_1_4)).intValue();
    }

    public static int new_user_first_launch_opt_1_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, new_user_first_launch_opt_1_4)).intValue();
    }

    public static int new_user_first_launch_opt_1_721() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_721", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, new_user_first_launch_opt_1_721)).intValue();
    }

    public static int new_user_first_launch_opt_1_721(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_721", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, new_user_first_launch_opt_1_721)).intValue();
    }

    public static int new_user_first_launch_opt_1_804() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_804", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, new_user_first_launch_opt_1_804)).intValue();
    }

    public static int new_user_first_launch_opt_1_804(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_1_804", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, new_user_first_launch_opt_1_804)).intValue();
    }

    public static int new_user_first_launch_opt_2_721() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_2_721", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, new_user_first_launch_opt_2_721)).intValue();
    }

    public static int new_user_first_launch_opt_2_721(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_2_721", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, new_user_first_launch_opt_2_721)).intValue();
    }

    public static int new_user_first_launch_opt_2_804() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_2_804", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, new_user_first_launch_opt_2_804)).intValue();
    }

    public static int new_user_first_launch_opt_2_804(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_2_804", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, new_user_first_launch_opt_2_804)).intValue();
    }

    public static int new_user_first_launch_opt_5_1() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, new_user_first_launch_opt_5_1)).intValue();
    }

    public static int new_user_first_launch_opt_5_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, new_user_first_launch_opt_5_1)).intValue();
    }

    public static int new_user_first_launch_opt_5_2() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, new_user_first_launch_opt_5_2)).intValue();
    }

    public static int new_user_first_launch_opt_5_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, new_user_first_launch_opt_5_2)).intValue();
    }

    public static int new_user_first_launch_opt_5_3() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, new_user_first_launch_opt_5_3)).intValue();
    }

    public static int new_user_first_launch_opt_5_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_3", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, new_user_first_launch_opt_5_3)).intValue();
    }

    public static int new_user_first_launch_opt_5_4() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, true, new_user_first_launch_opt_5_4)).intValue();
    }

    public static int new_user_first_launch_opt_5_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_opt_5_4", Integer.TYPE, Integer.valueOf(Double.valueOf("3").intValue()), true, z, new_user_first_launch_opt_5_4)).intValue();
    }

    public static int new_user_first_launch_raw_1_721() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_1_721", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, new_user_first_launch_raw_1_721)).intValue();
    }

    public static int new_user_first_launch_raw_1_721(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_1_721", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, new_user_first_launch_raw_1_721)).intValue();
    }

    public static int new_user_first_launch_raw_1_804() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_1_804", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, new_user_first_launch_raw_1_804)).intValue();
    }

    public static int new_user_first_launch_raw_1_804(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_1_804", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, new_user_first_launch_raw_1_804)).intValue();
    }

    public static int new_user_first_launch_raw_2_721() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_2_721", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, new_user_first_launch_raw_2_721)).intValue();
    }

    public static int new_user_first_launch_raw_2_721(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_2_721", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, new_user_first_launch_raw_2_721)).intValue();
    }

    public static int new_user_first_launch_raw_2_804() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_2_804", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, new_user_first_launch_raw_2_804)).intValue();
    }

    public static int new_user_first_launch_raw_2_804(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_first_launch_raw_2_804", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, new_user_first_launch_raw_2_804)).intValue();
    }

    public static boolean new_user_one_day_gecko_opt() {
        return ((Boolean) ExperimentManager.getExperimentValue("new_user_one_day_gecko_opt", Boolean.TYPE, Boolean.valueOf("false"), true, true, new_user_one_day_gecko_opt)).booleanValue();
    }

    public static boolean new_user_one_day_gecko_opt(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("new_user_one_day_gecko_opt", Boolean.TYPE, Boolean.valueOf("false"), true, z, new_user_one_day_gecko_opt)).booleanValue();
    }

    public static int new_user_use_split_db() {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_use_split_db", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, new_user_use_split_db)).intValue();
    }

    public static int new_user_use_split_db(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("new_user_use_split_db", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, new_user_use_split_db)).intValue();
    }

    public static int no_did_feed_req_exp_0() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_0)).intValue();
    }

    public static int no_did_feed_req_exp_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_0)).intValue();
    }

    public static int no_did_feed_req_exp_1() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_1)).intValue();
    }

    public static int no_did_feed_req_exp_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_1)).intValue();
    }

    public static int no_did_feed_req_exp_2() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_2)).intValue();
    }

    public static int no_did_feed_req_exp_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_2)).intValue();
    }

    public static int no_did_feed_req_exp_3() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_3", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_3)).intValue();
    }

    public static int no_did_feed_req_exp_3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_3", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_3)).intValue();
    }

    public static int no_did_feed_req_exp_4() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_4", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_4)).intValue();
    }

    public static int no_did_feed_req_exp_4(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_4", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_4)).intValue();
    }

    public static int no_did_feed_req_exp_5() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_5", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_5)).intValue();
    }

    public static int no_did_feed_req_exp_5(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_5", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_5)).intValue();
    }

    public static int no_did_feed_req_exp_6() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_6", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_6)).intValue();
    }

    public static int no_did_feed_req_exp_6(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_6", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_6)).intValue();
    }

    public static int no_did_feed_req_exp_7() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_7", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_7)).intValue();
    }

    public static int no_did_feed_req_exp_7(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_7", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_7)).intValue();
    }

    public static int no_did_feed_req_exp_8() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_8", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_8)).intValue();
    }

    public static int no_did_feed_req_exp_8(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_8", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_8)).intValue();
    }

    public static int no_did_feed_req_exp_9() {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_9", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, no_did_feed_req_exp_9)).intValue();
    }

    public static int no_did_feed_req_exp_9(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("no_did_feed_req_exp_9", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, no_did_feed_req_exp_9)).intValue();
    }

    public static boolean oppo_weak_net_opt_client() {
        return ((Boolean) ExperimentManager.getExperimentValue("oppo_weak_net_opt_client", Boolean.TYPE, Boolean.valueOf("false"), true, true, oppo_weak_net_opt_client)).booleanValue();
    }

    public static boolean oppo_weak_net_opt_client(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("oppo_weak_net_opt_client", Boolean.TYPE, Boolean.valueOf("false"), true, z, oppo_weak_net_opt_client)).booleanValue();
    }

    public static int pad_new_user_performance_optimize_0() {
        return ((Integer) ExperimentManager.getExperimentValue("pad_new_user_performance_optimize_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, pad_new_user_performance_optimize_0)).intValue();
    }

    public static int pad_new_user_performance_optimize_0(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("pad_new_user_performance_optimize_0", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, pad_new_user_performance_optimize_0)).intValue();
    }

    public static int pad_new_user_performance_optimize_1() {
        return ((Integer) ExperimentManager.getExperimentValue("pad_new_user_performance_optimize_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, pad_new_user_performance_optimize_1)).intValue();
    }

    public static int pad_new_user_performance_optimize_1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("pad_new_user_performance_optimize_1", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, pad_new_user_performance_optimize_1)).intValue();
    }

    public static int pad_new_user_performance_optimize_2() {
        return ((Integer) ExperimentManager.getExperimentValue("pad_new_user_performance_optimize_2", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, true, pad_new_user_performance_optimize_2)).intValue();
    }

    public static int pad_new_user_performance_optimize_2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("pad_new_user_performance_optimize_2", Integer.TYPE, Integer.valueOf(Double.valueOf("2").intValue()), true, z, pad_new_user_performance_optimize_2)).intValue();
    }

    public static int player_power_thermal_client_exp() {
        return ((Integer) ExperimentManager.getExperimentValue("player_power_thermal_client_exp", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, player_power_thermal_client_exp)).intValue();
    }

    public static int player_power_thermal_client_exp(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("player_power_thermal_client_exp", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, player_power_thermal_client_exp)).intValue();
    }

    public static int player_setting_max_length_fix_size_local_ab_3450() {
        return ((Integer) ExperimentManager.getExperimentValue("player_setting_max_length_fix_size_local_ab_3450", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, player_setting_max_length_fix_size_local_ab_3450)).intValue();
    }

    public static int player_setting_max_length_fix_size_local_ab_3450(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("player_setting_max_length_fix_size_local_ab_3450", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, player_setting_max_length_fix_size_local_ab_3450)).intValue();
    }

    public static boolean plugin_download_opt_dylite_v0() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_download_opt_dylite_v0", Boolean.TYPE, Boolean.valueOf("false"), true, true, plugin_download_opt_dylite_v0)).booleanValue();
    }

    public static boolean plugin_download_opt_dylite_v0(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_download_opt_dylite_v0", Boolean.TYPE, Boolean.valueOf("false"), true, z, plugin_download_opt_dylite_v0)).booleanValue();
    }

    public static boolean plugin_download_opt_dylite_v1() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_download_opt_dylite_v1", Boolean.TYPE, Boolean.valueOf("false"), true, true, plugin_download_opt_dylite_v1)).booleanValue();
    }

    public static boolean plugin_download_opt_dylite_v1(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_download_opt_dylite_v1", Boolean.TYPE, Boolean.valueOf("false"), true, z, plugin_download_opt_dylite_v1)).booleanValue();
    }

    public static boolean plugin_download_opt_dylite_v2() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_download_opt_dylite_v2", Boolean.TYPE, Boolean.valueOf("true"), true, true, plugin_download_opt_dylite_v2)).booleanValue();
    }

    public static boolean plugin_download_opt_dylite_v2(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_download_opt_dylite_v2", Boolean.TYPE, Boolean.valueOf("true"), true, z, plugin_download_opt_dylite_v2)).booleanValue();
    }

    public static int plugin_live_preload() {
        return ((Integer) ExperimentManager.getExperimentValue("plugin_live_preload", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, plugin_live_preload)).intValue();
    }

    public static int plugin_live_preload(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("plugin_live_preload", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, plugin_live_preload)).intValue();
    }

    public static boolean plugin_prepare_auto_v3() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_prepare_auto_v3", Boolean.TYPE, Boolean.valueOf("false"), true, true, plugin_prepare_auto_v3)).booleanValue();
    }

    public static boolean plugin_prepare_auto_v3(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_prepare_auto_v3", Boolean.TYPE, Boolean.valueOf("false"), true, z, plugin_prepare_auto_v3)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v0() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v0", Boolean.TYPE, Boolean.valueOf("false"), true, true, plugin_so_load_opt_douyin_v0)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v0(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v0", Boolean.TYPE, Boolean.valueOf("false"), true, z, plugin_so_load_opt_douyin_v0)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v1() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v1", Boolean.TYPE, Boolean.valueOf("false"), true, true, plugin_so_load_opt_douyin_v1)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v1(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v1", Boolean.TYPE, Boolean.valueOf("false"), true, z, plugin_so_load_opt_douyin_v1)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v2() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v2", Boolean.TYPE, Boolean.valueOf("true"), true, true, plugin_so_load_opt_douyin_v2)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v2(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v2", Boolean.TYPE, Boolean.valueOf("true"), true, z, plugin_so_load_opt_douyin_v2)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v3() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v3", Boolean.TYPE, Boolean.valueOf("true"), true, true, plugin_so_load_opt_douyin_v3)).booleanValue();
    }

    public static boolean plugin_so_load_opt_douyin_v3(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_douyin_v3", Boolean.TYPE, Boolean.valueOf("true"), true, z, plugin_so_load_opt_douyin_v3)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v0() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v0", Boolean.TYPE, Boolean.valueOf("false"), true, true, plugin_so_load_opt_dylite_v0)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v0(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v0", Boolean.TYPE, Boolean.valueOf("false"), true, z, plugin_so_load_opt_dylite_v0)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v1() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v1", Boolean.TYPE, Boolean.valueOf("false"), true, true, plugin_so_load_opt_dylite_v1)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v1(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v1", Boolean.TYPE, Boolean.valueOf("false"), true, z, plugin_so_load_opt_dylite_v1)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v2() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v2", Boolean.TYPE, Boolean.valueOf("true"), true, true, plugin_so_load_opt_dylite_v2)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v2(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v2", Boolean.TYPE, Boolean.valueOf("true"), true, z, plugin_so_load_opt_dylite_v2)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v3() {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v3", Boolean.TYPE, Boolean.valueOf("true"), true, true, plugin_so_load_opt_dylite_v3)).booleanValue();
    }

    public static boolean plugin_so_load_opt_dylite_v3(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("plugin_so_load_opt_dylite_v3", Boolean.TYPE, Boolean.valueOf("true"), true, z, plugin_so_load_opt_dylite_v3)).booleanValue();
    }

    public static int privacy_button_style_lite() {
        return ((Integer) ExperimentManager.getExperimentValue("privacy_button_style_lite", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, privacy_button_style_lite)).intValue();
    }

    public static int privacy_button_style_lite(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("privacy_button_style_lite", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, privacy_button_style_lite)).intValue();
    }

    public static int privacy_dialog_show_ahead_lite_v2() {
        return ((Integer) ExperimentManager.getExperimentValue("privacy_dialog_show_ahead_lite_v2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, privacy_dialog_show_ahead_lite_v2)).intValue();
    }

    public static int privacy_dialog_show_ahead_lite_v2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("privacy_dialog_show_ahead_lite_v2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, privacy_dialog_show_ahead_lite_v2)).intValue();
    }

    public static int privacy_dialog_show_ahead_v3() {
        return ((Integer) ExperimentManager.getExperimentValue("privacy_dialog_show_ahead_v3", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, privacy_dialog_show_ahead_v3)).intValue();
    }

    public static int privacy_dialog_show_ahead_v3(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("privacy_dialog_show_ahead_v3", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, privacy_dialog_show_ahead_v3)).intValue();
    }

    public static int read_phone_state_douyin_group1() {
        return ((Integer) ExperimentManager.getExperimentValue("read_phone_state_douyin_group1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, read_phone_state_douyin_group1)).intValue();
    }

    public static int read_phone_state_douyin_group1(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("read_phone_state_douyin_group1", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, read_phone_state_douyin_group1)).intValue();
    }

    public static int read_phone_state_douyin_group2() {
        return ((Integer) ExperimentManager.getExperimentValue("read_phone_state_douyin_group2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, read_phone_state_douyin_group2)).intValue();
    }

    public static int read_phone_state_douyin_group2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("read_phone_state_douyin_group2", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, read_phone_state_douyin_group2)).intValue();
    }

    public static int show_resso_anchor_existing_new() {
        return ((Integer) ExperimentManager.getExperimentValue("show_resso_anchor_existing_new", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, true, show_resso_anchor_existing_new)).intValue();
    }

    public static int show_resso_anchor_existing_new(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("show_resso_anchor_existing_new", Integer.TYPE, Integer.valueOf(Double.valueOf(ProfileManager.VERSION).intValue()), true, z, show_resso_anchor_existing_new)).intValue();
    }

    public static int show_resso_anchor_new() {
        return ((Integer) ExperimentManager.getExperimentValue("show_resso_anchor_new", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, show_resso_anchor_new)).intValue();
    }

    public static int show_resso_anchor_new(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("show_resso_anchor_new", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, show_resso_anchor_new)).intValue();
    }

    public static boolean storage_clean_by_available_storage_client() {
        return ((Boolean) ExperimentManager.getExperimentValue("storage_clean_by_available_storage_client", Boolean.TYPE, Boolean.valueOf("false"), true, true, storage_clean_by_available_storage_client)).booleanValue();
    }

    public static boolean storage_clean_by_available_storage_client(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("storage_clean_by_available_storage_client", Boolean.TYPE, Boolean.valueOf("false"), true, z, storage_clean_by_available_storage_client)).booleanValue();
    }

    public static int swipe_up_guide_display_exp_202403_douyin() {
        return ((Integer) ExperimentManager.getExperimentValue("swipe_up_guide_display_exp_202403_douyin", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, swipe_up_guide_display_exp_202403_douyin)).intValue();
    }

    public static int swipe_up_guide_display_exp_202403_douyin(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("swipe_up_guide_display_exp_202403_douyin", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, swipe_up_guide_display_exp_202403_douyin)).intValue();
    }

    public static int swipe_up_guide_display_exp_202403_dylite() {
        return ((Integer) ExperimentManager.getExperimentValue("swipe_up_guide_display_exp_202403_dylite", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, swipe_up_guide_display_exp_202403_dylite)).intValue();
    }

    public static int swipe_up_guide_display_exp_202403_dylite(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("swipe_up_guide_display_exp_202403_dylite", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, swipe_up_guide_display_exp_202403_dylite)).intValue();
    }

    public static int swipe_up_guide_display_exp_202403_huoshan() {
        return ((Integer) ExperimentManager.getExperimentValue("swipe_up_guide_display_exp_202403_huoshan", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, swipe_up_guide_display_exp_202403_huoshan)).intValue();
    }

    public static int swipe_up_guide_display_exp_202403_huoshan(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("swipe_up_guide_display_exp_202403_huoshan", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, swipe_up_guide_display_exp_202403_huoshan)).intValue();
    }

    public static boolean switch_net_show_default_opt() {
        return ((Boolean) ExperimentManager.getExperimentValue("switch_net_show_default_opt", Boolean.TYPE, Boolean.valueOf("false"), true, true, switch_net_show_default_opt)).booleanValue();
    }

    public static boolean switch_net_show_default_opt(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("switch_net_show_default_opt", Boolean.TYPE, Boolean.valueOf("false"), true, z, switch_net_show_default_opt)).booleanValue();
    }

    public static boolean task_page_forest_pre_load_opt() {
        return ((Boolean) ExperimentManager.getExperimentValue("task_page_forest_pre_load_opt", Boolean.TYPE, Boolean.valueOf("false"), true, true, task_page_forest_pre_load_opt)).booleanValue();
    }

    public static boolean task_page_forest_pre_load_opt(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("task_page_forest_pre_load_opt", Boolean.TYPE, Boolean.valueOf("false"), true, z, task_page_forest_pre_load_opt)).booleanValue();
    }

    public static int vid_strategy_test_client_experiment_for_local() {
        return ((Integer) ExperimentManager.getExperimentValue("vid_strategy_test_client_experiment_for_local", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, vid_strategy_test_client_experiment_for_local)).intValue();
    }

    public static int vid_strategy_test_client_experiment_for_local(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("vid_strategy_test_client_experiment_for_local", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, vid_strategy_test_client_experiment_for_local)).intValue();
    }

    public static boolean vv_boost_net_opt_client_v2() {
        return ((Boolean) ExperimentManager.getExperimentValue("vv_boost_net_opt_client_v2", Boolean.TYPE, Boolean.valueOf("false"), true, true, vv_boost_net_opt_client_v2)).booleanValue();
    }

    public static boolean vv_boost_net_opt_client_v2(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("vv_boost_net_opt_client_v2", Boolean.TYPE, Boolean.valueOf("false"), true, z, vv_boost_net_opt_client_v2)).booleanValue();
    }

    public static boolean vv_weak_net_opt_client_v3() {
        return ((Boolean) ExperimentManager.getExperimentValue("vv_weak_net_opt_client_v3", Boolean.TYPE, Boolean.valueOf("false"), true, true, vv_weak_net_opt_client_v3)).booleanValue();
    }

    public static boolean vv_weak_net_opt_client_v3(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("vv_weak_net_opt_client_v3", Boolean.TYPE, Boolean.valueOf("false"), true, z, vv_weak_net_opt_client_v3)).booleanValue();
    }

    public static boolean vv_weak_net_opt_client_v4() {
        return ((Boolean) ExperimentManager.getExperimentValue("vv_weak_net_opt_client_v4", Boolean.TYPE, Boolean.valueOf("false"), true, true, vv_weak_net_opt_client_v4)).booleanValue();
    }

    public static boolean vv_weak_net_opt_client_v4(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("vv_weak_net_opt_client_v4", Boolean.TYPE, Boolean.valueOf("false"), true, z, vv_weak_net_opt_client_v4)).booleanValue();
    }

    public static boolean weak_net_opt_client_v1() {
        return ((Boolean) ExperimentManager.getExperimentValue("weak_net_opt_client_v1", Boolean.TYPE, Boolean.valueOf("false"), true, true, weak_net_opt_client_v1)).booleanValue();
    }

    public static boolean weak_net_opt_client_v1(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("weak_net_opt_client_v1", Boolean.TYPE, Boolean.valueOf("false"), true, z, weak_net_opt_client_v1)).booleanValue();
    }

    public static int weak_net_ui_opt_v2() {
        return ((Integer) ExperimentManager.getExperimentValue("weak_net_ui_opt_v2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), false, true, weak_net_ui_opt_v2)).intValue();
    }

    public static int weak_net_ui_opt_v2(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("weak_net_ui_opt_v2", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), false, z, weak_net_ui_opt_v2)).intValue();
    }

    public static int wifi_mobile_opt_key() {
        return ((Integer) ExperimentManager.getExperimentValue("wifi_mobile_opt_key", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, true, wifi_mobile_opt_key)).intValue();
    }

    public static int wifi_mobile_opt_key(boolean z) {
        return ((Integer) ExperimentManager.getExperimentValue("wifi_mobile_opt_key", Integer.TYPE, Integer.valueOf(Double.valueOf("0").intValue()), true, z, wifi_mobile_opt_key)).intValue();
    }

    public static boolean xm_weak_net_opt_client() {
        return ((Boolean) ExperimentManager.getExperimentValue("xm_weak_net_opt_client", Boolean.TYPE, Boolean.valueOf("false"), true, true, xm_weak_net_opt_client)).booleanValue();
    }

    public static boolean xm_weak_net_opt_client(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("xm_weak_net_opt_client", Boolean.TYPE, Boolean.valueOf("false"), true, z, xm_weak_net_opt_client)).booleanValue();
    }

    public static boolean yz_applib_so_clean() {
        return ((Boolean) ExperimentManager.getExperimentValue("yz_applib_so_clean", Boolean.TYPE, Boolean.valueOf("false"), true, true, yz_applib_so_clean)).booleanValue();
    }

    public static boolean yz_applib_so_clean(boolean z) {
        return ((Boolean) ExperimentManager.getExperimentValue("yz_applib_so_clean", Boolean.TYPE, Boolean.valueOf("false"), true, z, yz_applib_so_clean)).booleanValue();
    }
}
