package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusPrefetchVerifyReason implements InterfaceC1524270pew {
    NOT_MATCH(-1, "not match white list"),
    PREFETCH_HOST_UNPARSEABLE(-2, "prefetch host unparseable"),
    MATCH(1, "match white list"),
    EMPTY_HOST(2, "empty host"),
    PREFETCH_LOAD_OFFLINE_CONFIG(3, "prefetch load offline config"),
    DEBUG_DISABLE_PREFETCH_VERIFY(6, "disable prefetch verify in debug env"),
    RECOVERY_DISABLE_PREFETCH_VERIFY(1001, "recovery disable prefetch verify");

    public final int code;
    public final String strValue;

    @Override // X.InterfaceC1524270pew
    public int getCode() {
        return this.code;
    }

    @Override // X.InterfaceC1524270pew
    public String getStrValue() {
        return this.strValue;
    }

    ArgusPrefetchVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
