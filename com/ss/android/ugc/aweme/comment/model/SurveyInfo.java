package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class SurveyInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("survey_lynx_uri")
    public String lynxUri;

    @SerializedName("survey_detail")
    public String surveyDetail;

    @SerializedName("survey_id")
    public String surveyId;

    @SerializedName("survey_index")
    public Integer surveyIndex;

    @SerializedName("survey_type")
    public int surveyType = -1;

    @SerializedName("stay_duration")
    public Long stayDuration = 0L;

    public static final class Companion {
    }

    public final String getLynxUri() {
        return this.lynxUri;
    }

    public final Long getStayDuration() {
        return this.stayDuration;
    }

    public final String getSurveyDetail() {
        return this.surveyDetail;
    }

    public final String getSurveyId() {
        return this.surveyId;
    }

    public final Integer getSurveyIndex() {
        return this.surveyIndex;
    }

    public final int getSurveyType() {
        return this.surveyType;
    }

    public final void setLynxUri(String str) {
        this.lynxUri = str;
    }

    public final void setStayDuration(Long l) {
        this.stayDuration = l;
    }

    public final void setSurveyDetail(String str) {
        this.surveyDetail = str;
    }

    public final void setSurveyId(String str) {
        this.surveyId = str;
    }

    public final void setSurveyIndex(Integer num) {
        this.surveyIndex = num;
    }

    public final void setSurveyType(int i) {
        this.surveyType = i;
    }
}
