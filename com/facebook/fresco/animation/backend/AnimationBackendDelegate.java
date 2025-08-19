package com.facebook.fresco.animation.backend;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.imageformat.ImageFormat;

/* loaded from: classes32.dex */
public class AnimationBackendDelegate<T extends AnimationBackend> implements AnimationBackend {
    public int mAlpha = -1;
    public T mAnimationBackend;
    public Rect mBounds;
    public ColorFilter mColorFilter;
    public ImageFormat mImageFormat;
    public boolean mIsAnimatedHeifIndividualCacheEnabled;

    public T getAnimationBackend() {
        return this.mAnimationBackend;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend, com.facebook.fresco.animation.backend.AnimationSourceInfo
    public ImageFormat getImageFormat() {
        return this.mImageFormat;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public void clear() {
        T t2 = this.mAnimationBackend;
        if (t2 != null) {
            t2.clear();
        }
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public int getFrameCount() {
        T t2 = this.mAnimationBackend;
        if (t2 == null) {
            return 0;
        }
        return t2.getFrameCount();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public int getIntrinsicHeight() {
        T t2 = this.mAnimationBackend;
        if (t2 == null) {
            return -1;
        }
        return t2.getIntrinsicHeight();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public int getIntrinsicWidth() {
        T t2 = this.mAnimationBackend;
        if (t2 == null) {
            return -1;
        }
        return t2.getIntrinsicWidth();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public int getLoopCount() {
        T t2 = this.mAnimationBackend;
        if (t2 == null) {
            return 0;
        }
        return t2.getLoopCount();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public int getSizeInBytes() {
        T t2 = this.mAnimationBackend;
        if (t2 == null) {
            return 0;
        }
        return t2.getSizeInBytes();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public boolean isAnimatedHeifIndividualCacheEnabled() {
        T t2 = this.mAnimationBackend;
        if (t2 != null) {
            return t2.isAnimatedHeifIndividualCacheEnabled();
        }
        return false;
    }

    public void setAnimationBackend(T t2) {
        this.mAnimationBackend = t2;
        if (t2 != null) {
            applyBackendProperties(t2);
        }
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public int getFrameDurationMs(int i) {
        T t2 = this.mAnimationBackend;
        if (t2 == null) {
            return 0;
        }
        return t2.getFrameDurationMs(i);
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public boolean hasCacheFrame(int i) {
        T t2 = this.mAnimationBackend;
        if (t2 != null) {
            return t2.hasCacheFrame(i);
        }
        return false;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public void setAlpha(int i) {
        T t2 = this.mAnimationBackend;
        if (t2 != null) {
            t2.setAlpha(i);
        }
        this.mAlpha = i;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public void setBounds(Rect rect) {
        T t2 = this.mAnimationBackend;
        if (t2 != null) {
            t2.setBounds(rect);
        }
        this.mBounds = rect;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public void setColorFilter(ColorFilter colorFilter) {
        T t2 = this.mAnimationBackend;
        if (t2 != null) {
            t2.setColorFilter(colorFilter);
        }
        this.mColorFilter = colorFilter;
    }

    public AnimationBackendDelegate(T t2) {
        this.mAnimationBackend = t2;
    }

    private void applyBackendProperties(AnimationBackend animationBackend) {
        Rect rect = this.mBounds;
        if (rect != null) {
            animationBackend.setBounds(rect);
        }
        int i = this.mAlpha;
        if (i >= 0 && i <= 255) {
            animationBackend.setAlpha(i);
        }
        ColorFilter colorFilter = this.mColorFilter;
        if (colorFilter != null) {
            animationBackend.setColorFilter(colorFilter);
        }
    }

    public AnimationBackendDelegate(T t2, ImageFormat imageFormat) {
        this.mAnimationBackend = t2;
        this.mImageFormat = imageFormat;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public boolean drawFrame(Drawable drawable, Canvas canvas, int i) {
        T t2 = this.mAnimationBackend;
        if (t2 != null && t2.drawFrame(drawable, canvas, i)) {
            return true;
        }
        return false;
    }
}
