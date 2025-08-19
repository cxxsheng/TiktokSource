package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class IRecommendResponse {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_IRecommendResponse(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IRecommendResponse iRecommendResponse) {
        if (iRecommendResponse == null) {
            return 0L;
        }
        return iRecommendResponse.swigCPtr;
    }

    public IRecommendResponse(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void OnResponse(int i, String str) {
        SmartScanJNI.IRecommendResponse_OnResponse(this.swigCPtr, this, i, str);
    }

    public void OnError(int i, int i2, String str) {
        SmartScanJNI.IRecommendResponse_OnError(this.swigCPtr, this, i, i2, str);
    }
}
