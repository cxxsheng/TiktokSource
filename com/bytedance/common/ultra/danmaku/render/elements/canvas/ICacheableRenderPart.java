package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey;

/* loaded from: classes14.dex */
public interface ICacheableRenderPart<Canvas> extends IRenderPart<Canvas> {
    ICacheKey getCacheKey();
}
