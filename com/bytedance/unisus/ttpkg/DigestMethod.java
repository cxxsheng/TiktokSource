package com.bytedance.unisus.ttpkg;

/* loaded from: classes4.dex */
public enum DigestMethod {
    None("none"),
    MD5("md5");

    public final String id;

    public final String getId() {
        return this.id;
    }

    DigestMethod(String str) {
        this.id = str;
    }
}
