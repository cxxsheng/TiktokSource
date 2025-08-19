package com.ss.android.ugc.aweme.story.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.story.api.model.LogPbBean;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class LifeOneUserModel extends ModelChecker implements Serializable {

    @SerializedName("log_pb")
    public LogPbBean mLogPbBean;

    @SerializedName("user_story")
    public UserStory mUserStory;

    public LogPbBean getLogPbBean() {
        return this.mLogPbBean;
    }

    public UserStory getUserStory() {
        return this.mUserStory;
    }

    public void setLogPbBean(LogPbBean logPbBean) {
        this.mLogPbBean = logPbBean;
    }

    public void setUserStory(UserStory userStory) {
        this.mUserStory = userStory;
    }
}
