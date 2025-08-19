package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class StringModelNameInfoVectorPair {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getFirst() {
        return ILAMaterialSDKJNI.StringModelNameInfoVectorPair_first_get(this.swigCPtr, this);
    }

    public StringModelNameInfoVectorPair() {
        this(ILAMaterialSDKJNI.new_StringModelNameInfoVectorPair__SWIG_0(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_StringModelNameInfoVectorPair(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ModelNameInfoVector getSecond() {
        long jStringModelNameInfoVectorPair_second_get = ILAMaterialSDKJNI.StringModelNameInfoVectorPair_second_get(this.swigCPtr, this);
        if (jStringModelNameInfoVectorPair_second_get == 0) {
            return null;
        }
        return new ModelNameInfoVector(jStringModelNameInfoVectorPair_second_get, false);
    }

    public static long getCPtr(StringModelNameInfoVectorPair stringModelNameInfoVectorPair) {
        if (stringModelNameInfoVectorPair == null) {
            return 0L;
        }
        return stringModelNameInfoVectorPair.swigCPtr;
    }

    public void setFirst(String str) {
        ILAMaterialSDKJNI.StringModelNameInfoVectorPair_first_set(this.swigCPtr, this, str);
    }

    public void setSecond(ModelNameInfoVector modelNameInfoVector) {
        ILAMaterialSDKJNI.StringModelNameInfoVectorPair_second_set(this.swigCPtr, this, ModelNameInfoVector.getCPtr(modelNameInfoVector), modelNameInfoVector);
    }

    public StringModelNameInfoVectorPair(StringModelNameInfoVectorPair stringModelNameInfoVectorPair) {
        this(ILAMaterialSDKJNI.new_StringModelNameInfoVectorPair__SWIG_2(getCPtr(stringModelNameInfoVectorPair), stringModelNameInfoVectorPair), true);
    }

    public static long swigRelease(StringModelNameInfoVectorPair stringModelNameInfoVectorPair) {
        if (stringModelNameInfoVectorPair != null) {
            if (stringModelNameInfoVectorPair.swigCMemOwn) {
                long j = stringModelNameInfoVectorPair.swigCPtr;
                stringModelNameInfoVectorPair.swigCMemOwn = false;
                stringModelNameInfoVectorPair.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public StringModelNameInfoVectorPair(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public StringModelNameInfoVectorPair(String str, ModelNameInfoVector modelNameInfoVector) {
        this(ILAMaterialSDKJNI.new_StringModelNameInfoVectorPair__SWIG_1(str, ModelNameInfoVector.getCPtr(modelNameInfoVector), modelNameInfoVector), true);
    }
}
