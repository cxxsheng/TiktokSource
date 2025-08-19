package com.bytedance.common.ultra.danmaku.render;

import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;

/* loaded from: classes14.dex */
public interface IRenderStrategy<C> {
    void draw(C c, DanmakuContext danmakuContext, IDanmakuTheme.Mode mode, float f, float f2);
}
