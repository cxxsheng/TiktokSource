package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class DynamicIntervalConfig {

    @SerializedName("gamma")
    public final double gamma;

    @SerializedName("max_interval")
    public final float maxInterval;

    @SerializedName("std_threshold_max")
    public final float maxStdThreshold;

    @SerializedName("min_interval")
    public final float minInterval;

    @SerializedName("std_threshold_min")
    public final float minStdThreshold;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.minStdThreshold), Float.valueOf(this.maxStdThreshold), Float.valueOf(this.minInterval), Float.valueOf(this.maxInterval), Double.valueOf(this.gamma)};
    }

    public final DynamicIntervalConfig copy(float f, float f2, float f3, float f4, double d) {
        return new DynamicIntervalConfig(f, f2, f3, f4, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DynamicIntervalConfig) {
            return CheckNpe.checkEqual(((DynamicIntervalConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DynamicIntervalConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final double getGamma() {
        return this.gamma;
    }

    public final float getMaxInterval() {
        return this.maxInterval;
    }

    public final float getMaxStdThreshold() {
        return this.maxStdThreshold;
    }

    public final float getMinInterval() {
        return this.minInterval;
    }

    public final float getMinStdThreshold() {
        return this.minStdThreshold;
    }

    public DynamicIntervalConfig() {
        this(1.94f, 21.56f, 1.0f, 40.0f, 2.0d);
    }

    public DynamicIntervalConfig(float f, float f2, float f3, float f4, double d) {
        this.minStdThreshold = f;
        this.maxStdThreshold = f2;
        this.minInterval = f3;
        this.maxInterval = f4;
        this.gamma = d;
    }
}
