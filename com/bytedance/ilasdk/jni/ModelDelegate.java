package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ModelDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int VerifyIntegrity() {
        return ILAMaterialSDKJNI.ModelDelegate_VerifyIntegrity(this.swigCPtr, this);
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ModelDelegate() {
        this(ILAMaterialSDKJNI.new_ModelDelegate(), true);
        ILAMaterialSDKJNI.ModelDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public ModelVector ModelInfos() {
        return new ModelVector(ILAMaterialSDKJNI.ModelDelegate_ModelInfos(this.swigCPtr, this), true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.ModelDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.ModelDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ModelDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ModelDelegate modelDelegate) {
        if (modelDelegate == null) {
            return 0L;
        }
        return modelDelegate.swigCPtr;
    }

    public ModelDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void PreloadModels(String str, ModelNameInfoVector modelNameInfoVector) {
        ILAMaterialSDKJNI.ModelDelegate_PreloadModels(this.swigCPtr, this, str, ModelNameInfoVector.getCPtr(modelNameInfoVector), modelNameInfoVector);
    }

    public void DownloadModels(ModelVector modelVector, ModelDownloadCallback modelDownloadCallback) {
        ILAMaterialSDKJNI.ModelDelegate_DownloadModels(this.swigCPtr, this, ModelVector.getCPtr(modelVector), modelVector, ModelDownloadCallback.getCPtr(modelDownloadCallback), modelDownloadCallback);
    }

    public StringVector JudgeUpdateAlgorithm(ModelVector modelVector, ModelVector modelVector2) {
        return new StringVector(ILAMaterialSDKJNI.ModelDelegate_JudgeUpdateAlgorithm(this.swigCPtr, this, ModelVector.getCPtr(modelVector), modelVector, ModelVector.getCPtr(modelVector2), modelVector2), true);
    }
}
