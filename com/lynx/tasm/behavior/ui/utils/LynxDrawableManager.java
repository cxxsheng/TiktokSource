package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.LayerDrawable;

/* loaded from: classes46.dex */
public abstract class LynxDrawableManager<T extends LayerDrawable<?>> {
    public final LynxContext mContext;
    public Drawable.Callback mDrawableCallback;
    public float mFontSize;
    public T mLayerDrawable;

    public abstract T createLayerDrawable();

    public T getDrawable() {
        return this.mLayerDrawable;
    }

    public float getFontSize() {
        return this.mFontSize;
    }

    public void onAttach() {
        T t2 = this.mLayerDrawable;
        if (t2 == null) {
            return;
        }
        t2.onAttach();
    }

    public void onDetach() {
        T t2 = this.mLayerDrawable;
        if (t2 == null) {
            return;
        }
        t2.onDetach();
    }

    public T getOrCreateViewLayer() {
        if (this.mLayerDrawable == null) {
            T t2 = (T) createLayerDrawable();
            this.mLayerDrawable = t2;
            t2.setCallback(this.mDrawableCallback);
        }
        return this.mLayerDrawable;
    }

    public void setDrawableCallback(Drawable.Callback callback) {
        this.mDrawableCallback = callback;
    }

    public void setFontSize(float f) {
        this.mFontSize = f;
    }

    public LynxDrawableManager(LynxContext lynxContext) {
        this.mContext = lynxContext;
    }

    public void setBitmapConfig(Bitmap.Config config) {
        getOrCreateViewLayer().setBitmapConfig(config);
    }

    public void setEnableBitmapGradient(boolean z) {
        getOrCreateViewLayer().setEnableBitmapGradient(z);
    }

    public void setLayerClip(ReadableArray readableArray) {
        getOrCreateViewLayer().setLayerClip(readableArray);
    }

    public void setLayerOrigin(ReadableArray readableArray) {
        getOrCreateViewLayer().setLayerOrigin(readableArray);
    }

    public void setLayerPosition(ReadableArray readableArray) {
        getOrCreateViewLayer().setLayerPosition(readableArray);
    }

    public void setLayerRepeat(ReadableArray readableArray) {
        getOrCreateViewLayer().setLayerRepeat(readableArray);
    }

    public void setLayerSize(ReadableArray readableArray) {
        getOrCreateViewLayer().setLayerSize(readableArray);
    }

    public void setBorderWidth(int i, float f) {
        getOrCreateViewLayer().setBorderWidth(i, f);
    }

    public void setLayerImage(ReadableArray readableArray, LynxBaseUI lynxBaseUI) {
        getOrCreateViewLayer().setLayerImage(readableArray, lynxBaseUI);
    }

    public void updatePaddingWidths(float f, float f2, float f3, float f4) {
        T t2 = this.mLayerDrawable;
        if (t2 != null) {
            t2.setPaddingWidth(f, f2, f3, f4);
        }
    }
}
