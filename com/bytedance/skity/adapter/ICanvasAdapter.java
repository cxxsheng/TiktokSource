package com.bytedance.skity.adapter;

import com.bytedance.skity.graphics.Canvas;

/* loaded from: classes14.dex */
public interface ICanvasAdapter {
    Canvas lockCanvas();

    void recycle();

    void unLockAndPost(Canvas canvas);
}
