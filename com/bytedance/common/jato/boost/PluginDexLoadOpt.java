package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes.dex */
public class PluginDexLoadOpt {
    public static String TAG;

    public static native void dexOptInternal();

    public static native void oatOptInternal();

    static {
        JatoNativeLoader.loadLibrary();
        TAG = "PluginDexLoadOpt";
    }

    public static void dexOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        dexOptInternal();
    }

    public static void oatOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        oatOptInternal();
    }
}
