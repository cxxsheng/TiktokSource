package com.ss.android.ugc.aweme.live.alphaplayer.model;

import android.graphics.Bitmap;

/* loaded from: classes27.dex */
public class MaskSrc {
    public Bitmap bitmap;
    public boolean fixSpecialSymbolHeight;
    public int height;
    public boolean isBold;
    public MaskCustomDrawCallback maskDrawCallback;
    public String name;
    public String text;
    public String textColor;
    public int textSize;
    public int type;
    public boolean useBitmapSize = true;
    public int width;

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public int getHeight() {
        return this.height;
    }

    public MaskCustomDrawCallback getMaskDrawCallback() {
        return this.maskDrawCallback;
    }

    public String getName() {
        return this.name;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public int getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isBold() {
        return this.isBold;
    }

    public boolean isFixSpecialSymbolHeight() {
        return this.fixSpecialSymbolHeight;
    }

    public boolean isUseBitmapSize() {
        return this.useBitmapSize;
    }

    public MaskSrc setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
        return this;
    }

    public MaskSrc setBold(boolean z) {
        this.isBold = z;
        return this;
    }

    public MaskSrc setFixSpecialSymbolHeight(boolean z) {
        this.fixSpecialSymbolHeight = z;
        return this;
    }

    public MaskSrc setHeight(int i) {
        this.height = i;
        return this;
    }

    public MaskSrc setMaskDrawCallback(MaskCustomDrawCallback maskCustomDrawCallback) {
        this.maskDrawCallback = maskCustomDrawCallback;
        return this;
    }

    public MaskSrc setName(String str) {
        this.name = str;
        return this;
    }

    public MaskSrc setText(String str) {
        this.text = str;
        return this;
    }

    public MaskSrc setTextColor(String str) {
        this.textColor = str;
        return this;
    }

    public MaskSrc setTextSize(int i) {
        this.textSize = i;
        return this;
    }

    public MaskSrc setType(int i) {
        this.type = i;
        return this;
    }

    public MaskSrc setUseBitmapSize(boolean z) {
        this.useBitmapSize = z;
        return this;
    }

    public MaskSrc setWidth(int i) {
        this.width = i;
        return this;
    }
}
