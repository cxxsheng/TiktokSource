package com.bytedance.android.shopping.api.host;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class CertStatus {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CertStatus) {
            return CheckNpe.checkEqual(((CertStatus) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CertStatus:%s,%s,%s", LIZ());
    }

    public final int getCertStatus() {
        return this.LIZ;
    }

    public final int getManualStatus() {
        return this.LIZIZ;
    }

    public CertStatus() {
        this(0, 0, 0);
    }

    public CertStatus(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
