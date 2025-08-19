package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class DAVGcmCryptFunc {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public DAVGcmCryptFunc() {
        this(DavinciResourceJniJNI.new_DAVGcmCryptFunc(), true);
        DavinciResourceJniJNI.DAVGcmCryptFunc_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        DavinciResourceJniJNI.DAVGcmCryptFunc_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        DavinciResourceJniJNI.DAVGcmCryptFunc_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_DAVGcmCryptFunc(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(DAVGcmCryptFunc dAVGcmCryptFunc) {
        if (dAVGcmCryptFunc == null) {
            return 0L;
        }
        return dAVGcmCryptFunc.swigCPtr;
    }

    public DAVGcmCryptFunc(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public String decrypt(String str, String str2) {
        return DavinciResourceJniJNI.DAVGcmCryptFunc_decrypt(this.swigCPtr, this, str, str2);
    }
}
