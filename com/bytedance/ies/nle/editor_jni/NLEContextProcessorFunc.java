package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEContextProcessorFunc {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEContextProcessorFunc() {
        this(NLETemplateJNI.new_NLEContextProcessorFunc(), true);
        NLETemplateJNI.NLEContextProcessorFunc_director_connect(this, this.swigCPtr, true, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLEContextProcessorFunc(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final String LIZ(String str) {
        return NLETemplateJNI.NLEContextProcessorFunc_decrypt(this.swigCPtr, this, str);
    }

    public final String LIZIZ(String str) {
        return NLETemplateJNI.NLEContextProcessorFunc_encrypt(this.swigCPtr, this, str);
    }

    public NLEContextProcessorFunc(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
