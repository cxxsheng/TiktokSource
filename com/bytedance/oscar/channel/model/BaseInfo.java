package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes14.dex */
public final class BaseInfo {

    @SerializedName("appid")
    public String appId = "";

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public String appVersion = "";

    @SerializedName("platform")
    public String platform = "";

    @SerializedName("device_platform")
    public String device_platform = "";

    @SerializedName("did")
    public String did = "";

    @SerializedName("uid")
    public String uid = "";

    @SerializedName("udid")
    public String udid = "";

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getDevice_platform() {
        return this.device_platform;
    }

    public final String getDid() {
        return this.did;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getUdid() {
        return this.udid;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setDevice_platform(String str) {
        this.device_platform = str;
    }

    public final void setDid(String str) {
        this.did = str;
    }

    public final void setPlatform(String str) {
        this.platform = str;
    }

    public final void setUdid(String str) {
        this.udid = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
