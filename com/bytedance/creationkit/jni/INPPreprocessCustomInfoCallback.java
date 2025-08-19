package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class INPPreprocessCustomInfoCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPPreprocessCustomInfoCallback() {
        this(NLEPresetJNI.new_INPPreprocessCustomInfoCallback(), true);
        NLEPresetJNI.INPPreprocessCustomInfoCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPPreprocessCustomInfoCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPPreprocessCustomInfoCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPPreprocessCustomInfoCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback) {
        if (iNPPreprocessCustomInfoCallback == null) {
            return 0L;
        }
        return iNPPreprocessCustomInfoCallback.swigCPtr;
    }

    public INPPreprocessCustomInfoCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFailure(String str, NPError nPError) {
        if (getClass() == INPPreprocessCustomInfoCallback.class) {
            NLEPresetJNI.INPPreprocessCustomInfoCallback_onFailure(this.swigCPtr, this, str, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoCallback_onFailureSwigExplicitINPPreprocessCustomInfoCallback(this.swigCPtr, this, str, NPError.getCPtr(nPError), nPError);
        }
    }

    public void onProgress(String str, float f) {
        if (getClass() == INPPreprocessCustomInfoCallback.class) {
            NLEPresetJNI.INPPreprocessCustomInfoCallback_onProgress(this.swigCPtr, this, str, f);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoCallback_onProgressSwigExplicitINPPreprocessCustomInfoCallback(this.swigCPtr, this, str, f);
        }
    }

    public void onSuccess(String str, ArrayList<NPCustomInfoResource> arrayList) {
        if (getClass() == INPPreprocessCustomInfoCallback.class) {
            NLEPresetJNI.INPPreprocessCustomInfoCallback_onSuccess(this.swigCPtr, this, str, arrayList);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoCallback_onSuccessSwigExplicitINPPreprocessCustomInfoCallback(this.swigCPtr, this, str, arrayList);
        }
    }
}
