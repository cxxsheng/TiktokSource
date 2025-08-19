package com.lynx.tasm.fluency;

import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxEnvKey;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes46.dex */
public class FluencySample {
    public static final AtomicBoolean sCheckUpdate = new AtomicBoolean(true);
    public static boolean sEnable = false;
    public static boolean sForceEnable = false;

    public static native void nativeNeedCheckFluencyEnable();

    public static native void nativeSetFluencySample(boolean z);

    public static void needCheckUpdate() {
        sCheckUpdate.set(true);
        nativeNeedCheckFluencyEnable();
    }

    public static boolean isEnable() {
        if (sForceEnable) {
            return true;
        }
        if (sCheckUpdate.compareAndSet(true, false)) {
            sEnable = LynxEnv.getBooleanFromExternalEnv(LynxEnvKey.ENABLE_FLUENCY_TRACE, false);
        }
        return sEnable;
    }

    public static void setEnable(boolean z) {
        sForceEnable = z;
        nativeSetFluencySample(z);
    }
}
