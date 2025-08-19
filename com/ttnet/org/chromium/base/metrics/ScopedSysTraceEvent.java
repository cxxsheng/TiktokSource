package com.ttnet.org.chromium.base.metrics;

import android.os.Trace;

/* loaded from: classes45.dex */
public class ScopedSysTraceEvent implements AutoCloseable {
    @Override // java.lang.AutoCloseable
    public void close() {
        Trace.endSection();
    }

    public ScopedSysTraceEvent(String str) {
        Trace.beginSection(str);
    }

    public static ScopedSysTraceEvent scoped(String str) {
        return new ScopedSysTraceEvent(str);
    }
}
