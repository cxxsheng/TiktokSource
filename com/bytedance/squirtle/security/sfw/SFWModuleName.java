package com.bytedance.squirtle.security.sfw;

/* loaded from: classes21.dex */
public enum SFWModuleName {
    APP_JUMP("appjump"),
    ROUTE_TRACE("route_trace"),
    DEFAULT("default"),
    MONITOR("monitor");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    SFWModuleName(String str) {
        this.value = str;
    }
}
