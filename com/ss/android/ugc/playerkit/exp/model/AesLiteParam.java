package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class AesLiteParam {

    @SerializedName("bright_value")
    public final float bright;

    @SerializedName("contrast_val")
    public final float contrast;

    @SerializedName("mid_point")
    public final float midPoint;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.bright), Float.valueOf(this.contrast), Float.valueOf(this.midPoint)};
    }

    public final AesLiteParam copy(float f, float f2, float f3) {
        return new AesLiteParam(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AesLiteParam) {
            return CheckNpe.checkEqual(((AesLiteParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AesLiteParam:%s,%s,%s", getObjects());
    }

    public final float getBright() {
        return this.bright;
    }

    public final float getContrast() {
        return this.contrast;
    }

    public final float getMidPoint() {
        return this.midPoint;
    }

    public AesLiteParam() {
        this(0.0f, 0.0f, 0.5f);
    }

    public AesLiteParam(float f, float f2, float f3) {
        this.bright = f;
        this.contrast = f2;
        this.midPoint = f3;
    }
}
