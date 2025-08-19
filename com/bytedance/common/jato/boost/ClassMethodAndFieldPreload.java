package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class ClassMethodAndFieldPreload {
    public static native void optimizeInternal();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void optimize() {
        if (!Process.is64Bit()) {
            return;
        }
        optimizeInternal();
    }
}
