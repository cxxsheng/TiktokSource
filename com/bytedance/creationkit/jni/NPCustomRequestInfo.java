package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPCustomRequestInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getRequestID() {
        return NLEPresetJNI.NPCustomRequestInfo_getRequestID(this.swigCPtr, this);
    }

    public String getTemplateID() {
        return NLEPresetJNI.NPCustomRequestInfo_getTemplateID(this.swigCPtr, this);
    }

    public String getWorkspace() {
        return NLEPresetJNI.NPCustomRequestInfo_getWorkspace(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPCustomRequestInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPCustomRequestInfo nPCustomRequestInfo) {
        if (nPCustomRequestInfo == null) {
            return 0L;
        }
        return nPCustomRequestInfo.swigCPtr;
    }

    public void setRequestID(String str) {
        NLEPresetJNI.NPCustomRequestInfo_setRequestID(this.swigCPtr, this, str);
    }

    public void setTemplateID(String str) {
        NLEPresetJNI.NPCustomRequestInfo_setTemplateID(this.swigCPtr, this, str);
    }

    public void setWorkspace(String str) {
        NLEPresetJNI.NPCustomRequestInfo_setWorkspace(this.swigCPtr, this, str);
    }

    public NPCustomRequestInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPCustomRequestInfo(String str, String str2, String str3) {
        this(NLEPresetJNI.new_NPCustomRequestInfo(str, str2, str3), true);
    }
}
