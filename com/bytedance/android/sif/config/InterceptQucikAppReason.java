package com.bytedance.android.sif.config;

/* loaded from: classes26.dex */
public enum InterceptQucikAppReason {
    HOST_SCHEMA_MATCH(1),
    DEEP_HOST_SCHEMA_MATCH(2),
    REQUEST_MATCH(3),
    TWO_JUME_INTENT_MATCH(4);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    InterceptQucikAppReason(int i) {
        this.code = i;
    }
}
