package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPAIGCParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPAIGCParams_getCacheDir(this.swigCPtr, this);
    }

    public String getTempCacheDir() {
        return NLEPresetJNI.NPAIGCParams_getTempCacheDir(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPAIGCParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPAIGCParams nPAIGCParams) {
        if (nPAIGCParams == null) {
            return 0L;
        }
        return nPAIGCParams.swigCPtr;
    }

    public void setCacheDir(String str) {
        NLEPresetJNI.NPAIGCParams_setCacheDir(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPAIGCParams(NPBaseParams nPBaseParams) {
        this(NLEPresetJNI.new_NPAIGCParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams), true);
    }

    public NPAIGCParams(long j, boolean z) {
        super(NLEPresetJNI.NPAIGCParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
