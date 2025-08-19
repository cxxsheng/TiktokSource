package com.tt.miniapp.monitor.performance;

import com.bytedance.bdp.appbase.debug.DebugUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PerformanceSettingEntity {
    public static final Companion Companion = new Companion();
    public final double alertIntervalThreshold;
    public final int collectCountThreshold;
    public final int[] collectFrequency;
    public final boolean cpuCollect;
    public final boolean enableCollectAlert;
    public final double filterRate;
    public final long flingTimeUnit;
    public final FpsConfig fpsConfig;
    public final boolean memCollect;

    @JvmStatic
    public static final PerformanceSettingEntity create(JSONObject jSONObject) {
        return Companion.create(jSONObject);
    }

    public static final class Companion {
        private final FpsConfig createFpsConfig(JSONObject jSONObject) {
            return new FpsConfig(jSONObject.optInt("monitor_frequency", 5), jSONObject.optInt("collect_max_times", 120), jSONObject.optInt("scroll_collect_max", 3));
        }

        @JvmStatic
        public final PerformanceSettingEntity create(JSONObject json) {
            double d;
            int[] iArr;
            boolean z;
            Intrinsics.checkNotNullParameter(json, "json");
            if (DebugUtil.debug()) {
                d = 1.0d;
            } else {
                d = 0.05d;
            }
            double dOptDouble = json.optDouble("performance_index_filter_rate", d);
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("fps_config");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            FpsConfig fpsConfigCreateFpsConfig = createFpsConfig(jSONObjectOptJSONObject);
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("collect_frequency");
            if (jSONArrayOptJSONArray != null) {
                iArr = new int[jSONArrayOptJSONArray.length()];
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    iArr[i] = jSONArrayOptJSONArray.optInt(i, 5);
                }
            } else {
                iArr = new int[]{5};
            }
            int iOptInt = json.optInt("report_count", 30);
            double dOptDouble2 = json.optDouble("alert_limit_duration", 2.0d);
            int iOptInt2 = json.optInt("enable_collect_alert", 1);
            long jOptLong = json.optLong("fling_time_unit", 500L);
            boolean zOptBoolean = json.optBoolean("cpu_collect", false);
            boolean zOptBoolean2 = json.optBoolean("mem_collect", false);
            if (iOptInt2 == 1) {
                z = true;
            } else {
                z = false;
            }
            return new PerformanceSettingEntity(dOptDouble, fpsConfigCreateFpsConfig, iArr, iOptInt, dOptDouble2, z, jOptLong, zOptBoolean, zOptBoolean2);
        }
    }

    public PerformanceSettingEntity(double d, FpsConfig fpsConfig, int[] collectFrequency, int i, double d2, boolean z, long j, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(fpsConfig, "fpsConfig");
        Intrinsics.checkNotNullParameter(collectFrequency, "collectFrequency");
        this.filterRate = d;
        this.fpsConfig = fpsConfig;
        this.collectFrequency = collectFrequency;
        this.collectCountThreshold = i;
        this.alertIntervalThreshold = d2;
        this.enableCollectAlert = z;
        this.flingTimeUnit = j;
        this.cpuCollect = z2;
        this.memCollect = z3;
    }
}
