package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public class IResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public IResult() {
        this(MPFeatureExtractorJNI.new_IResult(), true);
        MPFeatureExtractorJNI.IResult_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MPFeatureExtractorJNI.IResult_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MPFeatureExtractorJNI.IResult_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MPFeatureExtractorJNI.delete_IResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IResult iResult) {
        if (iResult == null) {
            return 0L;
        }
        return iResult.swigCPtr;
    }

    public IResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
