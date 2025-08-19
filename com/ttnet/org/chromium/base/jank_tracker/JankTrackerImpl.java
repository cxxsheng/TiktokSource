package com.ttnet.org.chromium.base.jank_tracker;

import android.app.Activity;
import android.os.Build;

/* loaded from: classes3.dex */
public class JankTrackerImpl implements JankTracker {
    public static final boolean IS_TRACKING_ENABLED;
    public final JankActivityTracker mActivityTracker;
    public final JankReportingScheduler mReportingScheduler;

    static {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = true;
        } else {
            z = false;
        }
        IS_TRACKING_ENABLED = z;
    }

    public void destroy() {
        if (!IS_TRACKING_ENABLED) {
            return;
        }
        this.mActivityTracker.destroy();
    }

    @Override // com.ttnet.org.chromium.base.jank_tracker.JankTracker
    public void finishTrackingScenario(int i) {
        if (!IS_TRACKING_ENABLED) {
            return;
        }
        this.mReportingScheduler.finishTrackingScenario(i);
    }

    @Override // com.ttnet.org.chromium.base.jank_tracker.JankTracker
    public void startTrackingScenario(int i) {
        if (!IS_TRACKING_ENABLED) {
            return;
        }
        this.mReportingScheduler.startTrackingScenario(i);
    }

    public JankTrackerImpl(Activity activity) {
        if (!IS_TRACKING_ENABLED) {
            this.mActivityTracker = null;
            this.mReportingScheduler = null;
            return;
        }
        FrameMetricsStore frameMetricsStore = new FrameMetricsStore();
        FrameMetricsListener frameMetricsListener = new FrameMetricsListener(frameMetricsStore);
        this.mReportingScheduler = new JankReportingScheduler(frameMetricsStore);
        JankActivityTracker jankActivityTracker = new JankActivityTracker(activity, frameMetricsListener, this.mReportingScheduler);
        this.mActivityTracker = jankActivityTracker;
        jankActivityTracker.initialize();
    }
}
