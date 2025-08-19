package com.bytedance.im.core.report;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class OneGetUserMsgMonitorInfo {
    public long LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public long LJI;
    public long LJII;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OneGetUserMsgMonitorInfo) {
            return CheckNpe.checkEqual(((OneGetUserMsgMonitorInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OneGetUserMsgMonitorInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public OneGetUserMsgMonitorInfo() {
        this(0L, false, 0L, 0, 0, 0, 0L, 0L);
    }

    public OneGetUserMsgMonitorInfo(long j, boolean z, long j2, int i, int i2, int i3, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = j3;
        this.LJII = j4;
    }
}
