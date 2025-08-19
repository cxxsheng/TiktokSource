package com.bytedance.timon_monitor_impl.settings;

import com.bytedance.helios.api.config.DefaultSampleRateConfig;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class SampleRateConfigV2 {

    @SerializedName("api_high_priority_configs")
    public final CustomSampleRateConfig apiHighPriorityConfigs;

    @SerializedName("app_ops_config")
    public final double appOpsConfig;

    @SerializedName("auto_start_config")
    public final double autoStartConfig;

    @SerializedName("default_low_priority_config")
    public final DefaultSampleRateConfig defaultLowPriorityConfig;

    @SerializedName("enable_monitor")
    public final boolean enableMonitor;

    @SerializedName("exception_alog_config")
    public final double exceptionAlogConfig;

    @SerializedName("exception_config")
    public final double exceptionConfig;

    @SerializedName("local_apm_config")
    public final double localAPMConfig;

    @SerializedName("resource_medium_priority_configs")
    public final CustomSampleRateConfig resourceMediumPriorityConfigs;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableMonitor), Double.valueOf(this.appOpsConfig), Double.valueOf(this.autoStartConfig), Double.valueOf(this.exceptionConfig), Double.valueOf(this.exceptionAlogConfig), Double.valueOf(this.localAPMConfig), this.defaultLowPriorityConfig, this.resourceMediumPriorityConfigs, this.apiHighPriorityConfigs};
    }

    public final SampleRateConfigV2 copy(boolean z, double d, double d2, double d3, double d4, double d5, DefaultSampleRateConfig defaultSampleRateConfig, CustomSampleRateConfig customSampleRateConfig, CustomSampleRateConfig customSampleRateConfig2) {
        return new SampleRateConfigV2(z, d, d2, d3, d4, d5, defaultSampleRateConfig, customSampleRateConfig, customSampleRateConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SampleRateConfigV2) {
            return CheckNpe.checkEqual(((SampleRateConfigV2) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SampleRateConfigV2:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final CustomSampleRateConfig getApiHighPriorityConfigs() {
        return this.apiHighPriorityConfigs;
    }

    public final double getAppOpsConfig() {
        return this.appOpsConfig;
    }

    public final double getAutoStartConfig() {
        return this.autoStartConfig;
    }

    public final DefaultSampleRateConfig getDefaultLowPriorityConfig() {
        return this.defaultLowPriorityConfig;
    }

    public final boolean getEnableMonitor() {
        return this.enableMonitor;
    }

    public final double getExceptionAlogConfig() {
        return this.exceptionAlogConfig;
    }

    public final double getExceptionConfig() {
        return this.exceptionConfig;
    }

    public final double getLocalAPMConfig() {
        return this.localAPMConfig;
    }

    public final CustomSampleRateConfig getResourceMediumPriorityConfigs() {
        return this.resourceMediumPriorityConfigs;
    }

    public SampleRateConfigV2() {
        this(true, 1.0E-5d, 1.0E-4d, 0.1d, 0.1d, 0.001d, new DefaultSampleRateConfig(0.0d, 0.01d, 1.0d, 1.0d, 0.0d), new CustomSampleRateConfig(new JsonObject(), new JsonObject(), new JsonObject(), new JsonObject()), new CustomSampleRateConfig(new JsonObject(), new JsonObject(), new JsonObject(), new JsonObject()));
    }

    public SampleRateConfigV2(boolean z, double d, double d2, double d3, double d4, double d5, DefaultSampleRateConfig defaultSampleRateConfig, CustomSampleRateConfig customSampleRateConfig, CustomSampleRateConfig customSampleRateConfig2) {
        this.enableMonitor = z;
        this.appOpsConfig = d;
        this.autoStartConfig = d2;
        this.exceptionConfig = d3;
        this.exceptionAlogConfig = d4;
        this.localAPMConfig = d5;
        this.defaultLowPriorityConfig = defaultSampleRateConfig;
        this.resourceMediumPriorityConfigs = customSampleRateConfig;
        this.apiHighPriorityConfigs = customSampleRateConfig2;
    }
}
