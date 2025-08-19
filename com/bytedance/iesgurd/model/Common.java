package com.bytedance.iesgurd.model;

import android.os.Build;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class Common {

    @SerializedName(Constants.APP_ID)
    public long appId;

    @SerializedName("device_model")
    public final String deviceModel;

    @SerializedName("os_version")
    public final String osVersion;

    @SerializedName("sdk_version")
    public final String sdkVersion;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public String appVersion = "";

    @SerializedName("device_id")
    public String deviceId = "";

    @SerializedName("sdk_env")
    public String sdkEnv = "";

    @SerializedName("platform")
    public final String platform = "ANDROID";

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public Common() {
        String str = Build.MODEL;
        this.deviceModel = str == null ? "" : str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(Build.VERSION.SDK_INT));
        sb.append("");
        this.osVersion = StringBuilderCache.release(sb);
        this.sdkVersion = "5.2.10.1-bugfix";
    }

    public final String getEncryptStr() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.appId);
        sb.append(this.appVersion);
        sb.append(this.platform);
        sb.append(this.deviceModel);
        sb.append(this.sdkVersion);
        sb.append(this.osVersion);
        return StringBuilderCache.release(sb);
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void init(GeckoGlobalConfig geckoGlobalConfig) {
        String str;
        this.appId = geckoGlobalConfig.getAppId();
        String deviceId = geckoGlobalConfig.getDeviceId();
        Intrinsics.checkExpressionValueIsNotNull(deviceId, "config.deviceId");
        this.deviceId = deviceId;
        String appVersion = geckoGlobalConfig.getAppVersion();
        Intrinsics.checkExpressionValueIsNotNull(appVersion, "config.appVersion");
        this.appVersion = appVersion;
        if (geckoGlobalConfig.getEnv() == GeckoGlobalConfig.ENVType.PROD) {
            str = "ONLINE";
        } else {
            str = "INHOUSE";
        }
        this.sdkEnv = str;
    }
}
