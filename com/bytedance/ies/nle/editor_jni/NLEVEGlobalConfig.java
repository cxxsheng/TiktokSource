package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEVEGlobalConfig {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LIZIZ() {
        NLEMediaJniJNI.NLEVEGlobalConfig_enableCheckCanvasFilter(this.swigCPtr, this, true);
    }

    public NLEVEGlobalConfig() {
        this(NLEMediaJniJNI.new_NLEVEGlobalConfig(), true);
    }

    public final void LIZ() {
        NLEMediaJniJNI.NLEVEGlobalConfig_addConfig__SWIG_1(this.swigCPtr, this, "ve_gif_decoder_cache", true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEVEGlobalConfig(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEVEGlobalConfig(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
