package com.ss.android.ugc.aweme.following.qa.ask;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes47.dex */
public final class QATextPublishResponse extends BaseResponse {

    @SerializedName("question_id")
    public String questionId;

    public final String getQuestionId() {
        return this.questionId;
    }

    public final void setQuestionId(String str) {
        this.questionId = str;
    }
}
