package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusLynxSSRUrlVerifyReason implements InterfaceC1524270pew {
    NOT_MATCH(-1, "not match white list"),
    CONFIG_IS_EMPTY(1, "config is empty"),
    MATCH(2, "match white list");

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

    ArgusLynxSSRUrlVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
