package com.ss.android.ugc.aweme.story.api.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public class DailyStory implements Serializable {

    @SerializedName("date")
    public long date;

    @SerializedName("story_list")
    public List<AwemeWithComment> storyList;

    public long getDate() {
        return this.date;
    }

    public List<AwemeWithComment> getStoryList() {
        return this.storyList;
    }

    public void setDate(long j) {
        this.date = j;
    }

    public void setStoryList(List<AwemeWithComment> list) {
        this.storyList = list;
    }
}
