package com.ss.android.ugc.aweme.groot.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class QuestionnaireInfo implements Serializable {

    @SerializedName("background_url")
    public String backgroundUrl;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("fe_data")
    public String feData;

    @SerializedName("pop_up_max_progress")
    public int popUpMaxProgress;

    @SerializedName("pop_up_min_progress")
    public int popUpMinProgress;

    @SerializedName("schema")
    public String schema;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("version")
    public String version;

    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getFeData() {
        return this.feData;
    }

    public final int getPopUpMaxProgress() {
        return this.popUpMaxProgress;
    }

    public final int getPopUpMinProgress() {
        return this.popUpMinProgress;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setBackgroundUrl(String str) {
        this.backgroundUrl = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setFeData(String str) {
        this.feData = str;
    }

    public final void setPopUpMaxProgress(int i) {
        this.popUpMaxProgress = i;
    }

    public final void setPopUpMinProgress(int i) {
        this.popUpMinProgress = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
