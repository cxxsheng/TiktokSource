package com.ss.android.ugc.aweme.story.api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes38.dex */
public class IdWithScoreStruct {

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("story_id")
    public String stroyId;

    public long getCreateTime() {
        return this.createTime;
    }

    public String getStroyId() {
        return this.stroyId;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setStroyId(String str) {
        this.stroyId = str;
    }
}
