package com.ttnet.org.chromium.base.jank_tracker;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ttnet.org.chromium.base.TraceEvent;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class JankReportingScheduler {
    public final FrameMetricsStore mFrameMetricsStore;
    public Handler mHandler;
    public HandlerThread mHandlerThread;
    public final Runnable mPeriodicMetricReporter = new Runnable() { // from class: com.ttnet.org.chromium.base.jank_tracker.JankReportingScheduler.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            JankReportingScheduler.this.finishTrackingScenario(1);
            if (JankReportingScheduler.this.mIsPeriodicReporterLooping.get()) {
                JankReportingScheduler.this.startTrackingScenario(1);
                JankReportingScheduler.this.getOrCreateHandler().postDelayed(JankReportingScheduler.this.mPeriodicMetricReporter, 30000L);
            }
        }
    };
    public final AtomicBoolean mIsPeriodicReporterLooping = new AtomicBoolean(false);

    public void startReportingPeriodicMetrics() {
        if (this.mIsPeriodicReporterLooping.getAndSet(true)) {
            return;
        }
        startTrackingScenario(1);
        getOrCreateHandler().postDelayed(this.mPeriodicMetricReporter, 30000L);
    }

    public void stopReportingPeriodicMetrics() {
        if (!this.mIsPeriodicReporterLooping.getAndSet(false)) {
            return;
        }
        QmiHandler.removeCallbacks2(getOrCreateHandler(), this.mPeriodicMetricReporter);
        getOrCreateHandler().post(this.mPeriodicMetricReporter);
    }

    public Handler getOrCreateHandler() {
        if (this.mHandler == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Jank-Tracker");
            this.mHandlerThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.mHandlerThread.getLooper());
            QmiHandler.setName2(transmitHandler, "JankReportingScheduler_getOrCreateHandler_mHandler");
            this.mHandler = transmitHandler;
        }
        return this.mHandler;
    }

    public JankReportingScheduler(FrameMetricsStore frameMetricsStore) {
        this.mFrameMetricsStore = frameMetricsStore;
    }

    public void finishTrackingScenario(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JankCUJ:");
        sb.append(JankMetricUMARecorder.scenarioToString(i));
        TraceEvent.finishAsync(StringBuilderCache.release(sb), i + 84186319646187624L);
        getOrCreateHandler().post(new JankReportingRunnable(this.mFrameMetricsStore, i, false));
    }

    public void startTrackingScenario(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JankCUJ:");
        sb.append(JankMetricUMARecorder.scenarioToString(i));
        TraceEvent.startAsync(StringBuilderCache.release(sb), i + 84186319646187624L);
        getOrCreateHandler().post(new JankReportingRunnable(this.mFrameMetricsStore, i, true));
    }
}
