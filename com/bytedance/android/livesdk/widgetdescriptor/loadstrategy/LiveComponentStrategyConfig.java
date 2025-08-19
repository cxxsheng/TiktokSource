package com.bytedance.android.livesdk.widgetdescriptor.loadstrategy;

import com.bytedance.android.livesdk.config.LoadStrategyConfig;
import com.bytedance.android.livesdk.config.ShowStrategyConfig;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes34.dex */
public final class LiveComponentStrategyConfig {

    @SerializedName("load_priority_config")
    public Map<String, Double> LIZ;

    @SerializedName("load_strategy_config")
    public LoadStrategyConfig LIZIZ;

    @SerializedName("show_strategy_config")
    public ShowStrategyConfig LIZJ;

    public final Map<String, Double> getLoadPriorityConfig() {
        return this.LIZ;
    }

    public final LoadStrategyConfig getLoadStrategyConfig() {
        return this.LIZIZ;
    }

    public final ShowStrategyConfig getShowStrategyConfig() {
        return this.LIZJ;
    }
}
