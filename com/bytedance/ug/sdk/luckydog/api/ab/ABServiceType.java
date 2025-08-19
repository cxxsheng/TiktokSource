package com.bytedance.ug.sdk.luckydog.api.ab;

/* loaded from: classes37.dex */
public enum ABServiceType {
    TIME_CALIBRATOR("calibrator"),
    SETTINGS("settings"),
    DIALOG("dialog"),
    BULLET_CONTAINER_SWITCH("bullet_container_switch");

    public final String mServiceId;

    public static String getServiceId(ABServiceType aBServiceType) {
        if (aBServiceType == null) {
            return "";
        }
        return aBServiceType.mServiceId;
    }

    public static ABServiceType getServiceType(String str) {
        for (ABServiceType aBServiceType : values()) {
            if (aBServiceType.mServiceId.equals(str)) {
                return aBServiceType;
            }
        }
        return null;
    }

    ABServiceType(String str) {
        this.mServiceId = str;
    }
}
