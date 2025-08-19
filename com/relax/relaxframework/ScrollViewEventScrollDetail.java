package com.relax.relaxframework;

/* loaded from: classes16.dex */
public final class ScrollViewEventScrollDetail {
    public double deltaX;
    public double deltaY;
    public double scrollHeight;
    public double scrollLeft;
    public double scrollTop;
    public double scrollWidth;

    public final double getDeltaX() {
        return this.deltaX;
    }

    public final double getDeltaY() {
        return this.deltaY;
    }

    public final double getScrollHeight() {
        return this.scrollHeight;
    }

    public final double getScrollLeft() {
        return this.scrollLeft;
    }

    public final double getScrollTop() {
        return this.scrollTop;
    }

    public final double getScrollWidth() {
        return this.scrollWidth;
    }

    public final void setDeltaX(double d) {
        this.deltaX = d;
    }

    public final void setDeltaY(double d) {
        this.deltaY = d;
    }

    public final void setScrollHeight(double d) {
        this.scrollHeight = d;
    }

    public final void setScrollLeft(double d) {
        this.scrollLeft = d;
    }

    public final void setScrollTop(double d) {
        this.scrollTop = d;
    }

    public final void setScrollWidth(double d) {
        this.scrollWidth = d;
    }

    public ScrollViewEventScrollDetail(double d, double d2, double d3, double d4, double d5, double d6) {
        this.deltaX = d;
        this.deltaY = d2;
        this.scrollLeft = d3;
        this.scrollTop = d4;
        this.scrollHeight = d5;
        this.scrollWidth = d6;
    }
}
