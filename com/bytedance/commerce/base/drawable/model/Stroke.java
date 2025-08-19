package com.bytedance.commerce.base.drawable.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class Stroke {
    public int color;
    public float dashGap;
    public float dashWidth;
    public int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.color), Float.valueOf(this.dashWidth), Float.valueOf(this.dashGap)};
    }

    public final Stroke copy(int i, int i2, float f, float f2) {
        return new Stroke(i, i2, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Stroke) {
            return CheckNpe.checkEqual(((Stroke) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Stroke:%s,%s,%s,%s", getObjects());
    }

    public final int getColor() {
        return this.color;
    }

    public final float getDashGap() {
        return this.dashGap;
    }

    public final float getDashWidth() {
        return this.dashWidth;
    }

    public final int getWidth() {
        return this.width;
    }

    public Stroke() {
        this(-1, -1, 0.0f, 0.0f);
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setDashGap(float f) {
        this.dashGap = f;
    }

    public final void setDashWidth(float f) {
        this.dashWidth = f;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public Stroke(int i, int i2, float f, float f2) {
        this.width = i;
        this.color = i2;
        this.dashWidth = f;
        this.dashGap = f2;
    }
}
