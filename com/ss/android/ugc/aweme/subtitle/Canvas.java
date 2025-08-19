package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Canvas implements Serializable {

    @SerializedName("height")
    public final int height;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.height), Integer.valueOf(this.width)};
    }

    public final Canvas copy(int i, int i2) {
        return new Canvas(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Canvas) {
            return CheckNpe.checkEqual(((Canvas) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Canvas:%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public Canvas(int i, int i2) {
        this.height = i;
        this.width = i2;
    }
}
