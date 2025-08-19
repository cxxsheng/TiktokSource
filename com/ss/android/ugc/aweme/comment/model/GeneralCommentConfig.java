package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class GeneralCommentConfig implements Serializable {

    @SerializedName("comment_publish_retry_time_interval")
    public Integer retryTime;

    @SerializedName("survey_info")
    public SurveyInfo surveyInfo;

    public final Integer getRetryTime() {
        return this.retryTime;
    }

    public final SurveyInfo getSurveyInfo() {
        return this.surveyInfo;
    }

    public final void setRetryTime(Integer num) {
        this.retryTime = num;
    }

    public final void setSurveyInfo(SurveyInfo surveyInfo) {
        this.surveyInfo = surveyInfo;
    }
}
