package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPMaterialParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPMaterialParams_getCacheDir(this.swigCPtr, this);
    }

    public boolean getIsOnline() {
        return NLEPresetJNI.NPMaterialParams_getIsOnline(this.swigCPtr, this);
    }

    public String getNetworkState() {
        return NLEPresetJNI.NPMaterialParams_getNetworkState(this.swigCPtr, this);
    }

    public String getTag() {
        return NLEPresetJNI.NPMaterialParams_getTag(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPMaterialParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPMaterialParams nPMaterialParams) {
        if (nPMaterialParams == null) {
            return 0L;
        }
        return nPMaterialParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPMaterialParams(long j, boolean z) {
        super(NLEPresetJNI.NPMaterialParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPMaterialParams(NPBaseParams nPBaseParams, String str) {
        this(NLEPresetJNI.new_NPMaterialParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams, str), true);
    }
}
