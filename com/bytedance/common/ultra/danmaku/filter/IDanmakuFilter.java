package com.bytedance.common.ultra.danmaku.filter;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;

/* loaded from: classes54.dex */
public interface IDanmakuFilter {
    int filterType();

    boolean keepVisible();

    boolean predict(IDanmakuItem iDanmakuItem);
}
