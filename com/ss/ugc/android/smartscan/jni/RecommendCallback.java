package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class RecommendCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public RecommendCallback() {
        this(SmartScanJNI.new_RecommendCallback(), true);
        SmartScanJNI.RecommendCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.RecommendCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.RecommendCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_RecommendCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RecommendCallback recommendCallback) {
        if (recommendCallback == null) {
            return 0L;
        }
        return recommendCallback.swigCPtr;
    }

    public void onSuccess(RecommendResult recommendResult) {
        SmartScanJNI.RecommendCallback_onSuccess(this.swigCPtr, this, RecommendResult.getCPtr(recommendResult), recommendResult);
    }

    public RecommendCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFail(int i, String str) {
        SmartScanJNI.RecommendCallback_onFail(this.swigCPtr, this, i, str);
    }
}
