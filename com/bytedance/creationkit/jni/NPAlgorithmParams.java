package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPAlgorithmParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPAlgorithmParams_getCacheDir(this.swigCPtr, this);
    }

    public String getEffectSdkVersion() {
        return NLEPresetJNI.NPAlgorithmParams_getEffectSdkVersion(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPAlgorithmParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPAlgorithmParams nPAlgorithmParams) {
        if (nPAlgorithmParams == null) {
            return 0L;
        }
        return nPAlgorithmParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPAlgorithmParams(long j, boolean z) {
        super(NLEPresetJNI.NPAlgorithmParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPAlgorithmParams(NPBaseParams nPBaseParams, String str) {
        this(NLEPresetJNI.new_NPAlgorithmParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams, str), true);
    }
}
