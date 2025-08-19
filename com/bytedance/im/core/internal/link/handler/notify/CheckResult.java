package com.bytedance.im.core.internal.link.handler.notify;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CheckResult {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckResult) {
            return CheckNpe.checkEqual(((CheckResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckResult:%s,%s", LIZ());
    }

    public CheckResult(int i, String leakInfo) {
        Intrinsics.checkNotNullParameter(leakInfo, "leakInfo");
        this.LIZ = i;
        this.LIZIZ = leakInfo;
    }
}
