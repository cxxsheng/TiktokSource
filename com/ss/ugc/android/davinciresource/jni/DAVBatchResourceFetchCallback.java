package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class DAVBatchResourceFetchCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public DAVBatchResourceFetchCallback() {
        this(DavinciResourceJniJNI.new_DAVBatchResourceFetchCallback(), true);
        DavinciResourceJniJNI.DAVBatchResourceFetchCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        DavinciResourceJniJNI.DAVBatchResourceFetchCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        DavinciResourceJniJNI.DAVBatchResourceFetchCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_DAVBatchResourceFetchCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(DAVBatchResourceFetchCallback dAVBatchResourceFetchCallback) {
        if (dAVBatchResourceFetchCallback == null) {
            return 0L;
        }
        return dAVBatchResourceFetchCallback.swigCPtr;
    }

    public void onSuccess(DAVResource dAVResource) {
        DavinciResourceJniJNI.DAVBatchResourceFetchCallback_onSuccess(this.swigCPtr, this, DAVResource.getCPtr(dAVResource), dAVResource);
    }

    public DAVBatchResourceFetchCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onError(DAVResource dAVResource, int i) {
        DavinciResourceJniJNI.DAVBatchResourceFetchCallback_onError(this.swigCPtr, this, DAVResource.getCPtr(dAVResource), dAVResource, i);
    }
}
