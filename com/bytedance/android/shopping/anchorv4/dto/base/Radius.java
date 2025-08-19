package com.bytedance.android.shopping.anchorv4.dto.base;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class Radius implements Serializable {

    @SerializedName("bottom_left")
    public final int bottomLeft;

    @SerializedName("bottom_right")
    public final int bottomRight;

    @SerializedName("top_left")
    public final int topLeft;

    @SerializedName("top_right")
    public final int topRight;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.topLeft), Integer.valueOf(this.topRight), Integer.valueOf(this.bottomRight), Integer.valueOf(this.bottomLeft)};
    }

    public final Radius copy(int i, int i2, int i3, int i4) {
        return new Radius(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Radius) {
            return CheckNpe.checkEqual(((Radius) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Radius:%s,%s,%s,%s", LIZ());
    }

    public final int getBottomLeft() {
        return this.bottomLeft;
    }

    public final int getBottomRight() {
        return this.bottomRight;
    }

    public final int getTopLeft() {
        return this.topLeft;
    }

    public final int getTopRight() {
        return this.topRight;
    }

    public Radius() {
        this(0, 0, 0, 0);
    }

    public Radius(int i, int i2, int i3, int i4) {
        this.topLeft = i;
        this.topRight = i2;
        this.bottomRight = i3;
        this.bottomLeft = i4;
    }
}
