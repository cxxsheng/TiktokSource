package com.bytedance.ies.argus.api.params;

/* loaded from: classes26.dex */
public enum ArgusRequestNetworkType {
    WEBVIEW("webview"),
    FOREST("forest");

    public final String str;

    public final String getStr() {
        return this.str;
    }

    ArgusRequestNetworkType(String str) {
        this.str = str;
    }
}
