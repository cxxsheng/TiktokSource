package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentEffectEgg implements Serializable {
    public String cid;
    public Boolean fromReceiver;
    public Boolean fromSender;

    @SerializedName("keyword")
    public String keyWord;

    @SerializedName("milestone_type")
    public String milestoneType;

    @SerializedName("raw_data")
    public String rawData;

    @SerializedName("resource_type")
    public String resourceType;

    @SerializedName("schema")
    public String schema;
    public int triggerType = 1;

    @SerializedName("effect_type")
    public int type;

    @SerializedName("video_effect_resource")
    public VideoEffectResource videoEffectResource;

    public final String getCid() {
        return this.cid;
    }

    public final Boolean getFromReceiver() {
        return this.fromReceiver;
    }

    public final Boolean getFromSender() {
        return this.fromSender;
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public final String getMilestoneType() {
        return this.milestoneType;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getResourceType() {
        return this.resourceType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getTriggerType() {
        return this.triggerType;
    }

    public final int getType() {
        return this.type;
    }

    public final VideoEffectResource getVideoEffectResource() {
        return this.videoEffectResource;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setFromReceiver(Boolean bool) {
        this.fromReceiver = bool;
    }

    public final void setFromSender(Boolean bool) {
        this.fromSender = bool;
    }

    public final void setKeyWord(String str) {
        this.keyWord = str;
    }

    public final void setMilestoneType(String str) {
        this.milestoneType = str;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setResourceType(String str) {
        this.resourceType = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTriggerType(int i) {
        this.triggerType = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setVideoEffectResource(VideoEffectResource videoEffectResource) {
        this.videoEffectResource = videoEffectResource;
    }
}
