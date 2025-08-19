package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPMediaParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    public boolean getAutoUnZip() {
        return NLEPresetJNI.NPMediaParams_getAutoUnZip(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPMediaParams_getCacheDir(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getHost() {
        return NLEPresetJNI.NPMediaParams_getHost(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPMediaParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPMediaParams nPMediaParams) {
        if (nPMediaParams == null) {
            return 0L;
        }
        return nPMediaParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPMediaParams(NPBaseParams nPBaseParams) {
        this(NLEPresetJNI.new_NPMediaParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams), true);
    }

    public NPMediaParams(long j, boolean z) {
        super(NLEPresetJNI.NPMediaParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
