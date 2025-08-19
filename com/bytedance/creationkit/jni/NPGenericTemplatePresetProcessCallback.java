package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPGenericTemplatePresetProcessCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NPGenericTemplatePresetProcessCallback() {
        this(NLEPresetJNI.new_NPGenericTemplatePresetProcessCallback(), true);
        NLEPresetJNI.NPGenericTemplatePresetProcessCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.NPGenericTemplatePresetProcessCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.NPGenericTemplatePresetProcessCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPGenericTemplatePresetProcessCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback) {
        if (nPGenericTemplatePresetProcessCallback == null) {
            return 0L;
        }
        return nPGenericTemplatePresetProcessCallback.swigCPtr;
    }

    public void onFailure(NPError nPError) {
        if (getClass() == NPGenericTemplatePresetProcessCallback.class) {
            NLEPresetJNI.NPGenericTemplatePresetProcessCallback_onFailure(this.swigCPtr, this, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.NPGenericTemplatePresetProcessCallback_onFailureSwigExplicitNPGenericTemplatePresetProcessCallback(this.swigCPtr, this, NPError.getCPtr(nPError), nPError);
        }
    }

    public void onProgress(float f) {
        if (getClass() == NPGenericTemplatePresetProcessCallback.class) {
            NLEPresetJNI.NPGenericTemplatePresetProcessCallback_onProgress(this.swigCPtr, this, f);
        } else {
            NLEPresetJNI.NPGenericTemplatePresetProcessCallback_onProgressSwigExplicitNPGenericTemplatePresetProcessCallback(this.swigCPtr, this, f);
        }
    }

    public void onSuccess(NPPreset nPPreset) {
        if (getClass() == NPGenericTemplatePresetProcessCallback.class) {
            NLEPresetJNI.NPGenericTemplatePresetProcessCallback_onSuccess(this.swigCPtr, this, NPPreset.getCPtr(nPPreset), nPPreset);
        } else {
            NLEPresetJNI.NPGenericTemplatePresetProcessCallback_onSuccessSwigExplicitNPGenericTemplatePresetProcessCallback(this.swigCPtr, this, NPPreset.getCPtr(nPPreset), nPPreset);
        }
    }

    public NPGenericTemplatePresetProcessCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
