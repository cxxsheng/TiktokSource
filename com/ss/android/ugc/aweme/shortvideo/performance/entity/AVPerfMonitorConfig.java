package com.ss.android.ugc.aweme.shortvideo.performance.entity;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class AVPerfMonitorConfig implements Serializable {

    @SerializedName("av_perf_monitor_default_fps_duration")
    public final long defaultFpsDuration;

    @SerializedName("av_perf_monitor_default_duration")
    public final long defaultPerfDuration;

    @SerializedName("av_perf_monitor_perf_timing_duration")
    public final long perfTimingInterval;

    @SerializedName("av_perf_monitor_sample_rate")
    public final int sampleRate;

    @SerializedName("av_perf_monitor_valid_perf_duration")
    public final long validPerfDuration;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.sampleRate), Long.valueOf(this.defaultFpsDuration), Long.valueOf(this.defaultPerfDuration), Long.valueOf(this.validPerfDuration), Long.valueOf(this.perfTimingInterval)};
    }

    public final AVPerfMonitorConfig copy(int i, long j, long j2, long j3, long j4) {
        return new AVPerfMonitorConfig(i, j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AVPerfMonitorConfig) {
            return CheckNpe.checkEqual(((AVPerfMonitorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AVPerfMonitorConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final long getDefaultFpsDuration() {
        return this.defaultFpsDuration;
    }

    public final long getDefaultPerfDuration() {
        return this.defaultPerfDuration;
    }

    public final long getPerfTimingInterval() {
        return this.perfTimingInterval;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final long getValidPerfDuration() {
        return this.validPerfDuration;
    }

    public AVPerfMonitorConfig() {
        this(100, 600L, 600L, PageSessionHandleDelay.DEFAULT, 5000L);
    }

    public AVPerfMonitorConfig(int i, long j, long j2, long j3, long j4) {
        this.sampleRate = i;
        this.defaultFpsDuration = j;
        this.defaultPerfDuration = j2;
        this.validPerfDuration = j3;
        this.perfTimingInterval = j4;
    }
}
