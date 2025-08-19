package com.tt.miniapp.monitor.performance.task;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.monitor.performance.PerfMonitor;

/* loaded from: classes4.dex */
public abstract class BaseMonitorTask {
    public BdpAppContext mAppContext;
    public Handler mHandler;
    public int[] mIntervalConfig;
    public int mIntervalIndex;
    public PerfMonitor.InnerPerformanceListener mListener;
    public volatile boolean mStopped;

    public abstract void collect(PerfMonitor.MonitorScene monitorScene);

    public void stop() {
        this.mStopped = true;
        this.mAppContext = null;
        this.mListener = null;
    }

    public long getTimeInterval() {
        int i;
        int[] iArr = this.mIntervalConfig;
        if (iArr == null) {
            return 0L;
        }
        int i2 = this.mIntervalIndex;
        if (i2 < iArr.length) {
            this.mIntervalIndex = i2 + 1;
            i = iArr[i2];
        } else {
            i = iArr[iArr.length - 1];
        }
        return i * 1000;
    }

    public boolean checkPollingState() {
        Handler handler;
        if (!this.mStopped && (handler = this.mHandler) != null && this.mIntervalConfig != null) {
            try {
                return ThreadMethodProxy.isAlive(ThreadMethodProxy.getLooperThread(handler.getLooper()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.ta.BaseMonitorTask", "checkPollingState", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BaseMonitorTask", e);
            }
        }
        return false;
    }

    public void setMonitorListener(PerfMonitor.InnerPerformanceListener innerPerformanceListener) {
        this.mListener = innerPerformanceListener;
    }

    public BaseMonitorTask(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
        bdpAppContext.addLifeObserver(new ILifecycleObserver() { // from class: com.tt.miniapp.monitor.performance.task.BaseMonitorTask.1
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    BaseMonitorTask.this.stop();
                }
            }
        });
    }
}
