package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ILATagsResponse {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getName_() {
        return ILASDKDouyinJNI.ILATagsResponse_name__get(this.swigCPtr, this);
    }

    public float getScore_() {
        return ILASDKDouyinJNI.ILATagsResponse_score__get(this.swigCPtr, this);
    }

    public ILATagsResponse() {
        this(ILASDKDouyinJNI.new_ILATagsResponse(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_ILATagsResponse(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ILATagsResponse iLATagsResponse) {
        if (iLATagsResponse == null) {
            return 0L;
        }
        return iLATagsResponse.swigCPtr;
    }

    public void setName_(String str) {
        ILASDKDouyinJNI.ILATagsResponse_name__set(this.swigCPtr, this, str);
    }

    public void setScore_(float f) {
        ILASDKDouyinJNI.ILATagsResponse_score__set(this.swigCPtr, this, f);
    }

    public static long swigRelease(ILATagsResponse iLATagsResponse) {
        if (iLATagsResponse != null) {
            if (iLATagsResponse.swigCMemOwn) {
                long j = iLATagsResponse.swigCPtr;
                iLATagsResponse.swigCMemOwn = false;
                iLATagsResponse.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public ILATagsResponse(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
