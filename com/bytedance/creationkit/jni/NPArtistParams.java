package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPArtistParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPArtistParams_getCacheDir(this.swigCPtr, this);
    }

    public String getEffectSdkVersion() {
        return NLEPresetJNI.NPArtistParams_getEffectSdkVersion(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getHost() {
        return NLEPresetJNI.NPArtistParams_getHost(this.swigCPtr, this);
    }

    public String getResolution() {
        return NLEPresetJNI.NPArtistParams_getResolution(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPArtistParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPArtistParams nPArtistParams) {
        if (nPArtistParams == null) {
            return 0L;
        }
        return nPArtistParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPArtistParams(long j, boolean z) {
        super(NLEPresetJNI.NPArtistParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPArtistParams(NPBaseParams nPBaseParams, String str) {
        this(NLEPresetJNI.new_NPArtistParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams, str), true);
    }
}
