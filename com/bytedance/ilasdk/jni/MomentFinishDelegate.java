package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class MomentFinishDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public MomentFinishDelegate() {
        this(ILASDKDouyinJNI.new_MomentFinishDelegate(), true);
        ILASDKDouyinJNI.MomentFinishDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.MomentFinishDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.MomentFinishDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_MomentFinishDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(MomentFinishDelegate momentFinishDelegate) {
        if (momentFinishDelegate == null) {
            return 0L;
        }
        return momentFinishDelegate.swigCPtr;
    }

    public MomentFinishDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void Finish(int i, boolean z, MomentVector momentVector) {
        if (getClass() == MomentFinishDelegate.class) {
            ILASDKDouyinJNI.MomentFinishDelegate_Finish(this.swigCPtr, this, i, z, MomentVector.getCPtr(momentVector), momentVector);
        } else {
            ILASDKDouyinJNI.MomentFinishDelegate_FinishSwigExplicitMomentFinishDelegate(this.swigCPtr, this, i, z, MomentVector.getCPtr(momentVector), momentVector);
        }
    }
}
