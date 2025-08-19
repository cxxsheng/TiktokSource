package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ExtraFrameDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ExtraFrameDelegate() {
        this(ILAMaterialSDKJNI.new_ExtraFrameDelegate(), true);
        ILAMaterialSDKJNI.ExtraFrameDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.ExtraFrameDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.ExtraFrameDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ExtraFrameDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ExtraFrameDelegate extraFrameDelegate) {
        if (extraFrameDelegate == null) {
            return 0L;
        }
        return extraFrameDelegate.swigCPtr;
    }

    public LongVector ExtraFrame(long j) {
        long jExtraFrameDelegate_ExtraFrameSwigExplicitExtraFrameDelegate;
        if (getClass() == ExtraFrameDelegate.class) {
            jExtraFrameDelegate_ExtraFrameSwigExplicitExtraFrameDelegate = ILAMaterialSDKJNI.ExtraFrameDelegate_ExtraFrame(this.swigCPtr, this, j);
        } else {
            jExtraFrameDelegate_ExtraFrameSwigExplicitExtraFrameDelegate = ILAMaterialSDKJNI.ExtraFrameDelegate_ExtraFrameSwigExplicitExtraFrameDelegate(this.swigCPtr, this, j);
        }
        return new LongVector(jExtraFrameDelegate_ExtraFrameSwigExplicitExtraFrameDelegate, true);
    }

    public ExtraFrameDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
