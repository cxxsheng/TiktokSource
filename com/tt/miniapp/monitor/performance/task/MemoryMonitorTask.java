package com.tt.miniapp.monitor.performance.task;

import android.app.Activity;
import android.os.Handler;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.utils.MemoryUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.PerfMonitor;

/* loaded from: classes4.dex */
public class MemoryMonitorTask extends BaseMonitorTask {
    private PerformanceEntity.MemoryInfo getMemoryInfo() {
        Activity currentActivity;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            currentActivity = null;
        } else {
            currentActivity = bdpAppContext.getCurrentActivity();
        }
        return MemoryUtil.getMemoryInfo(currentActivity);
    }

    @Override // com.tt.miniapp.monitor.performance.task.BaseMonitorTask
    public void collect(final PerfMonitor.MonitorScene monitorScene) {
        PerformanceEntity.MemoryInfo memoryInfo;
        PerfMonitor.InnerPerformanceListener innerPerformanceListener = this.mListener;
        if (innerPerformanceListener != null && (memoryInfo = getMemoryInfo()) != null) {
            innerPerformanceListener.onPerfData(memoryInfo);
        }
        if (checkPollingState()) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.monitor.performance.task.MemoryMonitorTask.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MemoryMonitorTask.this.collect(monitorScene);
                }
            }, getTimeInterval());
        }
    }

    public MemoryMonitorTask(BdpAppContext bdpAppContext, Handler handler, int[] iArr) {
        super(bdpAppContext);
        this.mHandler = handler;
        this.mIntervalConfig = iArr;
    }
}
