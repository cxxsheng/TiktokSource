package com.bytedance.helios.api.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public final class ApiSampleRateConfig extends DefaultSampleRateConfig {

    @SerializedName("api_ids")
    public final List<Integer> apiIds;

    public final List<Integer> getApiIds() {
        return this.apiIds;
    }

    public ApiSampleRateConfig() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0.0d, 0.01d, 1.0d, 1.0d, 0.0d);
    }

    @Override // com.bytedance.helios.api.config.DefaultSampleRateConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiSampleRateConfig(apiIds='");
        sb.append(this.apiIds);
        sb.append("',monitorNormal=");
        sb.append(getMonitorNormal());
        sb.append(',');
        sb.append("monitorError=");
        sb.append(getMonitorError());
        sb.append(",interceptError=");
        sb.append(getInterceptError());
        sb.append(",localSampleRate=");
        sb.append(getLocalSampleRate());
        sb.append(",normalRate=");
        sb.append(getNormalRate());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ApiSampleRateConfig(List<Integer> list, double d, double d2, double d3, double d4, double d5) {
        super(d, d2, d3, d4, d5);
        this.apiIds = list;
    }
}
