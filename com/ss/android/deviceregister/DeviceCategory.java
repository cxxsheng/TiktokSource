package com.ss.android.deviceregister;

/* loaded from: classes49.dex */
public enum DeviceCategory {
    PHONE("phone"),
    PAD("pad"),
    TV("tv"),
    CAR("car"),
    VR("vr"),
    AR("ar"),
    WATCH("watch");

    public String lower;

    public String getLower() {
        return this.lower;
    }

    DeviceCategory(String str) {
        this.lower = str;
    }
}
