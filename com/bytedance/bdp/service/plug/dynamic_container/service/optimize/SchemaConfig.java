package com.bytedance.bdp.service.plug.dynamic_container.service.optimize;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes35.dex */
public final class SchemaConfig {

    @SerializedName("optimize_condition_type")
    public final int optimizeConditionType;

    @SerializedName("optimize_conditions")
    public final HashMap<String, List<String>> optimizeConditions;

    @SerializedName("schema")
    public String schema;

    @SerializedName("show_conditions")
    public final HashMap<String, List<String>> showConditions;

    @SerializedName("optimize_enable_timing")
    public final HashMap<String, List<String>> timingEnable;

    public final int getOptimizeConditionType() {
        return this.optimizeConditionType;
    }

    public final HashMap<String, List<String>> getOptimizeConditions() {
        return this.optimizeConditions;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final HashMap<String, List<String>> getShowConditions() {
        return this.showConditions;
    }

    public final HashMap<String, List<String>> getTimingEnable() {
        return this.timingEnable;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
