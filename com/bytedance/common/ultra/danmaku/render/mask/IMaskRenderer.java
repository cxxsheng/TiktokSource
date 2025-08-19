package com.bytedance.common.ultra.danmaku.render.mask;

import com.bytedance.common.ultra.danmaku.features.IDanmakuMask;

/* loaded from: classes14.dex */
public interface IMaskRenderer extends IDanmakuMask {
    void afterRender(Object obj, boolean z);

    void beforeFrozenRender(Object obj, boolean z);

    void beforeRender(Object obj, boolean z);
}
