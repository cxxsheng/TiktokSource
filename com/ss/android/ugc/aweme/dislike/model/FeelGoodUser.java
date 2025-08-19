package com.ss.android.ugc.aweme.dislike.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class FeelGoodUser implements Serializable {

    @SerializedName("device_id")
    public String deviceId;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("is_question_expired")
    public String isQuestionExpired;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("os_name")
    public String osName;

    @SerializedName("os_version")
    public String osVersion;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("web_id")
    public String webId;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public Integer appVersion = 0;

    @SerializedName("server_time")
    public Integer serverTime = 0;

    @SerializedName(Constants.APP_ID)
    public Integer appId = 0;

    @SerializedName("parent_id")
    public Integer parentId = 0;

    @SerializedName("task_name")
    public String taskName = "";

    @SerializedName("project_id")
    public String projectId = "";

    @SerializedName("fill_second_s")
    public Integer fillSecondS = 6;

    public final Integer getAppId() {
        return this.appId;
    }

    public final Integer getAppVersion() {
        return this.appVersion;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Integer getFillSecondS() {
        return this.fillSecondS;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getOsName() {
        return this.osName;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final Integer getParentId() {
        return this.parentId;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final Integer getServerTime() {
        return this.serverTime;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getWebId() {
        return this.webId;
    }

    public final String isQuestionExpired() {
        return this.isQuestionExpired;
    }

    public final void setAppId(Integer num) {
        this.appId = num;
    }

    public final void setAppVersion(Integer num) {
        this.appVersion = num;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setFillSecondS(Integer num) {
        this.fillSecondS = num;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setOsName(String str) {
        this.osName = str;
    }

    public final void setOsVersion(String str) {
        this.osVersion = str;
    }

    public final void setParentId(Integer num) {
        this.parentId = num;
    }

    public final void setProjectId(String str) {
        this.projectId = str;
    }

    public final void setQuestionExpired(String str) {
        this.isQuestionExpired = str;
    }

    public final void setServerTime(Integer num) {
        this.serverTime = num;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setWebId(String str) {
        this.webId = str;
    }
}
