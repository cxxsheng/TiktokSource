package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class MomentTimeDuration {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getEnd_() {
        return ILASDKDouyinJNI.MomentTimeDuration_end__get(this.swigCPtr, this);
    }

    public String getStart_() {
        return ILASDKDouyinJNI.MomentTimeDuration_start__get(this.swigCPtr, this);
    }

    public MomentTimeDuration() {
        this(ILASDKDouyinJNI.new_MomentTimeDuration(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_MomentTimeDuration(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(MomentTimeDuration momentTimeDuration) {
        if (momentTimeDuration == null) {
            return 0L;
        }
        return momentTimeDuration.swigCPtr;
    }

    public void setEnd_(String str) {
        ILASDKDouyinJNI.MomentTimeDuration_end__set(this.swigCPtr, this, str);
    }

    public void setStart_(String str) {
        ILASDKDouyinJNI.MomentTimeDuration_start__set(this.swigCPtr, this, str);
    }

    public static long swigRelease(MomentTimeDuration momentTimeDuration) {
        if (momentTimeDuration != null) {
            if (momentTimeDuration.swigCMemOwn) {
                long j = momentTimeDuration.swigCPtr;
                momentTimeDuration.swigCMemOwn = false;
                momentTimeDuration.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public MomentTimeDuration(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
