package com.bytedance.common.ultra.danmaku.render.animation;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes14.dex */
public interface IAnimationRender {
    void destroy();

    boolean getAnimationReady();

    long getDuration();

    int getFrameCount();

    int getHeight();

    int getWidth();

    void render(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5);
}
