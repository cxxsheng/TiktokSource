package com.bytedance.ies.xelement.common;

/* loaded from: classes48.dex */
public enum LoopMode {
    SINGLE("single"),
    ORDER("order"),
    LIST("list");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    LoopMode(String str) {
        this.desc = str;
    }
}
