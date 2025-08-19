package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class SqliteOpt {
    public static native void unixFileControlOptInternal();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void unixFileControlOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        unixFileControlOptInternal();
    }
}
