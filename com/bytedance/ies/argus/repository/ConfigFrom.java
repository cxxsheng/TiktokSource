package com.bytedance.ies.argus.repository;

/* loaded from: classes26.dex */
public enum ConfigFrom {
    EMPTY("empty"),
    SETTING("setting"),
    GECKO("gecko");

    public final String strValue;

    public final String getStrValue() {
        return this.strValue;
    }

    ConfigFrom(String str) {
        this.strValue = str;
    }
}
