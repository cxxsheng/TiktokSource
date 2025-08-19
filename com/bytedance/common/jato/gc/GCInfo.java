package com.bytedance.common.jato.gc;

/* loaded from: classes49.dex */
public class GCInfo {
    public static volatile int inited = -1;

    public static native long nativeGetCapacity();

    public static native double nativeGetForegroundHeapGrowthMultiplier();

    public static native long nativeGetGrowthLimit();

    public static native long nativeGetInitialHeapSize();

    public static native long nativeGetLargeObjectThreshold();

    public static native int nativeGetLastGCCause();

    public static native int nativeGetLastGCType();

    public static native long nativeGetMaxFree();

    public static native long nativeGetMinFree();

    public static native int nativeGetNextGCType();

    public static native long nativeGetStopForNativeAllocs();

    public static native long nativeGetTargetFootprint();

    public static native double nativeGetTargetUtilization();

    public static native long nativeGetTotalPausedTime();

    public static native long nativeGetTotalWaitTime();

    public static native boolean nativeInit(long j);

    public static native boolean nativeSetForegroundHeapGrowthMultiplier(double d);

    public static native boolean nativeSetMaxFree(long j);

    public static native boolean nativeSetMinFree(long j);

    public static native boolean nativeSetNextGCType(int i);

    public static native boolean nativeSetStopForNativeAllocs(long j);

    public static native boolean nativeSetTargetFootprint(long j);

    public static native boolean nativeSetTargetUtilization(double d);

    public static long getCapacity() {
        init();
        return nativeGetCapacity();
    }

    public static double getForegroundHeapGrowthMultiplier() {
        init();
        return nativeGetForegroundHeapGrowthMultiplier();
    }

    public static long getGrowthLimit() {
        init();
        return nativeGetGrowthLimit();
    }

    public static long getInitialHeapSize() {
        init();
        return nativeGetInitialHeapSize();
    }

    public static long getLargeObjectThreshold() {
        init();
        return nativeGetLargeObjectThreshold();
    }

    public static int getLastGCCause() {
        init();
        return nativeGetLastGCCause();
    }

    public static int getLastGCType() {
        init();
        return nativeGetLastGCType();
    }

    public static long getMaxFree() {
        init();
        return nativeGetMaxFree();
    }

    public static long getMinFree() {
        init();
        return nativeGetMinFree();
    }

    public static int getNextGCType() {
        init();
        return nativeGetNextGCType();
    }

    public static long getStopForNativeAllocs() {
        init();
        return nativeGetStopForNativeAllocs();
    }

    public static long getTargetFootprint() {
        init();
        return nativeGetTargetFootprint();
    }

    public static double getTargetUtilization() {
        init();
        return nativeGetTargetUtilization();
    }

    public static long getTotalPausedTime() {
        init();
        return nativeGetTotalPausedTime();
    }

    public static long getTotalWaitTime() {
        init();
        return nativeGetTotalWaitTime();
    }

    public static boolean init() {
        int i = 0;
        boolean z = false;
        if (inited != -1) {
            if (inited != 1) {
                return false;
            }
            return true;
        }
        synchronized (GCInfo.class) {
            if (inited != -1) {
                if (inited == 1) {
                    z = true;
                }
                return z;
            }
            boolean zNativeInit = nativeInit(Runtime.getRuntime().maxMemory());
            if (zNativeInit) {
                i = 1;
            }
            inited = i;
            return zNativeInit;
        }
    }

    public static boolean setForegroundHeapGrowthMultiplier(double d) {
        init();
        return nativeSetForegroundHeapGrowthMultiplier(d);
    }

    public static boolean setMaxFree(long j) {
        init();
        return nativeSetMaxFree(j);
    }

    public static boolean setMinFree(long j) {
        init();
        return nativeSetMinFree(j);
    }

    public static boolean setNextGCType(int i) {
        init();
        return nativeSetNextGCType(i);
    }

    public static boolean setStopForNativeAllocs(long j) {
        init();
        return nativeSetStopForNativeAllocs(j);
    }

    public static boolean setTargetFootprint(long j) {
        init();
        return nativeSetTargetFootprint(j);
    }

    public static boolean setTargetUtilization(double d) {
        init();
        return nativeSetTargetUtilization(d);
    }
}
