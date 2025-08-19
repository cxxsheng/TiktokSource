package com.bytedance.mira.plugin.trip.opt;

import android.os.Build;

/* loaded from: classes21.dex */
public class RegisterDexFileOpt {
    public static volatile boolean sResult;
    public static volatile boolean sState;

    public static native boolean native_opt_register_dex_file();

    public static boolean optRegisterDexFile() {
        if (!sState) {
            synchronized (RegisterDexFileOpt.class) {
                if (!sState) {
                    sResult = optRegisterDexFileWithLock();
                    sState = true;
                }
            }
        }
        return sResult;
    }

    public static boolean optRegisterDexFileWithLock() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && i <= 35) {
            return native_opt_register_dex_file();
        }
        return false;
    }
}
