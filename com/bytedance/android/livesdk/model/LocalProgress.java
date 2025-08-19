package com.bytedance.android.livesdk.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class LocalProgress {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalProgress) {
            return CheckNpe.checkEqual(((LocalProgress) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalProgress:%s,%s", LIZ());
    }

    public final long getDuration() {
        return this.LIZ;
    }

    public LocalProgress(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
