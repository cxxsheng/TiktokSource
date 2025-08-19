package com.bytedance.ies.cutsame.veadapter;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class DoubleValue {
    public final double value;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.value)};
    }

    public final DoubleValue copy(double d) {
        return new DoubleValue(d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DoubleValue) {
            return CheckNpe.checkEqual(((DoubleValue) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DoubleValue:%s", getObjects());
    }

    public final double getValue() {
        return this.value;
    }

    public DoubleValue(double d) {
        this.value = d;
    }
}
