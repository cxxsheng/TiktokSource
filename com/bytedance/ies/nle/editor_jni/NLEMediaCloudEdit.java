package com.bytedance.ies.nle.editor_jni;

import X.C2311261FSf;

/* loaded from: classes35.dex */
public class NLEMediaCloudEdit {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LIZ() {
        NLEError.swigToEnum(NLEMediaRemoteJniJNI.NLEMediaCloudEdit_cancelExport(this.swigCPtr, this));
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaRemoteJniJNI.delete_NLEMediaCloudEdit(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEError LIZJ(C2311261FSf c2311261FSf) {
        return NLEError.swigToEnum(NLEMediaRemoteJniJNI.NLEMediaCloudEdit_setCompileListener(this.swigCPtr, this, NLEModelExportListenerWrapper.getCPtr(c2311261FSf), c2311261FSf));
    }

    public NLEMediaCloudEdit(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final void LIZIZ(NLEModel nLEModel, NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        NLEError.swigToEnum(NLEMediaRemoteJniJNI.NLEMediaCloudEdit_exportNLEModel__SWIG_0(this.swigCPtr, this, NLEModel.LJJJJL(nLEModel), nLEModel, NLEVideoEncodeSettings.LIZJ(nLEVideoEncodeSettings), nLEVideoEncodeSettings, false));
    }
}
