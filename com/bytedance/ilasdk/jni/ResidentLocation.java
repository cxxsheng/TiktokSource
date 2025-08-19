package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ResidentLocation {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getCity_() {
        return ILASDKDouyinJNI.ResidentLocation_city__get(this.swigCPtr, this);
    }

    public String getCountry_() {
        return ILASDKDouyinJNI.ResidentLocation_country__get(this.swigCPtr, this);
    }

    public ResidentLocation() {
        this(ILASDKDouyinJNI.new_ResidentLocation(), true);
    }

    public ResidentType getType_() {
        return ResidentType.swigToEnum(ILASDKDouyinJNI.ResidentLocation_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_ResidentLocation(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ResidentLocation residentLocation) {
        if (residentLocation == null) {
            return 0L;
        }
        return residentLocation.swigCPtr;
    }

    public void setCity_(String str) {
        ILASDKDouyinJNI.ResidentLocation_city__set(this.swigCPtr, this, str);
    }

    public void setCountry_(String str) {
        ILASDKDouyinJNI.ResidentLocation_country__set(this.swigCPtr, this, str);
    }

    public void setType_(ResidentType residentType) {
        ILASDKDouyinJNI.ResidentLocation_type__set(this.swigCPtr, this, residentType.swigValue());
    }

    public ResidentLocation(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
