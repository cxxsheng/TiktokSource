package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class SmartFeedReusingConfig {

    @SerializedName("weights")
    public Integer[] weights;

    @SerializedName("threshold")
    public int threshold = 50;

    @SerializedName("max_keep_count")
    public int maxKeepCount = 1;

    public final int getMaxKeepCount() {
        return this.maxKeepCount;
    }

    public final int getThreshold() {
        return this.threshold;
    }

    public final Integer[] getWeights() {
        return this.weights;
    }

    public final void setMaxKeepCount(int i) {
        this.maxKeepCount = i;
    }

    public final void setThreshold(int i) {
        this.threshold = i;
    }

    public final void setWeights(Integer[] numArr) {
        this.weights = numArr;
    }
}
