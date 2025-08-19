package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEImageRedrawCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEImageRedrawCallback() {
        this(NLEMediaJniJNI.new_NLEImageRedrawCallback(), true);
        NLEMediaJniJNI.NLEImageRedrawCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaJniJNI.NLEImageRedrawCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaJniJNI.NLEImageRedrawCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLEImageRedrawCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEImageRedrawCallback nLEImageRedrawCallback) {
        if (nLEImageRedrawCallback == null) {
            return 0L;
        }
        return nLEImageRedrawCallback.swigCPtr;
    }

    public void onRedrawFinish(String str) {
        NLEMediaJniJNI.NLEImageRedrawCallback_onRedrawFinish(this.swigCPtr, this, str);
    }

    public NLEImageRedrawCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
