package com.bytedance.ies.bullet.service.base.utils;

/* loaded from: classes20.dex */
public enum KitType {
    UNKNOWN("unknown"),
    WEB("web"),
    RN("rn"),
    LYNX("lynx");

    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    KitType(String str) {
        this.tag = str;
    }
}
