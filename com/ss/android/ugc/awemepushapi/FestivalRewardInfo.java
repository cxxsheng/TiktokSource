package com.ss.android.ugc.awemepushapi;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class FestivalRewardInfo implements Serializable {

    @SerializedName("dynamic_animator_config_str")
    public String animatorConfigStr;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("incentive_highlight_text")
    public String highlightText;

    @SerializedName("incentive_background")
    public String incentiveBackground;

    @SerializedName("incentive_icon")
    public String incentiveIcon;

    @SerializedName("negative_btn_text")
    public String negativeBtnText;

    @SerializedName("positive_btn_text")
    public String positiveBtnText;

    @SerializedName("schema")
    public String schema;

    @SerializedName("incentive_activity_id")
    public String taskActivityId;

    @SerializedName("incentive_task_expire_time")
    public Long taskExpireTime = 0L;

    @SerializedName("incentive_task_id")
    public String taskId;

    @SerializedName("incentive_task_token")
    public String taskToken;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("incentive_toast")
    public String toastText;

    public final String getAnimatorConfigStr() {
        return this.animatorConfigStr;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getHighlightText() {
        return this.highlightText;
    }

    public final String getIncentiveBackground() {
        return this.incentiveBackground;
    }

    public final String getIncentiveIcon() {
        return this.incentiveIcon;
    }

    public final String getNegativeBtnText() {
        return this.negativeBtnText;
    }

    public final String getPositiveBtnText() {
        return this.positiveBtnText;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTaskActivityId() {
        return this.taskActivityId;
    }

    public final Long getTaskExpireTime() {
        return this.taskExpireTime;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final void setAnimatorConfigStr(String str) {
        this.animatorConfigStr = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setHighlightText(String str) {
        this.highlightText = str;
    }

    public final void setIncentiveBackground(String str) {
        this.incentiveBackground = str;
    }

    public final void setIncentiveIcon(String str) {
        this.incentiveIcon = str;
    }

    public final void setNegativeBtnText(String str) {
        this.negativeBtnText = str;
    }

    public final void setPositiveBtnText(String str) {
        this.positiveBtnText = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTaskActivityId(String str) {
        this.taskActivityId = str;
    }

    public final void setTaskExpireTime(Long l) {
        this.taskExpireTime = l;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToastText(String str) {
        this.toastText = str;
    }
}
