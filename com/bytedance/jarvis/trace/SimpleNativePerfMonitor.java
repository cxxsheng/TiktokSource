package com.bytedance.jarvis.trace;

import X.AbstractC1239610iFo;
import X.AbstractC1260720inr;
import X.C1260530inY;
import X.C1260650ink;
import X.InterfaceC1239600iFn;
import X.InterfaceC1260670inm;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.jarvis.base.monitor.MonitorConfig;
import com.bytedance.jarvis.trace.util.JNIHook;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public abstract class SimpleNativePerfMonitor<T extends MonitorConfig, E extends AbstractC1239610iFo> extends AbstractC1260720inr<T, E> {
    public static final AtomicBoolean GLOBAL_HOOK_INITED = new AtomicBoolean();
    public long nativeCollectorPtr;

    public static native Object nativeCollectTicketRange(long j, long j2, long j3, boolean z);

    public static native Object nativeCollectTimeRange(long j, long j2, long j3);

    public static native long nativeCreateCollector(int i, long j, long[] jArr);

    public static native void nativeDestroyCollector(int i, long j);

    public static native Object nativeFlushCollectorBuffer(long j);

    public static native void nativeFlushCollectorBufferToFile(long j, String str, String str2);

    public static native void nativeFlushPartToFile(long j, String str, String str2, long j2, long j3);

    public static native void nativeFlushTimedPartToFile(long j, String str, String str2, long j2, long j3);

    public static native void nativeInitGlobalHook();

    public static native long nativeMark(long j);

    public static native void nativeStartCollectorAsync(long j, long[] jArr);

    public abstract long[] getAsyncConfigs();

    public abstract long getCollectorBufferCapacity();

    public abstract long[] getConfigs();

    public abstract int getType();

    public abstract E wrapNativeCollectResult(Object obj);

    @Override // X.AbstractC1260720inr
    public InterfaceC1260670inm onMark() {
        long j = this.nativeCollectorPtr;
        if (j != 0) {
            return new C1260650ink(nativeMark(j));
        }
        return new C1260650ink(0L);
    }

    @Override // X.AbstractC1260730ins
    public void stop() {
        if (this.nativeCollectorPtr != 0) {
            nativeDestroyCollector(getType(), this.nativeCollectorPtr);
            this.nativeCollectorPtr = 0L;
        }
    }

    @Override // X.AbstractC1260730ins
    public void onAsyncStart() {
        AtomicBoolean atomicBoolean = GLOBAL_HOOK_INITED;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (!atomicBoolean.get()) {
                    new C1260530inY();
                    int i = JNIHook.LIZ;
                    nativeInitGlobalHook();
                    atomicBoolean.set(true);
                    SystemClock.uptimeMillis();
                }
            }
        }
        long j = this.nativeCollectorPtr;
        if (j != 0) {
            nativeStartCollectorAsync(j, getAsyncConfigs());
        }
    }

    @Override // X.AbstractC1260730ins
    public void start() {
        if (this.nativeCollectorPtr == 0) {
            long jNativeCreateCollector = nativeCreateCollector(getType(), getCollectorBufferCapacity(), getConfigs());
            this.nativeCollectorPtr = jNativeCreateCollector;
            if (jNativeCreateCollector == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown collector type: ");
                sb.append(getType());
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
    }

    public SimpleNativePerfMonitor(Context context, boolean z) {
        super(context, z);
    }

    @Override // X.AbstractC1260720inr
    public void onFlush(String str, String str2) {
        long j = this.nativeCollectorPtr;
        if (j == 0) {
            return;
        }
        nativeFlushCollectorBufferToFile(j, str, str2);
    }

    @Override // X.AbstractC1260720inr
    public void onCollectTimeRange(InterfaceC1260670inm interfaceC1260670inm, long j, InterfaceC1239600iFn<E> interfaceC1239600iFn) {
        long j2 = this.nativeCollectorPtr;
        if (j2 != 0 && interfaceC1260670inm != null) {
            interfaceC1239600iFn.LIZ(wrapNativeCollectResult(nativeCollectTimeRange(j2, ((C1260650ink) interfaceC1260670inm).LIZ, j)));
        } else {
            interfaceC1239600iFn.LIZ(null);
        }
    }

    @Override // X.AbstractC1260720inr
    public void onFlushPart(String str, String str2, InterfaceC1260670inm interfaceC1260670inm, InterfaceC1260670inm interfaceC1260670inm2) {
        long j = this.nativeCollectorPtr;
        if (j != 0 && interfaceC1260670inm != null && interfaceC1260670inm2 != null) {
            nativeFlushPartToFile(j, str, str2, ((C1260650ink) interfaceC1260670inm).LIZ, ((C1260650ink) interfaceC1260670inm2).LIZ);
        }
    }

    @Override // X.AbstractC1260720inr
    public void onCollectTokenRange(InterfaceC1260670inm interfaceC1260670inm, InterfaceC1260670inm interfaceC1260670inm2, boolean z, InterfaceC1239600iFn<E> interfaceC1239600iFn) {
        long j = this.nativeCollectorPtr;
        if (j != 0 && interfaceC1260670inm != null && interfaceC1260670inm2 != null) {
            interfaceC1239600iFn.LIZ(wrapNativeCollectResult(nativeCollectTicketRange(j, ((C1260650ink) interfaceC1260670inm).LIZ, ((C1260650ink) interfaceC1260670inm2).LIZ, z)));
        } else {
            interfaceC1239600iFn.LIZ(null);
        }
    }

    @Override // X.AbstractC1260720inr
    public void onFlushPart(String str, String str2, InterfaceC1260670inm interfaceC1260670inm, long j) {
        long j2 = this.nativeCollectorPtr;
        if (j2 != 0 && interfaceC1260670inm != null) {
            nativeFlushTimedPartToFile(j2, str, str2, ((C1260650ink) interfaceC1260670inm).LIZ, j);
        }
    }
}
