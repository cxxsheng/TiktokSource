package com.bytedance.common.profilesdk.util;

import android.os.Build;

/* loaded from: classes3.dex */
public class VersionUtils {
    public static boolean supportDex2oat() {
        return isNOP();
    }

    public static boolean supportProfman() {
        return isOPQR();
    }

    public static boolean supportSecondaryProfile() {
        return isOPQR();
    }

    public static boolean supportVersion() {
        return isNOPQR();
    }

    public static boolean isN() {
        int i = Build.VERSION.SDK_INT;
        if (i != 24 && i != 25) {
            return false;
        }
        return true;
    }

    public static boolean isNO() {
        if (!isN() && !isO()) {
            return false;
        }
        return true;
    }

    public static boolean isO() {
        int i = Build.VERSION.SDK_INT;
        if (i != 26 && i != 27) {
            return false;
        }
        return true;
    }

    public static boolean isOP() {
        if (!isO() && !isP()) {
            return false;
        }
        return true;
    }

    public static boolean isP() {
        if (Build.VERSION.SDK_INT == 28) {
            return true;
        }
        return false;
    }

    public static boolean isQ() {
        if (Build.VERSION.SDK_INT == 29) {
            return true;
        }
        return false;
    }

    public static boolean isQR() {
        if (!isQ() && !isR()) {
            return false;
        }
        return true;
    }

    public static boolean isR() {
        if (Build.VERSION.SDK_INT == 30) {
            return true;
        }
        return false;
    }

    public static boolean supportLegacySecondaryProfile() {
        if (Build.VERSION.SDK_INT == 26) {
            return true;
        }
        return false;
    }

    public static boolean supportMakeImage() {
        if (!isNOP() && !isR()) {
            return false;
        }
        return true;
    }

    public static boolean isNOP() {
        if (!isN() && !isO() && !isP()) {
            return false;
        }
        return true;
    }

    public static boolean isNOPQ() {
        if (!isN() && !isO() && !isP() && !isQ()) {
            return false;
        }
        return true;
    }

    public static boolean isOPQ() {
        if (!isO() && !isP() && !isQ()) {
            return false;
        }
        return true;
    }

    public static boolean isOPQR() {
        if (!isO() && !isP() && !isQ() && !isR()) {
            return false;
        }
        return true;
    }

    public static boolean isPQR() {
        if (!isP() && !isQ() && !isR()) {
            return false;
        }
        return true;
    }

    public static boolean isNOPQR() {
        if (!isN() && !isO() && !isP() && !isQ() && !isR()) {
            return false;
        }
        return true;
    }
}
