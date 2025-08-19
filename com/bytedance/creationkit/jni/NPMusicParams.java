package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPMusicParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPMusicParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPMusicParams nPMusicParams) {
        if (nPMusicParams == null) {
            return 0L;
        }
        return nPMusicParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPMusicParams(NPBaseParams nPBaseParams) {
        this(NLEPresetJNI.new_NPMusicParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams), true);
    }

    public NPMusicParams(long j, boolean z) {
        super(NLEPresetJNI.NPMusicParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
