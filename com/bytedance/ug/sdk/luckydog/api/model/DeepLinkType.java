package com.bytedance.ug.sdk.luckydog.api.model;

/* loaded from: classes19.dex */
public enum DeepLinkType {
    TYPE_RECEIVE("receive"),
    TYPE_HANDLE("handle"),
    TYPE_FORBIDDEN("forbidden");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    DeepLinkType(String str) {
        this.value = str;
    }
}
