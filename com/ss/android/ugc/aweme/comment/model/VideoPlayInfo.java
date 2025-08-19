package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class VideoPlayInfo implements Serializable {

    @SerializedName("duration")
    public Integer duration;

    @SerializedName("height")
    public Integer height;

    @SerializedName("vid")
    public String vid;

    @SerializedName("width")
    public Integer width;

    @SerializedName("main_url")
    public String mainUrl = "";

    @SerializedName("backup_url")
    public String backupUrl = "";

    @SerializedName("poster_url")
    public String posterUrl = "";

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

    public final String getPosterUrl() {
        return this.posterUrl;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer getWidth() {
        return this.width;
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

    public final void setPosterUrl(String str) {
        this.posterUrl = str;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }
}
