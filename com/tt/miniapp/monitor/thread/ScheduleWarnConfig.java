package com.tt.miniapp.monitor.thread;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ScheduleWarnConfig {
    public static final Companion Companion = new Companion();
    public final String name;
    public final long scheduleWarnThresholdMs;

    @JvmStatic
    public static final ScheduleWarnConfig create(JSONObject jSONObject) {
        return Companion.create(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final ScheduleWarnConfig create(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            String name = json.optString("name");
            long jOptLong = json.optLong("schedule_warn_threshold_ms");
            Intrinsics.checkNotNullExpressionValue(name, "name");
            return new ScheduleWarnConfig(name, jOptLong);
        }
    }

    public ScheduleWarnConfig(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.scheduleWarnThresholdMs = j;
    }
}
