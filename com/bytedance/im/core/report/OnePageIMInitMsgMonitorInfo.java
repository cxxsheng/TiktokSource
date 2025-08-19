package com.bytedance.im.core.report;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class OnePageIMInitMsgMonitorInfo {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnePageIMInitMsgMonitorInfo) {
            return CheckNpe.checkEqual(((OnePageIMInitMsgMonitorInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnePageIMInitMsgMonitorInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public OnePageIMInitMsgMonitorInfo() {
        this(0L, 0L, 0, 0L, 0L, 0L, 0);
    }

    public OnePageIMInitMsgMonitorInfo(long j, long j2, int i, long j3, long j4, long j5, int i2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = j5;
        this.LJI = i2;
    }
}
