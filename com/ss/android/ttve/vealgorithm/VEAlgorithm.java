package com.ss.android.ttve.vealgorithm;

import X.C1765120vvP;
import X.InterfaceC1098730eaa;
import X.InterfaceC1098740eab;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmParam;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmResult;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmType;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.algorithm.VECommAlgoInfo;
import java.util.HashMap;

/* loaded from: classes19.dex */
public class VEAlgorithm {
    public VEListener.VECommAlgInfoListener commAlgInfoListener;
    public InterfaceC1098740eab mErrorListener;
    public long mHandle;
    public InterfaceC1098730eaa mListener;

    public native int nativeAlgorithmCancel(long j);

    public native long nativeAlgorithmCreate(Object obj);

    public native int nativeAlgorithmDestroy(long j);

    public native Object nativeAlgorithmGetRandomResult(long j);

    public native Object nativeAlgorithmGetResult(long j);

    public native int nativeAlgorithmStart(long j);

    public native VECommAlgoInfo nativeGetCommonData(long j);

    public native int nativeSetParams(long j, VECommAlgoInfo vECommAlgoInfo);

    public native int nativeupdateAlgorithmParam(long j, Object obj);

    public int cancel() {
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        return nativeAlgorithmCancel(j);
    }

    public int start() {
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        return nativeAlgorithmStart(j);
    }

    public int destroy() {
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        int iNativeAlgorithmDestroy = nativeAlgorithmDestroy(j);
        this.mHandle = 0L;
        return iNativeAlgorithmDestroy;
    }

    public void finalize() {
        if (this.mHandle != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not destroy algorithm object:");
            sb.append(this.mHandle);
            C1765120vvP.LIZJ("VEAlgorithm", StringBuilderCache.release(sb));
        }
    }

    public VEAlgorithmResult getResult() {
        long j = this.mHandle;
        if (j == 0) {
            return null;
        }
        return (VEAlgorithmResult) nativeAlgorithmGetResult(j);
    }

    public void setCommAlgInfoListener(VEListener.VECommAlgInfoListener vECommAlgInfoListener) {
        this.commAlgInfoListener = vECommAlgInfoListener;
    }

    public void setErrorListener(InterfaceC1098740eab interfaceC1098740eab) {
        this.mErrorListener = interfaceC1098740eab;
    }

    public void setProcessListener(InterfaceC1098730eaa interfaceC1098730eaa) {
        this.mListener = interfaceC1098730eaa;
    }

    public int init(VEAlgorithmParam vEAlgorithmParam) {
        int i = vEAlgorithmParam.type;
        if (i == VEAlgorithmType.VE_ALGORITHM_TYPE_INVALID) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid algorithm type:");
            sb.append(i);
            C1765120vvP.LIZJ("VEAlgorithm", StringBuilderCache.release(sb));
            return -100;
        }
        long jNativeAlgorithmCreate = nativeAlgorithmCreate(vEAlgorithmParam);
        this.mHandle = jNativeAlgorithmCreate;
        if (jNativeAlgorithmCreate == 0) {
            C1765120vvP.LIZJ("VEAlgorithm", "nativeAlgorithmCreate failed!");
            return -1;
        }
        return 0;
    }

    public int updateParams(VEAlgorithmParam vEAlgorithmParam) {
        int i = vEAlgorithmParam.type;
        if (i == VEAlgorithmType.VE_ALGORITHM_TYPE_INVALID) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid algorithm type:");
            sb.append(i);
            C1765120vvP.LIZJ("VEAlgorithm", StringBuilderCache.release(sb));
            return -100;
        }
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        int iNativeupdateAlgorithmParam = nativeupdateAlgorithmParam(j, vEAlgorithmParam);
        if (iNativeupdateAlgorithmParam != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("nativeupdateAlgorithmParam failed! ret: ");
            sb2.append(iNativeupdateAlgorithmParam);
            C1765120vvP.LIZJ("VEAlgorithm", StringBuilderCache.release(sb2));
            return iNativeupdateAlgorithmParam;
        }
        return 0;
    }

    public void nativeCallback_onCommonInfo(int i, HashMap<String, VECommAlgoInfo> map) {
        VEListener.VECommAlgInfoListener vECommAlgInfoListener = this.commAlgInfoListener;
        if (vECommAlgInfoListener != null) {
            vECommAlgInfoListener.LIZ(i, map);
        }
    }

    public void nativeCallback_onError(int i, String str) {
        InterfaceC1098740eab interfaceC1098740eab = this.mErrorListener;
        if (interfaceC1098740eab != null) {
            interfaceC1098740eab.onError(i, str);
        }
    }

    public void nativeCallback_onProcess(float f, boolean z) {
        InterfaceC1098730eaa interfaceC1098730eaa = this.mListener;
        if (interfaceC1098730eaa != null) {
            interfaceC1098730eaa.LIZ(f, z);
        }
    }
}
