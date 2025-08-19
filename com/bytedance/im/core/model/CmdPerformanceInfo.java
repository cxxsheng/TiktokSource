package com.bytedance.im.core.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class CmdPerformanceInfo {
    public final int LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CmdPerformanceInfo) {
            return CheckNpe.checkEqual(((CmdPerformanceInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CmdPerformanceInfo:%s,%s", LIZ());
    }

    public CmdPerformanceInfo(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
