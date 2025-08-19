package com.bytedance.ies.bullet.service.sdk.param;

import X.C1535550px8;
import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes26.dex */
public enum StatusFontMode {
    LIGHT("light", "0"),
    DARK("dark", ProfileManager.VERSION),
    DEFAULT("default", "2");

    public static final C1535550px8 Companion = new C1535550px8();
    public final String aliasValue;
    public final String value;

    public final String getAliasValue() {
        return this.aliasValue;
    }

    public final String getValue() {
        return this.value;
    }

    StatusFontMode(String str, String str2) {
        this.value = str;
        this.aliasValue = str2;
    }
}
