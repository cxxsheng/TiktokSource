package com.ss.android.ugc.aweme.face2face.bean;

import X.C1377280lpr;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Pair;

/* loaded from: classes24.dex */
public final class GroupTaskInfo implements Serializable {
    public static final C1377280lpr Companion = new Object() { // from class: X.0lpr
    };
    public static int GROUP_TASK_TYPE = 5;
    public static int SCHOOL_SEASON_ACTIVITY_TASK_TYPE = 6;
    public String activityId;
    public String enterFrom = "";
    public Integer enterType;
    public HashMap<String, String> extMobParams;
    public String taskId;
    public String taskToken;

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Integer getEnterType() {
        return this.enterType;
    }

    public final HashMap<String, String> getExtMobParams() {
        return this.extMobParams;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final Pair<String, String> publicTaskParams() {
        return new Pair<>("params_for_activity", "ug_activity");
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterType(Integer num) {
        this.enterType = num;
    }

    public final void setExtMobParams(HashMap<String, String> map) {
        this.extMobParams = map;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }
}
