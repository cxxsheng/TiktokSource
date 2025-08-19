package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ParseLocationRequest extends RequestParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                ILASDKDouyinJNI.delete_ParseLocationRequest(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public LatLongVector getData() {
        long jParseLocationRequest_data_get = ILASDKDouyinJNI.ParseLocationRequest_data_get(this.swigCPtr, this);
        if (jParseLocationRequest_data_get == 0) {
            return null;
        }
        return new LatLongVector(jParseLocationRequest_data_get, false);
    }

    public static long getCPtr(ParseLocationRequest parseLocationRequest) {
        if (parseLocationRequest == null) {
            return 0L;
        }
        return parseLocationRequest.swigCPtr;
    }

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setData(LatLongVector latLongVector) {
        ILASDKDouyinJNI.ParseLocationRequest_data_set(this.swigCPtr, this, LatLongVector.getCPtr(latLongVector), latLongVector);
    }

    public ParseLocationRequest(boolean z) {
        this(ILASDKDouyinJNI.new_ParseLocationRequest(z), true);
    }

    public ParseLocationRequest(long j, boolean z) {
        super(ILASDKDouyinJNI.ParseLocationRequest_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
