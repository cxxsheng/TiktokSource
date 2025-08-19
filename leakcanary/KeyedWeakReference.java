package leakcanary;

import X.C1269240j1b;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes21.dex */
public final class KeyedWeakReference extends WeakReference<Object> {
    public static final C1269240j1b Companion = new Object() { // from class: X.0j1b
    };
    public static volatile long heapDumpUptimeMillis;
    public final String key;
    public final String name;
    public volatile long retainedUptimeMillis;
    public final long watchUptimeMillis;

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

    public final long getRetainedUptimeMillis() {
        return this.retainedUptimeMillis;
    }

    public final long getWatchUptimeMillis() {
        return this.watchUptimeMillis;
    }

    public final void setRetainedUptimeMillis(long j) {
        this.retainedUptimeMillis = j;
    }

    public KeyedWeakReference(Object obj, String str, String str2, long j, ReferenceQueue<Object> referenceQueue) {
        super(obj, referenceQueue);
        this.key = str;
        this.name = str2;
        this.watchUptimeMillis = j;
        this.retainedUptimeMillis = -1L;
    }
}
