package com.ss.avframework.engine;

import com.ss.avframework.statics.StaticsReport;

/* loaded from: classes8.dex */
public class VideoFrameStatistics {
    public static native boolean nativeGetStaticsReport(StaticsReport staticsReport);

    public static native boolean nativeReset();

    public static void reset() {
        nativeReset();
    }

    public static boolean getStaticsReport(StaticsReport staticsReport) {
        return nativeGetStaticsReport(staticsReport);
    }
}
