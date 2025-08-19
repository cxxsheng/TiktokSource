package com.tt.miniapp.monitor.performance.task;

import android.os.Handler;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.utils.GpuUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GpuMonitorTask extends BaseMonitorTask {
    private final PerformanceEntity.GpuInfo getGpuInfo() throws IOException {
        PerformanceEntity.GpuInfo gpuInfo = new PerformanceEntity.GpuInfo();
        double gpuUsage = GpuUtil.INSTANCE.getGpuUsage(false);
        if (gpuUsage >= 0.0d) {
            gpuInfo.gpuUsage = gpuUsage;
        }
        double byteGpu = GraphicsMonitor.getByteGpu();
        if (byteGpu >= 0.0d) {
            gpuInfo.gpuLoad = byteGpu;
        }
        return gpuInfo;
    }

    @Override // com.tt.miniapp.monitor.performance.task.BaseMonitorTask
    public void collect(final PerfMonitor.MonitorScene monitorScene) {
        PerfMonitor.InnerPerformanceListener innerPerformanceListener = this.mListener;
        if (innerPerformanceListener != null) {
            innerPerformanceListener.onPerfData(getGpuInfo());
        }
        if (checkPollingState()) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.monitor.performance.task.GpuMonitorTask.collect.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GpuMonitorTask.this.collect(monitorScene);
                }
            }, getTimeInterval());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GpuMonitorTask(BdpAppContext appContext, Handler handler, int[] interval) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(interval, "interval");
        this.mHandler = handler;
        this.mIntervalConfig = interval;
    }
}
