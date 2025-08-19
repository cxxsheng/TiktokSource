package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor;

/* loaded from: classes14.dex */
public final class DanmakuMonitor implements IDanmakuMonitor {
    public static final int $stable = 8;
    public IDanmakuMonitor.EventListener eventListener;

    public final IDanmakuMonitor.EventListener getEventListener$feed_danmaku_sdk_release() {
        return this.eventListener;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor
    public void setDanmakuEventListener(IDanmakuMonitor.EventListener eventListener) {
        this.eventListener = eventListener;
    }

    public final void setEventListener$feed_danmaku_sdk_release(IDanmakuMonitor.EventListener eventListener) {
        this.eventListener = eventListener;
    }
}
