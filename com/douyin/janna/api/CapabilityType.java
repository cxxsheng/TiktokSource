package com.douyin.janna.api;

/* loaded from: classes36.dex */
public enum CapabilityType {
    GET_PHONE_TEMP("get_phone_temp", 1),
    GET_THERMAL_STATUS_INFO("get_thermal_info", 2),
    RECEIVE_THERMAL_STATUS_INFO("receive_thermal_info", 3),
    RECEIVE_POWER_INFO("receive_power_info", 4),
    RECEIVE_PERFORMANCE_INFO("receive_performance_info", 5),
    RECEIVE_SYSTEM_INFO("receive_system_info", 6),
    RECEIVE_STABILITY_INFO("receive_stability_info", 7),
    SET_FPS("set_fps", 8),
    CANCEL_FPS("cancel_fps", 9),
    SET_REFRESH_RATE("set_refresh_rate", 10),
    APP_SHORT_BOOST("app_short_boost", 11),
    APP_LONG_BOOST("app_long_boost", 12),
    GPU_BOOST("gpu_boost", 13),
    DDR_BOOST("ddr_boost", 14),
    SET_IMPORTANT_THREAD("set_important_thread", 15),
    GET_POWER_STATS("get_power_stats", 16),
    SET_CPU_SCENE_INFO("set_cpu_scene", 17),
    GET_LOW_POWER_MODE("get_low_power_mode", 18),
    TYPE_MIN(GET_PHONE_TEMP),
    TYPE_MAX(GET_LOW_POWER_MODE);

    public int id;
    public String name;

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    CapabilityType(CapabilityType capabilityType) {
        this.name = capabilityType.name;
        this.id = capabilityType.id;
    }

    CapabilityType(String str, int i) {
        this.name = str;
        this.id = i;
    }
}
