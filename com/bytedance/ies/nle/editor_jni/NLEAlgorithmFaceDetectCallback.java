package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes49.dex */
public class NLEAlgorithmFaceDetectCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEAlgorithmFaceDetectCallback() {
        this(NLEMediaJniJNI.new_NLEAlgorithmFaceDetectCallback(), true);
        NLEMediaJniJNI.NLEAlgorithmFaceDetectCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaJniJNI.NLEAlgorithmFaceDetectCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaJniJNI.NLEAlgorithmFaceDetectCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLEAlgorithmFaceDetectCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEAlgorithmFaceDetectCallback nLEAlgorithmFaceDetectCallback) {
        if (nLEAlgorithmFaceDetectCallback == null) {
            return 0L;
        }
        return nLEAlgorithmFaceDetectCallback.swigCPtr;
    }

    public void onResult(ArrayList<NLEFaceDetectResult> arrayList) {
        NLEMediaJniJNI.NLEAlgorithmFaceDetectCallback_onResult(this.swigCPtr, this, arrayList);
    }

    public NLEAlgorithmFaceDetectCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
