package com.bytedance.common.ultra.danmaku.layer;

import android.graphics.Rect;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.core.DanmakuMonitor;
import com.bytedance.common.ultra.danmaku.core.DanmakuTime;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public interface IDanmakuLayer {
    void addToBuffer(IDanmakuItem iDanmakuItem);

    IDanmakuItem bufferTop();

    void clearBuffer(Function1<? super IDanmakuItem, Boolean> function1);

    void clearDirtyFlag();

    boolean isDirty();

    int layerType();

    void reTypeset(List<IDanmakuItem> list, List<IDanmakuItem> list2, DanmakuTime danmakuTime);

    int requestViewHeight();

    void resetBound(Map<Integer, ? extends IDanmakuItem> map);

    void setMonitor(DanmakuMonitor danmakuMonitor);

    void setVisibleRect(Rect rect);

    void typeset(DanmakuTime danmakuTime, long j, List<IDanmakuItem> list);

    void typesetBatch(DanmakuTime danmakuTime, DanmakuTime danmakuTime2, long j, long j2, List<? extends IDanmakuItem> list, List<IDanmakuItem> list2);

    void updateConfig(DanmakuConfig danmakuConfig, DanmakuConfig danmakuConfig2);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void resetBound$default(IDanmakuLayer iDanmakuLayer, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    map = null;
                }
                iDanmakuLayer.resetBound(map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetBound");
        }
    }
}
