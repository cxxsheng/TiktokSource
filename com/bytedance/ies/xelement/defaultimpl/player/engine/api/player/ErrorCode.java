package com.bytedance.ies.xelement.defaultimpl.player.engine.api.player;

/* loaded from: classes48.dex */
public enum ErrorCode {
    NETWORK_ERROR(0, "NETWORK_ERROR"),
    INVALIDATE_PLAYER_MODEL(1, "INVALIDATE_DATA_SOURCE"),
    UNKNOWN(-1, "UNKNOWN");

    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    ErrorCode(int i, String str) {
        this.code = i;
        this.msg = str;
    }
}
