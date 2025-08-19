package com.ss.android.ugc.aweme.ml.impl.profile;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.BlockTimeConfigItem;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class SmartTabLandingConfig extends SmartSceneConfig {

    @SerializedName("block_list_config")
    public Map<String, ? extends List<BlockTimeConfigItem>> blockListConfig;

    @SerializedName("tab_config")
    public JsonObject tabConfig;

    @SerializedName("threshold_config")
    public JsonObject thresholdConfig;

    public final Map<String, List<BlockTimeConfigItem>> getBlockListConfig() {
        return this.blockListConfig;
    }

    public final JsonObject getTabConfig() {
        return this.tabConfig;
    }

    public final JsonObject getThresholdConfig() {
        return this.thresholdConfig;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartTabLandingConfig() {
        setScene("smart_tab_landing_ml");
        this.outType = "classify";
        SmartSceneMonitorConfig monitor = getMonitor();
        if (monitor != null) {
            monitor.setUserRate(0.1f);
            monitor.setRunRate(0.5f);
        }
        PortraitFilterConfig filters = getFilters();
        if (filters != null) {
            filters.setUseInInit(true);
        }
    }

    public final void setBlockListConfig(Map<String, ? extends List<BlockTimeConfigItem>> map) {
        this.blockListConfig = map;
    }

    public final void setTabConfig(JsonObject jsonObject) {
        this.tabConfig = jsonObject;
    }

    public final void setThresholdConfig(JsonObject jsonObject) {
        this.thresholdConfig = jsonObject;
    }
}
