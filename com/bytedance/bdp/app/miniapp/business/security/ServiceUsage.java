package com.bytedance.bdp.app.miniapp.business.security;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class ServiceUsage {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ServiceUsage) {
            return CheckNpe.checkEqual(((ServiceUsage) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServiceUsage:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getDetectCount() {
        return this.LIZ;
    }

    public final long getDetectDuration() {
        return this.LJ;
    }

    public final int getSensitiveCount() {
        return this.LIZIZ;
    }

    public ServiceUsage() {
        this(0, 0, false, false, 0L);
    }

    public final void clear() {
        synchronized (this) {
            this.LIZ = 0;
            this.LIZIZ = 0;
            this.LIZJ = false;
            this.LIZLLL = false;
            this.LJ = 0L;
        }
    }

    public final ServiceUsage clone() {
        ServiceUsage serviceUsage;
        synchronized (this) {
            serviceUsage = new ServiceUsage(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
        }
        return serviceUsage;
    }

    public final int getTextFromValue() {
        int i;
        synchronized (this) {
            if (this.LIZLLL) {
                i = 2;
            } else {
                i = 0;
            }
            if (this.LIZJ) {
                i += 4;
            }
        }
        return i;
    }

    public final void increment(boolean z, boolean z2, boolean z3, long j) {
        synchronized (this) {
            this.LIZ++;
            if (z) {
                this.LIZIZ++;
                if (z2) {
                    this.LIZJ = true;
                }
                if (z3) {
                    this.LIZLLL = true;
                }
            }
            if (j > 0) {
                this.LJ += j;
            }
        }
    }

    public ServiceUsage(int i, int i2, boolean z, boolean z2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = j;
    }
}
