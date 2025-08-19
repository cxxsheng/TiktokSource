package com.facebook.fresco.animation.backend;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.imageformat.ImageFormat;

/* loaded from: classes32.dex */
public interface AnimationBackend extends AnimationInformation, AnimationSourceInfo {
    void clear();

    boolean drawFrame(Drawable drawable, Canvas canvas, int i);

    @Override // com.facebook.fresco.animation.backend.AnimationSourceInfo
    ImageFormat getImageFormat();

    int getIntrinsicHeight();

    int getIntrinsicWidth();

    int getSizeInBytes();

    boolean hasCacheFrame(int i);

    boolean isAnimatedHeifIndividualCacheEnabled();

    void setAlpha(int i);

    void setBounds(Rect rect);

    void setColorFilter(ColorFilter colorFilter);
}
