package com.bytedance.ilasdk.jni;

/* loaded from: classes30.dex */
public class ValueWrapper {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String ContentString() {
        return ILAMaterialSDKJNI.ValueWrapper_ContentString(this.swigCPtr, this);
    }

    public float getFloat_value_() {
        return ILAMaterialSDKJNI.ValueWrapper_float_value__get(this.swigCPtr, this);
    }

    public int getInt_value_() {
        return ILAMaterialSDKJNI.ValueWrapper_int_value__get(this.swigCPtr, this);
    }

    public String getKey_name_() {
        return ILAMaterialSDKJNI.ValueWrapper_key_name__get(this.swigCPtr, this);
    }

    public String getStr_value_() {
        return ILAMaterialSDKJNI.ValueWrapper_str_value__get(this.swigCPtr, this);
    }

    public ValueType getType_() {
        return ValueType.swigToEnum(ILAMaterialSDKJNI.ValueWrapper_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ValueWrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ValueWrapper valueWrapper) {
        if (valueWrapper == null) {
            return 0L;
        }
        return valueWrapper.swigCPtr;
    }

    public void setFloat_value_(float f) {
        ILAMaterialSDKJNI.ValueWrapper_float_value__set(this.swigCPtr, this, f);
    }

    public void setInt_value_(int i) {
        ILAMaterialSDKJNI.ValueWrapper_int_value__set(this.swigCPtr, this, i);
    }

    public void setKey_name_(String str) {
        ILAMaterialSDKJNI.ValueWrapper_key_name__set(this.swigCPtr, this, str);
    }

    public void setStr_value_(String str) {
        ILAMaterialSDKJNI.ValueWrapper_str_value__set(this.swigCPtr, this, str);
    }

    public void Update(ValueWrapper valueWrapper) {
        ILAMaterialSDKJNI.ValueWrapper_Update(this.swigCPtr, this, getCPtr(valueWrapper), valueWrapper);
    }

    public void setType_(ValueType valueType) {
        ILAMaterialSDKJNI.ValueWrapper_type__set(this.swigCPtr, this, valueType.swigValue());
    }

    public ValueWrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public ValueWrapper(String str, float f) {
        this(ILAMaterialSDKJNI.new_ValueWrapper__SWIG_1(str, f), true);
    }

    public ValueWrapper(String str, String str2) {
        this(ILAMaterialSDKJNI.new_ValueWrapper__SWIG_2(str, str2), true);
    }

    public ValueWrapper(String str, int i) {
        this(ILAMaterialSDKJNI.new_ValueWrapper__SWIG_0(str, i), true);
    }
}
