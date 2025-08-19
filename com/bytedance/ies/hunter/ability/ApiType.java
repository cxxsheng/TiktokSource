package com.bytedance.ies.hunter.ability;

/* loaded from: classes40.dex */
public enum ApiType {
    CONTAINER("container"),
    ABILITY("ability"),
    COMPONENT("component"),
    JSB("jsb");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ApiType(String str) {
        this.value = str;
    }
}
