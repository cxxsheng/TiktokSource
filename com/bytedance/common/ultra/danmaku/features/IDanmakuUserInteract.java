package com.bytedance.common.ultra.danmaku.features;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;

/* loaded from: classes14.dex */
public interface IDanmakuUserInteract extends IDanmakuFeature {
    IDanmakuItem findDanmaku(float f, float f2);

    void forceRender();

    void pauseDanmaku(IDanmakuItem iDanmakuItem);

    void resumeDanmaku(IDanmakuItem iDanmakuItem);
}
