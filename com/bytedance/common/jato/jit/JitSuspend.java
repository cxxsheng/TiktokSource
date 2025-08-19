package com.bytedance.common.jato.jit;

import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;

/* loaded from: classes.dex */
public class JitSuspend {
    public static volatile boolean sInited;

    public static native long getJitDumpNativeMethod();

    public static native void nativeBegin();

    public static native void nativeEnableJitDump(int i);

    public static native void nativeEnd();

    public static native boolean nativeInit();

    public static boolean isDisabled() {
        return new File("/data/local/tmp/disable-scoped-jit").exists();
    }

    public static synchronized void begin() {
        if (sInited && !isDisabled()) {
            nativeBegin();
        }
    }

    public static synchronized void end() {
        if (sInited && !isDisabled()) {
            nativeEnd();
        }
    }

    public static synchronized void init() {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (!JatoNativeLoader.loadLibrary()) {
                return;
            }
            if (sInited) {
            } else {
                sInited = nativeInit();
            }
        }
    }

    public static synchronized void enableJitDump(int i) {
        if (sInited && !isDisabled()) {
            nativeEnableJitDump(i);
        }
    }
}
