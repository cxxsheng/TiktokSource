package com.bytedance.common.jato.debug;

import X.C1278190jG2;
import com.bytedance.common.jato.JatoNativeLoader;
import java.util.Objects;

/* loaded from: classes21.dex */
public class DebugOptimizer {
    public static boolean isInit;

    public static native void closeArtMethodExitHook();

    public static native void closeInstrumentationCrashFix();

    public static native void openArtMethodExitHook();

    public static native void openInstrumentationCrashFix();

    public static boolean openArtMethodExitHookSafe() {
        if (isInit) {
            openArtMethodExitHook();
            return true;
        }
        return false;
    }

    public static boolean openInstrumentationCrashFixSafe() {
        if (isInit) {
            openInstrumentationCrashFix();
            return true;
        }
        return false;
    }

    public static boolean init(String str) {
        if (Objects.equals(str, "local_test")) {
            JatoNativeLoader.loadLibrary();
            C1278190jG2.LIZ();
            isInit = true;
            return true;
        }
        return false;
    }
}
