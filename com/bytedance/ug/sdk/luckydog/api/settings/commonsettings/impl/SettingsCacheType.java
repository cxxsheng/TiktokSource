package com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl;

/* loaded from: classes37.dex */
public enum SettingsCacheType {
    JSON_OBJECT("object"),
    JSON_ARRAY("array"),
    BOOLEAN("bool"),
    INT("int"),
    STRING("str"),
    DOUBLE("double"),
    LONG("long"),
    UNKNOWN("unknown"),
    NULL("null");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    SettingsCacheType(String str) {
        this.value = str;
    }
}
