package com.bytedance.ug.sdk.luckydog.api.model;

/* loaded from: classes13.dex */
public enum TaskCacheClearCase {
    CASE_VALID_EXPIRE(1),
    CASE_CACHE_EXPIRE(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    TaskCacheClearCase(int i) {
        this.value = i;
    }
}
