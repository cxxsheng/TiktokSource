package com.bytedance.im.core.model.metrics;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class DbMetricStatics {
    public volatile int LIZ;
    public volatile int LIZIZ;
    public volatile int LIZJ;
    public volatile int LIZLLL;
    public volatile int LJ;
    public volatile long LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DbMetricStatics) {
            return CheckNpe.checkEqual(((DbMetricStatics) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DbMetricStatics:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public DbMetricStatics() {
        this(0, 0, 0, 0, 0, 0L);
    }

    public DbMetricStatics(int i, int i2, int i3, int i4, int i5, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = j;
    }
}
