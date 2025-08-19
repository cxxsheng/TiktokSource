package com.ss.android.ugc.aweme.dislike.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class Extra implements Serializable {

    @SerializedName("feed_survey")
    public String feedSurvey;

    @SerializedName("parent_id")
    public Integer parentId = 0;

    @SerializedName("project_id")
    public String projectId;

    public final String getFeedSurvey() {
        return this.feedSurvey;
    }

    public final Integer getParentId() {
        return this.parentId;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final void setFeedSurvey(String str) {
        this.feedSurvey = str;
    }

    public final void setParentId(Integer num) {
        this.parentId = num;
    }

    public final void setProjectId(String str) {
        this.projectId = str;
    }
}
