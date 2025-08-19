package com.bytedance.android.livesdk.performance.aapleasure;

/* loaded from: classes52.dex */
public enum AtomicAbilityLabel {
    Default("Default"),
    live_resource_brightness_service("live_resource_brightness_service"),
    live_resource_trace_report("live_resource_trace_report"),
    live_resource_preview_behavior("live_resource_preview_behavior"),
    live_resource_preview_guide_anim("live_resource_preview_guide_anim"),
    live_resource_preview_extend_area_anim("live_resource_preview_extend_area_anim"),
    live_resource_preview_bottom_extend_anim("live_resource_preview_bottom_extend_anim"),
    live_resource_preview_hot_comment_anim("live_resource_preview_hot_comment_anim"),
    live_resource_performance_behavior("live_resource_performance_behavior"),
    live_resource_report_logger_behavior("live_resource_report_logger_behavior"),
    live_resource_alogger_behavior("live_resource_alogger_behavior"),
    live_resource_user_behavior_monitor_behavior("live_resource_user_behavior_monitor_behavior"),
    live_resource_hour_rank_anim("live_resource_hour_rank_anim"),
    live_resource_move_sampling_behavior("live_resource_move_sampling_behavior"),
    live_resource_multilink_radio_base_degrade("live_resource_multilink_radio_base_degrade"),
    live_resource_multilink_video_link_enable("live_resource_multilink_video_link_enable"),
    live_resource_multilink_toolbar_degrade("live_resource_multilink_toolbar_degrade"),
    live_resource_multilink_shake_match("live_resource_multilink_shake_match"),
    live_resource_multilink_sei_consume("live_resource_multilink_sei_consume"),
    live_resource_multilink_dynamic_bg("live_resource_multilink_dynamic_bg"),
    live_resource_multilink_video_effect("live_resource_multilink_video_effect"),
    live_resource_multilink_base_degrade("live_resource_multilink_base_degrade"),
    live_resource_multilink_battle_base_degrade("live_resource_multilink_battle_base_degrade"),
    live_resource_multilink_extreme_degrade("live_resource_multilink_extreme_degrade"),
    live_resource_multilink_ktv_base("live_resource_multilink_ktv_base"),
    live_resource_multilink_ktv_preview_song("live_resource_multilink_ktv_preview_song");

    public final String label;

    public final String getLabel() {
        return this.label;
    }

    AtomicAbilityLabel(String str) {
        this.label = str;
    }
}
