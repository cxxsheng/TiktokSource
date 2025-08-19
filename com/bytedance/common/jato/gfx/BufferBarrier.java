package com.bytedance.common.jato.gfx;

import com.bytedance.common.jato.JatoNativeLoader;
import java.io.File;

/* loaded from: classes49.dex */
public class BufferBarrier {
    public static volatile boolean sDebug;
    public static volatile boolean sInited;

    public static native void nativeBegin();

    public static native void nativeEnd();

    public static native void nativeHookLogs();

    public static native boolean nativeInit();

    public static void hookLogs() {
        sDebug = true;
        nativeHookLogs();
    }

    public static synchronized void keepBuffers() {
        if (!sInited) {
            return;
        }
        nativeBegin();
    }

    public static synchronized void releaseBuffers() {
        if (!sInited) {
            return;
        }
        nativeEnd();
    }

    public static synchronized void init() {
        if (!JatoNativeLoader.loadLibrary()) {
            return;
        }
        if (sInited) {
            return;
        }
        if (new File("/data/local/tmp/barrier_disable").exists()) {
            return;
        }
        sInited = nativeInit();
        if (new File("/data/local/tmp/barrier_logs").exists()) {
            hookLogs();
        }
    }
}
