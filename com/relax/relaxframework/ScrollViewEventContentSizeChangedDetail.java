package com.relax.relaxframework;

/* loaded from: classes2.dex */
public final class ScrollViewEventContentSizeChangedDetail {
    public double scrollHeight;
    public double scrollWidth;

    public final double getScrollHeight() {
        return this.scrollHeight;
    }

    public final double getScrollWidth() {
        return this.scrollWidth;
    }

    public final void setScrollHeight(double d) {
        this.scrollHeight = d;
    }

    public final void setScrollWidth(double d) {
        this.scrollWidth = d;
    }

    public ScrollViewEventContentSizeChangedDetail(double d, double d2) {
        this.scrollHeight = d;
        this.scrollWidth = d2;
    }
}
