package com.ss.android.ugc.aweme.feed.param;

import java.io.Serializable;

/* loaded from: classes19.dex */
public final class ShootParam implements Serializable {
    public String activityExtraJson;
    public String activityMobJson;
    public String shootWay;
    public String taskId;
    public String taskKey;
    public String taskName;

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityMobJson() {
        return this.activityMobJson;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public ShootParam() {
        this(null, null, null, null, null, null);
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityMobJson(String str) {
        this.activityMobJson = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskKey(String str) {
        this.taskKey = str;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public ShootParam(String str, String str2, String str3, String str4, String str5, String str6) {
        this.taskId = str;
        this.taskName = str2;
        this.taskKey = str3;
        this.shootWay = str4;
        this.activityExtraJson = str5;
        this.activityMobJson = str6;
    }
}
