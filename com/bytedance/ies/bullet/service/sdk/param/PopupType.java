package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes26.dex */
public enum PopupType {
    CENTER("center", "0"),
    BOTTOM("bottom", ProfileManager.VERSION),
    RIGHT("right", "2"),
    DRAGGABLE("draggable", "3");

    public final String aliasValue;
    public final String value;

    public final String getAliasValue() {
        return this.aliasValue;
    }

    public final String getValue() {
        return this.value;
    }

    PopupType(String str, String str2) {
        this.value = str;
        this.aliasValue = str2;
    }
}
