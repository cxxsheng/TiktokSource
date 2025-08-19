package com.ttnet.org.chromium.base.jank_tracker;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class JankReportingRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public final boolean mIsStartingTracking;
    public final FrameMetricsStore mMetricsStore;
    public final int mScenario;

    @Override // java.lang.Runnable
    public void run() {
        if (this.mIsStartingTracking) {
            this.mMetricsStore.startTrackingScenario(this.mScenario);
            return;
        }
        FrameMetrics frameMetricsStopTrackingScenario = this.mMetricsStore.stopTrackingScenario(this.mScenario);
        if (frameMetricsStopTrackingScenario == null || frameMetricsStopTrackingScenario.timestampsNs.length == 0) {
            return;
        }
        JankMetricUMARecorderJni.get();
        JankMetricUMARecorder.recordJankMetricsToUMA(JankMetricCalculator.calculateJankMetrics(frameMetricsStopTrackingScenario), this.mScenario);
    }

    public JankReportingRunnable(FrameMetricsStore frameMetricsStore, int i, boolean z) {
        this.mMetricsStore = frameMetricsStore;
        this.mScenario = i;
        this.mIsStartingTracking = z;
    }
}
