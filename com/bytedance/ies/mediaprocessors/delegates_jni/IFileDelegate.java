package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public class IFileDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public IFileDelegate() {
        this(MediaDelegatesJNI.new_IFileDelegate(), true);
        MediaDelegatesJNI.IFileDelegate_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MediaDelegatesJNI.IFileDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MediaDelegatesJNI.IFileDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MediaDelegatesJNI.delete_IFileDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IFileDelegate iFileDelegate) {
        if (iFileDelegate == null) {
            return 0L;
        }
        return iFileDelegate.swigCPtr;
    }

    public void getTosUrl(String str) {
        MediaDelegatesJNI.IFileDelegate_getTosUrl__SWIG_1(this.swigCPtr, this, str);
    }

    public boolean isExist(String str) {
        return MediaDelegatesJNI.IFileDelegate_isExist(this.swigCPtr, this, str);
    }

    public IFileDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public String compress(String str, String str2) {
        return MediaDelegatesJNI.IFileDelegate_compress(this.swigCPtr, this, str, str2);
    }

    public boolean writeBase64ToFile(String str, String str2) {
        return MediaDelegatesJNI.IFileDelegate_writeBase64ToFile(this.swigCPtr, this, str, str2);
    }

    public void getTosUrl(String str, TosCallBack tosCallBack) {
        MediaDelegatesJNI.IFileDelegate_getTosUrl__SWIG_0(this.swigCPtr, this, str, TosCallBack.getCPtr(tosCallBack), tosCallBack);
    }

    public boolean unZip(String str, String str2, boolean z) {
        return MediaDelegatesJNI.IFileDelegate_unZip(this.swigCPtr, this, str, str2, z);
    }
}
