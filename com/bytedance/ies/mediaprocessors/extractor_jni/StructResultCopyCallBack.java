package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public class StructResultCopyCallBack {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public StructResultCopyCallBack() {
        this(MPFeatureExtractorJNI.new_StructResultCopyCallBack(), true);
        MPFeatureExtractorJNI.StructResultCopyCallBack_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MPFeatureExtractorJNI.StructResultCopyCallBack_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MPFeatureExtractorJNI.StructResultCopyCallBack_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MPFeatureExtractorJNI.delete_StructResultCopyCallBack(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(StructResultCopyCallBack structResultCopyCallBack) {
        if (structResultCopyCallBack == null) {
            return 0L;
        }
        return structResultCopyCallBack.swigCPtr;
    }

    public void onResult(byte[] bArr) {
        MPFeatureExtractorJNI.StructResultCopyCallBack_onResult(this.swigCPtr, this, bArr);
    }

    public StructResultCopyCallBack(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
