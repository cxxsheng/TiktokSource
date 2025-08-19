package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class SpatialOrientation {

    @SerializedName("x")
    public float LIZ;

    @SerializedName("y")
    public float LIZIZ;

    @SerializedName("z")
    public float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpatialOrientation) {
            return CheckNpe.checkEqual(((SpatialOrientation) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SpatialOrientation:%s,%s,%s", LIZ());
    }

    public final float getX() {
        return this.LIZ;
    }

    public final float getY() {
        return this.LIZIZ;
    }

    public final float getZ() {
        return this.LIZJ;
    }

    public SpatialOrientation() {
        this(0.0f, 0.0f, 0.0f);
    }

    public SpatialOrientation(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
