package com.bytedance.creationkit.jni;

import java.util.HashMap;

/* loaded from: classes32.dex */
public class NPError {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getCode() {
        return NLEPresetJNI.NPError_code_get(this.swigCPtr, this);
    }

    public String getDomain() {
        return NLEPresetJNI.NPError_domain_get(this.swigCPtr, this);
    }

    public HashMap<String, String> getExtraMap() {
        return NLEPresetJNI.NPError_getExtraMap(this.swigCPtr, this);
    }

    public String getMsg() {
        return NLEPresetJNI.NPError_msg_get(this.swigCPtr, this);
    }

    public NPError() {
        this(NLEPresetJNI.new_NPError__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPError(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPError nPError) {
        if (nPError == null) {
            return 0L;
        }
        return nPError.swigCPtr;
    }

    public void setCode(int i) {
        NLEPresetJNI.NPError_code_set(this.swigCPtr, this, i);
    }

    public void setDomain(String str) {
        NLEPresetJNI.NPError_domain_set(this.swigCPtr, this, str);
    }

    public void setExtraMap(HashMap<String, String> map) {
        NLEPresetJNI.NPError_setExtraMap(this.swigCPtr, this, map);
    }

    public void setMsg(String str) {
        NLEPresetJNI.NPError_msg_set(this.swigCPtr, this, str);
    }

    public NPError(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPError(String str, int i, String str2) {
        this(NLEPresetJNI.new_NPError__SWIG_1(str, i, str2), true);
    }
}
