package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public class RequestCallBack {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public RequestCallBack() {
        this(MediaDelegatesJNI.new_RequestCallBack(), true);
        MediaDelegatesJNI.RequestCallBack_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MediaDelegatesJNI.RequestCallBack_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MediaDelegatesJNI.RequestCallBack_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MediaDelegatesJNI.delete_RequestCallBack(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RequestCallBack requestCallBack) {
        if (requestCallBack == null) {
            return 0L;
        }
        return requestCallBack.swigCPtr;
    }

    public void onResult(ResponseBody responseBody) {
        long j;
        long j2 = this.swigCPtr;
        if (responseBody == null) {
            j = 0;
        } else {
            j = responseBody.LIZ;
        }
        MediaDelegatesJNI.RequestCallBack_onResult(j2, this, j, responseBody);
    }

    public RequestCallBack(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
