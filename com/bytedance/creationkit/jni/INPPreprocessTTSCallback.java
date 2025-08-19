package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class INPPreprocessTTSCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPPreprocessTTSCallback() {
        this(NLEPresetJNI.new_INPPreprocessTTSCallback(), true);
        NLEPresetJNI.INPPreprocessTTSCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPPreprocessTTSCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPPreprocessTTSCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPPreprocessTTSCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPPreprocessTTSCallback iNPPreprocessTTSCallback) {
        if (iNPPreprocessTTSCallback == null) {
            return 0L;
        }
        return iNPPreprocessTTSCallback.swigCPtr;
    }

    public INPPreprocessTTSCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFailure(String str, String str2, NPError nPError) {
        if (getClass() == INPPreprocessTTSCallback.class) {
            NLEPresetJNI.INPPreprocessTTSCallback_onFailure(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessTTSCallback_onFailureSwigExplicitINPPreprocessTTSCallback(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        }
    }

    public void onProgress(String str, String str2, float f) {
        if (getClass() == INPPreprocessTTSCallback.class) {
            NLEPresetJNI.INPPreprocessTTSCallback_onProgress(this.swigCPtr, this, str, str2, f);
        } else {
            NLEPresetJNI.INPPreprocessTTSCallback_onProgressSwigExplicitINPPreprocessTTSCallback(this.swigCPtr, this, str, str2, f);
        }
    }

    public void onSuccess(String str, String str2, ArrayList<NLEPreprocessResource> arrayList) {
        if (getClass() == INPPreprocessTTSCallback.class) {
            NLEPresetJNI.INPPreprocessTTSCallback_onSuccess(this.swigCPtr, this, str, str2, arrayList);
        } else {
            NLEPresetJNI.INPPreprocessTTSCallback_onSuccessSwigExplicitINPPreprocessTTSCallback(this.swigCPtr, this, str, str2, arrayList);
        }
    }
}
