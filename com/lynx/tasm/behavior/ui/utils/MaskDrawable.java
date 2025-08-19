package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.background.MaskLayerManager;

/* loaded from: classes46.dex */
public class MaskDrawable extends LayerDrawable<MaskLayerManager> {
    public int mAlpha;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LayerDrawable
    public MaskLayerManager createLayerManager() {
        return new MaskLayerManager(this.mContext, this, this.mCurFontSize);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        drawMask(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.mAlpha) {
            this.mAlpha = i;
            invalidateSelf();
        }
    }

    public void drawMask(Canvas canvas) {
        boolean z;
        if (this.mLayerManager.hasImageLayers()) {
            RectF rectF = new RectF(getBounds());
            RectF rectF2 = new RectF(this.mPaddingBox);
            RectF rectF3 = new RectF(this.mContentBox);
            T t2 = this.mLayerManager;
            if (this.mBorderWidth != null) {
                z = true;
            } else {
                z = false;
            }
            t2.draw(canvas, rectF, rectF2, rectF3, rectF, null, null, z);
        }
    }

    public MaskDrawable(LynxContext lynxContext, float f) {
        super(lynxContext, f);
        this.mAlpha = 255;
    }
}
