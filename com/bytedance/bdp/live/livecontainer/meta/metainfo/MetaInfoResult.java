package com.bytedance.bdp.live.livecontainer.meta.metainfo;

import X.C959180axV;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class MetaInfoResult {
    public final int LIZ;
    public final C959180axV LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MetaInfoResult) {
            return CheckNpe.checkEqual(((MetaInfoResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MetaInfoResult:%s,%s,%s", LIZ());
    }

    public MetaInfoResult(int i, C959180axV c959180axV, String str) {
        this.LIZ = i;
        this.LIZIZ = c959180axV;
        this.LIZJ = str;
    }
}
