package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Transform implements Serializable {

    @SerializedName("x")
    public final double x;

    @SerializedName("y")
    public final double y;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.x), Double.valueOf(this.y)};
    }

    public final Transform copy(double d, double d2) {
        return new Transform(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Transform) {
            return CheckNpe.checkEqual(((Transform) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Transform:%s,%s", getObjects());
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public Transform(double d, double d2) {
        this.x = d;
        this.y = d2;
    }
}
