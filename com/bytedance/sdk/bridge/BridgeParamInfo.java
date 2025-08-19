package com.bytedance.sdk.bridge;

/* loaded from: classes26.dex */
public class BridgeParamInfo {
    public Class<?> mClazz;
    public Object mDefaultValue;
    public String mParamName;
    public boolean mRequired;
    public int mType;

    public Object getDefaultValue() {
        return this.mDefaultValue;
    }

    public Class<?> getParamClass() {
        return this.mClazz;
    }

    public String getParamName() {
        return this.mParamName;
    }

    public int getParamType() {
        return this.mType;
    }

    public boolean isRequired() {
        return this.mRequired;
    }

    public BridgeParamInfo(int i) {
        this.mType = i;
    }

    public BridgeParamInfo(int i, Class<?> cls, String str, Object obj, boolean z) {
        this.mType = i;
        this.mClazz = cls;
        this.mParamName = str;
        this.mDefaultValue = obj;
        this.mRequired = z;
    }
}
