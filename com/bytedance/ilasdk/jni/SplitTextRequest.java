package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SplitTextRequest extends RequestParams {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public void finalize() {
        delete();
    }

    public SplitTextRequest() {
        this(ILASDKDouyinJNI.new_SplitTextRequest(), true);
    }

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                ILASDKDouyinJNI.delete_SplitTextRequest(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public StringVector getData() {
        long jSplitTextRequest_data_get = ILASDKDouyinJNI.SplitTextRequest_data_get(this.swigCPtr, this);
        if (jSplitTextRequest_data_get == 0) {
            return null;
        }
        return new StringVector(jSplitTextRequest_data_get, false);
    }

    public static long getCPtr(SplitTextRequest splitTextRequest) {
        if (splitTextRequest == null) {
            return 0L;
        }
        return splitTextRequest.swigCPtr;
    }

    @Override // com.bytedance.ilasdk.jni.RequestParams
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setData(StringVector stringVector) {
        ILASDKDouyinJNI.SplitTextRequest_data_set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public SplitTextRequest(long j, boolean z) {
        super(ILASDKDouyinJNI.SplitTextRequest_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
