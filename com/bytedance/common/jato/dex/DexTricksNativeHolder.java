package com.bytedance.common.jato.dex;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class DexTricksNativeHolder {
    public static boolean sInited;

    public static native int dvmVerifyEnableNative();

    public static native int dvmVerifyNoneNative();

    public static native int verifyEnableAbove15Native();

    public static native int verifyEnableNative();

    public static native int verifyNoneAbove15Native();

    public static native int verifyNoneNative(int i, int i2);

    public static int verifyEnable() {
        if (ensureInited()) {
            return verifyEnableNative();
        }
        return -1;
    }

    public static int verifyEnable15() {
        if (ensureInited()) {
            return verifyEnableAbove15Native();
        }
        return -1;
    }

    public static int verifyNone15() {
        if (ensureInited()) {
            return verifyNoneAbove15Native();
        }
        return -1;
    }

    public static int dvmVerifyEnable() {
        if (ensureInited()) {
            try {
                return dvmVerifyEnableNative();
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.dex.DexTricksNativeHolder", "dvmVerifyEnable", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return -1;
    }

    public static int dvmVerifyNone() {
        if (ensureInited()) {
            try {
                return dvmVerifyNoneNative();
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.dex.DexTricksNativeHolder", "dvmVerifyNone", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return -1;
    }

    public static synchronized boolean ensureInited() {
        if (!sInited && JatoNativeLoader.loadLibrary()) {
            sInited = true;
        }
        return sInited;
    }

    public static int verifyNone(int i, int i2) {
        if (ensureInited()) {
            return verifyNoneNative(i, i2);
        }
        return -1;
    }
}
