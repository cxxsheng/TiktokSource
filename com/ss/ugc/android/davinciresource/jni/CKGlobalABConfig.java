package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKGlobalABConfig {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int downloadConcurrentCount() {
        return CKResourceJniJNI.CKGlobalABConfig_downloadConcurrentCount(this.swigCPtr, this);
    }

    public boolean isCKCacheEnabled() {
        return CKResourceJniJNI.CKGlobalABConfig_isCKCacheEnabled(this.swigCPtr, this);
    }

    public boolean isCKDownloaderEnabledInDAV() {
        return CKResourceJniJNI.CKGlobalABConfig_isCKDownloaderEnabledInDAV(this.swigCPtr, this);
    }

    public boolean isCKDownloaderEnabledInEP() {
        return CKResourceJniJNI.CKGlobalABConfig_isCKDownloaderEnabledInEP(this.swigCPtr, this);
    }

    public boolean isDebugEnvironment() {
        return CKResourceJniJNI.CKGlobalABConfig_isDebugEnvironment(this.swigCPtr, this);
    }

    public boolean isEffectRemoteAssetEnabled() {
        return CKResourceJniJNI.CKGlobalABConfig_isEffectRemoteAssetEnabled(this.swigCPtr, this);
    }

    public boolean isLokiEffectCacheUpdatedEnable() {
        return CKResourceJniJNI.CKGlobalABConfig_isLokiEffectCacheUpdatedEnable(this.swigCPtr, this);
    }

    public boolean markUsedAsync() {
        return CKResourceJniJNI.CKGlobalABConfig_markUsedAsync(this.swigCPtr, this);
    }

    public boolean markUsedWhileCheckExist() {
        return CKResourceJniJNI.CKGlobalABConfig_markUsedWhileCheckExist(this.swigCPtr, this);
    }

    public boolean modelCheckFix() {
        return CKResourceJniJNI.CKGlobalABConfig_modelCheckFix(this.swigCPtr, this);
    }

    public int throttleNetSpeed() {
        return CKResourceJniJNI.CKGlobalABConfig_throttleNetSpeed(this.swigCPtr, this);
    }

    public int ttnetProtectTimeout() {
        return CKResourceJniJNI.CKGlobalABConfig_ttnetProtectTimeout(this.swigCPtr, this);
    }

    public CKGlobalABConfig() {
        this(CKResourceJniJNI.new_CKGlobalABConfig__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKGlobalABConfig(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(CKGlobalABConfig cKGlobalABConfig) {
        if (cKGlobalABConfig == null) {
            return 0L;
        }
        return cKGlobalABConfig.swigCPtr;
    }

    public static long swigRelease(CKGlobalABConfig cKGlobalABConfig) {
        if (cKGlobalABConfig != null) {
            if (cKGlobalABConfig.swigCMemOwn) {
                long j = cKGlobalABConfig.swigCPtr;
                cKGlobalABConfig.swigCMemOwn = false;
                cKGlobalABConfig.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public CKGlobalABConfig(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public CKGlobalABConfig(boolean z, boolean z2, boolean z3, boolean z4, int i, int i2, int i3, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this(CKResourceJniJNI.new_CKGlobalABConfig__SWIG_1(z, z2, z3, z4, i, i2, i3, z5, z6, z7, z8, z9), true);
    }
}
