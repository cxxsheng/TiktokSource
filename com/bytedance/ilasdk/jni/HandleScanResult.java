package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class HandleScanResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getTag_result() {
        return ILAMaterialSDKJNI.HandleScanResult_tag_result_get(this.swigCPtr, this);
    }

    public HandleScanResult() {
        this(ILAMaterialSDKJNI.new_HandleScanResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_HandleScanResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(HandleScanResult handleScanResult) {
        if (handleScanResult == null) {
            return 0L;
        }
        return handleScanResult.swigCPtr;
    }

    public void setTag_result(String str) {
        ILAMaterialSDKJNI.HandleScanResult_tag_result_set(this.swigCPtr, this, str);
    }

    public HandleScanResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
