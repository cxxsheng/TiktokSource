package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class INPPreprocessTTSDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPPreprocessTTSDelegate() {
        this(NLEPresetJNI.new_INPPreprocessTTSDelegate(), true);
        NLEPresetJNI.INPPreprocessTTSDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPPreprocessTTSDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPPreprocessTTSDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPPreprocessTTSDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPPreprocessTTSDelegate iNPPreprocessTTSDelegate) {
        if (iNPPreprocessTTSDelegate == null) {
            return 0L;
        }
        return iNPPreprocessTTSDelegate.swigCPtr;
    }

    public void cancel(NPTTSRequestInfo nPTTSRequestInfo) {
        if (getClass() == INPPreprocessTTSDelegate.class) {
            NLEPresetJNI.INPPreprocessTTSDelegate_cancel(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo);
        } else {
            NLEPresetJNI.INPPreprocessTTSDelegate_cancelSwigExplicitINPPreprocessTTSDelegate(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo);
        }
    }

    public void start(NPTTSRequestInfo nPTTSRequestInfo) {
        if (getClass() == INPPreprocessTTSDelegate.class) {
            NLEPresetJNI.INPPreprocessTTSDelegate_start(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo);
        } else {
            NLEPresetJNI.INPPreprocessTTSDelegate_startSwigExplicitINPPreprocessTTSDelegate(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo);
        }
    }

    public INPPreprocessTTSDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void error(String str, NPError nPError) {
        if (getClass() == INPPreprocessTTSDelegate.class) {
            NLEPresetJNI.INPPreprocessTTSDelegate_error(this.swigCPtr, this, str, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessTTSDelegate_errorSwigExplicitINPPreprocessTTSDelegate(this.swigCPtr, this, str, NPError.getCPtr(nPError), nPError);
        }
    }

    public void finish(NPTTSRequestInfo nPTTSRequestInfo, NPError nPError) {
        if (getClass() == INPPreprocessTTSDelegate.class) {
            NLEPresetJNI.INPPreprocessTTSDelegate_finish(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessTTSDelegate_finishSwigExplicitINPPreprocessTTSDelegate(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo, NPError.getCPtr(nPError), nPError);
        }
    }

    public void requestTTSResults(NPTTSRequestInfo nPTTSRequestInfo, ArrayList<NPTTSSlotInfo> arrayList, INPPreprocessTTSCallback iNPPreprocessTTSCallback) {
        if (getClass() == INPPreprocessTTSDelegate.class) {
            NLEPresetJNI.INPPreprocessTTSDelegate_requestTTSResults(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo, arrayList, INPPreprocessTTSCallback.getCPtr(iNPPreprocessTTSCallback), iNPPreprocessTTSCallback);
        } else {
            NLEPresetJNI.INPPreprocessTTSDelegate_requestTTSResultsSwigExplicitINPPreprocessTTSDelegate(this.swigCPtr, this, NPTTSRequestInfo.getCPtr(nPTTSRequestInfo), nPTTSRequestInfo, arrayList, INPPreprocessTTSCallback.getCPtr(iNPPreprocessTTSCallback), iNPPreprocessTTSCallback);
        }
    }
}
