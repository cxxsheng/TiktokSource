package com.ss.android.ugc.aweme.im.sdk.workbench;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class WorkBenchMessage implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("attention_content")
    public String markContent;

    @SerializedName("mission_source")
    public Integer missionSource;

    @SerializedName("source")
    public Integer source;

    @SerializedName("update_time")
    public Long timeStamp;

    public final String getContent() {
        return this.content;
    }

    public final String getMarkContent() {
        return this.markContent;
    }

    public final Integer getMissionSource() {
        return this.missionSource;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final Long getTimeStamp() {
        return this.timeStamp;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setMarkContent(String str) {
        this.markContent = str;
    }

    public final void setMissionSource(Integer num) {
        this.missionSource = num;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }

    public final void setTimeStamp(Long l) {
        this.timeStamp = l;
    }
}
