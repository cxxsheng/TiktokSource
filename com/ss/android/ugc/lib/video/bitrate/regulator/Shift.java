package com.ss.android.ugc.lib.video.bitrate.regulator;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class Shift implements Comparable<Shift>, Serializable {
    public static final long serialVersionUID = 7003130400674500845L;
    public final double mDownThreshold;
    public final double mRate;
    public final double mUpThreshold;

    public double getMedianThreshold() {
        return (this.mDownThreshold + this.mUpThreshold) / 2.0d;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.mRate);
        int i = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.mDownThreshold);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.mUpThreshold);
        return (i2 * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Shift{mRate=");
        sb.append(this.mRate);
        sb.append(", mDownThreshold=");
        sb.append(this.mDownThreshold);
        sb.append(", mUpThreshold=");
        sb.append(this.mUpThreshold);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public int compareTo(Shift shift) {
        return Double.compare(this.mRate, shift.mRate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shift)) {
            return false;
        }
        Shift shift = (Shift) obj;
        if (Double.compare(shift.mRate, this.mRate) == 0 && Double.compare(shift.mDownThreshold, this.mDownThreshold) == 0 && Double.compare(shift.mUpThreshold, this.mUpThreshold) == 0) {
            return true;
        }
        return false;
    }

    public Shift(double d, double d2, double d3) {
        this.mRate = d;
        this.mDownThreshold = d2;
        this.mUpThreshold = d3;
    }
}
