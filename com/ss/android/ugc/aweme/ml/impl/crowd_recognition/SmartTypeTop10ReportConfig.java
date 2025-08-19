package com.ss.android.ugc.aweme.ml.impl.crowd_recognition;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class SmartTypeTop10ReportConfig {

    @SerializedName("duration_threshold")
    public long durationThreshold;

    @SerializedName("enable")
    public boolean enable;

    public final long getDurationThreshold() {
        return this.durationThreshold;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public SmartTypeTop10ReportConfig() {
        this(false, 5000L);
    }

    public final void setDurationThreshold(long j) {
        this.durationThreshold = j;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public SmartTypeTop10ReportConfig(boolean z, long j) {
        this.enable = z;
        this.durationThreshold = j;
    }
}
