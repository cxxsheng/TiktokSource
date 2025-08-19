package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class INPPreprocessAIGCCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPPreprocessAIGCCallback() {
        this(NLEPresetJNI.new_INPPreprocessAIGCCallback(), true);
        NLEPresetJNI.INPPreprocessAIGCCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPPreprocessAIGCCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPPreprocessAIGCCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPPreprocessAIGCCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPPreprocessAIGCCallback iNPPreprocessAIGCCallback) {
        if (iNPPreprocessAIGCCallback == null) {
            return 0L;
        }
        return iNPPreprocessAIGCCallback.swigCPtr;
    }

    public INPPreprocessAIGCCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFailure(String str, String str2, NPError nPError) {
        if (getClass() == INPPreprocessAIGCCallback.class) {
            NLEPresetJNI.INPPreprocessAIGCCallback_onFailure(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessAIGCCallback_onFailureSwigExplicitINPPreprocessAIGCCallback(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        }
    }

    public void onProgress(String str, String str2, float f) {
        if (getClass() == INPPreprocessAIGCCallback.class) {
            NLEPresetJNI.INPPreprocessAIGCCallback_onProgress(this.swigCPtr, this, str, str2, f);
        } else {
            NLEPresetJNI.INPPreprocessAIGCCallback_onProgressSwigExplicitINPPreprocessAIGCCallback(this.swigCPtr, this, str, str2, f);
        }
    }

    public void onSuccess(String str, String str2, ArrayList<NLEPreprocessResource> arrayList) {
        if (getClass() == INPPreprocessAIGCCallback.class) {
            NLEPresetJNI.INPPreprocessAIGCCallback_onSuccess(this.swigCPtr, this, str, str2, arrayList);
        } else {
            NLEPresetJNI.INPPreprocessAIGCCallback_onSuccessSwigExplicitINPPreprocessAIGCCallback(this.swigCPtr, this, str, str2, arrayList);
        }
    }
}
