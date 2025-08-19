package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class ScrollPosition {
    public final int scrollX;
    public final int scrollY;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.scrollX), Integer.valueOf(this.scrollY)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScrollPosition) {
            return CheckNpe.checkEqual(((ScrollPosition) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollPosition:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.scrollY;
    }

    public ScrollPosition(int i, int i2) {
        this.scrollX = i;
        this.scrollY = i2;
    }
}
