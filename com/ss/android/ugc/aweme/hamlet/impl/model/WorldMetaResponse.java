package com.ss.android.ugc.aweme.hamlet.impl.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletBaseResponse;

/* loaded from: classes35.dex */
public class WorldMetaResponse extends HamletBaseResponse {

    @SerializedName("apk_md5")
    public String apkMd5;

    @SerializedName("apk_url")
    public String apkUrl;

    @SerializedName("apk_version")
    public String apkVersion;

    @SerializedName("cloud_game_accelerate")
    public boolean cloudGameAccelerate;

    @SerializedName("cloud_game_id")
    public String cloudGameId;

    public final String getApkMd5() {
        return this.apkMd5;
    }

    public final String getApkUrl() {
        return this.apkUrl;
    }

    public final String getApkVersion() {
        return this.apkVersion;
    }

    public final boolean getCloudGameAccelerate() {
        return this.cloudGameAccelerate;
    }

    public final String getCloudGameId() {
        return this.cloudGameId;
    }

    public final void setApkMd5(String str) {
        this.apkMd5 = str;
    }

    public final void setApkUrl(String str) {
        this.apkUrl = str;
    }

    public final void setApkVersion(String str) {
        this.apkVersion = str;
    }

    public final void setCloudGameAccelerate(boolean z) {
        this.cloudGameAccelerate = z;
    }

    public final void setCloudGameId(String str) {
        this.cloudGameId = str;
    }
}
