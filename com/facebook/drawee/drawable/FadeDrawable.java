package com.facebook.drawee.drawable;

import X.C1256200igZ;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.common.internal.Preconditions;
import java.util.Arrays;

/* loaded from: classes32.dex */
public class FadeDrawable extends ArrayDrawable {
    public int mAlpha;
    public int[] mAlphas;
    public int mDurationMs;
    public boolean[] mIsLayerOn;
    public final Drawable[] mLayers;
    public int mPreventInvalidateCount;
    public int[] mStartAlphas;
    public long mStartTimeMs;
    public int mTransitionState;

    public void setTransitionDuration(int i) {
        com_facebook_drawee_drawable_FadeDrawable_com_ss_android_ugc_aweme_lancet_image_FrescoImageConfigLancet_setTransitionDuration(this, i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    public int getTransitionDuration() {
        return this.mDurationMs;
    }

    public int getTransitionState() {
        return this.mTransitionState;
    }

    public void beginBatchMode() {
        this.mPreventInvalidateCount++;
    }

    public long getCurrentTimeMs() {
        return SystemClock.uptimeMillis();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.mPreventInvalidateCount == 0) {
            super.invalidateSelf();
        }
    }

    public void reset() {
        resetInternal();
        invalidateSelf();
    }

    public void endBatchMode() {
        this.mPreventInvalidateCount--;
        invalidateSelf();
    }

    public void fadeInAllLayers() {
        this.mTransitionState = 0;
        Arrays.fill(this.mIsLayerOn, true);
        invalidateSelf();
    }

    public void fadeOutAllLayers() {
        this.mTransitionState = 0;
        Arrays.fill(this.mIsLayerOn, false);
        invalidateSelf();
    }

    public void finishTransitionImmediately() {
        int i;
        this.mTransitionState = 2;
        for (int i2 = 0; i2 < this.mLayers.length; i2++) {
            int[] iArr = this.mAlphas;
            if (this.mIsLayerOn[i2]) {
                i = 255;
            } else {
                i = 0;
            }
            iArr[i2] = i;
        }
        invalidateSelf();
    }

    private void resetInternal() {
        this.mTransitionState = 2;
        Arrays.fill(this.mStartAlphas, 0);
        this.mStartAlphas[0] = 255;
        Arrays.fill(this.mAlphas, 0);
        this.mAlphas[0] = 255;
        Arrays.fill(this.mIsLayerOn, false);
        this.mIsLayerOn[0] = true;
    }

    public boolean isLayerOn(int i) {
        return this.mIsLayerOn[i];
    }

    public void com_facebook_drawee_drawable_FadeDrawable__setTransitionDuration$___twin___(int i) {
        this.mDurationMs = i;
        if (this.mTransitionState == 1) {
            this.mTransitionState = 0;
        }
    }

    public void fadeInLayer(int i) {
        this.mTransitionState = 0;
        this.mIsLayerOn[i] = true;
        invalidateSelf();
    }

    public void fadeOutLayer(int i) {
        this.mTransitionState = 0;
        this.mIsLayerOn[i] = false;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.ArrayDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.mAlpha != i) {
            this.mAlpha = i;
            invalidateSelf();
        }
    }

    public void fadeToLayer(int i) {
        this.mTransitionState = 0;
        Arrays.fill(this.mIsLayerOn, false);
        this.mIsLayerOn[i] = true;
        invalidateSelf();
    }

    public void fadeUpToLayer(int i) {
        this.mTransitionState = 0;
        int i2 = i + 1;
        Arrays.fill(this.mIsLayerOn, 0, i2, true);
        Arrays.fill(this.mIsLayerOn, i2, this.mLayers.length, false);
        invalidateSelf();
    }

    public FadeDrawable(Drawable[] drawableArr) {
        super(drawableArr);
        Preconditions.checkState(drawableArr.length >= 1, "At least one layer required!");
        this.mLayers = drawableArr;
        this.mStartAlphas = new int[drawableArr.length];
        this.mAlphas = new int[drawableArr.length];
        this.mAlpha = 255;
        this.mIsLayerOn = new boolean[drawableArr.length];
        this.mPreventInvalidateCount = 0;
        resetInternal();
    }

    private boolean updateAlphas(float f) {
        int i;
        boolean z = true;
        for (int i2 = 0; i2 < this.mLayers.length; i2++) {
            boolean z2 = this.mIsLayerOn[i2];
            if (z2) {
                i = 1;
            } else {
                i = -1;
            }
            int[] iArr = this.mAlphas;
            int i3 = (int) (this.mStartAlphas[i2] + (i * 255 * f));
            iArr[i2] = i3;
            if (i3 < 0) {
                iArr[i2] = 0;
            }
            if (iArr[i2] > 255) {
                iArr[i2] = 255;
            }
            if (z2) {
                if (iArr[i2] < 255) {
                    z = false;
                }
            } else if (iArr[i2] > 0) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.facebook.drawee.drawable.ArrayDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        boolean z;
        int i = this.mTransitionState;
        int i2 = 2;
        int i3 = 0;
        boolean zUpdateAlphas = true;
        if (i != 0) {
            if (i == 1) {
                if (this.mDurationMs > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkState(z);
                zUpdateAlphas = updateAlphas((getCurrentTimeMs() - this.mStartTimeMs) / this.mDurationMs);
                if (!zUpdateAlphas) {
                    i2 = 1;
                }
                this.mTransitionState = i2;
            }
        } else {
            System.arraycopy(this.mAlphas, 0, this.mStartAlphas, 0, this.mLayers.length);
            this.mStartTimeMs = getCurrentTimeMs();
            if (this.mDurationMs == 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            zUpdateAlphas = updateAlphas(f);
            if (!zUpdateAlphas) {
                i2 = 1;
            }
            this.mTransitionState = i2;
        }
        while (true) {
            Drawable[] drawableArr = this.mLayers;
            if (i3 >= drawableArr.length) {
                break;
            }
            drawDrawableWithAlpha(canvas, drawableArr[i3], (this.mAlphas[i3] * this.mAlpha) / 255);
            i3++;
        }
        if (!zUpdateAlphas) {
            invalidateSelf();
        }
    }

    public static void com_facebook_drawee_drawable_FadeDrawable_com_ss_android_ugc_aweme_lancet_image_FrescoImageConfigLancet_setTransitionDuration(FadeDrawable fadeDrawable, int i) {
        if (C1256200igZ.LIZ()) {
            i = 0;
        }
        fadeDrawable.com_facebook_drawee_drawable_FadeDrawable__setTransitionDuration$___twin___(i);
    }

    private void drawDrawableWithAlpha(Canvas canvas, Drawable drawable, int i) {
        if (drawable != null && i > 0) {
            this.mPreventInvalidateCount++;
            drawable.mutate().setAlpha(i);
            this.mPreventInvalidateCount--;
            drawable.draw(canvas);
        }
    }
}
