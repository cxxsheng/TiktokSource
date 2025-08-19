package com.bytedance.im.core.report;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class MonitorInfo {
    public int LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MonitorInfo) {
            return CheckNpe.checkEqual(((MonitorInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public MonitorInfo() {
        this(0, 0, 0L, 0L, 0L, 0, 0);
    }

    public MonitorInfo(int i, int i2, long j, long j2, long j3, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
