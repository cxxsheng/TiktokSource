package com.bytedance.sysmonitor.raphael;

import X.C1263180irp;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class Raphael {
    public static int ALLOC_LEAK_1_MODE = 196608;
    public static int ALLOC_LEAK_2_MODE = 262144;
    public static int ALLOC_LEAK_MODE = 65536;
    public static int ALLOC_NO_MODE = 0;
    public static int ALLOC_ONLY_MODE = 131072;
    public static int FUNC_ALLOC_MODE = 0;
    public static int FUNC_MAP64_MODE = 1048576;
    public static int UNWIND_TYPE_NATIVE = 0;
    public static int UNWIND_TYPE_NATIVE_JAVA = 16777216;
    public static AtomicBoolean sIsRunning = new AtomicBoolean(false);

    public static native void get_mallinfo(long[] jArr);

    public static native void nPrint(String str);

    public static native void nStart(int i, String str, String str2, long j);

    public static native void nStop();

    public static void stop() {
        if (sIsRunning.compareAndSet(true, false)) {
            nStop();
        }
    }

    public static C1263180irp getMallocInfo() {
        C1263180irp c1263180irp = new C1263180irp();
        long[] jArr = new long[4];
        get_mallinfo(jArr);
        c1263180irp.LIZ = jArr[0];
        return c1263180irp;
    }

    public static void print(String str) {
        if (sIsRunning.get()) {
            nPrint(str);
        }
    }

    public static synchronized void start(int i, String str, String str2, long j) {
        if (sIsRunning.compareAndSet(false, true)) {
            nStart(i, str, str2, j);
        }
    }
}
