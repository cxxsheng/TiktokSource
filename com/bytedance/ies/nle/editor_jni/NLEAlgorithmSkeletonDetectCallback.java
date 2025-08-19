package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes49.dex */
public class NLEAlgorithmSkeletonDetectCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEAlgorithmSkeletonDetectCallback() {
        this(NLEMediaJniJNI.new_NLEAlgorithmSkeletonDetectCallback(), true);
        NLEMediaJniJNI.NLEAlgorithmSkeletonDetectCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaJniJNI.NLEAlgorithmSkeletonDetectCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaJniJNI.NLEAlgorithmSkeletonDetectCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLEAlgorithmSkeletonDetectCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEAlgorithmSkeletonDetectCallback nLEAlgorithmSkeletonDetectCallback) {
        if (nLEAlgorithmSkeletonDetectCallback == null) {
            return 0L;
        }
        return nLEAlgorithmSkeletonDetectCallback.swigCPtr;
    }

    public void onResult(ArrayList<NLESkeletonDetectResult> arrayList) {
        NLEMediaJniJNI.NLEAlgorithmSkeletonDetectCallback_onResult(this.swigCPtr, this, arrayList);
    }

    public NLEAlgorithmSkeletonDetectCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
