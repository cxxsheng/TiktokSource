package com.ss.android.ugc.aweme.shortvideo.performance.entity;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class AVPerfMonitorSwitch implements Serializable {

    @SerializedName("av_perf_enable_cpu_monitor")
    public final boolean enableCPUPerf;

    @SerializedName("av_perf_enable_fps_monitor")
    public final boolean enableFpsPerf;

    @SerializedName("av_perf_enable_gpu_monitor")
    public final boolean enableGPUPerf;

    @SerializedName("av_perf_enable_mem_monitor")
    public final boolean enableMEMPerf;

    @SerializedName("av_perf_enable_power_monitor")
    public final boolean enablePowerPerf;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableCPUPerf), Boolean.valueOf(this.enableGPUPerf), Boolean.valueOf(this.enableMEMPerf), Boolean.valueOf(this.enablePowerPerf), Boolean.valueOf(this.enableFpsPerf)};
    }

    public final AVPerfMonitorSwitch copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new AVPerfMonitorSwitch(z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AVPerfMonitorSwitch) {
            return CheckNpe.checkEqual(((AVPerfMonitorSwitch) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AVPerfMonitorSwitch:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableCPUPerf() {
        return this.enableCPUPerf;
    }

    public final boolean getEnableFpsPerf() {
        return this.enableFpsPerf;
    }

    public final boolean getEnableGPUPerf() {
        return this.enableGPUPerf;
    }

    public final boolean getEnableMEMPerf() {
        return this.enableMEMPerf;
    }

    public final boolean getEnablePowerPerf() {
        return this.enablePowerPerf;
    }

    public AVPerfMonitorSwitch() {
        this(true, true, true, true, true);
    }

    public AVPerfMonitorSwitch(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.enableCPUPerf = z;
        this.enableGPUPerf = z2;
        this.enableMEMPerf = z3;
        this.enablePowerPerf = z4;
        this.enableFpsPerf = z5;
    }
}
