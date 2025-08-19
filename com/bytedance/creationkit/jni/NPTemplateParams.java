package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPTemplateParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPTemplateParams_getCacheDir(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPTemplateParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPTemplateParams nPTemplateParams) {
        if (nPTemplateParams == null) {
            return 0L;
        }
        return nPTemplateParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPTemplateParams(NPBaseParams nPBaseParams) {
        this(NLEPresetJNI.new_NPTemplateParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams), true);
    }

    public NPTemplateParams(long j, boolean z) {
        super(NLEPresetJNI.NPTemplateParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
