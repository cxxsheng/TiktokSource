package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ModelNameInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getModel_name_() {
        return ILAMaterialSDKJNI.ModelNameInfo_model_name__get(this.swigCPtr, this);
    }

    public ModelType getModel_type_() {
        return ModelType.swigToEnum(ILAMaterialSDKJNI.ModelNameInfo_model_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ModelNameInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ModelNameInfo modelNameInfo) {
        if (modelNameInfo == null) {
            return 0L;
        }
        return modelNameInfo.swigCPtr;
    }

    public void setModel_name_(String str) {
        ILAMaterialSDKJNI.ModelNameInfo_model_name__set(this.swigCPtr, this, str);
    }

    public void setModel_type_(ModelType modelType) {
        ILAMaterialSDKJNI.ModelNameInfo_model_type__set(this.swigCPtr, this, modelType.swigValue());
    }

    public ModelNameInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public ModelNameInfo(String str, ModelType modelType) {
        this(ILAMaterialSDKJNI.new_ModelNameInfo(str, modelType.swigValue()), true);
    }
}
