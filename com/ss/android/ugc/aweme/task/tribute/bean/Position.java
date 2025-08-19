package com.ss.android.ugc.aweme.task.tribute.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class Position {

    @SerializedName("bottom")
    public final int bottom;

    @SerializedName("left")
    public final int left;

    @SerializedName("right")
    public final int right;

    @SerializedName("top")
    public final int top;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.top), Integer.valueOf(this.bottom), Integer.valueOf(this.left), Integer.valueOf(this.right)};
    }

    public final Position copy(int i, int i2, int i3, int i4) {
        return new Position(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Position) {
            return CheckNpe.checkEqual(((Position) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Position:%s,%s,%s,%s", getObjects());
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

    public Position() {
        this(-1, -1, -1, -1);
    }

    public Position(int i, int i2, int i3, int i4) {
        this.top = i;
        this.bottom = i2;
        this.left = i3;
        this.right = i4;
    }
}
