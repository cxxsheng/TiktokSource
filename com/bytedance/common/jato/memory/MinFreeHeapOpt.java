package com.bytedance.common.jato.memory;

import android.os.Build;
import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes.dex */
public class MinFreeHeapOpt {
    public static native void nativeSetMinFreeHeapPecent(double d);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void setOOMEFreeHeapThreshold(double d) {
        if (Build.VERSION.SDK_INT <= 30 || !Process.is64Bit()) {
            return;
        }
        nativeSetMinFreeHeapPecent(d);
    }
}
