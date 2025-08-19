package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public class ByteArrayCallBack {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ByteArrayCallBack() {
        this(MPFeatureExtractorJNI.new_ByteArrayCallBack(), true);
        MPFeatureExtractorJNI.ByteArrayCallBack_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MPFeatureExtractorJNI.ByteArrayCallBack_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MPFeatureExtractorJNI.ByteArrayCallBack_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MPFeatureExtractorJNI.delete_ByteArrayCallBack(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ByteArrayCallBack byteArrayCallBack) {
        if (byteArrayCallBack == null) {
            return 0L;
        }
        return byteArrayCallBack.swigCPtr;
    }

    public void onResult(byte[] bArr) {
        MPFeatureExtractorJNI.ByteArrayCallBack_onResult(this.swigCPtr, this, bArr);
    }

    public ByteArrayCallBack(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
