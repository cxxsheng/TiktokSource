package com.bytedance.squirtle.security.route.api;

/* loaded from: classes21.dex */
public enum LaunchFrom {
    LOAD_URL("load_url"),
    URL_CHANGE("url_change"),
    LYNX_LOAD("lynx_load");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    LaunchFrom(String str) {
        this.value = str;
    }
}
