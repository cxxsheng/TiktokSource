package com.bytedance.android.push.permission.boot.model;

/* loaded from: classes3.dex */
public enum SdkSupportType {
    SDK_CONTROL("sdk_control"),
    SDK_PROTOCOL("sdk_protocol");

    public final String type;

    public final String getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }

    SdkSupportType(String str) {
        this.type = str;
    }
}
