package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes24.dex */
public final class Clip implements Serializable {

    @SerializedName("scale_x")
    public final double scale_x;

    @SerializedName("scale_y")
    public final double scale_y;

    @SerializedName("transform_x")
    public final double transform_x;

    @SerializedName("transform_y")
    public final double transform_y;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.scale_x), Double.valueOf(this.scale_y), Double.valueOf(this.transform_x), Double.valueOf(this.transform_y)};
    }

    public final Clip copy(double d, double d2, double d3, double d4) {
        return new Clip(d, d2, d3, d4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Clip) {
            return CheckNpe.checkEqual(((Clip) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Clip:%s,%s,%s,%s", getObjects());
    }

    public final double getScale_x() {
        return this.scale_x;
    }

    public final double getScale_y() {
        return this.scale_y;
    }

    public final double getTransform_x() {
        return this.transform_x;
    }

    public final double getTransform_y() {
        return this.transform_y;
    }

    public Clip(double d, double d2, double d3, double d4) {
        this.scale_x = d;
        this.scale_y = d2;
        this.transform_x = d3;
        this.transform_y = d4;
    }
}
