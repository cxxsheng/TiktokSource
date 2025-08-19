package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class SpatialPosition {

    @SerializedName("x")
    public int LIZ;

    @SerializedName("y")
    public int LIZIZ;

    @SerializedName("z")
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpatialPosition) {
            return CheckNpe.checkEqual(((SpatialPosition) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SpatialPosition:%s,%s,%s", LIZ());
    }

    public final int getX() {
        return this.LIZ;
    }

    public final int getY() {
        return this.LIZIZ;
    }

    public final int getZ() {
        return this.LIZJ;
    }

    public SpatialPosition() {
        this(0, 0, 0);
    }

    public final void setX(int i) {
        this.LIZ = i;
    }

    public final void setZ(int i) {
        this.LIZJ = i;
    }

    public SpatialPosition(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
