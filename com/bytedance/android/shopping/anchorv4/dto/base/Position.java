package com.bytedance.android.shopping.anchorv4.dto.base;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Position implements Serializable {

    @SerializedName("x")
    public final double x;

    @SerializedName("y")
    public final double y;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.x), Double.valueOf(this.y)};
    }

    public final Position copy(double d, double d2) {
        return new Position(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Position) {
            return CheckNpe.checkEqual(((Position) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Position:%s,%s", LIZ());
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public Position() {
        this(0.0d, 0.0d);
    }

    public Position(double d, double d2) {
        this.x = d;
        this.y = d2;
    }
}
