package com.bytedance.ttcjpaysdk.code.common.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class RouteAnimation {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RouteAnimation) {
            return CheckNpe.checkEqual(((RouteAnimation) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouteAnimation:%s,%s", LIZ());
    }

    public RouteAnimation(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
