package com.bytedance.iesgurd.core;

/* loaded from: classes26.dex */
public enum ResCdnCode {
    ONLY_OFFLINE(1),
    NO_PREPARE_META(2),
    ULTRA_RESOURCE_IS_NULL(3),
    ULTRA_RESOURCE_ERROR(4),
    CDN_UNKNOWN_ERROR(99);

    public final int type;

    public final int getType() {
        return this.type;
    }

    ResCdnCode(int i) {
        this.type = i;
    }
}
