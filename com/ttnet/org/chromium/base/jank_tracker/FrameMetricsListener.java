package com.ttnet.org.chromium.base.jank_tracker;

import android.view.Window;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class FrameMetricsListener implements Window.OnFrameMetricsAvailableListener {
    public final FrameMetricsStore mFrameMetricsStore;
    public final AtomicBoolean mIsRecording = new AtomicBoolean(false);

    public void setIsListenerRecording(boolean z) {
        this.mIsRecording.set(z);
    }

    public FrameMetricsListener(FrameMetricsStore frameMetricsStore) {
        this.mFrameMetricsStore = frameMetricsStore;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, android.view.FrameMetrics frameMetrics, int i) {
        if (!this.mIsRecording.get()) {
            return;
        }
        long metric = frameMetrics.getMetric(8);
        this.mFrameMetricsStore.addFrameMeasurement(frameMetrics.getMetric(10), metric, i);
    }
}
