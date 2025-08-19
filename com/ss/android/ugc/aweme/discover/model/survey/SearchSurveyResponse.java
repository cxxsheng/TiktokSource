package com.ss.android.ugc.aweme.discover.model.survey;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class SearchSurveyResponse {

    @SerializedName("code")
    public int code;

    @SerializedName("data")
    public SearchSurveyItem data;

    @SerializedName("msg")
    public String msg;

    public final SearchSurveyItem LIZ() {
        return this.data;
    }
}
