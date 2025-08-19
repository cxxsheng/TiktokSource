package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes30.dex */
public final class EffectAMGDiskCacheConfigModel {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("timeout_in_day")
    public int timeoutInDay = 7;

    @SerializedName("max_size_kb")
    public int maxSizeKB = 3000;

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getMaxSizeKB() {
        return this.maxSizeKB;
    }

    public final int getTimeoutInDay() {
        return this.timeoutInDay;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setMaxSizeKB(int i) {
        this.maxSizeKB = i;
    }

    public final void setTimeoutInDay(int i) {
        this.timeoutInDay = i;
    }
}
