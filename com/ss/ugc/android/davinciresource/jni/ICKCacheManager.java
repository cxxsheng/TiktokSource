package com.ss.ugc.android.davinciresource.jni;

import java.math.BigInteger;

/* loaded from: classes47.dex */
public class ICKCacheManager {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ICKCacheManager() {
        this(CKResourceJniJNI.new_ICKCacheManager(), true);
        CKResourceJniJNI.ICKCacheManager_director_connect(this, this.swigCPtr, true, true);
    }

    public VecCKDownloadInfo getDownloadInfoFromMemory() {
        return new VecCKDownloadInfo(CKResourceJniJNI.ICKCacheManager_getDownloadInfoFromMemory(this.swigCPtr, this), true);
    }

    public VecCKCacheInfo queryAllCache() {
        return new VecCKCacheInfo(CKResourceJniJNI.ICKCacheManager_queryAllCache(this.swigCPtr, this), true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        CKResourceJniJNI.ICKCacheManager_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        CKResourceJniJNI.ICKCacheManager_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_ICKCacheManager(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ICKCacheManager iCKCacheManager) {
        if (iCKCacheManager == null) {
            return 0L;
        }
        return iCKCacheManager.swigCPtr;
    }

    public boolean addOrUpdateCache(CKCacheInfo cKCacheInfo) {
        return CKResourceJniJNI.ICKCacheManager_addOrUpdateCache(this.swigCPtr, this, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo);
    }

    public boolean deleteCache(CKCacheInfo cKCacheInfo) {
        return CKResourceJniJNI.ICKCacheManager_deleteCache(this.swigCPtr, this, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo);
    }

    public boolean markUsed(CKCacheInfo cKCacheInfo) {
        return CKResourceJniJNI.ICKCacheManager_markUsed(this.swigCPtr, this, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo);
    }

    public void saveDownloadInfoToMemory(VecCKDownloadInfo vecCKDownloadInfo) {
        CKResourceJniJNI.ICKCacheManager_saveDownloadInfoToMemory__SWIG_0(this.swigCPtr, this, VecCKDownloadInfo.getCPtr(vecCKDownloadInfo), vecCKDownloadInfo);
    }

    public CKDownloadInfo getDownloadInfoFromMemoryWithMd5(String str) {
        long jICKCacheManager_getDownloadInfoFromMemoryWithMd5 = CKResourceJniJNI.ICKCacheManager_getDownloadInfoFromMemoryWithMd5(this.swigCPtr, this, str);
        if (jICKCacheManager_getDownloadInfoFromMemoryWithMd5 == 0) {
            return null;
        }
        return new CKDownloadInfo(jICKCacheManager_getDownloadInfoFromMemoryWithMd5, true);
    }

    public CKDownloadInfo getDownloadInfoFromMemoryWithUrs(String str) {
        long jICKCacheManager_getDownloadInfoFromMemoryWithUrs = CKResourceJniJNI.ICKCacheManager_getDownloadInfoFromMemoryWithUrs(this.swigCPtr, this, str);
        if (jICKCacheManager_getDownloadInfoFromMemoryWithUrs == 0) {
            return null;
        }
        return new CKDownloadInfo(jICKCacheManager_getDownloadInfoFromMemoryWithUrs, true);
    }

    public CKCacheInfo queryCache(CKCacheInfo cKCacheInfo) {
        long jICKCacheManager_queryCache = CKResourceJniJNI.ICKCacheManager_queryCache(this.swigCPtr, this, CKCacheInfo.getCPtr(cKCacheInfo), cKCacheInfo);
        if (jICKCacheManager_queryCache == 0) {
            return null;
        }
        return new CKCacheInfo(jICKCacheManager_queryCache, true);
    }

    public void saveDownloadInfoToMemory(CKDownloadInfo cKDownloadInfo) {
        CKResourceJniJNI.ICKCacheManager_saveDownloadInfoToMemory__SWIG_1(this.swigCPtr, this, CKDownloadInfo.getCPtr(cKDownloadInfo), cKDownloadInfo);
    }

    public ICKCacheManager(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void deleteUnusedCache(CacheType cacheType, BigInteger bigInteger) {
        CKResourceJniJNI.ICKCacheManager_deleteUnusedCache(this.swigCPtr, this, cacheType.swigValue(), bigInteger);
    }
}
