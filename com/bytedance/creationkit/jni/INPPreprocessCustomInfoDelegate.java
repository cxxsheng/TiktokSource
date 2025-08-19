package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class INPPreprocessCustomInfoDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public INPPreprocessCustomInfoDelegate() {
        this(NLEPresetJNI.new_INPPreprocessCustomInfoDelegate(), true);
        NLEPresetJNI.INPPreprocessCustomInfoDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEPresetJNI.INPPreprocessCustomInfoDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEPresetJNI.INPPreprocessCustomInfoDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_INPPreprocessCustomInfoDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(INPPreprocessCustomInfoDelegate iNPPreprocessCustomInfoDelegate) {
        if (iNPPreprocessCustomInfoDelegate == null) {
            return 0L;
        }
        return iNPPreprocessCustomInfoDelegate.swigCPtr;
    }

    public void cancel(NPCustomRequestInfo nPCustomRequestInfo) {
        if (getClass() == INPPreprocessCustomInfoDelegate.class) {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_cancel(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_cancelSwigExplicitINPPreprocessCustomInfoDelegate(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo);
        }
    }

    public void start(NPCustomRequestInfo nPCustomRequestInfo) {
        if (getClass() == INPPreprocessCustomInfoDelegate.class) {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_start(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_startSwigExplicitINPPreprocessCustomInfoDelegate(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo);
        }
    }

    public INPPreprocessCustomInfoDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void error(NPCustomRequestInfo nPCustomRequestInfo, NPError nPError) {
        if (getClass() == INPPreprocessCustomInfoDelegate.class) {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_error(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_errorSwigExplicitINPPreprocessCustomInfoDelegate(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo, NPError.getCPtr(nPError), nPError);
        }
    }

    public void finish(NPCustomRequestInfo nPCustomRequestInfo, NPError nPError) {
        if (getClass() == INPPreprocessCustomInfoDelegate.class) {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_finish(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo, NPError.getCPtr(nPError), nPError);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_finishSwigExplicitINPPreprocessCustomInfoDelegate(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo, NPError.getCPtr(nPError), nPError);
        }
    }

    public void requestCustomInfoResults(NPCustomRequestInfo nPCustomRequestInfo, ArrayList<NPCustomSlotInfo> arrayList, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback) {
        if (getClass() == INPPreprocessCustomInfoDelegate.class) {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_requestCustomInfoResults(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo, arrayList, INPPreprocessCustomInfoCallback.getCPtr(iNPPreprocessCustomInfoCallback), iNPPreprocessCustomInfoCallback);
        } else {
            NLEPresetJNI.INPPreprocessCustomInfoDelegate_requestCustomInfoResultsSwigExplicitINPPreprocessCustomInfoDelegate(this.swigCPtr, this, NPCustomRequestInfo.getCPtr(nPCustomRequestInfo), nPCustomRequestInfo, arrayList, INPPreprocessCustomInfoCallback.getCPtr(iNPPreprocessCustomInfoCallback), iNPPreprocessCustomInfoCallback);
        }
    }
}
