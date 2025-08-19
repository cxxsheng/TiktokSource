package com.bytedance.locallife.tempo2.widget;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoUnit {
    public final double LIZ;
    public final Unit LIZIZ;

    public enum Unit {
        NONE,
        PERCENTAGE,
        PX,
        PPX,
        VW
    }

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TempoUnit) {
            return CheckNpe.checkEqual(((TempoUnit) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoUnit:%s,%s", LIZ());
    }

    public TempoUnit(double d, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.LIZ = d;
        this.LIZIZ = unit;
    }
}
