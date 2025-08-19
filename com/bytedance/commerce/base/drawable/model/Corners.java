package com.bytedance.commerce.base.drawable.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.FloatCompanionObject;

/* loaded from: classes32.dex */
public final class Corners {
    public float bottomLeft;
    public float bottomRight;
    public float radius;
    public float topLeft;
    public float topRight;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.radius), Float.valueOf(this.topLeft), Float.valueOf(this.topRight), Float.valueOf(this.bottomLeft), Float.valueOf(this.bottomRight)};
    }

    public final Corners copy(float f, float f2, float f3, float f4, float f5) {
        return new Corners(f, f2, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Corners) {
            return CheckNpe.checkEqual(((Corners) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Corners:%s,%s,%s,%s,%s", getObjects());
    }

    public final float getBottomLeft() {
        return this.bottomLeft;
    }

    public final float getBottomRight() {
        return this.bottomRight;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getTopLeft() {
        return this.topLeft;
    }

    public final float getTopRight() {
        return this.topRight;
    }

    public Corners() {
        this(0.0f, FloatCompanionObject.INSTANCE.getNaN(), FloatCompanionObject.INSTANCE.getNaN(), FloatCompanionObject.INSTANCE.getNaN(), FloatCompanionObject.INSTANCE.getNaN());
    }

    public final void setBottomLeft(float f) {
        this.bottomLeft = f;
    }

    public final void setBottomRight(float f) {
        this.bottomRight = f;
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setTopLeft(float f) {
        this.topLeft = f;
    }

    public final void setTopRight(float f) {
        this.topRight = f;
    }

    public final float orRadius(float f) {
        Float fValueOf = Float.valueOf(f);
        if (fValueOf.floatValue() >= 0) {
            return fValueOf.floatValue();
        }
        return this.radius;
    }

    public Corners(float f, float f2, float f3, float f4, float f5) {
        this.radius = f;
        this.topLeft = f2;
        this.topRight = f3;
        this.bottomLeft = f4;
        this.bottomRight = f5;
    }
}
