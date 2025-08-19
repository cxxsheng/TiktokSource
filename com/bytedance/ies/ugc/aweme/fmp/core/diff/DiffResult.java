package com.bytedance.ies.ugc.aweme.fmp.core.diff;

import X.C1906810zbw;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DiffResult {
    public final int LIZ;
    public final int LIZIZ;
    public final List<C1906810zbw> LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DiffResult) {
            return CheckNpe.checkEqual(((DiffResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiffResult:%s,%s,%s,%s", LIZ());
    }

    public DiffResult(int i, int i2, List<C1906810zbw> diffResultItem, long j) {
        Intrinsics.checkNotNullParameter(diffResultItem, "diffResultItem");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = diffResultItem;
        this.LIZLLL = j;
    }
}
