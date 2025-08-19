package com.bytedance.ies.argus.repository;

/* loaded from: classes26.dex */
public enum ArgusConfigType {
    GLOBAL_CONFIG("global"),
    CONTAINER_CONFIG("container");

    public final String str;

    public final String getStr() {
        return this.str;
    }

    ArgusConfigType(String str) {
        this.str = str;
    }
}
