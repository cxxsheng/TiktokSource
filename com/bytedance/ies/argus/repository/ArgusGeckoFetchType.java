package com.bytedance.ies.argus.repository;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;

/* loaded from: classes26.dex */
public enum ArgusGeckoFetchType {
    CDN("cdn"),
    OFFLINE(BuiltinFetcher.BUILTIN_DIR);

    public final String str;

    public final String getStr() {
        return this.str;
    }

    ArgusGeckoFetchType(String str) {
        this.str = str;
    }
}
