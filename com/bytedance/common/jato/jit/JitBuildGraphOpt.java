package com.bytedance.common.jato.jit;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class JitBuildGraphOpt {
    public static native void nativeSsaRedundantPhiEliminationOpt();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void ssaRedundantPhiEliminationOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        nativeSsaRedundantPhiEliminationOpt();
    }
}
