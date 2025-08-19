package com.bytedance.common.jato.view.dump;

import androidx.core.util.Pools;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;

/* loaded from: classes47.dex */
public class RenderMetrics {
    public static Pools.Pool<RenderMetrics> pool = new Pools.SynchronizedPool(20);
    public final FrameInfo frameInfo = new FrameInfo();
    public final ViewInfo viewInfo = new ViewInfo();
    public final CanvasInfo canvasInfo = new CanvasInfo();

    public void release() {
        pool.release(this);
    }

    public static RenderMetrics obtain() {
        RenderMetrics renderMetricsAcquire = pool.acquire();
        if (renderMetricsAcquire == null) {
            return new RenderMetrics();
        }
        return renderMetricsAcquire;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderMetrics{frameInfo=");
        sb.append(this.frameInfo);
        sb.append('\n');
        sb.append(", viewInfo=");
        sb.append(this.viewInfo);
        sb.append('\n');
        sb.append(", canvasInfo=");
        sb.append(this.canvasInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static class CanvasInfo {
        public long bitmapSize;
        public final int[] data = new int[CanvasOpType.canvasOpMax.index];
        public long textSize;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CanvasInfo{bitmapSize=");
            sb2.append(this.bitmapSize);
            sb2.append(", textSize=");
            sb2.append(this.textSize);
            sb2.append(", ");
            sb.append(StringBuilderCache.release(sb2));
            int i = 2;
            while (true) {
                int[] iArr = this.data;
                if (i < iArr.length) {
                    if (iArr[i] > 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(", ");
                        sb3.append(CanvasOpType.values()[i]);
                        sb3.append("=");
                        sb3.append(this.data[i]);
                        sb.append(StringBuilderCache.release(sb3));
                    }
                    i++;
                } else {
                    sb.append('}');
                    return sb.toString();
                }
            }
        }
    }

    public void reset() {
        FrameInfo frameInfo = this.frameInfo;
        frameInfo.totalDuration = 0L;
        frameInfo.totalCount = 0;
        frameInfo.inputCount = 0;
        frameInfo.frameInterval = 0L;
        frameInfo.inputWaitDuration = 0L;
        frameInfo.inputDuration = 0L;
        frameInfo.animationDuration = 0L;
        frameInfo.traversalDuration = 0L;
        frameInfo.drawUIDuration = 0L;
        frameInfo.syncWaitDuration = 0L;
        frameInfo.syncDuration = 0L;
        frameInfo.commandDuration = 0L;
        frameInfo.gpuDuration = 0L;
        frameInfo.queueBufferDuration = 0L;
        frameInfo.dequeueBufferDuration = 0L;
        frameInfo.swapBuffersDuration = 0L;
        ViewInfo viewInfo = this.viewInfo;
        viewInfo.viewCount = 0;
        viewInfo.viewChildrenDuration = 0L;
        viewInfo.viewSelfDuration = 0L;
        viewInfo.viewTotalDuration = 0L;
        int i = 0;
        while (true) {
            int[] iArr = this.viewInfo.viewData;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = 0;
            i++;
        }
        CanvasInfo canvasInfo = this.canvasInfo;
        canvasInfo.bitmapSize = 0L;
        canvasInfo.textSize = 0L;
        int i2 = 0;
        while (true) {
            int[] iArr2 = this.canvasInfo.data;
            if (i2 < iArr2.length) {
                iArr2[i2] = 0;
                i2++;
            } else {
                return;
            }
        }
    }

    public static class FrameInfo {
        public long animationDuration;
        public long commandDuration;
        public long dequeueBufferDuration;
        public long drawUIDuration;
        public long frameInterval;
        public long gpuDuration;
        public int inputCount;
        public long inputDuration;
        public long inputWaitDuration;
        public long queueBufferDuration;
        public long swapBuffersDuration;
        public long syncDuration;
        public long syncWaitDuration;
        public int totalCount;
        public long totalDuration;
        public long traversalDuration;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FrameInfo{totalDuration=");
            sb.append(this.totalDuration);
            sb.append(", totalCount=");
            sb.append(this.totalCount);
            sb.append(", inputCount=");
            sb.append(this.inputCount);
            sb.append(", frameInterval=");
            sb.append(this.frameInterval);
            sb.append(", inputWaitDuration=");
            sb.append(this.inputWaitDuration);
            sb.append(", inputDuration=");
            sb.append(this.inputDuration);
            sb.append(", animationDuration=");
            sb.append(this.animationDuration);
            sb.append(", traversalDuration=");
            sb.append(this.traversalDuration);
            sb.append(", drawUIDuration=");
            sb.append(this.drawUIDuration);
            sb.append(", syncWaitDuration=");
            sb.append(this.syncWaitDuration);
            sb.append(", syncDuration=");
            sb.append(this.syncDuration);
            sb.append(", commandDuration=");
            sb.append(this.commandDuration);
            sb.append(", gpuDuration=");
            sb.append(this.gpuDuration);
            sb.append(", queueBufferDuration=");
            sb.append(this.queueBufferDuration);
            sb.append(", dequeueBufferDuration=");
            sb.append(this.dequeueBufferDuration);
            sb.append(", swapBuffersDuration=");
            sb.append(this.swapBuffersDuration);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class ViewInfo {
        public long viewChildrenDuration;
        public int viewCount;
        public final int[] viewData = new int[RenderOpType.nSetAllowForceDark.index() + 1];
        public long viewSelfDuration;
        public long viewTotalDuration;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ViewInfo{viewCount=");
            sb2.append(this.viewCount);
            sb2.append(", viewChildrenDuration=");
            sb2.append(this.viewChildrenDuration);
            sb2.append(", viewSelfDuration=");
            sb2.append(this.viewSelfDuration);
            sb2.append(", viewTotalDuration=");
            sb2.append(this.viewTotalDuration);
            sb.append(StringBuilderCache.release(sb2));
            int i = 0;
            while (true) {
                int[] iArr = this.viewData;
                if (i < iArr.length) {
                    if (iArr[i] > 0) {
                        RenderOpType renderOpType = RenderOpType.unknownRenderType;
                        if (i < renderOpType.index()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(", ");
                            sb3.append(RenderLifeType.values()[i]);
                            sb3.append("=");
                            sb3.append(this.viewData[i]);
                            sb.append(StringBuilderCache.release(sb3));
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(", ");
                            sb4.append(RenderOpType.values()[i - renderOpType.index()]);
                            sb4.append("=");
                            sb4.append(this.viewData[i]);
                            sb.append(StringBuilderCache.release(sb4));
                        }
                    }
                    i++;
                } else {
                    sb.append('}');
                    return sb.toString();
                }
            }
        }
    }

    public static RenderMetrics obtain(ByteBuffer byteBuffer) {
        RenderMetrics renderMetricsObtain = obtain();
        renderMetricsObtain.parse(byteBuffer);
        return renderMetricsObtain;
    }

    public void parse(ByteBuffer byteBuffer) {
        this.frameInfo.totalDuration = byteBuffer.getLong();
        this.frameInfo.totalCount = (int) byteBuffer.getLong();
        this.frameInfo.inputCount = (int) byteBuffer.getLong();
        this.frameInfo.frameInterval = byteBuffer.getLong();
        this.frameInfo.inputWaitDuration = byteBuffer.getLong();
        this.frameInfo.inputDuration = byteBuffer.getLong();
        this.frameInfo.animationDuration = byteBuffer.getLong();
        this.frameInfo.traversalDuration = byteBuffer.getLong();
        this.frameInfo.drawUIDuration = byteBuffer.getLong();
        this.frameInfo.syncWaitDuration = byteBuffer.getLong();
        this.frameInfo.syncDuration = byteBuffer.getLong();
        this.frameInfo.commandDuration = byteBuffer.getLong();
        this.frameInfo.gpuDuration = byteBuffer.getLong();
        this.frameInfo.queueBufferDuration = byteBuffer.getLong();
        this.frameInfo.dequeueBufferDuration = byteBuffer.getLong();
        this.frameInfo.swapBuffersDuration = byteBuffer.getLong();
        this.viewInfo.viewCount = (int) byteBuffer.getLong();
        this.viewInfo.viewChildrenDuration = byteBuffer.getLong();
        this.viewInfo.viewSelfDuration = byteBuffer.getLong();
        this.viewInfo.viewTotalDuration = byteBuffer.getLong();
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.viewInfo.viewData;
            if (i2 >= iArr.length) {
                break;
            }
            iArr[i2] = byteBuffer.getInt();
            i2++;
        }
        while (true) {
            CanvasInfo canvasInfo = this.canvasInfo;
            int[] iArr2 = canvasInfo.data;
            if (i < iArr2.length) {
                iArr2[i] = (int) byteBuffer.getLong();
                i++;
            } else {
                canvasInfo.bitmapSize = iArr2[CanvasOpType.drawBitmapSize.index];
                canvasInfo.textSize = iArr2[CanvasOpType.drawTextSize.index];
                return;
            }
        }
    }
}
