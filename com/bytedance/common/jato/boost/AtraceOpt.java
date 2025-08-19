package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class AtraceOpt {
    public static native void paletteTraceEnabledOptInternal();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void paletteTraceEnabledOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        paletteTraceEnabledOptInternal();
    }
}
