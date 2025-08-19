package com.ss.android.ugc.aweme.im.service.model.incentivechat;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class PitayaTaskInfo implements Serializable {

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("taskGroup")
    public String taskGroupId;

    @SerializedName("taskId")
    public String taskId;

    @SerializedName("taskToken")
    public String taskToken;

    @SerializedName("tokenEnterFrom")
    public String tokenEnterFrom;

    public final String getScene() {
        return this.scene;
    }

    public final String getTaskGroupId() {
        return this.taskGroupId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final String getTokenEnterFrom() {
        return this.tokenEnterFrom;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setTaskGroupId(String str) {
        this.taskGroupId = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }

    public final void setTokenEnterFrom(String str) {
        this.tokenEnterFrom = str;
    }
}
