package com.ss.android.vesdk.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class VEInfoStickerParams {
    public float alpha;
    public int layer;
    public float positionX;
    public float positionY;
    public float rotate;
    public float scaleX;
    public float scaleY;

    public float getAlpha() {
        return this.alpha;
    }

    public int getLayer() {
        return this.layer;
    }

    public float getPositionX() {
        return this.positionX;
    }

    public float getPositionY() {
        return this.positionY;
    }

    public float getRotate() {
        return this.rotate;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEInfoStickerParams{positionX=");
        sb.append(this.positionX);
        sb.append(", positionY=");
        sb.append(this.positionY);
        sb.append(", scaleX=");
        sb.append(this.scaleX);
        sb.append(", scaleY=");
        sb.append(this.scaleY);
        sb.append(", rotate=");
        sb.append(this.rotate);
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(", layer=");
        sb.append(this.layer);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAlpha(float f) {
        this.alpha = f;
    }

    public void setLayer(int i) {
        this.layer = i;
    }

    public void setPositionX(float f) {
        this.positionX = f;
    }

    public void setPositionY(float f) {
        this.positionY = f;
    }

    public void setRotate(float f) {
        this.rotate = f;
    }

    public void setScaleX(float f) {
        this.scaleX = f;
    }

    public void setScaleY(float f) {
        this.scaleY = f;
    }

    public VEInfoStickerParams(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        this.positionX = f;
        this.positionY = f2;
        this.scaleX = f3;
        this.scaleY = f4;
        this.rotate = f5;
        this.alpha = f6;
        this.layer = i;
    }
}
