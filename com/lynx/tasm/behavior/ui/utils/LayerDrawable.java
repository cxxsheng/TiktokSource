package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.background.LayerManager;
import com.lynx.tasm.utils.FloatUtils;
import java.util.Arrays;

/* loaded from: classes46.dex */
public abstract class LayerDrawable<T extends LayerManager> extends Drawable {
    public final Spacing mBorderWidth;
    public final LynxContext mContext;
    public float mCurFontSize;
    public T mLayerManager;
    public int mLayoutDirection;
    public final float[] mPaddingWidth;
    public final Rect mPaddingBox = new Rect();
    public final Rect mContentBox = new Rect();

    public abstract T createLayerManager();

    public boolean onResolvedLayoutDirectionChanged(int i) {
        return false;
    }

    public int getResolvedLayoutDirection() {
        return this.mLayoutDirection;
    }

    public void onAttach() {
        this.mLayerManager.onAttach();
    }

    public void onDetach() {
        this.mLayerManager.onDetach();
    }

    public RectF getDirectionAwareBorderInsets() {
        float f = this.mBorderWidth.get(1);
        float f2 = this.mBorderWidth.get(3);
        float f3 = this.mBorderWidth.get(0);
        float f4 = this.mBorderWidth.get(2);
        Rect bounds = getBounds();
        float f5 = f3 + f4;
        if (f5 > bounds.width() && bounds.width() >= 1) {
            float fWidth = bounds.width() / f5;
            f3 *= fWidth;
            f4 *= fWidth;
        }
        float f6 = f + f2;
        if (f6 > bounds.height() && bounds.height() >= 1) {
            float fHeight = bounds.height() / f6;
            f *= fHeight;
            f2 *= fHeight;
        }
        return new RectF(f3, f, f4, f2);
    }

    public void updateContentBox() {
        Rect bounds = getBounds();
        this.mPaddingBox.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
        Rect rect = this.mPaddingBox;
        int i = (int) (rect.left + directionAwareBorderInsets.left);
        rect.left = i;
        int i2 = (int) (rect.top + directionAwareBorderInsets.top);
        rect.top = i2;
        int i3 = (int) (rect.right - directionAwareBorderInsets.right);
        rect.right = i3;
        int i4 = (int) (rect.bottom - directionAwareBorderInsets.bottom);
        rect.bottom = i4;
        this.mContentBox.set(i, i2, i3, i4);
        Rect rect2 = this.mContentBox;
        float f = rect2.top;
        float[] fArr = this.mPaddingWidth;
        rect2.top = (int) (f + fArr[0]);
        rect2.right = (int) (rect2.right - fArr[1]);
        rect2.bottom = (int) (rect2.bottom - fArr[2]);
        rect2.left = (int) (rect2.left + fArr[3]);
    }

    public void setLayerClip(ReadableArray readableArray) {
        this.mLayerManager.setLayerClip(readableArray);
    }

    public void setLayerOrigin(ReadableArray readableArray) {
        this.mLayerManager.setLayerOrigin(readableArray);
    }

    public void setLayerPosition(ReadableArray readableArray) {
        this.mLayerManager.setLayerPosition(readableArray);
    }

    public void setLayerRepeat(ReadableArray readableArray) {
        this.mLayerManager.setLayerRepeat(readableArray);
    }

    public void setLayerSize(ReadableArray readableArray) {
        this.mLayerManager.setLayerSize(readableArray);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mLayerManager.configureBounds(rect);
        updateContentBox();
    }

    public void setBitmapConfig(Bitmap.Config config) {
        T t2 = this.mLayerManager;
        if (t2 == null) {
            return;
        }
        t2.setBitmapConfig(config);
    }

    public void setEnableBitmapGradient(boolean z) {
        this.mLayerManager.setEnableBitmapGradient(z);
        invalidateSelf();
    }

    public boolean setResolvedLayoutDirection(int i) {
        if (this.mLayoutDirection != i) {
            this.mLayoutDirection = i;
            return onResolvedLayoutDirectionChanged(i);
        }
        return false;
    }

    public boolean setBorderWidth(int i, float f) {
        return this.mBorderWidth.set(i, f);
    }

    public void setLayerImage(ReadableArray readableArray, LynxBaseUI lynxBaseUI) {
        this.mLayerManager.setLayerImage(readableArray, lynxBaseUI);
    }

    public float getBorderWidthOrDefaultTo(float f, int i) {
        Spacing spacing = this.mBorderWidth;
        if (spacing == null) {
            return f;
        }
        float raw = spacing.getRaw(i);
        if (MeasureUtils.isUndefined(raw)) {
            return f;
        }
        return raw;
    }

    public LayerDrawable(LynxContext lynxContext, float f) {
        this.mLayerManager = null;
        this.mContext = lynxContext;
        this.mCurFontSize = f;
        this.mLayerManager = (T) createLayerManager();
        float[] fArr = new float[4];
        this.mPaddingWidth = fArr;
        Arrays.fill(fArr, 0.0f);
        if (lynxContext.getCssAlignWithLegacyW3c()) {
            this.mBorderWidth = new Spacing(3.0f);
        } else {
            this.mBorderWidth = new Spacing();
        }
    }

    public boolean setPaddingWidth(float f, float f2, float f3, float f4) {
        boolean z = false;
        if (!FloatUtils.floatsEqual(this.mPaddingWidth[0], f)) {
            this.mPaddingWidth[0] = f;
            z = true;
        }
        if (!FloatUtils.floatsEqual(this.mPaddingWidth[1], f2)) {
            this.mPaddingWidth[1] = f2;
            z = true;
        }
        if (!FloatUtils.floatsEqual(this.mPaddingWidth[2], f3)) {
            this.mPaddingWidth[2] = f3;
            z = true;
        }
        if (!FloatUtils.floatsEqual(this.mPaddingWidth[3], f4)) {
            this.mPaddingWidth[3] = f4;
            return true;
        }
        return z;
    }
}
