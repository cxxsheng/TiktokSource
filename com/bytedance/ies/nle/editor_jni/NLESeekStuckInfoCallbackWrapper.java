package com.bytedance.ies.nle.editor_jni;

import java.util.HashMap;

/* loaded from: classes19.dex */
public class NLESeekStuckInfoCallbackWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLESeekStuckInfoCallbackWrapper() {
        this(NLEMediaPublicJniJNI.new_NLESeekStuckInfoCallbackWrapper(), true);
        NLEMediaPublicJniJNI.NLESeekStuckInfoCallbackWrapper_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaPublicJniJNI.NLESeekStuckInfoCallbackWrapper_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaPublicJniJNI.NLESeekStuckInfoCallbackWrapper_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaPublicJniJNI.delete_NLESeekStuckInfoCallbackWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLESeekStuckInfoCallbackWrapper nLESeekStuckInfoCallbackWrapper) {
        if (nLESeekStuckInfoCallbackWrapper == null) {
            return 0L;
        }
        return nLESeekStuckInfoCallbackWrapper.swigCPtr;
    }

    public void onResult(HashMap<String, String> map) {
        NLEMediaPublicJniJNI.NLESeekStuckInfoCallbackWrapper_onResult(this.swigCPtr, this, map);
    }

    public NLESeekStuckInfoCallbackWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
