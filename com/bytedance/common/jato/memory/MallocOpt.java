package com.bytedance.common.jato.memory;

import X.C1278190jG2;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class MallocOpt {
    public static boolean sJeTcacheOptimized;
    public static final Object sJeOptLock = new Object();
    public static boolean sScuTcacheOptimized = false;
    public static final Object sScuOptLock = new Object();
    public static boolean sTcacheGCOptimized = false;
    public static final Object sTcacheGCOptLock = new Object();

    public static native void nativeOptJeTcache(boolean z);

    public static native void nativeOptScudoTsd(int i);

    public static native void nativeOptTcacheGC(int i, int i2);

    public static void optJeTcache(boolean z) {
        synchronized (sJeOptLock) {
            if (sJeTcacheOptimized) {
                return;
            }
            sJeTcacheOptimized = true;
            if (!JatoNativeLoader.loadLibrary()) {
                return;
            }
            C1278190jG2.LIZ();
            nativeOptJeTcache(z);
        }
    }

    public static void optScuTsd(int i) {
        synchronized (sScuOptLock) {
            if (sScuTcacheOptimized) {
                return;
            }
            sScuTcacheOptimized = true;
            if (!JatoNativeLoader.loadLibrary()) {
                return;
            }
            C1278190jG2.LIZ();
            nativeOptScudoTsd(i);
        }
    }

    public static void optTcacheGC(int i, int i2) {
        synchronized (sTcacheGCOptLock) {
            if (sTcacheGCOptimized) {
                return;
            }
            sTcacheGCOptimized = true;
            if (!JatoNativeLoader.loadLibrary()) {
                return;
            }
            C1278190jG2.LIZ();
            nativeOptTcacheGC(i, i2);
        }
    }
}
