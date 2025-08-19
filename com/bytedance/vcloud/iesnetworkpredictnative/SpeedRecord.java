package com.bytedance.vcloud.iesnetworkpredictnative;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class SpeedRecord implements Comparable<SpeedRecord> {
    public static boolean CHECK_DATA = true;
    public long mCostTime;
    public long mCurrentTime;
    public double mSpeed;
    public double mWeight;

    public long getCostTime() {
        return this.mCostTime;
    }

    public long getCurrentTime() {
        return this.mCurrentTime;
    }

    public double getSpeed() {
        return this.mSpeed;
    }

    public double getWeight() {
        return this.mWeight;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedRecord{mSpeed=");
        sb.append(this.mSpeed);
        sb.append(", mWeight=");
        sb.append(this.mWeight);
        sb.append(", mCostTime=");
        sb.append(this.mCostTime);
        sb.append(", currentTime=");
        sb.append(this.mCurrentTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCostTime(long j) {
        this.mCostTime = j;
    }

    public void setCurrentTime(long j) {
        this.mCurrentTime = j;
    }

    public void setSpeed(double d) {
        this.mSpeed = d;
    }

    public void setWeight(double d) {
        this.mWeight = d;
    }

    @Override // java.lang.Comparable
    public int compareTo(SpeedRecord speedRecord) {
        double d = this.mSpeed;
        double d2 = speedRecord.mSpeed;
        if (d == d2) {
            return 0;
        }
        if (d < d2) {
            return -1;
        }
        return 1;
    }

    public SpeedRecord(double d, double d2, long j, long j2) {
        this.mSpeed = d;
        this.mWeight = d2;
        this.mCostTime = j;
        this.mCurrentTime = j2;
        if (CHECK_DATA) {
            if (d >= 0.0d && d2 >= 0.0d) {
            } else {
                throw new IllegalArgumentException(toString());
            }
        }
    }
}
