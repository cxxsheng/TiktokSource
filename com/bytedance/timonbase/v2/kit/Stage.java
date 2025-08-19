package com.bytedance.timonbase.v2.kit;

/* loaded from: classes21.dex */
public enum Stage {
    NETWORK_BL_REQUEST("BL_REQUEST"),
    NETWORK_NK_RESPONSE("NK_RESPONSE"),
    NETWORK_BL_RESPONSE("BL_RESPONSE");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    Stage(String str) {
        this.value = str;
    }
}
