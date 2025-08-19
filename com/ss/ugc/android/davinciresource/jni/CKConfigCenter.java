package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKConfigCenter {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static CKGlobalABConfig getGlobalABConfig() {
        return new CKGlobalABConfig(CKResourceJniJNI.CKConfigCenter_getGlobalABConfig(), false);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKConfigCenter(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(CKConfigCenter cKConfigCenter) {
        if (cKConfigCenter == null) {
            return 0L;
        }
        return cKConfigCenter.swigCPtr;
    }

    public static void setGlobalABConfig(CKGlobalABConfig cKGlobalABConfig) {
        CKResourceJniJNI.CKConfigCenter_setGlobalABConfig(CKGlobalABConfig.getCPtr(cKGlobalABConfig), cKGlobalABConfig);
    }

    public static long swigRelease(CKConfigCenter cKConfigCenter) {
        if (cKConfigCenter != null) {
            if (cKConfigCenter.swigCMemOwn) {
                long j = cKConfigCenter.swigCPtr;
                cKConfigCenter.swigCMemOwn = false;
                cKConfigCenter.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public CKConfigCenter(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
