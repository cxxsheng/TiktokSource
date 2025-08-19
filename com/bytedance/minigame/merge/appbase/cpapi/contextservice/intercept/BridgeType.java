package com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept;

/* loaded from: classes4.dex */
public enum BridgeType {
    UNBRIDGE("unbridge"),
    API_COMMON("api_common"),
    API_BUFFER_ARRAY("api_buffer_array");

    public final String type;

    public final String getType() {
        return this.type;
    }

    BridgeType(String str) {
        this.type = str;
    }
}
