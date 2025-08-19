package com.bytedance.timon.network.hook.api.config;

/* loaded from: classes21.dex */
public enum Constant$HookType {
    TTNET("ttnet"),
    OKHTTP("okhttp"),
    URL_CONNECTION("url_connection"),
    WEBVIEW("webview");

    public final String typeName;

    public final String getTypeName() {
        return this.typeName;
    }

    Constant$HookType(String str) {
        this.typeName = str;
    }
}
