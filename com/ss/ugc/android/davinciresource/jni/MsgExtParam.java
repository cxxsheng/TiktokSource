package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class MsgExtParam {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getErrorCode() {
        return DavinciResourceJniJNI.MsgExtParam_errorCode_get(this.swigCPtr, this);
    }

    public String getErrorMsg() {
        return DavinciResourceJniJNI.MsgExtParam_errorMsg_get(this.swigCPtr, this);
    }

    public long getUiReqId() {
        return DavinciResourceJniJNI.MsgExtParam_uiReqId_get(this.swigCPtr, this);
    }

    public MsgExtParam() {
        this(DavinciResourceJniJNI.new_MsgExtParam(), true);
    }

    public HTTP_TYPE getEHttpType() {
        return HTTP_TYPE.swigToEnum(DavinciResourceJniJNI.MsgExtParam_eHttpType_get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_MsgExtParam(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(MsgExtParam msgExtParam) {
        if (msgExtParam == null) {
            return 0L;
        }
        return msgExtParam.swigCPtr;
    }

    public void setErrorCode(int i) {
        DavinciResourceJniJNI.MsgExtParam_errorCode_set(this.swigCPtr, this, i);
    }

    public void setErrorMsg(String str) {
        DavinciResourceJniJNI.MsgExtParam_errorMsg_set(this.swigCPtr, this, str);
    }

    public void setUiReqId(long j) {
        DavinciResourceJniJNI.MsgExtParam_uiReqId_set(this.swigCPtr, this, j);
    }

    public void setEHttpType(HTTP_TYPE http_type) {
        DavinciResourceJniJNI.MsgExtParam_eHttpType_set(this.swigCPtr, this, http_type.swigValue());
    }

    public static long swigRelease(MsgExtParam msgExtParam) {
        if (msgExtParam != null) {
            if (msgExtParam.swigCMemOwn) {
                long j = msgExtParam.swigCPtr;
                msgExtParam.swigCMemOwn = false;
                msgExtParam.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public MsgExtParam(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
