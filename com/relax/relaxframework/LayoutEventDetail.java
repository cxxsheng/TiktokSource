package com.relax.relaxframework;

/* loaded from: classes16.dex */
public final class LayoutEventDetail {
    public double bottom;
    public double height;
    public double left;
    public double right;
    public double top;
    public double width;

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

    public LayoutEventDetail(double d, double d2, double d3, double d4, double d5, double d6) {
        this.top = d;
        this.bottom = d2;
        this.left = d3;
        this.right = d4;
        this.width = d5;
        this.height = d6;
    }
}
