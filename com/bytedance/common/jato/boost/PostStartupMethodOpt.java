package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes.dex */
public class PostStartupMethodOpt {
    public static native void enlargeProfileOptInternal(int i);

    public static native void writeProfileOptInternal(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void enlargeProfileOpt(int i) {
        if (!Process.is64Bit()) {
            return;
        }
        enlargeProfileOptInternal(i);
    }

    public static void writeProfileOpt(int i) {
        if (!Process.is64Bit()) {
            return;
        }
        writeProfileOptInternal(i);
    }

    public enum ProfileOptType {
        SKIP_POST_STARTUP(0),
        SKIP_ALL(1),
        NOT_SKIP_ALL(2);

        ProfileOptType(int i) {
        }
    }
}
