package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.common.ultra.danmaku.render.elements.IRenderElement;

/* loaded from: classes14.dex */
public interface ICanvasRenderElement extends IRenderElement {
    void onDraw(Canvas canvas, float f, float f2, Paint paint);
}
