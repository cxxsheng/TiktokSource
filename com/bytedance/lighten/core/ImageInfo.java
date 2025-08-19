package com.bytedance.lighten.core;

import java.util.Locale;

/* loaded from: classes20.dex */
public class ImageInfo {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public Object LIZLLL;

    public int getHeight() {
        return this.LIZIZ;
    }

    public int getWidth() {
        return this.LIZ;
    }

    public final String toString() {
        return String.format(Locale.US, "image width=%d, height=%d, imageOrigin=%d", Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ));
    }

    public ImageInfo(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    public ImageInfo(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
