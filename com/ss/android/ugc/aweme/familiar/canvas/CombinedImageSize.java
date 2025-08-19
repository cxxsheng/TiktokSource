package com.ss.android.ugc.aweme.familiar.canvas;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CombinedImageSize implements Serializable {
    public final double x;
    public final double y;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.x), Double.valueOf(this.y)};
    }

    public final CombinedImageSize copy(double d, double d2) {
        return new CombinedImageSize(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CombinedImageSize) {
            return CheckNpe.checkEqual(((CombinedImageSize) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CombinedImageSize:%s,%s", LIZ());
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public CombinedImageSize(double d, double d2) {
        this.x = d;
        this.y = d2;
    }
}
