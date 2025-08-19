package com.bytedance.ug.sdk.luckycat.url_replace;

/* loaded from: classes19.dex */
public enum ReplaceType {
    NOT_INIT("not_init"),
    FOREGROUND("foreground"),
    BACKGROUND("background"),
    FORCE("force"),
    PAGE_VISIBLE("page_visible");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ReplaceType(String str) {
        this.value = str;
    }
}
