package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPGenericTemplatePreProcessCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NPGenericTemplatePreProcessCallback() {
        this(NLEPresetJNI.new_NPGenericTemplatePreProcessCallback(), true);
        NLEPresetJNI.NPGenericTemplatePreProcessCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.NPGenericTemplatePreProcessCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.NPGenericTemplatePreProcessCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPGenericTemplatePreProcessCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void onSuccess() {
        if (getClass() == NPGenericTemplatePreProcessCallback.class) {
            NLEPresetJNI.NPGenericTemplatePreProcessCallback_onSuccess(this.swigCPtr, this);
        } else {
            NLEPresetJNI.NPGenericTemplatePreProcessCallback_onSuccessSwigExplicitNPGenericTemplatePreProcessCallback(this.swigCPtr, this);
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback) {
        if (nPGenericTemplatePreProcessCallback == null) {
            return 0L;
        }
        return nPGenericTemplatePreProcessCallback.swigCPtr;
    }

    public void onFailure(NPError nPError) {
        if (getClass() == NPGenericTemplatePreProcessCallback.class) {
            NLEPresetJNI.NPGenericTemplatePreProcessCallback_onFailure(this.swigCPtr, this, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.NPGenericTemplatePreProcessCallback_onFailureSwigExplicitNPGenericTemplatePreProcessCallback(this.swigCPtr, this, NPError.getCPtr(nPError), nPError);
        }
    }

    public void onProgress(float f) {
        if (getClass() == NPGenericTemplatePreProcessCallback.class) {
            NLEPresetJNI.NPGenericTemplatePreProcessCallback_onProgress(this.swigCPtr, this, f);
        } else {
            NLEPresetJNI.NPGenericTemplatePreProcessCallback_onProgressSwigExplicitNPGenericTemplatePreProcessCallback(this.swigCPtr, this, f);
        }
    }

    public NPGenericTemplatePreProcessCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
