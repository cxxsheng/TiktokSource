package com.dragon.reader.lib.monitor;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* loaded from: classes13.dex */
public enum CommonConst$STATUS {
    SUCCESS("0"),
    FAIL(GeckoXAdapter.INVALID_BUCKET_ID);

    public final String value;

    public final String getValue() {
        return this.value;
    }

    CommonConst$STATUS(String str) {
        this.value = str;
    }
}
