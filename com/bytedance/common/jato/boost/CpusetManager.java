package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes3.dex */
public class CpusetManager {
    public static int[] bigCoreNum;
    public static int[] littleCoreNum;
    public static final Object mInitLock = new Object();
    public static boolean mHasInited = false;

    public static native void resetCpuSetTid(int i);

    public static native void setCpuSetTid(int i, int[] iArr);

    public static void resetCoreBind() {
        resetCoreBind(-1);
    }

    public static void bindBigCore() {
        bindCore(-1, 2);
    }

    public static void bindLittleCore() {
        bindCore(-1, 1);
    }

    public static boolean isReady() {
        if (littleCoreNum != null && bigCoreNum != null) {
            return true;
        }
        return false;
    }

    public static void init() {
        boolean zFetch = CpuFreqFetcher.fetch();
        synchronized (mInitLock) {
            if (mHasInited) {
                return;
            }
            if (zFetch) {
                littleCoreNum = CpuFreqFetcher.getSmallCoreNum();
                bigCoreNum = CpuFreqFetcher.getBigCoreNum();
            }
            mHasInited = true;
        }
    }

    public static void bindBigCore(int i) {
        bindCore(i, 2);
    }

    public static void bindLittleCore(int i) {
        bindCore(i, 1);
    }

    public static void resetCoreBind(int i) {
        if (!JatoNativeLoader.loadLibrary()) {
            return;
        }
        synchronized (mInitLock) {
            if (isReady()) {
                resetCpuSetTid(i);
            }
        }
    }

    public static void bindCore(int i, int i2) {
        int[] iArr;
        if (!JatoNativeLoader.loadLibrary()) {
            return;
        }
        synchronized (mInitLock) {
            if (i2 == 2) {
                iArr = bigCoreNum;
            } else if (i2 == 1) {
                iArr = littleCoreNum;
            }
            if (iArr != null && isReady()) {
                setCpuSetTid(i, iArr);
            }
        }
    }
}
