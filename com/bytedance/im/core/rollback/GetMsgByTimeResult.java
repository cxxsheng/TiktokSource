package com.bytedance.im.core.rollback;

import com.bytedance.im.core.model.Range;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetMsgByTimeResult {
    public boolean LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final Range LIZLLL;
    public int LJ;
    public Range LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetMsgByTimeResult) {
            return CheckNpe.checkEqual(((GetMsgByTimeResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetMsgByTimeResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public GetMsgByTimeResult() {
        this(true, 0, 0, new Range(Long.MAX_VALUE, Long.MIN_VALUE), 0, new Range(Long.MAX_VALUE, Long.MIN_VALUE));
    }

    public GetMsgByTimeResult(boolean z, int i, int i2, Range savedRang, int i3, Range localRang) {
        Intrinsics.checkNotNullParameter(savedRang, "savedRang");
        Intrinsics.checkNotNullParameter(localRang, "localRang");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = savedRang;
        this.LJ = i3;
        this.LJFF = localRang;
    }
}
