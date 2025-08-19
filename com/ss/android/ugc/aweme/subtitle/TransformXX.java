package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TransformXX implements Serializable {

    @SerializedName("x")
    public final int x;

    @SerializedName("y")
    public final int y;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.x), Integer.valueOf(this.y)};
    }

    public final TransformXX copy(int i, int i2) {
        return new TransformXX(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TransformXX) {
            return CheckNpe.checkEqual(((TransformXX) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TransformXX:%s,%s", getObjects());
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public TransformXX(int i, int i2) {
        this.x = i;
        this.y = i2;
    }
}
