package com.relax.relaxframework;

/* loaded from: classes13.dex */
public final class FoldViewOffsetEventDetail {
    public int height;
    public int offset;

    public final int getHeight() {
        return this.height;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }

    public FoldViewOffsetEventDetail(int i, int i2) {
        this.offset = i;
        this.height = i2;
    }
}
