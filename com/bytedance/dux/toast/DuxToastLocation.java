package com.bytedance.dux.toast;

/* loaded from: classes46.dex */
public abstract class DuxToastLocation {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final int getGravity() {
        return this.LIZ;
    }

    public final int getX() {
        return this.LIZIZ;
    }

    public final int getY() {
        return this.LIZJ;
    }

    public DuxToastLocation(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
