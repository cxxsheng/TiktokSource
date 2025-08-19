package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class NewAnchorShowBubbleSettings {

    @SerializedName("activity_bubble_url")
    public String activityBubbleUrl;

    @SerializedName("force_trigger")
    public Boolean forceTrigger;

    @SerializedName("new_anchor_show_bubble")
    public Boolean newAnchorShowBubble;

    @SerializedName("daily_trigger_times")
    public Integer dailyTriggerTimes = 1;

    @SerializedName("lifecycle_trigger_times")
    public Integer lifecycleTriggerTimes = 1;

    @SerializedName("trigger_interval_minute")
    public Integer triggerIntervalMinute = 1440;

    @SerializedName("bubble_url")
    public String bubbleUrl = "";

    public String getActivityBubbleUrl() {
        return this.activityBubbleUrl;
    }

    public String getBubbleUrl() {
        return this.bubbleUrl;
    }

    public Integer getDailyTriggerTimes() {
        return this.dailyTriggerTimes;
    }

    public Boolean getForceTrigger() {
        return this.forceTrigger;
    }

    public Integer getLifecycleTriggerTimes() {
        return this.lifecycleTriggerTimes;
    }

    public Boolean getNewAnchorShowBubble() {
        return this.newAnchorShowBubble;
    }

    public Integer getTriggerIntervalMinute() {
        return this.triggerIntervalMinute;
    }

    public NewAnchorShowBubbleSettings() {
        Boolean bool = Boolean.FALSE;
        this.forceTrigger = bool;
        this.newAnchorShowBubble = bool;
        this.activityBubbleUrl = "";
    }
}
