package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.DegradeConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartPerfLevelConfig extends SmartSceneConfig {

    @SerializedName("allow_update_sources")
    public JsonObject allowUpdateSources;

    @SerializedName("collectors")
    public Map<String, ? extends Map<String, ? extends Object>> collectors;

    @SerializedName("concerned_collectors")
    public List<String> concernedCollectors;

    @SerializedName("min_interval")
    public long minInterval;

    @SerializedName("power_sub_score_config")
    public PowerSubScoreConfig powerSubScoreConfig;

    @SerializedName("recent_cal_type")
    public Integer recentCalType;

    @SerializedName("recent_pool_size")
    public Integer recentPoolSize;

    @SerializedName("stable_window_size")
    public Integer stableWindowSize;

    @SerializedName("trigger_events")
    public List<String> triggerEvents;

    @SerializedName("trigger_period")
    public long triggerPeriod;

    public final JsonObject getAllowUpdateSources() {
        return this.allowUpdateSources;
    }

    public final Map<String, Map<String, Object>> getCollectors() {
        return this.collectors;
    }

    public final List<String> getConcernedCollectors() {
        return this.concernedCollectors;
    }

    public final long getMinInterval() {
        return this.minInterval;
    }

    public final PowerSubScoreConfig getPowerSubScoreConfig() {
        return this.powerSubScoreConfig;
    }

    public final Integer getRecentCalType() {
        return this.recentCalType;
    }

    public final Integer getRecentPoolSize() {
        return this.recentPoolSize;
    }

    public final Integer getStableWindowSize() {
        return this.stableWindowSize;
    }

    public final List<String> getTriggerEvents() {
        return this.triggerEvents;
    }

    public final long getTriggerPeriod() {
        return this.triggerPeriod;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartPerfLevelConfig() {
        setScene("smart_perf_level_service");
        DegradeConfig degradeConfig = new DegradeConfig();
        degradeConfig.setDisable(true);
        setDegrade(degradeConfig);
        this.minInterval = 60000L;
        this.triggerPeriod = -1L;
    }

    public final void setAllowUpdateSources(JsonObject jsonObject) {
        this.allowUpdateSources = jsonObject;
    }

    public final void setCollectors(Map<String, ? extends Map<String, ? extends Object>> map) {
        this.collectors = map;
    }

    public final void setConcernedCollectors(List<String> list) {
        this.concernedCollectors = list;
    }

    public final void setMinInterval(long j) {
        this.minInterval = j;
    }

    public final void setPowerSubScoreConfig(PowerSubScoreConfig powerSubScoreConfig) {
        this.powerSubScoreConfig = powerSubScoreConfig;
    }

    public final void setRecentCalType(Integer num) {
        this.recentCalType = num;
    }

    public final void setRecentPoolSize(Integer num) {
        this.recentPoolSize = num;
    }

    public final void setStableWindowSize(Integer num) {
        this.stableWindowSize = num;
    }

    public final void setTriggerEvents(List<String> list) {
        this.triggerEvents = list;
    }

    public final void setTriggerPeriod(long j) {
        this.triggerPeriod = j;
    }

    public final boolean allowUpdateSource(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JsonObject jsonObject = this.allowUpdateSources;
        if (jsonObject == null || !jsonObject.has(source)) {
            return false;
        }
        return true;
    }
}
