package com.bytedance.common.ultra.danmaku.render;

import android.graphics.RectF;
import com.bytedance.common.ultra.danmaku.render.elements.CacheableElement;

/* loaded from: classes14.dex */
public interface IRenderItem extends CacheableElement {

    public static final class DefaultImpls {
    }

    void capture(RectF rectF, int i);

    int getHeight();

    int getWidth();
}
