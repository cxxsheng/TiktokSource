package com.bytedance.common.jato.dex;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class DexTypeLookupTableOpt {
    public static native void lookupOptInternal();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void lookupOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        lookupOptInternal();
    }
}
