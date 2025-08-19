package com.bytedance.ieslivestreamsdk.audio;

import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.bytedance.ieslivestreamsdk.tools.NativeObject;

/* loaded from: classes8.dex */
public class TEBundle extends NativeObject {
    private native void nativeClear();

    private native long nativeClone();

    private native boolean nativeContains(String str);

    private native long nativeCopyFrom(long j);

    private native void nativeCreate();

    private native void nativeDump();

    private native boolean nativeGetBool(String str);

    private native TEBundle nativeGetBundle(String str);

    private native double nativeGetDouble(String str);

    private native int nativeGetInt(String str);

    private native long nativeGetLong(String str);

    private native Object nativeGetObj(String str);

    private native String nativeGetString(String str);

    private native void nativeRelease();

    private native void nativeRemove(String str);

    private native void nativeSetBool(String str, boolean z);

    private native void nativeSetBundle(String str, TEBundle tEBundle);

    private native void nativeSetDouble(String str, double d);

    private native void nativeSetInt(String str, int i);

    private native void nativeSetLong(String str, long j);

    private native void nativeSetObj(String str, Object obj);

    private native void nativeSetString(String str, String str2);

    private native String nativeToString();

    private native void nativeUpdateFrom(TEBundle tEBundle);

    @Override // com.bytedance.ieslivestreamsdk.tools.NativeObject
    public final void finalize() {
        release();
    }

    public TEBundle() {
        nativeCreate();
    }

    public final String toString() {
        return nativeToString();
    }

    @Override // com.bytedance.ieslivestreamsdk.tools.NativeObject
    public final synchronized void release() {
        if (this.mNativeObj != 0) {
            nativeRelease();
            this.mNativeObj = 0L;
        }
    }

    public final boolean LIZ(String str) {
        return nativeContains(str);
    }

    public final boolean LIZIZ(String str) {
        return nativeGetBool(str);
    }

    public final int LIZJ(String str) {
        return nativeGetInt(str);
    }

    public final long LIZLLL(String str) {
        return nativeGetLong("SamiDiagnosisSwitchSampleFreq");
    }

    public final void LJIIIZ(TEBundle tEBundle) {
        if (tEBundle != null) {
            nativeUpdateFrom(tEBundle);
            return;
        }
        throw new AndroidRuntimeException("Bad parameters");
    }

    public final void LJ(String str, boolean z) {
        nativeSetBool(str, z);
    }

    public final void LJFF(String str, double d) {
        nativeSetDouble(str, d);
    }

    public final void LJI(String str, int i) {
        nativeSetInt(str, i);
    }

    public final void LJII(String str, long j) {
        nativeSetLong("SamiDiagnosisSwitchSampleFreq", j);
    }

    public final void LJIIIIZZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            nativeSetString(str, str2);
        }
    }
}
