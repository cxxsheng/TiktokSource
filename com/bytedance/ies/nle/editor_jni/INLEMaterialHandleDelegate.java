package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class INLEMaterialHandleDelegate {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public INLEMaterialHandleDelegate() {
        this(NLETemplateJNI.new_INLEMaterialHandleDelegate(), true);
        NLETemplateJNI.INLEMaterialHandleDelegate_director_connect(this, this.swigCPtr, true, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_INLEMaterialHandleDelegate(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public INLEMaterialHandleDelegate(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final void LIZ(String str, String str2, NLESize nLESize, NLESize nLESize2, NLEMaterialHandleCallback nLEMaterialHandleCallback) {
        NLETemplateJNI.INLEMaterialHandleDelegate_resizeImage(this.swigCPtr, this, str, str2, NLESize.LIZ(nLESize), nLESize, NLESize.LIZ(nLESize2), nLESize2, NLEMaterialHandleCallback.LIZ(nLEMaterialHandleCallback), nLEMaterialHandleCallback);
    }

    public final void LIZIZ(String str, String str2, NLESize nLESize, NLESize nLESize2, long j, long j2, NLEMaterialHandleCallback nLEMaterialHandleCallback) {
        NLETemplateJNI.INLEMaterialHandleDelegate_resizeVideo(this.swigCPtr, this, str, str2, NLESize.LIZ(nLESize), nLESize, NLESize.LIZ(nLESize2), nLESize2, j, j2, NLEMaterialHandleCallback.LIZ(nLEMaterialHandleCallback), nLEMaterialHandleCallback);
    }
}
