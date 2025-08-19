package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.graphics.Rect;

/* loaded from: classes14.dex */
public interface IRenderPart<Canvas> {
    int getBoundsHeight();

    int getBoundsWidth();

    String getDebugInfo();

    Rect getMargins();

    void onDraw(Canvas canvas, float f, float f2);
}
