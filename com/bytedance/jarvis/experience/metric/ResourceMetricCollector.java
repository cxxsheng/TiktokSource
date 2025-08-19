package com.bytedance.jarvis.experience.metric;

/* loaded from: classes21.dex */
public class ResourceMetricCollector {
    public static native void nativeGetMallocInfo(long[] jArr);

    public static native void nativeGetResourceUsage(long[] jArr);

    public static native int nativeGetThreadCpuAffinity(int i);

    public static void getMallocInfo(long[] jArr) {
        if (SoLoader.hasInitialized()) {
            nativeGetMallocInfo(jArr);
        }
    }

    public static void getResourceUsage(long[] jArr) {
        if (SoLoader.hasInitialized()) {
            nativeGetResourceUsage(jArr);
        }
    }

    public static int getThreadCpuAffinity(int i) {
        if (SoLoader.hasInitialized()) {
            return nativeGetThreadCpuAffinity(i);
        }
        return -1;
    }
}
