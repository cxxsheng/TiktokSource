package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ResponseBody {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getError_code_() {
        return ILASDKDouyinJNI.ResponseBody_error_code__get(this.swigCPtr, this);
    }

    public String getError_msg_() {
        return ILASDKDouyinJNI.ResponseBody_error_msg__get(this.swigCPtr, this);
    }

    public String getExtra_() {
        return ILASDKDouyinJNI.ResponseBody_extra__get(this.swigCPtr, this);
    }

    public ResponseBody() {
        this(ILASDKDouyinJNI.new_ResponseBody(), true);
    }

    public RequestAction getRequest_action_() {
        return RequestAction.swigToEnum(ILASDKDouyinJNI.ResponseBody_request_action__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_ResponseBody(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ResponseBody responseBody) {
        if (responseBody == null) {
            return 0L;
        }
        return responseBody.swigCPtr;
    }

    public void setError_code_(int i) {
        ILASDKDouyinJNI.ResponseBody_error_code__set(this.swigCPtr, this, i);
    }

    public void setError_msg_(String str) {
        ILASDKDouyinJNI.ResponseBody_error_msg__set(this.swigCPtr, this, str);
    }

    public void setExtra_(String str) {
        ILASDKDouyinJNI.ResponseBody_extra__set(this.swigCPtr, this, str);
    }

    public void setRequest_action_(RequestAction requestAction) {
        ILASDKDouyinJNI.ResponseBody_request_action__set(this.swigCPtr, this, requestAction.swigValue());
    }

    public ResponseBody(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
