package com.bytedance.common.ultra.danmaku.render;

/* loaded from: classes14.dex */
public interface IRootRenderItem extends IRenderItem {
    long getDanmakuShowDuration();

    long getOriginShowTime();

    long getRealShowUptimeMills();

    boolean getShowDiggCount();

    void setDanmakuShowDuration(long j);

    void setRealShowUptimeMills(long j);
}
