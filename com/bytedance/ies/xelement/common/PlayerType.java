package com.bytedance.ies.xelement.common;

/* loaded from: classes48.dex */
public enum PlayerType {
    DEFAULT("default"),
    SHORT("short"),
    LIGHT("light");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    PlayerType(String str) {
        this.desc = str;
    }
}
