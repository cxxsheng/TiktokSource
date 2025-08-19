package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETemplateConvertCallback {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLETemplateConvertCallback() {
        this(NLETemplateJNI.new_NLETemplateConvertCallback(), true);
        NLETemplateJNI.NLETemplateConvertCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLETemplateConvertCallback(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZIZ(float f) {
        NLETemplateJNI.NLETemplateConvertCallback_onProgress(this.swigCPtr, this, f);
    }

    public final void LIZJ(String str) {
        NLETemplateJNI.NLETemplateConvertCallback_onSuccess(this.swigCPtr, this, str);
    }

    public NLETemplateConvertCallback(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final void LIZ(int i, String str) {
        NLETemplateJNI.NLETemplateConvertCallback_onFailure(this.swigCPtr, this, i, str);
    }
}
