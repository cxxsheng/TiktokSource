package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import kotlin.Deprecated;

/* loaded from: classes14.dex */
public interface IDanmakuMonitor {

    public interface EventListener {
        void onDanmakuDiscard(IDanmakuItem iDanmakuItem);

        void onDanmakuDismiss(IDanmakuItem iDanmakuItem);

        void onDanmakuShow(IDanmakuItem iDanmakuItem);

        void onFrame(long j);

        @Deprecated(message = "Only for test")
        void onPlayTimeChange(long j);
    }

    void setDanmakuEventListener(EventListener eventListener);
}
