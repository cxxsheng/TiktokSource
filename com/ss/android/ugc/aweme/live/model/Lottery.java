package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class Lottery implements Serializable {

    @SerializedName("candidate_status")
    public int candidateStatus;

    @SerializedName("draw_time")
    public long drawTime;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("lottery_id")
    public String lotteryId = "";

    @SerializedName("predict_price")
    public String predictPrice = "";

    @SerializedName("icon_url")
    public String iconUrl = "";

    @SerializedName("task_page_schema")
    public String taskPageSchema = "";

    public final int getCandidateStatus() {
        return this.candidateStatus;
    }

    public final long getDrawTime() {
        return this.drawTime;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLotteryId() {
        return this.lotteryId;
    }

    public final String getPredictPrice() {
        return this.predictPrice;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getTaskPageSchema() {
        return this.taskPageSchema;
    }

    public final void setCandidateStatus(int i) {
        this.candidateStatus = i;
    }

    public final void setDrawTime(long j) {
        this.drawTime = j;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setLotteryId(String str) {
        this.lotteryId = str;
    }

    public final void setPredictPrice(String str) {
        this.predictPrice = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setTaskPageSchema(String str) {
        this.taskPageSchema = str;
    }
}
