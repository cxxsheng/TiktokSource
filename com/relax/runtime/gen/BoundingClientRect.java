package com.relax.runtime.gen;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BoundingClientRect {
    public double bottom;
    public double height;
    public double left;
    public double right;
    public double top;
    public double width;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.width), Double.valueOf(this.height), Double.valueOf(this.left), Double.valueOf(this.top), Double.valueOf(this.right), Double.valueOf(this.bottom)};
    }

    public final BoundingClientRect copy(double d, double d2, double d3, double d4, double d5, double d6) {
        return new BoundingClientRect(d, d2, d3, d4, d5, d6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BoundingClientRect) {
            return CheckNpe.checkEqual(((BoundingClientRect) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BoundingClientRect:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final double getBottom() {
        return this.bottom;
    }

    public final double getHeight() {
        return this.height;
    }

    public final double getLeft() {
        return this.left;
    }

    public final double getRight() {
        return this.right;
    }

    public final double getTop() {
        return this.top;
    }

    public final double getWidth() {
        return this.width;
    }

    public final void setBottom(double d) {
        this.bottom = d;
    }

    public final void setHeight(double d) {
        this.height = d;
    }

    public final void setLeft(double d) {
        this.left = d;
    }

    public final void setRight(double d) {
        this.right = d;
    }

    public final void setTop(double d) {
        this.top = d;
    }

    public final void setWidth(double d) {
        this.width = d;
    }

    public BoundingClientRect(double d, double d2, double d3, double d4, double d5, double d6) {
        this.width = d;
        this.height = d2;
        this.left = d3;
        this.top = d4;
        this.right = d5;
        this.bottom = d6;
    }
}
