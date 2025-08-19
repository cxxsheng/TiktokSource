package com.bytedance.android.livesdk.utils;

/* loaded from: classes34.dex */
public enum V3Utils$TYPE {
    CORE("core"),
    SHOW("show"),
    PV("pv"),
    OTHER("other"),
    CLICK("click");

    public String mType;

    public String getType() {
        return this.mType;
    }

    V3Utils$TYPE(String str) {
        this.mType = str;
    }
}
