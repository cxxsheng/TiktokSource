package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class LocationResponse extends ResponseBody {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public void finalize() {
        delete();
    }

    public LocationResponse() {
        this(ILASDKDouyinJNI.new_LocationResponse(), true);
    }

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                ILASDKDouyinJNI.delete_LocationResponse(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public LocationVector getData() {
        long jLocationResponse_data_get = ILASDKDouyinJNI.LocationResponse_data_get(this.swigCPtr, this);
        if (jLocationResponse_data_get == 0) {
            return null;
        }
        return new LocationVector(jLocationResponse_data_get, false);
    }

    public static long getCPtr(LocationResponse locationResponse) {
        if (locationResponse == null) {
            return 0L;
        }
        return locationResponse.swigCPtr;
    }

    @Override // com.bytedance.ilasdk.jni.ResponseBody
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setData(LocationVector locationVector) {
        ILASDKDouyinJNI.LocationResponse_data_set(this.swigCPtr, this, LocationVector.getCPtr(locationVector), locationVector);
    }

    public LocationResponse(long j, boolean z) {
        super(ILASDKDouyinJNI.LocationResponse_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
