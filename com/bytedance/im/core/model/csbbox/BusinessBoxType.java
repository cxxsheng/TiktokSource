package com.bytedance.im.core.model.csbbox;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class BusinessBoxType {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BusinessBoxType) {
            return CheckNpe.checkEqual(((BusinessBoxType) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessBoxType:%s,%s", LIZ());
    }

    public BusinessBoxType(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
