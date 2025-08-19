package com.bytedance.sdk.xbridge.cn.auth.bean;

import X.C1518970pWO;

/* loaded from: classes26.dex */
public enum AuthBridgeAccess {
    UNKNOWN("unknown"),
    PUBLIC("public"),
    PRIVATE("private"),
    SECURE("secure");

    public static final C1518970pWO Companion = new C1518970pWO();
    public final String value;

    public final String getValue() {
        return this.value;
    }

    AuthBridgeAccess(String str) {
        this.value = str;
    }
}
