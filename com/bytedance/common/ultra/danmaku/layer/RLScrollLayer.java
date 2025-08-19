package com.bytedance.common.ultra.danmaku.layer;

import android.graphics.PointF;
import android.graphics.Rect;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.core.DanmakuMonitor;
import com.bytedance.common.ultra.danmaku.core.DanmakuTime;
import com.bytedance.common.ultra.danmaku.core.ReplayRecord;
import com.bytedance.common.ultra.danmaku.core.ReplayRecordKt;
import com.bytedance.common.ultra.danmaku.layer.RLScrollLayer;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.render.ILocator;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RLScrollLayer implements IDanmakuLayer {
    public static final int $stable = 8;
    public float baseVelocity;
    public final Map<Integer, IDanmakuItem> boundary;
    public final DanmakuContext context;
    public float horizontalMargin;
    public boolean isDirtyByConfigChanged;
    public final long keepAlive;
    public float layoutWidth;
    public final int maxBufferSize;
    public float maxHeight;
    public int maxLine;
    public DanmakuMonitor monitor;
    public int requestViewHeight;
    public final PriorityQueue<IDanmakuItem> syncPriorityBuffer;
    public final boolean useDanmakuTime;

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void clearDirtyFlag() {
        this.isDirtyByConfigChanged = false;
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public int layerType() {
        return 1001;
    }

    public static final class Locator implements ILocator {
        public final long beginTime;
        public final long endTime;
        public final long fullVisibleDuration;
        public final long initBeginTime;
        public final int lineNum;
        public long pauseStartPositionUs;
        public ReplayRecord replayRecord;
        public final PointF startPointF;
        public final float velocity;

        private final long component9() {
            return this.pauseStartPositionUs;
        }

        public final ReplayRecord component8() {
            return this.replayRecord;
        }

        public final Locator copy(long j, long j2, float f, int i, PointF startPointF, long j3, long j4, ReplayRecord replayRecord, long j5) {
            Intrinsics.checkNotNullParameter(startPointF, "startPointF");
            return new Locator(j, j2, f, i, startPointF, j3, j4, replayRecord, j5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Locator)) {
                return false;
            }
            Locator locator = (Locator) obj;
            return this.beginTime == locator.beginTime && this.endTime == locator.endTime && Float.compare(this.velocity, locator.velocity) == 0 && this.lineNum == locator.lineNum && Intrinsics.areEqual(this.startPointF, locator.startPointF) && this.fullVisibleDuration == locator.fullVisibleDuration && this.initBeginTime == locator.initBeginTime && Intrinsics.areEqual(this.replayRecord, locator.replayRecord) && this.pauseStartPositionUs == locator.pauseStartPositionUs;
        }

        public int hashCode() {
            long j = this.beginTime;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.endTime;
            int iFloatToIntBits = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.velocity)) * 31) + this.lineNum) * 31) + this.startPointF.hashCode()) * 31;
            long j3 = this.fullVisibleDuration;
            int i2 = (iFloatToIntBits + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.initBeginTime;
            int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            ReplayRecord replayRecord = this.replayRecord;
            int iHashCode = replayRecord == null ? 0 : replayRecord.hashCode();
            long j5 = this.pauseStartPositionUs;
            return ((i3 + iHashCode) * 31) + ((int) ((j5 >>> 32) ^ j5));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Locator(beginTime=");
            sb.append(this.beginTime);
            sb.append(", endTime=");
            sb.append(this.endTime);
            sb.append(", velocity=");
            sb.append(this.velocity);
            sb.append(", lineNum=");
            sb.append(this.lineNum);
            sb.append(", startPointF=");
            sb.append(this.startPointF);
            sb.append(", fullVisibleDuration=");
            sb.append(this.fullVisibleDuration);
            sb.append(", initBeginTime=");
            sb.append(this.initBeginTime);
            sb.append(", replayRecord=");
            sb.append(this.replayRecord);
            sb.append(", pauseStartPositionUs=");
            sb.append(this.pauseStartPositionUs);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public long beginTime() {
            return this.beginTime;
        }

        public final long getBeginTime() {
            return this.beginTime;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final long getFullVisibleDuration() {
            return this.fullVisibleDuration;
        }

        public final long getInitBeginTime() {
            return this.initBeginTime;
        }

        public final int getLineNum() {
            return this.lineNum;
        }

        public final PointF getStartPointF() {
            return this.startPointF;
        }

        public final float getVelocity() {
            return this.velocity;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public int showLine() {
            return this.lineNum;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public void setReplayRecord(ReplayRecord replayRecord) {
            this.replayRecord = replayRecord;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public boolean fullVisible(DanmakuTime danmakuTime) {
            Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            if (ReplayRecordKt.fixPlayTime(this.replayRecord, danmakuTime.getPlayTime()) - this.beginTime >= this.fullVisibleDuration) {
                return true;
            }
            return false;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public boolean isLate(DanmakuTime danmakuTime) {
            Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            if (ReplayRecordKt.fixPlayTime(this.replayRecord, danmakuTime.getPlayTime()) < this.beginTime) {
                return true;
            }
            return false;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public boolean isOut(DanmakuTime danmakuTime) {
            Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            if (ReplayRecordKt.fixPlayTime(this.replayRecord, danmakuTime.getPlayTime()) >= this.endTime) {
                return true;
            }
            return false;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public void pause(DanmakuTime danmakuTime) {
            Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            this.pauseStartPositionUs = ReplayRecordKt.fixPlayTime(this.replayRecord, danmakuTime.getPlayTime());
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public void resume(DanmakuTime danmakuTime) {
            Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            long jFixPlayTime = ReplayRecordKt.fixPlayTime(this.replayRecord, danmakuTime.getPlayTime()) - this.pauseStartPositionUs;
            ReplayRecord replayRecord = this.replayRecord;
            if (replayRecord != null) {
                replayRecord.setDelayDuration(replayRecord.getDelayDuration() + jFixPlayTime);
            }
            this.pauseStartPositionUs = 0L;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.ILocator
        public PointF locate(DanmakuTime danmakuTime, PointF pointF) {
            Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            Intrinsics.checkNotNullParameter(pointF, "pointF");
            pointF.set(this.startPointF.x - ((ReplayRecordKt.fixPlayTime(this.replayRecord, danmakuTime.getPlayTime()) - this.beginTime) * this.velocity), this.startPointF.y);
            return pointF;
        }

        public Locator(long j, long j2, float f, int i, PointF startPointF, long j3, long j4, ReplayRecord replayRecord, long j5) {
            Intrinsics.checkNotNullParameter(startPointF, "startPointF");
            this.beginTime = j;
            this.endTime = j2;
            this.velocity = f;
            this.lineNum = i;
            this.startPointF = startPointF;
            this.fullVisibleDuration = j3;
            this.initBeginTime = j4;
            this.replayRecord = replayRecord;
            this.pauseStartPositionUs = j5;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public boolean isDirty() {
        return this.isDirtyByConfigChanged;
    }

    private final long getMoveOutPosition() {
        return (-5) * getScrollDuration();
    }

    public final DanmakuConfig getMConfig() {
        return this.context.getConfig();
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public IDanmakuItem bufferTop() {
        return this.syncPriorityBuffer.peek();
    }

    public final long getScrollDuration() {
        return getMConfig().getScrollDuration();
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public int requestViewHeight() {
        if (DanmakuGlobalConfig.Companion.getInstance().getMaskDebugOpen()) {
            return (int) (20 * this.context.getConfig().getLineHeight());
        }
        return this.requestViewHeight;
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void setMonitor(DanmakuMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.monitor = monitor;
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void addToBuffer(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        this.syncPriorityBuffer.add(danmaku);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void resetBound(Map<Integer, ? extends IDanmakuItem> map) {
        this.boundary.clear();
        if (map != null) {
            this.boundary.putAll(map);
        }
    }

    private final boolean isSpecialLine(int i) {
        if (getMConfig().getHasSpecialLine() && i >= this.maxLine - 1) {
            return true;
        }
        return false;
    }

    private final float velocity(IDanmakuItem iDanmakuItem) {
        float fFloatValue;
        float fWidth = this.baseVelocity + (iDanmakuItem.width() / getScrollDuration());
        Float fValueOf = Float.valueOf(iDanmakuItem.velocityInterpolatorValue());
        if (fValueOf.floatValue() == 0.0f) {
            fFloatValue = 1.0f;
        } else {
            fFloatValue = fValueOf.floatValue();
        }
        return fWidth / fFloatValue;
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void clearBuffer(Function1<? super IDanmakuItem, Boolean> function1) {
        if (function1 == null) {
            this.syncPriorityBuffer.clear();
        } else {
            if (!(!this.syncPriorityBuffer.isEmpty())) {
                return;
            }
            Iterator<IDanmakuItem> it = this.syncPriorityBuffer.iterator();
            while (it.hasNext()) {
                if (function1.invoke(it.next()).booleanValue()) {
                    it.remove();
                }
            }
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void setVisibleRect(Rect rect) {
        float fIntValue;
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (rect.width() == ((int) this.layoutWidth)) {
            return;
        }
        Integer numValueOf = Integer.valueOf(rect.width());
        if (numValueOf.intValue() > 0) {
            fIntValue = numValueOf.intValue();
        } else {
            fIntValue = 1.0f;
        }
        this.layoutWidth = fIntValue;
        this.baseVelocity = fIntValue / getScrollDuration();
        this.isDirtyByConfigChanged = true;
    }

    private final long flattenTime(Locator locator, long j) {
        return j - ReplayRecordKt.fixPlayTime(locator.replayRecord, 0L);
    }

    private final long scrollDuration(IDanmakuItem iDanmakuItem, float f) {
        return (long) ((this.layoutWidth + iDanmakuItem.width()) / f);
    }

    private final long fullVisibleDuration(IDanmakuItem iDanmakuItem, Float f) {
        float fFloatValue;
        float fWidth = iDanmakuItem.width();
        float fWidth2 = this.baseVelocity + (iDanmakuItem.width() / getScrollDuration());
        Float fValueOf = Float.valueOf(iDanmakuItem.velocityInterpolatorValue());
        if (fValueOf.floatValue() == 0.0f) {
            fFloatValue = 1.0f;
        } else {
            fFloatValue = fValueOf.floatValue();
        }
        return (long) (fWidth / (fWidth2 / fFloatValue));
    }

    public static final int syncPriorityBuffer$lambda$0(IDanmakuItem iDanmakuItem, IDanmakuItem iDanmakuItem2) {
        if (iDanmakuItem2.getPriority() == iDanmakuItem.getPriority()) {
            if (iDanmakuItem2.getScore() == iDanmakuItem.getScore()) {
                return (int) (iDanmakuItem.getShowTime() - iDanmakuItem2.getShowTime());
            }
            if (iDanmakuItem2.getScore() > iDanmakuItem.getScore()) {
                return 1;
            }
            return -1;
        }
        return iDanmakuItem2.getPriority() - iDanmakuItem.getPriority();
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.0XCX] */
    public RLScrollLayer(float f, DanmakuContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.boundary = new HashMap();
        this.layoutWidth = f;
        DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
        this.keepAlive = companion.getInstance().getMaxBufferTime();
        this.horizontalMargin = context.getConfig().horizontalMargin();
        float fMax = Math.max(context.getConfig().getLineHeight(), context.getConfig().getMaxHeight());
        this.maxHeight = fMax;
        this.maxLine = (int) Math.floor((fMax + 0.1d) / context.getConfig().getLineHeight());
        this.baseVelocity = this.layoutWidth / context.getConfig().getScrollDuration();
        this.requestViewHeight = (int) (this.maxLine * context.getConfig().getLineHeight());
        this.useDanmakuTime = companion.getInstance().getUseDanmakuTime();
        this.maxBufferSize = companion.getInstance().getMaxBufferSize();
        final ?? r0 = new Function2() { // from class: X.0XCX
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(RLScrollLayer.syncPriorityBuffer$lambda$0((IDanmakuItem) obj, (IDanmakuItem) obj2));
            }
        };
        this.syncPriorityBuffer = new PriorityQueue<>(8, new Comparator() { // from class: X.0XCY
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RLScrollLayer.syncPriorityBuffer$lambda$1(r0, obj, obj2);
            }
        });
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void updateConfig(DanmakuConfig oldConfig, DanmakuConfig newConfig) {
        Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.horizontalMargin = newConfig.horizontalMargin();
        float fMax = Math.max(newConfig.getLineHeight(), newConfig.getMaxHeight());
        this.maxHeight = fMax;
        this.maxLine = (int) Math.floor((fMax + 0.1d) / newConfig.getLineHeight());
        this.baseVelocity = (this.layoutWidth * 1.0f) / newConfig.getScrollDuration();
        if (oldConfig.getTextSize() == newConfig.getTextSize() && oldConfig.getScrollDuration() == newConfig.getScrollDuration() && oldConfig.getLineHeight() == newConfig.getLineHeight() && oldConfig.getMaxHeight() == newConfig.getMaxHeight()) {
            return;
        }
        this.isDirtyByConfigChanged = true;
        this.requestViewHeight = (int) (this.maxLine * this.context.getConfig().getLineHeight());
    }

    public static final int syncPriorityBuffer$lambda$1(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final ILocator createLocator(IDanmakuItem iDanmakuItem, long j, int i) {
        boolean z;
        float fFloatValue;
        float fWidth = this.baseVelocity + (iDanmakuItem.width() / getScrollDuration());
        Float fValueOf = Float.valueOf(iDanmakuItem.velocityInterpolatorValue());
        if (fValueOf.floatValue() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fValueOf = null;
        }
        float fFloatValue2 = 1.0f;
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        float f = fWidth / fFloatValue;
        long jWidth = (long) ((this.layoutWidth + iDanmakuItem.width()) / f);
        iDanmakuItem.setDanmakuShowDuration(jWidth);
        long j2 = j + jWidth;
        PointF pointF = new PointF(this.layoutWidth, (getMConfig().getLineHeight() * i) + getMConfig().getItemMarginTop());
        float fWidth2 = iDanmakuItem.width();
        float fWidth3 = this.baseVelocity + (iDanmakuItem.width() / getScrollDuration());
        Float fValueOf2 = Float.valueOf(iDanmakuItem.velocityInterpolatorValue());
        if (fValueOf2.floatValue() != 0.0f) {
            fFloatValue2 = fValueOf2.floatValue();
        }
        return new Locator(j, j2, f, i, pointF, (long) (fWidth2 / (fWidth3 / fFloatValue2)), j, null, 0L);
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void reTypeset(List<IDanmakuItem> runningDanmakus, List<IDanmakuItem> hideDanmakus, DanmakuTime danmakuTime) {
        boolean z;
        float fFloatValue;
        long j;
        float fFloatValue2;
        Intrinsics.checkNotNullParameter(runningDanmakus, "runningDanmakus");
        Intrinsics.checkNotNullParameter(hideDanmakus, "hideDanmakus");
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        Iterator<IDanmakuItem> it = runningDanmakus.iterator();
        while (it.hasNext()) {
            IDanmakuItem next = it.next();
            if (!(next.getLocator() instanceof Locator)) {
                hideDanmakus.add(next);
                it.remove();
            }
        }
        if (runningDanmakus.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(runningDanmakus, new Comparator() { // from class: com.bytedance.common.ultra.danmaku.layer.RLScrollLayer$reTypeset$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    ILocator locator = ((IDanmakuItem) t2).getLocator();
                    Intrinsics.checkNotNull(locator, "null cannot be cast to non-null type com.bytedance.common.ultra.danmaku.layer.RLScrollLayer.Locator");
                    RLScrollLayer.Locator locator2 = (RLScrollLayer.Locator) locator;
                    Long lValueOf = Long.valueOf(locator2.getInitBeginTime() - ReplayRecordKt.fixPlayTime(locator2.replayRecord, 0L));
                    ILocator locator3 = ((IDanmakuItem) t3).getLocator();
                    Intrinsics.checkNotNull(locator3, "null cannot be cast to non-null type com.bytedance.common.ultra.danmaku.layer.RLScrollLayer.Locator");
                    RLScrollLayer.Locator locator4 = (RLScrollLayer.Locator) locator3;
                    return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(locator4.getInitBeginTime() - ReplayRecordKt.fixPlayTime(locator4.replayRecord, 0L)));
                }
            });
        }
        int size = runningDanmakus.size();
        for (int i = 0; i < size; i++) {
            IDanmakuItem iDanmakuItem = runningDanmakus.get(i);
            iDanmakuItem.measure(this.context);
            iDanmakuItem.buildCache(this.context);
            ILocator locator = iDanmakuItem.getLocator();
            Intrinsics.checkNotNull(locator, "null cannot be cast to non-null type com.bytedance.common.ultra.danmaku.layer.RLScrollLayer.Locator");
            Locator locator2 = (Locator) locator;
            long initBeginTime = locator2.getInitBeginTime() - ReplayRecordKt.fixPlayTime(locator2.replayRecord, 0L);
            float fWidth = this.baseVelocity + (iDanmakuItem.width() / getScrollDuration());
            Float fValueOf = Float.valueOf(iDanmakuItem.velocityInterpolatorValue());
            if (fValueOf.floatValue() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            float f = fWidth / fFloatValue;
            IDanmakuItem iDanmakuItem2 = this.boundary.get(Integer.valueOf(locator2.getLineNum()));
            if (iDanmakuItem2 != null) {
                long j2 = ((long) (this.layoutWidth / f)) + initBeginTime;
                if (j2 <= danmakuTime.getPlayTime()) {
                    for (int i2 = 0; i2 < i; i2++) {
                        IDanmakuItem iDanmakuItem3 = runningDanmakus.get(i2);
                        if (iDanmakuItem3.getLocator().showLine() != locator2.getLineNum()) {
                            iDanmakuItem3 = null;
                        }
                        IDanmakuItem iDanmakuItem4 = iDanmakuItem3;
                        if (iDanmakuItem4 != null) {
                            ILocator locator3 = iDanmakuItem4.getLocator();
                            Intrinsics.checkNotNull(locator3, "null cannot be cast to non-null type com.bytedance.common.ultra.danmaku.layer.RLScrollLayer.Locator");
                            Locator locator4 = (Locator) locator3;
                            iDanmakuItem4.layout(locator4.copy((-5) * getScrollDuration(), locator4.endTime, locator4.velocity, locator4.lineNum, locator4.startPointF, locator4.fullVisibleDuration, locator4.initBeginTime, locator4.replayRecord, locator4.pauseStartPositionUs));
                            iDanmakuItem4.refreshLocator();
                        }
                    }
                } else {
                    ILocator locator5 = iDanmakuItem2.getLocator();
                    Intrinsics.checkNotNull(locator5, "null cannot be cast to non-null type com.bytedance.common.ultra.danmaku.layer.RLScrollLayer.Locator");
                    Locator locator6 = (Locator) locator5;
                    long beginTime = (locator6.getBeginTime() + locator6.getFullVisibleDuration()) - ReplayRecordKt.fixPlayTime(locator6.replayRecord, 0L);
                    if (initBeginTime < beginTime) {
                        j2 = beginTime + ((long) (this.layoutWidth / f));
                        initBeginTime = beginTime;
                    }
                    if (j2 < locator6.getEndTime() - ReplayRecordKt.fixPlayTime(locator6.replayRecord, 0L)) {
                        j = 0;
                        initBeginTime = Math.max(initBeginTime, (locator6.getBeginTime() - ReplayRecordKt.fixPlayTime(locator6.replayRecord, 0L)) + ((locator6.getEndTime() - locator6.getBeginTime()) - ((long) (this.layoutWidth / f))));
                    }
                }
                j = 0;
            } else {
                j = 0;
            }
            long jFixPlayTime = initBeginTime + ReplayRecordKt.fixPlayTime(locator2.replayRecord, j);
            long jWidth = (long) ((this.layoutWidth + iDanmakuItem.width()) / f);
            long j3 = jFixPlayTime + jWidth;
            PointF pointF = new PointF(this.layoutWidth, (getMConfig().getLineHeight() * locator2.getLineNum()) + getMConfig().getItemMarginTop());
            float fWidth2 = iDanmakuItem.width();
            float fWidth3 = this.baseVelocity + (iDanmakuItem.width() / getScrollDuration());
            Float fValueOf2 = Float.valueOf(iDanmakuItem.velocityInterpolatorValue());
            if (fValueOf2.floatValue() == 0.0f) {
                fFloatValue2 = 1.0f;
            } else {
                fFloatValue2 = fValueOf2.floatValue();
            }
            iDanmakuItem.layout(locator2.copy(jFixPlayTime, j3, f, locator2.lineNum, pointF, (long) (fWidth2 / (fWidth3 / fFloatValue2)), locator2.initBeginTime, locator2.replayRecord, locator2.pauseStartPositionUs));
            iDanmakuItem.setDanmakuShowDuration(jWidth);
            iDanmakuItem.refreshLocator();
            this.boundary.put(Integer.valueOf(locator2.getLineNum()), iDanmakuItem);
        }
        this.boundary.clear();
        Iterator<IDanmakuItem> it2 = runningDanmakus.iterator();
        while (it2.hasNext()) {
            IDanmakuItem next2 = it2.next();
            int iShowLine = next2.getLocator().showLine();
            if ((!getMConfig().getHasSpecialLine() || iShowLine < this.maxLine - 1 || next2.getShowOnSpecialLineIfNeed()) && next2.getLocator().showLine() < this.maxLine && !next2.getLocator().isLate(danmakuTime) && !next2.getLocator().isOut(danmakuTime)) {
                this.boundary.put(Integer.valueOf(next2.getLocator().showLine()), next2);
            } else {
                hideDanmakus.add(next2);
                it2.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x018e  */
    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void typeset(com.bytedance.common.ultra.danmaku.core.DanmakuTime r30, long r31, java.util.List<com.bytedance.common.ultra.danmaku.model.IDanmakuItem> r33) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.ultra.danmaku.layer.RLScrollLayer.typeset(com.bytedance.common.ultra.danmaku.core.DanmakuTime, long, java.util.List):void");
    }

    @Override // com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer
    public void typesetBatch(DanmakuTime begin, DanmakuTime end, long j, long j2, List<? extends IDanmakuItem> data, List<IDanmakuItem> acceptDanmakus) {
        Intrinsics.checkNotNullParameter(begin, "begin");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(acceptDanmakus, "acceptDanmakus");
        ListIterator<? extends IDanmakuItem> listIterator = data.listIterator();
        for (DanmakuTime danmakuTime : begin.getStepList(end, j2)) {
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                IDanmakuItem next = listIterator.next();
                if (next.getShowTime() <= danmakuTime.getVideoTime() + DanmakuGlobalConfig.Companion.getInstance().getDanmakuDisplayAheadTime()) {
                    if (!next.getPosting()) {
                        this.syncPriorityBuffer.add(next);
                    }
                } else {
                    listIterator.previous();
                    break;
                }
            }
            if (this.syncPriorityBuffer.isEmpty() && !listIterator.hasNext()) {
                return;
            }
            if (!this.syncPriorityBuffer.isEmpty()) {
                typeset(danmakuTime, j, acceptDanmakus);
            }
        }
    }
}
