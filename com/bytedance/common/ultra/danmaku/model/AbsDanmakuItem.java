package com.bytedance.common.ultra.danmaku.model;

import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.core.DanmakuTime;
import com.bytedance.common.ultra.danmaku.render.ILocator;
import com.bytedance.common.ultra.danmaku.render.IRootRenderItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class AbsDanmakuItem implements IDanmakuItem {
    public static final int $stable = 8;
    public int filterGenerateCount;
    public boolean isDelete;
    public boolean isFilterValidAfterDismiss;
    public volatile boolean isFiltered;
    public boolean isVisible;
    public ILocator locator;
    public float measuredHeight;
    public float measuredLineHeightValue;
    public float measuredTextSizeValue;
    public float measuredWidth;
    public boolean needBuildCache;
    public volatile ILocator pendLocator;
    public final int priority;
    public volatile IRootRenderItem renderItem;
    public final double score;
    public final long showTime;
    public final PointF startPointF;
    public final CharSequence text;
    public Function1<? super Boolean, Unit> visibleChangedCallback;

    public abstract IRootRenderItem createRenderItem(DanmakuContext danmakuContext);

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void invalidFilterAfterDismiss() {
        this.isFilterValidAfterDismiss = true;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public int renderLayer() {
        return 1001;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public ILocator getLocator() {
        return this.locator;
    }

    public final float getMeasuredHeight() {
        return this.measuredHeight;
    }

    public final float getMeasuredWidth() {
        return this.measuredWidth;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public int getPriority() {
        return this.priority;
    }

    public final IRootRenderItem getRenderItem() {
        return this.renderItem;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public double getScore() {
        return this.score;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public long getShowTime() {
        return this.showTime;
    }

    public final PointF getStartPointF() {
        return this.startPointF;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public CharSequence getText() {
        return this.text;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public Function1<Boolean, Unit> getVisibleChangedCallback() {
        return this.visibleChangedCallback;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public float height() {
        return this.measuredWidth;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public boolean isDelete() {
        return this.isDelete;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public boolean isFiltered() {
        return this.isFiltered;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public boolean isVisible() {
        return this.isVisible;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public float width() {
        return this.measuredWidth;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public ILocator getLastLocator() {
        ILocator iLocator = this.pendLocator;
        if (iLocator == null) {
            return this.locator;
        }
        return iLocator;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void refreshLocator() {
        ILocator iLocator = this.pendLocator;
        if (iLocator != null) {
            this.locator = iLocator;
            this.pendLocator = null;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void release() {
        this.pendLocator = null;
        this.locator = ILocator.Companion.getEmpty();
        IRootRenderItem iRootRenderItem = this.renderItem;
        if (iRootRenderItem != null) {
            iRootRenderItem.releaseCache();
        }
        this.renderItem = null;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void setDelete(boolean z) {
        this.isDelete = z;
    }

    public final void setMeasuredHeight(float f) {
        this.measuredHeight = f;
    }

    public final void setMeasuredWidth(float f) {
        this.measuredWidth = f;
    }

    public final void setRenderItem(IRootRenderItem iRootRenderItem) {
        this.renderItem = iRootRenderItem;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void setVisibleChangedCallback(Function1<? super Boolean, Unit> function1) {
        this.visibleChangedCallback = function1;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public boolean needFilter(int i) {
        if (this.filterGenerateCount != i) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void position(DanmakuTime danmakuTime) {
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        this.locator.locate(danmakuTime, this.startPointF);
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void buildCache(DanmakuContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.needBuildCache) {
            IRootRenderItem iRootRenderItem = this.renderItem;
            if (iRootRenderItem != null) {
                iRootRenderItem.buildCache();
            }
            this.needBuildCache = false;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void layout(ILocator locator) {
        Intrinsics.checkNotNullParameter(locator, "locator");
        if (isVisible()) {
            this.pendLocator = locator;
        } else {
            this.locator = locator;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void setVisible(boolean z) {
        ILocator iLocator;
        if (this.isVisible != z) {
            this.isVisible = z;
            if (this.isFilterValidAfterDismiss) {
                this.filterGenerateCount = -1;
            }
            Function1<Boolean, Unit> visibleChangedCallback = getVisibleChangedCallback();
            if (visibleChangedCallback != null) {
                visibleChangedCallback.invoke(Boolean.valueOf(z));
            }
            if (!z && (iLocator = this.pendLocator) != null) {
                this.locator = iLocator;
                this.pendLocator = null;
            }
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void measure(DanmakuContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DanmakuConfig config = context.getConfig();
        if (config.getTextSize() == this.measuredTextSizeValue && config.getLineHeight() == this.measuredLineHeightValue) {
            return;
        }
        this.measuredTextSizeValue = config.getTextSize();
        this.measuredLineHeightValue = config.getLineHeight();
        IRootRenderItem iRootRenderItem = this.renderItem;
        if (iRootRenderItem != null) {
            iRootRenderItem.releaseCache();
        }
        IRootRenderItem iRootRenderItemCreateRenderItem = createRenderItem(context);
        this.measuredWidth = iRootRenderItemCreateRenderItem.getWidth();
        this.measuredHeight = iRootRenderItemCreateRenderItem.getHeight();
        this.needBuildCache = true;
        this.renderItem = iRootRenderItemCreateRenderItem;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void resetFilter(boolean z, int i) {
        this.isFiltered = z;
        this.filterGenerateCount = i;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public void capture(RectF rectF, int i) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        IRootRenderItem iRootRenderItem = this.renderItem;
        if (iRootRenderItem != null) {
            iRootRenderItem.capture(rectF, i);
        }
        PointF pointF = this.startPointF;
        rectF.offset(pointF.x, pointF.y);
    }

    public AbsDanmakuItem(CharSequence text, long j, int i, double d) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.showTime = j;
        this.priority = i;
        this.score = d;
        this.filterGenerateCount = -1;
        this.startPointF = new PointF(Float.MAX_VALUE, Float.MAX_VALUE);
        this.locator = ILocator.Companion.getEmpty();
    }
}
