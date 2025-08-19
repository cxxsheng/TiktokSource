package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class IMFpsConfig implements Serializable {

    @SerializedName("frame_serious_lost_x_threshold")
    public int frameSeriousLostXThreshold = 14;

    @SerializedName("frame_serious_lost_x_count")
    public int frameSeriousLostXCount = 2;

    @SerializedName("frame_serious_lost_rate_threshold")
    public int frameSeriousLostRateThreshold = 14;

    @SerializedName("frame_serious_lost_rate")
    public double frameSeriousLostRate = 0.03d;

    public final double getFrameSeriousLostRate() {
        return this.frameSeriousLostRate;
    }

    public final int getFrameSeriousLostRateThreshold() {
        return this.frameSeriousLostRateThreshold;
    }

    public final int getFrameSeriousLostXCount() {
        return this.frameSeriousLostXCount;
    }

    public final int getFrameSeriousLostXThreshold() {
        return this.frameSeriousLostXThreshold;
    }

    public final void setFrameSeriousLostRate(double d) {
        this.frameSeriousLostRate = d;
    }

    public final void setFrameSeriousLostRateThreshold(int i) {
        this.frameSeriousLostRateThreshold = i;
    }

    public final void setFrameSeriousLostXCount(int i) {
        this.frameSeriousLostXCount = i;
    }

    public final void setFrameSeriousLostXThreshold(int i) {
        this.frameSeriousLostXThreshold = i;
    }
}
