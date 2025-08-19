package com.lynx.tasm.utils;

/* loaded from: classes30.dex */
public enum LynxViewBuilderProperty {
    AUTO_CONCURRENCY("auto_concurrency"),
    PLATFORM_CONFIG("platform_config");

    public final String key;

    public String getKey() {
        return this.key;
    }

    LynxViewBuilderProperty(String str) {
        this.key = str;
    }
}
