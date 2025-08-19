package com.bytedance.sdk.openadsdk.playable;

/* loaded from: classes26.dex */
public enum NetType {
    TYPE_2G("2g"),
    TYPE_3G("3g"),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI("wifi"),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");

    public String mValue;

    @Override // java.lang.Enum
    public String toString() {
        return this.mValue;
    }

    NetType(String str) {
        this.mValue = str;
    }
}
