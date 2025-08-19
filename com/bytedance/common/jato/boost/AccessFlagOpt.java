package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;

/* loaded from: classes49.dex */
public class AccessFlagOpt {
    public static native boolean nativeDisable();

    public static native boolean nativeDisableMember();

    public static native boolean nativeEnable();

    public static native boolean nativeEnableMember();

    public static boolean disable() {
        if (JatoXL.isInited() && Process.is64Bit() && JatoNativeLoader.isLoaded()) {
            return nativeDisable();
        }
        return false;
    }

    public static boolean disableMember() {
        if (Process.is64Bit() && JatoNativeLoader.loadLibrary()) {
            return nativeDisableMember();
        }
        return false;
    }

    public static boolean enable() {
        if (JatoXL.isInited() && Process.is64Bit() && JatoNativeLoader.isLoaded()) {
            return nativeEnable();
        }
        return false;
    }

    public static boolean enableMember() {
        if (Process.is64Bit() && JatoNativeLoader.loadLibrary()) {
            return nativeEnableMember();
        }
        return false;
    }
}
