package com.ss.edgeai;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public class EdgeAiEngine {
    public static boolean isLibLoaded;
    public static LibLoaderListener mLoaderListener;
    public long mNativePtr;

    public interface LibLoaderListener {
        boolean onLoader(String str);
    }

    private native boolean nativeEdgeAiInference(long j, float[] fArr, long j2);

    private native boolean nativeEdgeAiInference2(long j, float[] fArr, long j2, long j3);

    private native float nativeGetEdgeAiOutput(long j);

    private native long nativeInitEdgeAi(String str);

    private native void nativeReleaseEdgeAi(long j);

    public float GetEdgeAiOutput() {
        long j = this.mNativePtr;
        if (j == 0) {
            return 0.0f;
        }
        return nativeGetEdgeAiOutput(j);
    }

    public void ReleaseEdgeAi() {
        long j = this.mNativePtr;
        if (j == 0) {
            return;
        }
        nativeReleaseEdgeAi(j);
    }

    public static synchronized void setOutLoader(LibLoaderListener libLoaderListener) {
        mLoaderListener = libLoaderListener;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:37:0x004a). Please report as a decompilation issue!!! */
    public synchronized boolean InitEdgeAi(String str) {
        if (!isLibLoaded) {
            try {
                LibLoaderListener libLoaderListener = mLoaderListener;
                if (libLoaderListener != null) {
                    libLoaderListener.onLoader("c++_shared");
                    mLoaderListener.onLoader("fastcv");
                    mLoaderListener.onLoader("iesapplogger");
                    mLoaderListener.onLoader("bytenn");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("c++_shared");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("fastcv");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("iesapplogger");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytenn");
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.edg.EdgeAiEngine", "InitEdgeAi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                LibLoaderListener libLoaderListener2 = mLoaderListener;
                if (libLoaderListener2 != null) {
                    if (!libLoaderListener2.onLoader("edgeai")) {
                        return false;
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("edgeai");
                }
                isLibLoaded = true;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.edg.EdgeAiEngine", "InitEdgeAi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return false;
            }
        }
        if (str.isEmpty()) {
            return false;
        }
        long jNativeInitEdgeAi = nativeInitEdgeAi(str);
        this.mNativePtr = jNativeInitEdgeAi;
        if (jNativeInitEdgeAi != 0) {
            return true;
        }
        return false;
    }

    public boolean VideoEdgeAiInference(float[] fArr, long j) {
        long j2 = this.mNativePtr;
        if (j2 == 0) {
            return false;
        }
        return nativeEdgeAiInference(j2, fArr, j);
    }

    public boolean VideoEdgeAiInference(float[] fArr, long j, long j2) {
        long j3 = this.mNativePtr;
        if (j3 == 0) {
            return false;
        }
        return nativeEdgeAiInference2(j3, fArr, j, j2);
    }
}
