package com.bytedance.common.ultra.danmaku.features;

import com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter;

/* loaded from: classes14.dex */
public interface IDanmakuFilterRegister extends IDanmakuFeature {
    void register(IDanmakuFilter iDanmakuFilter);

    void unRegister(int i);

    void unRegister(IDanmakuFilter iDanmakuFilter);
}
