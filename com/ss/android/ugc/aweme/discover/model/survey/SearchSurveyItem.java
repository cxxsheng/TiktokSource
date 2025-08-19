package com.ss.android.ugc.aweme.discover.model.survey;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchSurveyTask;

/* loaded from: classes17.dex */
public final class SearchSurveyItem {

    @SerializedName("survey_task")
    public SearchSurveyTask searchSurveyTask;

    public final SearchSurveyTask LIZ() {
        return this.searchSurveyTask;
    }
}
