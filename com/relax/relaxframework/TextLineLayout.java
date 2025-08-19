package com.relax.relaxframework;

/* loaded from: classes50.dex */
public final class TextLineLayout {
    public int ellipsisCount;
    public int end;
    public int start;

    public final int getEllipsisCount() {
        return this.ellipsisCount;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public final void setEllipsisCount(int i) {
        this.ellipsisCount = i;
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public TextLineLayout(int i, int i2, int i3) {
        this.ellipsisCount = i;
        this.end = i2;
        this.start = i3;
    }
}
