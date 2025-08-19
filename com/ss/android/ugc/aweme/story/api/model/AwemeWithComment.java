package com.ss.android.ugc.aweme.story.api.model;

import X.C407490Frc;
import X.C427701ei;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.Required;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class AwemeWithComment implements Serializable {

    @SerializedName("comment_hasmore")
    public C407490Frc commentHasMore;
    public boolean isRead;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("story")
    @Required
    public LifeStory mLifeStory;

    @SerializedName("recommend_reason")
    public String reason;

    @SerializedName("view_user_list")
    public C427701ei viewUserList;

    public C407490Frc getCommentHasMore() {
        return this.commentHasMore;
    }

    public LifeStory getLifeStory() {
        return this.mLifeStory;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public String getReason() {
        return this.reason;
    }

    public C427701ei getViewUserList() {
        return this.viewUserList;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public String getStoryId() {
        return this.mLifeStory.getStoryId();
    }

    public int getAwemeType() {
        LifeStory lifeStory = this.mLifeStory;
        if (lifeStory != null) {
            return lifeStory.awemeType;
        }
        return 0;
    }

    public void setCommentHasMore(C407490Frc c407490Frc) {
        this.commentHasMore = c407490Frc;
    }

    public void setLifeStory(LifeStory lifeStory) {
        this.mLifeStory = lifeStory;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setRead(boolean z) {
        this.isRead = z;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setViewUserList(C427701ei c427701ei) {
        this.viewUserList = c427701ei;
    }
}
