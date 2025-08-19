package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public class VoidFloatFunc {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public VoidFloatFunc() {
        this(MediaDelegatesJNI.new_VoidFloatFunc(), true);
        MediaDelegatesJNI.VoidFloatFunc_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MediaDelegatesJNI.VoidFloatFunc_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MediaDelegatesJNI.VoidFloatFunc_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MediaDelegatesJNI.delete_VoidFloatFunc(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(VoidFloatFunc voidFloatFunc) {
        if (voidFloatFunc == null) {
            return 0L;
        }
        return voidFloatFunc.swigCPtr;
    }

    public void execute(float f) {
        MediaDelegatesJNI.VoidFloatFunc_execute(this.swigCPtr, this, f);
    }

    public VoidFloatFunc(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
