package com.relax.relaxframework;

/* loaded from: classes2.dex */
public final class RefreshViewEventMoveDetail {
    public boolean isDragging;
    public double offsetPercent;

    public final double getOffsetPercent() {
        return this.offsetPercent;
    }

    public final boolean isDragging() {
        return this.isDragging;
    }

    public final void setDragging(boolean z) {
        this.isDragging = z;
    }

    public final void setOffsetPercent(double d) {
        this.offsetPercent = d;
    }

    public RefreshViewEventMoveDetail(boolean z, double d) {
        this.isDragging = z;
        this.offsetPercent = d;
    }
}
