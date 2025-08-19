package com.bytedance.helios.api.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Deprecated;

/* loaded from: classes21.dex */
public class DefaultSampleRateConfig implements Serializable {

    @SerializedName("intercept_error")
    public final double interceptError;

    @SerializedName("local_sample_rate")
    public final double localSampleRate;

    @SerializedName("monitor_error")
    public final double monitorError;

    @SerializedName("monitor_normal")
    public final double monitorNormal;

    @SerializedName("normal_rate")
    public final double normalRate;

    @Deprecated(message = "国内不适用")
    public static /* synthetic */ void monitorNormal$annotations() {
    }

    public final double getInterceptError() {
        return this.interceptError;
    }

    public final double getLocalSampleRate() {
        return this.localSampleRate;
    }

    public final double getMonitorError() {
        return this.monitorError;
    }

    public final double getMonitorNormal() {
        return this.monitorNormal;
    }

    public final double getNormalRate() {
        return this.normalRate;
    }

    public DefaultSampleRateConfig() {
        this(0.0d, 0.01d, 1.0d, 1.0d, 0.0d);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultSampleRateConfig(monitorNormal=");
        sb.append(this.monitorNormal);
        sb.append(',');
        sb.append("monitorError=");
        sb.append(this.monitorError);
        sb.append(",interceptError=");
        sb.append(this.interceptError);
        sb.append(",localSampleRate=");
        sb.append(this.localSampleRate);
        sb.append(",normalRate=");
        sb.append(this.normalRate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public DefaultSampleRateConfig(double d, double d2, double d3, double d4, double d5) {
        this.monitorNormal = d;
        this.monitorError = d2;
        this.interceptError = d3;
        this.localSampleRate = d4;
        this.normalRate = d5;
    }
}
