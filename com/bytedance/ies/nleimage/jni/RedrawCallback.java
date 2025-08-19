package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public class RedrawCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public RedrawCallback() {
        this(NLEImageSwigJNI.new_RedrawCallback(), true);
        NLEImageSwigJNI.RedrawCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEImageSwigJNI.RedrawCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEImageSwigJNI.RedrawCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEImageSwigJNI.delete_RedrawCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RedrawCallback redrawCallback) {
        if (redrawCallback == null) {
            return 0L;
        }
        return redrawCallback.swigCPtr;
    }

    public void onRedrawFinish(String str) {
        NLEImageSwigJNI.RedrawCallback_onRedrawFinish(this.swigCPtr, this, str);
    }

    public RedrawCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
