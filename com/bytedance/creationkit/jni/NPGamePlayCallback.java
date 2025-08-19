package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPGamePlayCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NPGamePlayCallback() {
        this(NLEPresetJNI.new_NPGamePlayCallback(), true);
        NLEPresetJNI.NPGamePlayCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.NPGamePlayCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.NPGamePlayCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPGamePlayCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPGamePlayCallback nPGamePlayCallback) {
        if (nPGamePlayCallback == null) {
            return 0L;
        }
        return nPGamePlayCallback.swigCPtr;
    }

    public void onProgress(float f) {
        NLEPresetJNI.NPGamePlayCallback_onProgress(this.swigCPtr, this, f);
    }

    public NPGamePlayCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onError(int i, String str) {
        NLEPresetJNI.NPGamePlayCallback_onError(this.swigCPtr, this, i, str);
    }

    public void onSuccess(String str, NPGamePlayResourceType nPGamePlayResourceType) {
        NLEPresetJNI.NPGamePlayCallback_onSuccess(this.swigCPtr, this, str, nPGamePlayResourceType.swigValue());
    }
}
