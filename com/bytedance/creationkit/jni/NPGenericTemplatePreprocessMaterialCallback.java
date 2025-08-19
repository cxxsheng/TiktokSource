package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPGenericTemplatePreprocessMaterialCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NPGenericTemplatePreprocessMaterialCallback() {
        this(NLEPresetJNI.new_NPGenericTemplatePreprocessMaterialCallback(), true);
        NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPGenericTemplatePreprocessMaterialCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback) {
        if (nPGenericTemplatePreprocessMaterialCallback == null) {
            return 0L;
        }
        return nPGenericTemplatePreprocessMaterialCallback.swigCPtr;
    }

    public void onProgress(float f) {
        if (getClass() == NPGenericTemplatePreprocessMaterialCallback.class) {
            NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_onProgress(this.swigCPtr, this, f);
        } else {
            NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_onProgressSwigExplicitNPGenericTemplatePreprocessMaterialCallback(this.swigCPtr, this, f);
        }
    }

    public NPGenericTemplatePreprocessMaterialCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFailure(ArrayList<NPMaterial> arrayList, NPError nPError) {
        if (getClass() == NPGenericTemplatePreprocessMaterialCallback.class) {
            NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_onFailure(this.swigCPtr, this, arrayList, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_onFailureSwigExplicitNPGenericTemplatePreprocessMaterialCallback(this.swigCPtr, this, arrayList, NPError.getCPtr(nPError), nPError);
        }
    }

    public void onSuccess(boolean z, ArrayList<NPMaterial> arrayList) {
        if (getClass() == NPGenericTemplatePreprocessMaterialCallback.class) {
            NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_onSuccess(this.swigCPtr, this, z, arrayList);
        } else {
            NLEPresetJNI.NPGenericTemplatePreprocessMaterialCallback_onSuccessSwigExplicitNPGenericTemplatePreprocessMaterialCallback(this.swigCPtr, this, z, arrayList);
        }
    }
}
