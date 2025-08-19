package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class CKRequestCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public CKRequestCallback() {
        this(CKResourceJniJNI.new_CKRequestCallback(), true);
        CKResourceJniJNI.CKRequestCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        CKResourceJniJNI.CKRequestCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        CKResourceJniJNI.CKRequestCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                CKResourceJniJNI.delete_CKRequestCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(CKRequestCallback cKRequestCallback) {
        if (cKRequestCallback == null) {
            return 0L;
        }
        return cKRequestCallback.swigCPtr;
    }

    public void onFinish(CKHttpResponse cKHttpResponse) {
        if (getClass() == CKRequestCallback.class) {
            CKResourceJniJNI.CKRequestCallback_onFinish(this.swigCPtr, this, CKHttpResponse.getCPtr(cKHttpResponse), cKHttpResponse);
        } else {
            CKResourceJniJNI.CKRequestCallback_onFinishSwigExplicitCKRequestCallback(this.swigCPtr, this, CKHttpResponse.getCPtr(cKHttpResponse), cKHttpResponse);
        }
    }

    public CKRequestCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
