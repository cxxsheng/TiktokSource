package com.bytedance.ies.argus.bean;

/* loaded from: classes26.dex */
public enum ArgusVerifyAction {
    PASS("pass"),
    BLOCK("block"),
    REWRITE("rewrite");

    public final String strValue;

    public final String getStrValue() {
        return this.strValue;
    }

    ArgusVerifyAction(String str) {
        this.strValue = str;
    }
}
