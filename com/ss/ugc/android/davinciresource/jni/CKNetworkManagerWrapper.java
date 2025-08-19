package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKNetworkManagerWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static ICKNetworkManager getNetworkManager() {
        long jCKNetworkManagerWrapper_getNetworkManager = CKResourceJniJNI.CKNetworkManagerWrapper_getNetworkManager();
        if (jCKNetworkManagerWrapper_getNetworkManager == 0) {
            return null;
        }
        return new ICKNetworkManager(jCKNetworkManagerWrapper_getNetworkManager, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKNetworkManagerWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(CKNetworkManagerWrapper cKNetworkManagerWrapper) {
        if (cKNetworkManagerWrapper == null) {
            return 0L;
        }
        return cKNetworkManagerWrapper.swigCPtr;
    }

    public static void setNetworkManager(ICKNetworkManager iCKNetworkManager) {
        CKResourceJniJNI.CKNetworkManagerWrapper_setNetworkManager(ICKNetworkManager.getCPtr(iCKNetworkManager), iCKNetworkManager);
    }

    public static long swigRelease(CKNetworkManagerWrapper cKNetworkManagerWrapper) {
        if (cKNetworkManagerWrapper != null) {
            if (cKNetworkManagerWrapper.swigCMemOwn) {
                long j = cKNetworkManagerWrapper.swigCPtr;
                cKNetworkManagerWrapper.swigCMemOwn = false;
                cKNetworkManagerWrapper.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public CKNetworkManagerWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
