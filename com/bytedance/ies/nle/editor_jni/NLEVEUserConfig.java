package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEVEUserConfig {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEVEUserConfig() {
        this(NLEMediaJniJNI.new_NLEVEUserConfig(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEVEUserConfig(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEVEUserConfig(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final void LIZ(int i, String str) {
        NLEMediaJniJNI.NLEVEUserConfig_addConfig__SWIG_0(this.swigCPtr, this, str, i);
    }

    public final void LIZIZ(String str, boolean z) {
        NLEMediaJniJNI.NLEVEUserConfig_addConfig__SWIG_1(this.swigCPtr, this, str, z);
    }
}
