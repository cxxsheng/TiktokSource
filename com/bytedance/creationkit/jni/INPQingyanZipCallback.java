package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class INPQingyanZipCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPQingyanZipCallback() {
        this(NLEPresetJNI.new_INPQingyanZipCallback(), true);
        NLEPresetJNI.INPQingyanZipCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPQingyanZipCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPQingyanZipCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPQingyanZipCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPQingyanZipCallback iNPQingyanZipCallback) {
        if (iNPQingyanZipCallback == null) {
            return 0L;
        }
        return iNPQingyanZipCallback.swigCPtr;
    }

    public void onProgress(float f) {
        NLEPresetJNI.INPQingyanZipCallback_onProgress(this.swigCPtr, this, f);
    }

    public INPQingyanZipCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFinish(String str, String str2) {
        NLEPresetJNI.INPQingyanZipCallback_onFinish(this.swigCPtr, this, str, str2);
    }
}
