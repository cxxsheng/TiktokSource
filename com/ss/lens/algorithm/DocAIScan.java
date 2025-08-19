package com.ss.lens.algorithm;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public class DocAIScan {
    public static boolean isLibLoaded;
    public static LibLoaderListener mLoaderListener;
    public static long mNativePtr;

    /* loaded from: classes45.dex */
    public enum DocumentType {
        IMAGE,
        VIDEO
    }

    public interface LibLoaderListener {
        boolean onLoader(String str);
    }

    /* loaded from: classes45.dex */
    public enum QuadStatus {
        QUAD_UPDATE,
        QUAD_KEEP,
        QUAD_NO
    }

    public static native long nativeDocAIInitScan(String str, String str2);

    public static native void nativeDocAIReleaseScan(long j);

    public static native int nativeDocAIScan(long j, Bitmap bitmap, float[] fArr, int i);

    public static void DocAIReleaseScan() {
        long j = mNativePtr;
        if (j == 0) {
            return;
        }
        nativeDocAIReleaseScan(j);
    }

    public static synchronized void setOutLoader(LibLoaderListener libLoaderListener) {
        mLoaderListener = libLoaderListener;
    }

    public static synchronized boolean DocAIInitScan(String str, String str2) {
        if (!isLibLoaded) {
            try {
                LibLoaderListener libLoaderListener = mLoaderListener;
                if (libLoaderListener != null) {
                    libLoaderListener.onLoader("c++_shared");
                    mLoaderListener.onLoader("bytenn");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("c++_shared");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytenn");
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.lens.alg.DocAIScan", "DocAIInitScan", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                LibLoaderListener libLoaderListener2 = mLoaderListener;
                if (libLoaderListener2 != null) {
                    if (!libLoaderListener2.onLoader("lens")) {
                        return false;
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lens");
                }
                isLibLoaded = true;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.lens.alg.DocAIScan", "DocAIInitScan", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return false;
            }
        }
        long jNativeDocAIInitScan = nativeDocAIInitScan(str, str2);
        mNativePtr = jNativeDocAIInitScan;
        if (jNativeDocAIInitScan != 0) {
            return true;
        }
        return false;
    }

    public static int DocAIScan(Bitmap bitmap, float[] fArr, int i) {
        long j = mNativePtr;
        if (j == 0) {
            return -1;
        }
        return nativeDocAIScan(j, bitmap, fArr, i);
    }
}
