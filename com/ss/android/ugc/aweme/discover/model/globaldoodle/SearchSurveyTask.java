package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class SearchSurveyTask implements Serializable {

    @SerializedName("common_config")
    public CommonConfig commonConfig;

    @SerializedName("delay_duration")
    public Integer delayDuration;

    @SerializedName("form_config")
    public FormConfig formConfig;

    @SerializedName("survey_type")
    public int surveyType;

    @SerializedName("task_id")
    public String taskId;

    public final CommonConfig getCommonConfig() {
        return this.commonConfig;
    }

    public final Integer getDelayDuration() {
        return this.delayDuration;
    }

    public final FormConfig getFormConfig() {
        return this.formConfig;
    }

    public final int getSurveyType() {
        return this.surveyType;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final void setCommonConfig(CommonConfig commonConfig) {
        this.commonConfig = commonConfig;
    }

    public final void setDelayDuration(Integer num) {
        this.delayDuration = num;
    }

    public final void setFormConfig(FormConfig formConfig) {
        this.formConfig = formConfig;
    }

    public final void setSurveyType(int i) {
        this.surveyType = i;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }
}
