package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEImageExportCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void onExportError() {
        NLEMediaJniJNI.NLEImageExportCallback_onExportError(this.swigCPtr, this);
    }

    public void onExportSuccess() {
        NLEMediaJniJNI.NLEImageExportCallback_onExportSuccess(this.swigCPtr, this);
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEImageExportCallback() {
        this(NLEMediaJniJNI.new_NLEImageExportCallback(), true);
        NLEMediaJniJNI.NLEImageExportCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEMediaJniJNI.NLEImageExportCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEMediaJniJNI.NLEImageExportCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEMediaJniJNI.delete_NLEImageExportCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEImageExportCallback nLEImageExportCallback) {
        if (nLEImageExportCallback == null) {
            return 0L;
        }
        return nLEImageExportCallback.swigCPtr;
    }

    public void onExportProgress(float f) {
        NLEMediaJniJNI.NLEImageExportCallback_onExportProgress(this.swigCPtr, this, f);
    }

    public NLEImageExportCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
