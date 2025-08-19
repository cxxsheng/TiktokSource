package com.ss.ugc.android.smartscan;

import com.ss.ugc.android.smartscan.jni.SmartScanLogger;
import com.ss.ugc.android.smartscan.jni.SmartScanLoggerListener;

/* loaded from: classes32.dex */
public final class SmartScanLog {
    public static final SmartScanLog INSTANCE = new SmartScanLog();
    public static SmartScanLoggerListener logger;

    public final SmartScanLoggerListener getLogger() {
        return logger;
    }

    static {
        SmartScanLibraryLoader.INSTANCE.loadLibrary();
    }

    public final void setLogger(SmartScanLoggerListener smartScanLoggerListener) {
        logger = smartScanLoggerListener;
        SmartScanLogger.obtain().setDelegate(logger);
    }
}
