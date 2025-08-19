package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPMediaReverseParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPMediaReverseParams_getCacheDir(this.swigCPtr, this);
    }

    public String getTempCacheDir() {
        return NLEPresetJNI.NPMediaReverseParams_getTempCacheDir(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPMediaReverseParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPMediaReverseParams nPMediaReverseParams) {
        if (nPMediaReverseParams == null) {
            return 0L;
        }
        return nPMediaReverseParams.swigCPtr;
    }

    public void setCacheDir(String str) {
        NLEPresetJNI.NPMediaReverseParams_setCacheDir(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPMediaReverseParams(NPBaseParams nPBaseParams) {
        this(NLEPresetJNI.new_NPMediaReverseParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams), true);
    }

    public NPMediaReverseParams(long j, boolean z) {
        super(NLEPresetJNI.NPMediaReverseParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
