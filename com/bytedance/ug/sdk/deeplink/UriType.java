package com.bytedance.ug.sdk.deeplink;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes41.dex */
public enum UriType {
    ILLEGAL("0"),
    APP_LINKS(ProfileManager.VERSION),
    UNIVERSE_LINK("2"),
    URI_SCHEME("3"),
    CLIPBOARD("4"),
    DEVICE_PRINT("5");

    public String value;

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    UriType(String str) {
        this.value = str;
    }
}
