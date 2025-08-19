package com.bytedance.gamecenter.base;

/* loaded from: classes35.dex */
public enum NetworkUtils$NetworkType {
    NONE(0),
    MOBILE(1),
    MOBILE_2G(2),
    MOBILE_3G(3),
    WIFI(4),
    MOBILE_4G(5);

    public final int nativeInt;

    public int getValue() {
        return this.nativeInt;
    }

    NetworkUtils$NetworkType(int i) {
        this.nativeInt = i;
    }
}
