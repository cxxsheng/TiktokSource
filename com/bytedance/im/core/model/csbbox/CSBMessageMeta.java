package com.bytedance.im.core.model.csbbox;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CSBMessageMeta {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CSBMessageMeta) {
            return CheckNpe.checkEqual(((CSBMessageMeta) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CSBMessageMeta:%s,%s,%s", LIZ());
    }

    public CSBMessageMeta(long j, long j2, String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = hint;
    }
}
