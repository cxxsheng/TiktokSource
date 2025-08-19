package com.bytedance.helios.api.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class ResourceSampleRateConfig extends DefaultSampleRateConfig {

    @SerializedName("resource_id")
    public final String resourceId;

    public final String getResourceId() {
        return this.resourceId;
    }

    public ResourceSampleRateConfig() {
        this("", 0.0d, 0.01d, 1.0d, 1.0d, 0.0d);
    }

    @Override // com.bytedance.helios.api.config.DefaultSampleRateConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceSampleRateConfig(resourceId='");
        sb.append(this.resourceId);
        sb.append("',monitorNormal=");
        sb.append(getMonitorNormal());
        sb.append(',');
        sb.append("monitorError=");
        sb.append(getMonitorError());
        sb.append(",interceptError=");
        sb.append(getInterceptError());
        sb.append(",localSampleRate=");
        sb.append(getLocalSampleRate());
        sb.append("),normalRate=");
        sb.append(getNormalRate());
        return StringBuilderCache.release(sb);
    }

    public ResourceSampleRateConfig(String str, double d, double d2, double d3, double d4, double d5) {
        super(d, d2, d3, d4, d5);
        this.resourceId = str;
    }
}
