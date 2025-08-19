package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes26.dex */
public enum SecStrategy {
    NORMAL("0"),
    SANDBOX(ProfileManager.VERSION);

    public final String value;

    public final String getValue() {
        return this.value;
    }

    SecStrategy(String str) {
        this.value = str;
    }
}
