package com.bytedance.ies.argus.bean;

/* loaded from: classes13.dex */
public enum ArgusContainerType {
    WEB("web"),
    LYNX("lynx");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ArgusContainerType(String str) {
        this.value = str;
    }
}
