package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class DynamicLightWaveUtil {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LIZ() {
        NLEMediaPublicJniJNI.DynamicLightWaveUtil_cancelCompile(this.swigCPtr, this);
    }

    public final void LIZJ() {
        NLEMediaPublicJniJNI.DynamicLightWaveUtil_destroy(this.swigCPtr, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_DynamicLightWaveUtil(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public DynamicLightWaveUtil(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LIZLLL(SpeedConfig speedConfig, String str) {
        return NLEMediaPublicJniJNI.DynamicLightWaveUtil_insertClipAndFilter(this.swigCPtr, this, SpeedConfig.LIZ(speedConfig), speedConfig, str);
    }

    public final int LIZIZ(String str, boolean z, DLWCallback dLWCallback) {
        return NLEMediaPublicJniJNI.DynamicLightWaveUtil_compile(this.swigCPtr, this, str, z, DLWCallback.getCPtr(dLWCallback), dLWCallback);
    }
}
