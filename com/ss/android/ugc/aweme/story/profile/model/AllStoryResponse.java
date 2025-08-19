package com.ss.android.ugc.aweme.story.profile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.story.api.model.DailyStory;
import com.ss.android.ugc.aweme.story.api.model.LogPbBean;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public final class AllStoryResponse extends BaseResponse implements Serializable {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("daily_story_list")
    public List<DailyStory> dailyStoryList;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("log_pb")
    public LogPbBean logpb;

    public final long getCursor() {
        return this.cursor;
    }

    public final List<DailyStory> getDailyStoryList() {
        return this.dailyStoryList;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogpb() {
        return this.logpb;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setDailyStoryList(List<DailyStory> list) {
        this.dailyStoryList = list;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setLogpb(LogPbBean logPbBean) {
        this.logpb = logPbBean;
    }
}
