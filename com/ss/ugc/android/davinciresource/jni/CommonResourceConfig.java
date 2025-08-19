package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class CommonResourceConfig {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getCacheDir() {
        return DavinciResourceJniJNI.CommonResourceConfig_cacheDir_get(this.swigCPtr, this);
    }

    public CommonResourceConfig() {
        this(DavinciResourceJniJNI.new_CommonResourceConfig(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_CommonResourceConfig(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(CommonResourceConfig commonResourceConfig) {
        if (commonResourceConfig == null) {
            return 0L;
        }
        return commonResourceConfig.swigCPtr;
    }

    public void setCacheDir(String str) {
        DavinciResourceJniJNI.CommonResourceConfig_cacheDir_set(this.swigCPtr, this, str);
    }

    public CommonResourceConfig(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
