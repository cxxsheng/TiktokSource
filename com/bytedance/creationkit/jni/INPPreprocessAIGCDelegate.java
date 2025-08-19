package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class INPPreprocessAIGCDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPPreprocessAIGCDelegate() {
        this(NLEPresetJNI.new_INPPreprocessAIGCDelegate(), true);
        NLEPresetJNI.INPPreprocessAIGCDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPPreprocessAIGCDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPPreprocessAIGCDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPPreprocessAIGCDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPPreprocessAIGCDelegate iNPPreprocessAIGCDelegate) {
        if (iNPPreprocessAIGCDelegate == null) {
            return 0L;
        }
        return iNPPreprocessAIGCDelegate.swigCPtr;
    }

    public void cancel(NPAIGCRequestInfo nPAIGCRequestInfo) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            NLEPresetJNI.INPPreprocessAIGCDelegate_cancel(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo);
        } else {
            NLEPresetJNI.INPPreprocessAIGCDelegate_cancelSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo);
        }
    }

    public void preparedAIGCTaskIDList(ArrayList<NPAIGCRequestInfo> arrayList) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            NLEPresetJNI.INPPreprocessAIGCDelegate_preparedAIGCTaskIDList(this.swigCPtr, this, arrayList);
        } else {
            NLEPresetJNI.INPPreprocessAIGCDelegate_preparedAIGCTaskIDListSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, arrayList);
        }
    }

    public void start(NPAIGCRequestInfo nPAIGCRequestInfo) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            NLEPresetJNI.INPPreprocessAIGCDelegate_start(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo);
        } else {
            NLEPresetJNI.INPPreprocessAIGCDelegate_startSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo);
        }
    }

    public INPPreprocessAIGCDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public boolean checkContentWithAlg(String str, String str2) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            return NLEPresetJNI.INPPreprocessAIGCDelegate_checkContentWithAlg(this.swigCPtr, this, str, str2);
        }
        return NLEPresetJNI.INPPreprocessAIGCDelegate_checkContentWithAlgSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, str, str2);
    }

    public void error(String str, NPError nPError) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            NLEPresetJNI.INPPreprocessAIGCDelegate_error(this.swigCPtr, this, str, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessAIGCDelegate_errorSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, str, NPError.getCPtr(nPError), nPError);
        }
    }

    public void finish(NPAIGCRequestInfo nPAIGCRequestInfo, NPError nPError) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            NLEPresetJNI.INPPreprocessAIGCDelegate_finish(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessAIGCDelegate_finishSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo, NPError.getCPtr(nPError), nPError);
        }
    }

    public void requesetAIGCResults(NPAIGCRequestInfo nPAIGCRequestInfo, ArrayList<NPAIGCSlotInfo> arrayList, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            NLEPresetJNI.INPPreprocessAIGCDelegate_requesetAIGCResults(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo, arrayList, INPPreprocessAIGCCallback.getCPtr(iNPPreprocessAIGCCallback), iNPPreprocessAIGCCallback);
        } else {
            NLEPresetJNI.INPPreprocessAIGCDelegate_requesetAIGCResultsSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, NPAIGCRequestInfo.getCPtr(nPAIGCRequestInfo), nPAIGCRequestInfo, arrayList, INPPreprocessAIGCCallback.getCPtr(iNPPreprocessAIGCCallback), iNPPreprocessAIGCCallback);
        }
    }

    public void materialAddedAigcResouceSuccess(String str, String str2, boolean z, NPAIGCResource nPAIGCResource) {
        if (getClass() == INPPreprocessAIGCDelegate.class) {
            NLEPresetJNI.INPPreprocessAIGCDelegate_materialAddedAigcResouceSuccess(this.swigCPtr, this, str, str2, z, NPAIGCResource.getCPtr(nPAIGCResource), nPAIGCResource);
        } else {
            NLEPresetJNI.INPPreprocessAIGCDelegate_materialAddedAigcResouceSuccessSwigExplicitINPPreprocessAIGCDelegate(this.swigCPtr, this, str, str2, z, NPAIGCResource.getCPtr(nPAIGCResource), nPAIGCResource);
        }
    }
}
