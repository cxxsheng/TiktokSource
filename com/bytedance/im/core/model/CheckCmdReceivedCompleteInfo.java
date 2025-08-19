package com.bytedance.im.core.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CheckCmdReceivedCompleteInfo {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final List<Range> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckCmdReceivedCompleteInfo) {
            return CheckNpe.checkEqual(((CheckCmdReceivedCompleteInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckCmdReceivedCompleteInfo:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckCmdReceivedCompleteInfo(boolean z, long j, long j2, List<? extends Range> leakIndexList) {
        Intrinsics.checkNotNullParameter(leakIndexList, "leakIndexList");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = leakIndexList;
    }
}
