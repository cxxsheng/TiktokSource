package com.ss.lens.algorithm;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public class DocAIDelight {
    public static boolean isLibLoaded;
    public static LibLoaderListener mLoaderListener;
    public static long mNativePtr;

    public interface LibLoaderListener {
        boolean onLoader(String str);
    }

    public static native Bitmap nativeDocAIDelight(long j, Bitmap bitmap);

    public static native long nativeDocAIInitDelight(String str, String str2);

    public static native void nativeDocAIReleaseDelight(long j);

    public static void DocAIReleaseDelight() {
        long j = mNativePtr;
        if (j == 0) {
            return;
        }
        nativeDocAIReleaseDelight(j);
    }

    public static Bitmap DocAIDelight(Bitmap bitmap) {
        long j = mNativePtr;
        if (j == 0) {
            return null;
        }
        return nativeDocAIDelight(j, bitmap);
    }

    public static synchronized void setOutLoader(LibLoaderListener libLoaderListener) {
        mLoaderListener = libLoaderListener;
    }

    public static synchronized boolean DocAIInitDelight(String str, String str2) {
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
                CatcherTrace.reportThrowable(e, "c.s.lens.alg.DocAIDelight", "DocAIInitDelight", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e2, "c.s.lens.alg.DocAIDelight", "DocAIInitDelight", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return false;
            }
        }
        long jNativeDocAIInitDelight = nativeDocAIInitDelight(str, str2);
        mNativePtr = jNativeDocAIInitDelight;
        if (jNativeDocAIInitDelight != 0) {
            return true;
        }
        return false;
    }
}
