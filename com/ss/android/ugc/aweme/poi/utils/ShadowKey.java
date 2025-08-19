package com.ss.android.ugc.aweme.poi.utils;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ShadowKey {
    public final float dx;
    public final float dy;
    public final int fillColor;
    public final int height;
    public final boolean optimize;
    public final float paddingHorizontal;
    public final float paddingVertical;
    public final float radius;
    public final int shadowColor;
    public final float shadowRadius;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), Float.valueOf(this.radius), Float.valueOf(this.shadowRadius), Float.valueOf(this.dx), Float.valueOf(this.dy), Integer.valueOf(this.shadowColor), Integer.valueOf(this.fillColor), Float.valueOf(this.paddingHorizontal), Float.valueOf(this.paddingVertical), Boolean.valueOf(this.optimize)};
    }

    public final ShadowKey copy(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, float f5, float f6, boolean z) {
        return new ShadowKey(i, i2, f, f2, f3, f4, i3, i4, f5, f6, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShadowKey) {
            return CheckNpe.checkEqual(((ShadowKey) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShadowKey:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final float getDx() {
        return this.dx;
    }

    public final float getDy() {
        return this.dy;
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getOptimize() {
        return this.optimize;
    }

    public final float getPaddingHorizontal() {
        return this.paddingHorizontal;
    }

    public final float getPaddingVertical() {
        return this.paddingVertical;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final int getShadowColor() {
        return this.shadowColor;
    }

    public final float getShadowRadius() {
        return this.shadowRadius;
    }

    public final int getWidth() {
        return this.width;
    }

    public ShadowKey(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, float f5, float f6, boolean z) {
        this.width = i;
        this.height = i2;
        this.radius = f;
        this.shadowRadius = f2;
        this.dx = f3;
        this.dy = f4;
        this.shadowColor = i3;
        this.fillColor = i4;
        this.paddingHorizontal = f5;
        this.paddingVertical = f6;
        this.optimize = z;
    }
}
