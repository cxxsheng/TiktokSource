package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class SignalStackOpt {
    public static native void signalStackOptInternal();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void signalStackOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        signalStackOptInternal();
    }
}
