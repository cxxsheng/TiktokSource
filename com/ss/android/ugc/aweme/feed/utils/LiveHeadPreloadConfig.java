package com.ss.android.ugc.aweme.feed.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class LiveHeadPreloadConfig {

    @SerializedName("ad_predict_enable")
    public boolean adPredictEnable;

    @SerializedName("delay_time")
    public long delayTime;

    @SerializedName("limit_end_time")
    public int limitEndTime;

    @SerializedName("limit_start_time")
    public int limitStartTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.delayTime), Integer.valueOf(this.limitStartTime), Integer.valueOf(this.limitEndTime), Boolean.valueOf(this.adPredictEnable)};
    }

    public final LiveHeadPreloadConfig copy(long j, int i, int i2, boolean z) {
        return new LiveHeadPreloadConfig(j, i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveHeadPreloadConfig) {
            return CheckNpe.checkEqual(((LiveHeadPreloadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveHeadPreloadConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getAdPredictEnable() {
        return this.adPredictEnable;
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final int getLimitEndTime() {
        return this.limitEndTime;
    }

    public final int getLimitStartTime() {
        return this.limitStartTime;
    }

    public LiveHeadPreloadConfig() {
        this(300L, 1190, 1390, false);
    }

    public final void setAdPredictEnable(boolean z) {
        this.adPredictEnable = z;
    }

    public final void setDelayTime(long j) {
        this.delayTime = j;
    }

    public final void setLimitEndTime(int i) {
        this.limitEndTime = i;
    }

    public final void setLimitStartTime(int i) {
        this.limitStartTime = i;
    }

    public LiveHeadPreloadConfig(long j, int i, int i2, boolean z) {
        this.delayTime = j;
        this.limitStartTime = i;
        this.limitEndTime = i2;
        this.adPredictEnable = z;
    }
}
