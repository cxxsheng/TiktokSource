package com.ss.android.ugc.aweme.ml.utils;

import X.C19948512ue;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class MLPowerSessionInfoUtils {
    public static final HashSet<String> LIZ = SetsKt__SetsKt.hashSetOf("power_collect_cnt", "charging_cnt", "uncharging_cnt", "thermal_mid_cnt", "battery_level_delta", "battery_decrease_charging", "battery_increase_charging", "battery_decrease_nocharging", "per_min_avg_usage", "stable_current_usage_time", "current", "cpu_usage", "cpu_speed", "normal_cnt", "normal_current", "normal_battery_temperature", "normal_cpu_usage", "normal_cpu_speed", "power_save_cnt", "power_save_current", "power_save_battery_temperature", "power_save_cpu_usage", "power_save_cpu_speed", "degrade_pause_music_cover_cnt", "brightness", "volume", "duration");
    public static final HashSet<String> LIZIZ;
    public static boolean LIZJ;
    public static C19948512ue LIZLLL;
    public static final Lazy LJ;

    static {
        SetsKt__SetsKt.hashSetOf("cpu_usage_by_scene", "normal_cpu_usage_by_scene", "power_save_cpu_usage_by_scene");
        LIZIZ = SetsKt__SetsKt.hashSetOf("per_min_avg_usage", "stable_current_usage_time", "power_save_cpu_usage", "power_save_cpu_speed");
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(651));
    }
}
