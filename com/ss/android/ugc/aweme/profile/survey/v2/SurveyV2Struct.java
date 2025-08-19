package com.ss.android.ugc.aweme.profile.survey.v2;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SurveyV2Struct extends BaseResponse implements Serializable {

    @SerializedName("questionnaire")
    public QuestionnaireInfo questionnaireInfo;

    @SerializedName("task_id")
    public String taskId;

    public final QuestionnaireInfo getQuestionnaireInfo() {
        return this.questionnaireInfo;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final void setQuestionnaireInfo(QuestionnaireInfo questionnaireInfo) {
        this.questionnaireInfo = questionnaireInfo;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }
}
