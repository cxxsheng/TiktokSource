package com.bytedance.ilasdk.jni;

/* loaded from: classes30.dex */
public class Model {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getMd5_() {
        return ILAMaterialSDKJNI.Model_md5__get(this.swigCPtr, this);
    }

    public String getModel_file_path_() {
        return ILAMaterialSDKJNI.Model_model_file_path__get(this.swigCPtr, this);
    }

    public String getModel_name_() {
        return ILAMaterialSDKJNI.Model_model_name__get(this.swigCPtr, this);
    }

    public ModelType getModel_type_() {
        return ModelType.swigToEnum(ILAMaterialSDKJNI.Model_model_type__get(this.swigCPtr, this));
    }

    public Model() {
        this(ILAMaterialSDKJNI.new_Model__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_Model(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Model model) {
        if (model == null) {
            return 0L;
        }
        return model.swigCPtr;
    }

    public void setMd5_(String str) {
        ILAMaterialSDKJNI.Model_md5__set(this.swigCPtr, this, str);
    }

    public void setModel_file_path_(String str) {
        ILAMaterialSDKJNI.Model_model_file_path__set(this.swigCPtr, this, str);
    }

    public void setModel_name_(String str) {
        ILAMaterialSDKJNI.Model_model_name__set(this.swigCPtr, this, str);
    }

    public void setModel_type_(ModelType modelType) {
        ILAMaterialSDKJNI.Model_model_type__set(this.swigCPtr, this, modelType.swigValue());
    }

    public Model(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public Model(String str, String str2, ModelType modelType) {
        this(ILAMaterialSDKJNI.new_Model__SWIG_1(str, str2, modelType.swigValue()), true);
    }
}
