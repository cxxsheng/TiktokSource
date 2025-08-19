package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusCSRFProtectVerifyReason implements InterfaceC1524270pew {
    REWRITE_HEADER(1, "rewrite header success"),
    DISABLE_RESOURCE_LOADER(2, "disable resource loader"),
    DISABLE_FOREST(3, "disable forest"),
    RECOVERY_DISABLE_LOAD_STATIC_RESOURCE(1001, "disable load static resource by recovery");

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

    ArgusCSRFProtectVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
