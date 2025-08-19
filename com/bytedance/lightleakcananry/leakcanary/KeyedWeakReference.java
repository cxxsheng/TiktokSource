package com.bytedance.lightleakcananry.leakcanary;

import X.C1263640isZ;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes21.dex */
public final class KeyedWeakReference extends WeakReference<Object> {
    public static final C1263640isZ Companion = new Object() { // from class: X.0isZ
    };
    public static volatile long heapDumpUptimeMillis;
    public final String key;
    public final String name;
    public volatile long retainedUTCMillis;
    public final long watchUTCMillis;

    public static final long getHeapDumpUptimeMillis() {
        return heapDumpUptimeMillis;
    }

    public static final void setHeapDumpUptimeMillis(long j) {
        heapDumpUptimeMillis = j;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final long getRetainedUTCMillis() {
        return this.retainedUTCMillis;
    }

    public final long getWatchUTCMillis() {
        return this.watchUTCMillis;
    }

    public final void setRetainedUTCMillis(long j) {
        this.retainedUTCMillis = j;
    }

    public KeyedWeakReference(Object obj, String str, String str2, long j, ReferenceQueue<Object> referenceQueue) {
        super(obj, referenceQueue);
        this.key = str;
        this.name = str2;
        this.watchUTCMillis = j;
        this.retainedUTCMillis = -1L;
    }
}
