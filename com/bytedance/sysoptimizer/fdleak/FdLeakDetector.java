package com.bytedance.sysoptimizer.fdleak;

import android.app.Application;
import com.bytedance.sysoptimizer.fdleak.impl.FdTrackerImpl;

/* loaded from: classes21.dex */
public class FdLeakDetector {
    public static FdTrackerImpl impl = new FdTrackerImpl();

    public static void stop() {
        impl.stop();
    }

    public void updateConfig(TrackerConfig trackerConfig) {
        impl.updateConfig(trackerConfig);
    }

    public static void start(Application application, TrackerConfig trackerConfig) {
        impl.start(application, trackerConfig);
    }
}
