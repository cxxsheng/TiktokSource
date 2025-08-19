package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public abstract class AbsMissionCardStyle implements Serializable {

    @SerializedName("ext")
    public String ext;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("mission_tags")
    public List<String> missionTags;

    @SerializedName("source_icon")
    public String sourceIcon;

    @SerializedName("source_name")
    public String sourceName;

    @SerializedName("mission_status")
    public Integer status;

    @SerializedName("mission_title")
    public String title;

    @SerializedName("title_icon")
    public String titleIcon;

    @SerializedName("mission_type")
    public String type;

    public final String getExt() {
        return this.ext;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final List<String> getMissionTags() {
        return this.missionTags;
    }

    public final String getSourceIcon() {
        return this.sourceIcon;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleIcon() {
        return this.titleIcon;
    }

    public final String getType() {
        return this.type;
    }

    public final void setExt(String str) {
        this.ext = str;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setMissionTags(List<String> list) {
        this.missionTags = list;
    }

    public final void setSourceIcon(String str) {
        this.sourceIcon = str;
    }

    public final void setSourceName(String str) {
        this.sourceName = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleIcon(String str) {
        this.titleIcon = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
