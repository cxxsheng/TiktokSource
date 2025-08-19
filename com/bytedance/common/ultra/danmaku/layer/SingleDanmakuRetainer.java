package com.bytedance.common.ultra.danmaku.layer;

import android.graphics.Rect;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.core.DanmakuMonitor;
import com.bytedance.common.ultra.danmaku.core.DanmakuTime;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SingleDanmakuRetainer implements IDanmakuRetainer, IDanmakuLayer {
    public static final int $stable = 8;
    public final Function2<Integer, Integer, Unit> adjustViewSizeByDanmakus;
    public final IDanmakuLayer layer;
    public int viewHeight;

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void addToBuffer(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        this.layer.addToBuffer(danmaku);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public IDanmakuItem bufferTop() {
        return this.layer.bufferTop();
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void clearBuffer(Function1<? super IDanmakuItem, Boolean> function1) {
        this.layer.clearBuffer(function1);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void clearDirtyFlag() {
        this.layer.clearDirtyFlag();
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public boolean isDirty() {
        return this.layer.isDirty();
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public int layerType() {
        return -2;
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void reTypeset(List<IDanmakuItem> runningDanmakus, List<IDanmakuItem> hideDanmakus, DanmakuTime danmakuTime) {
        Intrinsics.checkNotNullParameter(runningDanmakus, "runningDanmakus");
        Intrinsics.checkNotNullParameter(hideDanmakus, "hideDanmakus");
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        this.layer.reTypeset(runningDanmakus, hideDanmakus, danmakuTime);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public int requestViewHeight() {
        return this.layer.requestViewHeight();
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void resetBound(Map<Integer, ? extends IDanmakuItem> map) {
        this.layer.resetBound(map);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void setMonitor(DanmakuMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.layer.setMonitor(monitor);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void typeset(DanmakuTime danmakuTime, long j, List<IDanmakuItem> acceptDanmakus) {
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        Intrinsics.checkNotNullParameter(acceptDanmakus, "acceptDanmakus");
        this.layer.typeset(danmakuTime, j, acceptDanmakus);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void typesetBatch(DanmakuTime begin, DanmakuTime end, long j, long j2, List<? extends IDanmakuItem> rawDanmakus, List<IDanmakuItem> acceptDanmakus) {
        Intrinsics.checkNotNullParameter(begin, "begin");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(rawDanmakus, "rawDanmakus");
        Intrinsics.checkNotNullParameter(acceptDanmakus, "acceptDanmakus");
        this.layer.typesetBatch(begin, end, j, j2, rawDanmakus, acceptDanmakus);
    }

    public final IDanmakuLayer getLayer() {
        return this.layer;
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void setVisibleRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.layer.setVisibleRect(rect);
        if (rect.height() != this.layer.requestViewHeight()) {
            this.adjustViewSizeByDanmakus.invoke(-1, Integer.valueOf(this.layer.requestViewHeight()));
        }
        this.viewHeight = rect.height();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SingleDanmakuRetainer(IDanmakuLayer layer, Function2<? super Integer, ? super Integer, Unit> adjustViewSizeByDanmakus) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(adjustViewSizeByDanmakus, "adjustViewSizeByDanmakus");
        this.layer = layer;
        this.adjustViewSizeByDanmakus = adjustViewSizeByDanmakus;
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void updateConfig(DanmakuConfig oldConfig, DanmakuConfig newConfig) {
        Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.layer.updateConfig(oldConfig, newConfig);
        if (this.viewHeight != this.layer.requestViewHeight()) {
            this.adjustViewSizeByDanmakus.invoke(-1, Integer.valueOf(this.layer.requestViewHeight()));
        }
    }
}
