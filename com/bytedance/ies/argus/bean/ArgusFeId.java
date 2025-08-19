package com.bytedance.ies.argus.bean;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* loaded from: classes26.dex */
public enum ArgusFeId {
    SIGN_BUT_VERIFY_ERROR(-4, "-4"),
    UNSET(-3, "-3"),
    NO_AUTH_CONFIG(-2, "-2"),
    NOT_MATCH(-1, GeckoXAdapter.INVALID_BUCKET_ID);

    public final long longValue;
    public final String strValue;

    public final long getLongValue() {
        return this.longValue;
    }

    public final String getStrValue() {
        return this.strValue;
    }

    ArgusFeId(long j, String str) {
        this.longValue = j;
        this.strValue = str;
    }
}
