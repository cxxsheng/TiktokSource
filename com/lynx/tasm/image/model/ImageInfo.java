package com.lynx.tasm.image.model;

/* loaded from: classes32.dex */
public class ImageInfo {
    public final int mHeight;
    public final boolean mIsAnim;
    public final int mWidth;

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isAnim() {
        return this.mIsAnim;
    }

    public ImageInfo(int i, int i2, boolean z) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mIsAnim = z;
    }
}
