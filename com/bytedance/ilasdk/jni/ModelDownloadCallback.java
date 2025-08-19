package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ModelDownloadCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public ModelDownloadCallback() {
        this(ILAMaterialSDKJNI.new_ModelDownloadCallback(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ModelDownloadCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ModelDownloadCallback modelDownloadCallback) {
        if (modelDownloadCallback == null) {
            return 0L;
        }
        return modelDownloadCallback.swigCPtr;
    }

    public ModelDownloadCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void Callback(int i, ModelVector modelVector, boolean z) {
        ILAMaterialSDKJNI.ModelDownloadCallback_Callback(this.swigCPtr, this, i, ModelVector.getCPtr(modelVector), modelVector, z);
    }
}
