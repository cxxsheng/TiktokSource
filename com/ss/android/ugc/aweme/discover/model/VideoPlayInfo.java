package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class VideoPlayInfo implements Serializable {

    @SerializedName("aweme_type")
    public Integer awemeType;

    @SerializedName("duration")
    public Integer duration;

    @SerializedName("height")
    public Integer height;

    @SerializedName("url_expire")
    public Integer urlExpire;

    @SerializedName("width")
    public Integer width;

    @SerializedName("vid")
    public String vid = "";

    @SerializedName("main_url")
    public String mainUrl = "";

    @SerializedName("backup_url")
    public String backupUrl = "";

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getMainUrl() {
        return this.mainUrl;
    }

    public final Integer getUrlExpire() {
        return this.urlExpire;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setAwemeType(Integer num) {
        this.awemeType = num;
    }

    public final void setBackupUrl(String str) {
        this.backupUrl = str;
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setMainUrl(String str) {
        this.mainUrl = str;
    }

    public final void setUrlExpire(Integer num) {
        this.urlExpire = num;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }
}
