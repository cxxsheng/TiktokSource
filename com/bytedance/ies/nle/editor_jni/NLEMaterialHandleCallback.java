package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMaterialHandleCallback {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEMaterialHandleCallback() {
        this(NLETemplateJNI.new_NLEMaterialHandleCallback(), true);
        NLETemplateJNI.NLEMaterialHandleCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLEMaterialHandleCallback(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEMaterialHandleCallback nLEMaterialHandleCallback) {
        if (nLEMaterialHandleCallback == null) {
            return 0L;
        }
        return nLEMaterialHandleCallback.swigCPtr;
    }

    public final void LIZJ(float f) {
        NLETemplateJNI.NLEMaterialHandleCallback_onProgress(this.swigCPtr, this, f);
    }

    public NLEMaterialHandleCallback(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final void LIZIZ(int i, String str) {
        NLETemplateJNI.NLEMaterialHandleCallback_onFailure(this.swigCPtr, this, i, str);
    }

    public final void LIZLLL(String str, NLESize nLESize) {
        NLETemplateJNI.NLEMaterialHandleCallback_onSuccess(this.swigCPtr, this, str, NLESize.LIZ(nLESize), nLESize);
    }
}
