package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public final class FansOwnerFloatbarFreqConfig {

    @SerializedName("day_freq")
    public final int dayFreq = 3;

    @SerializedName("five_day_freq")
    public final int fiveDayFreq = 9;

    @SerializedName("reduce_count")
    public final int reduceCount = 3;

    public final int getDayFreq() {
        return this.dayFreq;
    }

    public final int getFiveDayFreq() {
        return this.fiveDayFreq;
    }

    public final int getReduceCount() {
        return this.reduceCount;
    }
}
