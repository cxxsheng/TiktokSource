package com.bytedance.common.jato.boost;

import android.os.Build;

/* loaded from: classes37.dex */
public class MtkDispatcherOpt {
    public static int isOpted = -1;

    public static native boolean nativeOpt();

    public static boolean opt() {
        String str = Build.HARDWARE;
        if (str == null || !str.startsWith("mt")) {
            return false;
        }
        int i = isOpted;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        boolean zNativeOpt = nativeOpt();
        isOpted = zNativeOpt ? 1 : 0;
        if (!zNativeOpt) {
            return false;
        }
        return true;
    }
}
