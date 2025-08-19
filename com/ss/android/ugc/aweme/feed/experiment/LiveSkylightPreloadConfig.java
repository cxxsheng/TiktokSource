package com.ss.android.ugc.aweme.feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class LiveSkylightPreloadConfig {

    @SerializedName("delay_time")
    public long delayTime;

    @SerializedName("limit_end_time")
    public int limitEndTime;

    @SerializedName("limit_start_time")
    public int limitStartTime;

    @SerializedName("resume_predict_enable")
    public boolean resumePredictEnable;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.delayTime), Integer.valueOf(this.limitStartTime), Integer.valueOf(this.limitEndTime), Boolean.valueOf(this.resumePredictEnable)};
    }

    public final LiveSkylightPreloadConfig copy(long j, int i, int i2, boolean z) {
        return new LiveSkylightPreloadConfig(j, i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveSkylightPreloadConfig) {
            return CheckNpe.checkEqual(((LiveSkylightPreloadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveSkylightPreloadConfig:%s,%s,%s,%s", getObjects());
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

    public final boolean getResumePredictEnable() {
        return this.resumePredictEnable;
    }

    public LiveSkylightPreloadConfig() {
        this(300L, 1190, 1390, false);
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

    public final void setResumePredictEnable(boolean z) {
        this.resumePredictEnable = z;
    }

    public LiveSkylightPreloadConfig(long j, int i, int i2, boolean z) {
        this.delayTime = j;
        this.limitStartTime = i;
        this.limitEndTime = i2;
        this.resumePredictEnable = z;
    }
}
