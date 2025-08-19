package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class VSUserGuideControllerData {

    @SerializedName("last_show_time")
    public long mLastShowTime;

    @SerializedName("show_times")
    public int mTimes;

    public final long getMLastShowTime() {
        return this.mLastShowTime;
    }

    public final int getMTimes() {
        return this.mTimes;
    }

    public final void setMLastShowTime(long j) {
        this.mLastShowTime = j;
    }

    public final void setMTimes(int i) {
        this.mTimes = i;
    }
}
