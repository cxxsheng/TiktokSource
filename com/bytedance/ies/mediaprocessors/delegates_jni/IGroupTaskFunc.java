package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public class IGroupTaskFunc {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public IGroupTaskFunc() {
        this(MediaDelegatesJNI.new_IGroupTaskFunc(), true);
        MediaDelegatesJNI.IGroupTaskFunc_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MediaDelegatesJNI.IGroupTaskFunc_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MediaDelegatesJNI.IGroupTaskFunc_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MediaDelegatesJNI.delete_IGroupTaskFunc(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IGroupTaskFunc iGroupTaskFunc) {
        if (iGroupTaskFunc == null) {
            return 0L;
        }
        return iGroupTaskFunc.swigCPtr;
    }

    public void execute(VoidVoidFunc voidVoidFunc) {
        MediaDelegatesJNI.IGroupTaskFunc_execute(this.swigCPtr, this, VoidVoidFunc.getCPtr(voidVoidFunc), voidVoidFunc);
    }

    public IGroupTaskFunc(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
