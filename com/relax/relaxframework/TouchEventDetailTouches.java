package com.relax.relaxframework;

/* loaded from: classes.dex */
public final class TouchEventDetailTouches {
    public double clientX;
    public double clientY;
    public int identifier;
    public double pageX;
    public double pageY;
    public double x;
    public double y;

    public final double getClientX() {
        return this.clientX;
    }

    public final double getClientY() {
        return this.clientY;
    }

    public final int getIdentifier() {
        return this.identifier;
    }

    public final double getPageX() {
        return this.pageX;
    }

    public final double getPageY() {
        return this.pageY;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final void setClientX(double d) {
        this.clientX = d;
    }

    public final void setClientY(double d) {
        this.clientY = d;
    }

    public final void setIdentifier(int i) {
        this.identifier = i;
    }

    public final void setPageX(double d) {
        this.pageX = d;
    }

    public final void setPageY(double d) {
        this.pageY = d;
    }

    public final void setX(double d) {
        this.x = d;
    }

    public final void setY(double d) {
        this.y = d;
    }

    public TouchEventDetailTouches(int i, double d, double d2, double d3, double d4, double d5, double d6) {
        this.identifier = i;
        this.x = d;
        this.y = d2;
        this.clientX = d3;
        this.clientY = d4;
        this.pageX = d5;
        this.pageY = d6;
    }
}
