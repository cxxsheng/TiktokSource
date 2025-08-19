package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class PythiaFrescoMemoryCleanOpt {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("instant_value")
    public double instantValue;

    @SerializedName("interval")
    public int interval = 600;

    public final boolean getEnable() {
        return this.enable;
    }

    public final double getInstantValue() {
        return this.instantValue;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setInstantValue(double d) {
        this.instantValue = d;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }
}
