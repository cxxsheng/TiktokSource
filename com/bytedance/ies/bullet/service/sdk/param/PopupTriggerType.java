package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes26.dex */
public enum PopupTriggerType {
    FINISH("0"),
    HIDE(ProfileManager.VERSION),
    KEEP("2"),
    RESUME("3");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    PopupTriggerType(String str) {
        this.value = str;
    }
}
