package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class RegionSpaceLiveRatioOptConfig {

    @SerializedName("always_open")
    public boolean alwaysOpen;

    @SerializedName("lower_ratio")
    public int lowerRatio;

    @SerializedName("memory_percent_lower_bound")
    public float memoryPercentLowerBound;

    @SerializedName("memory_percent_upper_bound")
    public float memoryPercentUpperBound;

    @SerializedName("ratio")
    public int ratio;

    @SerializedName("upper_ratio")
    public int upperRatio;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.ratio), Boolean.valueOf(this.alwaysOpen), Float.valueOf(this.memoryPercentUpperBound), Integer.valueOf(this.upperRatio), Float.valueOf(this.memoryPercentLowerBound), Integer.valueOf(this.lowerRatio)};
    }

    public final RegionSpaceLiveRatioOptConfig copy(int i, boolean z, float f, int i2, float f2, int i3) {
        return new RegionSpaceLiveRatioOptConfig(i, z, f, i2, f2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RegionSpaceLiveRatioOptConfig) {
            return CheckNpe.checkEqual(((RegionSpaceLiveRatioOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RegionSpaceLiveRatioOptConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAlwaysOpen() {
        return this.alwaysOpen;
    }

    public final int getLowerRatio() {
        return this.lowerRatio;
    }

    public final float getMemoryPercentLowerBound() {
        return this.memoryPercentLowerBound;
    }

    public final float getMemoryPercentUpperBound() {
        return this.memoryPercentUpperBound;
    }

    public final int getRatio() {
        return this.ratio;
    }

    public final int getUpperRatio() {
        return this.upperRatio;
    }

    public RegionSpaceLiveRatioOptConfig() {
        this(0, false, 0.0f, 0, 0.0f, 0);
    }

    public final void setAlwaysOpen(boolean z) {
        this.alwaysOpen = z;
    }

    public final void setLowerRatio(int i) {
        this.lowerRatio = i;
    }

    public final void setMemoryPercentLowerBound(float f) {
        this.memoryPercentLowerBound = f;
    }

    public final void setMemoryPercentUpperBound(float f) {
        this.memoryPercentUpperBound = f;
    }

    public final void setRatio(int i) {
        this.ratio = i;
    }

    public final void setUpperRatio(int i) {
        this.upperRatio = i;
    }

    public RegionSpaceLiveRatioOptConfig(int i, boolean z, float f, int i2, float f2, int i3) {
        this.ratio = i;
        this.alwaysOpen = z;
        this.memoryPercentUpperBound = f;
        this.upperRatio = i2;
        this.memoryPercentLowerBound = f2;
        this.lowerRatio = i3;
    }
}
