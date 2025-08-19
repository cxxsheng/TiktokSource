package com.ss.videoarch.strategy.utils;

/* loaded from: classes3.dex */
public class VeLSUtils {
    public static boolean mLoadSoSuccess;

    public static boolean isLoadSoSuccess() {
        boolean z;
        synchronized (VeLSUtils.class) {
            z = mLoadSoSuccess;
        }
        return z;
    }

    public static void setLoadSoSuccess(boolean z) {
        synchronized (VeLSUtils.class) {
            mLoadSoSuccess = z;
        }
    }
}
