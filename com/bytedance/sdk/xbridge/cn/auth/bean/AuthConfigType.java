package com.bytedance.sdk.xbridge.cn.auth.bean;

import X.C1522250pbg;

/* loaded from: classes26.dex */
public enum AuthConfigType {
    UNKNOWN("unknown"),
    WEB("web"),
    LYNX("lynx");

    public static final C1522250pbg Companion = new Object() { // from class: X.0pbg
    };
    public final String value;

    public final String getValue() {
        return this.value;
    }

    AuthConfigType(String str) {
        this.value = str;
    }
}
