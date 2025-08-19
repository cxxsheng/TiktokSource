package com.ss.android.ugc.playerkit.model.meta;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class BrightInfo implements Serializable {
    public final double brightRatioMean;
    public final double brightnessMean;
    public final double diffOverexposureRatio;
    public final double overexposureRatioMean;
    public final double stdBrightness;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.brightnessMean), Double.valueOf(this.brightRatioMean), Double.valueOf(this.diffOverexposureRatio), Double.valueOf(this.overexposureRatioMean), Double.valueOf(this.stdBrightness)};
    }

    public final BrightInfo copy(double d, double d2, double d3, double d4, double d5) {
        return new BrightInfo(d, d2, d3, d4, d5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BrightInfo) {
            return CheckNpe.checkEqual(((BrightInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BrightInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public final double getBrightRatioMean() {
        return this.brightRatioMean;
    }

    public final double getBrightnessMean() {
        return this.brightnessMean;
    }

    public final double getDiffOverexposureRatio() {
        return this.diffOverexposureRatio;
    }

    public final double getOverexposureRatioMean() {
        return this.overexposureRatioMean;
    }

    public final double getStdBrightness() {
        return this.stdBrightness;
    }

    public final boolean isValid() {
        if (this.brightnessMean >= 0.0d && this.brightRatioMean >= 0.0d && this.diffOverexposureRatio >= 0.0d && this.overexposureRatioMean >= 0.0d && this.stdBrightness >= 0.0d) {
            return true;
        }
        return false;
    }

    public BrightInfo(double d, double d2, double d3, double d4, double d5) {
        this.brightnessMean = d;
        this.brightRatioMean = d2;
        this.diffOverexposureRatio = d3;
        this.overexposureRatioMean = d4;
        this.stdBrightness = d5;
    }
}
