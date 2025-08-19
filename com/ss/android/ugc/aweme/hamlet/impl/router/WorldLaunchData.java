package com.ss.android.ugc.aweme.hamlet.impl.router;

import X.C12SM;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes35.dex */
public final class WorldLaunchData implements Serializable {
    public static final C12SM Companion = new C12SM();

    @SerializedName("apk_url")
    public String apkUrl;

    @SerializedName("biz_data")
    public String bizData;

    @SerializedName("cloud_game_url")
    public String cloudGameUrl;

    @SerializedName("engine_type")
    public String engineType;

    @SerializedName("lynx_source")
    public String lynxSource;

    @SerializedName("track_detail")
    public String trackDetail;

    @SerializedName("track_from")
    public String trackFrom;

    @SerializedName("world_id")
    public String worldId;

    public final String getApkUrl() {
        return this.apkUrl;
    }

    public final String getBizData() {
        return this.bizData;
    }

    public final String getCloudGameUrl() {
        return this.cloudGameUrl;
    }

    public final String getEngineType() {
        return this.engineType;
    }

    public final String getLynxSource() {
        return this.lynxSource;
    }

    public final String getTrackDetail() {
        return this.trackDetail;
    }

    public final String getTrackFrom() {
        return this.trackFrom;
    }

    public final String getWorldId() {
        return this.worldId;
    }

    public final void setApkUrl(String str) {
        this.apkUrl = str;
    }

    public final void setBizData(String str) {
        this.bizData = str;
    }

    public final void setCloudGameUrl(String str) {
        this.cloudGameUrl = str;
    }

    public final void setEngineType(String str) {
        this.engineType = str;
    }

    public final void setLynxSource(String str) {
        this.lynxSource = str;
    }

    public final void setTrackDetail(String str) {
        this.trackDetail = str;
    }

    public final void setTrackFrom(String str) {
        this.trackFrom = str;
    }

    public final void setWorldId(String str) {
        this.worldId = str;
    }
}
