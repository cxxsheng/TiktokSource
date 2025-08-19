package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class IMCpuConfig implements Serializable {

    @SerializedName("collect_cpu_usage_internal")
    public long collectCpuUsageInternal = 5000;

    @SerializedName("cpu_speed_page_config")
    public final Map<String, Double> cpuSpeedPageConfig;

    @SerializedName("cpu_usage_page_config")
    public final Map<String, Double> cpuUsagePageConfig;

    public final long getCollectCpuUsageInternal() {
        return this.collectCpuUsageInternal;
    }

    public final Map<String, Double> getCpuSpeedPageConfig() {
        return this.cpuSpeedPageConfig;
    }

    public final Map<String, Double> getCpuUsagePageConfig() {
        return this.cpuUsagePageConfig;
    }

    public IMCpuConfig() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("default", Double.valueOf(0.26d));
        linkedHashMap.put("live_room", Double.valueOf(0.33d));
        this.cpuUsagePageConfig = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("default", Double.valueOf(2.03d));
        linkedHashMap2.put("live_room", Double.valueOf(2.63d));
        this.cpuSpeedPageConfig = linkedHashMap2;
    }

    public final void setCollectCpuUsageInternal(long j) {
        this.collectCpuUsageInternal = j;
    }
}
