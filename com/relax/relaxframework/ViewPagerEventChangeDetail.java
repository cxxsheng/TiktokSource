package com.relax.relaxframework;

/* loaded from: classes2.dex */
public final class ViewPagerEventChangeDetail {
    public int index;
    public boolean isDragged;

    public final int getIndex() {
        return this.index;
    }

    public final boolean isDragged() {
        return this.isDragged;
    }

    public final void setDragged(boolean z) {
        this.isDragged = z;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public ViewPagerEventChangeDetail(int i, boolean z) {
        this.index = i;
        this.isDragged = z;
    }
}
