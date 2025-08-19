package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKCacheManagerWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static ICKCacheManager getCacheManager() {
        long jCKCacheManagerWrapper_getCacheManager = CKResourceJniJNI.CKCacheManagerWrapper_getCacheManager();
        if (jCKCacheManagerWrapper_getCacheManager == 0) {
            return null;
        }
        return new ICKCacheManager(jCKCacheManagerWrapper_getCacheManager, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKCacheManagerWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(CKCacheManagerWrapper cKCacheManagerWrapper) {
        if (cKCacheManagerWrapper == null) {
            return 0L;
        }
        return cKCacheManagerWrapper.swigCPtr;
    }

    public static void setCacheManager(ICKCacheManager iCKCacheManager) {
        CKResourceJniJNI.CKCacheManagerWrapper_setCacheManager(ICKCacheManager.getCPtr(iCKCacheManager), iCKCacheManager);
    }

    public static long swigRelease(CKCacheManagerWrapper cKCacheManagerWrapper) {
        if (cKCacheManagerWrapper != null) {
            if (cKCacheManagerWrapper.swigCMemOwn) {
                long j = cKCacheManagerWrapper.swigCPtr;
                cKCacheManagerWrapper.swigCMemOwn = false;
                cKCacheManagerWrapper.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public CKCacheManagerWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
