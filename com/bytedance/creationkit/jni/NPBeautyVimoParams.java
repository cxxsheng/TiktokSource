package com.bytedance.creationkit.jni;

import java.util.HashMap;

/* loaded from: classes32.dex */
public class NPBeautyVimoParams extends NPBaseParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getCacheDir() {
        return NLEPresetJNI.NPBeautyVimoParams_getCacheDir(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public String getHost() {
        return NLEPresetJNI.NPBeautyVimoParams_getHost(this.swigCPtr, this);
    }

    public HashMap<String, String> getRequestHeaderFields() {
        return NLEPresetJNI.NPBeautyVimoParams_getRequestHeaderFields(this.swigCPtr, this);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPBeautyVimoParams(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPBeautyVimoParams nPBeautyVimoParams) {
        if (nPBeautyVimoParams == null) {
            return 0L;
        }
        return nPBeautyVimoParams.swigCPtr;
    }

    @Override // com.bytedance.creationkit.jni.NPBaseParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public NPBeautyVimoParams(long j, boolean z) {
        super(NLEPresetJNI.NPBeautyVimoParams_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public NPBeautyVimoParams(NPBaseParams nPBaseParams, HashMap<String, String> map) {
        this(NLEPresetJNI.new_NPBeautyVimoParams(NPBaseParams.getCPtr(nPBaseParams), nPBaseParams, map), true);
    }
}
