package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPLokiParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    public String getAccessKey() {
        return NLEPresetJNI.NPLokiParams_getAccessKey__SWIG_1(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getAppID() {
        return NLEPresetJNI.NPLokiParams_getAppID(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPLokiParams_getCacheDir(this.swigCPtr, this);
    }

    public String getEffectSdkVersion() {
        return NLEPresetJNI.NPLokiParams_getEffectSdkVersion(this.swigCPtr, this);
    }

    public String getPlatformSdkVersion() {
        return NLEPresetJNI.NPLokiParams_getPlatformSdkVersion(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPLokiParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPLokiParams nPLokiParams) {
        if (nPLokiParams == null) {
            return 0L;
        }
        return nPLokiParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public static String getAccessKey(NPConfigType nPConfigType) {
        return NLEPresetJNI.NPLokiParams_getAccessKey__SWIG_0(nPConfigType.swigValue());
    }

    public NPLokiParams(long j, boolean z) {
        super(NLEPresetJNI.NPLokiParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPLokiParams(NPBaseParams nPBaseParams, String str) {
        this(NLEPresetJNI.new_NPLokiParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams, str), true);
    }
}
