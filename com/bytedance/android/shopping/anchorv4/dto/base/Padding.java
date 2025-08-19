package com.bytedance.android.shopping.anchorv4.dto.base;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class Padding implements Serializable {

    @SerializedName("bottom")
    public final int bottom;

    @SerializedName("left")
    public final int left;

    @SerializedName("right")
    public final int right;

    @SerializedName("top")
    public final int top;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.left), Integer.valueOf(this.top), Integer.valueOf(this.right), Integer.valueOf(this.bottom)};
    }

    public final Padding copy(int i, int i2, int i3, int i4) {
        return new Padding(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Padding) {
            return CheckNpe.checkEqual(((Padding) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Padding:%s,%s,%s,%s", LIZ());
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public Padding() {
        this(0, 0, 0, 0);
    }

    public Padding(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
    }
}
