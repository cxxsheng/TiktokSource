package com.bytedance.sdk.xbridge.cn.auth.bean;

/* loaded from: classes26.dex */
public enum TokenAuthMode {
    UNSET(-1, "unset"),
    DISABLE(0, "disable"),
    TOKEN_AUTH_WITH_DEGRADE(1, "token_auth_with_degrade"),
    FORCE_USE_TOKEN_AUTH(2, "force_use_token_auth");

    public final int code;
    public final String desc;

    public final int getCode() {
        return this.code;
    }

    public final String getDesc() {
        return this.desc;
    }

    TokenAuthMode(int i, String str) {
        this.code = i;
        this.desc = str;
    }
}
