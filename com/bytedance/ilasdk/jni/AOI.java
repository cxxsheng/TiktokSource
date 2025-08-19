package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class AOI {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getDistance_() {
        return ILASDKDouyinJNI.AOI_distance__get(this.swigCPtr, this);
    }

    public String getName_() {
        return ILASDKDouyinJNI.AOI_name__get(this.swigCPtr, this);
    }

    public String getTypecode_() {
        return ILASDKDouyinJNI.AOI_typecode__get(this.swigCPtr, this);
    }

    public AOI() {
        this(ILASDKDouyinJNI.new_AOI(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_AOI(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AOI aoi) {
        if (aoi == null) {
            return 0L;
        }
        return aoi.swigCPtr;
    }

    public void setDistance_(int i) {
        ILASDKDouyinJNI.AOI_distance__set(this.swigCPtr, this, i);
    }

    public void setName_(String str) {
        ILASDKDouyinJNI.AOI_name__set(this.swigCPtr, this, str);
    }

    public void setTypecode_(String str) {
        ILASDKDouyinJNI.AOI_typecode__set(this.swigCPtr, this, str);
    }

    public AOI(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
