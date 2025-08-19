package com.bytedance.geckox.settings.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes26.dex */
public final class SettingsLocal {

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final String appVersion;

    @SerializedName("env")
    public final String env;

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getEnv() {
        return this.env;
    }

    public SettingsLocal(String str, String str2) {
        this.env = str;
        this.appVersion = str2;
    }
}
