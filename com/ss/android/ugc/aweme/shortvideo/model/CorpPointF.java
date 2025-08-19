package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CorpPointF implements Serializable {

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.x), Float.valueOf(this.y)};
    }

    public final CorpPointF copy(float f, float f2) {
        return new CorpPointF(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CorpPointF) {
            return CheckNpe.checkEqual(((CorpPointF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CorpPointF:%s,%s", LIZ());
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public CorpPointF() {
        this(0.0f, 0.0f);
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public CorpPointF(float f, float f2) {
        this.x = f;
        this.y = f2;
    }
}
