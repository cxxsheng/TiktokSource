package com.bytedance.live.livelink.kmp.api.core.mixer;

/* loaded from: classes8.dex */
public enum MixStreamType {
    NONE(0, "none"),
    SERVER_MIX(1, "server"),
    CLIENT_MIX(2, "client"),
    RTC_CLIENT_MIX(3, "rtc_client");

    public final String nameStr;
    public final int value;

    public final int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.nameStr;
    }

    MixStreamType(int i, String str) {
        this.value = i;
        this.nameStr = str;
    }
}
