package com.ss.android.common.applog;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class Range {
    public final int e_hour;
    public final int e_min;
    public final long frequency;
    public final int s_hour;
    public final int s_min;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.s_hour), Integer.valueOf(this.s_min), Integer.valueOf(this.e_hour), Integer.valueOf(this.e_min), Long.valueOf(this.frequency)};
    }

    public final Range copy(int i, int i2, int i3, int i4, long j) {
        return new Range(i, i2, i3, i4, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Range) {
            return CheckNpe.checkEqual(((Range) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Range:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getE_hour() {
        return this.e_hour;
    }

    public final int getE_min() {
        return this.e_min;
    }

    public final long getFrequency() {
        return this.frequency;
    }

    public final int getS_hour() {
        return this.s_hour;
    }

    public final int getS_min() {
        return this.s_min;
    }

    public Range(int i, int i2, int i3, int i4, long j) {
        this.s_hour = i;
        this.s_min = i2;
        this.e_hour = i3;
        this.e_min = i4;
        this.frequency = j;
    }
}
