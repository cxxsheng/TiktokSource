package com.bytedance.ug.sdk.luckycat.container.jsb.xbridge;

/* loaded from: classes19.dex */
public enum PREFETCH_STATUS {
    DISABLE("disable", -1),
    CACHED("cached", 2),
    PENDING("pending", 1),
    FALLBACK("fallback", 0),
    LUCKYCAT_FALLBACK("luckycat_fallback", 3);

    public final int code;
    public final String value;

    public final int getCode() {
        return this.code;
    }

    PREFETCH_STATUS(String str, int i) {
        this.value = str;
        this.code = i;
    }
}
