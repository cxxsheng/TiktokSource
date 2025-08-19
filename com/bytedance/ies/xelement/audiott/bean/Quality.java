package com.bytedance.ies.xelement.audiott.bean;

/* loaded from: classes48.dex */
public enum Quality {
    EXCELLENT("excellent"),
    GOOD("good"),
    REGULAR("regular");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    Quality(String str) {
        this.desc = str;
    }
}
