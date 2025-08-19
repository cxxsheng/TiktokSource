package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes45.dex */
public final class BackFlowInfo implements Serializable {

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("activity_type")
    public String activityType;

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("is_repeat")
    public Boolean isRepeat;

    @SerializedName("schema")
    public String jumpSchema;

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getActivityType() {
        return this.activityType;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final Boolean isRepeat() {
        return this.isRepeat;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setActivityType(String str) {
        this.activityType = str;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setRepeat(Boolean bool) {
        this.isRepeat = bool;
    }
}
