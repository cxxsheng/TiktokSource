package com.ss.texturerender.effect;

/* loaded from: classes50.dex */
public class PicoTextureObj {
    public int mHeight;
    public int mUnityTexId;
    public int mUseFor;
    public int mWidth;

    public int getHeight() {
        return this.mHeight;
    }

    public int getUnityTexId() {
        return this.mUnityTexId;
    }

    public int getUseFor() {
        return this.mUseFor;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setUnityTexId(int i) {
        this.mUnityTexId = i;
    }

    public void setUseFor(int i) {
        this.mUseFor = i;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public PicoTextureObj(int i, int i2, int i3, int i4) {
        this.mUnityTexId = i;
        this.mWidth = i2;
        this.mHeight = i3;
        this.mUseFor = i4;
    }
}
