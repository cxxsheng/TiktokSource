package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes26.dex */
public enum NavBtnType {
    NONE("none", "0"),
    REPORT("report", ProfileManager.VERSION),
    SHARE("share", "2"),
    COLLECT("collect", "3");

    public final String aliasValue;
    public final String value;

    public final String getAliasValue() {
        return this.aliasValue;
    }

    public final String getValue() {
        return this.value;
    }

    NavBtnType(String str, String str2) {
        this.value = str;
        this.aliasValue = str2;
    }
}
