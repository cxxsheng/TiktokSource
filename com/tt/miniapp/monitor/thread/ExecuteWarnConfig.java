package com.tt.miniapp.monitor.thread;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ExecuteWarnConfig {
    public static final Companion Companion = new Companion();
    public final long executeWarnThresholdMs;
    public final String name;

    @JvmStatic
    public static final ExecuteWarnConfig create(JSONObject jSONObject) {
        return Companion.create(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final ExecuteWarnConfig create(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            String name = json.optString("name");
            long jOptLong = json.optLong("execute_warn_threshold_ms");
            Intrinsics.checkNotNullExpressionValue(name, "name");
            return new ExecuteWarnConfig(name, jOptLong);
        }
    }

    public ExecuteWarnConfig(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.executeWarnThresholdMs = j;
    }
}
