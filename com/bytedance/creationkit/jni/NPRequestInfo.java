package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPRequestInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getRequestID() {
        return NLEPresetJNI.NPRequestInfo_getRequestID(this.swigCPtr, this);
    }

    public String getTemplateID() {
        return NLEPresetJNI.NPRequestInfo_getTemplateID(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPRequestInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NPError getError() {
        long jNPRequestInfo_getError = NLEPresetJNI.NPRequestInfo_getError(this.swigCPtr, this);
        if (jNPRequestInfo_getError == 0) {
            return null;
        }
        return new NPError(jNPRequestInfo_getError, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPRequestInfo nPRequestInfo) {
        if (nPRequestInfo == null) {
            return 0L;
        }
        return nPRequestInfo.swigCPtr;
    }

    public void setRequestID(String str) {
        NLEPresetJNI.NPRequestInfo_setRequestID(this.swigCPtr, this, str);
    }

    public void setTemplateID(String str) {
        NLEPresetJNI.NPRequestInfo_setTemplateID(this.swigCPtr, this, str);
    }

    public void setError(NPError nPError) {
        NLEPresetJNI.NPRequestInfo_setError(this.swigCPtr, this, NPError.getCPtr(nPError), nPError);
    }

    public NPRequestInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPRequestInfo(String str, String str2) {
        this(NLEPresetJNI.new_NPRequestInfo__SWIG_1(str, str2), true);
    }

    public NPRequestInfo(String str, String str2, NPError nPError) {
        this(NLEPresetJNI.new_NPRequestInfo__SWIG_0(str, str2, NPError.getCPtr(nPError), nPError), true);
    }
}
