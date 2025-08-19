package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class IRecommendRequest {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public IRecommendRequest() {
        this(SmartScanJNI.new_IRecommendRequest(), true);
        SmartScanJNI.IRecommendRequest_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.IRecommendRequest_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.IRecommendRequest_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_IRecommendRequest(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IRecommendRequest iRecommendRequest) {
        if (iRecommendRequest == null) {
            return 0L;
        }
        return iRecommendRequest.swigCPtr;
    }

    public IRecommendRequest(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void sendRequest(int i, RecommendParams recommendParams, IRecommendResponse iRecommendResponse) {
        SmartScanJNI.IRecommendRequest_sendRequest(this.swigCPtr, this, i, RecommendParams.getCPtr(recommendParams), recommendParams, IRecommendResponse.getCPtr(iRecommendResponse), iRecommendResponse);
    }
}
