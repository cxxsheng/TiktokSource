package com.bytedance.mira.plugin.trip.opt;

import android.os.Build;

/* loaded from: classes21.dex */
public class Crc32Opt {
    public static volatile boolean sResult;
    public static volatile boolean sState;

    public static native boolean opt_crc32_native();

    public static boolean safeRealOptZipExtraCrc32() {
        try {
            return realOptZipExtraCrc32();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean realOptZipExtraCrc32() {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return opt_crc32_native();
    }

    public static boolean optZipExtraCrc32() {
        if (!sState) {
            synchronized (Crc32Opt.class) {
                if (!sState) {
                    sResult = safeRealOptZipExtraCrc32();
                    sState = true;
                }
            }
        }
        return sResult;
    }
}
