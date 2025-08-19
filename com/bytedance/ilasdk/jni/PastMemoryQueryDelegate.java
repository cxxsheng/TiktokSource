package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class PastMemoryQueryDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public PastMemoryQueryDelegate() {
        this(ILASDKDouyinJNI.new_PastMemoryQueryDelegate(), true);
        ILASDKDouyinJNI.PastMemoryQueryDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.PastMemoryQueryDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.PastMemoryQueryDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_PastMemoryQueryDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(PastMemoryQueryDelegate pastMemoryQueryDelegate) {
        if (pastMemoryQueryDelegate == null) {
            return 0L;
        }
        return pastMemoryQueryDelegate.swigCPtr;
    }

    public boolean QueryUpload(String str) {
        if (getClass() == PastMemoryQueryDelegate.class) {
            return ILASDKDouyinJNI.PastMemoryQueryDelegate_QueryUpload(this.swigCPtr, this, str);
        }
        return ILASDKDouyinJNI.PastMemoryQueryDelegate_QueryUploadSwigExplicitPastMemoryQueryDelegate(this.swigCPtr, this, str);
    }

    public PastMemoryQueryDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
