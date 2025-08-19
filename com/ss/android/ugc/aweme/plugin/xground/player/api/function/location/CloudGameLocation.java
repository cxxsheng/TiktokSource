package com.ss.android.ugc.aweme.plugin.xground.player.api.function.location;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CloudGameLocation {
    public final double LIZ;
    public final double LIZIZ;
    public final long LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudGameLocation) {
            return CheckNpe.checkEqual(((CloudGameLocation) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudGameLocation:%s,%s,%s,%s", LIZ());
    }

    public final double getLatitude() {
        return this.LIZ;
    }

    public final double getLongitude() {
        return this.LIZIZ;
    }

    public final long getTime() {
        return this.LIZJ;
    }

    public CloudGameLocation() {
        this(0.0d, 0.0d, 0L, 0.0f);
    }

    public CloudGameLocation(double d, double d2, long j, float f) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = j;
        this.LIZLLL = f;
    }
}
