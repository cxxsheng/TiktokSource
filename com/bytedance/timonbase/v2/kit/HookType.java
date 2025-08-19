package com.bytedance.timonbase.v2.kit;

/* loaded from: classes21.dex */
public enum HookType {
    ALL("all"),
    NETWORK("network"),
    API_CALL("api_call");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    HookType(String str) {
        this.value = str;
    }
}
