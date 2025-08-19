package com.bytedance.byted_bach_sdk;

import com.GlobalProxyLancet;
import com.bytedance.byted_bach_sdk.buffer.BachAlgorithmOutput;
import com.bytedance.byted_bach_sdk.finder.BachResourceFinder;
import com.bytedance.byted_bach_sdk.input.BachAlgorithmInput;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class BachAlgorithmSystem {
    public boolean isDestroyed;
    public BachResourceFinder m_finder;
    public long m_nativePtr;

    public enum BachErrorCode {
        NO_ERROR,
        INVALID_RES_FINDER,
        NOT_INIT,
        INVALID_CONFIG,
        INVALID_GRAPH,
        INVALID_MODEL,
        INVALID_TYPE,
        INVALID_NODE,
        INVALID_FORMAT,
        INTERNAL_ERROR,
        NONE_ERROR
    }

    public static class BachInitConfig {
        public String applicationName;
        public String deviceName;
        public BachResourceFinder finder;
    }

    private native long nativeCreate(BachInitConfig bachInitConfig);

    private native void nativeDestroy(long j);

    private native int nativeExec(long j, BachAlgorithmInput bachAlgorithmInput);

    private native BachAlgorithmOutput nativeGetResult(long j, String str, int i);

    private native void nativeInitGraph(long j, String str);

    private native int nativeSetEnable(long j, String str, boolean z);

    private native int nativeSetFloatParams(long j, String str, HashMap<String, Float> map);

    private native int nativeSetIntParams(long j, String str, HashMap<String, Integer> map);

    private native int nativeSetStringParams(long j, String str, HashMap<String, Float> map);

    private native void nativeinitGraphWithRootPath(long j, String str, String str2);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bach-sdk-jni");
    }

    public void finalize() throws Throwable {
        super.finalize();
        destroy();
    }

    public synchronized void destroy() {
        if (this.isDestroyed) {
            return;
        }
        this.isDestroyed = true;
        nativeDestroy(this.m_nativePtr);
    }

    public void initGraph(String str) {
        nativeInitGraph(this.m_nativePtr, str);
    }

    public BachAlgorithmSystem(BachInitConfig bachInitConfig) {
        this.m_nativePtr = nativeCreate(bachInitConfig);
        this.m_finder = bachInitConfig.finder;
    }

    public synchronized BachAlgorithmOutput getResult(String str) {
        if (this.isDestroyed) {
            return null;
        }
        return nativeGetResult(this.m_nativePtr, str, 0);
    }

    public synchronized BachErrorCode execute(BachAlgorithmInput bachAlgorithmInput) {
        if (this.isDestroyed) {
            return BachErrorCode.NOT_INIT;
        }
        if (this.m_finder.isDestroyed) {
            return BachErrorCode.INVALID_RES_FINDER;
        }
        return BachErrorCode.values()[nativeExec(this.m_nativePtr, bachAlgorithmInput)];
    }

    public int enable(String str, boolean z) {
        return nativeSetEnable(this.m_nativePtr, str, z);
    }

    public void initGraphWithRootPath(String str, String str2) {
        nativeinitGraphWithRootPath(this.m_nativePtr, str, str2);
    }

    public int setFloatParams(String str, HashMap<String, Float> map) {
        return nativeSetFloatParams(this.m_nativePtr, str, map);
    }

    public int setIntParams(String str, HashMap<String, Integer> map) {
        return nativeSetIntParams(this.m_nativePtr, str, map);
    }

    public int setStringParams(String str, HashMap<String, Float> map) {
        return nativeSetStringParams(this.m_nativePtr, str, map);
    }

    public synchronized BachAlgorithmOutput getResult(String str, int i) {
        if (this.isDestroyed) {
            return null;
        }
        return nativeGetResult(this.m_nativePtr, str, i);
    }
}
