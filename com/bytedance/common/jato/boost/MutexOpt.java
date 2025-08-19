package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class MutexOpt {
    public static native void exclusiveLockSpinOptInternal(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void exclusiveLockSpinOpt(int i) {
        if (!Process.is64Bit()) {
            return;
        }
        exclusiveLockSpinOptInternal(i);
    }
}
