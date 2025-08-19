package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class INPDynamicTemplateDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPDynamicTemplateDelegate() {
        this(NLEPresetJNI.new_INPDynamicTemplateDelegate(), true);
        NLEPresetJNI.INPDynamicTemplateDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPDynamicTemplateDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPDynamicTemplateDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPDynamicTemplateDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPDynamicTemplateDelegate iNPDynamicTemplateDelegate) {
        if (iNPDynamicTemplateDelegate == null) {
            return 0L;
        }
        return iNPDynamicTemplateDelegate.swigCPtr;
    }

    public INPDynamicTemplateDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void cancel(String str, String str2) {
        if (getClass() == INPDynamicTemplateDelegate.class) {
            NLEPresetJNI.INPDynamicTemplateDelegate_cancel(this.swigCPtr, this, str, str2);
        } else {
            NLEPresetJNI.INPDynamicTemplateDelegate_cancelSwigExplicitINPDynamicTemplateDelegate(this.swigCPtr, this, str, str2);
        }
    }

    public void start(String str, String str2) {
        if (getClass() == INPDynamicTemplateDelegate.class) {
            NLEPresetJNI.INPDynamicTemplateDelegate_start(this.swigCPtr, this, str, str2);
        } else {
            NLEPresetJNI.INPDynamicTemplateDelegate_startSwigExplicitINPDynamicTemplateDelegate(this.swigCPtr, this, str, str2);
        }
    }

    public void error(String str, String str2, NPError nPError) {
        if (getClass() == INPDynamicTemplateDelegate.class) {
            NLEPresetJNI.INPDynamicTemplateDelegate_error(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPDynamicTemplateDelegate_errorSwigExplicitINPDynamicTemplateDelegate(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        }
    }

    public void finish(String str, String str2, NPError nPError) {
        if (getClass() == INPDynamicTemplateDelegate.class) {
            NLEPresetJNI.INPDynamicTemplateDelegate_finish(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPDynamicTemplateDelegate_finishSwigExplicitINPDynamicTemplateDelegate(this.swigCPtr, this, str, str2, NPError.getCPtr(nPError), nPError);
        }
    }

    public void requestMusicBeatsInfo(String str, String str2, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback) {
        if (getClass() == INPDynamicTemplateDelegate.class) {
            NLEPresetJNI.INPDynamicTemplateDelegate_requestMusicBeatsInfo(this.swigCPtr, this, str, str2, INPDynamicTemplateResultCallback.getCPtr(iNPDynamicTemplateResultCallback), iNPDynamicTemplateResultCallback);
        } else {
            NLEPresetJNI.INPDynamicTemplateDelegate_requestMusicBeatsInfoSwigExplicitINPDynamicTemplateDelegate(this.swigCPtr, this, str, str2, INPDynamicTemplateResultCallback.getCPtr(iNPDynamicTemplateResultCallback), iNPDynamicTemplateResultCallback);
        }
    }

    public void requestTransitionInfo(String str, String str2, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback) {
        if (getClass() == INPDynamicTemplateDelegate.class) {
            NLEPresetJNI.INPDynamicTemplateDelegate_requestTransitionInfo(this.swigCPtr, this, str, str2, INPDynamicTemplateResultCallback.getCPtr(iNPDynamicTemplateResultCallback), iNPDynamicTemplateResultCallback);
        } else {
            NLEPresetJNI.INPDynamicTemplateDelegate_requestTransitionInfoSwigExplicitINPDynamicTemplateDelegate(this.swigCPtr, this, str, str2, INPDynamicTemplateResultCallback.getCPtr(iNPDynamicTemplateResultCallback), iNPDynamicTemplateResultCallback);
        }
    }
}
